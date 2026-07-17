package com.nettom.ace.ucmdb.domain.model.network.passiveelement;


public class BooleanAttribute extends AttributeType {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	@Override
	public String getQualifiedName() {
		return "Boolean";
	}
	
	@Override
	public Class<?> getEquivalentJavaClass() {
		return Boolean.class;
	}
}
