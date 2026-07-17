package com.nettom.ace.ucmdb.utils;

import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.User;

public class AuthenticationUtils {


	public static String getUserName() {
		SecurityContext securityContext =SecurityContextHolder.getContext() ;
		if(securityContext != null && securityContext.getAuthentication() != null && securityContext.getAuthentication().getPrincipal() != null)
		{
			Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(principal instanceof  LoggedInUserInfo){
				return ((LoggedInUserInfo) principal).getUser().getUsername();
			}
		}
		return null;
	}
 
	public static LoggedInUserInfo getLoggedInUser( ) {
		SecurityContext securityContext =SecurityContextHolder.getContext() ;
		if(securityContext != null && securityContext.getAuthentication() != null && securityContext.getAuthentication().getPrincipal() != null)
		{
			Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(principal instanceof  LoggedInUserInfo){
				return ((LoggedInUserInfo) principal);
			}
		}
		return null;
	}
	public static String getUserDispayName() {
		Object principal = null;
			if (SecurityContextHolder.getContext().getAuthentication() != null
					&& SecurityContextHolder.getContext().getAuthentication().getPrincipal() != null) {
				principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				if (principal instanceof LoggedInUserInfo) {
					LoggedInUserInfo user = (LoggedInUserInfo) principal;
					String username=user.getUserDispayName();
					return username;
				}
			}
			return null;
		}
 public static User getUAUser() {
		SecurityContext securityContext =SecurityContextHolder.getContext() ;

		if(securityContext != null && securityContext.getAuthentication() != null && securityContext.getAuthentication().getPrincipal() != null)
		{
			Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(principal instanceof  LoggedInUserInfo){
				return ((LoggedInUserInfo) principal).getUser();
			}
		}
		return null;
	}
	public static User getUAUser(SecurityContext securityContext) {
		if(securityContext != null && securityContext.getAuthentication() != null && securityContext.getAuthentication().getPrincipal() != null)
		{
			Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(principal instanceof  LoggedInUserInfo){
				return ((LoggedInUserInfo) principal).getUser();
			}
		}
		return null;
	}
}
