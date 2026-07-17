/*
 * package com.nettom.ace.ucmdb.domain.jasperreports;
 * 
 * 
 * import java.util.ArrayList; import java.util.List;
 * 
 * import org.jfree.util.Log;
 * 
 * import
 * com.nettom.ace.ucmdb.domain.dto.TransferredNetworkServiceProvisionningWOInfo;
 * 
 * 
 * public class TransferredServiceProvisionningWOReportConverter {
 * 
 * 
 * public static List<TransferredNetworkServiceProvisionningWOInfo>
 * getTransferredNetworkServiceProvisionningWOInfos(List<
 * TransferredNetworkServiceProvisionning> networkServiceProvisionning) {
 * if(networkServiceProvisionning==null ||
 * networkServiceProvisionning.size()==0) return new ArrayList<>();
 * List<TransferredNetworkServiceProvisionningWOInfo> result=new
 * ArrayList<TransferredNetworkServiceProvisionningWOInfo>();
 * 
 * for (TransferredNetworkServiceProvisionning
 * transferredNetworkServiceProvisionning : networkServiceProvisionning) {
 * TransferredNetworkServiceProvisionningWOInfo serviceProvisionningWOInfo=new
 * TransferredNetworkServiceProvisionningWOInfo();
 * if(transferredNetworkServiceProvisionning!=null){
 * TransferredNetworkServiceRequest
 * serviceRequest=transferredNetworkServiceProvisionning.
 * getTransferredNetworkServiceRequest(); TransferredNetworkServiceInfo
 * networkService=transferredNetworkServiceProvisionning.
 * getTransferredNetworkService(); TransferredNetworkServiceTrafficPlan
 * serviceTrafficPlan=transferredNetworkServiceProvisionning.
 * getTransferredNetworkServiceTrafficPlan(); if(serviceRequest!=null){
 * serviceProvisionningWOInfo.setTechnology(serviceRequest.getTechnology());
 * serviceProvisionningWOInfo.setRequester(serviceRequest.getRequester());
 * serviceProvisionningWOInfo.setRequestDate(serviceRequest.getRequestDate()!=
 * null?serviceRequest.getRequestDate().toString():"");
 * serviceProvisionningWOInfo.setModifyBy(serviceRequest.getChangedby());
 * serviceProvisionningWOInfo.setModifyDate(serviceRequest.getChangedate()!=null
 * ?serviceRequest.getChangedate().toString():"");
 * serviceProvisionningWOInfo.setSubject(serviceRequest.getSubject());
 * serviceProvisionningWOInfo.setRefNb(serviceRequest.getRefNb());
 * serviceProvisionningWOInfo.setLetterRegNb(serviceRequest.getLetterRegNb());
 * if(serviceRequest.getWorkOrderNb()!=null)
 * serviceProvisionningWOInfo.setWorkOrderNb(serviceRequest.getWorkOrderNb().
 * toString()); } if(networkService!=null){
 * if(networkService.getServiceType()!=null)
 * serviceProvisionningWOInfo.setServiceType(networkService.getServiceType().
 * getValue());
 * serviceProvisionningWOInfo.setBackConnection(networkService.getBackConnection
 * ()!=null?networkService.getBackConnection().getServiceName():"");
 * serviceProvisionningWOInfo.setCreatedBy(networkService.getInsertBy());
 * serviceProvisionningWOInfo.setExternalCircuitId(networkService.
 * getExternalCircuitId());
 * serviceProvisionningWOInfo.setCustomerName(networkService.getCustomer()!=null
 * ?networkService.getCustomer().getCustomerName():null);
 * serviceProvisionningWOInfo.setRemark(networkService.getRemark());
 * serviceProvisionningWOInfo.setServiceAccount(networkService.getServiceAccount
 * ()!=null ? networkService.getServiceAccount().getAccountNumber():null);
 * serviceProvisionningWOInfo.setBandwidth(networkService.getBandwidth()!=null?
 * networkService.getBandwidth().getBwName():"");
 * serviceProvisionningWOInfo.setCreatedDate(networkService.getWoCreationDate()!
 * =null?networkService.getWoCreationDate().toString():null);
 * serviceProvisionningWOInfo.setExternalBearerId(networkService.
 * getExternalBearerId());
 * serviceProvisionningWOInfo.setSiteName(networkService.getSite()!=null?
 * networkService.getSite().getName():"");
 * serviceProvisionningWOInfo.setSiteComment(networkService.getSiteComment()); }
 * if(serviceTrafficPlan!=null){
 * serviceProvisionningWOInfo.setaEndNode(serviceTrafficPlan.getaEndNode()!=null
 * ?serviceTrafficPlan.getaEndNode().clone():null);
 * serviceProvisionningWOInfo.setzEndNode(serviceTrafficPlan.getzEndNode()!=null
 * ?serviceTrafficPlan.getzEndNode().clone():null);
 * if(serviceProvisionningWOInfo.getaEndNode()!=null &&
 * serviceProvisionningWOInfo.getzEndNode()!=null &&
 * serviceProvisionningWOInfo.getaEndNode().getID_NPT().equals(
 * serviceProvisionningWOInfo.getzEndNode().getID_NPT())){// change the object
 * id and the internal id if a end and z end are the same Ne to draw correctly
 * the topology figure. serviceProvisionningWOInfo.getaEndNode().setObjectId(
 * serviceProvisionningWOInfo.getaEndNode().getObjectId()+":AEnd");
 * serviceProvisionningWOInfo.getaEndNode().setId(serviceProvisionningWOInfo.
 * getaEndNode().getID_NPT()+":AEnd"); }
 * if(NetworkServiceTechnology.IP==serviceRequest.getTechnology() ||
 * NetworkServiceTechnology.DWDM==serviceRequest.getTechnology()){
 * serviceProvisionningWOInfo.setaEndAggPort(serviceTrafficPlan.getaEndPort());
 * serviceProvisionningWOInfo.setzEndAggPort(serviceTrafficPlan.getzEndPort());
 * 
 * }else{
 * serviceProvisionningWOInfo.setaEndAggPort(serviceTrafficPlan.getaEndAggPort()
 * );
 * serviceProvisionningWOInfo.setzEndAggPort(serviceTrafficPlan.getzEndAggPort()
 * ); } setPortDescription(serviceTrafficPlan,serviceProvisionningWOInfo);
 * setAendZendData(serviceProvisionningWOInfo, serviceRequest,
 * serviceTrafficPlan); } if(serviceProvisionningWOInfo.getaEndAggPort()==null){
 * serviceProvisionningWOInfo.setaEndAggPort(new LightAbstractInterface());
 * if(NetworkServiceTechnology.SDH_HP==serviceRequest.getTechnology() ||
 * NetworkServiceTechnology.SDH==serviceRequest.getTechnology())
 * serviceProvisionningWOInfo.getaEndAggPort().setDescription(serviceTrafficPlan
 * .getaEndAggPortCustomDesc()); }
 * if(serviceProvisionningWOInfo.getzEndAggPort()==null){
 * serviceProvisionningWOInfo.setzEndAggPort(new LightAbstractInterface());
 * if(NetworkServiceTechnology.SDH_HP==serviceRequest.getTechnology() ||
 * NetworkServiceTechnology.SDH==serviceRequest.getTechnology())
 * serviceProvisionningWOInfo.getzEndAggPort().setDescription(serviceTrafficPlan
 * .getzEndAggPortCustomDesc()); }
 * modifyCustomerSpecificData(serviceProvisionningWOInfo, serviceRequest,
 * serviceTrafficPlan);
 * serviceProvisionningWOInfo.setTitle(setReportTitle(serviceRequest,
 * serviceTrafficPlan)); result.add(serviceProvisionningWOInfo); } } return
 * result; }
 * 
 * private static void
 * modifyCustomerSpecificData(TransferredNetworkServiceProvisionningWOInfo
 * serviceProvisionningWOInfo,TransferredNetworkServiceRequest serviceRequest,
 * TransferredNetworkServiceTrafficPlan serviceTrafficPlan) { try{
 * if(serviceProvisionningWOInfo!=null && serviceRequest!=null &&
 * serviceTrafficPlan!=null){ if(serviceTrafficPlan.getaEndTribNo()==null){
 * if(NetworkServiceTechnology.IP==serviceRequest.getTechnology()){
 * if(serviceTrafficPlan.getaEndPortCustomDesc()!=null &&
 * !serviceTrafficPlan.getaEndPortCustomDesc().isEmpty()){
 * WorkOrderSlittedDescription
 * workOrderSlittedDescription=splitDescription(serviceTrafficPlan.
 * getaEndPortCustomDesc(), 'A'); if(workOrderSlittedDescription!=null){ String
 * description=""; if(workOrderSlittedDescription.getPort()!=null){
 * description+=workOrderSlittedDescription.getPort()+"\n"; }
 * if(workOrderSlittedDescription.getUserSide()!=null){
 * description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n"; }
 * serviceProvisionningWOInfo.setConnectionDetailsAEndData(description); } }
 * }else if(NetworkServiceTechnology.SDH==serviceRequest.getTechnology()){
 * String description="";
 * 
 * if(serviceTrafficPlan.getaEndUserSideDesc()!=null &&
 * !serviceTrafficPlan.getaEndUserSideDesc().isEmpty()){
 * WorkOrderSlittedDescription
 * workOrderSlittedDescription=splitDescription(serviceTrafficPlan.
 * getaEndUserSideDesc(), 'A'); if(workOrderSlittedDescription!=null){
 * if(workOrderSlittedDescription.getSlot()!=null){
 * description+=workOrderSlittedDescription.getSlot()+"\n"; } else
 * if(workOrderSlittedDescription.getAggid2()!=null){
 * description+=workOrderSlittedDescription.getAggid2()+"\n"; }
 * if(workOrderSlittedDescription.getUserSide()!=null){
 * description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+" \n";
 * } } } serviceProvisionningWOInfo.setConnectionDetailsAEndData(description); }
 * else if(NetworkServiceTechnology.SDH_HP==serviceRequest.getTechnology()){
 * String description="";
 * 
 * if(serviceTrafficPlan.getaEndUserSideDesc()!=null &&
 * !serviceTrafficPlan.getaEndUserSideDesc().isEmpty()){
 * WorkOrderSlittedDescription
 * workOrderSlittedDescription=splitDescription(serviceTrafficPlan.
 * getaEndUserSideDesc(), 'A'); if(workOrderSlittedDescription!=null){
 * if(workOrderSlittedDescription.getSlot()!=null){
 * description+=workOrderSlittedDescription.getSlot()+"\n"; } else
 * if(workOrderSlittedDescription.getAgg2()!=null){
 * description+=workOrderSlittedDescription.getAgg2()+"\n"; }
 * if(workOrderSlittedDescription.getUserSide()!=null){
 * description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n"; }
 * } } serviceProvisionningWOInfo.setConnectionDetailsAEndData(description); } }
 * if(serviceTrafficPlan.getzEndTribNo()==null){
 * if(NetworkServiceTechnology.IP==serviceRequest.getTechnology()){
 * WorkOrderSlittedDescription
 * workOrderSlittedDescription=splitDescription(serviceTrafficPlan.
 * getzEndPortCustomDesc(), 'B'); if(workOrderSlittedDescription!=null){ String
 * description=""; if(workOrderSlittedDescription.getPort()!=null){
 * description+=workOrderSlittedDescription.getPort()+"\n"; }
 * if(workOrderSlittedDescription.getUserSide()!=null){
 * description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n"; }
 * serviceProvisionningWOInfo.setConnectionDetailsZEndData(description);} }else
 * if(NetworkServiceTechnology.SDH==serviceRequest.getTechnology()){ String
 * description="";
 * 
 * if(serviceTrafficPlan.getzEndUserSideDesc()!=null &&
 * !serviceTrafficPlan.getzEndUserSideDesc().isEmpty()){
 * WorkOrderSlittedDescription
 * workOrderSlittedDescription=splitDescription(serviceTrafficPlan.
 * getzEndUserSideDesc(), 'B'); if(workOrderSlittedDescription!=null){
 * if(workOrderSlittedDescription.getSlot()!=null){
 * description+=workOrderSlittedDescription.getSlot()+"\n"; } else
 * if(workOrderSlittedDescription.getAggid2()!=null){
 * description+=workOrderSlittedDescription.getAggid2()+"\n"; }
 * if(workOrderSlittedDescription.getUserSide()!=null){
 * description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n"; }
 * } } serviceProvisionningWOInfo.setConnectionDetailsZEndData(description); }
 * else if(NetworkServiceTechnology.SDH_HP==serviceRequest.getTechnology()){
 * String description="";
 * 
 * if(serviceTrafficPlan.getzEndUserSideDesc()!=null &&
 * !serviceTrafficPlan.getzEndUserSideDesc().isEmpty()){
 * WorkOrderSlittedDescription
 * workOrderSlittedDescription=splitDescription(serviceTrafficPlan.
 * getzEndUserSideDesc(), 'B'); if(workOrderSlittedDescription!=null){
 * if(workOrderSlittedDescription.getSlot()!=null){
 * description+=workOrderSlittedDescription.getSlot()+"\n"; } else
 * if(workOrderSlittedDescription.getAgg2()!=null){
 * description+=workOrderSlittedDescription.getAgg2()+"\n"; }
 * if(workOrderSlittedDescription.getUserSide()!=null){
 * description+=" USERSIDE>> "+workOrderSlittedDescription.getUserSide()+"\n"; }
 * } } serviceProvisionningWOInfo.setConnectionDetailsZEndData(description); } }
 * } }catch (Exception e) {
 * Log.error("Error while modify on Customer Specific Data"); }
 * 
 * }
 * 
 * private static void setPortDescription(TransferredNetworkServiceTrafficPlan
 * serviceTrafficPlan ,TransferredNetworkServiceProvisionningWOInfo
 * serviceProvisionningWOInfo) {
 * if(NetworkServiceTechnology.IP==serviceProvisionningWOInfo.getTechnology()){
 * if(serviceProvisionningWOInfo.getaEndAggPort()!=null)
 * serviceProvisionningWOInfo.getaEndAggPort().setDescription(
 * serviceProvisionningWOInfo.getaEndAggPort().getCaption());
 * if(serviceProvisionningWOInfo.getzEndAggPort()!=null)
 * serviceProvisionningWOInfo.getzEndAggPort().setDescription(
 * serviceProvisionningWOInfo.getzEndAggPort().getCaption()); }else{
 * if(serviceProvisionningWOInfo.getaEndAggPort()!=null){ String portDescription
 * =getSlotAndPortFromInterfaceKey(serviceProvisionningWOInfo.getaEndAggPort().
 * getKey()); portDescription+=serviceTrafficPlan.getaEndAggKlm()!=null
 * ?" "+serviceTrafficPlan.getaEndAggKlm():" ";
 * serviceProvisionningWOInfo.getaEndAggPort().setDescription(portDescription);
 * } if(serviceProvisionningWOInfo.getzEndAggPort()!=null){ String
 * portDescription
 * =getSlotAndPortFromInterfaceKey(serviceProvisionningWOInfo.getzEndAggPort().
 * getKey()); portDescription+=serviceTrafficPlan.getzEndAggKlm()!=null
 * ?" "+serviceTrafficPlan.getzEndAggKlm():" ";
 * serviceProvisionningWOInfo.getzEndAggPort().setDescription(portDescription);
 * } } }
 * 
 * private static void
 * setAendZendData(TransferredNetworkServiceProvisionningWOInfo
 * serviceProvisionningWOInfo,TransferredNetworkServiceRequest serviceRequest,
 * TransferredNetworkServiceTrafficPlan serviceTrafficPlan) { String
 * connectionDetailsAEndData=""; String connectionDetailsZEndData="";
 * if(serviceRequest!=null){ //
 * if(NetworkServiceTechnology.IP==serviceRequest.getTechnology()){ //
 * if(serviceTrafficPlan.getaEndAggPort()!=null) //
 * connectionDetailsAEndData=serviceTrafficPlan.getaEndAggPort().getCaption()!=
 * null ?serviceTrafficPlan.getaEndAggPort().getCaption():""; //
 * if(serviceTrafficPlan.getzEndAggPort()!=null) //
 * connectionDetailsZEndData=serviceTrafficPlan.getzEndAggPort().getCaption()!=
 * null ?serviceTrafficPlan.getzEndAggPort().getCaption():""; // } // else
 * if(NetworkServiceTechnology.SDH==serviceRequest.getTechnology() ||
 * NetworkServiceTechnology.SDH_HP==serviceRequest.getTechnology()) {
 * if(serviceTrafficPlan.getaEndTribNo()!=null){
 * connectionDetailsAEndData=getFormatedSlotAndPortFromInterfaceKey(
 * serviceTrafficPlan.getaEndTribNo().getKey());
 * connectionDetailsAEndData+=serviceTrafficPlan.getaEndKlm()!=null
 * ?" "+serviceTrafficPlan.getaEndKlm():" ";
 * 
 * } if(serviceTrafficPlan.getzEndTribNo()!=null){
 * 
 * connectionDetailsZEndData=getFormatedSlotAndPortFromInterfaceKey(
 * serviceTrafficPlan.getzEndTribNo().getKey());
 * connectionDetailsZEndData+=serviceTrafficPlan.getzEndKlm()!=null
 * ?" "+serviceTrafficPlan.getzEndKlm():" "; } }
 * if(connectionDetailsAEndData==null || connectionDetailsAEndData.length()==0){
 * connectionDetailsAEndData=serviceTrafficPlan.getaEndPortCustomDesc()!=null?
 * serviceTrafficPlan.getaEndPortCustomDesc():"" ; }
 * if(connectionDetailsZEndData==null || connectionDetailsZEndData.length()==0){
 * connectionDetailsZEndData=serviceTrafficPlan.getzEndPortCustomDesc()!=null?
 * serviceTrafficPlan.getzEndPortCustomDesc():""; }
 * connectionDetailsAEndData+="\n"; connectionDetailsZEndData+="\n";
 * if(serviceTrafficPlan.getaEndUserSideDesc()!=null &&
 * serviceTrafficPlan.getaEndUserSideDesc().length()>0)
 * connectionDetailsAEndData+="Description : "+serviceTrafficPlan.
 * getaEndUserSideDesc(); if(serviceTrafficPlan.getzEndUserSideDesc()!=null &&
 * serviceTrafficPlan.getzEndUserSideDesc().length()>0)
 * connectionDetailsZEndData+="Description : "+serviceTrafficPlan.
 * getzEndUserSideDesc(); connectionDetailsAEndData+="\n";
 * connectionDetailsZEndData+="\n";
 * 
 * if( serviceTrafficPlan.getaEndMainMdfPort()!=null &&
 * !serviceTrafficPlan.getaEndMainMdfPort().isEmpty())
 * connectionDetailsAEndData+=" Operator DDF:"+serviceTrafficPlan.
 * getaEndMainMdfPort(); if( serviceTrafficPlan.getzEndMainMdfport()!=null &&
 * !serviceTrafficPlan.getzEndMainMdfport().isEmpty())
 * connectionDetailsZEndData+=" Operator DDF:"+serviceTrafficPlan.
 * getzEndMainMdfport(); connectionDetailsAEndData+="\n";
 * connectionDetailsZEndData+="\n";
 * 
 * if(NetworkServiceTechnology.SDH==serviceRequest.getTechnology() ||
 * NetworkServiceTechnology.SDH_HP==serviceRequest.getTechnology()){ if(
 * serviceTrafficPlan.getaEndVendorMdfPort()!=null &&
 * !serviceTrafficPlan.getaEndVendorMdfPort().isEmpty())
 * connectionDetailsAEndData+=" Vendor DDF:"+serviceTrafficPlan.
 * getaEndVendorMdfPort(); if( serviceTrafficPlan.getzEndVendorMdfPort()!=null
 * && !serviceTrafficPlan.getzEndVendorMdfPort().isEmpty())
 * connectionDetailsZEndData+=" Vendor DDF:"+serviceTrafficPlan.
 * getzEndVendorMdfPort(); connectionDetailsAEndData+="\n";
 * connectionDetailsZEndData+="\n"; }
 * 
 * } serviceProvisionningWOInfo.setConnectionDetailsAEndData(
 * connectionDetailsAEndData);
 * serviceProvisionningWOInfo.setConnectionDetailsZEndData(
 * connectionDetailsZEndData); }
 * 
 * private static String setReportTitle(TransferredNetworkServiceRequest
 * serviceRequest, TransferredNetworkServiceTrafficPlan serviceTrafficPlan) {
 * if(serviceTrafficPlan!=null && serviceRequest!=null &&
 * serviceRequest.getTechnology()!=null && serviceRequest.getWorkOrderNb()!=null
 * && serviceTrafficPlan.getaEndNode()!=null ){ String
 * title=serviceRequest.getTechnology() +" ";
 * title+=serviceTrafficPlan.getaEndNode().getManufacturer()!=null
 * ?serviceTrafficPlan.getaEndNode().getManufacturer():"";
 * title+=" WORK ORDER WONO ";
 * title+=serviceRequest.getWorkOrderNb()!=null?serviceRequest.getWorkOrderNb().
 * toString():""; return title.toUpperCase(); } return ""; } public static
 * String getSlotAndPortFromInterfaceKey(String interfaveKey){
 * if(interfaveKey==null || !interfaveKey.contains("/")) return ""; String[]
 * slpitedKey=interfaveKey.split("/"); if(slpitedKey.length<3) return ""; return
 * slpitedKey[slpitedKey.length-3]+"."+slpitedKey[slpitedKey.length-1]; }
 * 
 * public static String getFormatedSlotAndPortFromInterfaceKey(String
 * interfaveKey){ if(interfaveKey==null || !interfaveKey.contains("/")) return
 * ""; String[] slpitedKey=interfaveKey.split("/"); if(slpitedKey.length<3)
 * return ""; return
 * "S"+slpitedKey[slpitedKey.length-3]+"-"+slpitedKey[slpitedKey.length-1]; }
 * public static WorkOrderSlittedDescription splitDescription(String
 * description,char aOrBPrefix){ WorkOrderSlittedDescription result=new
 * WorkOrderSlittedDescription(); String slotLbl="SLOT_"+aOrBPrefix; String
 * userSideLbl="USERSIDE_"+aOrBPrefix; String portLbl="PORT_"+aOrBPrefix; String
 * agg1="AGG1_"+aOrBPrefix; String agg2="AGG2_"+aOrBPrefix; String
 * aggid2="AGGID2_"+aOrBPrefix;
 * 
 * String slitter="|"; String equalsSlitter="="; if(description==null ||
 * description.isEmpty()) return result; if(description.contains(slitter)){
 * String[] splited=description.split("\\"+slitter); for (String string :
 * splited) { if(string!=null && string.contains(equalsSlitter)){ String
 * value=string.substring(string.lastIndexOf(equalsSlitter)+1); if(value!=null
 * && !value.isEmpty()){ if(string.toUpperCase().contains(slotLbl) ){
 * result.setSlot(value); } if(string.toUpperCase().contains(userSideLbl)){
 * result.setUserSide(value); } if(string.toUpperCase().contains(portLbl)){
 * result.setPort(value); } if(string.toUpperCase().contains(agg1)){
 * result.setAgg1(value); } if(string.toUpperCase().contains(agg2)){
 * result.setAgg2(value); } if(string.toUpperCase().contains(aggid2)){
 * result.setAggid2(value); } } } } }
 * 
 * return result; } }
 * 
 */