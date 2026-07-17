package com.nettom.ace.ucmdb.user.service;

import com.mobinets.nep.ua.api.UAServiceRmi;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleAccessEnum;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserPermissionCache;

public class NepUserServiceRest {
	
	private UAServiceRmi uaService;
	
	public void setUaService(UAServiceRmi uaService) {
		this.uaService = uaService;
	}

	public LoggedInUserInfo login(String username, String password, ModuleEnum module) {
		return uaService.login(username, password, module);
	}

	public void logout(String username) {
		uaService.logout(username);
	}

	public ModuleAccessEnum getUserRoleForModule(String username, ModuleEnum module) {
		return uaService.getUserRoleForModule(username, module);
	}

	public User getUserByUsername(String username) {
		return uaService.getUserByUsername(username);
	}

	public UserPermissionCache getUserPermissionCache(User user) {
		return uaService.getUserPermissionCache(user);
	}

	public UAServiceRmi getUaService() {
		return uaService;
	}
}