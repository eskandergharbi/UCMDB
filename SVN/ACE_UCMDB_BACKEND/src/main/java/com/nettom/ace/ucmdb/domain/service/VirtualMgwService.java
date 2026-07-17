package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.Mgw;
import com.nettom.ace.ucmdb.domain.model.network.VirtualMgw;
import com.nettom.ace.ucmdb.domain.repository.version.VirtualMgwRepository;

@Service
public class VirtualMgwService extends UcmdbGenericEntityService<VirtualMgw, String, VirtualMgwRepository>{
	
	public void saveVirtualMgws(Map<String, VirtualMgw> virtualMgws, Map<String, VirtualMgw> oldVirtualMgwMap, Mgw bean) {
		
		Map<String, VirtualMgw> newVirtualMgwMap = new HashMap<String, VirtualMgw>();
		for (String virtualMgw : virtualMgws.keySet())
		{
			VirtualMgw newVirtualMgw = oldVirtualMgwMap.get(virtualMgw);
			if(newVirtualMgw == null)
			{
				newVirtualMgw = new VirtualMgw();
//				newVirtualMgw.setId(NptIDGenerator.generateUUID());
				newVirtualMgw.setId(generateId(newVirtualMgw));

				newVirtualMgw.setValue(virtualMgw);
				newVirtualMgw.setMgw(bean.getId());
			}
			newVirtualMgwMap.put(virtualMgw, newVirtualMgw);
		}
//		for (String oldVirtualMgw : oldVirtualMgwMap.keySet())
//		{
//			if(!newVirtualMgwMap.containsKey(oldVirtualMgw))
//			{
//				getDeletePersister().addVirtualMgw(oldVirtualMgwMap.get(oldVirtualMgw));
//			}
//		}
//		
//		for (VirtualMgw virtualMgw : newVirtualMgwMap.values())
//		{
//			getAddPersister().addVirtualMgw(virtualMgw);
//		}
//		
//		bean.setVirtualMgwMap(newVirtualMgwMap);
	}

}
