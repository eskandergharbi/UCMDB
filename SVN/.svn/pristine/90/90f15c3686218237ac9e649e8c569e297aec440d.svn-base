package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.QPgwType;
import com.nettom.ace.ucmdb.domain.model.network.Pgw;
import com.nettom.ace.ucmdb.domain.repository.catalog.PgwTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class PgwTypeService extends UcmdbGenericEntityService<PgwType, String, PgwTypeRepository> {
	
	public void validateAndCorrectPgwValuesBasedOnCatalog(Pgw pgwBean)throws UcmdbWarning {
		
		PgwType pgwTypeBean = null;
		if(pgwBean.getId() != null) {
			
			try {
				pgwTypeBean = loadById(pgwBean.getPgwType());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
			
			if(pgwTypeBean == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "pgwtype"));
			}
		}
	
		
		StringBuffer buffer = new StringBuffer();
		
		Set<String> attributes = new HashSet<String>();
		if(pgwBean.getMaxNbThroughput()!= null)
		{
			if(pgwTypeBean.getMaxNbThroughput() != null && pgwTypeBean.getMaxNbThroughput() < pgwBean.getMaxNbThroughput())
			{
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog", pgwBean.getMaxNbThroughput(), "Max # Throughput (Kbps)",
				        pgwTypeBean.getMaxNbThroughput()));
				attributes.add("maxNbThroughput");
				pgwBean.setMaxNbThroughput(pgwTypeBean.getMaxNbThroughput());
				buffer.append("\n");
			}
		}
		else
		{
			try {
				pgwBean.setMaxNbThroughput(pgwTypeBean.getMaxNbThroughput());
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
	
	public PgwType findPgwTypeByName(String name) {
		return findAnyMatching(QPgwType.pgwType.name.eq(name)).stream().findAny().orElse(null);
	}
}
