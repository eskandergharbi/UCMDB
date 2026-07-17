package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.network.Hss;
import com.nettom.ace.ucmdb.domain.repository.catalog.HssTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class HssTypeService extends UcmdbGenericEntityService<HssType, String, HssTypeRepository> {
	
	
public void validateAndCorrectHssValuesBasedOnCatalog(Hss hssBean) throws UcmdbWarning {
		
		
		HssType hssTypeBean = null;
		try {
			hssTypeBean = loadById(hssBean.getType());
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}
		
		StringBuffer buffer = new StringBuffer();
		
		Set<String> attributes = new HashSet<String>();
		if(hssBean.getMaxNbSubscribers()!= null)
		{
			if(hssTypeBean.getMaxNbSubscribers() != null && hssTypeBean.getMaxNbSubscribers() < hssBean.getMaxNbSubscribers())
			{
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog", hssBean.getMaxNbSubscribers(), "Maximum # Subscribers",
				        hssTypeBean.getMaxNbSubscribers()));
				attributes.add("MaxNbSubscribers");
				hssBean.setMaxNbSubscribers(hssTypeBean.getMaxNbSubscribers());
				buffer.append("\n");
			}
		}
		else {
			try {
				hssBean.setMaxNbSubscribers(hssTypeBean.getMaxNbSubscribers());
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

	public HssType findByName(String name) {
		return getRepository().findByName(name);
	}
	
}
