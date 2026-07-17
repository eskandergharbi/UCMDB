package com.nettom.ace.ucmdb.domain.model.service.model;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class DetailTrLink implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String interface1 = "";
	private String interface2 = "";
	private String board1 = "";
	private String board2 = "";
	private String dfdPort1 = "";
	private String dfdPort2 = "";
	private String trLinkLabel = "";
	private Node node1;
	private Node node2;
	private String interfaceIP1 = "";
	private String interfaceMask1 = "";
	private String subinterface1 = "";
	private String routingRecord1 = "";
	private String vlan1 = "";
	private String vrf1 = "";
	private String hsrp1 = "";
	private String ospf1 = "";
	private String interfaceIP2 = "";
	private String interfaceMask2 = "";
	private String subinterface2 = "";
	private String routingRecord2 = "";
	private String vlan2 = "";
	private String vrf2 = "";
	private String hsrp2 = "";
	private String ospf2 = "";
	private String portChannelInfo1 = "";
	private String portChannelInfo2 = "";
	private String additionalInfo = "";
	
	// filled for logical circuit
	private String trLinkId;
	private String interface1Id;
	private InterfaceTypeForCircuit interfaceType1;
	private String interface2Id;
	private InterfaceTypeForCircuit interfaceType2;
	
	public DetailTrLink() {
		
	}
	
	public String getInterface1() {
		return interface1;
	}
	
	public void setInterface1(String interface1) {
		this.interface1 = interface1;
	}
	
	public String getInterface2() {
		return interface2;
	}
	
	public void setInterface2(String interface2) {
		this.interface2 = interface2;
	}
	
	public String getDfdPort1() {
		return dfdPort1;
	}
	
	public void setDfdPort1(String dfdPort1) {
		this.dfdPort1 = dfdPort1;
	}
	
	public String getDfdPort2() {
		return dfdPort2;
	}
	
	public void setDfdPort2(String dfdPort2) {
		this.dfdPort2 = dfdPort2;
	}
	
	public String getTrLinkLabel() {
		return trLinkLabel;
	}
	
	public void setTrLinkLabel(String trLinkLabel) {
		this.trLinkLabel = trLinkLabel;
	}
	
	public Node getNode1() {
		return node1;
	}
	
	public void setNode1(Node node1) {
		this.node1 = node1;
	}
	
	public Node getNode2() {
		return node2;
	}
	
	public void setNode2(Node node2) {
		this.node2 = node2;
	}
	
	public String getInterfaceIP1() {
		return interfaceIP1;
	}
	
	public void setInterfaceIP1(String interfaceIP1) {
		this.interfaceIP1 = interfaceIP1;
	}
	
	public String getInterfaceMask1() {
		return interfaceMask1;
	}
	
	public void setInterfaceMask1(String interfaceMask1) {
		this.interfaceMask1 = interfaceMask1;
	}
	
	public String getSubinterface1() {
		return subinterface1;
	}
	
	public void setSubinterface1(String subinterface1) {
		this.subinterface1 = subinterface1;
	}
	
	public String getRoutingRecord1() {
		return routingRecord1;
	}
	
	public void setRoutingRecord1(String routingRecord1) {
		this.routingRecord1 = routingRecord1;
	}
	
	public String getVlan1() {
		return vlan1;
	}
	
	public void setVlan1(String vlan1) {
		this.vlan1 = vlan1;
	}
	
	public String getVrf1() {
		return vrf1;
	}
	
	public void setVrf1(String vrf1) {
		this.vrf1 = vrf1;
	}
	
	public String getHsrp1() {
		return hsrp1;
	}
	
	public void setHsrp1(String hsrp1) {
		this.hsrp1 = hsrp1;
	}
	
	public String getOspf1() {
		return ospf1;
	}
	
	public void setOspf1(String ospf1) {
		this.ospf1 = ospf1;
	}
	
	public String getInterfaceIP2() {
		return interfaceIP2;
	}
	
	public void setInterfaceIP2(String interfaceIP2) {
		this.interfaceIP2 = interfaceIP2;
	}
	
	public String getInterfaceMask2() {
		return interfaceMask2;
	}
	
	public void setInterfaceMask2(String interfaceMask2) {
		this.interfaceMask2 = interfaceMask2;
	}
	
	public String getSubinterface2() {
		return subinterface2;
	}
	
	public void setSubinterface2(String subinterface2) {
		this.subinterface2 = subinterface2;
	}
	
	public String getRoutingRecord2() {
		return routingRecord2;
	}
	
	public void setRoutingRecord2(String routingRecord2) {
		this.routingRecord2 = routingRecord2;
	}
	
	public String getVlan2() {
		return vlan2;
	}
	
	public void setVlan2(String vlan2) {
		this.vlan2 = vlan2;
	}
	
	public String getVrf2() {
		return vrf2;
	}
	
	public void setVrf2(String vrf2) {
		this.vrf2 = vrf2;
	}
	
	public String getHsrp2() {
		return hsrp2;
	}
	
	public void setHsrp2(String hsrp2) {
		this.hsrp2 = hsrp2;
	}
	
	public String getOspf2() {
		return ospf2;
	}
	
	public void setOspf2(String ospf2) {
		this.ospf2 = ospf2;
	}

	public String getTrLinkId() {
	    return trLinkId;
    }

	public void setTrLinkId(String trLinkId) {
	    this.trLinkId = trLinkId;
    }

	public String getInterface1Id() {
		return interface1Id;
	}

	public void setInterface1Id(String interface1Id) {
		this.interface1Id = interface1Id;
	}

	public String getInterface2Id() {
		return interface2Id;
	}

	public void setInterface2Id(String interface2Id) {
		this.interface2Id = interface2Id;
	}

	public InterfaceTypeForCircuit getInterfaceType1() {
		return interfaceType1;
	}

	public void setInterfaceType1(InterfaceTypeForCircuit interfaceType1) {
		this.interfaceType1 = interfaceType1;
	}

	public InterfaceTypeForCircuit getInterfaceType2() {
		return interfaceType2;
	}

	public void setInterfaceType2(InterfaceTypeForCircuit interfaceType2) {
		this.interfaceType2 = interfaceType2;
	}
	
	public String getPortChannelInfo1() {
		return portChannelInfo1;
	}
	
	public void setPortChannelInfo1(String portChannelInfo1) {
		this.portChannelInfo1 = portChannelInfo1;
	}
	
	public String getPortChannelInfo2() {
		return portChannelInfo2;
	}
	
	public void setPortChannelInfo2(String portChannelInfo2) {
		this.portChannelInfo2 = portChannelInfo2;
	}
	
	public String getBoard1() {
	    return board1;
    }

	public void setBoard1(String board1) {
	    this.board1 = board1;
    }

	public String getBoard2() {
	    return board2;
    }

	public void setBoard2(String board2) {
	    this.board2 = board2;
    }

	public String getAdditionalInfo() {
	    return additionalInfo;
    }

	public void setAdditionalInfo(String additionalInfo) {
	    this.additionalInfo = additionalInfo;
    }
	
}