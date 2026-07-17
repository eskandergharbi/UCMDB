package com.nettom.ace.ucmdb.ui.utils;

import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightNodeSiteDto;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightShelf;
import com.nettom.ace.ucmdb.domain.dto.LightSlot;
import com.nettom.ace.ucmdb.domain.dto.LightSubInterface;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QNetStatus;
import com.nettom.ace.ucmdb.domain.model.QOperator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.GNodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.model.catalog.MfsType;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.QAdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.QAtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBscType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCircuitType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.QDxxType;
import com.nettom.ace.ucmdb.domain.model.catalog.QENodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.QGNodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.QGgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.QHlrType;
import com.nettom.ace.ucmdb.domain.model.catalog.QHssType;
import com.nettom.ace.ucmdb.domain.model.catalog.QIduType;
import com.nettom.ace.ucmdb.domain.model.catalog.QInvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.QIpclkType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMduType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMfsType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMmeType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMscType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMssType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.catalog.QNodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.QOdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.QOntType;
import com.nettom.ace.ucmdb.domain.model.catalog.QOpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.QPgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.QRanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.QRepeaterType;
import com.nettom.ace.ucmdb.domain.model.catalog.QRncType;
import com.nettom.ace.ucmdb.domain.model.catalog.QRouterType;
import com.nettom.ace.ucmdb.domain.model.catalog.QSRanControllerType;
import com.nettom.ace.ucmdb.domain.model.catalog.QSgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.QSgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.QSiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.QSiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.QSitePriority;
import com.nettom.ace.ucmdb.domain.model.catalog.QSmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.catalog.QTrauBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QTrauType;
import com.nettom.ace.ucmdb.domain.model.catalog.QWdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.QXDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.QXdslBoxType;
import com.nettom.ace.ucmdb.domain.model.catalog.QZoneType;
import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RepeaterType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.QServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QMaskType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QSpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.common.customer.QCustomer;
import com.nettom.ace.ucmdb.domain.model.common.customer.QCustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.customer.QInvCustomer;
import com.nettom.ace.ucmdb.domain.model.dto.nodeinterface.PortChannelDto;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathwayType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.QAdm;
import com.nettom.ace.ucmdb.domain.model.network.QCircuit;
import com.nettom.ace.ucmdb.domain.model.network.QCircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QCircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.QCoreElement;
import com.nettom.ace.ucmdb.domain.model.network.QElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.QExchange;
import com.nettom.ace.ucmdb.domain.model.network.QGgsn;
import com.nettom.ace.ucmdb.domain.model.network.QIdu;
import com.nettom.ace.ucmdb.domain.model.network.QMDU;
import com.nettom.ace.ucmdb.domain.model.network.QMdf;
import com.nettom.ace.ucmdb.domain.model.network.QMgw;
import com.nettom.ace.ucmdb.domain.model.network.QMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QMsc;
import com.nettom.ace.ucmdb.domain.model.network.QMss;
import com.nettom.ace.ucmdb.domain.model.network.QMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QONT;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QRanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.QSgsn;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.model.network.QXDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QMME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.Role4G;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QMfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2G;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfPort;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QCategory;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QNodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3G;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.networkservice.QNetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QPortChannelInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QRole;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfPort;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.QInvServiceAccount;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.QServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.QInvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.QInvZone;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvSubInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvQinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrauBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvAccessListRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRoutingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QUcmdbInvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.UcmdbInvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvRouter;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.QInvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvManufacturer;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvManufacturer;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvPassiveCategory;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QNodeInterfacesView;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.model.view.warehouse.InvWarehouseView;
import com.nettom.ace.ucmdb.domain.model.view.warehouse.QInvWarehouseView;
import com.nettom.ace.ucmdb.domain.model.vlan.QQinQCustomerVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QQinQServiceOuterVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQCustomerVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQServiceOuterVlan;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.AdmService;
import com.nettom.ace.ucmdb.domain.service.AtmSwitchServcie;
import com.nettom.ace.ucmdb.domain.service.BTSService;
import com.nettom.ace.ucmdb.domain.service.BscService;
import com.nettom.ace.ucmdb.domain.service.CircuitService;
import com.nettom.ace.ucmdb.domain.service.CircuitTrafficDestinationService;
import com.nettom.ace.ucmdb.domain.service.CircuitTrafficService;
import com.nettom.ace.ucmdb.domain.service.CoreElementService;
import com.nettom.ace.ucmdb.domain.service.CustomerNERelationService;
import com.nettom.ace.ucmdb.domain.service.CustomerService;
import com.nettom.ace.ucmdb.domain.service.ENodeBService;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.GgsnService;
import com.nettom.ace.ucmdb.domain.service.IduService;
import com.nettom.ace.ucmdb.domain.service.MMEService;
import com.nettom.ace.ucmdb.domain.service.MfsService;
import com.nettom.ace.ucmdb.domain.service.MgwService;
import com.nettom.ace.ucmdb.domain.service.MscService;
import com.nettom.ace.ucmdb.domain.service.MssService;
import com.nettom.ace.ucmdb.domain.service.MultiTechnologyAccessService;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.NodeBService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfacesViewService;
import com.nettom.ace.ucmdb.domain.service.NodeSlotService;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.PassiveElementStatusService;
import com.nettom.ace.ucmdb.domain.service.PortChannelInterfaceService;
import com.nettom.ace.ucmdb.domain.service.QinQCustomerVlanService;
import com.nettom.ace.ucmdb.domain.service.QinQServiceOuterVlanService;
import com.nettom.ace.ucmdb.domain.service.RanBsNodeService;
import com.nettom.ace.ucmdb.domain.service.RncService;
import com.nettom.ace.ucmdb.domain.service.RoleService;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.SgsnService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.WdmService;
import com.nettom.ace.ucmdb.domain.service.catalog.AdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.AtmSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BtsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CircuitTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CoreelementTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.DxxTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ENodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EthernetSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.GNodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.GgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.HlrTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.HssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvManufacturerService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvServiceBandwidthService;
import com.nettom.ace.ucmdb.domain.service.catalog.IpclkTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MaskTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MfsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MmeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MultiTechnologyAccessTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.NodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.OdfTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.OntTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.OpticalSplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.PgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RanBsNodeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RepeaterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SRanControllerTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ServiceBandwidthService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SiteCategoryService;
import com.nettom.ace.ucmdb.domain.service.catalog.SiteManagerService;
import com.nettom.ace.ucmdb.domain.service.catalog.SitePriorityService;
import com.nettom.ace.ucmdb.domain.service.catalog.SmartExtensionTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SpliceModuleTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.WdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.XDSLSplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.XdslBoxTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ZoneTypeService;
import com.nettom.ace.ucmdb.domain.service.common.ServiceTypeConfigurationService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.XdslBoxService;
import com.nettom.ace.ucmdb.domain.service.networkservice.InvNetworkServiceProvisionningService;
import com.nettom.ace.ucmdb.domain.service.networkservice.NetworkServiceTrafficPlanService;
import com.nettom.ace.ucmdb.domain.service.view.InvAccessListRecordService;
import com.nettom.ace.ucmdb.domain.service.view.InvBoardService;
import com.nettom.ace.ucmdb.domain.service.view.InvBscService;
import com.nettom.ace.ucmdb.domain.service.view.InvConfiguredRingService;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameService;
import com.nettom.ace.ucmdb.domain.service.view.InvCustomerService;
import com.nettom.ace.ucmdb.domain.service.view.InvENodeBService;
import com.nettom.ace.ucmdb.domain.service.view.InvGgsnService;
import com.nettom.ace.ucmdb.domain.service.view.InvHlrService;
import com.nettom.ace.ucmdb.domain.service.view.InvHssService;
import com.nettom.ace.ucmdb.domain.service.view.InvIPPrefixRecordService;
import com.nettom.ace.ucmdb.domain.service.view.InvLocationAreaService;
import com.nettom.ace.ucmdb.domain.service.view.InvLogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvMgwService;
import com.nettom.ace.ucmdb.domain.service.view.InvMmeService;
import com.nettom.ace.ucmdb.domain.service.view.InvMscService;
import com.nettom.ace.ucmdb.domain.service.view.InvMssService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeShelfService;
import com.nettom.ace.ucmdb.domain.service.view.InvOdfService;
import com.nettom.ace.ucmdb.domain.service.view.InvOpticalSplitterService;
import com.nettom.ace.ucmdb.domain.service.view.InvOspPathwayService;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveCategoryService;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvPgwService;
import com.nettom.ace.ucmdb.domain.service.view.InvQinQP2PIllVlanService;
import com.nettom.ace.ucmdb.domain.service.view.InvRadioAntennaService;
import com.nettom.ace.ucmdb.domain.service.view.InvRncService;
import com.nettom.ace.ucmdb.domain.service.view.InvRouterService;
import com.nettom.ace.ucmdb.domain.service.view.InvRoutingAreaService;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceAccountService;
import com.nettom.ace.ucmdb.domain.service.view.InvSgsnService;
import com.nettom.ace.ucmdb.domain.service.view.InvSgwService;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.domain.service.view.InvSlaConfigurationService;
import com.nettom.ace.ucmdb.domain.service.view.InvSubInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvTrackingAreaService;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkTypeService;
import com.nettom.ace.ucmdb.domain.service.view.InvTrauBoardService;
import com.nettom.ace.ucmdb.domain.service.view.InvVpnService;
import com.nettom.ace.ucmdb.domain.service.view.InvWarehouseService;
import com.nettom.ace.ucmdb.domain.service.view.InvWdmService;
import com.nettom.ace.ucmdb.domain.service.view.InvZoneService;
import com.nettom.ace.ucmdb.domain.service.view.UcmdbInvNodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
import com.nettom.ace.ucmdb.ui.explorer.dataprovider.LambdaRouteHopDataProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;

@Service
public class UcmdbDataProvider {

	private static final String LIKE_SEARCH_VAR = "%";
	private InvWarehouseService invWarehouseService;
	private SiteManagerService siteManagerService;
	private SiteCategoryService siteCategoryService;
	private SitePriorityService sitePriorityService;
	@Autowired
	private InvRncService invRncService;
	@Autowired
    private InvCopperDistributionFrameService invCopperDistributionFrameService;  // ← AJOUTE ÇA
	@Autowired
	private InvSiteService invSiteService;
	@Autowired
	private InvZoneService invZoneService;
	@Autowired
	private InvServiceAccountService invServiceAccount;
	@Autowired
	private QinQServiceOuterVlanService qinQServiceOuterVlanService;
	@Autowired
	private QinQCustomerVlanService qinQCustomerVlanService;
	@Autowired
	private InvQinQP2PIllVlanService invQinQP2PIllVlanService;
	@Autowired
	private InvBscService invBscService;
	@Autowired
	private BtsTypeService btsTypeService;
	@Autowired
	private NodeBTypeService nodeBTypeService;
	@Autowired
	private GNodeBTypeService gNodeBTypeService;
	@Autowired
	private ENodeBTypeService enodeBTypeService;
	@Autowired
	private BscTypeService bscTypeService;
	@Autowired
	private RncTypeService rncTypeService;
	@Autowired
	private RanBsNodeTypeService ranBsNodeTypeService;
	@Autowired
	private SRanControllerTypeService sRanControllerTypeService;
	@Autowired
	private InvRadioAntennaService invRadioAntennaService;
	@Autowired
	private InvENodeBService invENodeBService;
	@Autowired
	private InvMmeService invMmeService;
	@Autowired
	private InvSgwService invSgwService;
	@Autowired
	private IduTypeService iduTypeService;
	@Autowired
	private AdmTypeService admTypeService;
	@Autowired
	private InvMgwService invMgwService;
	@Autowired
	private InvGgsnService invGgsnService;
	@Autowired
	private InvRoutingAreaService invGsmRoutingAreaService;
	@Autowired
	private InvSgsnService invSgsnService;
	@Autowired
	private InvTrauBoardService invTrauBoardService;
	@Autowired
	private InvMssService invMssService;
	@Autowired
	private InvMscService invMscService;
	@Autowired
	private RouterTypeService routerTypeService;
	@Autowired
	private EthernetSwitchTypeService ethernetSwitchTypeService;
	@Autowired
	private MultiTechnologyAccessTypeService multiTechnologyAccessTypeService;
	@Autowired
	private MduTypeService mduTypeService;
	@Autowired
	private WdmTypeService wdmTypeService;
	@Autowired
	private CoreelementTypeService coreelementTypeService;
	@Autowired
	private SgsnTypeService sgsnTypeService;
	@Autowired
	private GgsnTypeService ggsnTypeService;
	@Autowired
	private MssTypeService mssTypeService;
	@Autowired
	private MgwTypeService mgwTypeService;
	@Autowired
	private HssTypeService hssTypeService;
	@Autowired
	private HlrTypeService hlrTypeService;
	@Autowired
	private PgwTypeService pgwTypeService;
	@Autowired
	private MscTypeService mscTypeService;
	@Autowired
	private MmeTypeService mmeTypeService;
	@Autowired
	private MfsTypeService mfsTypeService;
	@Autowired
	private TrauTypeService trauTypeService;
	@Autowired
	private TrauBoardTypeService trauBoardTypeService;
	@Autowired
	private IpclkTypeService ipclkTypeService;
	@Autowired
	private SgwTypeService sgwTypeService;
	@Autowired
	private OntTypeService ontTypeService;
	@Autowired
	private OpticalSplitterTypeService opticalSplitterTypeService;
	@Autowired
	private XdslBoxTypeService xdslBoxTypeService;
	@Autowired
	private OdfTypeService odfTypeService;
	@Autowired
	private AtmSwitchTypeService atmSwitchTypeService;
	@Autowired
	private DxxTypeService dxxTypeService;
	@Autowired
	private SmartExtensionTypeService smartExtensionTypeService;
	@Autowired
	private InvCustomerService invCustomerService;
	@Autowired
	private InvServiceAccountService invServiceAccountService;
	@Autowired
	private InvConfiguredRingService invConfiguredRingService;
	@Autowired
	private InvSlaConfigurationService invSlaConfigurationService;
	@Autowired
	private ServiceTypeConfigurationService serviceTypeConfigurationService;
	@Autowired
	private CustomerNERelationService customerNERelationService;
	@Autowired
	private CopperDistributionFrameTypeService copperDistributionFrameTypeService;
	@Autowired
	private ZoneTypeService zoneTypeService;
	@Autowired
	private InvHlrService invHlrService;
	@Autowired
	private InvHssService invHssService;
	@Autowired
	private InvPgwService invPgwService;
	@Autowired
	private InvTrackingAreaService invTacService;
	@Autowired
	private InvLocationAreaService invLocationAreaService;
	@Autowired
	private XDSLSplitterTypeService xdslSplitterTypeService;
	@Autowired
	private CircuitTypeService circuitTypeService;
	@Autowired
	private InvTransmissionLinkTypeService invTransmissionLinkTypeService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private InvBoardService invBoardService;
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private InvLogicalInterfaceService invLogicalInterfaceService;
	@Autowired
	private InvSubInterfaceService invSubInterfaceService;
	@Autowired
	private InvManufacturerService manufacturerService;
	@Autowired
	private InvServiceBandwidthService InvServiceBandwidthService;
	@Autowired
	private UcmdbInvNodeInterfaceService nodeInterfaceService;
	@Autowired
	private InvVpnService invVpnService;
	@Autowired
	private NpsZoneService npsZoneService;
	@Autowired
	private ExchangeService exchangeService;
	@Autowired
	private InvOdfService invOdfService;
	@Autowired
	private OdfService odfService;
	@Autowired
	private InvOpticalSplitterService invOpticalSplitterService;
	@Autowired
	private InvRouterService invRouterService;
	@Autowired
	private MdfCabinetService mdfCabinetService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private WdmService wdmService;
	@Autowired
	private InvWdmService invWdmService;
	@Autowired
	private OdfCabinetService odfCabinetService;
	@Autowired
	private RepeaterTypeService repeaterTypeService;
	@Autowired
	private MultiTechnologyAccessService multiTechnologyAccessService;
	@Autowired
	private MdfService mdfService;
	@Autowired
	private MduService mduService;
	@Autowired
	private InvPassiveCategoryService invPassiveCategoryService;
	@Autowired
	private PortChannelInterfaceService portChannelInterfaceService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private InvNetworkServiceProvisionningService invNetworkServiceProvisionningService;
	@Autowired
	private ServiceBandwidthService serviceBandwidthService;
	@Autowired
	private CustomerService customerService;
	@Autowired
	private InvNodeShelfService invNodeShelfService;
	@Autowired
	private NodeSlotService nodeSlotService;
	@Autowired
	private NodeInterfacesViewService nodeInterfacesViewService;
	@Autowired
	private NetworkServiceTrafficPlanService networkServiceTrafficPlanService;
	@Autowired
	private OspPathwayTypeService ospPathwayTypeService;
	@Autowired
	private FoCableTypeService foCableTypeService;
	@Autowired
	private CopperCableTypeService copperCableTypeService;
	@Autowired
	private MaskTypeService maskTypeService;
	@Autowired
	private InvOspPathwayService invOspPathwayService;
	@Autowired
	private SpliceModuleTypeService spliceModuleTypeService;
	@Autowired
	private CoaxCableTypeService coaxCableTypeService;
	@Autowired
	private NpsAreaService npsAreaService;
	@Autowired
	private InvPassiveElementService invPassiveElementService;
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private PassiveElementStatusService passiveElementStatusService;
	@Autowired
	private RoleService roleService;
	@Autowired
	private InvAccessListRecordService invAccessListRecordService;
	@Autowired
	private InvIPPrefixRecordService invIPPrefixRecordService;

	@Autowired
	private BTSService btsService;
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private CircuitTrafficDestinationService circuitTrafficDestinationService;
	@Autowired
	private BscService bscService;
	@Autowired
	private NodeBService nodeBService;
	@Autowired
	private RncService rncService;
	
	@Autowired
	private MiscTrafficService misctrafficService;
	
