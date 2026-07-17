package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.InstanceType;

public interface EntryWithInstanceType {

	InstanceType getTransientInstanceType();

	void setTransientInstanceType(InstanceType instanceType);

}
