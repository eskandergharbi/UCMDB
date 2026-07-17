package com.nettom.ace.ucmdb.ui.security;

import java.io.IOException;
import java.io.InputStream;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;

import com.mobinets.toolbox.ua.ActionEnum;
import com.mobinets.toolbox.ua.InterceptionCache;
import com.mobinets.toolbox.ua.InterceptionOperation;
import com.mobinets.toolbox.ua.InterceptionUtils;
import com.mobinets.toolbox.ua.UaConstants;

public abstract class UcmdbClientActionInterceptor {
	
	private static Logger log = Logger.getLogger(UcmdbClientActionInterceptor.class);
	
	static InterceptionCache defaultInterceptionCache = new InterceptionCache(UaConstants.DESKTOP_CLIENT_SYSTEM);
	
	@Autowired
	public UcmdbClientActionInterceptor(Object interceptedObject) {
//		super(interceptedObject);
		super();
	}
	
	public static InterceptionCache getDefaultInterceptionCache() {
		return defaultInterceptionCache;
	}
	
	static
	{
		//loading the interception data from the the csv resource
		InputStream in = null;
		try
		{
			in = new ClassPathResource("ucmdb-action-behavior.csv").getInputStream();
			InterceptionUtils.loadFromCsv(in, defaultInterceptionCache);
		}
		catch(IOException e)
		{
			log.warn(e);
		}
		finally {
			try {if(in != null) in.close();}catch(Exception e) {}
		}
	}
	
//	@Override
//	protected PermissionItem getPermissionItem() {
//		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		RmiExchangedUserAction exchangedUserAction = (RmiExchangedUserAction) principal;
//		return exchangedUserAction.getPermissionItem();
//	}
//	
//	@Override
//	protected String getUsername() {
//		String username = "";
//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		if(authentication != null && authentication.getPrincipal() != null)
//		{
//			username = authentication.getPrincipal().toString();
//		}
//		return username;
//	}
//	
//	@Override
//	protected UserPermissionCache getPermissionCache() {
//		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//		Appuser user = (Appuser) authentication.getPrincipal();
//		return user.getPermissionCache();
//	}
//	
//	@Override
//	protected void showError(NptException e1) {
//		NptOptionPane.showErrorMessage(e1.getMessage());
//	}
//	
//	@Override
//	protected void afterResolveAction() {
//		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		RmiExchangedUserAction exchangedUserAction = (RmiExchangedUserAction) principal;
//		exchangedUserAction.setAction(action);
//		exchangedUserAction.setModule(getModule());
//	}
//	
//	@Override
//	protected void afterValidateAction() {
//		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		RmiExchangedUserAction exchangedUserAction = (RmiExchangedUserAction) principal;
//		exchangedUserAction.setPermissionItem(null);
//	}
//	
//	@Override
//	protected String getAndCacheIdForUserEvent() {
//		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		RmiExchangedUserAction exchangedUserAction = (RmiExchangedUserAction) principal;
//		String actionId = IdGenerator.generateGUID();
//		exchangedUserAction.setActionId(actionId);
//		return actionId;
//	}
//	
//	@Override
//	protected boolean isCachedActionIdValidToBeUsedNext() {
//		Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		RmiExchangedUserAction exchangedUserAction = (RmiExchangedUserAction) principal;
//		String storedAlreadyInSpringContextHolder = exchangedUserAction.getActionId();
//		return cachedActionIdToBeUsedNext != null && cachedActionIdToBeUsedNext.equals(storedAlreadyInSpringContextHolder);
//	}
//	
//	@Override
//	protected InterceptionCache getInterceptionCache() {
//		return getDefaultInterceptionCache();
//	}
	
	public static ActionEnum resolveAction(String key) {
		InterceptionOperation operation = defaultInterceptionCache.getInterceptionOperation(key, null);
		if(operation != null)
		{
			ActionEnum res = operation.getAction();
			res.setToBeValidated(operation.isToValidateAction());
			return res;
		}
		return null;
	}
}