	@Autowired
	private EthernetSwitchService ehternetswitchService;
	@Autowired
	private RouterService routerService;
	@Autowired
	private AdmService admService;
	@Autowired
	private AtmSwitchServcie atmswitchService;
	@Autowired
	private IduService iduService;
	@Autowired
	private MgwService mgwService;
	@Autowired
	private MfsService mfsService;
	@Autowired
	private SgsnService sgsnService;
	@Autowired
	private GgsnService ggsnService;
	@Autowired
	private MssService mssService;
	@Autowired
	private RanBsNodeService ranBsService;
	@Autowired
	private OntService ontService;
	@Autowired
	private ENodeBService eNodeBService;
	@Autowired
	private MscService mscService;
	@Autowired
	private MMEService mmeService;
	@Autowired
	private CoreElementService coreElementService;
	@Autowired
	private OpticalSplitterService opticalSplitterService;
	@Autowired
	private XdslBoxService xdslBoxService;
	@Autowired
	private InvTransmissionLinkService invTransmissionLinkService;
	public UcmdbDataProvider(InvWarehouseService invWarehouseService, SiteManagerService siteManagerService,
			SiteCategoryService siteCategoryService, SitePriorityService sitePriorityService, RoleService roleService,
			InvRncService invRncService) {
		this.invWarehouseService = invWarehouseService;
		this.siteManagerService = siteManagerService;
		this.sitePriorityService = sitePriorityService;
		this.siteCategoryService = siteCategoryService;
		this.invRncService = invRncService;
		this.roleService = roleService;
	}

