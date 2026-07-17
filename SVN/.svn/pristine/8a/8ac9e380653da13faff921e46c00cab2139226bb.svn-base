package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.catalog.EquipmentModelRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class EquipmentModelService
		extends UcmdbGenericEntityService<EquipmentModel, String, EquipmentModelRepository> {

	public EquipmentModel getEquipmentModelByDisplayName(String typeModel) {
 		return null;
	}
	
	@Autowired
	public EquipmentModelRepository invEquipmentModelRepository;

	public EquipmentModelRepository getRepository() {
		return invEquipmentModelRepository;
	}

	public EquipmentModel findByDisplayName(String name) {
		return getRepository().findByDisplayName(name);
	}
	@ToBeImplemented
	public EquipmentModel getEquipmentModelForNodeBoard(InvNode telecomNode, NodeBoard nodeBoard) {
		// TODO Auto-generated method stub
		return null;
	}

	public EquipmentModel getEquipmentModelForNodeBoard(InvNetworkElement telecomNode, NodeBoard nodeBoard) {
		// TODO Auto-generated method stub
		return null;
	}

}
