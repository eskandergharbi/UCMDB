package com.nettom.ace.ucmdb.domain.utils;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.mobinets.toolbox.ua.User;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;

public class SecurityUtils {

	public static User getUser(SecurityContext securityContext){
		if(securityContext != null && securityContext.getAuthentication() != null && securityContext.getAuthentication().getPrincipal() != null)
		{
			Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(principal instanceof User){
				return (User) principal;
			}
		}
		return null;
	}
	
	@ToBeImplemented
	public static boolean isRestrictedToEdit(String attributeName, User appuser) {
		return true;
	}
}
