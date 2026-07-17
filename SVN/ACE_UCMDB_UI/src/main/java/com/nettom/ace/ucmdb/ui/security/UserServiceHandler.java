package com.nettom.ace.ucmdb.ui.security;

import java.net.InetAddress;
import java.util.Date;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.model.useradmin.exception.UserAdminException;
import com.mobinets.nep.model.useradmin.exception.UserAdminException.AuthenticationCauses;
import com.mobinets.nep.ua.api.UAServiceRmi;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserEvent;
import com.mobinets.toolbox.ua.UserPermissionCache;
import com.nettom.ace.ucmdb.domain.interceptor.UserServiceDelegate;
import com.nettom.ace.ucmdb.ui.config.SecurityConfiguration;
import com.nettom.ace.ucmdb.ui.login.LoginView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinServletRequest;

@Component
public class UserServiceHandler implements AuthenticationProvider, HasLogger {

	@Autowired
	private UserServiceDelegate userServiceDelegate;

	@Autowired
	private UAServiceRmi uAServiceRmi;

	@Autowired
	private Environment env;

	@Value("${nep.sso_enabled}")
	private Boolean isSSOEnabled;

	@FunctionalInterface
	public interface LoginFunction {
		LoggedInUserInfo login(String username, String password, ModuleEnum module);
	}

	public static Authentication login(LoginFunction function, String username, String password, ModuleEnum module,
			Object details) {
		LoggedInUserInfo loggedInUser_ = function.login(username, password, ModuleEnum.UCMDB);
		return (Authentication) loggedInUser_;
	}

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		String username = authentication.getName();
		String password = String.valueOf(authentication.getCredentials());

		try {
			LoggedInUser loggedInUser = authenticate(username, password);

			// Check if SSO is enabled
			if (env.getProperty("nep.sso_enabled", Boolean.class, false)) {
				try {
					String clientIP = InetAddress.getLocalHost().getHostAddress();

					uAServiceRmi.logout(username);

					LoggedInUserInfo loggedInUser_;
					loggedInUser_ = uAServiceRmi.login(username, password, ModuleEnum.UCMDB);

					if (loggedInUser_ == null)
						throw new UserAdminException("Login returned null for the user.");

					return toAppUserAuthentication(loggedInUser_, clientIP);
				} catch (UserAdminException e) {
					throw UaExceptionMapping.from(e);
				} catch (Exception e) {
					throw new AuthenticationServiceException("An error occurred during SSO authentication", e);
				}
			}

			return new UsernamePasswordAuthenticationToken(loggedInUser, password, null);

		} catch (UserAdminException e) {
			throw UaExceptionMapping.from(e);
//		} catch (Exception e) {
//			throw new AuthenticationServiceException("An error occurred during authentication", e);
		}
	}

	public static Authentication toAppUserAuthentication(LoggedInUserInfo loggedInUser, Object details) {
		LoggedInUser appuser = from(loggedInUser);
		UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(appuser,
				appuser.getPassword(), appuser.getAuthorities());
		if (details != null)
			token.setDetails(details);
		return token;
	}

	public static LoggedInUser from(LoggedInUserInfo loggedInUser) {
		LoggedInUser appuser = new LoggedInUser(loggedInUser.getUser(), loggedInUser.getUserPermissionCache());
//		appuser.setA2(loggedInUser.getUser().getPassword());
		appuser.setLastCheckDate(new Date());
//		appuser.setUuid(loggedInUser.getUuid());
//		Appauthority appauthority = Optional.ofNullable((Appauthority)appuser.getAccessKey()).orElse(new Appauthority());
//		appauthority.setKey(UUID.randomUUID().toString());
		return appuser;
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken.class.equals(authentication);
	}

	private LoggedInUser authenticate(String username, String password) throws UserAdminException {
		User user = new User(null, username, username, 1, null, null, null);

		if (env.getProperty("nep.sso_enabled", Boolean.class)) {
			try {
				UserPermissionCache userPermissionCache = uAServiceRmi.getUserPermissionCache(user);
				LoggedInUser loggedInUser = LoggedInUser.from(user, userPermissionCache);

				return loggedInUser;
			} catch (UserAdminException e) {
				throw UaExceptionMapping.from(e);
			} catch (Exception e) {
				throw new AuthenticationServiceException(e.getMessage(), e);
			}
		}

		if (!"global-admin".equals(username))
			throw new UsernameNotFoundException("Invalid username/password");

		if (!"manager".equals(password))
			throw new UserAdminException(AuthenticationCauses.BAD_CREDENTIALS);

		UserPermissionCache userPermissionCache = uAServiceRmi.getUserPermissionCache(user);

		return LoggedInUser.from(user, userPermissionCache);
	}

	private User loadUserByUserName(String username) {
		if (!"global-admin".equals(username)) {
			return null;
		}
		User user = new User(null, username, username, 1, null, null, null);
		return user;

	}

	private UserPermissionCache getUserPermissionCache(User user) {
		HashMap<ModuleEnum, ModuleAccessEnum> moduleAccesses = new HashMap<ModuleEnum, ModuleAccessEnum>();
		for (ModuleEnum module : ModuleEnum.values()) {
			moduleAccesses.put(module, ModuleAccessEnum.ADMIN);
		}
		UserPermissionCache userPermissionCache = new UserPermissionCache(user, moduleAccesses, null, null);
		return userPermissionCache;
	}

	public void logout() {
		try {
			// uaProviderManager.logout();
			if (env.getProperty("nep.sso_enabled", Boolean.class)) {
				if (SecurityContextHolder.getContext().getAuthentication() != null)
					uAServiceRmi.logout(SecurityContextHolder.getContext().getAuthentication().getName());
			}
			SecurityContextHolder.getContext().setAuthentication(null);
			UcmdbUIUtils.navigate(LoginView.class);

			UI.getCurrent().getPage().setLocation(SecurityConfiguration.LOGOUT_SUCCESS_URL);
			SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();
			logoutHandler.logout(VaadinServletRequest.getCurrent().getHttpServletRequest(), null,
					SecurityContextHolder.getContext().getAuthentication());
		} catch (Throwable th) {
			getLogger().warn(th.getMessage(), th);
		}
	}

	public void createEvent(String actionPrefix) {
		String username = SecurityUtils.getUsername();
		UserEvent event = new UserEvent(null, username, actionPrefix + "_ACTION", null, null, null,
				ModuleEnum.UCMDB.name(), null, "NONE", null, null, null, new Date());
		userServiceDelegate.createEvent(event);
	}

	boolean isSSOEnabled() {
		return isSSOEnabled;

	}
}
