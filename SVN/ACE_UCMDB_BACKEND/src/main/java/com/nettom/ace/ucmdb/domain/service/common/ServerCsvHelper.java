package com.nettom.ace.ucmdb.domain.service.common;


import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.view.NetworkService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ServerCsvHelper {
	
	private Map<String/*ObjectId*/,ENodeB> enodeBMap;
	private Map<String, NodeB> nodeBMap;
	private Map<String, Bts> btsMap;
	private Map<String, GsmCell> gsmCellMap;
	private Map<String, ThreeGCell> threeGCellMap;
	
	private VersionService versionService;
	private String versionId;
	
	public ServerCsvHelper(NetworkService networkService,String versionId)
	{
		this.versionId = versionId;
		this.versionService = UcmdbServiceProvider.getInstance().getVersionService();
	}
	
	public void initParent(Class<?> clazz) {
		if(clazz == null)
			return;
		
		if(clazz == ENodeB.class)
		{
			enodeBMap = new HashMap<String, ENodeB>();
			for (ENodeB bean : versionService.getENodeBs(versionId))
				enodeBMap.put(bean.getObjectId(), bean);
		}
		
		else if(clazz == NodeB.class)
		{
			nodeBMap = new HashMap<String, NodeB>();
			for (NodeB bean : versionService.getNodeBs(versionId))
				nodeBMap.put(bean.getObjectId(), bean);
		}
		
		else if(clazz == Bts.class)
		{
			btsMap = new HashMap<String, Bts>();
			for (Bts bean : versionService.getBtss(versionId))
				btsMap.put(bean.getObjectId(), bean);
		}
		else if(clazz == GsmCell.class)
		{
			gsmCellMap = new HashMap<String, GsmCell>();
			for (GsmCell bean : versionService.getGsmCells())
				gsmCellMap.put(bean.getObjectId(), bean);
		}
		else if(clazz == ThreeGCell.class)
		{
			threeGCellMap = new HashMap<String, ThreeGCell>();
			for (ThreeGCell bean : versionService.getThreegCells())
				threeGCellMap.put(bean.getObjectId(), bean);
		}
	}
	
	public ENodeB getEnodeB(String objectId) {
		if(enodeBMap == null)
		{
			enodeBMap = new HashMap<String, ENodeB>();
			for (ENodeB bean : versionService.getENodeBs(versionId))
				enodeBMap.put(bean.getObjectId(), bean);
		}
		return enodeBMap.get(objectId);
	}
	
	public NodeB getNodeB(String objectId) {
		if(nodeBMap == null)
		{
			nodeBMap = new HashMap<String, NodeB>();
			for (NodeB bean : versionService.getNodeBs(versionId))
				nodeBMap.put(bean.getObjectId(), bean);
		}
		return nodeBMap.get(objectId);
	}
	
	public Bts getBts(String objectId) {
		if(btsMap == null)
		{
			btsMap = new HashMap<String, Bts>();
			for (Bts bean : versionService.getBtss(versionId))
				btsMap.put(bean.getObjectId(), bean);
		}
		return btsMap.get(objectId);
	}
	
	public GsmCell getGsmCell(String objectId) {
		if(gsmCellMap == null)
		{
			gsmCellMap = new HashMap<String, GsmCell>();
			for (GsmCell bean : versionService.getGsmCells())
				gsmCellMap.put(bean.getObjectId(), bean);
		}
		return gsmCellMap.get(objectId);
	}
	
	public ThreeGCell getThreegCell(String objetId) {
		if(threeGCellMap == null)
		{
			threeGCellMap = new HashMap<String, ThreeGCell>();
			for (ThreeGCell bean : versionService.getThreegCells())
				threeGCellMap.put(bean.getObjectId(), bean);
		}
		return threeGCellMap.get(objetId);
	}
	
}
