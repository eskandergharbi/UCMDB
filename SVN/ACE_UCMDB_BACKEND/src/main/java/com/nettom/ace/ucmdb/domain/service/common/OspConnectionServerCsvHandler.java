package com.nettom.ace.ucmdb.domain.service.common;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.dwdm.ActivePort;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumperingEnums.OspJumperingSide;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumperingEnums.OspJumperingType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPort;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@SuppressWarnings("rawtypes")
public class OspConnectionServerCsvHandler extends ServerCsvHandler {
	
	private static final Log log = LogFactory.getLog(OspConnectionServerCsvHandler.class);
	
	List<CopperPort> copperPorts=new ArrayList<CopperPort>();
	
	List<FiberPort> fiberPorts=new ArrayList<FiberPort>();
	
	List<ActivePort> activePorts=new ArrayList<ActivePort>();
	public OspConnectionServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	
	}
	
	@Override
	public void startDocument() {
		
		super.startDocument();
		
		
	}
	
	
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			
			//element1 Id
			String element1Id = valueTab[0];
			//element1 type
			String element1Type = valueTab[1];
			//element1 key
			String element1Key = valueTab[2];
			//element1 side
			String element1Side = valueTab[3];
			//element2 Id
			String element2Id = valueTab[4];
			//element2 type
			String element2Type = valueTab[5];
			//element2 key
			String element2Key = valueTab[6];
			//element2 side
			String element2Side = valueTab[7];
			//Main Pair Status
			String mPairStatus = valueTab[8];
			//Secondary Pair Status
			String sPairStatus = valueTab[9];
			//info
			String info = valueTab[10];
			//changed by
			String changeBy = valueTab[11];
			//changed Date
			String changeDateStr = valueTab[12];
			
			if(element1Id == null || element1Id.isEmpty() || element2Id == null || element2Id.isEmpty() || element1Type == null || element1Type.isEmpty() || element2Type == null
			        || element2Type.isEmpty())
			{
				addError("exception.osp.jumpering.missing.mandatoryFields" +_lineNumber, NeTypes.OSP_JUMPERING, Category.MISSING_MANDATAROY_ATTRIBUTES);
				return;
			}
			
			StringBuffer ospConnection = new StringBuffer();
			ospConnection.append("[Connection: ");
			ospConnection.append("NE1: ").append(element1Id);
			ospConnection.append(" Port1: ").append(element1Key);
			ospConnection.append(" NE2: ").append(element2Id);
			ospConnection.append(" Port2: ").append(element2Key).append("]");
			
			OspJumperingType element1JumperingType;
			try
			{
				element1JumperingType = OspJumperingType.valueOf(element1Type);
			}
			catch(Exception e)
			{
				addError( "exception.osp.jumpering.invalid.elementType"+" "+ospConnection.toString()+" "+ element1Type+" "+ element1Id +" "+_lineNumber, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
				return;
			}
			
			InvNetworkElement ne = findNe(element1JumperingType, element1Id);
			if(ne == null)
			{
				addError("exception.osp.jumpering.ne_not_found"+" "+ospConnection.toString()+" "+element1Type +" "+element1Id +" "+_lineNumber, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT );
				return;
			}
			
			OspPort port1 = findPort(ne, element1Key);
			
			if(port1 == null)
			{
				addError("exception.osp.jumpering.port_not_found" +" "+ospConnection.toString() +" "+element1Type +" "+ element1Id +" "+element1Key +" "+_lineNumber, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
				return;
			}
			
			OspJumperingType element2JumperingType;
			try
			{
				element2JumperingType = OspJumperingType.valueOf(element2Type);
			}
			catch(Exception e)
			{
				addError( "exception.osp.jumpering.invalid.elementType "+ ospConnection.toString()+" "+ element2Type+" "+ element2Id+" "+ _lineNumber, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
				return;
			}
			
			InvNetworkElement ne2 = findNe(element2JumperingType, element2Id);
			if(ne2 == null)
			{
				addError("exception.osp.jumpering.ne_not_found "+ ospConnection.toString() +" "+element2Type+" "+ element2Id +" "+_lineNumber, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
				return;
			}
			
			OspPort port2 = (element2Key == null || element2Key.trim().isEmpty()) && MTATypeCategory.OLT.equals(ne.getTypeCategory())
			        ? findPortWithNoOspConnection(versionId, ne2, port -> port.getPortKey().toLowerCase().contains("front")) : findPort(ne2, element2Key);
			
			if(port2 == null)
			{
				addError("exception.osp.jumpering.port_not_found"+" "+ ospConnection.toString()+" "+element2Type+" "+ element2Id+" "+ element2Key +" "+_lineNumber, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
				return;
			}
			
			OspJumperingSide element1JumperingSide = OspJumperingSide.BACK;
			OspJumperingSide element2JumperingSide = OspJumperingSide.BACK;
			
			if(element1Side != null && !element1Side.isEmpty())
			{
				try
				{
					element1JumperingSide = OspJumperingSide.valueOf(element1Side);
				}
				catch(Exception e)
				{
					addError(_lineNumber+"", NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
					element1JumperingSide = OspJumperingSide.BACK;
				}
			}
			
			if(!element2Side.isEmpty())
			{
				try
				{
					element2JumperingSide = OspJumperingSide.valueOf(element2Side);
				}
				catch(Exception e)
				{
					addError(_lineNumber+" "+ "exception.osp.jumpering.invalid.side"+ospConnection.toString()+" "+element2Side+" "+element2Id, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
					element2JumperingSide = OspJumperingSide.BACK;
				}
			}
			
			NetStatus mainStatus = mPairStatus != null && !mPairStatus.trim().isEmpty() ? UcmdbServiceProvider
					.getInstance().getNetStatusService().findNetStatusByName(mPairStatus) : null;
			if(mPairStatus != null && !mPairStatus.trim().isEmpty() && mainStatus == null)
				addError(_lineNumber+" "+"exception.osp.jumpering.invalid.status"+" "+ospConnection.toString()+" "+mPairStatus, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
			
			SubNetStatus secondaryStatus = sPairStatus != null && !sPairStatus.trim().isEmpty() ? 
					UcmdbServiceProvider
					.getInstance().getSubNetStatusService().findSubNetStatusbyName(sPairStatus) : null;
			if(sPairStatus != null && !sPairStatus.trim().isEmpty() && secondaryStatus == null)
				addError(_lineNumber+" "+ "exception.osp.jumpering.invalid.sub.status"+" "+ospConnection.toString()+" "+ secondaryStatus, NeTypes.OSP_JUMPERING, Category.INVALID_FORMAT);
			
			LocalDateTime changeDate = null;
			if(changeDateStr != null && !changeDateStr.isEmpty())
			{
				try
				{
					//changeDate = DEFAULT_DATE_FORMAT.parse(changeDateStr);
					changeDate = LocalDateTime.parse(changeDateStr);
				}
				catch(Exception e)
				{
					addError(_lineNumber+" "+ospConnection.toString() + ": Wrong Change Date Format: " + changeDateStr, NeTypes.OSP_JUMPERING, Category.WRONG_FORMAT);
				}
			}
			
			ospConnection = new StringBuffer();
			ospConnection.append("[Connection: ");
			ospConnection.append("NE1: ").append(ne);
			ospConnection.append(" Port1: ").append(port1);
			ospConnection.append(" NE2: ").append(ne2);
			ospConnection.append(" Port2: ").append(port2).append("]");
			try
			{
				addOspConnection(ne, port1, element1JumperingSide, ne2, port2, element2JumperingType, element2JumperingSide, mainStatus, secondaryStatus, info, changeBy, changeDate);
			}
			catch(UcmdbException e)
			{
				addError(_lineNumber+" "+ospConnection.toString() + " " + e.getMessage(), NeTypes.OSP_JUMPERING, e.getCat());
			}
			/*catch(UcmdbException e)
			{
				addError(_lineNumber+" "+ ospConnection.toString() + " " + e.getMessage(), NeTypes.OSP_JUMPERING, e.getCat());
			}
			/*catch(Exception e)
			{
				log.error(e, e);
				addError(_lineNumber+" "+ ospConnection.toString() + e.getMessage(), NeTypes.OSP_JUMPERING, e.getCat());
			}*/
		}
	}
	@ToBeImplemented
	private OspPort findPort(InvNetworkElement ne, String element1Key) {
		return new ActivePort(null); 
	}
	@ToBeImplemented
	private OspPort findPortWithNoOspConnection(String versionId, InvNetworkElement node, Predicate<OspPort> filter) {
		return new ActivePort(null); 
	}
	private void addOspConnection(InvNetworkElement ne, OspPort port1, OspJumperingSide element1JumperingSide, InvNetworkElement ne2, OspPort port2, OspJumperingType element2JumperingType,
	        OspJumperingSide element2JumperingSide, NetStatus mainStatus, SubNetStatus secondaryStatus, String info, String changeBy, LocalDateTime changeDate) throws UcmdbException {
		
		InvOspConnection ospConnection = new InvOspConnection();
		ospConnection.setNodeId(ne.getId());
		ospConnection.setElement1Id(port1.getId());
		ospConnection.setElement1Type(port1.getOspConnectionElementType());
		ospConnection.setElement1End(element1JumperingSide.toString());
		ospConnection.setNode2Id(ne2.getId());
		ospConnection.setElement2Id(port2.getId());
		ospConnection.setElement2Type(port2.getOspConnectionElementType());
		ospConnection.setElement2End(element2JumperingSide.toString());
		ospConnection.setNetStatus(mainStatus.getId());
		ospConnection.setSubNetStatus(secondaryStatus.getId());
		ospConnection.setInfo(info);
		ospConnection.setChangedby(changeBy);
		ospConnection.setChangedate(changeDate);
		ospConnection.setVersionId(versionId);
		
		UcmdbServiceProvider.getInstance().getOspConnectionService().saveOspConnection(ospConnection, versionId);
	}
	
	/*
	
private OspPort findPort(InvNetworkElement ne, String portKey) {
	OspPort o=null;
			
			
				switch (ne.getNodeType())
				{
					case MDF:
						List<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService().findByMdfId(ne.getId());
						for (MdfCabinet cabinet : mdfCabinets) {
							List<MdfMagazine> mdfMagazines=UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cabinet.getId());
							for (MdfMagazine magazine : mdfMagazines) {
								List<MdfPort> mdfPorts=UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(magazine.getId());
								for (MdfPort port : mdfPorts) {
									
									copperPorts.add(new CopperPort(port, cabinet));
								}}}
						copperPorts.forEach(osp->{
							if(osp.getPortName().equalsIgnoreCase(portKey)) {
								o=osp;
								break;
							}else if(osp.getPortKey().equalsIgnoreCase(portKey)){
								o=osp;
								break;
							}
						});
						break;
					case ODF:
						List<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(ne.getId());
						
						for (OdfCabinet cabinet : odfCabinets) {
							List<OdfMagazine> odfMagazines=UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(cabinet.getId());
							
							for (OdfMagazine magazine : odfMagazines) {
								List<OdfPort> odfPorts=UcmdbServiceProvider.getInstance().getOdfPortService().findByMagazine(magazine.getId());
								
								for (OdfPort port : odfPorts) {
									fiberPorts.add(new FiberPort(port, cabinet));
								}}}
						fiberPorts.forEach(osp->{
							if(osp.getPortName().equalsIgnoreCase(portKey)) {
								o=osp;
								break;
							}else if(osp.getPortKey().equalsIgnoreCase(portKey)){
								o=osp;
								break;
							}
						});
						break;
					
					default:

						
						Map<String, NodeInterfaceBean> interfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getAllInterfacesMap(ne.getId(), ne.getNodeType(), ne.getVersionId());
						activePorts=interfaces.values().stream().map(o -> new ActivePort(o))))).collect(Collectors.toList()));
						
						activePorts.forEach(osp->{
							if(osp.getPortName().equalsIgnoreCase(portKey)) {
								o=osp;
								break;
							}else if(osp.getPortKey().equalsIgnoreCase(portKey)){
								o=osp;
								break;
							}
						});
						break;
				}
				
			
			
				
				
				if (o == null && ne.getNodeType() == PossibleNodeType.MDF)
					o = cache.findFirstByNameOrObjectId(getPossiblePortNames(portKey));
				
				return o;
			
		
		return null;
	}*/
	
	private InvNetworkElement findNe(OspJumperingType ospJumperingType, String elementId) {
		
		PossibleNodeType neType = ospJumperingType.toPossibleNodeType();
		
		if(neType != null)
		{
			if(elementId == null)
				elementId = "";
			
			Object  finsMapping = finsNeMapping.getOrDefault(elementId, null);
			
			switch (neType)
			{
				case COPPER_DISTRIBUTION_FRAME:
					return UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId,finsMapping != null ? finsMapping.toString() : null, elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
				case FIBER_DISTRIBUTION_FRAME:
					return UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId,finsMapping != null ? finsMapping.toString() : null, elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
				case MultiTechnologyAccess:
					InvNetworkElement ne =  UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId, finsMapping != null ? finsMapping.toString() : null , elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
					if (ne == null)
						ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId, finsMapping != null ? finsMapping.toString() : null , elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
					if (ne == null)
						ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId, finsMapping != null ? finsMapping.toString() : null , elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
					return ne;
				case MDU:
					return UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId,finsMapping != null ? finsMapping.toString() : null, elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
				case Optical_Splitter:
					return UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId,finsMapping != null ? finsMapping.toString() : null, elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
				case ONT:
					return UcmdbServiceProvider.getInstance().getInvNetworkElementService().findFirstByNameOrObjectId(elementId,finsMapping != null ? finsMapping.toString() : null, elementId.replace("-", "_"), elementId.replace(".", "_"), elementId.replace("-", "_").replace(".", "_"));
				
				default:
					break;
			}
		}
		
		return null;
	}
/*	
	private OspPort findPortWithNoOspConnection(String versionId, InvNetworkElement node, Predicate<OspPort> filter) {
		OspPort ospPort=	findPort(node);
		
		NetworkElementCache<OspPort> nodePortsCache = ospPortCache.get(node.getID_NPT());
		if(nodePortsCache != null)
		{
			Iterator<OspPort> nodePortsIterator = nodePortsCache.iterator();
			while (nodePortsIterator.hasNext())
			{
				OspPort next = nodePortsIterator.next();
				
				if(filter != null && !filter.test(next))
					continue;
				
				List<OspConnection> connections = versionService.getOspConnectionByElementId(versionId, next.getId());
				if(connections == null || connections.isEmpty())
					return next;
				
			}
		}
		
		return null;
	}
	
	*/
	
	@Override
	public void endDocument() {
		
		super.endDocument();
		
		
	}
	
	private Properties finsNeMapping = new Properties();
	private void loadCustomNeMatching() {
		
		String fileName = "fins-custom-ne-mapping.properties";
		
		ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
		
		URL licenseUrl = classLoader.getResource(fileName);
		
		if(licenseUrl == null && classLoader.getParent() != null)
			licenseUrl = classLoader.getParent().getResource(fileName);
		
		if(licenseUrl == null)
			licenseUrl = ClassLoader.getSystemClassLoader().getResource(fileName);
		
		if(licenseUrl == null)
		{
			log.warn("Could not load FINS NE mapping file: " + fileName);
			return;
		}
		try
		{
			InputStream inputStream = licenseUrl.openStream();
			finsNeMapping.load(inputStream);
			inputStream.close();
		}
		catch(IOException e)
		{
			log.error("Could not load FINS NE mapping file: " + fileName,e);
		}
		
	}
	
	private static Pattern port_pattern1 = Pattern.compile("(\\d{2})(\\d{2})(\\d{3})", Pattern.CASE_INSENSITIVE);
	private static Pattern port_pattern2 = Pattern.compile("(\\d{2})-(\\d{2})-(\\d{2})", Pattern.CASE_INSENSITIVE);
	private static Pattern port_pattern3 = Pattern.compile("(\\d{2})-(\\d{2})-0(\\d{2})", Pattern.CASE_INSENSITIVE);
	private static Pattern port_pattern4 = Pattern.compile("(\\d{2})-(\\d{2})-(\\d{3})", Pattern.CASE_INSENSITIVE);
	
	public static String[] getPossiblePortNames(String portName) {
		
		List<String> result = new LinkedList<String>();
		
		if (portName == null)
			portName = "";
		portName = portName.trim();
		result.add(portName);
		
		
		if (portName.length() == 7)
		{
			Matcher matcher = port_pattern1.matcher(portName);
			if (matcher.matches())
			{
				result.add(matcher.group(1) + "-" + matcher.group(2) + "-" + matcher.group(3));
				if (matcher.group(3).startsWith("0"))
					result.add(matcher.group(1) + "-" + matcher.group(2) + "-" + matcher.group(3).substring(1));
			}
		}
		else if (portName.length() == 8)
		{
			Matcher matcher = port_pattern2.matcher(portName);
			if (matcher.matches())
			{
				result.add(matcher.group(1) + "-" + matcher.group(2) + "-0" + matcher.group(3));
				result.add(matcher.group(1) + matcher.group(2) + "0" + matcher.group(3));
			}
		}
		else if (portName.length() == 9)
		{
			Matcher matcher = port_pattern3.matcher(portName);
			if (matcher.matches())
			{
				result.add(matcher.group(1) + "-" + matcher.group(2) + "-" + matcher.group(3));
				result.add(matcher.group(1) + matcher.group(2) + "0" + matcher.group(3));
			}
			else
			{
				matcher = port_pattern4.matcher(portName);
				if (matcher.matches())
					result.add(matcher.group(1) + matcher.group(2) +  matcher.group(3));
			}
		}
		
		return result.toArray(new String[0]);
	}
	
	public static void main(String[] args) {
			
		for (String s : getPossiblePortNames("0403050"))
			System.out.println(s);
	}
}
