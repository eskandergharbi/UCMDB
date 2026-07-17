package com.nettom.ace.ucmdb.domain.model.entity;

import java.io.Serializable;

public abstract class EntityForMap<ID extends Serializable> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	final ID id;
	
	/**
	 * 
	 */
	public EntityForMap(ID id) {
		this.id = id;
	}
	
	public ID getId() {
		return id;
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj == null)
			return false;
		
		else if (obj == this)
			return true;
		
		else if(obj instanceof EntityForMap)
		{
			EntityForMap<?> entity = (EntityForMap<?>) obj;
			
			if(entity.getId() != null)
				return entity.getId().equals(this.id);
			else if( getId() == null)
				return super.equals(obj);
			else
				return false;
		}
		else
			return false;
	}
	
	@Override
	public int hashCode() {
		if(id == null)
			return 0;		
		return id.hashCode();
	}

}

