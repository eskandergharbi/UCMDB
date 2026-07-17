package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FnPreConnect;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.QFnPreConnect;
import com.nettom.ace.ucmdb.domain.repository.common.FnPreConnectRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class FnPreConnectService extends UcmdbGenericEntityService< FnPreConnect, String,  FnPreConnectRepository> {
	
	private static final Log log = LogFactory.getLog(FnPreConnect.class);
	public FnPreConnect saveOrUpdatePreconnect(FnPreConnect preconnect, String userName, String versionId) throws UcmdbException {
		try
		{
			log.info("Start Processing before Saving Preconnects");
			
			Boolean isNew = preconnect.getId() == null ? true : false;
			if(isNew)
				preconnect.setId(getIdStatic());
			
			log.info("Start saving " + preconnect);
			
			preconnect.setdType("PRECONNECT");
			
			return save(preconnect);
		}
		catch(Exception e)
		{
			throw new UcmdbException("Error while saving Preconnects  " + e.getMessage());
		}
	}
	
	public boolean getIdenticalPreconnect(FnPreConnect preconnect) throws Exception {
		List<FnPreConnect> preconnects =new ArrayList<>();
		
		
				
				BooleanExpression doesExists = QFnPreConnect.fnPreConnect.olt.eq(preconnect.getOlt()).and(QFnPreConnect.fnPreConnect.fdh.eq(preconnect.getFdh())).and(QFnPreConnect.fnPreConnect.ap.eq(preconnect.getAp()));
				
				if(preconnect.getApSplitterInfo() != null && !preconnect.getApSplitterInfo().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.apSplitterInfo.eq(preconnect.getApSplitterInfo()));
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.apSplitterInfo.isNull().or(QFnPreConnect.fnPreConnect.apSplitterInfo.isEmpty()));
				
				if(preconnect.getFtp() != null && !preconnect.getFtp().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.ftp.eq(preconnect.getFtp()));
				
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.ftp.isNull().or(QFnPreConnect.fnPreConnect.ftp.isEmpty()));
				
				if(preconnect.getAtb() != null && !preconnect.getAtb().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.atb.eq(preconnect.getAtb()));
				
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.atb.isNull().or(QFnPreConnect.fnPreConnect.atb.isEmpty()));
				
				if(preconnect.getBuildingName() != null && !preconnect.getBuildingName().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.buildingName.eq(preconnect.getBuildingName()));
				
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.buildingName.isNull().or(QFnPreConnect.fnPreConnect.buildingName.isEmpty()));
				
				if(preconnect.getBuildingNo() != null && !preconnect.getBuildingNo().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.buildingNo.eq(preconnect.getBuildingNo()));
				
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.buildingNo.isNull().or(QFnPreConnect.fnPreConnect.buildingNo.isEmpty()));
				
				if(preconnect.getFloorNo() != null && !preconnect.getFloorNo().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.floorNo.eq(preconnect.getFloorNo()));
				
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.floorNo.isNull().or(QFnPreConnect.fnPreConnect.floorNo.isEmpty()));
				
				if(preconnect.getFlatNo() != null && !preconnect.getFlatNo().trim().isEmpty())
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.flatNo.eq(preconnect.getFlatNo()));
				
				else
					doesExists = doesExists.and(QFnPreConnect.fnPreConnect.flatNo.isNull().or(QFnPreConnect.fnPreConnect.flatNo.isEmpty()));
				
				preconnects= findAnyMatching(doesExists);
			
			if(preconnects != null && !preconnects.isEmpty())
				return true;
			
			return false;
		
	}
	
}