	public DataProvider<InvWarehouseView, String> fetchWarehouses() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invWarehouseService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvWarehouseView.invWarehouseView.warehouseName.likeIgnoreCase(filter))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invWarehouseService.countAnyMatching(QInvWarehouseView.invWarehouseView.warehouseName
					.isNotNull().and(QInvWarehouseView.invWarehouseView.warehouseName.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<SiteManager, String> fetchSiteManagers() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return siteManagerService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QSiteManager.siteManager.name.likeIgnoreCase(filter))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) siteManagerService.countAnyMatching(QSiteManager.siteManager.name.isNotNull()
					.and(QSiteManager.siteManager.name.likeIgnoreCase(filter)));
		});

	}

	public DataProvider<SiteCategory, String> fetchSiteCategories() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return siteCategoryService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QSiteCategory.siteCategory.name.likeIgnoreCase(filter))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) siteCategoryService.countAnyMatching(QSiteCategory.siteCategory.name.isNotNull()
					.and(QSiteCategory.siteCategory.name.likeIgnoreCase(filter)));
		});

	}

	public DataProvider<SitePriority, String> fetchSitePriorities() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return sitePriorityService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QSitePriority.sitePriority.name.likeIgnoreCase(filter))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) sitePriorityService.countAnyMatching(QSitePriority.sitePriority.name.isNotNull()
					.and(QSitePriority.sitePriority.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvRnc, String> fetchRnc(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invRncService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvRnc.invRnc.versionId.eq(versionId).and(QInvRnc.invRnc.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invRncService
					.countAnyMatching(QInvRnc.invRnc.versionId.isNotNull().and(QInvRnc.invRnc.versionId.eq(versionId))
							.and(QInvRnc.invRnc.name.isNotNull().and(QInvRnc.invRnc.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvSite, String> fetchInvSite(String versionId, Predicate... predicates) {
	    return DataProvider.fromFilteringCallbacks(query -> {
	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }

	        List<Expression<?>> bindings = Arrays.asList(
	                QInvSite.invSite.id,
	                QInvSite.invSite.name,
	                QInvSite.invSite.objectId
	        );

	        BooleanExpression sitePredicate = QInvSite.invSite.versionId.eq(versionId)
	                .and(QInvSite.invSite.name.likeIgnoreCase(filter));

	        for (Predicate predicate : predicates) {
	            sitePredicate = sitePredicate.and(predicate);
	        }

	        int page = query.getOffset() / query.getLimit();
	        PageRequest pageable = PageRequest.of(page, query.getLimit());

	        return invSiteService
	                .findAnyMatching(bindings, pageable, sitePredicate)
	                .stream();

	    }, query -> {
	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }

	        BooleanExpression sitePredicate = QInvSite.invSite.versionId.isNotNull()
	                .and(QInvSite.invSite.versionId.eq(versionId))
	                .and(QInvSite.invSite.name.isNotNull()
	                        .and(QInvSite.invSite.name.likeIgnoreCase(filter)));

	        for (Predicate predicate : predicates) {
	            sitePredicate = sitePredicate.and(predicate);
	        }

	        return (int) invSiteService.countAnyMatching(sitePredicate);
	    });
	}


	public DataProvider<InvZone, String> fetchInvZone() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invZoneService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvZone.invZone.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invZoneService.countAnyMatching(QInvZone.invZone.isNotNull()
					.and(QInvZone.invZone.name.isNotNull().and(QInvZone.invZone.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvServiceAccount, String> fetchServiceAccountsByCustomer(InvCustomer customer) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invServiceAccount
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvServiceAccount.invServiceAccount.customerId.eq(customer.getId())
									.and(QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invServiceAccount
					.countAnyMatching(QInvServiceAccount.invServiceAccount.customerId.eq(customer.getId())
							.and(QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<QinQServiceOuterVlan, String> fetchQinQServiceOuterVlan() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return qinQServiceOuterVlanService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					(QQinQServiceOuterVlan.qinQServiceOuterVlan.serviceType.stringValue().likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) qinQServiceOuterVlanService
					.countAnyMatching(QQinQServiceOuterVlan.qinQServiceOuterVlan.isNotNull()
							.and(QQinQServiceOuterVlan.qinQServiceOuterVlan.serviceType.isNotNull()
									.and(QQinQServiceOuterVlan.qinQServiceOuterVlan.serviceType.stringValue()
											.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<QinQCustomerVlan, String> fetchQinQCustomerVlan() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return qinQCustomerVlanService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QQinQCustomerVlan.qinQCustomerVlan.serviceVlan.stringValue().likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) qinQCustomerVlanService.countAnyMatching(QQinQCustomerVlan.qinQCustomerVlan.isNotNull()
					.and(QQinQCustomerVlan.qinQCustomerVlan.serviceVlan.isNotNull()
							.and(QQinQCustomerVlan.qinQCustomerVlan.serviceVlan.stringValue().likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvQinQP2PIllVlan, String> fetchQinQP2PVLANVlanByServiceVlan() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invQinQP2PIllVlanService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvQinQP2PIllVlan.invQinQP2PIllVlan.serviceVlan.stringValue().likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invQinQP2PIllVlanService.countAnyMatching(QInvQinQP2PIllVlan.invQinQP2PIllVlan.isNotNull()
					.and(QInvQinQP2PIllVlan.invQinQP2PIllVlan.serviceVlan.isNotNull().and(
							QInvQinQP2PIllVlan.invQinQP2PIllVlan.serviceVlan.stringValue().likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvBsc, String> fetchInvBsc(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invBscService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvBsc.invBsc.versionId.eq(versionId).and(QInvBsc.invBsc.name.likeIgnoreCase(filter))
							.and(QInvBsc.invBsc.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invBscService.countAnyMatching(QInvBsc.invBsc.versionId.isNotNull()
					.and(QInvBsc.invBsc.versionId.eq(versionId)).and(QInvBsc.invBsc.name.isNotNull())
					.and(QInvBsc.invBsc.name.likeIgnoreCase(filter)).and(QInvBsc.invBsc.id.notIn(excluded)));
		});
	}

	public DataProvider<InvConfiguredRing, String> fetchInvConfiguredRing(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invConfiguredRingService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvConfiguredRing.invConfiguredRing.versionId.eq(versionId)
									.and(QInvConfiguredRing.invConfiguredRing.ringName.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invConfiguredRingService.countAnyMatching(QInvConfiguredRing.invConfiguredRing.versionId
					.isNotNull().and(QInvConfiguredRing.invConfiguredRing.versionId.eq(versionId))
					.and(QInvConfiguredRing.invConfiguredRing.ringName.isNotNull()
							.and(QInvConfiguredRing.invConfiguredRing.ringName.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvQinQP2PIllVlan, String> fetchQinQP2PIllVlanByServiceVlan(String selectedServiceVlan) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invQinQP2PIllVlanService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvQinQP2PIllVlan.invQinQP2PIllVlan.serviceVlan.eq(selectedServiceVlan.toString())
							.and(QInvQinQP2PIllVlan.invQinQP2PIllVlan.innerVlan.stringValue().likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invQinQP2PIllVlanService.countAnyMatching(QInvQinQP2PIllVlan.invQinQP2PIllVlan.serviceVlan
					.isNotNull()
					.and(QInvQinQP2PIllVlan.invQinQP2PIllVlan.serviceVlan.eq(selectedServiceVlan.toString()))
					.and(QInvQinQP2PIllVlan.invQinQP2PIllVlan.innerVlan.isNotNull()
							.and(QInvQinQP2PIllVlan.invQinQP2PIllVlan.innerVlan.stringValue().likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvRnc, String> fetchInvRnc(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invRncService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvRnc.invRnc.versionId.eq(versionId).and(QInvRnc.invRnc.name.likeIgnoreCase(filter))
							.and(QInvRnc.invRnc.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invRncService.countAnyMatching(QInvRnc.invRnc.versionId.isNotNull()
					.and(QInvRnc.invRnc.versionId.eq(versionId)).and(QInvRnc.invRnc.name.isNotNull())
					.and(QInvRnc.invRnc.name.likeIgnoreCase(filter)).and(QInvRnc.invRnc.id.notIn(excluded)));
		});
	}

	public DataProvider<InvENodeB, String> fetchInvENodeB(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invENodeBService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvENodeB.invENodeB.versionId.eq(versionId)
									.and(QInvENodeB.invENodeB.name.likeIgnoreCase(filter))
									.and(QInvENodeB.invENodeB.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invENodeBService.countAnyMatching(QInvENodeB.invENodeB.versionId.isNotNull()
					.and(QInvENodeB.invENodeB.versionId.eq(versionId)).and(QInvENodeB.invENodeB.name.isNotNull())
					.and(QInvENodeB.invENodeB.name.likeIgnoreCase(filter))
					.and(QInvENodeB.invENodeB.id.notIn(excluded)));
		});
	}

	public DataProvider<InvMme, String> fetchInvMME(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invMmeService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvMme.invMme.versionId.eq(versionId).and(QInvMme.invMme.name.likeIgnoreCase(filter))
							.and(QInvMme.invMme.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invMmeService.countAnyMatching(QInvMme.invMme.versionId.isNotNull()
					.and(QInvMme.invMme.versionId.eq(versionId)).and(QInvMme.invMme.name.isNotNull())
					.and(QInvMme.invMme.name.likeIgnoreCase(filter)).and(QInvMme.invMme.id.notIn(excluded)));
		});
	}

	public DataProvider<InvSgw, String> fetchInvSGW(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invSgwService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvSgw.invSgw.versionId.eq(versionId).and(QInvSgw.invSgw.name.likeIgnoreCase(filter))
							.and(QInvSgw.invSgw.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invSgwService.countAnyMatching(QInvSgw.invSgw.versionId.isNotNull()
					.and(QInvSgw.invSgw.versionId.eq(versionId)).and(QInvSgw.invSgw.name.isNotNull())
					.and(QInvSgw.invSgw.name.likeIgnoreCase(filter)).and(QInvSgw.invSgw.id.notIn(excluded)));
		});
	}

	public DataProvider<InvMgw, String> fetchInvMgw(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invMgwService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvMgw.invMgw.versionId.eq(versionId).and(QInvMgw.invMgw.name.likeIgnoreCase(filter))
							.and(QInvMgw.invMgw.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invMgwService.countAnyMatching(QInvMgw.invMgw.versionId.isNotNull()
					.and(QInvMgw.invMgw.versionId.eq(versionId)).and(QInvMgw.invMgw.name.isNotNull())
					.and(QInvMgw.invMgw.name.likeIgnoreCase(filter)).and(QInvMgw.invMgw.id.notIn(excluded)));
		});
	}

	public DataProvider<InvGgsn, String> fetchInvGgsn(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invGgsnService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvGgsn.invGgsn.versionId.eq(versionId).and(QInvGgsn.invGgsn.name.likeIgnoreCase(filter))
									.and(QInvGgsn.invGgsn.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invGgsnService.countAnyMatching(QInvGgsn.invGgsn.versionId.isNotNull()
					.and(QInvGgsn.invGgsn.versionId.eq(versionId)).and(QInvGgsn.invGgsn.name.isNotNull())
					.and(QInvGgsn.invGgsn.name.likeIgnoreCase(filter)).and(QInvGgsn.invGgsn.id.notIn(excluded)));
		});
	}

	public DataProvider<InvRoutingArea, String> fetchInvGsmRoutingArea(String versionId, String dtype) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			List<InvRoutingArea> matchingItems = invGsmRoutingAreaService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvRoutingArea.invRoutingArea.versionId.eq(versionId)
									.and(QInvRoutingArea.invRoutingArea.DType.eq(dtype))
									.and(QInvRoutingArea.invRoutingArea.name.likeIgnoreCase(filter)))
					.stream().collect(Collectors.toList());

			return matchingItems.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			long count = invGsmRoutingAreaService.countAnyMatching(QInvRoutingArea.invRoutingArea.versionId
					.eq(versionId).and(QInvRoutingArea.invRoutingArea.DType.eq(dtype))
					.and(QInvRoutingArea.invRoutingArea.name.likeIgnoreCase(filter)));
			return (int) count;
		});
	}

	public DataProvider<InvNode, String> fetchInvNode(String versionId, Set<String> excluded) {
		List<InvNode> items = new ArrayList<>();

		fetchInvMsc(versionId, excluded).fetch(new Query<>()).forEach(items::add);
		fetchInvMss(versionId, excluded).fetch(new Query<>()).forEach(items::add);
		return null;
	}

	public DataProvider<InvMsc, String> fetchInvMsc(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invMscService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvMsc.invMsc.versionId.eq(versionId).and(QInvMsc.invMsc.name.likeIgnoreCase(filter))
							.and(QInvMsc.invMsc.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invMscService.countAnyMatching(QInvMsc.invMsc.versionId.isNotNull()
					.and(QInvMsc.invMsc.versionId.eq(versionId)).and(QInvMsc.invMsc.name.isNotNull())
					.and(QInvMsc.invMsc.name.likeIgnoreCase(filter)).and(QInvMsc.invMsc.id.notIn(excluded)));
		});
	}

	public DataProvider<InvMss, String> fetchInvMss(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invMssService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvMss.invMss.versionId.eq(versionId).and(QInvMss.invMss.name.likeIgnoreCase(filter))
							.and(QInvMss.invMss.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invMssService.countAnyMatching(QInvMss.invMss.versionId.isNotNull()
					.and(QInvMss.invMss.versionId.eq(versionId)).and(QInvMss.invMss.name.isNotNull())
					.and(QInvMss.invMss.name.likeIgnoreCase(filter)).and(QInvMss.invMss.id.notIn(excluded)));
		});
	}

	public DataProvider<InvSgsn, String> fetchInvSgsn(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invSgsnService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvSgsn.invSgsn.versionId.eq(versionId).and(QInvSgsn.invSgsn.name.likeIgnoreCase(filter))
									.and(QInvSgsn.invSgsn.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invSgsnService.countAnyMatching(QInvSgsn.invSgsn.versionId.isNotNull()
					.and(QInvSgsn.invSgsn.versionId.eq(versionId)).and(QInvSgsn.invSgsn.name.isNotNull())
					.and(QInvSgsn.invSgsn.name.likeIgnoreCase(filter)).and(QInvSgsn.invSgsn.id.notIn(excluded)));
		});
	}

	public DataProvider<InvRadioAntenna, String> fetchInvRadioAntenna(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invRadioAntennaService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvRadioAntenna.invRadioAntenna.versionId.eq(versionId)
									.and(QInvRadioAntenna.invRadioAntenna.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invRadioAntennaService.countAnyMatching(QInvRadioAntenna.invRadioAntenna.versionId.isNotNull()
					.and(QInvRadioAntenna.invRadioAntenna.versionId.eq(versionId))
					.and(QInvRadioAntenna.invRadioAntenna.name.isNotNull()
							.and(QInvRadioAntenna.invRadioAntenna.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvBsc, String> fetchOperator() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invBscService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					(QOperator.operator.name.likeIgnoreCase(filter))).stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invBscService.countAnyMatching(QOperator.operator.isNotNull()
					.and(QOperator.operator.name.isNotNull().and(QOperator.operator.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvCustomer, String> fetchInvCustomer() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invCustomerService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvCustomer.invCustomer.customerName.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invCustomerService
					.countAnyMatching(QInvCustomer.invCustomer.isNotNull().and(QInvCustomer.invCustomer.customerName
							.isNotNull().and(QInvCustomer.invCustomer.customerName.likeIgnoreCase(filter))));
		});
	}

//	public DataProvider<InvCustomer, String> fetchCustomerById(String id) {
//		return DataProvider.fromFilteringCallbacks(query -> {
//			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
//			if (!filter.equals(LIKE_SEARCH_VAR)) {
//				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
//			}
//			return invCustomerService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
//					(QInvCustomer.invCustomer.customerName.likeIgnoreCase(filter))).stream();
//		}, query -> {
//			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
//			if (!filter.equals(LIKE_SEARCH_VAR)) {
//				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
//			}
//			return (int) invCustomerService
//					.countAnyMatching(QInvCustomer.invCustomer.isNotNull().and(QInvCustomer.invCustomer.customerName
//							.isNotNull().and(QInvCustomer.invCustomer.customerName.likeIgnoreCase(filter))
//							.and(QInvCustomer.invCustomer.customerId.eq(id))));
//		});
//	}

	public DataProvider<CustomerNERelation, String> fetchCustomerNERelation(String neId, String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return customerNERelationService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCustomerNERelation.customerNERelation.neId.likeIgnoreCase(filter))
									.and(QCustomerNERelation.customerNERelation.versionId.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) customerNERelationService.countAnyMatching(QCustomerNERelation.customerNERelation.isNotNull()
					.and(QCustomerNERelation.customerNERelation.neId.isNotNull()
							.and(QCustomerNERelation.customerNERelation.neId.likeIgnoreCase(filter)))
					.and(QCustomerNERelation.customerNERelation.versionId.isNotNull()
							.and(QCustomerNERelation.customerNERelation.versionId.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvSlaConfiguration, String> fetchInvSlaConfiguration() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invSlaConfigurationService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSlaConfigurationService.countAnyMatching(QInvSlaConfiguration.invSlaConfiguration
					.isNotNull().and(QInvSlaConfiguration.invSlaConfiguration.name.isNotNull()
							.and(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvSlaConfiguration, String> fetchInvSlaConfiguration(List<String> serviceId,
			boolean applyServiceIdFilter) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			if (applyServiceIdFilter) {
				return invSlaConfigurationService
						.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
								QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter)
										.and(QInvSlaConfiguration.invSlaConfiguration.id.isNotNull()
												.and(QInvSlaConfiguration.invSlaConfiguration.id.in(serviceId))))
						.stream();
			} else {
				return invSlaConfigurationService
						.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
								QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter))
						.stream();
			}
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			if (applyServiceIdFilter) {
				return (int) invSlaConfigurationService.countAnyMatching(QInvSlaConfiguration.invSlaConfiguration.name
						.isNotNull().and(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter))
						.and(QInvSlaConfiguration.invSlaConfiguration.id.isNotNull()
								.and(QInvSlaConfiguration.invSlaConfiguration.id.in(serviceId))));
			} else {
				return (int) invSlaConfigurationService.countAnyMatching(QInvSlaConfiguration.invSlaConfiguration
						.isNotNull().and(QInvSlaConfiguration.invSlaConfiguration.name.isNotNull()
								.and(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter))));
			}
		});
	}

	public DataProvider<InvServiceAccount, String> fetchInvServiceAccount(String customerId,
			boolean applyCustomerIdFilter) {

		Predicate activationStatus = QInvServiceAccount.invServiceAccount.activationStatus.isNotNull()
				.and(QInvServiceAccount.invServiceAccount.activationStatus.eq(ActivationStatus.ACTIVE));

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			if (applyCustomerIdFilter)
				return invServiceAccountService
						.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
								QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter)
										.and(QInvServiceAccount.invServiceAccount.customerId.isNotNull()
												.and(QInvServiceAccount.invServiceAccount.customerId.eq(customerId)))
										.and(activationStatus))
						.stream();
			else
				return invServiceAccountService.findAnyMatching(
						PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
						QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter).and(activationStatus))
						.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			if (applyCustomerIdFilter && customerId != null)
				return (int) invServiceAccountService
						.countAnyMatching(QInvServiceAccount.invServiceAccount.accountNumber.isNotNull()
								.and(QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter))
								.and(QInvServiceAccount.invServiceAccount.customerId.isNotNull()
										.and(QInvServiceAccount.invServiceAccount.customerId.eq(customerId)))
								.and(activationStatus));
			else
				return (int) invServiceAccountService
						.countAnyMatching(QInvServiceAccount.invServiceAccount.accountNumber.isNotNull()
								.and(QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter))
								.and(activationStatus));

		});
	}

	private Predicate buildPredicate(String filter, String customerId, boolean applyCustomerIdFilter,
			Predicate activationStatus) {
		if (applyCustomerIdFilter) {
			return QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter)
					.and(QInvServiceAccount.invServiceAccount.customerId.isNotNull()
							.and(QInvServiceAccount.invServiceAccount.customerId.eq(customerId)).and(activationStatus));
		} else {
			return QInvServiceAccount.invServiceAccount.accountNumber.likeIgnoreCase(filter).and(activationStatus);
		}
	}

	public DataProvider<InvTrauBoard, String> fetchTrauBoards() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invTrauBoardService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvTrauBoard.invTrauBoard.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invTrauBoardService
					.countAnyMatching(QInvTrauBoard.invTrauBoard.isNotNull().and(QInvTrauBoard.invTrauBoard.name
							.isNotNull().and(QInvTrauBoard.invTrauBoard.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<Category, String> fetchVertextypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return categoryService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCategory.category.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) categoryService.countAnyMatching(QCategory.category.isNotNull()
					.and(QCategory.category.name.isNotNull().and(QCategory.category.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<BtsType, String> fetchBtsTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return btsTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QBtsType.btsType.name.likeIgnoreCase(filter).and(QBtsType.btsType.dType.eq("BtsType"))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) btsTypeService.countAnyMatching(QBtsType.btsType.isNotNull()
					.and(QBtsType.btsType.name.isNotNull().and(QBtsType.btsType.name.likeIgnoreCase(filter))
							.and(QBtsType.btsType.dType.eq("BtsType"))));
		});
	}

	public DataProvider<RepeaterType, String> fetchRepeaterTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return repeaterTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QRepeaterType.repeaterType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) repeaterTypeService
					.countAnyMatching(QRepeaterType.repeaterType.isNotNull().and(QRepeaterType.repeaterType.name
							.isNotNull().and(QRepeaterType.repeaterType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<CircuitType, String> fetchCircuitTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return circuitTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCircuitType.circuitType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) circuitTypeService
					.countAnyMatching(QCircuitType.circuitType.isNotNull().and(QCircuitType.circuitType.name.isNotNull()
							.and(QCircuitType.circuitType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<AdmType, String> fetchAdmTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return admTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QAdmType.admType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) admTypeService.countAnyMatching(QAdmType.admType.isNotNull()
					.and(QAdmType.admType.name.isNotNull().and(QAdmType.admType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<NodeBType, String> fetchNodeBTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return nodeBTypeService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QNodeBType.nodeBType.name.likeIgnoreCase(filter).and(QNodeBType.nodeBType.dType.eq("NodeBType")))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) nodeBTypeService.countAnyMatching(QNodeBType.nodeBType.isNotNull()
					.and(QNodeBType.nodeBType.name.isNotNull().and(QNodeBType.nodeBType.name.likeIgnoreCase(filter))
							.and(QNodeBType.nodeBType.dType.eq("NodeBType"))));
		});
	}

	public DataProvider<GNodeBType, String> fetchGNodeBTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return gNodeBTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QGNodeBType.gNodeBType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) gNodeBTypeService.countAnyMatching(QGNodeBType.gNodeBType.isNotNull().and(
					QGNodeBType.gNodeBType.name.isNotNull().and(QGNodeBType.gNodeBType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<ENodeBType, String> fetchENodeBTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return enodeBTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QENodeBType.eNodeBType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) enodeBTypeService.countAnyMatching(QENodeBType.eNodeBType.isNotNull().and(
					QENodeBType.eNodeBType.name.isNotNull().and(QENodeBType.eNodeBType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<BscType, String> fetchBscTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return bscTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QBscType.bscType.name.likeIgnoreCase(filter).and(QBscType.bscType.dType.eq("BscType"))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) bscTypeService.countAnyMatching(QBscType.bscType.isNotNull()
					.and(QBscType.bscType.name.isNotNull().and(QBscType.bscType.name.likeIgnoreCase(filter))
							.and(QBscType.bscType.dType.eq("BscType"))));
		});
	}

	public DataProvider<RncType, String> fetchRncTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return rncTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QRncType.rncType.name.likeIgnoreCase(filter).and(QRncType.rncType.dType.eq("RncType"))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) rncTypeService.countAnyMatching(QRncType.rncType.isNotNull()
					.and(QRncType.rncType.name.isNotNull().and(QRncType.rncType.name.likeIgnoreCase(filter))
							.and(QRncType.rncType.dType.eq("RncType"))));
		});
	}

	public DataProvider<RanBsNodeType, String> fetchRanBsNodeTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return ranBsNodeTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QRanBsNodeType.ranBsNodeType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) ranBsNodeTypeService
					.countAnyMatching(QRanBsNodeType.ranBsNodeType.isNotNull().and(QRanBsNodeType.ranBsNodeType.name
							.isNotNull().and(QRanBsNodeType.ranBsNodeType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<IduType, String> fetchIduTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return iduTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QIduType.iduType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) iduTypeService.countAnyMatching(QIduType.iduType.isNotNull()
					.and(QIduType.iduType.name.isNotNull().and(QIduType.iduType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<SRanControllerType, String> fetchSRanControllerTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return sRanControllerTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QSRanControllerType.sRanControllerType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) sRanControllerTypeService.countAnyMatching(
					QSRanControllerType.sRanControllerType.isNotNull().and(QSRanControllerType.sRanControllerType.name
							.isNotNull().and(QSRanControllerType.sRanControllerType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<EthernetSwitchType, String> fetchEthernetSwitchTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return ethernetSwitchTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QEthernetSwitchType.ethernetSwitchType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) ethernetSwitchTypeService.countAnyMatching(
					QEthernetSwitchType.ethernetSwitchType.isNotNull().and(QEthernetSwitchType.ethernetSwitchType.name
							.isNotNull().and(QEthernetSwitchType.ethernetSwitchType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MultiTechnologyAccessType, String> fetchMultiTechnologyAccessTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return multiTechnologyAccessTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMultiTechnologyAccessType.multiTechnologyAccessType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) multiTechnologyAccessTypeService
					.countAnyMatching(QMultiTechnologyAccessType.multiTechnologyAccessType.isNotNull()
							.and(QMultiTechnologyAccessType.multiTechnologyAccessType.name.isNotNull().and(
									QMultiTechnologyAccessType.multiTechnologyAccessType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<RouterType, String> fetchRouterTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return routerTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QRouterType.routerType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) routerTypeService.countAnyMatching(QRouterType.routerType.isNotNull().and(
					QRouterType.routerType.name.isNotNull().and(QRouterType.routerType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<WdmType, String> fetchWdmTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return wdmTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QWdmType.wdmType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) wdmTypeService.countAnyMatching(QWdmType.wdmType.isNotNull()
					.and(QWdmType.wdmType.name.isNotNull().and(QWdmType.wdmType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<SgsnType, String> fetchSgsnTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return sgsnTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QSgsnType.sgsnType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) sgsnTypeService.countAnyMatching(QSgsnType.sgsnType.isNotNull()
					.and(QSgsnType.sgsnType.name.isNotNull().and(QSgsnType.sgsnType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<CoreelementType, String> fetchCoreelementTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return coreelementTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCoreelementType.coreelementType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) coreelementTypeService.countAnyMatching(
					QCoreelementType.coreelementType.isNotNull().and(QCoreelementType.coreelementType.name.isNotNull()
							.and(QCoreelementType.coreelementType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<GgsnType, String> fetchGgsnTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return ggsnTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QGgsnType.ggsnType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) ggsnTypeService.countAnyMatching(QGgsnType.ggsnType.isNotNull()
					.and(QGgsnType.ggsnType.name.isNotNull().and(QGgsnType.ggsnType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MssType, String> fetchMssTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mssTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMssType.mssType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mssTypeService.countAnyMatching(QMssType.mssType.isNotNull()
					.and(QMssType.mssType.name.isNotNull().and(QMssType.mssType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MgwType, String> fetchMgwTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mgwTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMgwType.mgwType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mgwTypeService.countAnyMatching(QMgwType.mgwType.isNotNull()
					.and(QMgwType.mgwType.name.isNotNull().and(QMgwType.mgwType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<HssType, String> fetchHssTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return hssTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QHssType.hssType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) hssTypeService.countAnyMatching(QHssType.hssType.isNotNull()
					.and(QHssType.hssType.name.isNotNull().and(QHssType.hssType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<AtmSwitchType, String> fetchAtmSwitchTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return atmSwitchTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QAtmSwitchType.atmSwitchType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) atmSwitchTypeService
					.countAnyMatching(QAtmSwitchType.atmSwitchType.isNotNull().and(QAtmSwitchType.atmSwitchType.name
							.isNotNull().and(QAtmSwitchType.atmSwitchType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<SmartExtensionType, String> fetchSmartExtensionTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return smartExtensionTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QSmartExtensionType.smartExtensionType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) smartExtensionTypeService.countAnyMatching(
					QSmartExtensionType.smartExtensionType.isNotNull().and(QSmartExtensionType.smartExtensionType.name
							.isNotNull().and(QSmartExtensionType.smartExtensionType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<DxxType, String> fetchDxxTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return dxxTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QDxxType.dxxType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) dxxTypeService.countAnyMatching(QDxxType.dxxType.isNotNull()
					.and(QDxxType.dxxType.name.isNotNull().and(QDxxType.dxxType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<OdfType, String> fetchOdfTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return odfTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QOdfType.odfType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) odfTypeService.countAnyMatching(QOdfType.odfType.isNotNull()
					.and(QOdfType.odfType.name.isNotNull().and(QOdfType.odfType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<XdslBoxType, String> fetchXdslBoxTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return xdslBoxTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QXdslBoxType.xdslBoxType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) xdslBoxTypeService
					.countAnyMatching(QXdslBoxType.xdslBoxType.isNotNull().and(QXdslBoxType.xdslBoxType.name.isNotNull()
							.and(QXdslBoxType.xdslBoxType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<HlrType, String> fetchHlrTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return hlrTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QHlrType.hlrType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) hlrTypeService.countAnyMatching(QHlrType.hlrType.isNotNull()
					.and(QHlrType.hlrType.name.isNotNull().and(QHlrType.hlrType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<SgwType, String> fetchSgwTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return sgwTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QSgwType.sgwType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) sgwTypeService.countAnyMatching(QSgwType.sgwType.isNotNull()
					.and(QSgwType.sgwType.name.isNotNull().and(QSgwType.sgwType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<OpticalSplitterType, String> fetchOpticalSplitterTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return opticalSplitterTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QOpticalSplitterType.opticalSplitterType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) opticalSplitterTypeService.countAnyMatching(QOpticalSplitterType.opticalSplitterType
					.isNotNull().and(QOpticalSplitterType.opticalSplitterType.name.isNotNull()
							.and(QOpticalSplitterType.opticalSplitterType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<OntType, String> fetchOntTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return ontTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QOntType.ontType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) ontTypeService.countAnyMatching(QOntType.ontType.isNotNull()
					.and(QOntType.ontType.name.isNotNull().and(QOntType.ontType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<ZoneType, String> fetchZoneTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return zoneTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QZoneType.zoneType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) zoneTypeService.countAnyMatching(QZoneType.zoneType.isNotNull()
					.and(QZoneType.zoneType.name.isNotNull().and(QZoneType.zoneType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<IpclkType, String> fetchIpclkTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return ipclkTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QIpclkType.ipclkType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) ipclkTypeService.countAnyMatching(QIpclkType.ipclkType.isNotNull()
					.and(QIpclkType.ipclkType.name.isNotNull().and(QIpclkType.ipclkType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<TrauBoardType, String> fetchTrauBoardTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return trauBoardTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QTrauBoardType.trauBoardType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) trauBoardTypeService
					.countAnyMatching(QTrauBoardType.trauBoardType.isNotNull().and(QTrauBoardType.trauBoardType.name
							.isNotNull().and(QTrauBoardType.trauBoardType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<TrauType, String> fetchTrauTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return trauTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QTrauType.trauType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) trauTypeService.countAnyMatching(QTrauType.trauType.isNotNull()
					.and(QTrauType.trauType.name.isNotNull().and(QTrauType.trauType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MfsType, String> fetchMfsTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mfsTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMfsType.mfsType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mfsTypeService.countAnyMatching(QMfsType.mfsType.isNotNull()
					.and(QMfsType.mfsType.name.isNotNull().and(QMfsType.mfsType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MmeType, String> fetchMmeTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mmeTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMmeType.mmeType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mmeTypeService.countAnyMatching(QMmeType.mmeType.isNotNull()
					.and(QMmeType.mmeType.name.isNotNull().and(QMmeType.mmeType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MscType, String> fetchMscTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mscTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMscType.mscType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mscTypeService.countAnyMatching(QMscType.mscType.isNotNull()
					.and(QMscType.mscType.name.isNotNull().and(QMscType.mscType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<PgwType, String> fetchPgwTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return pgwTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QPgwType.pgwType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) pgwTypeService.countAnyMatching(QPgwType.pgwType.isNotNull()
					.and(QPgwType.pgwType.name.isNotNull().and(QPgwType.pgwType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MduType, String> fetchMduTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mduTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMduType.mduType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mduTypeService.countAnyMatching(QMduType.mduType.isNotNull()
					.and(QMduType.mduType.name.isNotNull().and(QMduType.mduType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<CopperDistributionFrameType, String> fetchCopperDistributionFrameTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return copperDistributionFrameTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCopperDistributionFrameType.copperDistributionFrameType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) copperDistributionFrameTypeService
					.countAnyMatching(QCopperDistributionFrameType.copperDistributionFrameType.isNotNull()
							.and(QCopperDistributionFrameType.copperDistributionFrameType.name.isNotNull()
									.and(QCopperDistributionFrameType.copperDistributionFrameType.name
											.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<XDSLSplitterType, String> fetchXDSLSplitterTypeTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return xdslSplitterTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QXDSLSplitterType.xDSLSplitterType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) xdslSplitterTypeService.countAnyMatching(
					QXDSLSplitterType.xDSLSplitterType.isNotNull().and(QXDSLSplitterType.xDSLSplitterType.name
							.isNotNull().and(QXDSLSplitterType.xDSLSplitterType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvHlr, String> fetchInvHlr(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invHlrService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvHlr.invHlr.versionId.eq(versionId).and(QInvHlr.invHlr.name.likeIgnoreCase(filter))
							.and(QInvHlr.invHlr.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invHlrService.countAnyMatching(QInvHlr.invHlr.versionId.isNotNull()
					.and(QInvHlr.invHlr.versionId.eq(versionId)).and(QInvHlr.invHlr.name.isNotNull())
					.and(QInvHlr.invHlr.name.likeIgnoreCase(filter)).and(QInvHlr.invHlr.id.notIn(excluded)));
		});
	}

	public DataProvider<InvHss, String> fetchInvHss(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invHssService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvHss.invHss.versionId.eq(versionId).and(QInvHss.invHss.name.likeIgnoreCase(filter))
							.and(QInvHss.invHss.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invHssService.countAnyMatching(QInvHss.invHss.versionId.isNotNull()
					.and(QInvHss.invHss.versionId.eq(versionId)).and(QInvHss.invHss.name.isNotNull())
					.and(QInvHss.invHss.name.likeIgnoreCase(filter)).and(QInvHss.invHss.id.notIn(excluded)));
		});
	}

	public DataProvider<InvPgw, String> fetchInvPgw(String versionId, Set<String> excluded) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invPgwService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvPgw.invPgw.versionId.eq(versionId).and(QInvPgw.invPgw.name.likeIgnoreCase(filter))
							.and(QInvPgw.invPgw.id.notIn(excluded)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invPgwService.countAnyMatching(QInvPgw.invPgw.versionId.isNotNull()
					.and(QInvPgw.invPgw.versionId.eq(versionId)).and(QInvPgw.invPgw.name.isNotNull())
					.and(QInvPgw.invPgw.name.likeIgnoreCase(filter)).and(QInvPgw.invPgw.id.notIn(excluded)));
		});
	}

	public DataProvider<InvTrackingArea, String> fetchInvTac(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invTacService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvTrackingArea.invTrackingArea.versionId.eq(versionId)
							.and(QInvTrackingArea.invTrackingArea.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invTacService.countAnyMatching(QInvTrackingArea.invTrackingArea.versionId.isNotNull()
					.and(QInvTrackingArea.invTrackingArea.versionId.eq(versionId))
					.and(QInvTrackingArea.invTrackingArea.name.isNotNull()
							.and(QInvTrackingArea.invTrackingArea.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvLocationArea, String> fetchInvLac(String versionId, PossibleNodeType nodeType) {
		String dType = PossibleNodeType.GSM_LAC.equals(nodeType) ? InvLocationAreaService.GSM_LOCATION_AREA
				: InvLocationAreaService.THREEG_LOCATION_AREA;
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invLocationAreaService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvLocationArea.invLocationArea.versionId.eq(versionId),
							QInvLocationArea.invLocationArea.name.likeIgnoreCase(filter),
							QInvLocationArea.invLocationArea.DType.eq(dType))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invLocationAreaService.countAnyMatching(QInvLocationArea.invLocationArea.versionId.isNotNull()
					.and(QInvLocationArea.invLocationArea.versionId.eq(versionId))
					.and(QInvLocationArea.invLocationArea.name.isNotNull()
							.and(QInvLocationArea.invLocationArea.name.likeIgnoreCase(filter)))
					.and(QInvLocationArea.invLocationArea.DType.eq(dType)));
		});
	}

	public DataProvider<InvTransmissionLinkType, String> fetchLinkTypes(String dType) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invTransmissionLinkTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvTransmissionLinkType.invTransmissionLinkType.name.likeIgnoreCase(filter),
							QInvTransmissionLinkType.invTransmissionLinkType.dtype.eq(dType))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invTransmissionLinkTypeService
					.countAnyMatching(QInvTransmissionLinkType.invTransmissionLinkType.name.isNotNull()
							.and(QInvTransmissionLinkType.invTransmissionLinkType.name.likeIgnoreCase(filter))
							.and(QInvTransmissionLinkType.invTransmissionLinkType.dtype.eq(dType)));
		});
	}

	public DataProvider<InvNetworkElement, String> fetchNodes(String versionId, String siteId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invNetworkElementService
					.findAnyMatching(
							PageRequest.of(query.getOffset() / query.getLimit() / query.getLimit(), query.getLimit()),
							QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
									.and(QInvNetworkElement.invNetworkElement.nodeName.likeIgnoreCase(filter))
									.and(QInvNetworkElement.invNetworkElement.siteId.eq(siteId == null ? "" : siteId)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.versionId
					.isNotNull().and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))
					.and(QInvNetworkElement.invNetworkElement.nodeName.isNotNull()
							.and(QInvNetworkElement.invNetworkElement.nodeName.likeIgnoreCase(filter)))
					.and(QInvNetworkElement.invNetworkElement.siteId.eq(siteId == null ? "" : siteId)));
		});
	}

	public DataProvider<InvBoard, String> fetchNodeBoards(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invBoardService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvBoard.invBoard.versionId.eq(versionId)
									.and(QInvBoard.invBoard.nodeName.likeIgnoreCase(filter))
									.and(QInvBoard.invBoard.nodeId.eq(nodeId == null ? "" : nodeId)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invBoardService.countAnyMatching(
					QInvBoard.invBoard.versionId.isNotNull().and(QInvBoard.invBoard.versionId.eq(versionId))
							.and(QInvBoard.invBoard.nodeName.isNotNull()
									.and(QInvBoard.invBoard.nodeName.likeIgnoreCase(filter)))
							.and(QInvBoard.invBoard.nodeId.eq(nodeId == null ? "" : nodeId)));
		});
	}

	public DataProvider<InvNodeInterface, String> fetchNodeBoardInterfaces(String versionId, String nodeId,
			String nodeBoardId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invNodeInterfaceService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvNodeInterface.invNodeInterface.versionId.eq(versionId)
									.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter))
									.and(QInvNodeInterface.invNodeInterface.nodeId.eq(nodeId == null ? "" : nodeId)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invNodeInterfaceService.countAnyMatching(QInvNodeInterface.invNodeInterface.versionId
					.isNotNull().and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId))
					.and(QInvNodeInterface.invNodeInterface.nodeName.isNotNull()
							.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter)))
					.and(QInvNodeInterface.invNodeInterface.nodeId.eq(nodeId == null ? "" : nodeId)));
		});
	}

	public DataProvider<? extends InvNode, String> getDataProviderForNodeType(String versionId,
			PossibleNodeType nodeType, Set<String> excludedIds) {
		switch (nodeType) {
		case BSC:
			return fetchInvBsc(versionId, excludedIds);
		case SGSN:
			return fetchInvSgsn(versionId, excludedIds);
		case HLR:
			return fetchInvHlr(versionId, excludedIds);
		case HSS:
			return fetchInvHss(versionId, excludedIds);
		case MSC:
			return fetchInvMsc(versionId, excludedIds);
		case MSS:
			return fetchInvMss(versionId, excludedIds);
		case MGW:
			return fetchInvMgw(versionId, excludedIds);
		case MME:
			return fetchInvMME(versionId, excludedIds);
		case RNC:
			return fetchInvRnc(versionId, excludedIds);
		case SGW:
			return fetchInvSGW(versionId, excludedIds);
		case GGSN:
			return fetchInvGgsn(versionId, excludedIds);
		case eNodeB:
			return fetchInvENodeB(versionId, excludedIds);
		case PGW:
			return fetchInvPgw(versionId, excludedIds);

		default:
			throw new IllegalArgumentException("Unsupported node type: " + nodeType);
		}
	}

	@ToBeImplemented(by = "Bessem", comment = "code enhance ")
	public DataProvider<? extends LightNode, String> fetchElements(String versionId, PossibleNodeType nodeType,
			Predicate... predicates) {
		switch (nodeType) {
		case MDF:
		case COPPER_DISTRIBUTION_FRAME:
			return fetchLightMdf(versionId, predicates);
		case ODF:
		case FIBER_DISTRIBUTION_FRAME:
			return fetchLightOdf(versionId, predicates);
		case MultiTechnologyAccess:
			return fetchLightMTA(versionId, predicates);
		case MDU:
			return fetchLightMdu(versionId, predicates);

		default:
			throw new IllegalArgumentException("Unsupported node type: " + nodeType);
		}
	}

	@ToBeImplemented(by = "Bessem", comment = "code enhance ")
	public DataProvider<? extends LightNode, String> fetchElements(String versionId, PossibleNodeType nodeType,
			Set<Predicate> predicates) {
		switch (nodeType) {
		case BSC:

		default:
			throw new IllegalArgumentException("Unsupported node type: " + nodeType);
		}
	}

	public DataProvider<?, String> getDataProviderForType(String versionId, PossibleNodeType nodeType) {
		switch (nodeType) {
		case GSM_LAC:
		case UMTS_LAC:
			return fetchInvLac(versionId, nodeType);
		case TAC:
			return fetchInvTac(versionId);
		default:
			throw new IllegalArgumentException("Unsupported node type: " + nodeType);
		}
	}

	public DataProvider<InvManufacturer, String> fetchManufacturer() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return manufacturerService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvManufacturer.invManufacturer.name.likeIgnoreCase(filter))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) manufacturerService
					.countAnyMatching(QInvManufacturer.invManufacturer.name.likeIgnoreCase(filter));
		});
	}

	public DataProvider<InvServiceBandwidth, String> fetInvServiceBandwidth() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return InvServiceBandwidthService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvServiceBandwidth.invServiceBandwidth.bwName.likeIgnoreCase(filter))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) InvServiceBandwidthService
					.countAnyMatching(QInvServiceBandwidth.invServiceBandwidth.bwName.likeIgnoreCase(filter));
		});
	}

	public DataProvider<InvVpn, String> fetchVpns(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invVpnService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvVpn.invVpn.versionId.eq(versionId).and(QInvVpn.invVpn.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invVpnService.countAnyMatching(QInvVpn.invVpn.name.isNotNull()
					.and(QInvVpn.invVpn.versionId.isNotNull().and(QInvVpn.invVpn.versionId.eq(versionId)))
					.and(QInvVpn.invVpn.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<UcmdbInvNodeInterface, String> fetchNodesInterfaces(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return nodeInterfaceService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QUcmdbInvNodeInterface.ucmdbInvNodeInterface.versionId.eq(versionId)
									.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.nodeName.likeIgnoreCase(filter))
									.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.nodeId.eq(nodeId)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) nodeInterfaceService
					.countAnyMatching(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.nodeName.isNotNull()
							.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.nodeId.isNotNull()
									.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.nodeId.eq(nodeId)))
							.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.versionId.isNotNull()
									.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.versionId.eq(versionId)))
							.and(QUcmdbInvNodeInterface.ucmdbInvNodeInterface.nodeName.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<NpsZone, String> fetchNpsZone(Set<String> areaIds) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return npsZoneService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QNpsZone.npsZone.area.isNotNull().and(QNpsZone.npsZone.area.in(areaIds))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) npsZoneService
					.countAnyMatching(QNpsZone.npsZone.area.isNotNull().and(QNpsZone.npsZone.area.in(areaIds)));
		});
	}

	public DataProvider<NpsArea, String> fetchNpsArea(int areaLevel) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return npsAreaService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					(QNpsArea.npsArea.name.likeIgnoreCase(filter).and(QNpsArea.npsArea.areaLevel.eq(areaLevel))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) npsAreaService.countAnyMatching(QNpsArea.npsArea.isNotNull().and(QNpsArea.npsArea.name
					.isNotNull()
					.and(QNpsArea.npsArea.name.likeIgnoreCase(filter).and(QNpsArea.npsArea.areaLevel.eq(areaLevel)))));
		});
	}

	public DataProvider<NpsZone, String> fetchNpsZonesWithoutZonesCategory() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return npsZoneService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QNpsZone.npsZone.zoneCategory.isNull())
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) npsZoneService.countAnyMatching(QNpsZone.npsZone.zoneCategory.isNull());
		});
	}

	public DataProvider<String, String> fetchZones() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return npsZoneService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QNpsZone.npsZone.name.likeIgnoreCase(filter)))
					.stream().map(zone -> zone.getName());
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) npsZoneService.countAnyMatching(QNpsZone.npsZone.isNotNull()
					.and(QNpsZone.npsZone.name.isNotNull().and(QNpsZone.npsZone.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvNetworkElement, String> getDataProviderForNetworkElement(String selectedVersion,
			PossibleNodeType nodeType) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invNetworkElementService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),

							QInvNetworkElement.invNetworkElement.versionId.eq(selectedVersion)
									.and(QInvNetworkElement.invNetworkElement.nodeType.in(nodeType))
									.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.versionId
					.eq(selectedVersion).and(QInvNetworkElement.invNetworkElement.nodeType.in(nodeType)
							.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter))));
		});
	}

	public DataProvider<Exchange, String> fetchExchange(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return exchangeService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					(QExchange.exchange.name.likeIgnoreCase(filter).and(QExchange.exchange.versionId.eq(versionId))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) exchangeService.countAnyMatching(
					QExchange.exchange.isNotNull().and(QExchange.exchange.name.isNotNull().and(QExchange.exchange.name
							.likeIgnoreCase(filter).and(QExchange.exchange.versionId.eq(versionId)))));
		});
	}

	public DataProvider<LightNode, String> fetchLightSite(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invSiteService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvSite.invSite.name.likeIgnoreCase(filter)
									.and(QInvSite.invSite.versionId.eq(versionId))))
					.stream().map(el -> new LightNode(el.getId(), el.getName(), PossibleNodeType.Site));

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSiteService.countAnyMatching(QInvSite.invSite.isNotNull().and(QInvSite.invSite.name
					.isNotNull()
					.and(QInvSite.invSite.name.likeIgnoreCase(filter).and(QInvSite.invSite.versionId.eq(versionId)))));
		});
	}

	public DataProvider<LightNode, String> fetchLightOdf(String versionId, Predicate... filters) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return invOdfService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvFiberDistributionFrame.invFiberDistributionFrame.name.likeIgnoreCase(filter)
									.and(predicate)))
					.stream().map(el -> new LightNode(el.getId(), el.getName(), PossibleNodeType.ODF));

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return (int) invOdfService.countAnyMatching(QInvFiberDistributionFrame.invFiberDistributionFrame.isNotNull()
					.and(QInvFiberDistributionFrame.invFiberDistributionFrame.name.isNotNull()
							.and(QInvFiberDistributionFrame.invFiberDistributionFrame.name.likeIgnoreCase(filter)
									.and(predicate))));
		});
	}

	public DataProvider<LightNode, String> fetchLightOpticalSplitter(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invOpticalSplitterService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvOpticalSplitter.invOpticalSplitter.name.likeIgnoreCase(filter)
									.and(QInvOpticalSplitter.invOpticalSplitter.versionId.eq(versionId))))
					.stream().map(el -> new LightNode(el.getId(), el.getName(), PossibleNodeType.Optical_Splitter));

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invOpticalSplitterService.countAnyMatching(QInvOpticalSplitter.invOpticalSplitter.isNotNull()
					.and(QInvOpticalSplitter.invOpticalSplitter.name.isNotNull()
							.and(QInvOpticalSplitter.invOpticalSplitter.name.likeIgnoreCase(filter)
									.and(QInvOpticalSplitter.invOpticalSplitter.versionId.eq(versionId)))));
		});

	}

	public DataProvider<LightNodeInterface, String> fetchLightNodeInterfaces(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {

			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invNodeInterfaceService.findAnyMatching(
					Projections.constructor(LightNodeInterface.class, QInvNodeInterface.invNodeInterface.id,
							QInvNodeInterface.invNodeInterface.nodeId, QInvNodeInterface.invNodeInterface.versionId,
							QInvNodeInterface.invNodeInterface.interfaceName,
							QInvNodeInterface.invNodeInterface.caption),
					PageRequest.of(query.getOffset(), query.getLimit()),
					QInvNodeInterface.invNodeInterface.versionId.eq(versionId)
							.and(QInvNodeInterface.invNodeInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
							.and(QInvNodeInterface.invNodeInterface.interfaceName.like(filter)))
					.stream();

		}, query -> {

			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invNodeInterfaceService.countAnyMatching(QInvNodeInterface.invNodeInterface.versionId
					.isNotNull().and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId))
					.and(QInvNodeInterface.invNodeInterface.nodeId.isNotNull()
							.and(QInvNodeInterface.invNodeInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
							.and(QInvNodeInterface.invNodeInterface.interfaceName.isNotNull()
									.and(QInvNodeInterface.invNodeInterface.caption.isNotNull()
											.and(QInvNodeInterface.invNodeInterface.interfaceName.like(filter))))));
		});
	}

	public DataProvider<InvNodeInterface, String> fetchInvNodeInterfaces(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			/*
			 * String filter = query.getFilter().orElse(LIKE_SEARCH_VAR); if
			 * (!filter.equals(LIKE_SEARCH_VAR)) { filter = LIKE_SEARCH_VAR + filter +
			 * LIKE_SEARCH_VAR; }
			 */

			return invNodeInterfaceService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvNodeInterface.invNodeInterface.versionId.eq(versionId)
									.and(QInvNodeInterface.invNodeInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
			/* .and(QInvNodeInterface.invNodeInterface.interfaceName.like(filter)) */).stream();

		}, query -> {
			/*
			 * String filter = query.getFilter().orElse(LIKE_SEARCH_VAR); if
			 * (!filter.equals(LIKE_SEARCH_VAR)) { filter = LIKE_SEARCH_VAR + filter +
			 * LIKE_SEARCH_VAR; }
			 */
			return (int) invNodeInterfaceService.countAnyMatching(QInvNodeInterface.invNodeInterface.versionId
					.isNotNull().and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId))
					.and(QInvNodeInterface.invNodeInterface.nodeId.isNotNull()
							.and(QInvNodeInterface.invNodeInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
			/*
			 * .and(QInvNodeInterface.invNodeInterface.interfaceName.isNotNull()
			 * .and(QInvNodeInterface.invNodeInterface.interfaceName.like(filter)))
			 */));
		});
	}

	public DataProvider<InvLogicalInterface, String> fetchInvLogicalInterfaces(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invLogicalInterfaceService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvLogicalInterface.invLogicalInterface.versionId.eq(versionId)
							.and(QInvLogicalInterface.invLogicalInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
							.and(QInvLogicalInterface.invLogicalInterface.interfaceName.like(filter)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invLogicalInterfaceService.countAnyMatching(QInvLogicalInterface.invLogicalInterface.versionId
					.isNotNull().and(QInvLogicalInterface.invLogicalInterface.versionId.eq(versionId))
					.and(QInvLogicalInterface.invLogicalInterface.nodeId.isNotNull()
							.and(QInvLogicalInterface.invLogicalInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
							.and(QInvLogicalInterface.invLogicalInterface.nodeName.isNotNull()
									.and(QInvLogicalInterface.invLogicalInterface.interfaceName.like(filter)))));
		});
	}

	public DataProvider<InvRouter, String> fetchRouters(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invRouterService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvRouter.invRouter.versionId.eq(versionId).and(QInvRouter.invRouter.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invRouterService.countAnyMatching(QInvRouter.invRouter.versionId.isNotNull()
					.and(QInvRouter.invRouter.versionId.eq(versionId))
					.and(QInvRouter.invRouter.name.isNotNull().and(QInvRouter.invRouter.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MdfCabinet, String> fetchMdfCabinets(String mdfId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return mdfCabinetService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QMdfCabinet.mdfCabinet.mdfId.eq(mdfId).and(QMdfCabinet.mdfCabinet.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) mdfCabinetService.countAnyMatching(QMdfCabinet.mdfCabinet.mdfId.isNotNull()
					.and(QMdfCabinet.mdfCabinet.mdfId.eq(mdfId)).and(QMdfCabinet.mdfCabinet.name.isNotNull()
							.and(QMdfCabinet.mdfCabinet.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<OdfCabinet, String> fetchOdfCabinets(String odfId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return odfCabinetService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QOdfCabinet.odfCabinet.odfId.eq(odfId).and(QOdfCabinet.odfCabinet.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) odfCabinetService.countAnyMatching(QOdfCabinet.odfCabinet.odfId.isNotNull()
					.and(QOdfCabinet.odfCabinet.odfId.eq(odfId)).and(QOdfCabinet.odfCabinet.name.isNotNull()
							.and(QOdfCabinet.odfCabinet.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<Site, String> fetchSites(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return siteService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QSite.site.versionId.eq(versionId).and(QSite.site.name.likeIgnoreCase(filter))).stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) siteService.countAnyMatching(QSite.site.name.isNotNull()
					.and(QSite.site.versionId.isNotNull().and(QSite.site.versionId.eq(versionId)))
					.and(QSite.site.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvSite, String> fetchInvSites(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invSiteService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvSite.invSite.versionId.eq(versionId).and(QInvSite.invSite.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSiteService.countAnyMatching(QInvSite.invSite.name.isNotNull()
					.and(QInvSite.invSite.versionId.isNotNull().and(QInvSite.invSite.versionId.eq(versionId)))
					.and(QInvSite.invSite.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvWdm, String> fetchInvWdms(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invWdmService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvWdm.invWdm.versionId.eq(versionId).and(QInvWdm.invWdm.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invWdmService.countAnyMatching(QInvWdm.invWdm.name.isNotNull()
					.and(QInvWdm.invWdm.versionId.isNotNull().and(QInvWdm.invWdm.versionId.eq(versionId)))
					.and(QInvWdm.invWdm.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvBoard, String> fetchInvBoards(String versionId, String id) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invBoardService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvBoard.invBoard.versionId.eq(versionId).and(QInvBoard.invBoard.nodeId.eq(id))
									.and(QInvBoard.invBoard.boardCaption.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invBoardService.countAnyMatching(QInvBoard.invBoard.boardCaption.isNotNull()
					.and(QInvBoard.invBoard.versionId.isNotNull().and(QInvBoard.invBoard.versionId.eq(versionId)))
					.and(QInvBoard.invBoard.nodeId.isNotNull().and(QInvBoard.invBoard.nodeId.eq(id)))
					.and(QInvBoard.invBoard.boardCaption.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<Wdm, String> fetchWdmsWithSites(String siteId, String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return wdmService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QWdm.wdm.versionId.eq(versionId).and(QWdm.wdm.name.likeIgnoreCase(filter))
							.and(QWdm.wdm.site.eq(siteId)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) wdmService.countAnyMatching(
					QWdm.wdm.name.isNotNull().and(QWdm.wdm.versionId.isNotNull().and(QWdm.wdm.versionId.eq(versionId)))
							.and(QWdm.wdm.site.isNotNull().and(QWdm.wdm.site.eq(siteId)))
							.and(QWdm.wdm.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvWdm, String> fetchInvWdmsWithSites(String siteId, String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invWdmService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvWdm.invWdm.versionId.eq(versionId).and(QInvWdm.invWdm.name.likeIgnoreCase(filter))
							.and(QInvWdm.invWdm.siteId.eq(siteId)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invWdmService.countAnyMatching(QInvWdm.invWdm.name.isNotNull()
					.and(QInvWdm.invWdm.versionId.isNotNull().and(QInvWdm.invWdm.versionId.eq(versionId)))
					.and(QInvWdm.invWdm.siteId.isNotNull().and(QInvWdm.invWdm.siteId.eq(siteId)))
					.and(QInvWdm.invWdm.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvNodeInterface, String> fetchNodesInterfacesWithBoardId(String versionId, String boardId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invNodeInterfaceService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvNodeInterface.invNodeInterface.versionId.eq(versionId)
									.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter))
									.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invNodeInterfaceService
					.countAnyMatching(QInvNodeInterface.invNodeInterface.nodeName.isNotNull()
							.and(QInvNodeInterface.invNodeInterface.boardId.isNotNull()
									.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId)))
							.and(QInvNodeInterface.invNodeInterface.versionId.isNotNull()
									.and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId)))
							.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<LightNodeInterface, String> fetchLightLogicalInterfaces(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invLogicalInterfaceService.findAnyMatching(
					Projections.constructor(LightNodeInterface.class, QInvLogicalInterface.invLogicalInterface.id,
							QInvLogicalInterface.invLogicalInterface.nodeId,
							QInvLogicalInterface.invLogicalInterface.versionId,
							QInvLogicalInterface.invLogicalInterface.interfaceName),
					PageRequest.of(query.getOffset(), query.getLimit()),
					QInvLogicalInterface.invLogicalInterface.versionId.eq(versionId)
							.and(QInvLogicalInterface.invLogicalInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
							.and(QInvLogicalInterface.invLogicalInterface.interfaceName.like(filter)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invLogicalInterfaceService.countAnyMatching(QInvLogicalInterface.invLogicalInterface.versionId
					.isNotNull().and(QInvLogicalInterface.invLogicalInterface.versionId.eq(versionId))
					.and(QInvLogicalInterface.invLogicalInterface.nodeId.isNotNull())
					.and(QInvLogicalInterface.invLogicalInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
					.and(QInvLogicalInterface.invLogicalInterface.interfaceName.isNotNull())
					.and(QInvLogicalInterface.invLogicalInterface.interfaceName.like(filter)));
		});
	}

	public DataProvider<PortChannelDto, Predicate> fetchPortChannel(String versionId, Predicate predicate) {

		return DataProvider.fromFilteringCallbacks(query -> {
			Predicate filters = query.getFilter().map(p -> p).orElse(null);

			return portChannelInterfaceService.getJPAQueryFactory()
					.select(Projections.constructor(PortChannelDto.class, QPortChannelInterface.portChannelInterface.id,
							QPortChannelInterface.portChannelInterface.interfaceName,
							QPortChannelInterface.portChannelInterface.portChannelIndex,
							QPortChannelInterface.portChannelInterface.nodeState,
							QPortChannelInterface.portChannelInterface.description,
							QPortChannelInterface.portChannelInterface.logicalInterfaceType,
							QPortChannelInterface.portChannelInterface.versionId,
							QInvNetworkElement.invNetworkElement.objectId,
							QInvNetworkElement.invNetworkElement.nodeName))
					.from(QPortChannelInterface.portChannelInterface).innerJoin(QInvNetworkElement.invNetworkElement)
					.on(QPortChannelInterface.portChannelInterface.nodeId.eq(QInvNetworkElement.invNetworkElement.id))
					.where(QInvNetworkElement.invNetworkElement.versionId.eq(versionId).and(predicate))
					.limit(query.getLimit()).offset(query.getOffset()).fetchResults().getResults().stream();

		}, query -> {
			Predicate filters = query.getFilter().map(p -> p).orElse(null);

			return (int) portChannelInterfaceService.countAnyMatching(
					QPortChannelInterface.portChannelInterface.versionId.eq(versionId).and(predicate));
		});
	}

	public DataProvider<LightSubInterface, String> fetchInvSubInterfaces(String versionId, String nodeId,

			String nodeInterfaceId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invSubInterfaceService.findAnyMatching(
					Projections.constructor(LightSubInterface.class, QInvSubInterface.invSubInterface.id,
							QInvSubInterface.invSubInterface.name, QInvSubInterface.invSubInterface.nodeId,
							QInvSubInterface.invSubInterface.versionId,
							QInvSubInterface.invSubInterface.nodeInterfaceId),
					PageRequest.of(query.getOffset(), query.getLimit()),
					QInvSubInterface.invSubInterface.versionId.eq(versionId)
							.and(QInvSubInterface.invSubInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
							.and(QInvSubInterface.invSubInterface.nodeInterfaceId.eq(nodeInterfaceId))
							.and(QInvSubInterface.invSubInterface.name.like(filter)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSubInterfaceService.countAnyMatching(QInvSubInterface.invSubInterface.versionId.isNotNull()
					.and(QInvSubInterface.invSubInterface.versionId.eq(versionId)
							.and(QInvSubInterface.invSubInterface.nodeId.isNotNull()))
					.and(QInvSubInterface.invSubInterface.nodeId.eq((nodeId == null) ? "" : nodeId))
					.and(QInvSubInterface.invSubInterface.nodeInterfaceId.isNotNull())
					.and(QInvSubInterface.invSubInterface.nodeInterfaceId.eq(nodeInterfaceId))
					.and(QInvSubInterface.invSubInterface.name.isNotNull()
							.and(QInvSubInterface.invSubInterface.name.like(filter))));
		});
	}

	public DataProvider<InvNodeInterface, String> fetchNodesInterfacesWithBoardId(String versionId, String boardId,
			boolean isDown) {
		Predicate nodeStatePredicate = QInvNodeInterface.invNodeInterface.nodeState
				.in(Arrays.asList(InterfaceState.DOWN, InterfaceState.DOWNDISABLED, InterfaceState.DOWNERRDISABLED,
						InterfaceState.DOWNFAULTY, InterfaceState.DOWNMONITORING, InterfaceState.DOWNNOTCONNECTED));

		Predicate notNodeStatePredicate = QInvNodeInterface.invNodeInterface.nodeState
				.notIn(Arrays.asList(InterfaceState.DOWN, InterfaceState.DOWNDISABLED, InterfaceState.DOWNERRDISABLED,
						InterfaceState.DOWNFAULTY, InterfaceState.DOWNMONITORING, InterfaceState.DOWNNOTCONNECTED));

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			if (isDown)
				return invNodeInterfaceService.findAnyMatching(
						PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
						QInvNodeInterface.invNodeInterface.versionId.eq(versionId)
								.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter))
								.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId))
								.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId)).and(nodeStatePredicate))
						.stream();
			else
				return invNodeInterfaceService.findAnyMatching(
						PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
						QInvNodeInterface.invNodeInterface.versionId.eq(versionId)
								.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter))
								.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId)).and(notNodeStatePredicate))
						.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			if (isDown)
				return (int) invNodeInterfaceService
						.countAnyMatching(QInvNodeInterface.invNodeInterface.nodeName.isNotNull()
								.and(QInvNodeInterface.invNodeInterface.boardId.isNotNull()
										.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId)))
								.and(QInvNodeInterface.invNodeInterface.versionId.isNotNull()
										.and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId)))
								.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter))
								.and(QInvNodeInterface.invNodeInterface.nodeState.isNotNull().and(nodeStatePredicate)));
			else
				return (int) invNodeInterfaceService.countAnyMatching(QInvNodeInterface.invNodeInterface.nodeName
						.isNotNull()
						.and(QInvNodeInterface.invNodeInterface.boardId.isNotNull()
								.and(QInvNodeInterface.invNodeInterface.boardId.eq(boardId)))
						.and(QInvNodeInterface.invNodeInterface.versionId.isNotNull()
								.and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId)))
						.and(QInvNodeInterface.invNodeInterface.nodeName.likeIgnoreCase(filter))
						.and(QInvNodeInterface.invNodeInterface.nodeState.isNotNull().and(notNodeStatePredicate)));
		});
	}

	public DataProvider<LightNode, String> fetchLightMTA(String versionId, Predicate... filters) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(versionId);
			for (Predicate pred : filters) {
				predicate = predicate.and(pred);
			}
			return multiTechnologyAccessService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMultiTechnologyAccess.multiTechnologyAccess.name.likeIgnoreCase(filter).and(predicate)))
					.stream()
					.map(el -> new LightNode(el.getId(), el.getName(), PossibleNodeType.MultiTechnologyAccess));

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(versionId);
			for (Predicate pred : filters) {
				predicate = predicate.and(pred);
			}
			return (int) multiTechnologyAccessService.countAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess
					.isNotNull().and(QMultiTechnologyAccess.multiTechnologyAccess.name.isNotNull().and(
							QMultiTechnologyAccess.multiTechnologyAccess.name.likeIgnoreCase(filter).and(predicate))));
		});
	}

	public DataProvider<LightNode, String> fetchLightMdf(String versionId, Predicate... filters) {

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QMdf.mdf.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return mdfService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMdf.mdf.name.likeIgnoreCase(filter).and(predicate)))
					.stream().map(el -> new LightNode(el.getId(), el.getName(), PossibleNodeType.MDF));

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QMdf.mdf.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return (int) mdfService.countAnyMatching(QMdf.mdf.isNotNull()
					.and(QMdf.mdf.name.isNotNull().and(QMdf.mdf.name.likeIgnoreCase(filter).and(predicate))));
		});
	}

	public DataProvider<LightNode, String> fetchLightMdu(String versionId, Predicate... filters) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QMDU.mDU.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return mduService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QMDU.mDU.name.likeIgnoreCase(filter).and(predicate)))
					.stream().map(el -> new LightNode(el.getId(), el.getName(), PossibleNodeType.MDU));

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QMDU.mDU.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return (int) mduService.countAnyMatching(QMDU.mDU.isNotNull()
					.and(QMDU.mDU.name.isNotNull().and(QMDU.mDU.name.likeIgnoreCase(filter).and(predicate))));
		});
	}

	public DataProvider<InvPassiveCategory, String> fetchPassiveCategory() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invPassiveCategoryService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvPassiveCategory.invPassiveCategory.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invPassiveCategoryService.countAnyMatching(
					QInvPassiveCategory.invPassiveCategory.isNotNull().and(QInvPassiveCategory.invPassiveCategory.name
							.isNotNull().and(QInvPassiveCategory.invPassiveCategory.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<LightCustomer, String> fetchLightCustomer() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			int offset = query.getOffset();
			int limit = query.getLimit();

			return invCustomerService.findAnyMatching(
					Projections.constructor(LightCustomer.class, QInvCustomer.invCustomer.id,
							QInvCustomer.invCustomer.customerName),
					PageRequest.of(offset / limit, limit), QInvCustomer.invCustomer.customerName.like(filter)).stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) invCustomerService
					.countAnyMatching(QInvCustomer.invCustomer.id.isNotNull().and(QInvCustomer.invCustomer.customerName
							.isNotNull().and(QInvCustomer.invCustomer.customerName.like(filter))));
		});
	}

	public DataProvider<ServiceTypeConfiguration, String> fetchServiceTypeConfiguration() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			int offset = query.getOffset();
			int limit = query.getLimit();

			return serviceTypeConfigurationService
					.findAnyMatching(PageRequest.of(offset / limit, limit),
							QServiceTypeConfiguration.serviceTypeConfiguration.serviceType.likeIgnoreCase(filter))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) serviceTypeConfigurationService
					.countAnyMatching(QServiceTypeConfiguration.serviceTypeConfiguration.serviceType.isNotNull().and(
							QServiceTypeConfiguration.serviceTypeConfiguration.serviceType.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvSlaConfiguration, String> fetchInvSlaConfiguration(String serviceType) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invSlaConfigurationService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSlaConfigurationService.countAnyMatching(QInvSlaConfiguration.invSlaConfiguration
					.isNotNull().and(QInvSlaConfiguration.invSlaConfiguration.name.isNotNull()
							.and(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<String, String> fetchInvSlaConfigurationName() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invSlaConfigurationService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter)))
					.stream().map(invSla -> invSla.getName());
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSlaConfigurationService.countAnyMatching(QInvSlaConfiguration.invSlaConfiguration
					.isNotNull().and(QInvSlaConfiguration.invSlaConfiguration.name.isNotNull()
							.and(QInvSlaConfiguration.invSlaConfiguration.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvRouter, String> fetchRoutersByCustomer(String customerId,String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			int offset = query.getOffset();
			int limit = query.getLimit();

			QCustomerNERelation customerNERelation = QCustomerNERelation.customerNERelation;
			QInvRouter router = QInvRouter.invRouter;
			QElementAdditionalInfo elementAdditionalInfo = QElementAdditionalInfo.elementAdditionalInfo;

			return invRouterService.getJPAQueryFactory()
					.select(Projections.constructor(InvRouter.class, router.id, router.name, router.typeCategory,
							router.manufacturer,router.objectId))
					.from(customerNERelation).innerJoin(router)
					.on(customerNERelation.neId.eq(router.id).and(customerNERelation.customer.eq(customerId)))
					.innerJoin(elementAdditionalInfo).on(router.id.eq(elementAdditionalInfo.elementId))
					.where(customerNERelation.customer.eq(customerId)
							.and(customerNERelation.neType.eq(PossibleNodeType.Router)).and(router.name.like(filter))
							.and(elementAdditionalInfo.attribute.eq("Customer_HQ_NE"))
							.and(elementAdditionalInfo.value.eq("true").and(router.versionId.eq(versionId))))
					.offset(offset).limit(limit).fetch().stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			QCustomerNERelation customerNERelation = QCustomerNERelation.customerNERelation;
			QElementAdditionalInfo elementAdditionalInfo = QElementAdditionalInfo.elementAdditionalInfo;
			QInvRouter router = QInvRouter.invRouter;

			 return (int) invRouterService.getJPAQueryFactory()
		                .select(customerNERelation.id.count())
		                .from(customerNERelation)
		                .innerJoin(router)
		                    .on(customerNERelation.neId.eq(router.id))
		                .innerJoin(elementAdditionalInfo)
		                    .on(router.id.eq(elementAdditionalInfo.elementId))
		                .where(customerNERelation.customer.eq(customerId)
		                        .and(customerNERelation.neType.eq(PossibleNodeType.Router))
		                        .and(router.name.like(filter))  
		                        .and(elementAdditionalInfo.attribute.eq("Customer_HQ_NE"))
		                        .and(elementAdditionalInfo.value.eq("true"))
		                        .and(router.versionId.eq(versionId))) 
		                .fetchOne().intValue();
		});
	}

	public DataProvider<NetStatus, String> fetchNetStatus() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return netStatusService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QNetStatus.netStatus.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) netStatusService.countAnyMatching(QNetStatus.netStatus.isNotNull()
					.and(QNetStatus.netStatus.name.isNotNull().and(QNetStatus.netStatus.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<LightNetworkServiceInfo, String> fetchLightNetworkServiceInfos(String versionId,
			String circuitId, List<String> excludedIds) {

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			int offset = query.getOffset();
			int limit = query.getLimit();
			BooleanExpression predicate = QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceName
					.like(filter);

			if (circuitId != null) {
				predicate = predicate.and(
						QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceTypeId.eq(circuitId));
			}
            
			if (excludedIds != null && !excludedIds.isEmpty()) {
				predicate = predicate
						.and(QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.id.notIn(excludedIds));
			}
            
			return invNetworkServiceProvisionningService.findAnyMatching(
					Projections.constructor(LightNetworkServiceInfo.class,
							QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.id,
							QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.workOrderNb,
							QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.technology,
							QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceName,
							QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceTypeId,
							QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceTypeName),
					PageRequest.of(offset / limit, limit), predicate

			).stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceName
					.like(filter);
			if (circuitId != null) {
				predicate = predicate.and(
						QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceTypeId.eq(circuitId));
			}

			if (excludedIds != null && !excludedIds.isEmpty()) {
				predicate = predicate
						.and(QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.id.notIn(excludedIds));
			}
			return (int) invNetworkServiceProvisionningService
					.countAnyMatching(QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.id.isNotNull()
							.and(QInvNetworkServiceProvisionning.invNetworkServiceProvisionning.serviceName.isNotNull())
									.and(predicate));
		});
	}

	public DataProvider<ServiceBandwidth, String> fetchServiceBandwidths() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return serviceBandwidthService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QServiceBandwidth.serviceBandwidth.bwName.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) serviceBandwidthService
					.countAnyMatching(QServiceBandwidth.serviceBandwidth.bwName.likeIgnoreCase(filter));
		});
	}

	public DataProvider<LightCustomer, String> fetchCustomers(ActivationStatus status) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return customerService.findAnyMatching(
					Projections.constructor(LightCustomer.class, QCustomer.customer.id,
							QCustomer.customer.customerName),
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					(QCustomer.customer.activationStatus.eq(status)
							.and(QCustomer.customer.customerName.likeIgnoreCase(filter))))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) customerService.countAnyMatching(
					QCustomer.customer.activationStatus.eq(status).and(QCustomer.customer.id.isNotNull())
							.and(QCustomer.customer.customerName.likeIgnoreCase(filter)));
		});
	}

public DataProvider<LightServiceAccount, String> fetchLightServiceAccounts(String customerId) {

    return DataProvider.fromFilteringCallbacks(query -> {

        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
        if (!filter.equals(LIKE_SEARCH_VAR)) {
            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
        }

        int offset = query.getOffset();
        int limit = query.getLimit();

        BooleanExpression predicate =
                QInvServiceAccount.invServiceAccount.accountNumber.like(filter);

        if (customerId != null) {
            predicate = predicate.and(
                    QInvServiceAccount.invServiceAccount.customersId.eq(customerId)
            );
        }

        return invServiceAccountService.findAnyMatching(
                Projections.constructor(
                        LightServiceAccount.class,
                        QInvServiceAccount.invServiceAccount.id,
                        QInvServiceAccount.invServiceAccount.accountNumber,
                        QInvServiceAccount.invServiceAccount.bandwidth,
                        QInvServiceAccount.invServiceAccount.customerId
                ),
                PageRequest.of(offset / limit, limit),
                predicate
        ).stream();

    }, query -> {

        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
        if (!filter.equals(LIKE_SEARCH_VAR)) {
            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
        }

        BooleanExpression predicate =
                QInvServiceAccount.invServiceAccount.id.isNotNull()
                        .and(QInvServiceAccount.invServiceAccount.accountNumber.isNotNull())
                        .and(QInvServiceAccount.invServiceAccount.bandwidth.isNotNull())
                        .and(QInvServiceAccount.invServiceAccount.accountNumber.like(filter));

        if (customerId != null) {
            predicate = predicate.and(
                    QInvServiceAccount.invServiceAccount.customersId.eq(customerId)
            );
        }

        return (int) invServiceAccountService.countAnyMatching(predicate);
    });
}

	public DataProvider<LightNode, String> fetchLightNetworkElements(String versionId, PossibleNodeType... nodeTypes) {

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(versionId);
			if (nodeTypes.length > 0) {
				predicate = predicate.and(QInvNetworkElement.invNetworkElement.nodeType.in(nodeTypes));
			}
			int offset = query.getOffset();
			int limit = query.getLimit();

			return invNetworkElementService.findAnyMatching(
					Projections.constructor(LightNode.class, QInvNetworkElement.invNetworkElement.id,
							QInvNetworkElement.invNetworkElement.nodeName,
							QInvNetworkElement.invNetworkElement.nodeType),
					PageRequest.of(offset / limit, limit, Sort.by("nodeType")),
					predicate.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)
							.or(QInvNetworkElement.invNetworkElement.nodeType.stringValue().like(filter)))

			).stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(versionId);
			if (nodeTypes.length > 0) {
				predicate = predicate.and(QInvNetworkElement.invNetworkElement.nodeType.in(nodeTypes));
			}
			return (int) invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.id.isNotNull()
					.and(QInvNetworkElement.invNetworkElement.nodeName.isNotNull()
							.and(QInvNetworkElement.invNetworkElement.nodeType.isNotNull().and(predicate)
									.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)
											.or(QInvNetworkElement.invNetworkElement.nodeType.stringValue()
													.like(filter))))));
		});
	}

	public DataProvider<LightNode, String> fetchLightNetworkElements(String versionId, Predicate... filters) {

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			int offset = query.getOffset();
			int limit = query.getLimit();

			return invNetworkElementService.findAnyMatching(
					Projections.constructor(LightNode.class, QInvNetworkElement.invNetworkElement.id,
							QInvNetworkElement.invNetworkElement.nodeName,
							QInvNetworkElement.invNetworkElement.nodeType),
					PageRequest.of(offset / limit, limit, Sort.by("nodeType")),
					predicate.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)
							.or(QInvNetworkElement.invNetworkElement.nodeType.stringValue().like(filter)))

			).stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(versionId);
			if (filters.length > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return (int) invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.id.isNotNull()
					.and(QInvNetworkElement.invNetworkElement.nodeName.isNotNull()
							.and(QInvNetworkElement.invNetworkElement.nodeType.isNotNull().and(predicate)
									.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)
											.or(QInvNetworkElement.invNetworkElement.nodeType.stringValue()
													.like(filter))))));
		});
	}

	public DataProvider<LightNode, String> fetchLightNetworkElements(String versionId, List<Predicate> filters) {

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(versionId);
			if (filters.size() > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			int offset = query.getOffset();
			int limit = query.getLimit();

			return invNetworkElementService.findAnyMatching(
					Projections.constructor(LightNode.class, QInvNetworkElement.invNetworkElement.id,
							QInvNetworkElement.invNetworkElement.nodeName,
							QInvNetworkElement.invNetworkElement.nodeType),
					PageRequest.of(offset / limit, limit, Sort.by("nodeType")),
					predicate.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)
							.or(QInvNetworkElement.invNetworkElement.nodeType.stringValue().like(filter)))

			).stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(versionId);
			if (filters.size() > 0) {
				for (Predicate pred : filters) {
					predicate = predicate.and(pred);
				}

			}
			return (int) invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.id.isNotNull()
					.and(QInvNetworkElement.invNetworkElement.nodeName.isNotNull()
							.and(QInvNetworkElement.invNetworkElement.nodeType.isNotNull().and(predicate)
									.and(QInvNetworkElement.invNetworkElement.nodeName.like(filter)
											.or(QInvNetworkElement.invNetworkElement.nodeType.stringValue()
													.like(filter))))));
		});
	}

	public DataProvider<LightNodeInterface, String> fetchLightAllNodeInterfaces(String versionId, String nodeId,
			PossibleNodeType... nodeTypes) {

		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			int offset = query.getOffset();
			int limit = query.getLimit();

			return nodeInterfacesViewService.findAnyMatching(Projections.constructor(LightNodeInterface.class,
					QNodeInterfacesView.nodeInterfacesView.id, QNodeInterfacesView.nodeInterfacesView.nodeId,
					QNodeInterfacesView.nodeInterfacesView.versionId,
					QNodeInterfacesView.nodeInterfacesView.interfaceName,
					QNodeInterfacesView.nodeInterfacesView.portCaption

			), PageRequest.of(offset / limit, limit), (QNodeInterfacesView.nodeInterfacesView.nodeId.eq(nodeId)
					.and(QNodeInterfacesView.nodeInterfacesView.id.like(filter)))

			).stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return (int) nodeInterfacesViewService
					.countAnyMatching(QNodeInterfacesView.nodeInterfacesView.id.isNotNull()
							.and(QNodeInterfacesView.nodeInterfacesView.id.isNotNull()
									.and(QNodeInterfacesView.nodeInterfacesView.nodeId.eq(nodeId))
									.and(QNodeInterfacesView.nodeInterfacesView.interfaceName.isNotNull()
											.and(QNodeInterfacesView.nodeInterfacesView.interfaceName.like(filter)))));
		});
	}

	public DataProvider<LightShelf, String> fetchInvNodeShelfs(String versionId, String nodeId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invNodeShelfService
					.findAnyMatching(Projections.constructor(LightShelf.class, QInvNodeShelf.invNodeShelf.id,
							QInvNodeShelf.invNodeShelf.nodeIndex, QInvNodeShelf.invNodeShelf.nodeType,
							QInvNodeShelf.invNodeShelf.cabinetIndex, QInvNodeShelf.invNodeShelf.shelfIndex)

							, PageRequest.of(query.getOffset(), query.getLimit()), QInvNodeShelf.invNodeShelf.nodeId
									.eq(nodeId).and(QInvNodeShelf.invNodeShelf.id.like(filter)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invNodeShelfService.countAnyMatching(QInvNodeShelf.invNodeShelf.nodeId.eq(nodeId).and(
					QInvNodeShelf.invNodeShelf.nodeIndex.isNotNull().and(QInvNodeShelf.invNodeShelf.id.like(filter))));
		});
	}

	public DataProvider<LightSlot, String> fetchNodeSlots(String versionId, String shelfId) {
	    return DataProvider.fromFilteringCallbacks(query -> {
	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }
	        int offset = query.getOffset();
	        int limit = query.getLimit();

	        BooleanExpression predicate;
	        if (shelfId == null) {
	            predicate = QNodeSlot.nodeSlot.shelf.isNull();
	        } else {
	            predicate = QNodeSlot.nodeSlot.shelf.eq(shelfId);
	        }

	        return nodeSlotService
	                .findAnyMatching(
	                        Projections.constructor(LightSlot.class, 
	                            QNodeSlot.nodeSlot.id, 
	                            QNodeSlot.nodeSlot.nodeId,
	                            QNodeSlot.nodeSlot.slotIndex, 
	                            QNodeSlot.nodeSlot.nodeType, 
	                            QNodeSlot.nodeSlot.shelf,
	                            QNodeSlot.nodeSlot.shelfTypeSlot),
	                        PageRequest.of(offset / limit, limit), 
	                        predicate)
	                .stream();
	    }, query -> {
	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }
	        BooleanExpression predicate;
	        if (shelfId == null) {
	            predicate = QNodeSlot.nodeSlot.shelf.isNull();
	        } else {
	            predicate = QNodeSlot.nodeSlot.shelf.eq(shelfId);
	        }
	       
	        
	        if (!LIKE_SEARCH_VAR.equals(filter)) {
	            predicate = predicate.and(QNodeSlot.nodeSlot.id.like(filter));
	        }

	        return (int) nodeSlotService.countAnyMatching(predicate);
	    });
	}

	public DataProvider<InvRouter, String> fetchCeRoutersByCustomer(String customerId, String versionId) {
	    return DataProvider.fromFilteringCallbacks(query -> {
	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }

	        int offset = query.getOffset();
	        int limit = query.getLimit();

	        QCustomerNERelation customerNERelation = QCustomerNERelation.customerNERelation;
	        QInvRouter router = QInvRouter.invRouter;
	        QElementAdditionalInfo elementAdditionalInfo = QElementAdditionalInfo.elementAdditionalInfo;
	        QElementAdditionalInfo elementAdditionalInfoCE = QElementAdditionalInfo.elementAdditionalInfo; // Alias for second join

	        return invRouterService.getJPAQueryFactory()
	                .select(Projections.constructor(InvRouter.class,
	                        router.id,
	                        router.name,
	                        router.typeCategory,
	                        router.manufacturer,
	                        router.objectId))
	                .from(customerNERelation)
	                .innerJoin(router).on(customerNERelation.neId.eq(router.id))
	                .innerJoin(elementAdditionalInfo).on(router.id.eq(elementAdditionalInfo.elementId))
	                .leftJoin(elementAdditionalInfoCE)
	                .on(router.id.eq(elementAdditionalInfoCE.elementId)
	                        .and(elementAdditionalInfoCE.attribute.eq("Customer_HQ_NE"))
	                        .and(elementAdditionalInfoCE.value.eq("false")))
	                .where(customerNERelation.customer.eq(customerId)
	                        .and(customerNERelation.neType.eq(PossibleNodeType.Router))
	                        .and(router.name.like(filter))
	                        .and(router.versionId.eq(versionId)) 
	                        .and(elementAdditionalInfo.attribute.eq("NE_Network_Position"))
	                        .and(elementAdditionalInfo.value.in("CE", "CPE")
	                                .or(elementAdditionalInfo.value.endsWith("-CE"))))
	                .offset(offset)
	                .limit(limit)
	                .fetch().stream();
	    }, query -> {
	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }

	        QCustomerNERelation customerNERelation = QCustomerNERelation.customerNERelation;
	        QElementAdditionalInfo elementAdditionalInfo = QElementAdditionalInfo.elementAdditionalInfo;
	        QElementAdditionalInfo elementAdditionalInfoCE = QElementAdditionalInfo.elementAdditionalInfo;

	        return (int) invRouterService.getJPAQueryFactory()
	                .select(customerNERelation.id.count())
	                .from(customerNERelation)
	                .innerJoin(elementAdditionalInfo).on(customerNERelation.neId.eq(elementAdditionalInfo.elementId))
	                .leftJoin(elementAdditionalInfoCE)
	                .on(customerNERelation.neId.eq(elementAdditionalInfoCE.elementId)
	                        .and(elementAdditionalInfoCE.attribute.eq("Customer_HQ_NE"))
	                        .and(elementAdditionalInfoCE.value.eq("false")))
	                .where(customerNERelation.customer.eq(customerId)
	                        .and(customerNERelation.neType.eq(PossibleNodeType.Router))
	                        .and(customerNERelation.neId.like(filter))
	                        .and(elementAdditionalInfo.attribute.eq("NE_Network_Position"))
	                        .and(elementAdditionalInfo.value.in("CE", "CPE")
	                                .or(elementAdditionalInfo.value.endsWith("-CE"))))
	                .fetchOne().intValue();
	    });
	}


	public DataProvider<LightNetworkServiceTrafficPlan, String> fetchAVendorDdfPort(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return networkServiceTrafficPlanService
					.findAnyMatching(Projections.constructor(LightNetworkServiceTrafficPlan.class,
							QNetworkServiceTrafficPlan.networkServiceTrafficPlan.id,
							QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndMdfPort,
							QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndMdfPort,
							QNetworkServiceTrafficPlan.networkServiceTrafficPlan.aEndVendorMdfPort,
							QNetworkServiceTrafficPlan.networkServiceTrafficPlan.zEndVendorMdfPort

					)

							, PageRequest.of(query.getOffset(), query.getLimit()),
							QNetworkServiceTrafficPlan.networkServiceTrafficPlan.id.like(filter))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) networkServiceTrafficPlanService
					.countAnyMatching(QNetworkServiceTrafficPlan.networkServiceTrafficPlan.id.like(filter));
		});
	}

	public DataProvider<OspPathwayType, String> fetchOspPathwayType() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return ospPathwayTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QOspPathwayType.ospPathwayType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) ospPathwayTypeService
					.countAnyMatching(QOspPathwayType.ospPathwayType.isNotNull().and(QOspPathwayType.ospPathwayType.name
							.isNotNull().and(QOspPathwayType.ospPathwayType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<FoCableType, String> fetchFoCableTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return foCableTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QFoCableType.foCableType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) foCableTypeService
					.countAnyMatching(QFoCableType.foCableType.isNotNull().and(QFoCableType.foCableType.name.isNotNull()
							.and(QFoCableType.foCableType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<CopperCableType, String> fetchCopperCableTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return copperCableTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCopperCableType.copperCableType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) copperCableTypeService.countAnyMatching(
					QCopperCableType.copperCableType.isNotNull().and(QCopperCableType.copperCableType.name.isNotNull()
							.and(QCopperCableType.copperCableType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<MaskType, String> fetchMaskTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return maskTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QMaskType.maskType.name.likeIgnoreCase(filter))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) maskTypeService.countAnyMatching(
					QMaskType.maskType.name.isNotNull().and(QMaskType.maskType.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<InvOspPathway, String> fetchInvOspPathway(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invOspPathwayService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvOspPathway.invOspPathway.versionId.eq(versionId)
									.and(QInvOspPathway.invOspPathway.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invOspPathwayService.countAnyMatching(QInvOspPathway.invOspPathway.versionId.isNotNull()
					.and(QInvOspPathway.invOspPathway.versionId.eq(versionId)).and(QInvOspPathway.invOspPathway.name
							.isNotNull().and(QInvOspPathway.invOspPathway.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvOspPathway, String> fetchOspPathways(String ospPathwayId, String versionId) {
	    return DataProvider.fromFilteringCallbacks(query -> {

	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }

	        BooleanExpression predicate =
	                QInvOspPathway.invOspPathway.name.likeIgnoreCase(filter);

	        if (versionId != null && !versionId.isEmpty()) {
	            predicate = predicate.and(QInvOspPathway.invOspPathway.versionId.eq(versionId));
	        }
	        
	        if (ospPathwayId != null && !ospPathwayId.isEmpty()) {
	            List<String> ids = Arrays.stream(ospPathwayId.split(","))
	                    .map(String::trim)
	                    .filter(s -> !s.isEmpty())
	                    .collect(Collectors.toList());

	            predicate = predicate.and(QInvOspPathway.invOspPathway.id.in(ids));
	        }

	        return invOspPathwayService.findAnyMatching(
	                PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
	                predicate
	        ).stream();

	    }, query -> {

	        String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
	        if (!filter.equals(LIKE_SEARCH_VAR)) {
	            filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
	        }

	        BooleanExpression predicate =
	                QInvOspPathway.invOspPathway.name.likeIgnoreCase(filter);

	        if (versionId != null && !versionId.isEmpty()) {
	            predicate = predicate.and(QInvOspPathway.invOspPathway.versionId.eq(versionId));
	        }

	        if (ospPathwayId != null && !ospPathwayId.isEmpty()) {
	            List<String> ids = Arrays.stream(ospPathwayId.split(","))
	                    .map(String::trim)
	                    .filter(s -> !s.isEmpty())
	                    .collect(Collectors.toList());

	            predicate = predicate.and(QInvOspPathway.invOspPathway.id.in(ids));
	        }

	        return (int) invOspPathwayService.countAnyMatching(predicate);
	    });
	}

	public DataProvider<SpliceModuleType, String> fetchSpliceModuleTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return spliceModuleTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QSpliceModuleType.spliceModuleType.name.likeIgnoreCase(filter))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) spliceModuleTypeService.countAnyMatching(QSpliceModuleType.spliceModuleType.name.isNotNull()
					.and(QSpliceModuleType.spliceModuleType.name.likeIgnoreCase(filter)));
		});
	}

	public DataProvider<CoaxCableType, String> fetchCoaxCableTypes() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return coaxCableTypeService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QCoaxCableType.coaxCableType.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) coaxCableTypeService
					.countAnyMatching(QCoaxCableType.coaxCableType.isNotNull().and(QCoaxCableType.coaxCableType.name
							.isNotNull().and(QCoaxCableType.coaxCableType.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<InvPassiveElement, String> fetchPassiveNodeByCategoryName(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invPassiveElementService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							QInvPassiveElement.invPassiveElement.versionId.eq(versionId)
									.and(QInvPassiveElement.invPassiveElement.categoryName.likeIgnoreCase(filter)))
					.stream().filter(pe -> pe.getCategoryName() != null)
					.collect(Collectors.collectingAndThen(
							Collectors.toMap(InvPassiveElement::getCategoryName, Function.identity(), (e1, e2) -> e1),
							map -> new ArrayList<>(map.values()).stream()));
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			long count = invPassiveElementService
					.findAnyMatching(PageRequest.of(0, Integer.MAX_VALUE),
							QInvPassiveElement.invPassiveElement.versionId.eq(versionId)
									.and(QInvPassiveElement.invPassiveElement.categoryName.likeIgnoreCase(filter)))
					.stream().filter(pe -> pe.getCategoryName() != null).map(InvPassiveElement::getCategoryName)
					.distinct().count();

			return (int) count;
		});
	}

	public DataProvider<PassiveElementStatus, String> fetchPassiveElementStatus() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return passiveElementStatusService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QPassiveElementStatus.passiveElementStatus.name.likeIgnoreCase(filter)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) passiveElementStatusService.countAnyMatching(QPassiveElementStatus.passiveElementStatus
					.isNotNull().and(QPassiveElementStatus.passiveElementStatus.name.isNotNull()
							.and(QPassiveElementStatus.passiveElementStatus.name.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<Role, String> fetchRole() {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return roleService.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					(QRole.role.roleName.likeIgnoreCase(filter))).stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) roleService.countAnyMatching(QRole.role.isNotNull()
					.and(QRole.role.roleName.isNotNull().and(QRole.role.roleName.likeIgnoreCase(filter))));
		});
	}

	public DataProvider<String, String> fetchAccessList(String nodeId, String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invAccessListRecordService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvAccessListRecord.invAccessListRecord.identifier.likeIgnoreCase(filter))
									.and(QInvAccessListRecord.invAccessListRecord.nodeId.eq(nodeId))
									.and(QInvAccessListRecord.invAccessListRecord.versionId.eq(versionId)))
					.stream().map(o -> o.getIdentifier());
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invAccessListRecordService
					.countAnyMatching(QInvAccessListRecord.invAccessListRecord.isNotNull()
							.and(QInvAccessListRecord.invAccessListRecord.identifier.isNotNull()
									.and(QInvAccessListRecord.invAccessListRecord.identifier.likeIgnoreCase(filter)))
							.and(QInvAccessListRecord.invAccessListRecord.nodeId.eq(nodeId))
							.and(QInvAccessListRecord.invAccessListRecord.versionId.eq(versionId)));
		});
	}

	public DataProvider<String, String> fetchIPPrefix(String nodeId, String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invIPPrefixRecordService
					.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
							(QInvIPPrefixRecord.invIPPrefixRecord.name.likeIgnoreCase(filter))
									.and(QInvIPPrefixRecord.invIPPrefixRecord.nodeId.eq(nodeId))
									.and(QInvIPPrefixRecord.invIPPrefixRecord.versionId.eq(versionId)))
					.stream().map(o -> o.getName());
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invIPPrefixRecordService.countAnyMatching(QInvIPPrefixRecord.invIPPrefixRecord.isNotNull()
					.and(QInvIPPrefixRecord.invIPPrefixRecord.name.isNotNull()
							.and(QInvIPPrefixRecord.invIPPrefixRecord.name.likeIgnoreCase(filter)))
					.and(QInvIPPrefixRecord.invIPPrefixRecord.nodeId.eq(nodeId))
					.and(QInvIPPrefixRecord.invIPPrefixRecord.versionId.eq(versionId)));
		});
	}
	
	
	
	public DataProvider<Node, String> getNodeRoutesTrafficComboboxProvider(String versionId, PossibleNodeType type) {
		if (type.equals(PossibleNodeType.BTS))
			return DataProvider.fromFilteringCallbacks(query -> {
				String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
				if (!filter.equals(LIKE_SEARCH_VAR)) {
					filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
				}
				return btsService
						.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
								(QBts.bts.name.likeIgnoreCase(filter)
										.and(QBts.bts.instanceOf(Bts.class))
										.and(QBts.bts.instanceOf(Role2G.class).not())
										.and(QBts.bts.versionId.eq(versionId)))
								)
						.stream().map(b -> (Node)b);
			}, query -> {
				String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
				if (!filter.equals(LIKE_SEARCH_VAR)) {
					filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
				}
				return (int) btsService
						.countAnyMatching(QBts.bts.name.likeIgnoreCase(filter)
								.and(QBts.bts.instanceOf(Bts.class))
								.and(QBts.bts.instanceOf(Role2G.class).not())
								.and(QBts.bts.versionId.eq(versionId)));
			});
		
		
		
		
		if (type.equals(PossibleNodeType.CircuitTraffic)) 
			return DataProvider.fromFilteringCallbacks(query -> {
				String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
				if (!filter.equals(LIKE_SEARCH_VAR)) {
					filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
				}
				return circuitTrafficService
						.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
								(QCircuitTraffic.circuitTraffic.name.likeIgnoreCase(filter).and(QCircuitTraffic.circuitTraffic.versionId.eq(versionId))))
						.stream().map(b -> (Node)b);
			}, query -> {
				String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
				if (!filter.equals(LIKE_SEARCH_VAR)) {
					filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
				}
				return (int) circuitTrafficService
						.countAnyMatching(QCircuitTraffic.circuitTraffic.name.likeIgnoreCase(filter).and(QCircuitTraffic.circuitTraffic.versionId.eq(versionId)));
			});
		
		
		
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			
			Stream<Node> q1 = circuitService.getJPAQueryFactory()
					.selectFrom(QCircuit.circuit)
					.innerJoin(QCircuitTrafficDestination.circuitTrafficDestination)
					.on(QCircuit.circuit.destination.eq(QCircuitTrafficDestination.circuitTrafficDestination.id))
						.where((QCircuit.circuit.name.likeIgnoreCase(filter)
								.and(QCircuit.circuit.protectedId.isNull())
								.and(QCircuit.circuit.versionId.eq(versionId))
								.and(QCircuit.circuit.nodeType.eq(type)
										.or(QCircuitTrafficDestination.circuitTrafficDestination.nodeType.eq(type))
										)
								))
						.offset(query.getOffset())
						.limit(query.getLimit())
					.fetch()
					.stream().map(b -> (Node)b);
			
			return q1;
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			
			long q1 = (long) circuitService
					.countAnyMatching(
							QCircuit.circuit.name.likeIgnoreCase(filter)
									.and(QCircuit.circuit.protectedId.isNull())
									.and(QCircuit.circuit.versionId.eq(versionId))
									.and(QCircuit.circuit.nodeType.eq(type))
									);
		
			return (int) (q1);
		});
	}
	
	
	public DataProvider<Node, String> getNodeTrafficComboboxProvider(PossibleNodeType type, String versionId) {		
		switch (type) {
			case BTS :
				return DataProvider.fromFilteringCallbacks(query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return btsService
							.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
									(QBts.bts.name.likeIgnoreCase(filter)
											.and(QBts.bts.instanceOf(Bts.class))
											.and(QBts.bts.instanceOf(Role2G.class).not())
											.and(QBts.bts.versionId.eq(versionId)))
									)
							.stream().map(b -> (Node)b);
				}, query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return (int) btsService
							.countAnyMatching(QBts.bts.name.likeIgnoreCase(filter)
									.and(QBts.bts.instanceOf(Bts.class))
									.and(QBts.bts.instanceOf(Role2G.class).not())
									.and(QBts.bts.versionId.eq(versionId)));
				});
				
			case BSC:
				return DataProvider.fromFilteringCallbacks(query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return bscService
							.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
									(QBsc.bsc.name.likeIgnoreCase(filter)
											.and(QBsc.bsc.instanceOf(Bsc.class))
											.and(QBsc.bsc.instanceOf(Role2GController.class).not())
											.and(QBsc.bsc.versionId.eq(versionId)))
									)
							.stream().map(b -> (Node)b);
				}, query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return (int) bscService
							.countAnyMatching(QBsc.bsc.name.likeIgnoreCase(filter)
									.and(QBsc.bsc.instanceOf(Bsc.class))
									.and(QBsc.bsc.instanceOf(Role2GController.class).not())
									.and(QBsc.bsc.versionId.eq(versionId)));
				});
			
			case NodeB:
				return DataProvider.fromFilteringCallbacks(query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return nodeBService
							.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
									(QNodeB.nodeB.name.likeIgnoreCase(filter)
											.and(QNodeB.nodeB.instanceOf(NodeB.class))
											.and(QNodeB.nodeB.instanceOf(Role3G.class).not())
											.and(QNodeB.nodeB.versionId.eq(versionId)))
									)
							.stream().map(b -> (Node)b);
				}, query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return (int) nodeBService
							.countAnyMatching(QNodeB.nodeB.name.likeIgnoreCase(filter)
									.and(QNodeB.nodeB.instanceOf(NodeB.class))
									.and(QNodeB.nodeB.instanceOf(Role3G.class).not())
									.and(QNodeB.nodeB.versionId.eq(versionId)));
				});
				
			case eNodeB:
				return DataProvider.fromFilteringCallbacks(query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return eNodeBService
							.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
									(QENodeB.eNodeB.name.likeIgnoreCase(filter)
											.and(QENodeB.eNodeB.instanceOf(ENodeB.class))
											.and(QENodeB.eNodeB.instanceOf(Role4G.class).not())
											.and(QENodeB.eNodeB.versionId.eq(versionId)))
									)
							.stream().map(b -> (Node)b);
				}, query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return (int) eNodeBService
							.countAnyMatching(QENodeB.eNodeB.name.likeIgnoreCase(filter)
									.and(QENodeB.eNodeB.instanceOf(ENodeB.class))
									.and(QENodeB.eNodeB.versionId.eq(versionId)));
				});
			case RNC:
				return DataProvider.fromFilteringCallbacks(query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return rncService
							.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
									(QRnc.rnc.name.likeIgnoreCase(filter)
											.and(QRnc.rnc.instanceOf(Rnc.class))
											.and(QRnc.rnc.instanceOf(Role3GController.class).not())
											.and(QRnc.rnc.versionId.eq(versionId)))
									)
							.stream().map(b -> (Node)b);
				}, query -> {
					String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
					if (!filter.equals(LIKE_SEARCH_VAR)) {
						filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
					}
					return (int) rncService
							.countAnyMatching(QRnc.rnc.name.likeIgnoreCase(filter)
									.and(QRnc.rnc.instanceOf(Rnc.class))
									.and(QRnc.rnc.instanceOf(Role3GController.class).not())
									.and(QRnc.rnc.versionId.eq(versionId)));
				});
				
				case MiscTraffic:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return misctrafficService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QMiscTraffic.miscTraffic.name.likeIgnoreCase(filter)
												.and(QMiscTraffic.miscTraffic.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) misctrafficService.countAnyMatching(
								QMiscTraffic.miscTraffic.name.likeIgnoreCase(filter)
										.and(QMiscTraffic.miscTraffic.versionId.eq(versionId)));
					});

				case EthernetSwitch:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return ehternetswitchService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QEthernetSwitch.ethernetSwitch.name.likeIgnoreCase(filter)
												.and(QEthernetSwitch.ethernetSwitch.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) ehternetswitchService.countAnyMatching(
								QEthernetSwitch.ethernetSwitch.name.likeIgnoreCase(filter)
										.and(QEthernetSwitch.ethernetSwitch.versionId.eq(versionId)));
					});

				case Router:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return routerService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QRouter.router.name.likeIgnoreCase(filter)
												.and(QRouter.router.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) routerService.countAnyMatching(
								QRouter.router.name.likeIgnoreCase(filter)
										.and(QRouter.router.versionId.eq(versionId)));
					});

				case ADM:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return admService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QAdm.adm.name.likeIgnoreCase(filter)
												.and(QAdm.adm.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) admService.countAnyMatching(
								QAdm.adm.name.likeIgnoreCase(filter)
										.and(QAdm.adm.versionId.eq(versionId)));
					});

				case ATMSwitch:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return atmswitchService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QAtmSwitch.atmSwitch.name.likeIgnoreCase(filter)
												.and(QAtmSwitch.atmSwitch.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) atmswitchService.countAnyMatching(
								QAtmSwitch.atmSwitch.name.likeIgnoreCase(filter)
										.and(QAtmSwitch.atmSwitch.versionId.eq(versionId)));
					});

				case IDU:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return iduService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QIdu.idu.name.likeIgnoreCase(filter)
												.and(QIdu.idu.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) iduService.countAnyMatching(
								QIdu.idu.name.likeIgnoreCase(filter)
										.and(QIdu.idu.versionId.eq(versionId)));
					});

				case MGW:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return mgwService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QMgw.mgw.name.likeIgnoreCase(filter)
												.and(QMgw.mgw.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) mgwService.countAnyMatching(
								QMgw.mgw.name.likeIgnoreCase(filter)
										.and(QMgw.mgw.versionId.eq(versionId)));
					});

				case MFS:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return mfsService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QMfs.mfs.name.likeIgnoreCase(filter)
												.and(QMfs.mfs.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) mfsService.countAnyMatching(
								QMfs.mfs.name.likeIgnoreCase(filter)
										.and(QMfs.mfs.versionId.eq(versionId)));
					});

				case SGSN:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return sgsnService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QSgsn.sgsn.name.likeIgnoreCase(filter)
												.and(QSgsn.sgsn.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) sgsnService.countAnyMatching(
								QSgsn.sgsn.name.likeIgnoreCase(filter)
										.and(QSgsn.sgsn.versionId.eq(versionId)));
					});

				case GGSN:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return ggsnService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QGgsn.ggsn.name.likeIgnoreCase(filter)
												.and(QGgsn.ggsn.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) ggsnService.countAnyMatching(
								QGgsn.ggsn.name.likeIgnoreCase(filter)
										.and(QGgsn.ggsn.versionId.eq(versionId)));
					});

				case MSS:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return mssService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QMss.mss.name.likeIgnoreCase(filter)
												.and(QMss.mss.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) mssService.countAnyMatching(
								QMss.mss.name.likeIgnoreCase(filter)
										.and(QMss.mss.versionId.eq(versionId)));
					});

				case RanBs:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return ranBsService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QRanBsNode.ranBsNode.name.likeIgnoreCase(filter)
												.and(QRanBsNode.ranBsNode.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) ranBsService.countAnyMatching(
								QRanBsNode.ranBsNode.name.likeIgnoreCase(filter)
										.and(QRanBsNode.ranBsNode.versionId.eq(versionId)));
					});

				case ONT:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return ontService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QONT.oNT.name.likeIgnoreCase(filter)
												.and(QONT.oNT.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) ontService.countAnyMatching(
								QONT.oNT.name.likeIgnoreCase(filter)
										.and(QONT.oNT.versionId.eq(versionId)));
					});

				case MSC:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return mscService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QMsc.msc.name.likeIgnoreCase(filter)
												.and(QMsc.msc.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) mscService.countAnyMatching(
								QMsc.msc.name.likeIgnoreCase(filter)
										.and(QMsc.msc.versionId.eq(versionId)));
					});

				case MME:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return mmeService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QMME.mME.name.likeIgnoreCase(filter)
												.and(QMME.mME.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) mmeService.countAnyMatching(
								QMME.mME.name.likeIgnoreCase(filter)
										.and(QMME.mME.versionId.eq(versionId)));
					});

				case COREELEMENT:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return coreElementService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QCoreElement.coreElement.name.likeIgnoreCase(filter)
												.and(QCoreElement.coreElement.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) coreElementService.countAnyMatching(
								QCoreElement.coreElement.name.likeIgnoreCase(filter)
										.and(QCoreElement.coreElement.versionId.eq(versionId)));
					});

				case Optical_Splitter:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return opticalSplitterService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QOpticalSplitter.opticalSplitter.name.likeIgnoreCase(filter)
												.and(QOpticalSplitter.opticalSplitter.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) opticalSplitterService.countAnyMatching(
								QOpticalSplitter.opticalSplitter.name.likeIgnoreCase(filter)
										.and(QOpticalSplitter.opticalSplitter.versionId.eq(versionId)));
					});

				case XDSL_BOX:
					return DataProvider.fromFilteringCallbacks(query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return xdslBoxService
								.findAnyMatching(PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
										QXDSLBox.xDSLBox.name.likeIgnoreCase(filter)
												.and(QXDSLBox.xDSLBox.versionId.eq(versionId)))
								.stream().map(b -> (Node) b);
					}, query -> {
						String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
						if (!filter.equals(LIKE_SEARCH_VAR)) {
							filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
						}
						return (int) xdslBoxService.countAnyMatching(
								QXDSLBox.xDSLBox.name.likeIgnoreCase(filter)
										.and(QXDSLBox.xDSLBox.versionId.eq(versionId)));
					});

		}
		
		return null;
	}
	
	public DataProvider<InvTransmissionLink, String> fetchTransmissionLinks(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return invTransmissionLinkService.findAnyMatching(
					PageRequest.of(query.getOffset() / query.getLimit(), query.getLimit()),
					QInvTransmissionLink.invTransmissionLink.objectId.likeIgnoreCase(filter)
					.and(QInvTransmissionLink.invTransmissionLink.versionId.eq(versionId)))
					.stream();
		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invTransmissionLinkService.countAnyMatching(QInvTransmissionLink.invTransmissionLink.objectId.likeIgnoreCase(filter)
					.and(QInvTransmissionLink.invTransmissionLink.versionId.eq(versionId)));
		});
	}

    public DataProvider<LightNodeSiteDto, String> fetchSitesWithWdms(String versionId) {
        return DataProvider.fromFilteringCallbacks(query -> {
            String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
            if (!filter.equals(LIKE_SEARCH_VAR)) {
                filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
            }

            return siteService.findSitesHavingWdms(versionId, filter, query.getOffset(), query.getLimit()).stream();
        }, query -> {
            String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
            if (!filter.equals(LIKE_SEARCH_VAR)) {
                filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
            }

            return (int) siteService.countSitesHavingWdms(versionId, filter);
        });
    }

    public DataProvider<LightWdmDTO, String> fetchWdmsBySiteId(String versionId, String siteId) {
        return DataProvider.fromFilteringCallbacks(query -> {
            String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
            if (!filter.equals(LIKE_SEARCH_VAR)) {
                filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
            }

            return wdmService.findWdmsBySiteId(versionId, siteId, filter, query.getOffset(), query.getLimit()).stream();
        }, query -> {
            String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
            if (!filter.equals(LIKE_SEARCH_VAR)) {
                filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
            }

            return (int) wdmService.countWdmsBySiteId(versionId, siteId, filter);
        });
    }

    public DataProvider<LightBoardDTO, String> fetchTransponderBoards(String versionId, String nodeId) {
        return DataProvider.fromFilteringCallbacks(query -> {
            String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
            if (!filter.equals(LIKE_SEARCH_VAR)) {
                filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
            }

            return UcmdbServiceProvider.getInstance().getNodeBoardService()
                .findTransponderBoards(versionId, nodeId, filter, query.getOffset(), query.getLimit()).stream();
        }, query -> {
            String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
            if (!filter.equals(LIKE_SEARCH_VAR)) {
                filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
            }

            return (int) UcmdbServiceProvider.getInstance().getNodeBoardService()
                .countTransponderBoards(versionId, nodeId, filter);
        });
    }

    public DataProvider<LightInterfaceDTO, String> fetchLineInterfacesForLambdaRoute(
        String versionId, String nodeId, LightBoardDTO board,
        Float targetFrequency, String excludeRouteId) {

        java.util.List<LightInterfaceDTO> interfacesList =
            UcmdbServiceProvider.getInstance().getNodeInterfaceService()
                .filterLineInterfacesForLambdaRoute(versionId, nodeId, board, targetFrequency, excludeRouteId);

        final java.util.List<LightInterfaceDTO> interfaces =
            (interfacesList != null) ? interfacesList : java.util.Collections.emptyList();

        return DataProvider.fromFilteringCallbacks(
            query -> {
                String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
                java.util.stream.Stream<LightInterfaceDTO> filteredStream = filterInterfacesStream(interfaces, filter);
                int offset = query.getOffset();
                int limit = query.getLimit();
                return filteredStream.skip(offset).limit(limit);
            },
            query -> countFilteredInterfaces(interfaces, query.getFilter().orElse(LIKE_SEARCH_VAR))
        );
    }

    private java.util.stream.Stream<LightInterfaceDTO> filterInterfacesStream(
        java.util.List<LightInterfaceDTO> interfaces, String filter) {
        if (filter.equals(LIKE_SEARCH_VAR)) {
            return interfaces.stream();
        }

        String lowerFilter = filter.toLowerCase();
        return interfaces.stream()
            .filter(iface -> matchesInterfaceName(iface, lowerFilter));
    }

    private int countFilteredInterfaces(java.util.List<LightInterfaceDTO> interfaces, String filter) {
        if (filter.equals(LIKE_SEARCH_VAR)) {
            return interfaces.size();
        }

        String lowerFilter = filter.toLowerCase();
        return (int) interfaces.stream()
            .filter(iface -> matchesInterfaceName(iface, lowerFilter))
            .count();
    }

    private boolean matchesInterfaceName(LightInterfaceDTO iface, String lowerFilter) {
        String name = iface.getInterfaceName();
        return name != null && name.toLowerCase().contains(lowerFilter);
    }
    public DataProvider<InvSite, String> fetchLightInvSites(String versionId) {
		return DataProvider.fromFilteringCallbacks(query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}

			return invSiteService.findAnyMatching(
					Projections.constructor(InvSite.class, QInvSite.invSite.id,
							QInvSite.invSite.objectId,QInvSite.invSite.name,
							QInvSite.invSite.versionId),
					PageRequest.of(query.getOffset(), query.getLimit()),
					QInvSite.invSite.versionId.eq(versionId)
							.and(QInvSite.invSite.name.like(filter)))
					.stream();

		}, query -> {
			String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
			if (!filter.equals(LIKE_SEARCH_VAR)) {
				filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
			}
			return (int) invSiteService.countAnyMatching(QInvSite.invSite.versionId
					.isNotNull().and(QInvSite.invSite.versionId.eq(versionId))
					 .and(QInvSite.invSite.name.isNotNull())
					.and(QInvSite.invSite.name.like(filter)));
		});
	}

    public DataProvider<InvCopperDistributionFrame, String> fetchPossibleCopperCopyTargets(
            String versionId,
            String sourceId,
            Predicate... additionalPredicates) {

        return DataProvider.fromFilteringCallbacks(

            query -> {
                String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
                if (!filter.equals(LIKE_SEARCH_VAR)) {
                    filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
                }

                QMdfCabinet cab = new QMdfCabinet("cab");  
                BooleanExpression basePredicate = QInvCopperDistributionFrame.invCopperDistributionFrame.versionId.eq(versionId)
                        .and(QInvCopperDistributionFrame.invCopperDistributionFrame.id.ne(sourceId))
                        .and(QInvCopperDistributionFrame.invCopperDistributionFrame.name.likeIgnoreCase(filter));

                BooleanExpression predicate = basePredicate;
                for (Predicate p : additionalPredicates) {
                    if (p != null) {
                        predicate = predicate.and(p);
                    }
                }

                BooleanExpression noCabinets = JPAExpressions
                        .selectOne()
                        .from(cab)
                        .where(
                                cab.mdfId.eq(QInvCopperDistributionFrame.invCopperDistributionFrame.id)  // ← adapte si nom FK différent !
                        )
                        .limit(1)
                        .exists()
                        .not();

                BooleanExpression finalPredicate = predicate.and(noCabinets);

                List<Expression<?>> projections = Arrays.asList(
                        QInvCopperDistributionFrame.invCopperDistributionFrame.id,
                        QInvCopperDistributionFrame.invCopperDistributionFrame.name,
                        QInvCopperDistributionFrame.invCopperDistributionFrame.objectId,
                        QInvCopperDistributionFrame.invCopperDistributionFrame.versionId
                );

                int page = query.getOffset() / query.getLimit();

                Pageable pageable = PageRequest.of(page, query.getLimit());

                Page<InvCopperDistributionFrame> pageResult = invCopperDistributionFrameService.findAnyMatching(
                        projections,
                        pageable,
                        finalPredicate
                );

                return pageResult.getContent().stream();
            },

            query -> {
                String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
                if (!filter.equals(LIKE_SEARCH_VAR)) {
                    filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
                }

                QMdfCabinet cab = new QMdfCabinet("cab");

                BooleanExpression baseCount = QInvCopperDistributionFrame.invCopperDistributionFrame.versionId.eq(versionId)
                        .and(QInvCopperDistributionFrame.invCopperDistributionFrame.id.ne(sourceId))
                        .and(QInvCopperDistributionFrame.invCopperDistributionFrame.name.likeIgnoreCase(filter));

                BooleanExpression predicate = baseCount;
                for (Predicate p : additionalPredicates) {
                    if (p != null) {
                        predicate = predicate.and(p);
                    }
                }

                BooleanExpression noCabinets = JPAExpressions
                        .selectOne()
                        .from(cab)
                        .where(
                                cab.mdfId.eq(QInvCopperDistributionFrame.invCopperDistributionFrame.id) 
                        )
                        .limit(1)
                        .exists()
                        .not();

                long total = invCopperDistributionFrameService.countAnyMatching(predicate.and(noCabinets));
                return (int) total;
            }
        );
    }
    
    public DataProvider<InvFiberDistributionFrame, String> fetchPossibleFiberCopyTargets(
            String versionId,
            String sourceId,
            Predicate... additionalPredicates) {

        return DataProvider.fromFilteringCallbacks(

            query -> {
                String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
                if (!filter.equals(LIKE_SEARCH_VAR)) {
                    filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
                }

                QOdfCabinet cab = new QOdfCabinet("cab");

                BooleanExpression basePredicate = QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId)
                        .and(QInvFiberDistributionFrame.invFiberDistributionFrame.id.ne(sourceId))
                        .and(QInvFiberDistributionFrame.invFiberDistributionFrame.name.likeIgnoreCase(filter));

                BooleanExpression predicate = basePredicate;
                for (Predicate p : additionalPredicates) {
                    if (p != null) {
                        predicate = predicate.and(p);
                    }
                }

                BooleanExpression noCabinets = JPAExpressions
                        .selectOne()
                        .from(cab)
                        .where(cab.odfId.eq(QInvFiberDistributionFrame.invFiberDistributionFrame.id))
                        .limit(1)
                        .exists()
                        .not();

                BooleanExpression finalPredicate = predicate.and(noCabinets);

                List<Expression<?>> projections = Arrays.asList(
                        QInvFiberDistributionFrame.invFiberDistributionFrame.id,
                        QInvFiberDistributionFrame.invFiberDistributionFrame.name,
                        QInvFiberDistributionFrame.invFiberDistributionFrame.objectId,
                        QInvFiberDistributionFrame.invFiberDistributionFrame.versionId
                );

                int page = query.getOffset() / query.getLimit();
                Pageable pageable = PageRequest.of(page, query.getLimit());

                Page<InvFiberDistributionFrame> pageResult = invOdfService.findAnyMatching(
                        projections,
                        pageable,
                        finalPredicate
                );

         
                return pageResult.getContent().stream();
            },

            query -> {
                String filter = query.getFilter().orElse(LIKE_SEARCH_VAR);
                if (!filter.equals(LIKE_SEARCH_VAR)) {
                    filter = LIKE_SEARCH_VAR + filter + LIKE_SEARCH_VAR;
                }

                QOdfCabinet cab = new QOdfCabinet("cab");

                BooleanExpression baseCount = QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId)
                        .and(QInvFiberDistributionFrame.invFiberDistributionFrame.id.ne(sourceId))
                        .and(QInvFiberDistributionFrame.invFiberDistributionFrame.name.likeIgnoreCase(filter));

                BooleanExpression predicate = baseCount;
                for (Predicate p : additionalPredicates) {
                    if (p != null) {
                        predicate = predicate.and(p);
                    }
                }

                BooleanExpression noCabinets = JPAExpressions
                        .selectOne()
                        .from(cab)
                        .where(cab.odfId.eq(QInvFiberDistributionFrame.invFiberDistributionFrame.id))
                        .limit(1)
                        .exists()
                        .not();

                long total = invOdfService.countAnyMatching(predicate.and(noCabinets));

                return (int) total; 
            }
        );
    }    
    private JPAQueryFactory getQueryFactory() {
        return UcmdbServiceProvider.getInstance().getOdfPortService().getJPAQueryFactory();
    }

    // On récupère les numéros de ligne pour alimenter la Grid
    public DataProvider<Integer, String> fetchOdfMatrixDataProvider(String versionId, String nodeObjectId) {
        return DataProvider.fromFilteringCallbacks(
            query -> getQueryFactory()
                    .select(QOdfPort.odfPort.rowIndex).distinct()
                    .from(QOdfPort.odfPort)
                    .innerJoin(QOdfMagazine.odfMagazine).on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id))
                    .innerJoin(QOdfCabinet.odfCabinet).on(QOdfMagazine.odfMagazine.cabinet.eq(QOdfCabinet.odfCabinet.id))
                    .innerJoin(QOdf.odf).on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
                    .where(QOdf.odf.objectId.eq(nodeObjectId).and(QOdf.odf.versionId.eq(versionId)))
                    .orderBy(QOdfPort.odfPort.rowIndex.asc())
                    .offset(query.getOffset())
                    .limit(query.getLimit())
                    .fetch().stream(),
            query -> {
                Long count = getQueryFactory()
                        .select(QOdfPort.odfPort.rowIndex.countDistinct())
                        .from(QOdfPort.odfPort)
                        .innerJoin(QOdfMagazine.odfMagazine).on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id))
                        .innerJoin(QOdfCabinet.odfCabinet).on(QOdfMagazine.odfMagazine.cabinet.eq(QOdfCabinet.odfCabinet.id))
                        .innerJoin(QOdf.odf).on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
                        .where(QOdf.odf.objectId.eq(nodeObjectId).and(QOdf.odf.versionId.eq(versionId)))
                        .fetchOne();
                return count != null ? count.intValue() : 0;
            }
        );
    }

    // Récupère les ports d'une ligne précise pour éviter les boucles SQL
    public List<OdfPort> getPortsByRow(String nodeObjectId, String versionId, int rowIndex) {
        return getQueryFactory()
                .selectFrom(QOdfPort.odfPort)
                .innerJoin(QOdfMagazine.odfMagazine).on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id))
                .innerJoin(QOdfCabinet.odfCabinet).on(QOdfMagazine.odfMagazine.cabinet.eq(QOdfCabinet.odfCabinet.id))
                .innerJoin(QOdf.odf).on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
                .where(QOdf.odf.objectId.eq(nodeObjectId)
                        .and(QOdf.odf.versionId.eq(versionId))
                        .and(QOdfPort.odfPort.rowIndex.eq(rowIndex)))
                .fetch();
    }

    public int getMaxColumns(String nodeObjectId, String versionId) {
        Integer max = getQueryFactory()
                .select(QOdfPort.odfPort.columnIndex.max())
                .from(QOdfPort.odfPort)
                .innerJoin(QOdfMagazine.odfMagazine).on(QOdfPort.odfPort.magazine.eq(QOdfMagazine.odfMagazine.id))
                .innerJoin(QOdfCabinet.odfCabinet).on(QOdfMagazine.odfMagazine.cabinet.eq(QOdfCabinet.odfCabinet.id))
                .innerJoin(QOdf.odf).on(QOdf.odf.id.eq(QOdfCabinet.odfCabinet.odfId))
                .where(QOdf.odf.objectId.eq(nodeObjectId).and(QOdf.odf.versionId.eq(versionId)))
                .fetchOne();
        return max != null ? max : 0;
    }

    public DataProvider<Integer, String> fetchMdfMatrixDataProvider(String versionId, String nodeObjectId) {
        return DataProvider.fromFilteringCallbacks(
            query -> getQueryFactory()
                    .select(QMdfPort.mdfPort.rowIndex).distinct()
                    .from(QMdfPort.mdfPort)
                    .innerJoin(QMdfMagazine.mdfMagazine).on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id))
                    // Correction : Utilisation du champ 'cabinet' au lieu de 'mdfCabinet'
                    .innerJoin(QMdfCabinet.mdfCabinet).on(QMdfMagazine.mdfMagazine.cabinet.eq(QMdfCabinet.mdfCabinet.id))
                    .innerJoin(QMdf.mdf).on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
                    .where(QMdf.mdf.objectId.eq(nodeObjectId).and(QMdf.mdf.versionId.eq(versionId)))
                    .orderBy(QMdfPort.mdfPort.rowIndex.asc())
                    .offset(query.getOffset())
                    .limit(query.getLimit())
                    .fetch().stream(),
            query -> {
                Long count = getQueryFactory()
                        .select(QMdfPort.mdfPort.rowIndex.countDistinct())
                        .from(QMdfPort.mdfPort)
                        .innerJoin(QMdfMagazine.mdfMagazine).on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id))
                        .innerJoin(QMdfCabinet.mdfCabinet).on(QMdfMagazine.mdfMagazine.cabinet.eq(QMdfCabinet.mdfCabinet.id))
                        .innerJoin(QMdf.mdf).on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
                        .where(QMdf.mdf.objectId.eq(nodeObjectId).and(QMdf.mdf.versionId.eq(versionId)))
                        .fetchOne();
                return count != null ? count.intValue() : 0;
            }
        );
    }

    public List<MdfPort> getMdfPortsByRow(String nodeObjectId, String versionId, int rowIndex) {
        return getQueryFactory()
                .selectFrom(QMdfPort.mdfPort)
                .innerJoin(QMdfMagazine.mdfMagazine).on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id))
                .innerJoin(QMdfCabinet.mdfCabinet).on(QMdfMagazine.mdfMagazine.cabinet.eq(QMdfCabinet.mdfCabinet.id))
                .innerJoin(QMdf.mdf).on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
                .where(QMdf.mdf.objectId.eq(nodeObjectId)
                        .and(QMdf.mdf.versionId.eq(versionId))
                        .and(QMdfPort.mdfPort.rowIndex.eq(rowIndex)))
                .fetch();
    }

    public int getMaxMdfColumns(String nodeObjectId, String versionId) {
        Integer max = getQueryFactory()
                .select(QMdfPort.mdfPort.columnIndex.max())
                .from(QMdfPort.mdfPort)
                .innerJoin(QMdfMagazine.mdfMagazine).on(QMdfPort.mdfPort.magazine.eq(QMdfMagazine.mdfMagazine.id))
                .innerJoin(QMdfCabinet.mdfCabinet).on(QMdfMagazine.mdfMagazine.cabinet.eq(QMdfCabinet.mdfCabinet.id))
                .innerJoin(QMdf.mdf).on(QMdf.mdf.id.eq(QMdfCabinet.mdfCabinet.mdfId))
                .where(QMdf.mdf.objectId.eq(nodeObjectId).and(QMdf.mdf.versionId.eq(versionId)))
                .fetchOne();
        return max != null ? max : 0;
    }
}
