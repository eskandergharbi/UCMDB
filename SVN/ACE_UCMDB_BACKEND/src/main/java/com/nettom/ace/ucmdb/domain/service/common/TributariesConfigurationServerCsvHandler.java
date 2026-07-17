package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;

public class TributariesConfigurationServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(TributariesConfigurationServerCsvHandler.class);

	private TransmissionLinkService transmissionLinkService;
	
	private int updatedTraffic = 0;
	
	private Map<String, TransmissionLink> linksByObjectId;
	private Map<TransmissionLink, Map<String, CircuitInfo>> linkCircuitInfos;
	
	public TributariesConfigurationServerCsvHandler(Attribute[] attribute, String versionId, TransmissionLinkService transmissionLinkService) {
		super(attribute, versionId);
		this.transmissionLinkService = transmissionLinkService;
		
		linksByObjectId = new HashMap<String, TransmissionLink>();
		for(TransmissionLink link: transmissionLinkService.findAll()){
			linksByObjectId.put(link.getObjectId(), link);
		}
		linkCircuitInfos = new HashMap<TransmissionLink, Map<String,CircuitInfo>>();
	}
	
//	@Override
//	public void line(Object object, int lineNumber) {
//		String[] cols =  new String[0];
//		if(object instanceof ElementTributary){
//			 cols = buildValues((ElementTributary)object);
//		}
//		line(cols, lineNumber);
//	}
	
	
//	protected String[] buildValues(ElementTributary element){
//		String[] cols = new String[4];
//		
//		cols[0] = strValue(element.getTransmissionLink());
//		cols[1] = strValue(element.getTrafficName());
//		cols[2] = strValue(element.getTributary());
//		cols[3] = strValue(element.getPortType());
//
//		
//		if(attribute == null || attribute.length == 0){
//			attribute = new Attribute[4];
//			for(int i=0; i<attribute.length;i++){
//				attribute[i] = new Attribute("");
//				attribute[i].setCol(i);
//			}
//		}
//		
//		return cols;
//	}
//	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		if(_lineNumber == 1 && ignoreHeader)
			return;
		
		String trLink, trafficName, portType;
		String trib;
		
		try
		{
			trLink = _cols[attribute[0].getCol()];
			trafficName = _cols[attribute[1].getCol()].trim();
			trib = _cols[attribute[2].getCol()];
			portType = _cols[attribute[3].getCol()];
			
			TransmissionLink link = null;
			
			if(trLink!=null)
				link = linksByObjectId.get(trLink.trim());
			
			if(link == null){
//				buffer.append(I18nManager.getTextParam("exception.tributariesConf.linkNotFound", _lineNumber));
				return;
			}
			
			if(trib == null || trib.trim().length()==0){
//				buffer.append(I18nManager.getTextParam("exception.tributariesConf.tribValue", _lineNumber));
				return;
			}
			
			if(portType == null 
					|| (!portType.trim().equalsIgnoreCase(VCMapping.VC12.toString())
					&& !portType.trim().equalsIgnoreCase(VCMapping.VC4.toString())
					&& !portType.trim().equalsIgnoreCase(VCMapping.VC3.toString())
					&& !portType.trim().equalsIgnoreCase(TrafficType.E1.toString())
					&& !portType.trim().equalsIgnoreCase(TrafficType.ETH.toString()))){
//				buffer.append(I18nManager.getTextParam("exception.tributariesConf.portType", _lineNumber));
				return;
			}
			trib = trib.trim();
			portType = portType.trim();
			
			
			Map<String, CircuitInfo> linkCircuits = linkCircuitInfos.get(link);
			if(linkCircuits == null){
				linkCircuits = new HashMap<String, CircuitInfo>();
				linkCircuitInfos.put(link, linkCircuits);
			}
			
			CircuitInfo info = linkCircuits.get(trafficName);
			if(info == null)
			{
				info = new CircuitInfo(trafficName);
				linkCircuits.put(trafficName, info);
			}
			
			TributaryConf conf = new TributaryConf(portType, trib);
			info.tribMap.put(conf.getKey(), conf);
		}
		catch(Exception e)
		{
			e.printStackTrace();
//			buffer.append(I18nManager.getTextParam("exception.line.tributary.numeric", _lineNumber));
		}
	}
	
	/*private boolean checkTribAndType(String trib, String type){
		try{
		if(type.equalsIgnoreCase(TrafficType.E1.toString()) || type.equalsIgnoreCase(TrafficType.ETH.toString()) || type.equalsIgnoreCase(VCMapping.VC12.toString()))
			Integer.valueOf(trib.trim());
		else if(type.equalsIgnoreCase(VCMapping.VC3.toString()))
		{
			String[] vcs = trib.trim().split(":");
			String vc1 = vcs[0];
			String vc2 = vcs[1];
			Integer.valueOf(vc1);
			Integer.valueOf(vc2);
		}
		}catch(Exception e){
			//TODO generate error
			return false;
		}
		return true;
	}*/
	public void endDocument() {
		
		try
		{
			
			
		}
		catch(Exception e)
		{
			log.error(e);
//			throw new NptRuntimeException(new NptException(e));
		}
		
		//buffer.append("\n" + I18nManager.getTextParam("exception.tributariesConf.importedsuccessfully", updatedTraffic));
		
		//if(buffer.length() > 0)
		//	throw new NptRuntimeException(new NptWarning(buffer.toString(), null));
	}
	
//	public List<NodeMappingOnLink> getNodeMappingOnLink(){
//		List<NodeMappingOnLink> results = new ArrayList<NodeMappingOnLink>();
//		for(TransmissionLink link: linkCircuitInfos.keySet()){
//			for(CircuitInfo circuitInfo: linkCircuitInfos.get(link).values()){
//				for (TributaryConf trib : circuitInfo.tribMap.values())
//				{
//					String realTrib = TrafficUnit.getTribFromCaption(trib.trib, link);
//					TransmissionMode mode = TransmissionMode.E1;
//					if(trib.portInfo.equals(VCMapping.VC3.toString()))
//						mode = TransmissionMode.E3;
//					else if(trib.portInfo.equals(VCMapping.VC4.toString()))
//						mode = TransmissionMode.E4;
//					else if(trib.portInfo.equals(TrafficType.ETH.toString()))
//						mode = TransmissionMode.ETHERNET;
//					
//					NodeMappingOnLink nodeLink = trafficManager.getNodeLinkMappingInfo(realTrib, circuitInfo.circuitName, link.getObjectId(), mode.toString());
//				    if(nodeLink!=null)
//				    	results.add(nodeLink);
//				}
//			}
//		}
//		return results;
//	}
	
//	public StringBuffer getError(){
//		return buffer;
//	}
//	
//
//	public ImporterResult getHandlerResult() {
//		ImporterResult result = new ImporterResult();
//		result.setResultList(this.getNodeMappingOnLink());
//		result.setErrorBuffer(getError());
//		return result;
//	}
		
	class CircuitInfo {
		String circuitName;
		Map<String, TributaryConf> tribMap;
		
		public CircuitInfo(String circuitName){
			this.circuitName = circuitName;
			tribMap = new HashMap<String, TributaryConf>();
		}
	}
	class TributaryConf {
		
		String portInfo;
		String trib;
		
		public TributaryConf(String portInfo, String trib) {
			super();
			this.portInfo = portInfo;
			this.trib = trib;
		}
		
		public String getKey(){
			return portInfo+"-"+trib;
		}
		
	}
}
