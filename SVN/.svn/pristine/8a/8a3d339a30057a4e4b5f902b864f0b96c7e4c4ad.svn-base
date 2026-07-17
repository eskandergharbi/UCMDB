package com.nettom.ace.ucmdb.user.service;

import java.util.List;

import com.mobinets.toolbox.ua.Group;
import com.mobinets.toolbox.ua.LoggedInUserInfo;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.User;
import com.mobinets.toolbox.ua.UserEvent;

public interface NepUserService {

	LoggedInUserInfo login(String userName, String password, ModuleEnum module);
	
	void logout(String username);

	void createUserEvent(UserEvent userEvent);

	User getUserByUsername(String username);

	List<Group> getGroupsByUser(String userId);

	List<User> getUsersByGroupName(String groupName);
	
	List<Group> getGroupsByModule(ModuleEnum moduleEnum);

}
