package com.nettom.ace.ucmdb.ui.security;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;

import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.UserPermissionCache;
import com.nettom.ace.ucmdb.ui.errors.AccessDeniedView;
import com.nettom.ace.ucmdb.ui.errors.InternalErrorView;
import com.nettom.ace.ucmdb.ui.errors.PermissionDeniedView;
import com.nettom.ace.ucmdb.ui.login.LoginView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Location;
import com.vaadin.flow.server.HandlerHelper.RequestType;
import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.shared.ApplicationConstants;

/**
 * SecurityUtils takes care of all such static operations that have to do with
 * security and querying rights from different beans of the UI.
 *
 */
public abstract class SecurityUtils {

	/**
	 * Gets the user name of the currently signed in user.
	 *
	 * @return the user name of the current user or <code>null</code> if the user
	 *         has not signed in
	 */
	public static String getUsername() {
		SecurityContext context = SecurityContextHolder.getContext();
		Object principal = context.getAuthentication().getPrincipal();
		if (principal instanceof UserDetails) {
			UserDetails userDetails = (UserDetails) context.getAuthentication().getPrincipal();
			return userDetails.getUsername();
		}
		// Anonymous or no authentication.
		return null;
	}

	public static String getUserDispayName() {

		String userDispName = "";
		Object principal = null;
		if (SecurityContextHolder.getContext().getAuthentication() != null
				&& SecurityContextHolder.getContext().getAuthentication().getPrincipal() != null) {
			principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			if (principal instanceof LoggedInUser) {
				LoggedInUser user = (LoggedInUser) principal;
				userDispName = user.getUserDispayName();
			}
		}
		return userDispName;
	}

	/**
	 * Checks if access is granted for the current user for the given secured view,
	 * defined by the view class.
	 *
	 * @param securedClass View class
	 * @return true if access is granted, false otherwise.
	 */
	public static boolean isAccessGranted(Class<?> securedClass, Location location) {
		final boolean publicView = LoginView.class.equals(securedClass) || AccessDeniedView.class.equals(securedClass)
				|| InternalErrorView.class.equals(securedClass) || PermissionDeniedView.class.equals(securedClass);

		// Always allow access to public views
		if (publicView) {
			return true;
		}

		// All other views require authentication
		if (!isUserLoggedIn()) {
			return false;
		}

		// Allow if no roles are required.
		Secured secured = AnnotationUtils.findAnnotation(securedClass, Secured.class);
		if (secured == null) {
			return true;
		}

		Authentication userAuthentication = SecurityContextHolder.getContext().getAuthentication();

		List<String> allowedRoles = Arrays.asList(secured.value());
		return userAuthentication.getAuthorities().stream().map(GrantedAuthority::getAuthority)
				.anyMatch(allowedRoles::contains);
	}

	/**
	 * Checks if the user is logged in.
	 *
	 * @return true if the user is logged in. False otherwise.
	 */
	public static boolean isUserLoggedIn() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
		return authentication != null && !(authentication instanceof AnonymousAuthenticationToken)
				&& authentication.isAuthenticated();
	}

	/**
	 * Tests if the request is an internal framework request. The test consists of
	 * checking if the request parameter is present and if its value is consistent
	 * with any of the request types know.
	 *
	 * @param request {@link HttpServletRequest}
	 * @return true if is an internal framework request. False otherwise.
	 */
	public static boolean isFrameworkInternalRequest(HttpServletRequest request) {
		final String parameterValue = request.getParameter(ApplicationConstants.REQUEST_TYPE_PARAMETER);
		return parameterValue != null
				&& Stream.of(RequestType.values()).anyMatch(r -> r.getIdentifier().equals(parameterValue));
	}

	public static LoggedInUser getLoggedInUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication != null && (authentication.getPrincipal() instanceof LoggedInUser))
			return (LoggedInUser) authentication.getPrincipal();

		return null;
	}

	public static boolean isTelecomUser() {
		return true;
	}

	public static Boolean checkAction(String key) {
		try {
			ActionEnum actionEnum = UcmdbClientActionInterceptor.resolveAction(key);
			if (actionEnum != null)
				return isActionEnabled(actionEnum);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;
	}

	private static boolean isActionEnabled(ActionEnum actionEnum) {
		if (!UcmdbServices.getInstance().getUserServiceHandler().isSSOEnabled())
			return true;

		if (SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof LoggedInUser) {
			LoggedInUser appuser = (LoggedInUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserPermissionCache permissionCache = appuser.getUserPermissionCache();

			if (permissionCache.isAdmin(ModuleEnum.UCMDB))
				return true;
			
			if(!permissionCache.isEnabled(actionEnum))
				return false;

			for (HashSet<String> allowedActions : permissionCache.getGloballyAllowedInModules().values())
				if (allowedActions.contains(actionEnum.toString()))
					return true;

//			return permissionCache.isEnabled(actionEnum);
			return false;
		} else
			return false;
	}

	public static boolean isAccessGranted(Class<?> securedClass) {
		if (!UcmdbServices.getInstance().getUserServiceHandler().isSSOEnabled())
			return true;
		final boolean publicView = LoginView.class.equals(securedClass) || AccessDeniedView.class.equals(securedClass);

		// Always allow access to public views
		if (publicView) {
			return true;
		}

		// All other views require authentication
		if (!isUserLoggedIn()) {
			return false;
		}

		// Allow if no roles are required.
		Secured secured = AnnotationUtils.findAnnotation(securedClass, Secured.class);
		if (secured == null) {
			return true;
		}

		return true;
	}

	public static boolean isAccessGranted(Component component) {
		if (!UcmdbServices.getInstance().getUserServiceHandler().isSSOEnabled())
			return true;
		if (component != null) {
			Optional<String> OptionalKey = component.getId();
			if (OptionalKey != null && OptionalKey.isPresent()) {
				String key = OptionalKey.get();
				return isAccessGranted(key);
			}
		}
		return true;
	}

	public static boolean isAccessGranted(String key) {
		if (!UcmdbServices.getInstance().getUserServiceHandler().isSSOEnabled())
			return true;

		if (!checkAction(key))
			return false;

		return true;
	}

	public static void storeCurrentRoute() {
		String currentRoute = UI.getCurrent().getInternals().getActiveViewLocation().getPath();
		VaadinSession.getCurrent().setAttribute("previousRoute", currentRoute);
	}
}
