package com.nettom.ace.ucmdb.config.history;

import java.io.Serializable;
import java.util.Arrays;

import org.hibernate.type.Type;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.nettom.ace.history.interceptor.HistoryInterceptor;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Component
public class UcmdbHistoryInterceptor extends HistoryInterceptor{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public boolean onFlushDirty(Object entity, Serializable id, Object[] currentState, Object[] previousState,
			String[] propertyNames, Type[] types) {
		if(entity != null && entity instanceof Followed)
		{
			setValue((Followed) entity, currentState, propertyNames);
		}
		return super.onFlushDirty(entity, id, currentState, previousState, propertyNames, types);
	}
	
	@Override
	public boolean onSave(Object entity, Serializable id, Object[] state, String[] propertyNames, Type[] types) {
 		
		if(entity instanceof Followed)
		{
			setValue((Followed) entity, state, propertyNames);
		}
		return super.onSave(entity, id, state, propertyNames, types);
	}
	/**
	 * Preparing statement attribute
	 * 
	 * @param currentState
	 * @param propertyNames
	 */
	private void setValue(Followed f, Object[] currentState, String[] propertyNames) {
		int indexOfChangeBy = Arrays.asList(propertyNames).indexOf("changedby");
		Object principal = null;
		if(SecurityContextHolder.getContext().getAuthentication() != null && SecurityContextHolder.getContext().getAuthentication().getPrincipal() != null)
		{
			principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		}
		else
		{
			getLogger().error("Unknown user system could not identified \"changedby\",\"netStatus\" ");
		}
		
		if(indexOfChangeBy >= 0 && principal != null)
		{
			f.setChangedby(SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString());
			currentState[indexOfChangeBy] = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
		}
		
	}

}
