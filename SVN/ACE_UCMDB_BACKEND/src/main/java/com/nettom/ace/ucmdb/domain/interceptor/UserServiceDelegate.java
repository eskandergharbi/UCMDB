package com.nettom.ace.ucmdb.domain.interceptor;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.EventServiceDelegate;
import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.UserEvent;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class UserServiceDelegate extends EventServiceDelegate<UserEvent> {
	
	@Autowired
	public UserServiceDelegate(Environment env) {
		super((event) -> createUserEvent(event), env, UserServiceDelegate::toString);
	}

	public void createUserEvent(String key) {
		if (key != null) {
			String username = AuthenticationUtils.getUserName();
			UserEvent event = new UserEvent(null, username, key + "_ACTION", null, null, null,
					ModuleEnum.NEP.name(), null, "NONE", null, null, null, new Date());
			try {
				createEvent(event);
			} catch (Exception e) {
				getLogger().error(e.getMessage(), e);
			}
		}
	}

	private static void createUserEvent(UserEvent event) {
		try
		{
		UcmdbServiceProvider.getInstance().getUAServiceRestClient().createUserEvent(event);
			HasLogger.getLogger(UserServiceDelegate.class).info("Event TO BE SENT to UA: "+toString(event));
		}
		catch(Exception e)
		{
			throw new RuntimeException(e);
		}
	}

	private static String toString(UserEvent event) {
		return "[" + event.getUserName() + "], [" + event.getAction() + "]";
	}

}
