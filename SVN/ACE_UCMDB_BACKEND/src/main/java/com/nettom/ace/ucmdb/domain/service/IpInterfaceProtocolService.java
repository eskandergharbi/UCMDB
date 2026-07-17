package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IpInterfaceProtocol;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.IpInterfaceProtocolRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IpInterfaceProtocolService extends UcmdbGenericEntityService<IpInterfaceProtocol, String, IpInterfaceProtocolRepository>{
	
	@Autowired
	private IsisInterfaceConfigurationService isisInterfaceConfigurationService;
	
	public void deleteIpInterfaceProtocolByInterfaceId(InvNode telecomNode, String nepInterfaceId, String versionId) throws UcmdbException {
		String errorMessage = "";
		Category cat = null;
		if(telecomNode.getId() == null || telecomNode.getId().isEmpty())
		{
			errorMessage = UcmdbI18nManager.getText("exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}
		
		if(nepInterfaceId == null || nepInterfaceId.isEmpty())
		{
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}
		
		if(!errorMessage.isEmpty())
		{
			
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}
		
		try
		{
			List<HsrpRecord> records = UcmdbServiceProvider.getInstance().getHsrpRecordService().findByVersionIdAndNepInterfaceId(versionId,nepInterfaceId);
			for (HsrpRecord hsrpRecord : records)
			{
				UcmdbServiceProvider.getInstance().getHsrpRecordService().deleteHsrpRecord(nepInterfaceId, hsrpRecord.getHsrpGroup(), versionId);
			}
		}
		catch(UcmdbException e)
		{
			errorMessage += "\n" + e.getMessage();
			getLogger().error(e.getMessage());
		}
		
		List<Vrf> records = new ArrayList<>(UcmdbServiceProvider.getInstance().getVrfService().findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId));
		for (Vrf vrf : records) {
			UcmdbServiceProvider.getInstance().getVrfService().delete(vrf);
		}
		
		try
		{
			Ospf ospf = UcmdbServiceProvider.getInstance().getOspfService().findByNepInterfaceId(versionId,nepInterfaceId);
			if(ospf != null)
				 UcmdbServiceProvider.getInstance().getOspfService().deleteOspf(telecomNode.getId(), nepInterfaceId, versionId, telecomNode.getNodeType());
			
		}
		catch(UcmdbException e)
		{
			errorMessage += "\n" + e.getMessage();
			getLogger().error(e.getMessage());
		}
		
		IsisInterfaceConfiguration isis = isisInterfaceConfigurationService.findIsisInterfaceByNepInterfaceIdAndVersionId(nepInterfaceId, versionId);
		if(isis != null)
			isisInterfaceConfigurationService.deleteIsisInterfaceConfiguration(nepInterfaceId, versionId);
		if(!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);
	}
}
