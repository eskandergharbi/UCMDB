package com.nettom.ace.ucmdb.domain.service.networkservice;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dao.customer.NepLongIdGenerator;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.jasperreports.GlobalWorkorderConfiguration;
import com.nettom.ace.ucmdb.domain.jasperreports.NetworkServiceProvisionningWoReport;
import com.nettom.ace.ucmdb.domain.jasperreports.TransferredNetworkServiceProvisionningWOInfo;
import com.nettom.ace.ucmdb.domain.jasperreports.WorkOrderSlittedDescription;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceRequest;
import com.nettom.ace.ucmdb.domain.model.networkservice.NetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.domain.repository.networkservice.InvNetworkServiceProvisionningRepository;
import com.nettom.ace.ucmdb.domain.service.IdGeneratorService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;

@Service
public class InvNetworkServiceProvisionningService extends UcmdbGenericEntityService<InvNetworkServiceProvisionning, String, InvNetworkServiceProvisionningRepository>{

	@Autowired
	private IdGeneratorService idGeneratorService;
	private Map<String,JasperReportBuilder> reportsByTitle;
	public InvNetworkServiceProvisionning findByServiceRequest(String serviceRequest) {
		return getRepository().findByServiceRequest(serviceRequest).orElse(null);
	}
	
	public InvNetworkServiceProvisionning findByWorkOrderNbAndTechnology(Long WorkOrderNb, NetworkServiceTechnology technology) {
		return getRepository().findByWorkOrderNbAndTechnology(WorkOrderNb,technology).orElse(null);
	}
	
	public InvNetworkServiceProvisionning findByWorkOrderNb(Long editedelementId) {
		return getRepository().findByWorkOrderNb(editedelementId).orElse(null);
	}
	
