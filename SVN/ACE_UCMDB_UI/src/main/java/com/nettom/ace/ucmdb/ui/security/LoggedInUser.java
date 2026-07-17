/**
 * 
 */
package com.nettom.ace.ucmdb.ui.security;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

import javax.persistence.Transient;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserPermissionCache;

/**
 * @author majouz
 *
 */
public class LoggedInUser extends LoggedInUserInfo implements UserDetails {

	private Date lastCheckDate = new Date();
	
	
	public LoggedInUser(User user, UserPermissionCache userPermissionCache) {
		this(user, userPermissionCache, UUID.randomUUID().toString());
	}
	
	public LoggedInUser(User user, UserPermissionCache userPermissionCache, String uuid) {
		super(user, userPermissionCache, uuid);
	}

	public static LoggedInUser from(User user, UserPermissionCache userPermissionCache) {
		return new LoggedInUser(user, userPermissionCache);
	}
	
	public static LoggedInUser from(LoggedInUserInfo userInfo) {
		return new LoggedInUser(userInfo.getUser(), userInfo.getUserPermissionCache(), userInfo.getUuid());
	}

	
	public void setLastCheckDate(Date lastCheckDate) {
		this.lastCheckDate = lastCheckDate;
	}
	
	@Transient
	public Date getLastCheckDate() {
		return lastCheckDate;
	}
	
	@Override
	public Collection<GrantedAuthority> getAuthorities() {
		return null;
	}

	@Override
	public String getPassword() {
		return getUser().getPassword();
	}

	@Override
	public String getUsername() {
		return getUser().getUsername();
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return getUser().getUsername();
	}
	
	
}
