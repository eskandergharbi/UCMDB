package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.io.Serializable;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;

public class NodeInterfaceInfo implements Serializable {
	
	/**
     * 
     */
	private static final long serialVersionUID = 1L;
	
	public static enum INFOTYPE {
		
		TrLink, DfdPORT, CCInformation, IPData, ProvisionedCircuit, ProvisionedCircuitHop, CircuitIn, CircuitOut, SignalFlow, ProvisionedLamdda, Service, OSPConnection, LogicalCircuit, Traffics, AddditionalInfo, IPDataV6, LinkLocal,SUBNO,AllocationStatus ;
		
		public String toString() {
			
			switch (this)
			{
				case DfdPORT:
					return "DDF Port";
				case AllocationStatus:
					return "Allocation Status";
				default:
					return super.toString();
			}
		}
	}
	
	private INFOTYPE type;
	private Object info;
	
	public NodeInterfaceInfo(INFOTYPE type, Object info) {
		this.type = type;
		this.info = info;
	}
	
	public INFOTYPE getType() {
		return type;
	}
	
	public Object getInfo() {
		return info;
	}
	
	@Override
	public String toString() {
		String toString = type + " : ";
		if(info instanceof TransmissionLink)
			toString += ((TransmissionLink) info).getNptName() + "\n";
		else if(info instanceof SignalFlow)
			toString += ((SignalFlow) info).getDescription() + "\n";
		else if(info instanceof LambdaService)
			toString += ((LambdaService) info).getName() + "\n";
		else if(info instanceof LambdaRoute)
			toString += ((LambdaRoute) info).getName() + "\n";
		else if(info instanceof CircuitTraffic)
			toString += ((CircuitTraffic) info).getName() + "\n";
		else if(info instanceof CircuitTrafficDestination)
			toString += ((CircuitTrafficDestination) info).getName() + "\n";
		else if(info instanceof CCInformation)
			toString += ((CCInformation) info).getDesciption() + "\n";
		else if(info instanceof DdfPort)
		{
			DdfPort ddfPort = (DdfPort) info;
			toString += ddfPort.getKey() + " " + ddfPort.getPortName() + "\n";
		}
		else if(info instanceof IPData)
			toString += "@" + ((IPData) info).getIpAddress() + "\n";

		else if(info instanceof IPDataV6)
			toString += "@" + ((IPDataV6) info).getIpAddress() + "\n";

		else if(info instanceof NodeInterfaceSubscriberNumbers){
			List<String> subscribersNumbers=((NodeInterfaceSubscriberNumbers) info).getSubscribersNumbers();
			String allSubNb="";
			for(String subno:subscribersNumbers){
				allSubNb+=subno+"-";
			}
			allSubNb=allSubNb.substring(0, allSubNb.length()-1);
			toString += allSubNb + "\n";
		}
		
		else if(info instanceof NodeInterfaceSubscriberStatuses){
			List<CustomerServiceNeRelationStatus> statuses=((NodeInterfaceSubscriberStatuses) info).getStatuses();
			String allStatuses="";
			for(CustomerServiceNeRelationStatus status :statuses){
				allStatuses+= status.toString()+"-";
			}
			allStatuses=allStatuses.substring(0, allStatuses.length()-1);
			toString += allStatuses + "\n";
			
		}				else
			toString += info + "\n";
		return toString;
	}
	
	public boolean canBeWithoutBoard() {
		if(type == INFOTYPE.ProvisionedCircuit || type == INFOTYPE.ProvisionedCircuitHop || type == INFOTYPE.DfdPORT)
			return true;
		return false;
	}
	
	public static class NodeInterfaceSubscriberNumbers{

		List<String> subscribersNumbers;

		public NodeInterfaceSubscriberNumbers(){
		}

		public List<String> getSubscribersNumbers() {
			return subscribersNumbers;
		}

		public void setSubscribersNumbers(List<String> subscribersNumbers) {
			this.subscribersNumbers = subscribersNumbers;
		}
		
	}

	public static class NodeInterfaceSubscriberStatuses{

		List<CustomerServiceNeRelationStatus> statuses;

		public NodeInterfaceSubscriberStatuses(){
		}

		public List<CustomerServiceNeRelationStatus> getStatuses() {
			return statuses;
		}

		public void setStatuses(List<CustomerServiceNeRelationStatus> statuses) {
			this.statuses = statuses;
		}		
	}
}