package com.nettom.ace.ucmdb.user.service.rmi;

import java.util.List;

import com.mobinets.nep.ua.api.UAServiceRmi;
import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserEvent;
import com.nettom.ace.ucmdb.user.service.NepUserService;

public class NepUserServiceRmi implements NepUserService{

	private UAServiceRmi uaService;

	public NepUserServiceRmi(UAServiceRmi uaService) {
		this.uaService = uaService;
	}

	@Override
	public LoggedInUserInfo login(String userName, String password, ModuleEnum module) {
		return uaService.gatewayLogin(userName, password, module);
	}
	
	@Override
	public void logout(String username) {
		uaService.logout(username);
	}

	@Override
	public void createUserEvent(UserEvent userEvent) {
		uaService.createUserEvent(userEvent);
	}

	@Override
	public User getUserByUsername(String username) {
		return uaService.getUserByUsername(username);
	}

	@Override
	public List<Group> getGroupsByUser(String userId) {
		return uaService.getGroupsByUser(userId);
	}

	@Override
	public List<User> getUsersByGroupName(String groupName) {
		return uaService.gatewayGetUsersByGroupName(groupName);
	}
	
	@Override
	public List<Group> getGroupsByModule(ModuleEnum moduleEnum) {
		return uaService.gatewayGetGroupsByModule(moduleEnum);
	}
}