	@Transactional
	public void deleteNetworkServiceProvisionning(InvNetworkServiceProvisionning networkServiceProvisionning) throws UcmdbException{
		 List<InvNetworkServiceProvisionning> networkServiceProvisionningList = Collections.singletonList(networkServiceProvisionning);
		 if(networkServiceProvisionningList==null || networkServiceProvisionningList.isEmpty())
				throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "networkServiceProvisionnings"));
			
			List<NetworkServiceInfo> networkServiceInfos= new ArrayList<>();
			List<NetworkServiceRequest> networkServiceRequests= new ArrayList<>();
			List<NetworkServiceTrafficPlan> networkServiceTrafficPlans = new ArrayList<>(); 
			
			for (InvNetworkServiceProvisionning netServiceProvisionning : networkServiceProvisionningList) {
				_validateServiceProvising(netServiceProvisionning);
				networkServiceTrafficPlans.add(netServiceProvisionning.getNetworkServiceTrafficPlan());
				networkServiceInfos.add(netServiceProvisionning.getNetworkServiceInfo());
				networkServiceRequests.add(netServiceProvisionning.getNetworkServiceRequest());
				
			}
			UcmdbServiceProvider.getInstance().getNetworkServiceTrafficPlanService()._deleteNetworkServiceTrafficPlans(networkServiceTrafficPlans);			
			UcmdbServiceProvider.getInstance().getNetworkServiceInfoService()._deleteNetworkServices(networkServiceInfos);
			UcmdbServiceProvider.getInstance().getNetworkServiceRequestService()._deleteNetworkServiceRequests(networkServiceRequests);
			
	
	}
	
	@Transactional
	public byte[] generateWo(InvNetworkServiceProvisionning provisionning) {
		try {
			TransferredNetworkServiceProvisionningWOInfo provisionningWOInfo = null;
			NetworkServiceProvisionningWoReport networkServiceProvisionningReport = null;
			InvNetworkElement aEndNode = null;
			if(provisionning.getaEndNeId() != null) {
				try {
					aEndNode = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(provisionning.getaEndNeId());
				} catch (Exception e) {
					getLogger().error("EndNode not found",e);
				}
			}
			if(provisionning != null) {
				
				provisionningWOInfo = new TransferredNetworkServiceProvisionningWOInfo();
				provisionningWOInfo.setSiteName(provisionning.getSiteName());
				provisionningWOInfo.setTitle(setReportTitle(provisionning.getTechnology(),aEndNode==null ? "": aEndNode.getManufacturer(),provisionning.getWorkOrderNb()));
				provisionningWOInfo.setTechnology(provisionning.getTechnology());
				provisionningWOInfo.setWorkOrderNb(provisionning.getWorkOrderNb().toString());
				provisionningWOInfo.setRequester(provisionning.getRequester());
				provisionningWOInfo.setRequestDate(provisionning.getRequestDate()!=null?provisionning.getRequestDate().toString():"");
				provisionningWOInfo.setRefNb(provisionning.getRefNo());
				provisionningWOInfo.setLetterRegNb(provisionning.getLetterRegNb());
				provisionningWOInfo.setSubject(provisionning.getSubject());
				provisionningWOInfo.setNetworkServiceTechnology(provisionning.getTechnology());
				
				provisionningWOInfo.setaEndAggPort(provisionning.getaEndAggPortCaption());
				provisionningWOInfo.setzEndNode(provisionning.getzEndAggPortCaption());
				provisionningWOInfo.setzEndAggPort(provisionning.getzEndAggPortCaption());
				provisionningWOInfo.setModifyDate(provisionning.getChangedate()!=null?provisionning.getChangedate().toString():"");
				provisionningWOInfo.setModifyBy(provisionning.getChangedby());
				provisionningWOInfo.setServiceType(provisionning.getServiceTypeName());
				
				provisionningWOInfo.setBackConnection(provisionning.getBackConnection()!=null?provisionning.getBackConnection():"");
				provisionningWOInfo.setCreatedBy(provisionning.getInsertBy());
				provisionningWOInfo.setExternalCircuitId(provisionning.getExternalCircuitId());
				provisionningWOInfo.setCustomerName(provisionning.getCustomer()!=null?provisionning.getCustomer():null);
				provisionningWOInfo.setRemark(provisionning.getRemark());
				provisionningWOInfo.setServiceAccount(provisionning.getServiceAccount()!=null ? provisionning.getServiceAccount():null);
				provisionningWOInfo.setBandwidth(provisionning.getBandwidthName()!=null?provisionning.getBandwidthName():"");
				provisionningWOInfo.setCreatedDate(provisionning.getWoCreationDate()!=null?provisionning.getWoCreationDate().toString():null);
				provisionningWOInfo.setExternalBearerId(provisionning.getExternalBearerId());
				provisionningWOInfo.setSiteName(provisionning.getSite()!=null?provisionning.getSite().getName():"");
				provisionningWOInfo.setSiteComment(provisionning.getSiteComment());
				
				provisionningWOInfo.setaEndNode(provisionning.getaEndNeName());
				provisionningWOInfo.setzEndNode(provisionning.getzEndNeName());
				
				/*if(provisionningWOInfo.getaEndNode()!=null && provisionningWOInfo.getzEndNode()!=null && provisionningWOInfo.getaEndNode().getID_NPT().equals(provisionningWOInfo.getzEndNode().getID_NPT())){// change the object id and the internal id if a end and z end are the same Ne to draw correctly the topology figure.
					provisionningWOInfo.getaEndNode().setObjectId(provisionningWOInfo.getaEndNode().getObjectId()+":AEnd");
					provisionningWOInfo.getaEndNode().setId(provisionningWOInfo.getaEndNode().getID_NPT()+":AEnd");
				}*/
				
				if(NetworkServiceTechnology.IP.equals(provisionning.getTechnology()) || NetworkServiceTechnology.DWDM.equals(provisionning.getTechnology())){
					provisionningWOInfo.setaEndAggPort(provisionning.getaEndPortCaption());
					provisionningWOInfo.setzEndAggPort(provisionning.getzEndPortcaption());
				}else{
					provisionningWOInfo.setaEndAggPort(provisionning.getaEndAggPortCaption());
					provisionningWOInfo.setzEndAggPort(provisionning.getaEndAggPortCaption());
				}
				
				setPortDescription(provisionning,provisionningWOInfo);
				setAendZendData(provisionningWOInfo, provisionning);
				
				if(provisionningWOInfo.getaEndAggPort()==null){
					provisionningWOInfo.setaEndAggPort("");
					if(NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology()) || NetworkServiceTechnology.SDH.equals(provisionning.getTechnology()))
						provisionningWOInfo.setDescription(provisionning.getaEndAggPortCustomDesc());
				}
				
				if(provisionningWOInfo.getzEndAggPort()==null){
					provisionningWOInfo.setzEndAggPort("");
					if(NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology()) || NetworkServiceTechnology.SDH.equals(provisionning.getTechnology()))
						provisionningWOInfo.setDescription(provisionning.getzEndAggPortCustomDesc());
				}
				
				modifyCustomerSpecificData(provisionningWOInfo, provisionning);
	
			}
		
			networkServiceProvisionningReport=new NetworkServiceProvisionningWoReport(provisionningWOInfo, new GlobalWorkorderConfiguration(),reportsByTitle);
			File file=	networkServiceProvisionningReport.buildReport();
			return convertFileToByteArray(file);
		}catch (Exception msg) {
			getLogger().error("Error Wo generate",msg);
		}
		return null;
	}
	
	private byte[] convertFileToByteArray(File file) {
		try (FileInputStream fis = new FileInputStream(file);
	             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
	            byte[] buffer = new byte[1024];
	            int bytesRead;
	            while ((bytesRead = fis.read(buffer)) != -1) {
	                baos.write(buffer, 0, bytesRead);
	            }
	            return baos.toByteArray();
	        } catch (IOException e) {
	            e.printStackTrace();
	            return null;
	        }
	}

	private static void modifyCustomerSpecificData(TransferredNetworkServiceProvisionningWOInfo serviceProvisionningWOInfo,InvNetworkServiceProvisionning provisionning) {
		try{
			if(serviceProvisionningWOInfo!=null && provisionning!=null &&  provisionning!=null){
				if(provisionning.getaEndTribNoKey()==null){
					if(NetworkServiceTechnology.IP.equals(provisionning.getTechnology())){
						if(provisionning.getaEndPortCustomDesc()!=null && !provisionning.getaEndPortCustomDesc().isEmpty()){
							WorkOrderSlittedDescription workOrderSlittedDescription=splitDescription(provisionning.getaEndPortCustomDesc(), 'A');
							if(workOrderSlittedDescription!=null){
								String description="";
								if(workOrderSlittedDescription.getPort()!=null){
									description+=workOrderSlittedDescription.getPort()+"\n";
								}
								if(workOrderSlittedDescription.getUserSide()!=null){
									description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n";
								}
								serviceProvisionningWOInfo.setConnectionDetailsAEndData(description);
							}
						}
					}else if(NetworkServiceTechnology.SDH.equals(provisionning.getTechnology())){
						String description="";

						if(provisionning.getaEndUserSideDesc()!=null && !provisionning.getaEndUserSideDesc().isEmpty()){
							WorkOrderSlittedDescription workOrderSlittedDescription=splitDescription(provisionning.getaEndUserSideDesc(), 'A');
							if(workOrderSlittedDescription!=null){
								if(workOrderSlittedDescription.getSlot()!=null){
									description+=workOrderSlittedDescription.getSlot()+"\n";
								}
								else if(workOrderSlittedDescription.getAggid2()!=null){
									description+=workOrderSlittedDescription.getAggid2()+"\n";
								}
								if(workOrderSlittedDescription.getUserSide()!=null){
									description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+" \n";
								}
							}
						}
						serviceProvisionningWOInfo.setConnectionDetailsAEndData(description);
					}
					else if(NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology())){
						String description="";

						if(provisionning.getaEndUserSideDesc()!=null && !provisionning.getaEndUserSideDesc().isEmpty()){
							WorkOrderSlittedDescription workOrderSlittedDescription=splitDescription(provisionning.getaEndUserSideDesc(), 'A');
							if(workOrderSlittedDescription!=null){
								if(workOrderSlittedDescription.getSlot()!=null){
									description+=workOrderSlittedDescription.getSlot()+"\n";
								}
								else if(workOrderSlittedDescription.getAgg2()!=null){
									description+=workOrderSlittedDescription.getAgg2()+"\n";
								}
								if(workOrderSlittedDescription.getUserSide()!=null){
									description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n";
								}
							}
						}
						serviceProvisionningWOInfo.setConnectionDetailsAEndData(description);
					}
				}
				if(provisionning.getzEndTribNoKey()==null){
					if(NetworkServiceTechnology.IP.equals(provisionning.getTechnology())){
						WorkOrderSlittedDescription workOrderSlittedDescription=splitDescription(provisionning.getzEndPortCustomDesc(), 'B');
						if(workOrderSlittedDescription!=null){
							String description="";
							if(workOrderSlittedDescription.getPort()!=null){
								description+=workOrderSlittedDescription.getPort()+"\n";
							}
							if(workOrderSlittedDescription.getUserSide()!=null){
								description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n";
							}
							serviceProvisionningWOInfo.setConnectionDetailsZEndData(description);}
					}else if(NetworkServiceTechnology.SDH.equals(provisionning.getTechnology())){
						String description="";

						if(provisionning.getzEndUserSideDesc()!=null && !provisionning.getzEndUserSideDesc().isEmpty()){
							WorkOrderSlittedDescription workOrderSlittedDescription=splitDescription(provisionning.getzEndUserSideDesc(), 'B');
							if(workOrderSlittedDescription!=null){
								if(workOrderSlittedDescription.getSlot()!=null){
									description+=workOrderSlittedDescription.getSlot()+"\n";
								}
								else if(workOrderSlittedDescription.getAggid2()!=null){
									description+=workOrderSlittedDescription.getAggid2()+"\n";
								}
								if(workOrderSlittedDescription.getUserSide()!=null){
									description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n";
								}
							}
						}
						serviceProvisionningWOInfo.setConnectionDetailsZEndData(description);
					}
					else if(NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology())){
						String description="";

						if(provisionning.getzEndUserSideDesc()!=null && !provisionning.getzEndUserSideDesc().isEmpty()){
							WorkOrderSlittedDescription workOrderSlittedDescription=splitDescription(provisionning.getzEndUserSideDesc(), 'B');
							if(workOrderSlittedDescription!=null){
								if(workOrderSlittedDescription.getSlot()!=null){
									description+=workOrderSlittedDescription.getSlot()+"\n";
								}
								else if(workOrderSlittedDescription.getAgg2()!=null){
									description+=workOrderSlittedDescription.getAgg2()+"\n";
								}
								if(workOrderSlittedDescription.getUserSide()!=null){
									description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n";
								}
							}
						}
						serviceProvisionningWOInfo.setConnectionDetailsZEndData(description);
					}
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
		}

	}
		
		public static WorkOrderSlittedDescription splitDescription(String description,char aOrBPrefix){
			WorkOrderSlittedDescription result=new WorkOrderSlittedDescription();
			String slotLbl="SLOT_"+aOrBPrefix;
			String userSideLbl="USERSIDE_"+aOrBPrefix;
			String portLbl="PORT_"+aOrBPrefix;
			String agg1="AGG1_"+aOrBPrefix;
			String agg2="AGG2_"+aOrBPrefix;
			String aggid2="AGGID2_"+aOrBPrefix;
			
			String slitter="|";
			String equalsSlitter="=";
			if(description==null || description.isEmpty())
				return result;
			if(description.contains(slitter)){
				String[] splited=description.split("\\"+slitter);
				for (String string : splited) {
					if(string!=null && string.contains(equalsSlitter)){
						String value=string.substring(string.lastIndexOf(equalsSlitter)+1);	
						if(value!=null && !value.isEmpty()){
							if(string.toUpperCase().contains(slotLbl) ){
								result.setSlot(value);
							}
							if(string.toUpperCase().contains(userSideLbl)){
								result.setUserSide(value);
							}
							if(string.toUpperCase().contains(portLbl)){
								result.setPort(value);
							}
							if(string.toUpperCase().contains(agg1)){
								result.setAgg1(value);
							}
							if(string.toUpperCase().contains(agg2)){
								result.setAgg2(value);
							}
							if(string.toUpperCase().contains(aggid2)){
								result.setAggid2(value);
							}
						}
					}
				}
			}

			return	result;
		}
	private static String setReportTitle(NetworkServiceTechnology technology, String manufacturer, Long WorkOrderNb) {
		
			String title= technology +" ";
			title+= manufacturer;
			title+= " WORK ORDER WONO ";
			title+= WorkOrderNb;
			return title.toUpperCase();
	}
	
	private static void setPortDescription(InvNetworkServiceProvisionning  provisionning ,TransferredNetworkServiceProvisionningWOInfo serviceProvisionningWOInfo) {
		if(NetworkServiceTechnology.IP.equals(serviceProvisionningWOInfo.getTechnology())){
			if(serviceProvisionningWOInfo.getaEndAggPort()!=null)
				serviceProvisionningWOInfo.setDescription(serviceProvisionningWOInfo.getaEndAggPort());
			if(serviceProvisionningWOInfo.getzEndAggPort()!=null)
				serviceProvisionningWOInfo.setDescription(serviceProvisionningWOInfo.getzEndAggPort());
		}else{
			if(serviceProvisionningWOInfo.getaEndAggPort()!=null){
				String portDescription =getSlotAndPortFromInterfaceKey(serviceProvisionningWOInfo.getaEndAggPort());
				portDescription+=provisionning.getaEndAggKlm()!=null ?" "+provisionning.getaEndAggKlm():" ";
				serviceProvisionningWOInfo.setDescription(portDescription);
			}
			if(serviceProvisionningWOInfo.getzEndAggPort()!=null){
				String portDescription =getSlotAndPortFromInterfaceKey(serviceProvisionningWOInfo.getzEndAggPort());
				portDescription+=provisionning.getzEndAggKlm()!=null ?" "+provisionning.getzEndAggKlm():" ";
				serviceProvisionningWOInfo.setDescription(portDescription);
			}
		}
	}
	
	public static String getSlotAndPortFromInterfaceKey(String interfaveKey){
		if(interfaveKey==null || !interfaveKey.contains("/"))
			return "";
		String[] slpitedKey=interfaveKey.split("/");
		if(slpitedKey.length<3)		
			return "";
		return slpitedKey[slpitedKey.length-3]+"."+slpitedKey[slpitedKey.length-1];
	}
	private static void setAendZendData(TransferredNetworkServiceProvisionningWOInfo serviceProvisionningWOInfo,InvNetworkServiceProvisionning provisionning) {
		String connectionDetailsAEndData="";
		String connectionDetailsZEndData="";
		if(provisionning!=null){
//			if(NetworkServiceTechnology.IP==serviceRequest.getTechnology()){
//				if(serviceTrafficPlan.getaEndAggPort()!=null)
//				connectionDetailsAEndData=serviceTrafficPlan.getaEndAggPort().getCaption()!=null ?serviceTrafficPlan.getaEndAggPort().getCaption():"";
//				if(serviceTrafficPlan.getzEndAggPort()!=null)
//				connectionDetailsZEndData=serviceTrafficPlan.getzEndAggPort().getCaption()!=null ?serviceTrafficPlan.getzEndAggPort().getCaption():"";
//			}
//			else 
				if(NetworkServiceTechnology.SDH.equals(provisionning.getTechnology()) || NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology()))
			{	
				if(provisionning.getaEndTribNoKey()!=null){
					connectionDetailsAEndData=getFormatedSlotAndPortFromInterfaceKey(provisionning.getaEndTribNoKey());
					connectionDetailsAEndData+=provisionning.getaEndKlm()!=null ?" "+provisionning.getaEndKlm():" ";

				}
				if(provisionning.getzEndTribNoKey()!=null){

					connectionDetailsZEndData=getFormatedSlotAndPortFromInterfaceKey(provisionning.getzEndTribNoKey());
					connectionDetailsZEndData+=provisionning.getzEndKlm()!=null ?" "+provisionning.getzEndKlm():" ";
				}
			}
			if(connectionDetailsAEndData==null || connectionDetailsAEndData.length()==0){
				connectionDetailsAEndData=provisionning.getaEndPortCustomDesc()!=null?provisionning.getaEndPortCustomDesc():"" ;
			}
			if(connectionDetailsZEndData==null || connectionDetailsZEndData.length()==0){
				connectionDetailsZEndData=provisionning.getzEndPortCustomDesc()!=null?provisionning.getzEndPortCustomDesc():"";
			}
			connectionDetailsAEndData+="\n";
			connectionDetailsZEndData+="\n";
			if(provisionning.getaEndUserSideDesc()!=null && provisionning.getaEndUserSideDesc().length()>0)
			connectionDetailsAEndData+="Description : "+provisionning.getaEndUserSideDesc();
			if(provisionning.getzEndUserSideDesc()!=null && provisionning.getzEndUserSideDesc().length()>0)
			connectionDetailsZEndData+="Description : "+provisionning.getzEndUserSideDesc();
			connectionDetailsAEndData+="\n";
			connectionDetailsZEndData+="\n";
			
			if( provisionning.getaEndMainMdfPortDesc()!=null && !provisionning.getaEndMainMdfPortDesc().isEmpty())
				connectionDetailsAEndData+=" Operator DDF:"+provisionning.getaEndMainMdfPortDesc();
			if( provisionning.getzEndMainMdfPortDesc()!=null && !provisionning.getzEndMainMdfPortDesc().isEmpty())
				connectionDetailsZEndData+=" Operator DDF:"+provisionning.getzEndMainMdfPortDesc();
			connectionDetailsAEndData+="\n";
			connectionDetailsZEndData+="\n";
			
			if(NetworkServiceTechnology.SDH.equals(provisionning.getTechnology()) || NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology())){
				if( provisionning.getaEndVendorMdfPort()!=null && !provisionning.getaEndVendorMdfPort().isEmpty())
					connectionDetailsAEndData+=" Vendor DDF:"+provisionning.getaEndVendorMdfPort();
				if( provisionning.getzEndVendorMdfPort()!=null  && !provisionning.getzEndVendorMdfPort().isEmpty())
					connectionDetailsZEndData+=" Vendor DDF:"+provisionning.getzEndVendorMdfPort();
				connectionDetailsAEndData+="\n";
				connectionDetailsZEndData+="\n";
			}

		}
		serviceProvisionningWOInfo.setConnectionDetailsAEndData(connectionDetailsAEndData);
		serviceProvisionningWOInfo.setConnectionDetailsZEndData(connectionDetailsZEndData);
	}
	
	public static String getFormatedSlotAndPortFromInterfaceKey(String interfaveKey){
		if(interfaveKey==null || !interfaveKey.contains("/"))
			return "";
		String[] slpitedKey=interfaveKey.split("/");
		if(slpitedKey.length<3)		
			return "";
		return "S"+slpitedKey[slpitedKey.length-3]+"-"+slpitedKey[slpitedKey.length-1];
	}

	@Transactional
	public void saveInvNetworkServiceProvisionning(InvNetworkServiceProvisionning provisionning, String versionId)
			throws UcmdbException {

		 _validateServiceProvising(provisionning);
		 
		if (provisionning.getWorkOrderNb() == null) {
			try {
				Long woNo = null;

				if (NetworkServiceTechnology.IP.equals(provisionning.getTechnology())) {

					woNo = idGeneratorService.reserveId(NepLongIdGenerator.NETWORK_SERVICE_REQUEST_ID_GENERATOR_IP);

				} else if (NetworkServiceTechnology.SDH.equals(provisionning.getTechnology())) {

					woNo = idGeneratorService.reserveId(NepLongIdGenerator.NETWORK_SERVICE_REQUEST_ID_GENERATOR_SDH);

				} else if (NetworkServiceTechnology.SDH_HP.equals(provisionning.getTechnology())) {
					woNo = idGeneratorService.reserveId(NepLongIdGenerator.NETWORK_SERVICE_REQUEST_ID_GENERATOR_SDH_HP);

				} else if (NetworkServiceTechnology.DWDM.equals(provisionning.getTechnology())) {

					woNo = idGeneratorService.reserveId(NepLongIdGenerator.NETWORK_SERVICE_REQUEST_ID_GENERATOR_DWDM);

				}

				provisionning.setWorkOrderNb(woNo);

			} catch (Exception e) {
				getLogger().error("Error while saving network service provisioning ", e);
			}
		}
        provisionning.setVersionId(versionId);
		saveNetworkServiceProvisioning(provisionning);

	}

	@Transactional
	public InvNetworkServiceProvisionning saveNetworkServiceProvisioning(
			InvNetworkServiceProvisionning serviceProvisionning) throws UcmdbException {
		_validateServiceProvising(serviceProvisionning);

		NetworkServiceInfo networkServiceInfo=serviceProvisionning.getNetworkServiceInfo() ;
		UcmdbServiceProvider.getInstance().getNetworkServiceInfoService()
		._saveNetworkService(networkServiceInfo);

		NetworkServiceRequest networkServiceRequest=serviceProvisionning.getNetworkServiceRequest() ;
		UcmdbServiceProvider.getInstance().getNetworkServiceRequestService()
		._saveNetworkServiceRequest(networkServiceRequest);

		NetworkServiceTrafficPlan networkServiceTrafficPlan= serviceProvisionning.getNetworkServiceTrafficPlan();
		networkServiceTrafficPlan.setNetworkServiceInfo(networkServiceInfo.getId());
		UcmdbServiceProvider.getInstance().getNetworkServiceTrafficPlanService()
				._saveNetworkServiceTrafficPlan(serviceProvisionning.getNetworkServiceTrafficPlan());

		return serviceProvisionning;
	}
	

	
	private void _validateServiceProvising(InvNetworkServiceProvisionning networkServiceProvisionning)throws UcmdbException {
		if(networkServiceProvisionning==null)
			throw  new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "Transferred Network Service Provisionning"));
		
		 
	}

	
	
}
