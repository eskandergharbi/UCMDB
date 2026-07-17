package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

public class TextAttribute extends AttributeType {

	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	@Override
	public String getQualifiedName() {
		return "Text";
	}
	
	@Override
	public Class<?> getEquivalentJavaClass() {
		return String.class;
	}
}
