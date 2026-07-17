package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.network.Hlr;
import com.nettom.ace.ucmdb.domain.repository.catalog.HlrTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class HlrTypeService extends UcmdbGenericEntityService<HlrType, String, HlrTypeRepository> {
	
	
	public void validateAndCorrectHlrValuesBasedOnCatalog(Hlr hlrBean)throws UcmdbWarning {

		HlrType hlrTypeBean = null;
		try {
			hlrTypeBean = loadById(hlrBean.getType());
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}
		
		StringBuffer buffer = new StringBuffer();
		
		Set<String> attributes = new HashSet<String>();
		if(hlrBean.getMaxNbSubscribers()!= null )
		{
			if(hlrTypeBean.getMaxNbSubscribers() != null && hlrTypeBean.getMaxNbSubscribers() < hlrBean.getMaxNbSubscribers())
			{
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog", hlrBean.getMaxNbSubscribers(), "Max # Subscribers",
				        hlrTypeBean.getMaxNbSubscribers()));
				attributes.add("maxNbSubscribers");
				hlrBean.setMaxNbSubscribers(hlrTypeBean.getMaxNbSubscribers());
				buffer.append("\n");
			}
		}
		else {
			try {
				hlrBean.setMaxNbSubscribers(hlrTypeBean.getMaxNbSubscribers());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}
		
		if(buffer.length() != 0)
		{
			UcmdbWarning nptWarning = new UcmdbWarning(buffer.toString(),attributes);
			throw nptWarning;
		}
		
	}

	public HlrType findByName(String name) {
		return getRepository().findByName(name);
	}
	
}
