package com.nettom.ace.ucmdb.domain.model;

import com.querydsl.core.annotations.QuerySupertype;

@QuerySupertype
public abstract class NptObjectImpl<T> implements NptObject<T>, Cloneable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	
	
	
	public abstract String getID_NPT();
	
	
	@Override
	public String toString() {
		return getNptName();
	}
	
	@Override
	public Object clone() {
		
		try
		{
			return super.clone();
		}
		catch(CloneNotSupportedException e)
		{
			return null;
		}
	}
	
	@Override
	public int compareTo(Object o) {
		
		return toString().compareTo(o.toString());
	}
	
	@Override
	public int hashCode() {
		
		if(getID_NPT() == null)
			return 0;
		return getID_NPT().hashCode();
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj == null)
			return false;
		
		else if (obj == this)
			return true;
		
		else if(obj instanceof NptObjectImpl<?>)
		{
			NptObjectImpl<?> nepObject = (NptObjectImpl<?>) obj;
			
			if(nepObject.getID_NPT() != null)
				return nepObject.getID_NPT().equals(getID_NPT());
			else if( getID_NPT() == null)
				return super.equals(obj);
			else
				return false;
		}
		else
			return false;
	}
	
}

