package com.nettom.ace.ucmdb.utils;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.toolbox.ua.ModuleEnum;
import com.mobinets.toolbox.ua.UserEvent;
import com.nettom.ace.ucmdb.domain.interceptor.UserServiceDelegate;

@Aspect
@Component
public class EventLogInterceptorAspect implements HasLogger {

	@Autowired
	private UserServiceDelegate nepUserService;

	@Pointcut("execution(* com.nettom.ace.ucmdb.domain.service..*(..))")
	public void serviceMethods() {
		System.out.println("service method");
	}

	public void afterReturningServiceMethod(JoinPoint joinPoint) {
		System.out.println("After successfully returning from service method");
		String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
 
		createUserEvent(methodName);
	}

	private void createUserEvent(String key) {
		if (key != null) {
			String username = AuthenticationUtils.getUserName();
			UserEvent event = new UserEvent(null, username, key + "_ACTION", null, null, null,
					ModuleEnum.NEP.name(), null, "NONE", null, null, null, new java.util.Date());
			try {
				nepUserService.createEvent(event);
			} catch (Exception e) {
				getLogger().error(e.getMessage(), e);
			}
		}
	}
}
