package com.nettom.ace.ucmdb.domain.service;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import com.google.common.collect.Lists;
import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.client.backend.support.IterableUtil;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.IpDataDetails;
import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightFnObject;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBean;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanContextHolder;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanExtended;
import com.nettom.ace.ucmdb.domain.dto.OspConnectionNodeDto;
import com.nettom.ace.ucmdb.domain.dto.TrafficManagerDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetails;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.InterfacesTypes;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.TrLinkIduBoardTypes;
import com.nettom.ace.ucmdb.domain.model.TrLinkTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OduConnectionType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.VersionType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.autoimporter.NetworkElementDump;
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.model.catalog.MfsType;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMduType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.catalog.QOdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.QOpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.InternalLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineCatalog;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineOfferedCapacity;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.NonLeasedLineLink;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QInternalLinkType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QLeasedLineOfferedCapacity;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.QNonLeasedLineLink;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.common.NeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccountNeRelation;
import com.nettom.ace.ucmdb.domain.model.configuration.IBeanConfiguration.NEPBundles;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.NonRoutedSiteDto;
import com.nettom.ace.ucmdb.domain.model.dwdm.ActivePort;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.Mask;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPort;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.QMask;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaOnSite;
import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaSideArm;
import com.nettom.ace.ucmdb.domain.model.hibernate.QAntennaSideArm;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Hsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord.HsrpType;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.QLogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.cloud.Cloud;
import com.nettom.ace.ucmdb.domain.model.mpls.cloud.QCloud;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.AccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.network.*;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QLteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QMME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QSGW;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.PcuCard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QDxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QMfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrau;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QInvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mpls.MplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QNodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QSRanController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.RegistrationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceProtection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortMeduimType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMapping;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMappingSet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Tranceiver;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface.VirtualInterfaceName;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;
import com.nettom.ace.ucmdb.domain.model.preferences.QTrLinkPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.TrLinkPreferences;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.QIsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.rsvp.QRsvpDestination;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIpclk;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMdu;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMfs;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOnt;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvSmartExtension;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrau;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvXDSLBox;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRanBsNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvSRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvRouter;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeCabinet;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;
import com.nettom.ace.ucmdb.domain.repository.version.VersionRepository;
import com.nettom.ace.ucmdb.domain.service.dwdm.MaskService;
import com.nettom.ace.ucmdb.domain.service.network.AntennaArmService;
import com.nettom.ace.ucmdb.domain.service.network.AntennaSupportService;
import com.nettom.ace.ucmdb.domain.service.network.CgpService;
import com.nettom.ace.ucmdb.domain.service.network.CombinerService;
import com.nettom.ace.ucmdb.domain.service.network.FeederService;
import com.nettom.ace.ucmdb.domain.service.network.IpclkService;
import com.nettom.ace.ucmdb.domain.service.network.JumperService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.RepeaterService;
import com.nettom.ace.ucmdb.domain.service.network.SplitterService;
import com.nettom.ace.ucmdb.domain.service.network.TmaService;
import com.nettom.ace.ucmdb.domain.service.network.TmbService;
import com.nettom.ace.ucmdb.domain.service.network.XdslBoxService;
import com.nettom.ace.ucmdb.domain.service.network.XdslSplitterService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

@Service
public class VersionService extends UcmdbAbstractService<Version, String, VersionRepository> implements HasLogger {
	private static final Log log = LogFactory.getLog(VersionService.class);
	@Value("${numbered.access.nodes:}")
	private String numberedAccessNodes;
	
	public Version getVersionByName(String name) {
		QVersion qVersion = QVersion.version;

		return findAnyMatching(qVersion.name.eq(name)).stream().findFirst()
				.orElseThrow(() -> new EntityNotFoundException("Version not found with name: " + name));
	}

	private class SortedNodeTypeBean<T extends TelecomNodeBean> implements Comparator<T> {

		@Override
		public int compare(T o1, T o2) {

			String name1 = o1.getNptName();
			String name2 = o2.getNptName();

			return name1.compareToIgnoreCase(name2);
		}

	}

	public void deleteIpRecords(InvNode node) {
		List<IpVrfRecord> ipVrfRecords = new ArrayList<IpVrfRecord>();
		List<RoutingTableRecord> routingTableRecords = new ArrayList<RoutingTableRecord>();
		List<AccessList> accessLists = new ArrayList<AccessList>();
		List<IpPrefixList> ipPrefixLists = new ArrayList<IpPrefixList>();
		List<RouteMap> routeMaps = new ArrayList<RouteMap>();

		List<IpVrfRecord> ipVrfRecordsSource = UcmdbServiceProvider.getInstance().getIpVrfRecordService()
				.findByVpnId(node.getId());
		ipVrfRecords.addAll(ipVrfRecordsSource);

		List<RoutingTableRecord> routingTableRecordsSource = UcmdbServiceProvider.getInstance()
				.getRoutingTableRecordService().findByVersionidAndNodeId(node.getVersionId(), node.getId());
		routingTableRecords.addAll(routingTableRecordsSource);

		List<AccessList> accessListsSource = UcmdbServiceProvider.getInstance().getAccessListService()
				.findByVersionIdAndNodeId(node.getVersionId(), node.getId());
		accessLists.addAll(accessListsSource);

		List<IpPrefixList> ipPrefixListsSource = UcmdbServiceProvider.getInstance().getIpPrefixListService()
				.findByVersionIdAndNodeId(node.getVersionId(), node.getId());
		ipPrefixLists.addAll(ipPrefixListsSource);

		List<RouteMap> routeMapsSource = UcmdbServiceProvider.getInstance().getRouteMapService()
				.findByVersionIdAndNodeId(node.getVersionId(), node.getId());
		routeMaps.addAll(routeMapsSource);

		for (IpVrfRecord ipVrfRecord : ipVrfRecords) {
			UcmdbServiceProvider.getInstance().getIpVrfRecordService().delete(ipVrfRecord);
		}
		for (RoutingTableRecord routingTableRecord : routingTableRecords) {
			UcmdbServiceProvider.getInstance().getRoutingTableRecordService().delete(routingTableRecord);
		}

		for (AccessList accessList : accessLists) {
			UcmdbServiceProvider.getInstance().getAccessListService().delete(accessList);
		}
		for (IpPrefixList ipPrefixList : ipPrefixLists) {
			UcmdbServiceProvider.getInstance().getIpPrefixListService().delete(ipPrefixList);
		}
		for (RouteMap routeMap : routeMaps) {
			UcmdbServiceProvider.getInstance().getRouteMapService().delete(routeMap);
		}

	}

	private void deleteNodeConfiguration(String nodeId, String versionId) throws UcmdbException {
		// To be completed later
	}

	public void deleteRelatedTrLinkToNodeWithConfiguration(InvNode node, String versionId) throws UcmdbException {
		List<NodeInterface> nodeInterfaceBeans = null;
		try {
			nodeInterfaceBeans = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.findByVersionIdAndId(versionId, node.getId());
		} catch (Exception e) {
			getLogger().info("errror!!", e);
		}
		for (NodeInterface nodeInterface : nodeInterfaceBeans) {
			if (nodeInterface.hasConnection()) {
				for (String linkId : nodeInterface.getTrlinkIds()) {
					TransmissionLink transmissionLinkBean = getTrLink(versionId, linkId);
					if (transmissionLinkBean != null)
						UcmdbServiceProvider.getInstance().getTransmissionLinkService()
								.deleteTrLink(transmissionLinkBean.getID_NPT(), true, versionId);
				}
			}
		}

		deleteNodeConfiguration(node, versionId);
	}

	private void deleteNodeConfiguration(InvNode node, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().removeNodeWithConfiguration(versionId,
				node);
	}

	public void deleteTrLink(String trLinkId, boolean forceDelete, boolean swapTraffics, String versionId)
			throws UcmdbException {
		// To be completed later
	}

	public InvNode findByNodeIdAndNodeTypeAndVersionId(String nodeId, PossibleNodeType nodeType, String versionId) {
		switch (nodeType) {
		case BTS:
			return UcmdbServiceProvider.getInstance().getInvBtsService().findByVersionIdAndElementId(versionId, nodeId);
		case BSC:
			return UcmdbServiceProvider.getInstance().getInvBscService().findByVersionIdAndElementId(versionId, nodeId);
		case RanBs:
			return UcmdbServiceProvider.getInstance().getInvRanBsNodeService().findByVersionIdAndElementId(versionId, nodeId);
		case SRanController:
			return UcmdbServiceProvider.getInstance().getInvSRanControllerService().findByVersionIdAndElementId(versionId, nodeId);
		case Router:
			return UcmdbServiceProvider.getInstance().getInvRouterService().findByVersionIdAndElementId(versionId,
					nodeId);
		case IDU:
			return UcmdbServiceProvider.getInstance().getInvIduService().findByVersionIdAndElementId(versionId, nodeId);
		case ADM:
			return UcmdbServiceProvider.getInstance().getInvAdmService().findByVersionIdAndElementId(versionId, nodeId);
		case WDM:
			return UcmdbServiceProvider.getInstance().getInvWdmService().findByVersionIdAndElementId(versionId, nodeId);
		case EthernetSwitch:
			return UcmdbServiceProvider.getInstance().getInvEthernetSwitchService()
					.findByVersionIdAndElementId(versionId, nodeId);
		case MGW:return UcmdbServiceProvider.getInstance().getInvMgwService().findByVersionIdAndElementId(versionId, nodeId);
		case COREELEMENT:
			return UcmdbServiceProvider.getInstance().getInvCoreElementService().findByVersionIdAndElementId(versionId,
					nodeId);
		case eNodeB:
			return UcmdbServiceProvider.getInstance().getInvENodeBService().findByVersionIdAndElementId(versionId,
					nodeId);
		case gNodeB:
			return
			 UcmdbServiceProvider.getInstance().getInvGNodeBService().findByVersionIdAndElementId(versionId,nodeId);
			case RNC:
				return UcmdbServiceProvider.getInstance().getInvRncService().findByVersionIdAndElementId(versionId,
						nodeId);
		case MME:
			return UcmdbServiceProvider.getInstance().getInvMmeService().findByVersionIdAndElementId(versionId, nodeId);
		case NodeB:
			return UcmdbServiceProvider.getInstance().getInvNodeBService().findByVersionIdAndElementId(versionId,
					nodeId);
		case MultiTechnologyAccess:
			return UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
					.findByVersionIdAndElementId(versionId, nodeId);
		case Optical_Splitter:
			return UcmdbServiceProvider.getInstance().getInvOpticalSplitterService()
					.findByVersionIdAndElementId(versionId, nodeId);
		case XDSL_BOX:
			return UcmdbServiceProvider.getInstance().getInvXDSLBoxService().findByVersionIdAndElementId(versionId,
					nodeId);
		case XDSL_SPLITTER:
			return UcmdbServiceProvider.getInstance().getInvXdslSplitterService().findByVersionIdAndElementId(versionId,
					nodeId);
		case ONT:
			return UcmdbServiceProvider.getInstance().getInvOntService().findByVersionIdAndElementId(versionId, nodeId);
		
		case CircuitTraffic:
			return UcmdbServiceProvider.getInstance().getInvCircuitTrafficService().findByVersionIdAndElementId(versionId, nodeId);
		default:
			return null;
		}
	}

	public InvNepObject findByInvNepObjectAndNodeTypeAndVersionId(String nodeId, PossibleNodeType nodeType, String versionId) {
		switch (nodeType) {
		
		case Board:
			return UcmdbServiceProvider.getInstance().getInvBoardService().findByObjectIdAndVersionId(versionId, nodeId);
		default:
			return null;
		}
	}
	
	
	public Node findNodeByNodeIdAndNodeTypeAndVersionId(String nodeId, PossibleNodeType nodeType, String versionId) {
		switch (nodeType) {
		case BTS:
			return UcmdbServiceProvider.getInstance().getBtsService().findByVersionIdAndElementId(versionId, nodeId);
		case BSC:
			return UcmdbServiceProvider.getInstance().getBscService().findByVersionIdAndElementId(versionId, nodeId);
		case RanBs:
			return UcmdbServiceProvider.getInstance().getRanBsNodeService().findByVersionIdAndElementId(versionId,
					nodeId);
		case SRanController:
			return UcmdbServiceProvider.getInstance().getSRanControllerService().findByVersionIdAndElementId(versionId,
					nodeId);
		case eNodeB:
			return UcmdbServiceProvider.getInstance().getENodeBService().findByVersionIdAndElementId(versionId, nodeId);
		case gNodeB:
			return UcmdbServiceProvider.getInstance().getGNodeBService().findByVersionIdAndElementId(versionId, nodeId);
		case RNC:
			return UcmdbServiceProvider.getInstance().getRncService().findByVersionIdAndElementId(versionId, nodeId);
		case COREELEMENT:
			return UcmdbServiceProvider.getInstance().getCoreElementService().findByVersionIdAndElementId(versionId,
					nodeId);
		case Router:
			return UcmdbServiceProvider.getInstance().getRouterService().findByVersionIdAndElementId(versionId,
					nodeId);
		case IDU:
			return UcmdbServiceProvider.getInstance().getIduService().findByVersionIdAndElementId(versionId, nodeId);
		case ADM:
			return UcmdbServiceProvider.getInstance().getAdmService().findByVersionIdAndElementId(versionId, nodeId);
		case WDM:
			return UcmdbServiceProvider.getInstance().getWdmService().findByVersionIdAndElementId(versionId, nodeId);
		case EthernetSwitch:
			return UcmdbServiceProvider.getInstance().getEthernetSwitchService()
					.findByVersionIdAndElementId(versionId, nodeId);
		case MGW:return UcmdbServiceProvider.getInstance().getMgwService().findByVersionIdAndElementId(versionId, nodeId);
		case MME:
			return UcmdbServiceProvider.getInstance().getMmeService().findByVersionIdAndElementId(versionId, nodeId);
		case NodeB:
			return UcmdbServiceProvider.getInstance().getNodeBService().findByVersionIdAndElementId(versionId,
					nodeId);
		case MultiTechnologyAccess:
			return UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
					.findByVersionIdAndElementId(versionId, nodeId);
		case Optical_Splitter:
			return UcmdbServiceProvider.getInstance().getOpticalSplitterService()
					.findByVersionIdAndElementId(versionId, nodeId);
		case XDSL_BOX:
			return UcmdbServiceProvider.getInstance().getXdslBoxService().findByVersionIdAndElementId(versionId,
					nodeId);
		case XDSL_SPLITTER:
			return UcmdbServiceProvider.getInstance().getXdslSplitterService().findByVersionIdAndElementId(versionId,
					nodeId);
		case ONT:
			return UcmdbServiceProvider.getInstance().getOntService().findByVersionIdAndElementId(versionId, nodeId);
		
		case CircuitTraffic:
			return UcmdbServiceProvider.getInstance().getCircuitTrafficService().findByVersionIdAndId(versionId, nodeId);
		default:
			return null;
		}
	}

	
	public InvNode findByVersionIdAndNodeId(String versionId, String nodeId) {
		List<NetworkElementService<? extends InvNode, String, ? extends NetworkElementRepository<? extends InvNode, String>>> services = Arrays
				.asList(UcmdbServiceProvider.getInstance().getInvBtsService(),
						UcmdbServiceProvider.getInstance().getInvRouterService(),
						UcmdbServiceProvider.getInstance().getInvIduService(),
						UcmdbServiceProvider.getInstance().getInvAdmService(),
						UcmdbServiceProvider.getInstance().getInvWdmService(),
						UcmdbServiceProvider.getInstance().getInvEthernetSwitchService(),
						UcmdbServiceProvider.getInstance().getInvMgwService(),
						UcmdbServiceProvider.getInstance().getInvMmeService(),
						UcmdbServiceProvider.getInstance().getInvNodeBService(),
						UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService(),
						UcmdbServiceProvider.getInstance().getInvOpticalSplitterService(),
						UcmdbServiceProvider.getInstance().getInvOntService(),
						UcmdbServiceProvider.getInstance().getInvXDSLBoxService(),
						UcmdbServiceProvider.getInstance().getInvXdslSplitterService(),
						UcmdbServiceProvider.getInstance().getInvGgsnService(),
						UcmdbServiceProvider.getInstance().getInvCoreElementService(),
						UcmdbServiceProvider.getInstance().getInvMssService(),
						UcmdbServiceProvider.getInstance().getInvRncService(),
						UcmdbServiceProvider.getInstance().getInvSgsnService(),
						UcmdbServiceProvider.getInstance().getInvSgwService(),
						UcmdbServiceProvider.getInstance().getInvSRanControllerService()
						);

		for (NetworkElementService<? extends InvNode, String, ? extends NetworkElementRepository<? extends InvNode, String>> service : services) {
			InvNode node = service.findByVersionIdAndElementId(versionId, nodeId);
			if (node != null)
				return node;
		}
		return null;
	}

	public Node<?> findNodeByVersionIdAndNodeId(String versionId, String nodeId) {
		List<NetworkElementService<? extends Node, String, ? extends NetworkElementRepository<? extends Node, String>>> services = Arrays
				.asList(UcmdbServiceProvider.getInstance().getBtsService(),
						UcmdbServiceProvider.getInstance().getRouterService(),
						UcmdbServiceProvider.getInstance().getIduService(),
						UcmdbServiceProvider.getInstance().getAdmService(),
						UcmdbServiceProvider.getInstance().getWdmService(),
						UcmdbServiceProvider.getInstance().getEthernetSwitchService(),
						UcmdbServiceProvider.getInstance().getMgwService(),
						UcmdbServiceProvider.getInstance().getMmeService(),
						UcmdbServiceProvider.getInstance().getNodeBService(),
						UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService(),
						UcmdbServiceProvider.getInstance().getOpticalSplitterService(),
						UcmdbServiceProvider.getInstance().getOntService(),
						UcmdbServiceProvider.getInstance().getXdslBoxService(),
						UcmdbServiceProvider.getInstance().getXdslSplitterService(),
						UcmdbServiceProvider.getInstance().getMiscTrafficService(),
						UcmdbServiceProvider.getInstance().getGgsnService(),
						UcmdbServiceProvider.getInstance().getCoreElementService(),
						UcmdbServiceProvider.getInstance().getMssService(),
						UcmdbServiceProvider.getInstance().getRncService(),
						UcmdbServiceProvider.getInstance().getSgsnService(),
						UcmdbServiceProvider.getInstance().getSgwService(),
						UcmdbServiceProvider.getInstance().getSRanControllerService()
						);

		for (NetworkElementService<? extends Node, String, ? extends NetworkElementRepository<? extends Node, String>> service : services) {
			Node node = service.findByVersionIdAndElementId(versionId, nodeId);
			if (node != null)
				return node;
		}
		return null;
	}

	public NodeType findNodeType(String typeId, PossibleNodeType nodeType) {
		switch (nodeType) {
		case BTS:
			return UcmdbServiceProvider.getInstance().getBtsTypeService().loadById(typeId);

		default:
			return null;
		}
	}

	public Collection<Adm> getAdms(String versionId) {
		return sortNodeTypeBeanByName(
				getServicesProvider().getAdmService().findAnyMatching(QAdm.adm.versionId.eq(versionId)));
	}

	public Collection<AtmSwitch> getAtmSwitches(String versionId) {
		return Lists.newArrayList(getServicesProvider().getAtmSwitchServcie()
				.findAnyMatching(QAtmSwitch.atmSwitch.versionId.eq(versionId)));
	}

	public Collection<Wdm> getWdms(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getWdmService().findAnyMatching(QWdm.wdm.versionId.eq(versionId)));
	}

	public Collection<ONT> getOnts(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getOntService().findAnyMatching(QONT.oNT.versionId.eq(versionId)));
	}

	public Collection<XDSLBox> getXdslBoxs(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getXdslBoxService().findAnyMatching(QXDSLBox.xDSLBox.versionId.eq(versionId)));
	}

	public Collection<XDSLSplitter> getXdslSplitters(String versionId) {
		return Lists.newArrayList(getServicesProvider().getXdslSplitterService()
				.findAnyMatching(QXDSLSplitter.xDSLSplitter.versionId.eq(versionId)));
	}

	public Collection<OpticalSplitter> getOpticalSplitters(String versionId) {
		return Lists.newArrayList(getServicesProvider().getOpticalSplitterService()
				.findAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(versionId)));
	}

	public Collection<MultiTechnologyAccess> getMultiTechnologyAccesses(String versionId) {
		return Lists.newArrayList(getServicesProvider().getMultiTechnologyAccessService()
				.findAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(versionId)));
	}

	public Collection<Battery> getBatteries(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getBatteryService().findAnyMatching(QBattery.battery.versionId.eq(versionId)));
	}

	public Collection<Bsc> getBscs(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getBscService().findAnyMatching(QBsc.bsc.versionId.eq(versionId)));
	}

	public Bts getBts(String versionId, String btsId) {
		return UcmdbServiceProvider.getInstance().getBtsService().findByVersionIdAndElementId(versionId, btsId);
	}

	public Collection<Bts> getBtss(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getBtsService().findAnyMatching(QBts.bts.versionId.eq(versionId)));
	}

	public Collection<ENodeB> getENodeBs(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getENodeBService().findAnyMatching(QENodeB.eNodeB.versionId.eq(versionId)));
	}

	public Collection<NodeB> getNodeBs(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getNodeBService().findAnyMatching(QNodeB.nodeB.versionId.eq(versionId)));
	}

	public Collection<GsmCell> getGsmCells() {
		return Lists.newArrayList(getServicesProvider().getGsmCellService().findAnyMatching());
	}

	public Collection<ThreeGCell> getThreegCells() {
		return Lists.newArrayList(getServicesProvider().getThreeGCellService().findAnyMatching());
	}
	public Collection<GsmDfd> getDfds(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getGsmDfdService().findAnyMatching(QGsmDfd.gsmDfd.versionId.eq(versionId)));
	}

	public Collection<Dxx> getDxxs(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getDxxService().findAnyMatching(QDxx.dxx.versionId.eq(versionId)));
	}
	
	public Collection<Pgw> getPgws(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getPgwService().findAnyMatching(QPgw.pgw.versionId.eq(versionId)));
	}

	
	public Collection<RanBsNode> getRanBss(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getRanBsNodeService().findAnyMatching(QRanBsNode.ranBsNode.versionId.eq(versionId)));
	}

	public Collection<Circuit> getCircuits(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getCircuitService().findAnyMatching(QCircuit.circuit.versionId.eq(versionId)));
	}

	public Collection<CircuitTrafficDestination> getCircuitTrafficDestinations(String versionId) {
		return Lists.newArrayList(getServicesProvider().getCircuitTrafficDestinationService()
				.findAnyMatching(QCircuitTrafficDestination.circuitTrafficDestination.versionId.eq(versionId)));
	}

	public Collection<EthernetSwitch> getEthernetSwitches(String versionId) {
		return Lists.newArrayList(getServicesProvider().getEthernetSwitchService()
				.findAnyMatching(QEthernetSwitch.ethernetSwitch.versionId.eq(versionId)));
	}

	public Collection<Generator> getGenerators(String versionId) {
		return Lists.newArrayList(getServicesProvider().getGeneratorService()
				.findAnyMatching(QGenerator.generator.versionId.eq(versionId)));
	}

	public HashMap<String, Ring> getGroupedRingsByKey(String versionId) {
		HashMap<String, Ring> groupedRingsByKey = new HashMap<String, Ring>();

		Collection<Ring> ringBeans = getRings(versionId);
		Iterator<Ring> RingsIterator = ringBeans.iterator();
		while (RingsIterator.hasNext()) {
			List<String> trLinksObjkectIds = new ArrayList<String>();
			String ringKey = "";

			Ring aRing = RingsIterator.next();

			TreeMap<String, TransmissionLink> ringsTrkinkMap = getRingTrLinks(versionId, aRing.getID_NPT());
			for (TransmissionLink aTrLink : ringsTrkinkMap.values()) {
				if (aTrLink.getObjectId() != null)
					trLinksObjkectIds.add(aTrLink.getObjectId());
			}

			Collections.sort(trLinksObjkectIds);
			for (String trLinksObjkectId : trLinksObjkectIds) {
				ringKey += trLinksObjkectId + "_";
			}

			if (ringKey.length() > 0) {
				groupedRingsByKey.put(ringKey, aRing);
			}

		}
		return groupedRingsByKey;
	}

	public Collection<Idu> getIdus(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getIduService().findAnyMatching(QIdu.idu.versionId.eq(versionId)));
	}

	public IPData getIpData(String versionId, String ipdataId) {
		return UcmdbServiceProvider.getInstance().getIpDataService().loadById(ipdataId);
	}

	public IPDataV6 getIpDataV6(String versionId, String ipdataIdV6) {
		return UcmdbServiceProvider.getInstance().getIpDataV6Service().loadById(ipdataIdV6);
	}

	public Collection<Mgw> getMgws(String versionId) {
		return Lists
				.newArrayList(getServicesProvider().getMgwService().findAnyMatching(QMgw.mgw.versionId.eq(versionId)));
	}

	public Msc getMsc(String versionId, String mscId) {
		return UcmdbServiceProvider.getInstance().getMscService().findByVersionIdAndElementId(versionId, mscId);
	}

	public Collection<Msc> getMscs(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getMscService().findAnyMatching(QMsc.msc.versionId.eq(versionId)));
	}

	public Collection<Mss> getMsss(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getMssService().findAnyMatching(QMss.mss.versionId.eq(versionId)));
	}

	public NodeInterfaceBean getNodeInterfaceBean(String versionId, String id) {
		NodeInterfaceBean port = null;
		NodeBoard board = null;

		if (!id.contains("-")) {

			NodeInterface nodeInterface = null;

			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService().findByVersionIdAndId(versionId, id)
					.size() > 0)
				nodeInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.findByVersionIdAndId(versionId, id).get(0);
			InvNode node = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findInvNodeByNodeInterfaceId(versionId, id);

			if (nodeInterface != null)
				board = UcmdbServiceProvider.getInstance().getNodeBoardService().findByVersionIdAndElementId(versionId,
						nodeInterface.getNodeBoardId());
			return new NodeInterfaceBean(new BoardBean(node, board), nodeInterface);
		} else {
			String[] ids;
			ids = id.split("-");
			InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.loadById(ids[0]);
			port = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getAllInterfacesMap(
					networkElement.getId(), networkElement.getNodeType(), networkElement.getVersionId()).get(ids[1]);

		}

		return port;

	}

	public Ospf getOspfByNepInterfaceId(String versionId, String nodeId) {
		return UcmdbServiceProvider.getInstance().getOspfService().findByNepInterfaceId(nodeId, versionId);
	}

	public ProcessingBoardMappingSet getProcessingBoardMappingSet(String modelName) {
		ProcessingBoardMappingSet procBoardMappingSet = null;
		if (modelName != null) {
			Iterable<ProcessingBoardMapping> iter = UcmdbServiceProvider.getInstance()
					.getProcessingBoardMappingService().findByModelName(modelName);
			if (iter != null && iter.iterator().hasNext()) {
				procBoardMappingSet = new ProcessingBoardMappingSet(modelName, new HashSet<ProcessingBoardMapping>());
				procBoardMappingSet.addAll(IterableUtil.toList(iter));
			}
		}
		return procBoardMappingSet;
	}

	public Ring getRing(String versionId, String ringId) {
		return getServicesProvider().getRingService().loadById(ringId);
	}

	public Collection<Ring> getRings(String versionId) {
		return Lists.newArrayList(
				getServicesProvider().getRingService().findAnyMatching(QRing.ring.versionId.eq(versionId)));
	}

	public TreeMap<String, TransmissionLink> getRingTrLinks(String versionId, String ringId) {

		Ring ring = getRing(versionId, ringId);

		TreeMap<String, TransmissionLink> trLinksTmap = new TreeMap<String, TransmissionLink>();
		try {

			String[] l1linkIds = { "" };

			if (ring.getLinksIDs() != null)
				l1linkIds = ring.getLinksIDs().split(":");

			for (int i = 0; i < l1linkIds.length; i++) {
				TransmissionLink aTrLink = getTrLink(versionId, l1linkIds[i]);
				if (aTrLink != null) {
					trLinksTmap.put(aTrLink.getLinkId(), aTrLink);
				}
			}
		} catch (Exception e) {
			getLogger().error("", e);
		}
		return trLinksTmap;
	}

	public List<RouteMap> getRouteMapByNodeId(String versionId, String id) {
		List<RouteMap> lst = UcmdbServiceProvider.getInstance().getRouteMapService().findByVersionIdAndNodeId(versionId,
				id);
		return lst;
	}

	public Collection<Router> getRouters(String versionId) {

		return Lists.newArrayList(
				getServicesProvider().getRouterService().findAnyMatching(QRouter.router.versionId.eq(versionId)));
	}

	public Collection<Router> getRoutersByCategory(RouterTypeCategory routerTypeCategory, String versionId) {
		if (versionId == null || routerTypeCategory == null)
			return new ArrayList<>();
		return UcmdbServiceProvider.getInstance().getRouterService().getRoutersByCategory(versionId,
				routerTypeCategory);
	}

	private UcmdbServiceProvider getServicesProvider() {

		return UcmdbServiceProvider.getInstance();
	}

	public Site getSite(String versionId, String siteId) {
		if (siteId == null)
			return null;
		return UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
	}

	public Collection<Site> getSites(String versionId) {

		return getServicesProvider().getSiteService().findAnyMatching(QSite.site.versionId.eq(versionId));
	}

	public List<NetworkElementConnection> getNetworkElementConnections(String versionId, String sourceElement) {

		return getServicesProvider().getNetworkElementConnectionService().findAnyMatching(
				QNetworkElementConnection.networkElementConnection.versionId.eq(versionId),
				QNetworkElementConnection.networkElementConnection.sourceElement.eq(sourceElement));
	}

	public Collection<Site> getSites(String versionId, Set<String> siteObjectIds) {
		return getServicesProvider().getSiteService().findByVersionIdAndObjectIdIn(versionId, siteObjectIds);
	}

	public Collection<Site> getSitesByNames(String versionId, Set<String> siteNames) {
		return getServicesProvider().getSiteService().findByVersionIdAndNameIn(versionId, siteNames);
	}

	public Collection<SmartExtension> getSmartExtensions(String versionId) {
		return Lists.newArrayList(getServicesProvider().getSmartExtensionService()
				.findAnyMatching(QSmartExtension.smartExtension.versionId.eq(versionId)));
	}

	public TransmissionLink getTrLink(String versionId, String trLinkId) {
		return getServicesProvider().getTransmissionLinkService().loadById(trLinkId);
	}

	public boolean isNetworkNode(PossibleNodeType possibleNodeType) {
		return PossibleNodeType.ATMSwitch.equals(possibleNodeType) || PossibleNodeType.ADM.equals(possibleNodeType)
				|| PossibleNodeType.BSC.equals(possibleNodeType) || PossibleNodeType.BTS.equals(possibleNodeType)
				|| PossibleNodeType.CircuitTraffic.equals(possibleNodeType)
				|| PossibleNodeType.COREELEMENT.equals(possibleNodeType)
				|| PossibleNodeType.HSS.equals(possibleNodeType) || PossibleNodeType.IPCLK.equals(possibleNodeType)
				|| PossibleNodeType.MFS.equals(possibleNodeType) || PossibleNodeType.MME.equals(possibleNodeType)
				|| PossibleNodeType.MSS.equals(possibleNodeType) || PossibleNodeType.NodeB.equals(possibleNodeType)
				|| PossibleNodeType.PassiveCatalog.equals(possibleNodeType)
				|| PossibleNodeType.RanBs.equals(possibleNodeType)
				|| PossibleNodeType.SRanController.equals(possibleNodeType)
				|| PossibleNodeType.RNC.equals(possibleNodeType) || PossibleNodeType.eNodeB.equals(possibleNodeType)
				|| PossibleNodeType.Router.equals(possibleNodeType) || PossibleNodeType.SGSN.equals(possibleNodeType)
				|| PossibleNodeType.SGW.equals(possibleNodeType) || PossibleNodeType.trlink.equals(possibleNodeType)
				|| PossibleNodeType.TRAU.equals(possibleNodeType) || PossibleNodeType.GGSN.equals(possibleNodeType)
				|| PossibleNodeType.HLR.equals(possibleNodeType) || PossibleNodeType.PGW.equals(possibleNodeType)
				|| PossibleNodeType.MSC.equals(possibleNodeType) || PossibleNodeType.MGW.equals(possibleNodeType)
				|| PossibleNodeType.Trau_Board.equals(possibleNodeType)
				|| PossibleNodeType.MultiTechnologyAccess.equals(possibleNodeType)
				|| PossibleNodeType.MDU.equals(possibleNodeType) || PossibleNodeType.WDM.equals(possibleNodeType)
				|| PossibleNodeType.ONT.equals(possibleNodeType)
				|| PossibleNodeType.Optical_Splitter.equals(possibleNodeType)
				|| PossibleNodeType.COPPER_DISTRIBUTION_FRAME.equals(possibleNodeType)
				|| PossibleNodeType.Zone.equals(possibleNodeType)
				|| PossibleNodeType.FIBER_DISTRIBUTION_FRAME.equals(possibleNodeType)
				|| PossibleNodeType.ODF.equals(possibleNodeType) || PossibleNodeType.XDSL_BOX.equals(possibleNodeType)
				|| PossibleNodeType.XDSL_SPLITTER.equals(possibleNodeType)
				|| PossibleNodeType.DXX.equals(possibleNodeType) || PossibleNodeType.IDU.equals(possibleNodeType)
				|| PossibleNodeType.EthernetSwitch.equals(possibleNodeType)
				|| PossibleNodeType.internal_link.equals(possibleNodeType)
				|| PossibleNodeType.SmartExtension.equals(possibleNodeType)
				|| PossibleNodeType.gNodeB.equals(possibleNodeType);
	}

	public NepObject loadNepObject(PossibleNodeType possibleNodeType, String objectId, String versionId) {
		switch (possibleNodeType) {
		case Site:
			return UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(objectId,
					versionId);
		case ADM:
			return UcmdbServiceProvider.getInstance().getInvAdmService().findByObjectIdAndVersionId(objectId,
					versionId);
		case ATMSwitch:
			return UcmdbServiceProvider.getInstance().getInvAtmSwitchService().findByObjectIdAndVersionId(objectId,
					versionId);
		case BSC:
		case Role2GController:
			return UcmdbServiceProvider.getInstance().getInvBscService().findByObjectIdAndVersionId(objectId,
					versionId);
		case BTS:
			return UcmdbServiceProvider.getInstance().getInvBtsService().findByObjectIdAndVersionId(objectId,
					versionId);
		case CircuitTraffic:
			return UcmdbServiceProvider.getInstance().getInvCircuitTrafficService().findByObjectIdAndVersionId(objectId,
					versionId);
		case COREELEMENT:
			return UcmdbServiceProvider.getInstance().getInvCoreElementService().findByObjectIdAndVersionId(objectId,
					versionId);
		case HSS:
			return UcmdbServiceProvider.getInstance().getInvHssService().findByObjectIdAndVersionId(objectId,
					versionId);
		case IPCLK:
			return UcmdbServiceProvider.getInstance().getInvIpclkService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MFS:
			return UcmdbServiceProvider.getInstance().getInvMfsService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MME:
			return UcmdbServiceProvider.getInstance().getInvMmeService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MSS:
			return UcmdbServiceProvider.getInstance().getInvMssService().findByObjectIdAndVersionId(objectId,
					versionId);
		case NodeB:
			return UcmdbServiceProvider.getInstance().getInvNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case PassiveCatalog:
			return UcmdbServiceProvider.getInstance().getInvPassiveElementService().findCatalogByName(objectId);
		case RanBs:
			return UcmdbServiceProvider.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(objectId,
					versionId);
		case SRanController:
			return UcmdbServiceProvider.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(objectId,
					versionId);
		case RNC:
		case Role3GController:
			return UcmdbServiceProvider.getInstance().getInvRncService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Router:
			return UcmdbServiceProvider.getInstance().getInvRouterService().findByObjectIdAndVersionId(objectId,
					versionId);
		case SGSN:
			return UcmdbServiceProvider.getInstance().getSgsnService().findByObjectIdAndVersionId(objectId, versionId);
		case GGSN:
			return UcmdbServiceProvider.getInstance().getInvGgsnService().findByObjectIdAndVersionId(objectId,
					versionId);
		case SGW:
			return UcmdbServiceProvider.getInstance().getInvSgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		case trlink:
		case internal_link:
			return UcmdbServiceProvider.getInstance().getInvTransmissionLinkService()
					.findByObjectIdAndVersionId(objectId, versionId);
		case TRAU:
			return UcmdbServiceProvider.getInstance().getInvTrauService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Trau_Board:
			return UcmdbServiceProvider.getInstance().getInvTrauBoardService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MSC:
			return UcmdbServiceProvider.getInstance().getInvMscService().findByObjectIdAndVersionId(objectId,
					versionId);
		case HLR:
			return UcmdbServiceProvider.getInstance().getInvHlrService().findByObjectIdAndVersionId(objectId,
					versionId);
		case PGW:
			return UcmdbServiceProvider.getInstance().getInvPgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MGW:
			return UcmdbServiceProvider.getInstance().getInvMgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MultiTechnologyAccess:
			return UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
					.findByObjectIdAndVersionId(objectId, versionId);
		case MDU:
			return UcmdbServiceProvider.getInstance().getInvMduService().findByObjectIdAndVersionId(objectId,
					versionId);
		case WDM:
			return UcmdbServiceProvider.getInstance().getInvWdmService().findByObjectIdAndVersionId(objectId,
					versionId);
		case ONT:
			return UcmdbServiceProvider.getInstance().getInvOntService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Optical_Splitter:
			return UcmdbServiceProvider.getInstance().getInvOpticalSplitterService()
					.findByObjectIdAndVersionId(objectId, versionId);
		case COPPER_DISTRIBUTION_FRAME:
		case MDF:
			return UcmdbServiceProvider.getInstance().getInvCopperDistributionFrameService()
					.findByObjectIdAndVersionId(objectId, versionId);
		case ODF:
		case FIBER_DISTRIBUTION_FRAME:
			return UcmdbServiceProvider.getInstance().getInvOdfService().findByObjectIdAndVersionId(objectId,
					versionId);
		case XDSL_BOX:
			return UcmdbServiceProvider.getInstance().getInvXDSLBoxService().findByObjectIdAndVersionId(objectId,
					versionId);
		case XDSL_SPLITTER:
			return UcmdbServiceProvider.getInstance().getInvXdslSplitterService().findByObjectIdAndVersionId(objectId,
					versionId);
		case DXX:
			return UcmdbServiceProvider.getInstance().getInvDxxService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Zone:
			return UcmdbServiceProvider.getInstance().getInvZoneService().findByName(objectId);
		case IDU:
			return UcmdbServiceProvider.getInstance().getInvIduService().findByObjectIdAndVersionId(objectId,
					versionId);
		case EthernetSwitch:
			return UcmdbServiceProvider.getInstance().getInvEthernetSwitchService().findByObjectIdAndVersionId(objectId,
					versionId);
		case SmartExtension:
			return UcmdbServiceProvider.getInstance().getInvSmartExtensionService().findByObjectIdAndVersionId(objectId,
					versionId);
		case gNodeB:
			return UcmdbServiceProvider.getInstance().getInvGNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case eNodeB:
			return UcmdbServiceProvider.getInstance().getInvENodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case GSM_LAC:
			return UcmdbServiceProvider.getInstance().getInvLocationAreaService()
					.findThreeGByObjectIdAndVersionId(objectId, versionId);
		case GSM_RAC:
			return UcmdbServiceProvider.getInstance().getInvRoutingAreaService()
					.findThreeGByObjectIdAndVersionId(objectId, versionId);
		case TAC:
			return UcmdbServiceProvider.getInstance().getInvTrackingAreaService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Role2G:
			return UcmdbServiceProvider.getInstance().getInvBtsService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Role3G:
			return UcmdbServiceProvider.getInstance().getInvNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Role5G:
			return UcmdbServiceProvider.getInstance().getInvGNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Role4G:
			return UcmdbServiceProvider.getInstance().getInvENodeBService().findByObjectIdAndVersionId(objectId,
					versionId);

		default:
			return null;
		}
	}

	public InvNode getTelecomNode(String nodeId, PossibleNodeType nodeType, String versionId) {
		return findByNodeIdAndNodeTypeAndVersionId(nodeId, nodeType, versionId);

	}

	public boolean checkIfBDInterfaceIsUsed(String versionId, String bdInterfaceId, String nodeId,
			PossibleNodeType nodeType) {
		if (nodeId == null || bdInterfaceId == null || bdInterfaceId.trim().isEmpty())
			return false;

		InvNode node = getTelecomNode(nodeId, nodeType, versionId);

		if (node == null)
			return false;
		System.out.println();

		List<NodeInterface> nodeInterfaceBeans = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.findByVersionIdAndId(versionId, node.getId());
		List<ServiceInstanceInterface> serviceInstanceInterfaces = UcmdbServiceProvider.getInstance()
				.getServiceInstanceInterfaceService().findByNodeInterfaceId(nodeId);
		for (NodeInterface nodeInterface : nodeInterfaceBeans) {

			if (nodeInterface != null) {
				for (ServiceInstanceInterface serviceIns : serviceInstanceInterfaces) {
					if (serviceIns.getBridgeDomain() != null && serviceIns.getBridgeDomain().equals(bdInterfaceId))
						return true;
				}
			}

		}

		return false;
	}

	private <T extends TelecomNodeBean> List<T> sortNodeTypeBeanByName(Iterable<T> nodebean) {
		List<T> list = Lists.newArrayList(nodebean);
		Collections.sort(list, new SortedNodeTypeBean<T>());
		return list;
	}

	public RadioAntenna getRadioAntenna(String versionId, String radioAntennaId) {
		return UcmdbServiceProvider.getInstance().getRadioAntennaService().loadById(radioAntennaId);
	}

	public void _considerDecomission(String username, String versionId, String nodeId, NepObject object) {

		// to be complete

		// addDecomissionedItem(username, item);
	}

	private void addDecomissionedItem(String username, DecomissionedItemService item) {
		// to be complete

	}

	public ThreeGLocationArea getThreegLacBean(String versionId, String lacID) {
		return UcmdbServiceProvider.getInstance().getThreeGLocationAreaService().loadById(lacID);
	}

	public List<OspfRoutingProtocol> getOspfRoutingByNodeId(String versionId, String nodeId) {
		return UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService().findByRouterIdAndVersionId(versionId,
				nodeId);
	}

	public NodeB getNodeB(String versionId, String nodeBId) {
		return UcmdbServiceProvider.getInstance().getNodeBService().findByVersionIdAndElementId(versionId, nodeBId);
	}

	public ThreeGRoutingArea getThreegRac(String versionId, String racID) {
		return UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService().loadById(racID);
	}

	public Map<String, NetworkElementConnection> getNetworkElementConnectionsBySourceId(String versionId,
			String sourceId) {
		if (sourceId == null)
			return new HashMap<>();
		List<NetworkElementConnection> networkElements = getNetworkElementConnections(versionId, sourceId);
		return networkElements.stream().collect(Collectors.toMap(NetworkElementConnection::getId, Function.identity()));
	}

	public Adm getAdm(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getAdmService().findByVersionIdAndElementId(versionId, id);
	}

	public Collection<? extends RoutingTableRecord> getValidRoutingTableRecordsByNodeId(String versionId,
			String nodeId) {

		return UcmdbServiceProvider.getInstance().getRoutingTableRecordService().findByVersionidAndNodeId(versionId,
				nodeId);
	}

	public GlobalStaticRoutingProtocol getGlobalStaticRoutingProtocolByNodeId(String versionId, String nodeId) {

		return UcmdbServiceProvider.getInstance().getGlobalStaticRoutingProtocolService()
				.findByNodeIdAndVersionId(nodeId, versionId);
	}

	public Collection<IsisRoutingProtocol> getIsisProtocolByNodeId(String versionId, String nodeId) {
		return UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService()
				.findAnyMatching(QIsisRoutingProtocol.isisRoutingProtocol.nodeId.eq(nodeId)
						.and(QIsisRoutingProtocol.isisRoutingProtocol.versionId.eq(versionId)));
	}

	public Collection<LogicalCircuit> getLogicalCircuitsPassingByNodeId(String versionId, String nodeId) {

		return UcmdbServiceProvider.getInstance().getLogicalCircuitService()
				.getLogicalCircuitsPassingByNodeId(versionId, nodeId);
	}

	public void deleteAffectedTrafficByPWChange(String versionId, List<? extends MultiplexingNode> multiplexingNodes) {
		// TODO Auto-generated method stub

	}

	public void removeBscsAndRncsAndPcuCards(String sgsnId, String versionId) {
		UcmdbServiceProvider.getInstance().getBscService().removeSgsnsForBsc(sgsnId, versionId);
		UcmdbServiceProvider.getInstance().getRncService().removeSgsnsForRnc(sgsnId, versionId);
		UcmdbServiceProvider.getInstance().getPcuCardService().removeSgsnsForPcuCard(sgsnId);
	}

	public IElementWithAdditionalInfo findIElementWithAdditionalInfo(ElementType elementType, String id) {
		switch (elementType) {
		case Site:
			return UcmdbServiceProvider.getInstance().getSiteService().loadById(id);
		case WDM:
			return UcmdbServiceProvider.getInstance().getWdmService().loadById(id);
		case BTS:
			return UcmdbServiceProvider.getInstance().getBtsService().loadById(id);
		case BSC:
			return UcmdbServiceProvider.getInstance().getBscService().loadById(id);
		case NodeB:
			return UcmdbServiceProvider.getInstance().getNodeBService().loadById(id);
		case eNodeB:
			return UcmdbServiceProvider.getInstance().getENodeBService().loadById(id);
		case RNC:
			return UcmdbServiceProvider.getInstance().getRncService().loadById(id);
		case TrLink:
			return UcmdbServiceProvider.getInstance().getTransmissionLinkService().loadById(id);
		case IDU:
			return UcmdbServiceProvider.getInstance().getIduService().loadById(id);
		case ADM:
			return UcmdbServiceProvider.getInstance().getAdmService().loadById(id);
		case AtmSwitch:
			return UcmdbServiceProvider.getInstance().getAtmSwitchServcie().loadById(id);
		case SmartExtension:
			return UcmdbServiceProvider.getInstance().getSmartExtensionService().loadById(id);
		case EthernetSwitch:
			return UcmdbServiceProvider.getInstance().getEthernetSwitchService().loadById(id);
		case Router:
			return UcmdbServiceProvider.getInstance().getRouterService().loadById(id);
		case MSC:
			return UcmdbServiceProvider.getInstance().getMscService().loadById(id);
		case MGW:
			return UcmdbServiceProvider.getInstance().getMgwService().loadById(id);
		case MSS:
			return UcmdbServiceProvider.getInstance().getMssService().loadById(id);
		case SGSN:
			return UcmdbServiceProvider.getInstance().getSgsnService().loadById(id);
		case GGSN:
			return UcmdbServiceProvider.getInstance().getGgsnService().loadById(id);
		case Circuit_Traffic:
			return UcmdbServiceProvider.getInstance().getLogicalCircuitService().loadById(id);
		case SRanBS:
			return UcmdbServiceProvider.getInstance().getRanBsNodeService().loadById(id);
		// case Battery:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getBatteryService().loadById(id);
		// case Generator:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getGeneratorService().loadById(id);
		case MDU:
			return UcmdbServiceProvider.getInstance().getMduService().loadById(id);
		case MDF:
			return UcmdbServiceProvider.getInstance().getMdfService().loadById(id);
		case ONT:
			return UcmdbServiceProvider.getInstance().getOntService().loadById(id);
		case Optical_Splitter:
			return UcmdbServiceProvider.getInstance().getOpticalSplitterService().loadById(id);
		case MultiTechnologyAccess:
			return UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService().loadById(id);
		case MASK:
			return UcmdbServiceProvider.getInstance().getMaskService().loadById(id);
		case MME:
			return UcmdbServiceProvider.getInstance().getMmeService().loadById(id);
		case SGW:
			return UcmdbServiceProvider.getInstance().getSGWService().loadById(id);
		case SRAN_Controllor:
			return UcmdbServiceProvider.getInstance().getSRanControllerService().loadById(id);
		case CoreElement:
			return UcmdbServiceProvider.getInstance().getCoreElementService().loadById(id);
		case Splitter:
			return UcmdbServiceProvider.getInstance().getSplitterService().loadById(id);
		case Combiner:
			return UcmdbServiceProvider.getInstance().getCombinerService().loadById(id);
		case TMA:
			return UcmdbServiceProvider.getInstance().getTmaService().loadById(id);
		case TMB:
			return UcmdbServiceProvider.getInstance().getTmbService().loadById(id);
		case Jumper:
			return UcmdbServiceProvider.getInstance().getJumperService().loadById(id);
		case Feeder:
			return UcmdbServiceProvider.getInstance().getFeederService().loadById(id);
		case CopperDistributionFrame:
			return UcmdbServiceProvider.getInstance().getMdfService().loadById(id);
		case FiberDistributionFrame:
			return UcmdbServiceProvider.getInstance().getOdfService().loadById(id);
		case Repeater:
			return UcmdbServiceProvider.getInstance().getRepeaterService().loadById(id);
		case RadioAntenna:
			return UcmdbServiceProvider.getInstance().getRadioAntennaService().loadById(id);
		case AntennaArm:
			return UcmdbServiceProvider.getInstance().getAntennaArmService().loadById(id);
		case AntennaSupport:
			return UcmdbServiceProvider.getInstance().getAntennaSupportService().loadById(id);
		case TRX:
			return UcmdbServiceProvider.getInstance().getTrxService().loadById(id);
		case ThreeGCarrier:
			return UcmdbServiceProvider.getInstance().getThreeGCarrierService().loadById(id);
		 case UMTSCell:
		 return UcmdbServiceProvider.getInstance().getThreeGCellService().loadById(id);
		case GSMCell:
			return UcmdbServiceProvider.getInstance().getGsmCellService().loadById(id);
		case LTECell:
			return UcmdbServiceProvider.getInstance().getLteCellService().loadById(id);
		case Cgp:
			return UcmdbServiceProvider.getInstance().getCgpService().loadById(id);
		case Ipclk:
			return UcmdbServiceProvider.getInstance().getIpclkService().loadById(id);
		case HLR:
			return UcmdbServiceProvider.getInstance().getHlrService().loadById(id);
		case MFS:
			return UcmdbServiceProvider.getInstance().getMfsService().loadById(id);
		case PcuCard:
			return UcmdbServiceProvider.getInstance().getPcuCardService().loadById(id);
		case TrauBoard:
			return UcmdbServiceProvider.getInstance().getTrauBoardService().loadById(id);
		case CELL:
			return UcmdbServiceProvider.getInstance().getCellService().loadById(id);
		case AntennaSideArm:
			return UcmdbServiceProvider.getInstance().getAntennaSideArmService().loadById(id);
		// case MWAntenna:
		// return UcmdbServiceProvider.getInstance().getMwAntennaService().loadById(id);
		case Trau:
			return UcmdbServiceProvider.getInstance().getTrauService().loadById(id);
		case Dxx:
			return UcmdbServiceProvider.getInstance().getDxxService().loadById(id);
		case GsmDfd:
			return UcmdbServiceProvider.getInstance().getGsmDfdService().loadById(id);
		case Odf:
			return UcmdbServiceProvider.getInstance().getOdfService().loadById(id);
		case FoCable:
			return UcmdbServiceProvider.getInstance().getFoCableService().loadById(id);
		case CopperCable:
			return UcmdbServiceProvider.getInstance().getCopperCableService().loadById(id);
		case SpliceModule:
			return UcmdbServiceProvider.getInstance().getSpliceModuleService().loadById(id);
		// case AntennaOnSite:
		// return
		// UcmdbServiceProvider.getInstance().getAntennaOnSiteService().loadById(id);
		case Cabinet:
			return UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(id);
		case Shelf:
			return UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(id);
		case Board:
			return UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(id);
		// case Transceiver:
		// return
		// UcmdbServiceProvider.getInstance().getTransceiverService().loadById(id);
		case PassiveElement:
			return UcmdbServiceProvider.getInstance().getPassiveElementService().loadById(id);
		case PassiveCatalog:
			return UcmdbServiceProvider.getInstance().getPassiveCatalogService().loadById(id);
		case MiscTraffic:
			return UcmdbServiceProvider.getInstance().getMiscTrafficService().loadById(id);
		// case MiscTrafficDestination:
		// return
		// UcmdbServiceProvider.getInstance().getMiscTrafficDestinationService().loadById(id);
		case HSS:
			return UcmdbServiceProvider.getInstance().getHssService().loadById(id);
		case PGW:
			return UcmdbServiceProvider.getInstance().getPgwService().loadById(id);
		// case Tunnel:
		// return UcmdbServiceProvider.getInstance().getTunnelService().loadById(id);
		case Cloud:
			return UcmdbServiceProvider.getInstance().getCloudService().loadById(id);
		case Circuit:
			return UcmdbServiceProvider.getInstance().getCircuitService().loadById(id);
		// case BtsPiece:
		// return UcmdbServiceProvider.getInstance().getBtsPieceService().loadById(id);
		case XDSL_SPLITTER:
			return UcmdbServiceProvider.getInstance().getXdslSplitterService().loadById(id);
		case XDSL_BOX:
			return UcmdbServiceProvider.getInstance().getXdslBoxService().loadById(id);
		case ZONE:
			return UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(id);
		case COAX_CABLE:
			return UcmdbServiceProvider.getInstance().getCoaxCableService().loadById(id);
		case OSP_PATHWAY:
			return UcmdbServiceProvider.getInstance().getOspPathwayService().loadById(id);
		case NodeInterface:
			return UcmdbServiceProvider.getInstance().getNodeInterfaceService().loadById(id);
		case OpticalSplitter:
			return UcmdbServiceProvider.getInstance().getOpticalSplitterService().loadById(id);
		case LogicalInterface:
			return UcmdbServiceProvider.getInstance().getLogicalInterfaceService().loadById(id);
		// case Subscriber:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getSubscriberService().loadById(id);
		// case Autodeduced_RING:
		// return
		// UcmdbServiceProvider.getInstance().getAutodeducedRingService().loadById(id);
		case Configured_RING:
		 return (IElementWithAdditionalInfo)
		 UcmdbServiceProvider.getInstance().getConfiguredRingService().loadById(id);
		// case HqCeRelation:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getHqCeRelationService().loadById(id);
		// case Dot1QVlan:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getDot1QVlanService().loadById(id);
		// case Warehouse:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getWarehouseService().loadById(id);
		// case WarehouseAsset:
		// return
		// UcmdbServiceProvider.getInstance().getWarehouseAssetService().loadById(id);
		// case BarcodeSeries:
		// return
		// UcmdbServiceProvider.getInstance().getBarcodeSeriesService().loadById(id);
		// case BarcodeBatch:
		// return
		// UcmdbServiceProvider.getInstance().getBarcodeBatchService().loadById(id);
		// case FIXED_LINK_SERVICE_PROFILE:
		// return
		// UcmdbServiceProvider.getInstance().getFixedLineDataServiceProfileService().loadById(id);
		// case MPLS_DETAILS:
		// return (IElementWithAdditionalInfo)
		// UcmdbServiceProvider.getInstance().getMplsDetailsService().loadById(id);
		//case QINQ_P2P_VLAN:
		//	return UcmdbServiceProvider.getInstance().getQinQP2PIllVlanService().loadById(id);
	//	case QINQ_MPLS_VLAN:
		//	return (IElementWithAdditionalInfo) UcmdbServiceProvider.getInstance().getQinQMplsVlanService()
			//		.loadById(id);
		case NEP_KQI:
			return (IElementWithAdditionalInfo) UcmdbServiceProvider.getInstance().getNepKqiService().loadById(id);
		//case NEP_KQI_TICKET:
		//	return UcmdbServiceProvider.getInstance().getNEPKQITICKETService().loadById(id);
		// case MPI:
		// return UcmdbServiceProvider.getInstance().getMpiService().loadById(id);
		// case VENDOR_CONTACT_PERSON:
		// return
		// UcmdbServiceProvider.getInstance().getVendorContactPersonService().loadById(id);
		case Exchange:
			return UcmdbServiceProvider.getInstance().getExchangeService().loadById(id);
		 case OspConnection:
		return (IElementWithAdditionalInfo)
		 UcmdbServiceProvider.getInstance().getOspConnectionService().loadById(id);
		// case Device:
		// return UcmdbServiceProvider.getInstance().getDeviceService().loadById(id);
		case gNodeB:
			return UcmdbServiceProvider.getInstance().getGNodeBService().loadById(id);
		default:
			throw new IllegalArgumentException("Unsupported element type: " + elementType);
		}
	}

	public Wdm getWdm(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getWdmService().findByVersionIdAndElementId(versionId, id);
	}

	public void validateAndCorrectMssValuesBasedOnCatalog(Mss mssBean) throws UcmdbException {

		MssType mssBeanType = null;

		String mssTypeId = mssBean.getMssType();
		if (mssTypeId != null) {
			mssBeanType = UcmdbServiceProvider.getInstance().getMssTypeService().loadById(mssTypeId);
		}
		StringBuffer buffer = new StringBuffer();

		Set<String> attributes = new HashSet<String>();

		if (mssBean.getMaxErlangs() != null) {
			if (mssBeanType.getMaxErlangs() != null && mssBeanType.getMaxErlangs() < mssBean.getMaxErlangs()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxErlangs(), "maxErlangs", mssBeanType.getMaxErlangs()));
				attributes.add("MaxErlangs");
				mssBean.setMaxErlangs(mssBeanType.getMaxErlangs());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxErlangs(mssBeanType.getMaxErlangs());
		if (mssBean.getMaxSubscribers() != null) {
			if (mssBeanType.getMaxSubscribers() != null
					&& mssBeanType.getMaxSubscribers() < mssBean.getMaxSubscribers()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxSubscribers(), "maxSubscribers", mssBeanType.getMaxSubscribers()));
				attributes.add("MaxSubscribers");
				mssBean.setMaxSubscribers(mssBeanType.getMaxSubscribers());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxSubscribers(mssBeanType.getMaxSubscribers());
		if (mssBean.getMaxBscs() != null) {
			if (mssBeanType.getMaxBscs() != null && mssBeanType.getMaxBscs() < mssBean.getMaxBscs()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxBscs(), "maxBscs", mssBeanType.getMaxBscs()));
				attributes.add("MaxBscs");
				mssBean.setMaxBscs(mssBeanType.getMaxBscs());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxBscs(mssBeanType.getMaxBscs());
		if (mssBean.getMaxRncs() != null) {
			if (mssBeanType.getMaxRncs() != null && mssBeanType.getMaxRncs() < mssBean.getMaxRncs()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxRncs(), "maxRncs", mssBeanType.getMaxRncs()));
				attributes.add("MaxRncs");
				mssBean.setMaxRncs(mssBeanType.getMaxRncs());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxRncs(mssBeanType.getMaxRncs());
		if (mssBean.getMaxLinksInterfaceBoard() != null) {
			if (mssBeanType.getMaxLinksInterfaceBoard() != null
					&& mssBeanType.getMaxLinksInterfaceBoard() < mssBean.getMaxLinksInterfaceBoard()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxLinksInterfaceBoard(), "maxLinksInterfaceBoard",
						mssBeanType.getMaxLinksInterfaceBoard()));
				attributes.add("MaxLinksInterfaceBoard");
				mssBean.setMaxLinksInterfaceBoard(mssBeanType.getMaxLinksInterfaceBoard());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxLinksInterfaceBoard(mssBeanType.getMaxLinksInterfaceBoard());
		if (mssBean.getMaxLinksSignalingBoard() != null) {
			if (mssBeanType.getMaxLinksSignalingBoard() != null
					&& mssBeanType.getMaxLinksSignalingBoard() < mssBean.getMaxLinksSignalingBoard()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxLinksSignalingBoard(), "maxLinksSignalingBoard",
						mssBeanType.getMaxLinksSignalingBoard()));
				attributes.add("MaxLinksSignalingBoard");
				mssBean.setMaxLinksSignalingBoard(mssBeanType.getMaxLinksSignalingBoard());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxLinksSignalingBoard(mssBeanType.getMaxLinksSignalingBoard());
		if (mssBean.getMaxPagingCap() != null) {
			if (mssBeanType.getMaxPagingCap() != null && mssBeanType.getMaxPagingCap() < mssBean.getMaxPagingCap()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxPagingCap(), "maxPagingCap", mssBeanType.getMaxPagingCap()));
				attributes.add("MaxPagingCap");
				mssBean.setMaxPagingCap(mssBeanType.getMaxPagingCap());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxPagingCap(mssBeanType.getMaxPagingCap());
		if (mssBean.getMaxSignalingCards() != null) {
			if (mssBeanType.getMaxSignalingCards() != null
					&& mssBeanType.getMaxSignalingCards() < mssBean.getMaxSignalingCards()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxSignalingCards(), "maxSignalingCards", mssBeanType.getMaxSignalingCards()));
				attributes.add("MaxSignalingCards");
				mssBean.setMaxSignalingCards(mssBeanType.getMaxSignalingCards());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxSignalingCards(mssBeanType.getMaxSignalingCards());
		if (mssBean.getMaxInterfaceCards() != null) {
			if (mssBeanType.getMaxInterfaceCards() != null
					&& mssBeanType.getMaxInterfaceCards() < mssBean.getMaxInterfaceCards()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxInterfaceCards(), "maxInterfaceCards", mssBeanType.getMaxInterfaceCards()));
				attributes.add("MaxInterfaceCards");
				mssBean.setMaxInterfaceCards(mssBeanType.getMaxInterfaceCards());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxInterfaceCards(mssBeanType.getMaxInterfaceCards());
		if (mssBean.getMaxE1PerBoard() != null) {
			if (mssBeanType.getMaxE1PerBoard() != null && mssBeanType.getMaxE1PerBoard() < mssBean.getMaxE1PerBoard()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxE1PerBoard(), "maxE1PerBoard", mssBeanType.getMaxE1PerBoard()));
				attributes.add("MaxE1PerBoard");
				mssBean.setMaxE1PerBoard(mssBeanType.getMaxE1PerBoard());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxE1PerBoard(mssBeanType.getMaxE1PerBoard());
		if (mssBean.getMaxStmPerBoard() != null) {
			if (mssBeanType.getMaxStmPerBoard() != null
					&& mssBeanType.getMaxStmPerBoard() < mssBean.getMaxStmPerBoard()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxStmPerBoard(), "maxStmPerBoard", mssBeanType.getMaxStmPerBoard()));
				attributes.add("MaxStmPerBoard");
				mssBean.setMaxStmPerBoard(mssBeanType.getMaxStmPerBoard());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxStmPerBoard(mssBeanType.getMaxStmPerBoard());
		if (mssBean.getMaxSignalLinksPerBoard() != null) {
			if (mssBeanType.getMaxSignalLinksPerBoard() != null
					&& mssBeanType.getMaxSignalLinksPerBoard() < mssBean.getMaxSignalLinksPerBoard()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxSignalLinksPerBoard(), "maxSignalLinksPerBoard",
						mssBeanType.getMaxSignalLinksPerBoard()));
				attributes.add("MaxSignalLinksPerBoard");
				mssBean.setMaxSignalLinksPerBoard(mssBeanType.getMaxSignalLinksPerBoard());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxSignalLinksPerBoard(mssBeanType.getMaxSignalLinksPerBoard());
		if (mssBean.getMssBhca() != null) {
			if (mssBeanType.getMssBhCa() != null && mssBeanType.getMssBhCa() < mssBean.getMssBhca()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMssBhca(), "mssBhca", mssBeanType.getMssBhCa()));
				attributes.add("MssBhca");
				mssBean.setMssBhca(mssBeanType.getMssBhCa());
				buffer.append("\n");
			}
		} else
			mssBean.setMssBhca(mssBeanType.getMssBhCa());
		if (mssBean.getMax2GErlangs() != null) {
			if (mssBeanType.getMax2GErlangs() != null && mssBeanType.getMax2GErlangs() < mssBean.getMax2GErlangs()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax2GErlangs(), "max2GErlangs", mssBeanType.getMax2GErlangs()));
				attributes.add("Max2GErlangs");
				mssBean.setMax2GErlangs(mssBeanType.getMax2GErlangs());
				buffer.append("\n");
			}
		} else
			mssBean.setMax2GErlangs(mssBeanType.getMax2GErlangs());
		if (mssBean.getMax2GCells() != null) {
			if (mssBeanType.getMax2GCells() != null && mssBeanType.getMax2GCells() < mssBean.getMax2GCells()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax2GCells(), "max2GCells", mssBeanType.getMax2GCells()));
				attributes.add("Max2GCells");
				mssBean.setMax2GCells(mssBeanType.getMax2GCells());
				buffer.append("\n");
			}
		} else
			mssBean.setMax2GCells(mssBeanType.getMax2GCells());
		if (mssBean.getMax2GSubscribers() != null) {
			if (mssBeanType.getMax2GSubscribers() != null
					&& mssBeanType.getMax2GSubscribers() < mssBean.getMax2GSubscribers()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax2GSubscribers(), "max2GSubscribers", mssBeanType.getMax2GSubscribers()));
				attributes.add("Max2GSubscribers");
				mssBean.setMax2GSubscribers(mssBeanType.getMax2GSubscribers());
				buffer.append("\n");
			}
		} else
			mssBean.setMax2GSubscribers(mssBeanType.getMax2GSubscribers());
		if (mssBean.getMaxBcchSdcch() != null) {
			if (mssBeanType.getMaxBcChSDcCh() != null && mssBeanType.getMaxBcChSDcCh() < mssBean.getMaxBcchSdcch()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxBcchSdcch(), "maxBcchSdcch", mssBeanType.getMaxBcChSDcCh()));
				attributes.add("MaxBcchSdcch");
				mssBean.setMaxBcchSdcch(mssBeanType.getMaxBcChSDcCh());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxBcchSdcch(mssBeanType.getMaxBcChSDcCh());
		if (mssBean.getMaxTrxs() != null) {
			if (mssBeanType.getMaxTrxs() != null && mssBeanType.getMaxTrxs() < mssBean.getMaxTrxs()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxTrxs(), "maxTrxs", mssBeanType.getMaxTrxs()));
				attributes.add("MaxTrxs");
				mssBean.setMaxTrxs(mssBeanType.getMaxTrxs());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxTrxs(mssBeanType.getMaxTrxs());

		if (mssBean.getMax2GErlangs4EachLocArea() != null) {
			if (mssBeanType.getMax2GCells4EachLocarea() != null
					&& mssBeanType.getMax2GCells4EachLocarea() < mssBean.getMax2GErlangs4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax2GErlangs4EachLocArea(), "max2GErlangs4EachLocArea",
						mssBeanType.getMax2GCells4EachLocarea()));
				attributes.add("Max2GErlangs4EachLocArea");
				mssBean.setMax2GErlangs4EachLocArea(mssBeanType.getMax2GCells4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMax2GErlangs4EachLocArea(mssBeanType.getMax2GCells4EachLocarea());

		if (mssBean.getMax2GCells4EachLocArea() != null) {
			if (mssBeanType.getMax2GCells4EachLocarea() != null
					&& mssBeanType.getMax2GCells4EachLocarea() < mssBean.getMax2GCells4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax2GCells4EachLocArea(), "max2GCells4EachLocArea",
						mssBeanType.getMax2GCells4EachLocarea()));
				attributes.add("Max2GCells4EachLocArea");
				mssBean.setMax2GCells4EachLocArea(mssBeanType.getMax2GCells4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMax2GCells4EachLocArea(mssBeanType.getMax2GCells4EachLocarea());

		if (mssBean.getMax2GSubscribers4EachLocArea() != null) {
			if (mssBeanType.getMax2GSubscribers4EachLocarea() != null
					&& mssBeanType.getMax2GSubscribers4EachLocarea() < mssBean.getMax2GSubscribers4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax2GSubscribers4EachLocArea(), "max2GSubscribers4EachLocArea",
						mssBeanType.getMax2GSubscribers4EachLocarea()));
				attributes.add("Max2GSubscribers4EachLocArea");
				mssBean.setMax2GSubscribers4EachLocArea(mssBeanType.getMax2GSubscribers4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMax2GSubscribers4EachLocArea(mssBeanType.getMax2GSubscribers4EachLocarea());

		if (mssBean.getMaxBcchSdcch4EachLocArea() != null) {
			if (mssBeanType.getMax2GSubscribers4EachLocarea() != null
					&& mssBeanType.getMax2GSubscribers4EachLocarea() < mssBean.getMaxBcchSdcch4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxBcchSdcch4EachLocArea(), "maxBcchSdcch4EachLocArea",
						mssBeanType.getMax2GSubscribers4EachLocarea()));
				attributes.add("MaxBcchSdcch4EachLocArea");
				mssBean.setMaxBcchSdcch4EachLocArea(mssBeanType.getMax2GSubscribers4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxBcchSdcch4EachLocArea(mssBeanType.getMaxBcChsDcch4EachLocarea());

		if (mssBean.getMaxTrxs4EachLocArea() != null) {
			if (mssBeanType.getMaxBcChsDcch4EachLocarea() != null
					&& mssBeanType.getMaxBcChsDcch4EachLocarea() < mssBean.getMaxTrxs4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMaxTrxs4EachLocArea(), "maxTrxs4EachLocArea", mssBeanType.getMaxTrxs4EachLocarea()));
				attributes.add("MaxTrxs4EachLocArea");
				mssBean.setMaxTrxs4EachLocArea(mssBeanType.getMaxTrxs4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMaxTrxs4EachLocArea(mssBeanType.getMaxTrxs4EachLocarea());

		if (mssBean.getMax3GErlangs() != null) {
			if (mssBeanType.getMax3GErlangs() != null && mssBeanType.getMax3GErlangs() < mssBean.getMax3GErlangs()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax3GErlangs(), "max3GErlangs", mssBeanType.getMax3GErlangs()));
				attributes.add("Max3GErlangs");
				mssBean.setMax3GErlangs(mssBeanType.getMax3GErlangs());
				buffer.append("\n");
			}
		} else
			mssBean.setMax3GErlangs(mssBeanType.getMax3GErlangs());

		if (mssBean.getMax3GCells() != null) {
			if (mssBeanType.getMax3GCells() != null && mssBeanType.getMax3GCells() < mssBean.getMax3GCells()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax3GCells(), "max3GCells", mssBeanType.getMax3GCells()));
				attributes.add("Max3GCells");
				mssBean.setMax3GCells(mssBeanType.getMax3GCells());
				buffer.append("\n");
			}
		} else
			mssBean.setMax3GCells(mssBeanType.getMax3GCells());

		if (mssBean.getMax3GSubscribers() != null) {
			if (mssBeanType.getMax3GSubscribers() != null
					&& mssBeanType.getMax3GSubscribers() < mssBean.getMax3GSubscribers()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax3GSubscribers(), "max3GSubscribers", mssBeanType.getMax3GSubscribers()));
				attributes.add("Max3GSubscribers");
				mssBean.setMax3GSubscribers(mssBeanType.getMax3GSubscribers());
				buffer.append("\n");
			}
		} else
			mssBean.setMax3GSubscribers(mssBeanType.getMax3GSubscribers());

		if (mssBean.getMax3GErlangs4EachLocArea() != null) {
			if (mssBeanType.getMax3GErlangs4EachLocarea() != null
					&& mssBeanType.getMax3GErlangs4EachLocarea() < mssBean.getMax3GErlangs4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax3GErlangs4EachLocArea(), "max3GErlangs4EachLocArea",
						mssBeanType.getMax3GErlangs4EachLocarea()));
				attributes.add("Max3GErlangs4EachLocArea");
				mssBean.setMax3GErlangs4EachLocArea(mssBeanType.getMax3GErlangs4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMax3GErlangs4EachLocArea(mssBeanType.getMax3GErlangs4EachLocarea());

		if (mssBean.getMax3GCells4EachLocArea() != null) {
			if (mssBeanType.getMax3GErlangs4EachLocarea() != null
					&& mssBeanType.getMax3GErlangs4EachLocarea() < mssBean.getMax3GCells4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax3GCells4EachLocArea(), "max3GCells4EachLocArea",
						mssBeanType.getMax3GErlangs4EachLocarea()));
				attributes.add("Max3GCells4EachLocArea");
				mssBean.setMax3GCells4EachLocArea(mssBeanType.getMax3GCells4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMax3GCells4EachLocArea(mssBeanType.getMax3GCells4EachLocarea());

		if (mssBean.getMax3GSubscribers4EachLocArea() != null) {
			if (mssBeanType.getMax3GSubscribers4EachLocarea() != null
					&& mssBeanType.getMax3GSubscribers4EachLocarea() < mssBean.getMax3GSubscribers4EachLocArea()) {
				buffer.append(UcmdbI18nManager.getTextParam("message.catalog.instanceAndValueCatalog",
						mssBean.getMax3GSubscribers4EachLocArea(), "max3GSubscribers4EachLocArea",
						mssBeanType.getMax3GSubscribers4EachLocarea()));
				attributes.add("Max3GSubscribers4EachLocArea");
				mssBean.setMax3GSubscribers4EachLocArea(mssBeanType.getMax3GSubscribers4EachLocarea());
				buffer.append("\n");
			}
		} else
			mssBean.setMax3GSubscribers4EachLocArea(mssBeanType.getMax3GSubscribers4EachLocarea());

		/*
		 * if(buffer.length() != 0) { NptWarning nptWarning = new
		 * NptWarning(buffer.toString(), attributes); throw nptWarning; }
		 */
	}

	public LogicalInterface getOamInterface(String versionId, String nodeId) {

		for (LogicalInterface interf : getDeviceManagementByNodeId(versionId, nodeId)) {
			if (interf.checkIfOamInterface())
				return interf;
		}
		return null;
	}

	public List<LogicalInterface> getDeviceManagementByNodeId(String versionId, String nodeId) {

		List<LogicalInterface> interfaces = new ArrayList<LogicalInterface>();
		Collection<LogicalInterface> results = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
				.findByNodeIdAndDeviceManagement(versionId, nodeId, true);

		if (results != null)
			interfaces.addAll(results);

		return interfaces;
	}

	public MDU getMdu(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getMduService().findByVersionIdAndElementId(versionId, id);
	}

	public LogicalInterface getOamInterface(String id_NPT) {
		return null;
	}

	public MultiTechnologyAccess getMultiTechnologyAccess(String versionId, String parentId) {
		return UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
				.findByVersionIdAndElementId(versionId, parentId);
	}

	public Collection<OspConnection> getOspConnectionByNode1OrNode2(String versionId, String neId) {
		if (neId == null || neId.isEmpty()) {
			getLogger().warn("Node ID should be filled");
		}
		return UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching(
				QOspConnection.ospConnection.nodeId.eq(neId).or(QOspConnection.ospConnection.node2Id.eq(neId)));
	}

	public GsmLocationArea getGsmLocationArea(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getGsmLocationAreaService().loadById(id);
	}

	public GsmRoutingArea getGsmRoutingArea(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getGsmRoutingAreaService().loadById(id);
	}

	public ThreeGRoutingArea getThreeGRoutingArea(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService().loadById(id);
	}

	public ThreeGLocationArea getThreeGLocationArea(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getThreeGLocationAreaService().loadById(id);
	}

	public void deleteSubscriberConnectivity(String id, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getConnectionAndPortsManager().deleteSubscriberConnectivity(id, versionId);
	}

	public void removeNode(String versionId, DimNode node) {
		// to be completed
	}

	public <T> void fillFromMap(T nptObject) {

		// To be complete

		BeanInfo beanInfo;
		Method method = null;
		String propertyName = null;
		try {
			beanInfo = Introspector.getBeanInfo(nptObject.getClass());
			for (PropertyDescriptor propertyDesc : beanInfo.getPropertyDescriptors()) {
				propertyName = propertyDesc.getName();
				if (nptObject.equals(propertyName))
					continue;
				method = propertyDesc.getWriteMethod();
				if (method != null) {
					if (method.getAnnotations() != null)
						for (Annotation annotation : method.getAnnotations()) {

							if ((nptObject != null) && (!propertyDesc.getPropertyType().isPrimitive()
									|| (propertyDesc.getPropertyType().isPrimitive() && propertyName != null))) {
								method.invoke(nptObject, propertyName);
							}

						}
				}
			}

		} catch (Exception e) {
			getLogger().error(propertyName + " " + method.getName() + ": " + e.getMessage(), e);
		}

	}

	public void checkAndUpdateStatusElementsOfFollowed(Followed serverInstance, Map<String, Object> clientFieldsMap)
			throws UcmdbException {
		String[] statusAttributes = new String[] { "netStatus", "subNetStatus", "provisionedDate" };
		NetStatus status = (NetStatus) clientFieldsMap.get("netStatus");
		SubNetStatus subNetStatus = (SubNetStatus) clientFieldsMap.get("subNetStatus");
		LocalDateTime provDate = (LocalDateTime) clientFieldsMap.get("provisionedDate");

		// remove the attributes from the map
		clientFieldsMap.keySet().removeAll(Arrays.asList(statusAttributes));

		// set values
		UcmdbServiceProvider.getInstance().getNetStatusService().setStatus(serverInstance, status, provDate);
		UcmdbServiceProvider.getInstance().getNetStatusService().checkSubNetStatusAssignement(subNetStatus,
				(NetStatus) clientFieldsMap.get("netStatus"), serverInstance.getFollowedElmentType());

		// set values
		UcmdbServiceProvider.getInstance().getNetStatusService().setStatus(serverInstance, status, provDate);
		UcmdbServiceProvider.getInstance().getNetStatusService().checkSubNetStatusAssignement(subNetStatus, status,
				serverInstance.getFollowedElmentType());
		// SubNetStatus
		try {
			serverInstance.setSubNetStatus(subNetStatus.getId());
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}

	}

	public ONT getONT(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getOntService().findByVersionIdAndElementId(versionId, id);
	}

	public NetworkElementDump getNetworkElementDump(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getNetworkElementDumpService().loadById(id);
	}

	public Mfs getMfs(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getMfsService().findByVersionIdAndElementId(versionId, id);
	}

	public boolean checkIfTransmissionLinksAreAlreadyConnected(String nodeId, String versionId) {

		boolean ok = false;
		for (NodeInterface nodeInt : UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.findByTelecomNodeIdAndVersionId(nodeId, versionId)) {
			if (nodeInt.hasConnection()) {
				ok = true;
				break;
			}
		}
		return ok;
	}

	public EthernetSwitch getEthernetSwitch(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getEthernetSwitchService().findByVersionIdAndElementId(versionId, id);
	}

	public TrauBoard getTrauBoard(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getTrauBoardService().loadById(id);
	}

	public XDSLBox getXDSLBox(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getXdslBoxService().loadById(id);
	}

	public SmartExtension getSmartExtension(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getSmartExtensionService().findByVersionIdAndElementId(versionId, id);
	}

	public TrackingArea getTrackingArea(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getTrackingAreaService().loadById(id);
	}

	public NpsZone getNpsZone(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(id);
	}

	public RanInterfaceTransmissionTechnology[] getTechnologyModel(InterfacesTypes type, PossibleNodeType nodeType) {

		if (nodeType == PossibleNodeType.COREELEMENT)
			return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.IP };

		if (type != null) {
			return type.getTechnologyModel(nodeType);
		} else {
			switch (nodeType) {
			case BTS:
			case BSC:
				return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.TDM,
						RanInterfaceTransmissionTechnology.IP };
			case RNC:
			case NodeB:
				return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.ATM,
						RanInterfaceTransmissionTechnology.IP };
			default:
				break;
			}
		}
		return new RanInterfaceTransmissionTechnology[0];
	}

	public Map<String, List<InvNode>> getConnectionMaps(InterfacesTypes type, PossibleNodeType nodeType,
			String versionId) {
		List destinations = getDestinationNames(type, nodeType, versionId);
		Map<String, List<InvNode>> map = new HashMap<String, List<InvNode>>();
		for (Object object : destinations) {
			if (object instanceof String)
				continue;
			String nodeType1 = ((InvNode) object).getNodeType().toString();
			if (map.get(nodeType1) == null)
				map.put(nodeType1, new ArrayList<InvNode>());
			map.get(nodeType1).add(((InvNode) object));
		}

		return map;
	}

	public List getDestinationNames(InterfacesTypes type, PossibleNodeType nodeType, String versionId) {
		List<InvNode> destinations = new ArrayList<InvNode>();

		if (nodeType != null && type != null) {
			PossibleNodeType[] destinationPossibleTypes = type.getPossibleDestinationTypes().get(nodeType);
			if (destinationPossibleTypes != null) {
				List<InvNetworkElement> destinationNodes = new ArrayList<InvNetworkElement>();
				for (PossibleNodeType possibleNodeType : destinationPossibleTypes)
					destinationNodes.addAll(UcmdbServiceProvider.getInstance().getInvNetworkElementService()
							.findAnyMatching(QInvNetworkElement.invNetworkElement.nodeType.eq(possibleNodeType)
									.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))));
				if (destinationNodes != null) {
					for (InvNetworkElement destinationNode : destinationNodes) {
						InvNode invNode = new InvNode();
						invNode.setId(destinationNode.getId());
						invNode.setName(destinationNode.getNodeName());
						invNode.setNodeType(destinationNode.getNodeType());
						destinations.add(invNode);
					}
				}
			}
		}

		return destinations;
	}

	public LogicalInterface getLogicalInterfaceByNodeAndName(String versionId, String telNodeId,
			String logicalInterfaceName) {
		return UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
				.findAnyMatching(QLogicalInterface.logicalInterface.versionId.eq(versionId)
						.and(QLogicalInterface.logicalInterface.nodeId.eq(telNodeId))
						.and(QLogicalInterface.logicalInterface.interfaceName.eq(logicalInterfaceName)
								.or(QLogicalInterface.logicalInterface.interfaceId.eq(logicalInterfaceName))))
				.stream().findFirst().orElse(null);
	}

	public Long countOspConnectionByNode1OrNode2(String selectedVersionId, String neId) {
		if (neId == null || neId.isEmpty()) {
			getLogger().warn("Node ID should be filled");
			return 0L;
		}
		return UcmdbServiceProvider.getInstance().getOspConnectionService().countAnyMatching(
				QOspConnection.ospConnection.nodeId.eq(neId).or(QOspConnection.ospConnection.node2Id.eq(neId)));

	}

	public boolean nodeExist(String versionId, String name, String id) {
		Version versionBean = loadById(versionId);
		if (versionBean == null) {
			return false;
		} else {
			return true;
			// NepObjectFinder.objectExist(versionId, name, id
			// ,NepRegistry.getVersion().getBscRepository());
		}
	}

	public String validateAndUpdateStatusInfos(Followed serverInstance, NetStatus netStatus, SubNetStatus subNetStatus,
			boolean csvImport) {
		StringBuffer errorBuffer = new StringBuffer();
		try {
			UcmdbServiceProvider.getInstance().getNetStatusService().updateStatusInfos(serverInstance, netStatus,
					subNetStatus, csvImport);

		} catch (Exception e) {
			errorBuffer.append(e.getMessage() + "\n");
		}
		return errorBuffer.toString();
	}

	private void testRnc(String id, String name, Site aSite, String versionId) throws UcmdbException {

		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.rnc.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (nodeExist(versionId, name, id)) {
			message = UcmdbI18nManager.getText("exception.rnc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.RNC);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (getSite(versionId, aSite.getID_NPT()) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.RNC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("exception.rnc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (id != null && id.length() > 100) {
			message = UcmdbI18nManager.getText("exception.rnc.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}

	}

	public Vpn getVpn(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getVpnService().loadById(id);
	}

	public Router getRouter(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getRouterService().findByVersionIdAndElementId(versionId, id);
	}

	public Rsvp getRsvp(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getRsvpService().loadById(id);
	}

	// TODO
	// To be implemented
	public List<SubInterface> findSubInterface(NodeInterface node) {
		return new ArrayList<SubInterface>();
	}

	public ServiceArea getSac(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getServiceAreaService().loadById(id);
	}

	public RegistrationArea getUra(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getRegistrationAreaService().loadById(id);
	}

	public String getElementPrefixUrl(PossibleNodeType possibleNodeType) {
		switch (possibleNodeType) {
		case ADM:
			return "inv/adm_page/";
		case ATMSwitch:
			return "inv/atm-switch/";
		case BSC:
			return "inv/bsc_page/";
		case BTS:
			return "inv/bts_page/";
		case CircuitTraffic:
			return "inv/circuit-traffic/";
		case COREELEMENT:
			return "inv/core-element/";
		case HSS:
			return "inv/hss/";
		case IPCLK:
			return "inv/ipclk/";
		case MFS:
			return "inv/mfs/";
		case MME:
			return "inv/mme/";
		case MSS:
			return "inv/mss/";
		case NodeB:
			return "inv/nodeb/";
		case PassiveCatalog:
			return "inv/passive-catalog/";
		case RanBs:
		case Role2G:
		case Role3G:
		case Role4G:
			return "inv/ranbs_page/";
		case SRanController:
		case Role2GController:
		case Role3GController:
			return "inv/rancontroller/";
		case RNC:
			return "inv/rnc/";
		case Router:
			return "inv/router-page/";
		case SGSN:
			return "inv/sgsn/";
		case GGSN:
			return "inv/ggsn/";
		case SGW:
			return "inv/sgw/";
		case TRAU:
			return "inv/trau/";
		case Trau_Board:
			return "inv/trau-board/";
		case MSC:
			return "inv/msc/";
		case HLR:
			return "inv/hlr/";
		case PGW:
			return "inv/pgw/";
		case MGW:
			return "inv/mgw/";
		case MultiTechnologyAccess:
			return "inv/multi-technology-access-page/";
		case MDU:
			return "inv/mdu/";
		case WDM:
			return "inv/wdm/";
		case ONT:
			return "inv/ont-page/";
		case Optical_Splitter:
			return "inv/optical-splitter/";
		case COPPER_DISTRIBUTION_FRAME:
			return "inv/copper-distribution-frame/";
		case ODF:
			return "inv/odf/";
		case XDSL_BOX:
			return "inv/xdsl-box/";
		case XDSL_SPLITTER:
			return "inv/xdsl-splitter/";
		case DXX:
			return "inv/dxx/";
		case Zone:
			return "inv/zone/";
		case IDU:
			return "inv/idu/";
		case EthernetSwitch:
			return "inv/ethernet-switch/";
		case SmartExtension:
			return "inv/smart-extension/";
		case gNodeB:
			return "inv/gnodeb/";
		case eNodeB:
			return "inv/enodeb/";
		default:
			return null;
		}

	}

	public InvTransmissionLink getInvTrLink(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().loadById(id);
	}

	public LambdaRoute getLambdaRoute(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getLambdaRouteService().loadById(id);
	}

	public InvNodeInterface getInvNodeInterface(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(id);
	}

	public NodeSlot getNodeSlot(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(id);
	}

	public LambdaService getLambdaService(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getLambdaServiceService().loadById(id);
	}

	public InvBoard getInvBoard(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getInvBoardService().loadById(id);
	}

	public NodeBoard getNodeBoard(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(id);
	}

	public Level1Link getL1link(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getLevel1LinkService().loadById(id);
	}

	public ENodeB getENodeB(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getENodeBService().findByVersionIdAndElementId(versionId, id);
	}

	public ThreeGCell getThreeGCell(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getThreeGCellService().loadById(id);
	}

	public GsmCell getGsmCell(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getGsmCellService().loadById(id);
	}

	public LteCell getLteCell(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getLteCellService().loadById(id);
	}

public Collection<IpDataDetails> getIpDataDetailsByNeId2(String versionId, String neId) {
		
		Collection<IpDataDetails> result = new ArrayList<>();
		
		//Management
		
		VirtualInterface management1= UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
					.getManagementInterface1(neId);
		 
		 VirtualInterface management2= UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
					.getManagementInterface2(neId);
		 IPData ipData1 = null;
		 IPData ipData2 = null;
		 if(management1 != null && management1.getIpData() != null) {
			 ipData1 = UcmdbServiceProvider.getInstance().getIpDataService().loadById(management1.getIpData());
		 }
		 
		 if(management2 != null && management2.getIpData() != null) {
			 ipData2 = UcmdbServiceProvider.getInstance().getIpDataService().loadById(management2.getIpData());
		 }
		 
		 if(management1!=null && ipData1!=null){
			 result.add(new IpDataDetails(management1.toString(), ipData1, NeInterfaceType.management1));
		 }
		 if(management2!=null && ipData2!=null){
			 result.add(new IpDataDetails(management2.toString(), ipData2, NeInterfaceType.management2));
		 }

		 
		//Physical
		List<NodeInterface> nodeInterfaces = null;
		if(neId != null) {
			nodeInterfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.findAnyMatching(QNodeInterface.nodeInterface.nodeId.eq(neId));
		}
		if(nodeInterfaces != null)
			for (NodeInterface nodeInterface : nodeInterfaces)
			{	
				if(nodeInterface.getIpData() != null) {
					 IPData ipData = null;
					 ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(nodeInterface.getIpData());
					 result.add(new IpDataDetails(nodeInterface.getInterfaceName(), ipData, NeInterfaceType.physical));
				}
					
				
				for (SubInterface subInterface : nodeInterface.getSubInterfaces())
				{{
					if(subInterface.getIpdata() != null) {
						 IPData ipData = null;
						 ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(subInterface.getIpdata());
						 result.add(new IpDataDetails(subInterface.toString(), ipData, NeInterfaceType.subInterface));
					}
						
				}
			}
		
		//Logical
		List<LogicalInterface> logicalInterfaces = getLogicalInterfacesByNodeId(versionId, neId);
		if(logicalInterfaces != null)
			for (LogicalInterface logicalInterface : logicalInterfaces)
			{
				if(logicalInterface.getIpData() != null) {
					IPData ipData = null;
					 ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(logicalInterface.getIpData());
					 result.add(new IpDataDetails(logicalInterface.toString(), ipData, NeInterfaceType.logical));
				}
					
				}
				List<SubInterface> subInterfaces = null; 	
				if(nodeInterface != null) {
					subInterfaces = UcmdbServiceProvider.getInstance().getSubInterfaceService()
							.findAnyMatching(QSubInterface.subInterface.id.eq(nodeInterface.getId()));
				}
				for (SubInterface subInterface : subInterfaces)
				{
					if(subInterface.getIpdata() != null) {
						IPData ipData = null;
						 ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(subInterface.getIpdata());
						 result.add(new IpDataDetails(subInterface.toString(), ipData, NeInterfaceType.subInterface));
					}
						
				}
			}
		
		return result;
	}

	public Collection<IpDataDetails> getIpDataDetailsByNeId(String versionId, String neId) {

		Collection<IpDataDetails> result = new ArrayList<>();

		InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(neId);

		// Management
		// VirtualInterface management1=
		// UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().getManagementInterface1(node);
		// VirtualInterface management2=
		// UcmdbServiceProvider.getInstance().getPhyInfoService().getManagementInterface2(node);
		//
		// if(management1!=null && management1.getIpData()!=null){
		// IPData management1IpData =
		// UcmdbServiceProvider.getInstance().getIpDataService().loadById(
		// management1.getIpData());
		// result.add(new IpDataDetails(management1.toString(), management1IpData,
		// NeInterfaceType.management1));
		// }
		// if(management2!=null && management2.getIpData()!=null){
		// IPData management2IpData =
		// UcmdbServiceProvider.getInstance().getIpDataService().loadById(
		// management2.getIpData());
		// result.add(new IpDataDetails(management2.toString(), management2IpData,
		// NeInterfaceType.management2));
		// }

		// Physical
		Collection<NodeInterfaceBean> nodeInterfaces = null; // UcmdbServiceProvider.getInstance().getNodeInterfacesViewService().getAllInterfaces(node);
		if (nodeInterfaces != null)
			for (NodeInterfaceBean nodeInterface : nodeInterfaces) {
				if (nodeInterface.getIpData() != null) {
					IPData physicalInterfaceIpData = UcmdbServiceProvider.getInstance().getIpDataService()
							.loadById(nodeInterface.getIpData());
					result.add(new IpDataDetails(nodeInterface.toString(), physicalInterfaceIpData,
							NeInterfaceType.physical));
				}
				for (SubInterface subInterface : nodeInterface.getSubInterfaces()) {
					if (subInterface.getIpdata() != null) {
						IPData subInterfaceIpData = UcmdbServiceProvider.getInstance().getIpDataService()
								.loadById(subInterface.getIpdata());
						result.add(new IpDataDetails(subInterface.toString(), subInterfaceIpData,
								NeInterfaceType.subInterface));
					}
				}
			}

		// Logical
		List<LogicalInterface> logicalInterfaces = getLogicalInterfacesByNodeId(versionId, neId);
		if (logicalInterfaces != null)
			for (LogicalInterface logicalInterface : logicalInterfaces) {
				if (logicalInterface.getIpData() != null) {
					IPData logicalInterfaceIpData = UcmdbServiceProvider.getInstance().getIpDataService()
							.loadById(logicalInterface.getIpData());
					result.add(new IpDataDetails(logicalInterface.toString(), logicalInterfaceIpData,
							NeInterfaceType.logical));
				}
				for (SubInterface subInterface : logicalInterface.getSubInterfaces()) {
					if (subInterface.getIpdata() != null) {
						IPData subInterfaceIpData = UcmdbServiceProvider.getInstance().getIpDataService()
								.loadById(subInterface.getIpdata());
						result.add(new IpDataDetails(subInterface.toString(), subInterfaceIpData,
								NeInterfaceType.subInterface));

					}
				}
			}

		return result;
	}

	public List<LogicalInterface> getLogicalInterfacesByNodeId(String nodeId, String versionId) {
		List<LogicalInterface> logicalInterfaces = new ArrayList<LogicalInterface>();
		if(nodeId != null && versionId != null) {
			logicalInterfaces = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findAnyMatching(QLogicalInterface.logicalInterface.nodeId.eq(nodeId)
					.and(QLogicalInterface.logicalInterface.versionId.eq(versionId)));
		}
		return logicalInterfaces; 
	}

	@ToBeImplemented(by = "Nouha", comment = " RB related part, to be done once we work on RB ")
	public Object buildNodeInterfaceProtectionResult(InvNetworkElement telNode, InvNodeInterface ni) {

		/*
		 * String interfacekey = ni.getNodeIndex() ; String portCaption =
		 * ni.getPortCaption(); NodeInterfaceProtectionResult oResult = new
		 * NodeInterfaceProtectionResult(portCaption, PortStatus.WITHOUTSTATUS, null,
		 * telNode.getId());
		 * if(invInterfaceAssociationService.findByVersionIdAndNodeIdAndMainInterfaceKey
		 * (telNode.getVersionId(), telNode.getId(), ni.getInterfaceIndex()) !=
		 * null)//comment trouver (2) { for(InterfaceProtection o :
		 * getInterfaceProtectionList()) {
		 * if(o.getMainInterfaceKey().equals(interfacekey)) { oResult = new
		 * NodeInterfaceProtectionResult(portCaption, PortStatus.MAIN, o,
		 * telNode.getId()); break; }
		 * if(o.getAssociatedInterfaceKey().equals(interfacekey)) { oResult = new
		 * NodeInterfaceProtectionResult(portCaption, PortStatus.PROTECTION, o,
		 * telNode.getId()); break; } } }
		 */
		return null;
	}

	public List<InterfaceProtection> getInterfaceProtectionList() {
		// TODO Auto-generated method stub
		return new ArrayList<InterfaceProtection>();
	}

	@ToBeImplemented(by = "Nouha", comment = " RB related part, to be done once we work on RB ")
	public Collection<Level1Link> getLevel1LinksByTrLinkId(String versionId, String trLinkId) {
		List<Level1Link> level1Links = new LinkedList<Level1Link>();

		/*
		 * TransmissionLink link = getTrLink(versionId, trLinkId);
		 * 
		 * for (TrafficUnit tu : link.getTrafficUnitTreeMap().values())// (5) {
		 * Set<String> sharedLevel1Links = tu.getNptView().getSharedL1LinkList();
		 * 
		 * for (String level1LinkId : sharedLevel1Links) { Level1Link level1Link =
		 * getL1link(versionId, level1LinkId); if(level1Link != null)
		 * level1Links.add(level1Link); } }
		 */
		return level1Links;
	}

	@ToBeImplemented(by = "Nouha", comment = " RB related part, to be done once we work on RB ")
	public TransmissionLink getServiceLink(String versionId, String interfaceKey, InvWdm node) {
		/*
		 * if(node != null) { NodeInterfaceBean intr =null;//
		 * getPhyInfoService().getNodeInterfaceByKey(node, interfaceKey); // (7) if(intr
		 * != null && intr.getId() != null) { if(intr.hasConnection()) return
		 * getTrLink(versionId, intr.getFirstLinkId()); NodeInterfaceBean olpInterf =
		 * null; for (SignalFlow flow : node.getSignalFlows().values()) {
		 * NodeInterfaceBean interfaceConnected = null;
		 * if(flow.getInterface1Id().equals(intr.getId())) interfaceConnected =
		 * getNodeInterfaceBean(versionId, flow.getInterface2Id()); else
		 * if(flow.getInterface2Id().equals(intr.getId())) interfaceConnected =
		 * getNodeInterfaceBean(versionId, flow.getInterface1Id());
		 * if(interfaceConnected != null && (interfaceConnected.isOlpMain() ||
		 * interfaceConnected.isOlpProtection())) { olpInterf = interfaceConnected;
		 * break; } } if(olpInterf != null) { Map<String, NodeInterfaceBean>
		 * allinterfaces = new HashMap<String, NodeInterfaceBean>(); for
		 * (NodeInterfaceBean ni : getPhyInfoService().getNodeInterfacesList(node))
		 * allinterfaces.put(ni.getKey(), ni); for (NodeInterfaceBean interOlp :
		 * olpInterf.getBoardBean().buildNodeInterfaces()) { if(interOlp.isOlpLine()) {
		 * NodeInterfaceBean savedOlpLine = allinterfaces.get(interOlp.getKey());
		 * if(savedOlpLine != null && savedOlpLine.hasConnection()) return
		 * getTrLink(versionId, savedOlpLine.getFirstLinkId()); break; } } }
		 * 
		 * } }
		 */
		return null;
	}

	@ToBeImplemented(by = "Nouha", comment = " RB related part, to be done once we work on RB ")
	public Boolean checkIfServiceIsODUkMain(LambdaService service, String versionId) {
		if (service != null) {
			LinkedList<LambdaRoute> lambdaRoutes = new LinkedList<LambdaRoute>();

			for (String id : service.getLambdaRoutes()) {
				LambdaRoute route = getLambdaRoute(versionId, id);

				if (route != null) {
					lambdaRoutes.add(route);
				}
			}
			LinkedList<LambdaRouteHop> hops = getServiceHops(service.getStartNodeId(), lambdaRoutes,
					LambdaDirection.Main);

			if (hops != null) {
				Wdm node1 = getWdm(versionId, service.getStartNodeId());
				Wdm node2 = getWdm(versionId, service.getEndNodeId());

				/*
				 * if(node1 != null && node2 != null) { String line1 =
				 * hops.getFirst().getInterface1Key(); String line2 =
				 * hops.getLast().getInterface2Key();
				 * 
				 * NodeInterfaceBean line1Interface =
				 * getPhyInfoService().getNodeInterfaceByKey(node1, line1);// (9)
				 * NodeInterfaceBean client1Interface =
				 * getPhyInfoService().getNodeInterfaceByKey(node1,
				 * service.getStartInterface()); //(10)
				 * 
				 * NodeInterfaceBean line2Interface =
				 * getPhyInfoService().getNodeInterfaceByKey(node2, line2); //(11)
				 * NodeInterfaceBean client2Interface =
				 * getPhyInfoService().getNodeInterfaceByKey(node2,
				 * service.getEndInterface());//(12)
				 * 
				 * if(line1Interface != null && client1Interface != null && line2Interface !=
				 * null && client2Interface != null) { SignalFlow startFlow =
				 * getSignalFlow(node1, client1Interface, line1Interface); SignalFlow endFlow =
				 * getSignalFlow(node2, client2Interface, line2Interface);
				 * 
				 * if(startFlow != null && endFlow != null) { if(startFlow.getSignalFlowRole()
				 * != null && endFlow.getSignalFlowRole() != null &&
				 * startFlow.getSignalFlowRole().equals(SignalFlowRole.Main) &&
				 * endFlow.getSignalFlowRole().equals(SignalFlowRole.Main)) { return true; } } }
				 * }
				 */
			}

		}
		return false;
	}

	public LinkedList<LambdaRouteHop> getServiceHops(String lastNodeId, LinkedList<LambdaRoute> lambdaRoutes,
			LambdaDirection direction) {
		LinkedList<LambdaRouteHop> hops = new LinkedList<LambdaRouteHop>();

		boolean protectionFound = false;
		for (LambdaRoute route : lambdaRoutes) {
			Collection<LambdaRouteHop> routeHops = null;
			if (route.getEndNodeId().equals(lastNodeId)) {
				if (direction == LambdaDirection.Main || direction == LambdaDirection.Reverse)
					routeHops = route.getReverseRouteHops().values();
				else if (direction == LambdaDirection.Main_Spare || direction == LambdaDirection.Reverse_Spare) {
					routeHops = route.getProtectReverseRouteHops().values();
					if (routeHops.size() > 0)
						protectionFound = true;
					else
						routeHops = route.getReverseRouteHops().values();
				}
				lastNodeId = route.getStartNodeId();
			} else {
				if (direction == LambdaDirection.Main || direction == LambdaDirection.Reverse)
					routeHops = route.getMainRouteHops().values();
				else if (direction == LambdaDirection.Main_Spare || direction == LambdaDirection.Reverse_Spare) {
					routeHops = route.getProtectMainRouteHops().values();
					if (routeHops.size() > 0)
						protectionFound = true;
					else
						routeHops = route.getReverseRouteHops().values();
				}
				lastNodeId = route.getEndNodeId();
			}
			hops.addAll(routeHops);
		}
		if (!protectionFound && (direction == LambdaDirection.Reverse_Spare || direction == LambdaDirection.Main_Spare))
			return new LinkedList<LambdaRouteHop>();
		return hops;
	}

	public SignalFlow getSignalFlow(Wdm wdm, NodeInterfaceBean client, NodeInterfaceBean line) {
		Map<String, SignalFlow> signalFlows = UcmdbServiceProvider.getInstance().getSignalFlowService()
				.findAllByNodeIdAndVersionId(wdm.getId(), wdm.getVersionId());

		if (wdm != null && signalFlows != null) {
			for (SignalFlow flow : signalFlows.values()) {
				if ((flow.getInterface1Id().equals(client.getId()) && flow.getInterface2Id().equals(line.getId()))
						|| (flow.getInterface2Id().equals(client.getId())
								&& flow.getInterface1Id().equals(line.getId()))) {
					return flow;
				}

			}
		}
		return null;
	}

	public Mask getMask(String versionId, String id) {
		return UcmdbServiceProvider.getInstance().getMaskService().findByVersionIdAndElementId(versionId, id);
	}

	public OspConnectionElement getOspConnectionElement(String versionId, String connectionId) {
		// Copper pair
		try {
			CopperPair copperPair = UcmdbServiceProvider.getInstance().getCopperPairService().loadById(connectionId);
			if (copperPair != null)
				return copperPair;
		} catch (Exception e) {

		}
		// FoStrand
		try {
			FoStrand strand = UcmdbServiceProvider.getInstance().getFoStrandService().loadById(connectionId);
			if (strand != null)
				return strand;
		} catch (Exception e) {
			// TODO: handle exception
		}
		// Coax Pair
		try {
			CoaxPair coaxPair = UcmdbServiceProvider.getInstance().getCoaxPairService().loadById(connectionId);
			if (coaxPair != null)
				return coaxPair;
		} catch (Exception e) {
			// TODO: handle exception
		}
		// MdfPort
		try {
			MdfPort mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(connectionId);
			if (mdfPort != null)
				return mdfPort;

		} catch (Exception e) {
			// TODO: handle exception
		}
		// OdfPort
		try {
			OdfPort odfPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(connectionId);
			if (odfPort != null)
				return odfPort;
		} catch (Exception e) {
			// TODO: handle exception
		}
		// Node interface wdm
		try {
			NodeInterfaceBean port = null;
			if (!connectionId.contains("-")) {

				return UcmdbServiceProvider.getInstance().getNodeInterfaceService().loadById(connectionId);

			} else {
				String[] ids;
				ids = connectionId.split("-");
				InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.loadById(ids[0]);
				port = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getAllInterfacesMap(networkElement.getId(), networkElement.getNodeType(),
								networkElement.getVersionId())
						.get(ids[1]);

			}
			if (port != null) {
				return port.getNptView();
			}
		} catch (Exception e) {

		}
		return null;

	}

	@Transactional(readOnly = true)
	public OspConnectionElement getOspConnectionElement(String versionId, String connectionId,
			OspConnectionNodeType nodeType) {

		switch (nodeType) {
		case CopperPair:
			// Copper pair
			try {
				CopperPair copperPair = UcmdbServiceProvider.getInstance().getCopperPairService()
						.loadById(connectionId);
				if (copperPair != null)
					return copperPair;
			} catch (Exception e) {

			}
			break;
		case CoaxPair:
			// Coax Pair
			try {
				CoaxPair coaxPair = UcmdbServiceProvider.getInstance().getCoaxPairService().loadById(connectionId);
				if (coaxPair != null)
					return coaxPair;
			} catch (Exception e) {
				// TODO: handle exception
			}

			break;

		case MdfPort:
			// MdfPort
			try {
				MdfPort mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(connectionId);
				if (mdfPort != null)
					return mdfPort;

			} catch (Exception e) {
				// TODO: handle exception
			}
			break;

		case OdfPort:
			// OdfPort
			try {
				OdfPort odfPort = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(connectionId);
				if (odfPort != null)
					return odfPort;
			} catch (Exception e) {
				// TODO: handle exception
			}
			break;

		case NodeInterface:

			// Node interface wdm
			try {
				NodeInterfaceBean port = null;
				if (!connectionId.contains("-")) {

					return UcmdbServiceProvider.getInstance().getNodeInterfaceService().loadById(connectionId);

				} else {
					String[] ids;
					ids = connectionId.split("-");
					InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
							.loadById(ids[0]);
					port = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
							.getAllInterfacesMap(networkElement.getId(), networkElement.getNodeType(),
									networkElement.getVersionId())
							.get(ids[1]);

				}
				if (port != null) {
					return port.getNptView();
				}
			} catch (Exception e) {

			}
			break;

		case FoStrand:
			// FoStrand
			try {
				FoStrand strand = UcmdbServiceProvider.getInstance().getFoStrandService().loadById(connectionId);
				if (strand != null)
					return strand;
			} catch (Exception e) {
				// TODO: handle exception
			}
			break;

		default:

			break;
		}

		return null;

	}

	public SpliceModule getSpliceModule(String versionId, String id) {
		if (id == null)
			return null;
		return UcmdbServiceProvider.getInstance().getSpliceModuleService().findByVersionIdAndElementId(versionId, id);
	}

	public void updateOspConnectionElement(String versionId, OspConnectionElement element,
			OspConnectionNodeType elementType) {
		// TODO Auto-generated method stub

	}

	public List<OspConnectionNodeDto> getFreeOspPorts(String nodeId, PossibleNodeType nodeType, String versionId) {

		InvNetworkElement ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
		Set<String> usedPorts = getUsedPorts(ne.getId(), ne.getVersionId());

		if (PossibleNodeType.MDF.equals(ne.getNodeType()))
			return getCopperPorts(ne, usedPorts);
		else if (PossibleNodeType.ODF.equals(ne.getNodeType()))
			return getFiberPorts(ne, usedPorts);
		else
			return getActivePorts(ne, usedPorts);

	}

	/**
	 * 
	 * @param ne
	 * @return return the used ports ids in osp connections
	 */
	private Set<String> getUsedPorts(String nodeId, String versionId) {

		Set<String> usedPorts = Collections.emptySet();
		if (nodeId != null) {
			{
				Collection<OspConnection> exisitingConnections = getOspConnectionByNode1OrNode2(versionId, nodeId);

				if (exisitingConnections != null && !exisitingConnections.isEmpty())
					usedPorts = exisitingConnections.stream()
							.map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id() : o.getElement2Id())
							.collect(Collectors.toSet());
			}
		}
		return usedPorts;
	}

	public List<OspConnectionNodeDto> getFreeOspEndPorts(String nodeId, PossibleNodeType nodeType, String versionId) {

		if (PossibleNodeType.FoCable.equals(nodeType)) {

			return UcmdbServiceProvider.getInstance().getFoStrandService().findFreeByNodeId(nodeId, versionId);
		} else if (PossibleNodeType.CopperCable.equals(nodeType)) {
			return UcmdbServiceProvider.getInstance().getCopperPairService().findFreeByNodeId(nodeId, versionId);
		} else if (PossibleNodeType.COAX_CABLE.equals(nodeType)) {
			return UcmdbServiceProvider.getInstance().getCoaxPairService().findFreeByNodeId(nodeId, versionId);
		} else {
			return getFreeOspPorts(nodeId, nodeType, versionId);
		}

	}

	private List<OspConnectionNodeDto> getActivePorts(InvNetworkElement ne, Set<String> usedPorts) {
		List<OspConnectionNodeDto> freePorts = new ArrayList<OspConnectionNodeDto>();
		Map<String, NodeInterfaceBean> interfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getAllInterfacesMap(ne.getId(), ne.getNodeType(), ne.getVersionId());
		for (NodeInterfaceBean port : interfaces.values()) {
			if (!usedPorts.contains(port.getId()))
				;
			{
				OspConnectionNodeDto connectionNodeDto = new OspConnectionNodeDto(port);
				connectionNodeDto.setId(ne.getId() + "-" + port.getKey());
				freePorts.add(connectionNodeDto);
			}

		}
		return freePorts;
	}

	private List<OspConnectionNodeDto> getFiberPorts(InvNetworkElement ne, Set<String> usedPorts) {
		Collection<OdfPort> odfPorts = UcmdbServiceProvider.getInstance().getOdfPortService()
				.findFreeByNodeId(ne.getId(), ne.getVersionId());
		Map<String, InvFiberDistributionFrameMagazine> magazines = UcmdbServiceProvider.getInstance()
				.getInvFiberDistributionFrameMagazineService()
				.findAnyMatching(
						QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.odfId.eq(ne.getId()))
				.stream().collect(Collectors.toMap(InvFiberDistributionFrameMagazine::getId, Function.identity()));

		List<OspConnectionNodeDto> freePorts = new ArrayList<OspConnectionNodeDto>();
		for (OdfPort odfPort : odfPorts) {
			if (!usedPorts.contains(odfPort.getId())) {
				freePorts.add(
						new OspConnectionNodeDto(odfPort, magazines.get(odfPort.getMagazine()).getOdfCabinetName()));
			}
		}
		return freePorts;
	}

	private List<OspConnectionNodeDto> getCopperPorts(InvNetworkElement ne, Set<String> usedPorts) {
		Collection<MdfPort> mdfPorts = UcmdbServiceProvider.getInstance().getMdfPortService()
				.findFreeByNodeId(ne.getId(), ne.getVersionId());
		Map<String, InvMdfMagazine> magazines = UcmdbServiceProvider.getInstance().getInvMdfMagazineService()
				.findAnyMatching(QInvMdfMagazine.invMdfMagazine.nodeId.eq(ne.getId())).stream()
				.collect(Collectors.toMap(InvMdfMagazine::getId, Function.identity()));
		List<OspConnectionNodeDto> freePorts = new ArrayList<OspConnectionNodeDto>();
		for (MdfPort port : mdfPorts) {
			if (!usedPorts.contains(port.getId())) {
				freePorts.add(new OspConnectionNodeDto(port, magazines.get(port.getMagazine()).getCabinetName()));
			}
		}
		return freePorts;
	}

	public Map<String, CoaxPair> getCoaxPairsBelongToSite(String versionId, String siteId, String nodeId) {

		Map<String, CoaxPair> coaxPairs = new HashMap<String, CoaxPair>();

		Collection<CoaxCable> cables = getCoaxCablesPassingBySite(versionId, siteId);

		for (CoaxCable cable : cables) {
			String cableId = cable.getId();

			boolean isBack = false;
			boolean isFront = false;

			Set<Site> sites = getCoaxCableSites(versionId, cableId);

			Site site1 = (Site) sites.toArray()[0];
			Site site2 = (Site) sites.toArray()[1];

			if (site1.getID_NPT().equals(siteId))
				isBack = true;
			if (site2.getID_NPT().equals(siteId))
				isFront = true;

			Collection<CoaxPair> pairs = getCoaxPairsForCoaxCable(versionId, cableId);

			for (CoaxPair pair : pairs) {
				if (isBack) {
					if (pair.getBackConnection() == null) {
						coaxPairs.put(pair.getId(), pair);
						continue;
					} else {
						OspConnection ospConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
								.loadById(pair.getBackConnectionId());
						if (ospConnection.getNodeId().equals(nodeId)) {
							coaxPairs.put(pair.getId(), pair);
							continue;
						}
					}
				}

				if (isFront) {
					if (pair.getFrontConnection() == null) {
						coaxPairs.put(pair.getId(), pair);
						continue;
					} else {
						OspConnection ospConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
								.loadById(pair.getFrontConnectionId());

						if (ospConnection.getNodeId().equals(nodeId)) {
							coaxPairs.put(pair.getId(), pair);
							continue;
						}
					}
				}
			}

		}
		return coaxPairs;

	}

	public Collection<CoaxCable> getCoaxCablesPassingBySite(String versionId, String siteId) {

		return getJPAQueryFactory().select(QCoaxCable.coaxCable).from(QCoaxCable.coaxCable)
				.innerJoin(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping)
				.on(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.coaxCable.eq(QCoaxCable.coaxCable.id))
				.innerJoin(QOspPathway.ospPathway)
				.on(QOspPathway.ospPathway.id.eq(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.ospPathway))
				.where(QOspPathway.ospPathway.site1Id.eq(siteId).or(QOspPathway.ospPathway.site2Id.eq(siteId))).fetch();
	}

	public Set<Site> getCoaxCableSites(String versionId, String cableId) {

		String site1Id = null;
		String site2Id = null;
		LinkedHashSet<Site> site1And2 = new LinkedHashSet<Site>();

		CoaxCable cable = null;

		cable = UcmdbServiceProvider.getInstance().getCoaxCableService().loadById(cableId);

		if (cable != null) {
			LinkedHashSet<String> siteIds = new LinkedHashSet<String>();

			for (OspPathway ospPathway : UcmdbServiceProvider.getInstance().getOspPathwayService()
					.findByCoaxCable(cableId, versionId)) {
				siteIds.add(ospPathway.getSite1Id());
				siteIds.add(ospPathway.getSite2Id());
			}

			boolean foundFirst = false;
			for (String id : siteIds) {
				int count = 0;
				for (OspPathway ospPathway : UcmdbServiceProvider.getInstance().getOspPathwayService()
						.findByCoaxCable(cableId, versionId)) {
					if (ospPathway.getSite1Id().equals(id) || ospPathway.getSite2Id().equals(id)) {
						count++;
					}
				}

				if (count == 1 && foundFirst) {
					site2Id = id;
					break;
				}
				if (count == 1 && !foundFirst) {
					site1Id = id;
					foundFirst = true;
				}

			}
			site1And2.add(getSite(versionId, site1Id));
			site1And2.add(getSite(versionId, site2Id));
		}
		return site1And2;
	}

	public Collection<CoaxPair> getCoaxPairsForCoaxCable(String versionId, String id) {
		if (id == null)
			return new ArrayList<>();

		return getJPAQueryFactory().select(QCoaxPair.coaxPair).from(QCoaxPair.coaxPair)
				.innerJoin(QCoaxSubUnit.coaxSubUnit).on(QCoaxSubUnit.coaxSubUnit.id.eq(QCoaxPair.coaxPair.cableTube))
				.where(QCoaxSubUnit.coaxSubUnit.cable.eq(id)).fetch();

	}

	public Map<String, CopperPair> getCopperPairsBelongToSite(String versionId, String siteId, String nodeId) {

		Map<String, CopperPair> copperPairs = new HashMap<String, CopperPair>();

		Collection<CopperCable> cables = getCopperCablesPassingBySite(versionId, siteId);

		for (CopperCable cable : cables) {
			String cableId = cable.getId();

			boolean isBack = false;
			boolean isFront = false;

			List<Site> sites = getCopperCableSites(versionId, cableId);

			Site site1 = (Site) sites.toArray()[0];
			Site site2 = (Site) sites.toArray()[1];

			if (site1.getID_NPT().equals(siteId))
				isBack = true;
			if (site2.getID_NPT().equals(siteId))
				isFront = true;

			Collection<CopperPair> pairs = getCopperPairsForCopperCable(versionId, cableId);

			for (CopperPair pair : pairs) {
				if (isBack) {
					if (pair.getBackConnection() == null) {
						copperPairs.put(pair.getId(), pair);
						continue;
					} else {
						OspConnection ospConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
								.loadById(pair.getBackConnectionId());
						if (ospConnection.getNodeId().equals(nodeId)) {
							copperPairs.put(pair.getId(), pair);
							continue;
						}
					}
				}

				if (isFront) {
					if (pair.getFrontConnection() == null) {
						copperPairs.put(pair.getId(), pair);
						continue;
					} else {
						OspConnection ospConnection = UcmdbServiceProvider.getInstance().getOspConnectionService()
								.loadById(pair.getBackConnectionId());
						if (ospConnection.getNodeId().equals(nodeId)) {
							copperPairs.put(pair.getId(), pair);
							continue;
						}
					}
				}
			}

		}
		return copperPairs;
	}

	public Collection<CopperCable> getCopperCablesPassingBySite(String versionId, String siteId) {

		return getJPAQueryFactory().select(QCopperCable.copperCable).from(QCopperCable.copperCable)
				.innerJoin(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping)
				.on(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.copperCable
						.eq(QCopperCable.copperCable.id))
				.innerJoin(QOspPathway.ospPathway)
				.on(QOspPathway.ospPathway.id
						.eq(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.ospPathway))
				.where(QOspPathway.ospPathway.site1Id.eq(siteId).or(QOspPathway.ospPathway.site2Id.eq(siteId))).fetch();

	}

	public List<Site> getCopperCableSites(String versionId, String cableId) {

		String site1Id = null;
		String site2Id = null;
		List<Site> site1And2 = new ArrayList<Site>();

		CopperCable cable = null;

		cable = UcmdbServiceProvider.getInstance().getCopperCableService().loadById(cableId);

		if (cable != null) {
			LinkedHashSet<String> siteIds = new LinkedHashSet<String>();

			if (UcmdbServiceProvider.getInstance().getCableToOspPathwayMappingService().countAnyMatching(
					QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.copperCable.eq(cableId)) == 1) {
				OspPathway ospPathway = UcmdbServiceProvider.getInstance().getOspPathwayService()
						.findByCopperCable(cableId, versionId).get(0);
				site1And2.add(getSite(versionId, ospPathway.getSite1Id()));
				site1And2.add(getSite(versionId, ospPathway.getSite2Id()));
				return site1And2;
			}

			Set<String> ignoredPathways = new HashSet<String>();
			for (OspPathway ospPathway : UcmdbServiceProvider.getInstance().getOspPathwayService()
					.findByCopperCable(cableId, versionId)) {
				if (ospPathway.getSite1Id().equals(ospPathway.getSite2Id())) {
					ignoredPathways.add(ospPathway.getId());
					continue;
				}
				siteIds.add(ospPathway.getSite1Id());
				siteIds.add(ospPathway.getSite2Id());
			}

			boolean foundFirst = false;
			for (String id : siteIds) {
				int count = 0;
				Set<String> ospPathwaysIds = new HashSet<String>();
				for (OspPathway ospPathway : UcmdbServiceProvider.getInstance().getOspPathwayService()
						.findByCopperCable(cableId, versionId)) {
					if (!ignoredPathways.contains(ospPathway.getId()) && !ospPathwaysIds.contains(ospPathway.getId())
							&& (ospPathway.getSite1Id().equals(id) || ospPathway.getSite2Id().equals(id))) {
						ospPathwaysIds.add(ospPathway.getId());
						count++;
					}
				}

				if (count == 1 && foundFirst) {
					site2Id = id;
					break;
				}
				if (count == 1 && !foundFirst) {
					site1Id = id;
					foundFirst = true;
				}

			}
			site1And2.add(getSite(versionId, site1Id));
			site1And2.add(getSite(versionId, site2Id));
		}
		return site1And2;
	}

	public Collection<CopperPair> getCopperPairsForCopperCable(String versionId, String id) {
		if (id == null)
			return new ArrayList<>();
		return getJPAQueryFactory().select(QCopperPair.copperPair).from(QCopperPair.copperPair)
				.innerJoin(QCopperSubUnit.copperSubUnit)
				.on(QCopperSubUnit.copperSubUnit.id.eq(QCopperPair.copperPair.cableTube))
				.where(QCopperSubUnit.copperSubUnit.cable.eq(id)).fetch();
	}

	public Collection<FoCable> getFoCablesPassingBySite(String versionId, String siteId) {
		return getJPAQueryFactory().select(QFoCable.foCable).from(QFoCable.foCable)
				.innerJoin(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping)
				.on(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.foCable.eq(QFoCable.foCable.id))
				.innerJoin(QOspPathway.ospPathway)
				.on(QOspPathway.ospPathway.id.eq(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.ospPathway))
				.where(QOspPathway.ospPathway.site1Id.eq(siteId).or(QOspPathway.ospPathway.site2Id.eq(siteId))).fetch();
	}

	public Collection<OspConnectionNodeDto> getFreeOspEndPortsForMdfAndOdf(String nodeId, PossibleNodeType destNodeType,
			PossibleNodeType mdfOdfType, String versionId) {

		if (PossibleNodeType.FoCable.equals(destNodeType)) {

			return UcmdbServiceProvider.getInstance().getFoStrandService().findFreeByNodeId(nodeId, versionId);
		} else if (PossibleNodeType.CopperCable.equals(destNodeType)) {
			return UcmdbServiceProvider.getInstance().getCopperPairService().findFreeByNodeId(nodeId, versionId);
		} else if (PossibleNodeType.COAX_CABLE.equals(destNodeType)) {
			return UcmdbServiceProvider.getInstance().getCoaxPairService().findFreeByNodeId(nodeId, versionId);
		} else {

			// ports
			List<OspConnectionNodeDto> connectionNodeDtos = getFreeOspPorts(nodeId, destNodeType, versionId);

			if (PossibleNodeType.MDF.equals(destNodeType) || PossibleNodeType.ODF.equals(destNodeType))
				return connectionNodeDtos;
			else {
				if (PossibleNodeType.ODF.equals(mdfOdfType)) {
					Set<String> usedPorts = getUsedPorts(nodeId, versionId);

					List<OspConnectionNodeDto> freePorts = new ArrayList<OspConnectionNodeDto>();
					Map<String, NodeInterfaceBean> interfaces = UcmdbServiceProvider.getInstance()
							.getNodeInterfaceService().getAllInterfacesMap(nodeId, destNodeType, versionId);
					for (NodeInterfaceBean nodeinterface : interfaces.values()) {

						BoardTypePort boardTypePort = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getBoardTypePort(nodeinterface);
						boolean isWdmInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.isNodeInterfaceCompatibleWithWDM(nodeinterface);
						boolean isFiberMeduimPort = boardTypePort != null
								&& PortMeduimType.FiberOptic.equals(boardTypePort.getPortMeduimType());
						if ((isFiberMeduimPort || isWdmInterface || NodeInterfaceType
								.validateODfPort(nodeinterface.getInterfaceType(), nodeinterface.getTechnologies())))

						{
							OspConnectionNodeDto connectionNodeDto = new OspConnectionNodeDto(nodeinterface);
							connectionNodeDto.setId(nodeId + "-" + nodeinterface.getKey());
							freePorts.add(connectionNodeDto);
						}

					}
					return freePorts;
				} else if (PossibleNodeType.MDF.equals(mdfOdfType)) {
					Set<String> usedPorts = getUsedPorts(nodeId, versionId);

					List<OspConnectionNodeDto> freePorts = new ArrayList<OspConnectionNodeDto>();
					Map<String, NodeInterfaceBean> interfaces = UcmdbServiceProvider.getInstance()
							.getNodeInterfaceService().getAllInterfacesMap(nodeId, destNodeType, versionId);
					for (NodeInterfaceBean nodeinterface : interfaces.values()) {

						BoardTypePort boardTypePort = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
								.getBoardTypePort(nodeinterface);
						boolean isElectricalMeduimPort = boardTypePort != null && (PortMeduimType.Electrical
								.equals(boardTypePort.getPortMeduimType())
								|| PortMeduimType.Electrical_FiberOptic.equals(boardTypePort.getPortMeduimType()));

						if ((isElectricalMeduimPort || NodeInterfaceType
								.validateMDFPort(nodeinterface.getInterfaceType(), nodeinterface.getTechnologies())))

						{
							OspConnectionNodeDto connectionNodeDto = new OspConnectionNodeDto(nodeinterface);
							connectionNodeDto.setId(nodeId + "-" + nodeinterface.getKey());
							freePorts.add(connectionNodeDto);
						}

					}
					return freePorts;
				}
			}
			return connectionNodeDtos;
		}
	}

	public List<OspConnection> getOspConnectionBySpliceModuleId(String versionId, String spliceModuleId) {
		SpliceModule spliceModule = getSpliceModule(versionId, spliceModuleId);
		if (spliceModule != null)
			return UcmdbServiceProvider.getInstance().getOspConnectionService()
					.findAnyMatching(QOspConnection.ospConnection.nodeId.eq(spliceModuleId)
							.or(QOspConnection.ospConnection.node2Id.eq(spliceModuleId)));
		return null;
	}

	public CoaxSubUnit getCoaxSubUnitById(String versionId, String ospConnectionNodeId) {
		return UcmdbServiceProvider.getInstance().getCoaxSubUnitService().loadById(ospConnectionNodeId);
	}

	public FoCable getFoCable(String versionId, String ospConnectionNodeId) {
		return UcmdbServiceProvider.getInstance().getFoCableService().findByVersionIdAndElementId(versionId,
				ospConnectionNodeId);
	}

	public Collection<CoaxPair> getCoaxPairsForSubUnit(String versionId, String id) {
		if (id == null)
			return new ArrayList<>();

		return getJPAQueryFactory().select(QCoaxPair.coaxPair).from(QCoaxPair.coaxPair)
				.innerJoin(QCoaxSubUnit.coaxSubUnit).on(QCoaxSubUnit.coaxSubUnit.id.eq(QCoaxPair.coaxPair.cableTube))
				.where(QCoaxSubUnit.coaxSubUnit.id.eq(id)).fetch();
	}

	public CoaxCable getCoaxCable(String versionId, String ospConnectionNodeId) {
		return UcmdbServiceProvider.getInstance().getCoaxCableService().loadById(ospConnectionNodeId);
	}

	public Collection<CopperPair> getCopperPairsForSubUnit(String versionId, String id) {
		if (id == null)
			return new ArrayList<>();
		return getJPAQueryFactory().select(QCopperPair.copperPair).from(QCopperPair.copperPair)
				.innerJoin(QCopperSubUnit.copperSubUnit)
				.on(QCopperSubUnit.copperSubUnit.id.eq(QCopperPair.copperPair.cableTube))
				.where(QCopperSubUnit.copperSubUnit.id.eq(id)).fetch();
	}

	public Collection<FoStrand> getFoStrandsForTube(String versionId, String id) {
		return getJPAQueryFactory().select(QFoStrand.foStrand).from(QFoStrand.foStrand)
				.innerJoin(QFoBufferTube.foBufferTube)
				.on(QFoBufferTube.foBufferTube.id.eq(QFoStrand.foStrand.cableTube))
				.where(QFoBufferTube.foBufferTube.id.eq(id)).fetch();
	}

	public FoBufferTube getFoBufferTube(String versionId, String ospConnectionNodeId) {
		return UcmdbServiceProvider.getInstance().getFoBufferTubeService().loadById(ospConnectionNodeId);
	}

	public CopperCable getCopperCable(String versionId, String ospConnectionNodeId) {
		return UcmdbServiceProvider.getInstance().getCopperCableService().loadById(ospConnectionNodeId);
	}

	public CopperSubUnit getCopperSubUnitById(String versionId, String ospConnectionNodeId) {
		return UcmdbServiceProvider.getInstance().getCopperSubUnitService().loadById(ospConnectionNodeId);
	}

	public Collection<FoStrand> getFoStrandsForCable(String versionId, String id) {
		return getJPAQueryFactory().select(QFoStrand.foStrand).from(QFoStrand.foStrand)
				.innerJoin(QFoBufferTube.foBufferTube)
				.on(QFoBufferTube.foBufferTube.id.eq(QFoStrand.foStrand.cableTube))
				.where(QFoBufferTube.foBufferTube.cable.eq(id)).fetch();
	}

	public Iterable<OspConnection> getOspConnections(String versionId) {
		return UcmdbServiceProvider.getInstance().getOspConnectionService().findAnyMatching();
	}

	public String getOspConnectionElementDescirption(String versionId, String ospConnectionId) throws UcmdbException {
		String description = "";

		OspConnectionElement element = getOspConnectionElement(versionId, ospConnectionId);

		if (element == null) {
			getLogger().error("Object With Id :" + ospConnectionId + " Not Found");
			throw new UcmdbException("Object Not Found");
		}

		if (element instanceof OdfPort) {
			OdfPort odfPort = (OdfPort) element;
			InvFiberDistributionFrameMagazine odfMagazine = UcmdbServiceProvider.getInstance()
					.getInvFiberDistributionFrameMagazineService().loadById(odfPort.getMagazine());
			String odfId = odfMagazine.getOdfId();
			if (odfId != null) {
				Odf odf = getOdf(versionId, odfId);

				if (odf == null) {
					getLogger().error("ODF With Id :" + odfId + " Not Found");
					throw new UcmdbException("Object Not Found");
				}

				description = odf.getName() + " / " + odfMagazine.getOdfCabinetName() + " / " + odfMagazine.getName()
						+ " / "
						+ (odfPort.getPortName() != null && !odfPort.getPortName().isEmpty() ? odfPort.getPortName()
								: odfPort.getKey());
			}
		} else if (element instanceof MdfPort) {
			MdfPort mdfPort = (MdfPort) element;
			InvMdfMagazine mdfMagazine = UcmdbServiceProvider.getInstance().getInvMdfMagazineService()
					.loadById(mdfPort.getMagazine());
			String mdfId = mdfMagazine.getNodeId();

			if (mdfId != null) {
				Mdf mdf = getMdf(versionId, mdfId);

				if (mdf == null) {
					getLogger().error("ODF With Id :" + mdfId + " Not Found");
					throw new UcmdbException("Object Not Found");
				}

				description = mdf.getName() + " / " + mdfMagazine.getCabinetName() + " / " + mdfMagazine.getName()
						+ " / "
						+ (mdfPort.getPortName() != null && !mdfPort.getPortName().isEmpty() ? mdfPort.getPortName()
								: mdfPort.getKey());
			}
		} else
			description = element.getConnectionDescription();

		return description;
	}

	public Mdf getMdf(String versionId, String mdfId) {
		return UcmdbServiceProvider.getInstance().getMdfService().findByVersionIdAndElementId(versionId, mdfId);
	}

	public Odf getOdf(String versionId, String odfId) {
		return UcmdbServiceProvider.getInstance().getOdfService().findByVersionIdAndElementId(versionId, odfId);
	}

	public String getPairSite(String port1Id, String versionId) {

		String siteId = null;
		if (port1Id != null) {
			SpliceModule spliceModule = getSpliceModule(versionId, port1Id);

			if (spliceModule != null)
				return spliceModule.getSiteId();
			else {
				Odf odf = getOdf(versionId, port1Id);

				if (odf != null)
					return odf.getSite();
				else {
					Mdf mdf = getMdf(versionId, port1Id);

					if (mdf != null)
						return mdf.getSite();

					else {
						TelecomNodeBean<?> node = getTelecomNode(versionId, port1Id);

						if (node != null)
							return node.getSite();
					}
				}
			}
		}
		return siteId;
	}

	public TelecomNodeBean<?> getTelecomNode(String versionId, String nodeID) {
		return getTelecomNode(versionId, nodeID, false);
	}

	public TelecomNodeBean getTelecomNode(String versionId, String nodeID, boolean excludeDdf) {

		TelecomNodeBean node;

		if (nodeID == null || nodeID.trim().isEmpty())
			return null;

		if ((node = getIdu(versionId, nodeID)) != null)
			return node;
		if ((node = getAdm(versionId, nodeID)) != null)
			return node;
		if ((node = getWdm(versionId, nodeID)) != null)
			return node;

		if ((node = getDxx(versionId, nodeID)) != null)
			return node;
		if ((node = getNodeB(versionId, nodeID)) != null)
			return node;
		if ((node = getRnc(versionId, nodeID)) != null)
			return node;
		if ((node = getAtmSwitch(versionId, nodeID)) != null)
			return node;
		if ((node = getMask(versionId, nodeID)) != null)
			return node;
		if ((node = getRouter(versionId, nodeID)) != null)
			return node;
		if ((node = getEthernetSwitch(versionId, nodeID)) != null)
			return node;
		if ((node = getSmartExtension(versionId, nodeID)) != null)
			return node;
		if ((node = getTrau(versionId, nodeID)) != null)
			return node;
		if ((node = getMfs(versionId, nodeID)) != null)
			return node;
		if ((node = getGgsn(versionId, nodeID)) != null)
			return node;
		if ((node = getSgsn(versionId, nodeID)) != null)
			return node;
		if ((node = getMsc(versionId, nodeID)) != null)
			return node;
		if ((node = getMss(versionId, nodeID)) != null)
			return node;
		if ((node = getMgw(versionId, nodeID)) != null)
			return node;
		if ((node = getBsc(versionId, nodeID)) != null)
			return node;
		if ((node = getBts(versionId, nodeID)) != null)
			return node;
		if ((node = getMiscTraffic(versionId, nodeID)) != null)
			return node;
		if ((node = getOdf(versionId, nodeID)) != null)
			return node;
		if ((node = getRsvpById(versionId, nodeID)) != null)
			return node;
		if ((node = getCircuitTrafficById(versionId, nodeID)) != null)
			return node;
		if ((node = getCircuitsById(versionId, nodeID)) != null)
			return node;
		if((node = getBtsPieceById(nodeID)) != null)
			return node;
		if ((node = getCircuitTrafficDestinationById(versionId, nodeID)) != null)
			return node;
		if ((node = getRsvpDestById(versionId, nodeID)) != null)
			return node;
		if ((node = getBattery(versionId, nodeID)) != null)
			return node;
		if ((node = getGenerator(versionId, nodeID)) != null)
			return node;
		if ((node = getRanBs(versionId, nodeID)) != null)
			return node;
		if ((node = getOpticalSplitter(versionId, nodeID)) != null)
			return node;
		if ((node = getMultiTechnologyAccess(versionId, nodeID)) != null)
			return node;
		if ((node = getMdu(versionId, nodeID)) != null)
			return node;
		if ((node = getONT(versionId, nodeID)) != null)
			return node;
		if ((node = getMdf(versionId, nodeID)) != null)
			return node;
		if ((node = getENodeB(versionId, nodeID)) != null)
			return node;
		if ((node = getMme(versionId, nodeID)) != null)
			return node;
		if ((node = getSgw(versionId, nodeID)) != null)
			return node;
		if ((node = getCoreElement(versionId, nodeID)) != null)
			return node;
		if ((node = getSRanController(versionId, nodeID)) != null)
			return node;
		if ((node = getHlr(versionId, nodeID)) != null)
			return node;
		if ((node = getCgp(versionId, nodeID)) != null)
			return node;
		if ((node = getIpclk(versionId, nodeID)) != null)
			return node;
		if ((node = getHss(versionId, nodeID)) != null)
			return node;
		if ((node = getPgw(versionId, nodeID)) != null)
			return node;
		if ((node = getCloudById(versionId, nodeID)) != null)
			return node;
		if ((node = getXDSLSplitterById(versionId, nodeID)) != null)
			return node;
		if ((node = getXDSLBoxBeanById(versionId, nodeID)) != null)
			return node;
		if ((node = getONT(versionId, nodeID)) != null)
			return node;

		return null;
	}

	private XDSLBox getXDSLBoxBeanById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getXdslBoxService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private XDSLSplitter getXDSLSplitterById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getXdslSplitterService().findByVersionIdAndElementId(versionId,
				nodeID);
	}

	private Cloud getCloudById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCloudService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Pgw getPgw(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getPgwService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Hss getHss(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getHssService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Ipclk getIpclk(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getIpclkService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Hlr getHlr(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getHlrService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Cgp getCgp(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCgpService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private SRanController getSRanController(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getSRanControllerService().findByVersionIdAndElementId(versionId,
				nodeID);
	}

	private SGW getSgw(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getSGWService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private CoreElement getCoreElement(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCoreElementService().findByVersionIdAndElementId(versionId,
				nodeID);
	}

	private MME getMme(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getMmeService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private OpticalSplitter getOpticalSplitter(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getOpticalSplitterService().findByVersionIdAndElementId(versionId,
				nodeID);
	}

	private RanBsNode getRanBs(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getRanBsNodeService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Generator getGenerator(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getGeneratorService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private Battery getBattery(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getBatteryService().findByVersionIdAndElementId(versionId, nodeID);
	}

	private RsvpDestination getRsvpDestById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getRsvpDestinationService().findByVersionIdAndElementId(versionId,
				nodeID);

	}

	private CircuitTrafficDestination getCircuitTrafficDestinationById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCircuitTrafficDestinationService()
				.findByVersionIdAndElementId(versionId, nodeID);

	}

	private Circuit getCircuitsById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCircuitService().findByVersionIdAndElementId(versionId, nodeID);

	}
	
	private BtsPiece getBtsPieceById(String nodeID) {
		BtsPiece btsPiece = null;
		Bts bts = null;
		InvNetworkElement networkElement = null;
		if(nodeID != null) {
			networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeID);
			
			if(networkElement != null ) {
				PossibleNodeType nodeType = networkElement.getNodeType();
				PossibleNodeType btsNode = PossibleNodeType.BTS;
				if(nodeType==btsNode)
				bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(nodeID);
			}
			if(bts != null)
			btsPiece = UcmdbServiceProvider.getInstance().getBtsPieceService()
					.findAnyMatching(QBtsPiece.btsPiece.bts.eq(bts.getId()))
					.stream().findFirst().orElse(null);
			if(btsPiece != null)
				return btsPiece;
		}
			
		return null;
	}

	private CircuitTraffic getCircuitTrafficById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCircuitTrafficService().findByVersionIdAndId(versionId, nodeID);

	}

	private Rsvp getRsvpById(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getRsvpService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private MiscTraffic getMiscTraffic(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getMiscTrafficService().findByVersionIdAndElementId(versionId,
				nodeID);

	}

	private Bsc getBsc(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getBscService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Mgw getMgw(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getMgwService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Mss getMss(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getMssService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Sgsn getSgsn(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getSgsnService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Ggsn getGgsn(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getGgsnService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Trau getTrau(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getTrauService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private AtmSwitch getAtmSwitch(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getAtmSwitchService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Rnc getRnc(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getRncService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Dxx getDxx(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getDxxService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Idu getIdu(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getIduService().findByVersionIdAndElementId(versionId, nodeID);

	}

	public Collection<Site> getFoStrandSites(String versionId, FoStrand strand) {
		return getJPAQueryFactory().select(QSite.site).from(QSite.site).innerJoin(QOspPathway.ospPathway)
				.on(QSite.site.id.eq(QOspPathway.ospPathway.site1Id)
						.or(QSite.site.id.eq(QOspPathway.ospPathway.site2Id)))
				.innerJoin(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping)
				.on(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.ospPathway.eq(QOspPathway.ospPathway.id))
				.innerJoin(QFoCable.foCable)
				.on(QFoCable.foCable.id.eq(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.foCable))
				.innerJoin(QFoBufferTube.foBufferTube).on(QFoBufferTube.foBufferTube.cable.eq(QFoCable.foCable.id))
				.innerJoin(QFoStrand.foStrand).on(QFoStrand.foStrand.cableTube.eq(QFoBufferTube.foBufferTube.id))
				.where(QFoStrand.foStrand.id.eq(strand.getId()).and(QFoCable.foCable.versionId.eq(versionId))).fetch();
	}

	@ToBeImplemented
	public boolean isHoldingCircuitTraffic(String versionId, String nodeInterfaceId) {
		/*
		 * if(nodeInterfaceId == null) return false; NodeInterfaceBean nodeInterfaceBean
		 * = getNodeInterfaceBean(versionId, nodeInterfaceId); if(nodeInterfaceBean ==
		 * null) return false; if(nodeInterfaceBean.getBoardBean() != null)
		 * if(nodeInterfaceBean.getBoardBean().getNode() != null) { TelecomNodeBean<?>
		 * nodeBean = nodeInterfaceBean.getBoardBean().getNode(); Map<String,
		 * Set<CircuitTraffic>> nodeCircuits =
		 * getReservedInterfacesForCircuits(versionId, nodeBean.getID_NPT());
		 * if(nodeCircuits.get(nodeInterfaceBean.getKey()) != null) return true; }
		 */
		return false;
	}

	public TelecomNodeBean<?> getTelecomNodeByNodeTypeAndObjectId(String nodeTypeValue, String objectId,
			String versionId) {
		TelecomNodeBean<?> telNode = null;
		PossibleNodeType nodeType = PossibleNodeType.valueOfType(nodeTypeValue);
		if (nodeType == null)
			return null;
		if (nodeType.equals(PossibleNodeType.BTS))
			telNode = UcmdbServiceProvider.getInstance().getBtsService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.BSC))
			telNode = UcmdbServiceProvider.getInstance().getBscService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.NodeB))
			telNode = UcmdbServiceProvider.getInstance().getNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.RNC))
			telNode = UcmdbServiceProvider.getInstance().getRncService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.Router))
			telNode = UcmdbServiceProvider.getInstance().getRouterService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.EthernetSwitch))
			telNode = UcmdbServiceProvider.getInstance().getEthernetSwitchService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.ADM))
			telNode = UcmdbServiceProvider.getInstance().getAdmService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.BATTERY))
			telNode = UcmdbServiceProvider.getInstance().getBatteryService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.GENERATOR))
			telNode = UcmdbServiceProvider.getInstance().getGeneratorService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.WDM))
			telNode = UcmdbServiceProvider.getInstance().getWdmService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.ATMSwitch))
			telNode = UcmdbServiceProvider.getInstance().getAtmSwitchService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.IDU))
			telNode = UcmdbServiceProvider.getInstance().getIduService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.ODF))
			telNode = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.MiscTraffic))
			telNode = UcmdbServiceProvider.getInstance().getMiscTrafficService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.RanBs))
			telNode = UcmdbServiceProvider.getInstance().getRanBsNodeService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.eNodeB))
			telNode = UcmdbServiceProvider.getInstance().getENodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.MME))
			telNode = UcmdbServiceProvider.getInstance().getMmeService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.SGW))
			telNode = UcmdbServiceProvider.getInstance().getSgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.COREELEMENT))
			telNode = UcmdbServiceProvider.getInstance().getCoreElementService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.SRanController))
			telNode = UcmdbServiceProvider.getInstance().getSRanControllerService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.SGSN))
			telNode = UcmdbServiceProvider.getInstance().getSgsnService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.MSC))
			telNode = UcmdbServiceProvider.getInstance().getMscService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.HLR))
			telNode = UcmdbServiceProvider.getInstance().getHlrService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.GGSN))
			telNode = UcmdbServiceProvider.getInstance().getGgsnService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.MSS))
			telNode = UcmdbServiceProvider.getInstance().getMssService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.MGW))
			telNode = UcmdbServiceProvider.getInstance().getMgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.PGW))
			telNode = UcmdbServiceProvider.getInstance().getPgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.HSS))
			telNode = UcmdbServiceProvider.getInstance().getHssService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.Optical_Splitter))
			telNode = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
					.findByObjectIdAndVersionId(objectId, versionId);
		else if (nodeType.equals(PossibleNodeType.MultiTechnologyAccess))
			telNode = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
					.findByObjectIdAndVersionId(objectId, versionId);
		else if (nodeType.equals(PossibleNodeType.XDSL_SPLITTER))
			telNode = UcmdbServiceProvider.getInstance().getXdslSplitterService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.XDSL_BOX))
			telNode = UcmdbServiceProvider.getInstance().getXdslBoxService().findByObjectIdAndVersionId(objectId,
					versionId);
		else if (nodeType.equals(PossibleNodeType.ONT))
			telNode = UcmdbServiceProvider.getInstance().getOntService().findByObjectIdAndVersionId(objectId,
					versionId);
		return telNode;
	}

	@ToBeImplemented
	public InvNode findNodeByInterfaceId(String versionId, String nodeInterfaceId) {
		return null;
	}

	public InvNode findByObjectIdAndNodeTypeAndVersionId(String objectId, PossibleNodeType nodeType, String versionId) {
		switch (nodeType) {
		case BTS:
			return UcmdbServiceProvider.getInstance().getInvBtsService().findByObjectIdAndVersionId(objectId,
					versionId);
		case Router:
			return UcmdbServiceProvider.getInstance().getInvRouterService().findByObjectIdAndVersionId(objectId,
					versionId);
		case IDU:
			return UcmdbServiceProvider.getInstance().getInvIduService().findByObjectIdAndVersionId(objectId,
					versionId);
		case ADM:
			return UcmdbServiceProvider.getInstance().getInvAdmService().findByObjectIdAndVersionId(objectId,
					versionId);
		case WDM:
			return UcmdbServiceProvider.getInstance().getInvWdmService().findByObjectIdAndVersionId(objectId,
					versionId);
		case EthernetSwitch:
			return UcmdbServiceProvider.getInstance().getInvEthernetSwitchService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MGW:
			return UcmdbServiceProvider.getInstance().getInvMgwService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MME:
			return UcmdbServiceProvider.getInstance().getInvMmeService().findByObjectIdAndVersionId(objectId,
					versionId);
		case NodeB:
			return UcmdbServiceProvider.getInstance().getInvNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case MultiTechnologyAccess:
			return UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
					.findByObjectIdAndVersionId(objectId, versionId);
		case Optical_Splitter:
			return UcmdbServiceProvider.getInstance().getInvOpticalSplitterService()
					.findByObjectIdAndVersionId(objectId, versionId);
		case XDSL_BOX:
			return UcmdbServiceProvider.getInstance().getInvXDSLBoxService().findByObjectIdAndVersionId(objectId,
					versionId);
		case XDSL_SPLITTER:
			return UcmdbServiceProvider.getInstance().getInvXdslSplitterService().findByObjectIdAndVersionId(objectId,
					versionId);
		case ONT:
			return UcmdbServiceProvider.getInstance().getInvOntService().findByObjectIdAndVersionId(objectId,
					versionId);
		case BSC:
			return UcmdbServiceProvider.getInstance().getInvBscService().findByObjectIdAndVersionId(objectId,
					versionId);
		case eNodeB:
			return UcmdbServiceProvider.getInstance().getInvENodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case gNodeB:
			return UcmdbServiceProvider.getInstance().getInvGNodeBService().findByObjectIdAndVersionId(objectId,
					versionId);
		case RanBs:
			return UcmdbServiceProvider.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(objectId,
					versionId);
		case SRanController:
			return UcmdbServiceProvider.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(objectId,
					versionId);
		case RNC:
			return UcmdbServiceProvider.getInstance().getInvRncService().findByObjectIdAndVersionId(objectId,
					versionId);
		case COPPER_DISTRIBUTION_FRAME:
			return UcmdbServiceProvider.getInstance().getInvCopperDistributionFrameService().findByObjectIdAndVersionId(objectId,
					versionId);
//		case MDF:
//			return UcmdbServiceProvider.getInstance().getInvFiberDistributionFrameMagazineService().findByObjectIdAndVersionId(objectId,
//					versionId);
		default:
			return null;
		}
	}

	public Collection<Rnc> getRncs(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getRncService().findAnyMatching(QRnc.rnc.versionId.eq(versionId)));
	}

	public Collection<Sgsn> getSgsns(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getSgsnService()
				.findAnyMatching(QSgsn.sgsn.versionId.eq(versionId)));
	}

	public Collection<Ggsn> getGgsns(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getGgsnService()
				.findAnyMatching(QGgsn.ggsn.versionId.eq(versionId)));
	}

	public Collection<Hss> getHsss(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getHssService().findAnyMatching(QHss.hss.versionId.eq(versionId)));
	}

	public Collection<Cloud> getClouds(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getCloudService()
				.findAnyMatching(QCloud.cloud.versionId.eq(versionId)));
	}

	public Collection<CircuitTraffic> getCircuitTraffics(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getCircuitTrafficService()
				.findAnyMatching(QCircuitTraffic.circuitTraffic.versionId.eq(versionId)));
	}

	public Collection<CoreElement> getCoreElements(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getCoreElementService()
				.findAnyMatching(QCoreElement.coreElement.versionId.eq(versionId)));
	}
	public Collection<RadioAntenna> getRadioAntennas(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getRadioAntennaService()
				.findAnyMatching(QRadioAntenna.radioAntenna.versionId.eq(versionId)));
	}

	public Collection<AntennaArm> getAntennaArms(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getAntennaArmService()
				.findAnyMatching(QAntennaArm.antennaArm.versionId.eq(versionId)));
	}
	public Collection<TrackingArea> getTacs(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getTrackingAreaService()
				.findAnyMatching(QTrackingArea.trackingArea.versionId.eq(versionId)));
	}

	public Collection<AntennaSupport> getAntennaSupports(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getAntennaSupportService()
				.findAnyMatching(QAntennaSupport.antennaSupport.versionId.eq(versionId)));
	}

	public Collection<Combiner> getCombiners(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getCombinerService()
				.findAnyMatching(QCombiner.combiner.versionId.eq(versionId)));
	}

	public Collection<CopperCable> getCopperCables(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getCopperCableService()
				.findAnyMatching(QCopperCable.copperCable.versionId.eq(versionId)));
	}

	public Collection<MiscTraffic> getMiscTraffics(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getMiscTrafficService()
				.findAnyMatching(QMiscTraffic.miscTraffic.versionId.eq(versionId)));
	}

	public Collection<NodeBoard> getNodeBoards(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getNodeBoardService().findAnyMatching());
	}

	public Collection<NodeInterface> getNodeInterfaces(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.findAnyMatching(QNodeInterface.nodeInterface.versionId.eq(versionId)));
	}

	public Collection<Trau> getTraus(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getTrauService()
				.findAnyMatching(QTrau.trau.versionId.eq(versionId)));
	}

	public Collection<Trx> getTrxs(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getTrxService().findAll());
	}

	public Collection<Tmb> getTmbs(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getTmbService().findAnyMatching(QTmb.tmb.versionId.eq(versionId)));
	}

	public Collection<Tma> getTmas(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getTmaService().findAnyMatching(QTma.tma.versionId.eq(versionId)));
	}

	public Collection<Splitter> getSplitters(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getSplitterService()
				.findAnyMatching(QSplitter.splitter.versionId.eq(versionId)));
	}

	public Collection<SpliceModule> getSpliceModules(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getSpliceModuleService()
				.findAnyMatching(QSpliceModule.spliceModule.versionId.eq(versionId)));
	}

	public Collection<RanBsNode> getRanBsNodes(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getRanBsNodeService()
				.findAnyMatching(QRanBsNode.ranBsNode.versionId.eq(versionId)));
	}

	public Collection<SRanController> getSRanControllers(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getSRanControllerService()
				.findAnyMatching(QSRanController.sRanController.versionId.eq(versionId)));
	}

	public Collection<SGW> getSgws(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getSgwService().findAnyMatching(QSGW.sGW.versionId.eq(versionId)));
	}
	
	public Collection<GsmRoutingArea> getGsmRacs(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getGsmRoutingAreaService()
				.findAnyMatching(QGsmRoutingArea.gsmRoutingArea.versionId.eq(versionId)));
	}
	public Collection<ThreeGRoutingArea> getThreegRacs(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService()
				.findAnyMatching(QThreeGRoutingArea.threeGRoutingArea.versionId.eq(versionId)));
	}
	
	public Collection<GsmLocationArea> getGsmLacs(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getGsmLocationAreaService()
				.findAnyMatching(QGsmLocationArea.gsmLocationArea.versionId.eq(versionId)));
	}
	
	public Collection<ThreeGLocationArea> getThreegLacs(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getThreeGLocationAreaService()
				.findAnyMatching(QThreeGLocationArea.threeGLocationArea.versionId.eq(versionId)));
	}


	public Collection<Repeater> getRepeaters(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getRepeaterService()
				.findAnyMatching(QRepeater.repeater.versionId.eq(versionId)));
	}

	public Collection<Odf> getOdfs(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getOdfService().findAnyMatching(QOdf.odf.versionId.eq(versionId)));
	}

	public Collection<MME> getMmes(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getMmeService().findAnyMatching(QMME.mME.versionId.eq(versionId)));
	}

	public Collection<Mfs> getMfss(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getMfsService().findAnyMatching(QMfs.mfs.versionId.eq(versionId)));
	}

	public Collection<MDU> getMdus(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getMduService().findAnyMatching(QMDU.mDU.versionId.eq(versionId)));
	}

	public Collection<Mdf> getMdfs(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getMdfService().findAnyMatching(QMdf.mdf.versionId.eq(versionId)));
	}

	public Collection<Mask> getMasks(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getMaskService()
				.findAnyMatching(QMask.mask.versionId.eq(versionId)));
	}

	public Collection<Jumper> getJumpers(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getJumperService()
				.findAnyMatching(QJumper.jumper.versionId.eq(versionId)));
	}

	public Collection<Ipclk> getIpclks(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getIpclkService()
				.findAnyMatching(QIpclk.ipclk.versionId.eq(versionId)));
	}

	public Collection<Hlr> getHlrs(String versionId) {
		return Lists.newArrayList(
				UcmdbServiceProvider.getInstance().getHlrService().findAnyMatching(QHlr.hlr.versionId.eq(versionId)));
	}

	public Collection<FoCable> getFoCables(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getFoCableService()
				.findAnyMatching(QFoCable.foCable.versionId.eq(versionId)));
	}

	public Collection<Feeder> getFeeders(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getFeederService().findAll());
	}

	public Collection<CoaxCable> getCoaxCables(String versionId) {
		return Lists.newArrayList(UcmdbServiceProvider.getInstance().getCoaxCableService()
				.findAnyMatching(QCoaxCable.coaxCable.versionId.eq(versionId)));
	}

	public Collection<LteCell> getLteCells() {
		return Lists.newArrayList(getServicesProvider().getLteCellService().findAnyMatching());
	}

	public Collection<LogicalCircuit> getLogicalCircuits(String versionId) {
		return Lists.newArrayList(getServicesProvider().getLogicalCircuitService()
				.findAnyMatching(QLogicalCircuit.logicalCircuit.versionId.eq(versionId)));
	}

	public Collection<Circuit> getNodeCircuitMainTraffics(String versionId) {
		Collection<Circuit> results = new ArrayList<Circuit>();

		for (Circuit o : UcmdbServiceProvider.getInstance().getCircuitService()
				.findAnyMatching(QCircuit.circuit.versionId.eq(versionId))) {
			if (o.getProtectedId() == null)
				results.add(o);
		}

		return results;
	}

	public Collection<PassiveNode> getPassiveElements(String versionId) {
		return Lists.newArrayList(getServicesProvider().getPassiveElementService().findAnyMatching());
	}

	public Collection<BtsType> getBtsTypes() {
		return Lists.newArrayList(getServicesProvider().getBtsTypeService().findAnyMatching());
	}

	public Collection<WdmType> getWdmTypes() {
		return Lists.newArrayList(getServicesProvider().getWdmTypeService().findAnyMatching());
	}

	public Collection<BscType> getBscTypes() {
		return Lists.newArrayList(getServicesProvider().getBscTypeService().findAnyMatching());
	}

	public Collection<ENodeBType> getENodeBTypes() {
		return Lists.newArrayList(getServicesProvider().geteNodeBTypeService().findAnyMatching());
	}

	public Collection<RncType> getRncTypes() {
		return Lists.newArrayList(getServicesProvider().getRncTypeService().findAnyMatching());
	}

	public Collection<IduType> getIduTypes() {
		return Lists.newArrayList(getServicesProvider().getIduTypeService().findAnyMatching());
	}

	public Collection<AdmType> getAdmTypes() {
		return Lists.newArrayList(getServicesProvider().getAdmTypeService().findAnyMatching());
	}

	public Collection<AtmSwitchType> getAtmSwitchTypes() {
		return Lists.newArrayList(getServicesProvider().getAtmSwitchTypeService().findAnyMatching());
	}

	public Collection<SmartExtensionType> getSmartExtensionTypes() {
		return Lists.newArrayList(getServicesProvider().getSmartExtensionTypeService().findAnyMatching());
	}

	public Collection<EthernetSwitchType> getEthernetSwitchTypes() {
		return Lists.newArrayList(getServicesProvider().getEthernetSwitchTypeService().findAnyMatching());
	}

	public Collection<RouterType> getRouterTypes() {
		return Lists.newArrayList(getServicesProvider().getRouterTypeService().findAnyMatching());
	}

	public Collection<MscType> getMscTypes() {
		return Lists.newArrayList(getServicesProvider().getMscTypeService().findAnyMatching());
	}

	public Collection<MgwType> getMgwTypes() {
		return Lists.newArrayList(getServicesProvider().getMgwTypeService().findAnyMatching());
	}

	public Collection<MssType> getMssTypes() {
		return Lists.newArrayList(getServicesProvider().getMssTypeService().findAnyMatching());
	}

	public Collection<SgsnType> getSgsnTypes() {
		return Lists.newArrayList(getServicesProvider().getSgsnTypeService().findAnyMatching());
	}

	public Collection<GgsnType> getGgsnTypes() {
		return Lists.newArrayList(getServicesProvider().getGgsnTypeService().findAnyMatching());
	}

	public Collection<RanBsNodeType> getRanBsNodeTypes() {
		return Lists.newArrayList(getServicesProvider().getRanBsNodeTypeService().findAnyMatching());
	}

	public Collection<MduType> getMduTypes() {
		return Lists.newArrayList(getServicesProvider().getMduTypeService().findAnyMatching());
	}

	public Collection<OntType> getOntTypes() {
		return Lists.newArrayList(getServicesProvider().getOntTypeService().findAnyMatching());
	}

	public Collection<OpticalSplitterType> getOpticalSplitterTypes() {
		return Lists.newArrayList(getServicesProvider().getOpticalSplitterTypeService().findAnyMatching());
	}

	public Collection<MultiTechnologyAccessType> getOLTTypes() {
		return Lists.newArrayList(getServicesProvider().getMultiTechnologyAccessTypeService().findAnyMatching());
	}

	public Collection<MmeType> getMmeTypes() {
		return Lists.newArrayList(getServicesProvider().getMmeTypeService().findAnyMatching());
	}

	public Collection<SgwType> getSgwTypes() {
		return Lists.newArrayList(getServicesProvider().getSgwTypeService().findAnyMatching());
	}

	public Collection<SRanControllerType> getSRanControllerTypes() {
		return Lists.newArrayList(getServicesProvider().getSRanControllerTypeService().findAnyMatching());
	}

	public Collection<CoreelementType> getCoreElementTypes() {
		return Lists.newArrayList(getServicesProvider().getCoreElementTypeService().findAnyMatching());
	}

	public Collection<IpclkType> getIpclkTypes() {
		return Lists.newArrayList(getServicesProvider().getIpclkTypeService().findAnyMatching());
	}

	public Collection<HlrType> getHlrTypes() {
		return Lists.newArrayList(getServicesProvider().getHlrTypeService().findAnyMatching());
	}

	public Collection<MfsType> getMfsTypes() {
		return Lists.newArrayList(getServicesProvider().getMfsTypeService().findAnyMatching());
	}

	public Collection<DxxType> getDxxTypes() {
		return Lists.newArrayList(getServicesProvider().getDxxTypeService().findAnyMatching());
	}

	public Collection<HssType> getHssTypes() {
		return Lists.newArrayList(getServicesProvider().getHssTypeService().findAnyMatching());
	}

	public Collection<PgwType> getPgwTypes() {
		return Lists.newArrayList(getServicesProvider().getPgwTypeService().findAnyMatching());
	}

	public Collection<XDSLSplitterType> getXdslSplitterTypes() {
		return Lists.newArrayList(getServicesProvider().getXdslSplitterTypeService().findAnyMatching());
	}

	public Collection<XdslBoxType> getXdslBoxTypes() {
		return Lists.newArrayList(getServicesProvider().getXdslBoxTypeService().findAnyMatching());
	}

	public Collection<NodeBType> getNodeBTypes() {
		return Lists.newArrayList(getServicesProvider().getNodeBTypeService().findAnyMatching());
	}

	public Collection<CabinetType> getCabinetTypes() {
		return Lists.newArrayList(getServicesProvider().getCabinetTypeService().findAnyMatching());
	}

	public Collection<ShelfType> getShelfTypes() {
		return Lists.newArrayList(getServicesProvider().getShelfTypeService().findAnyMatching());
	}

	public Collection<BoardType> getBoardTypes() {
		return Lists.newArrayList(getServicesProvider().getBoardTypeService().findAnyMatching());
	}

	public Collection<Tranceiver> getTranceivers() {
		return Lists.newArrayList(getServicesProvider().getTranceiverService().findAnyMatching());
	}

	public Collection<OdfType> getOdfTypes() {
		return Lists.newArrayList(getServicesProvider().getOdfTypeService().findAnyMatching());
	}

	public Collection<FoCableType> getFoCableTypes() {
		return Lists.newArrayList(getServicesProvider().getFoCableTypeService().findAnyMatching());
	}

	public Collection<CopperCableType> getCopperCableTypes() {
		return Lists.newArrayList(getServicesProvider().getCopperCableTypeService().findAnyMatching());
	}

	public Collection<SpliceModuleType> getSpliceModuleTypes() {
		return Lists.newArrayList(getServicesProvider().getSpliceModuleTypeService().findAnyMatching());
	}

	public Collection<CoaxCableType> getCoaxCableTypes() {
		return Lists.newArrayList(getServicesProvider().getCoaxCableTypeService().findAnyMatching());
	}

	public Collection<MaskType> getMaskTypes() {
		return Lists.newArrayList(getServicesProvider().getMaskTypeService().findAnyMatching());
	}

	public Collection<NpsZone> getZones() {
		return Lists.newArrayList(getServicesProvider().getNpsZoneService().findAnyMatching());
	}

	public NodeCabinet getCabinet(int cabinet, String versionId) {
		for (NodeCabinet c : getServicesProvider().getNodeCabinetService()
				.findAnyMatching(QNodeCabinet.nodeCabinet.versionId.eq(versionId))) {
			if (c.getCabinetIndex() == cabinet)
				return c;
		}

		return null;
	}

	public String getElementReference(String versionId, String elementId, ElementType elementType) {
		if (elementId != null & elementType != null) {
			switch (elementType) {

			case Cabinet:
				NodeCabinet cabinet = getServicesProvider().getNodeCabinetService().findAnyMatching(
						QNodeCabinet.nodeCabinet.versionId.eq(versionId).and(QNodeCabinet.nodeCabinet.id.eq(elementId)))
						.get(0);
				if (cabinet != null && cabinet.getNodeId() != null) {
					TelecomNodeBean<?> nodeBean = getTelecomNode(versionId, cabinet.getNodeId());
					if (nodeBean != null) {
						NodeCabinet cabinetBean = getCabinet(cabinet.getCabinetIndex(), versionId);
						if (cabinetBean != null) {
							return cabinetBean.getQualifiedName();
						}
					}
				}

				break;

			case Shelf:
				NodeShelf nodeShelf = getServicesProvider().getNodeShelfService()
						.findAnyMatching(
								QNodeShelf.nodeShelf.versionId.eq(versionId).and(QNodeShelf.nodeShelf.id.eq(elementId)))
						.get(0);
				if (nodeShelf != null && nodeShelf.getCabinet() != null && nodeShelf.getCabinet() != null) {
					TelecomNodeBean<?> nodeBean = getTelecomNode(versionId, nodeShelf.getCabinet());
					if (nodeShelf.getCabinet() != null) {
						NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
								.loadById(nodeShelf.getCabinet());
						if (nodeCabinet != null && nodeCabinet.getId() != null) {
							ShelfBean bean = getShelf(nodeShelf.getShelfIndex(), nodeCabinet.getCabinetIndex(),
									versionId);
							if (bean != null)
								return bean.getQualifiedName();
						}
					}
				}
				break;

			case Board:
				NodeBoard boardBean = getNodeBoard(versionId, elementId);
				if (boardBean != null)
					return boardBean.getBoardTypeCode();
				break;

			case Transceiver:
				NodeInterfaceBean interfaceBean = getNodeInterfaceBean(versionId, elementId);
				if (interfaceBean != null) {
					return elementType + " "
							+ getInterfaceQualifiedName(interfaceBean.getNode(), interfaceBean, versionId);
				}
				break;

			default:
//				Object object = NetworkElementFinder.getIMTObject(elementId, versionId);
//				if (object != null && object instanceof IElementWithName) {
//					IElementWithName elementWithAdditionalInfo = (IElementWithName) object;
//					if (elementWithAdditionalInfo.getElementName() != null) {
//						StringBuffer buffer = new StringBuffer();
//						buffer.append(elementType);
//						buffer.append(" ");
//						buffer.append(elementWithAdditionalInfo.getElementName());
//						return buffer.toString();
//					}
//				}
				break;
			}
		}
		return "";
	}

	public ShelfBean getShelf(int shelf, int cabinet, String versionId) {
		for (InvNodeCabinet c : UcmdbServiceProvider.getInstance().getInvNodeCabinetService()
				.findAnyMatching(QInvNodeCabinet.invNodeCabinet.versionId.eq(versionId))) {
			for (ShelfBean s : c.getTransientCabinet().getShelfBeanMap().values())
				if (c.getCabinetIndex() == cabinet && s.getShelfIndex() == shelf)
					return s;
		}

		return null;
	}

	public String getInterfaceQualifiedName(InvNode telNode, NodeInterfaceBean nodeInterface, String versionId) {
		if (nodeInterface.getInterfaceType() != null
				&& getInterfaceNameForReport(telNode, nodeInterface, versionId) != null && telNode != null
				&& telNode.getName() != null && telNode.getNodeType() != null)
			return nodeInterface.getInterfaceType() + "  "
					+ getInterfaceNameForReport(telNode, nodeInterface, versionId) + "at " + telNode.getNodeType() + " "
					+ telNode.getName();

		return getInterfaceNameForReport(telNode, nodeInterface, versionId);
	}

	public String getInterfaceNameForReport(InvNode telNode, NodeInterfaceBean nodeInterface, String versionId) {
		String s = "";
		String subSlot = nodeInterface.getBoardBean().getIndexOnSlot() == 0
				? " / " + nodeInterface.getBoardBean().getIndexOnSlot()
				: "";

		if (telNode != null) {
//			TelecomNodePhyInfo telNodePhyInfo = getTelPhyInfo(telNode);
//			InvNodeCabinet cb = telNodePhyInfo.getCabinet(nodeInterface.getCabinet());
			InvNodeCabinet cb = UcmdbServiceProvider.getInstance().getInvNodeCabinetService()
					.findAnyMatching(QInvNodeCabinet.invNodeCabinet.versionId.eq(versionId)
							.and(QInvNodeCabinet.invNodeCabinet.nodeId.eq(telNode.getId())))
					.get(0);

			if (cb != null && cb.getTransientCabinet().getShelfBeanMap() != null) {
				if (cb.getTransientCabinet().getShelfBeanMap().size() > 1)

					s = "Sh "
							+ String.valueOf(UcmdbServiceProvider.getInstance().getNodeInterfaceService().getShelfIndex(
									telNode.getId(), telNode.getNodeType(), nodeInterface.getInterfaceCaption(),
									versionId))
							+ " / " + String.valueOf(nodeInterface.getSlot()) + " / " + subSlot + " / "
							+ nodeInterface.getIndexOnBoard() + "\n" + nodeInterface.getBoardBean().getBoardType();

				else
					s = String.valueOf(nodeInterface.getSlot()) + " / " + nodeInterface.getBoardBean().getSlot() + " / "
							+ nodeInterface.getIndexOnSlot() + "\n" + nodeInterface.getBoardBean().getBoardType();
			}
		}
		return s;
	}

	public Map<String, InvNode> getAllNetworkElement(String versionId) {
		Map<String, InvNode> telecomNodeBeans = new HashMap<String, InvNode>();

		for (InvMiscTraffic node : UcmdbServiceProvider.getInstance().getInvMiscTrafficService()
				.findAnyMatching(QInvMiscTraffic.invMiscTraffic.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvAdm node : UcmdbServiceProvider.getInstance().getInvAdmService()
				.findAnyMatching(QInvAdm.invAdm.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvWdm node : UcmdbServiceProvider.getInstance().getInvWdmService()
				.findAnyMatching(QInvWdm.invWdm.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvIdu node : UcmdbServiceProvider.getInstance().getInvIduService()
				.findAnyMatching(QInvIdu.invIdu.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvRouter node : UcmdbServiceProvider.getInstance().getInvRouterService()
				.findAnyMatching(QInvRouter.invRouter.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvSmartExtension node : UcmdbServiceProvider.getInstance().getInvSmartExtensionService()
				.findAnyMatching(QInvSmartExtension.invSmartExtension.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvFiberDistributionFrame node : UcmdbServiceProvider.getInstance().getInvOdfService()
				.findAnyMatching(QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvCopperDistributionFrame node : UcmdbServiceProvider.getInstance().getInvCopperDistributionFrameService()
				.findAnyMatching(QInvCopperDistributionFrame.invCopperDistributionFrame.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvEthernetSwitch node : UcmdbServiceProvider.getInstance().getInvEthernetSwitchService()
				.findAnyMatching(QInvEthernetSwitch.invEthernetSwitch.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvDxx node : UcmdbServiceProvider.getInstance().getInvDxxService()
				.findAnyMatching(QInvDxx.invDxx.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvAtmSwitch node : UcmdbServiceProvider.getInstance().getInvAtmSwitchService()
				.findAnyMatching(QInvAtmSwitch.invAtmSwitch.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvBts node : UcmdbServiceProvider.getInstance().getInvBtsService()
				.findAnyMatching(QInvBts.invBts.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvNodeB node : UcmdbServiceProvider.getInstance().getInvNodeBService()
				.findAnyMatching(QInvNodeB.invNodeB.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvBsc node : UcmdbServiceProvider.getInstance().getInvBscService()
				.findAnyMatching(QInvBsc.invBsc.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvRnc node : UcmdbServiceProvider.getInstance().getInvRncService()
				.findAnyMatching(QInvRnc.invRnc.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvRanBsNode node : UcmdbServiceProvider.getInstance().getInvRanBsNodeService()
				.findAnyMatching(QInvRanBsNode.invRanBsNode.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvENodeB node : UcmdbServiceProvider.getInstance().getInvENodeBService()
				.findAnyMatching(QInvENodeB.invENodeB.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvMme node : UcmdbServiceProvider.getInstance().getInvMmeService()
				.findAnyMatching(QInvMme.invMme.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvSgw node : UcmdbServiceProvider.getInstance().getInvSgwService()
				.findAnyMatching(QInvSgw.invSgw.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvSgsn node : UcmdbServiceProvider.getInstance().getInvSgsnService()
				.findAnyMatching(QInvSgsn.invSgsn.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvSRanController node : UcmdbServiceProvider.getInstance().getInvSRanControllerService()
				.findAnyMatching(QInvSRanController.invSRanController.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvTrau node : UcmdbServiceProvider.getInstance().getInvTrauService()
				.findAnyMatching(QInvTrau.invTrau.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvOnt node : UcmdbServiceProvider.getInstance().getInvOntService()
				.findAnyMatching(QInvOnt.invOnt.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvXDSLBox node : UcmdbServiceProvider.getInstance().getInvXDSLBoxService()
				.findAnyMatching(QInvXDSLBox.invXDSLBox.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvMdu node : UcmdbServiceProvider.getInstance().getInvMduService()
				.findAnyMatching(QInvMdu.invMdu.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvOpticalSplitter node : UcmdbServiceProvider.getInstance().getInvOpticalSplitterService()
				.findAnyMatching(QInvOpticalSplitter.invOpticalSplitter.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvMultiTechnologyAccess node : UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
				.findAnyMatching(QInvMultiTechnologyAccess.invMultiTechnologyAccess.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvMsc node : UcmdbServiceProvider.getInstance().getInvMscService()
				.findAnyMatching(QInvMsc.invMsc.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvMgw node : UcmdbServiceProvider.getInstance().getInvMgwService()
				.findAnyMatching(QInvMgw.invMgw.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvGgsn node : UcmdbServiceProvider.getInstance().getInvGgsnService()
				.findAnyMatching(QInvGgsn.invGgsn.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvHlr node : UcmdbServiceProvider.getInstance().getInvHlrService()
				.findAnyMatching(QInvHlr.invHlr.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvHss node : UcmdbServiceProvider.getInstance().getInvHssService()
				.findAnyMatching(QInvHss.invHss.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvCoreElement node : UcmdbServiceProvider.getInstance().getInvCoreElementService()
				.findAnyMatching(QInvCoreElement.invCoreElement.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

		for (InvMss node : UcmdbServiceProvider.getInstance().getInvMssService()
				.findAnyMatching(QInvMss.invMss.versionId.eq(versionId)))
			telecomNodeBeans.put(node.getId(), node);

//		for (InvGsmDfd node : getDfds(versionId))
//			telecomNodeBeans.put(node.getId(), node);
//		
//		for (InvBattery node : getBatteries(versionId))
//			telecomNodeBeans.put(node.getId(), node);
//
//		for (InvGenerator node : getGenerators(versionId))
//			telecomNodeBeans.put(node.getId(), node);

		return telecomNodeBeans;
	}

	public Map<String, InvNode> getTelecomNodesByObjectId(String versionId) {

		Map<String, InvNode> nodesByObjectId = new HashMap<String, InvNode>();

		Consumer<Collection<? extends InvNode>> addNeByObjectId = (collection) -> {
			for (InvNode ne : collection)
				if (ne.getObjectId() != null && !ne.getObjectId().isEmpty())
					nodesByObjectId.put(ne.getObjectId(), ne);
		};

		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMiscTrafficService()
				.findAnyMatching(QInvMiscTraffic.invMiscTraffic.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvAdmService()
				.findAnyMatching(QInvAdm.invAdm.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvWdmService()
				.findAnyMatching(QInvWdm.invWdm.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvIduService()
				.findAnyMatching(QInvIdu.invIdu.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvRouterService()
				.findAnyMatching(QInvRouter.invRouter.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSmartExtensionService()
				.findAnyMatching(QInvSmartExtension.invSmartExtension.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvOdfService()
				.findAnyMatching(QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvEthernetSwitchService()
				.findAnyMatching(QInvEthernetSwitch.invEthernetSwitch.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvDxxService()
				.findAnyMatching(QInvDxx.invDxx.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvAtmSwitchService()
				.findAnyMatching(QInvAtmSwitch.invAtmSwitch.versionId.eq(versionId))));
//		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvGsmDfdService()
//				.findAnyMatching(QInvGsmDfd.invGsmDfd.versionId.eq(versionId))));
		addNeByObjectId.accept(getRealInvBtss(versionId));
		addNeByObjectId.accept(getRealInvNodeBs(versionId));
		addNeByObjectId.accept(getRealInvBscs(versionId));
		addNeByObjectId.accept(getRealInvRncs(versionId));
		addNeByObjectId.accept(getRealInvENodeBs(versionId));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvRanBsNodeService()
				.findAnyMatching(QInvRanBsNode.invRanBsNode.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvCoreElementService()
				.findAnyMatching(QInvCoreElement.invCoreElement.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMgwService()
				.findAnyMatching(QInvMgw.invMgw.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSgwService()
				.findAnyMatching(QInvSgw.invSgw.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSgsnService()
				.findAnyMatching(QInvSgsn.invSgsn.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvHssService()
				.findAnyMatching(QInvHss.invHss.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvPgwService()
				.findAnyMatching(QInvPgw.invPgw.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMssService()
				.findAnyMatching(QInvMss.invMss.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMscService()
				.findAnyMatching(QInvMsc.invMsc.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMfsService()
				.findAnyMatching(QInvMfs.invMfs.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvGgsnService()
				.findAnyMatching(QInvGgsn.invGgsn.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMmeService()
				.findAnyMatching(QInvMme.invMme.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSRanControllerService()
				.findAnyMatching(QInvSRanController.invSRanController.versionId.eq(versionId))));
//		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvCgpService()
//				.findAnyMatching(QInvCgp.invCgp.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvIpclkService()
				.findAnyMatching(QInvIpclk.invIpclk.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvHlrService()
				.findAnyMatching(QInvHlr.invHlr.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvOpticalSplitterService()
				.findAnyMatching(QInvOpticalSplitter.invOpticalSplitter.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvOntService()
				.findAnyMatching(QInvOnt.invOnt.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvXDSLBoxService()
				.findAnyMatching(QInvXDSLBox.invXDSLBox.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvXdslSplitterService()
				.findAnyMatching(QInvXDSLSplitter.invXDSLSplitter.versionId.eq(versionId))));
		addNeByObjectId
				.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
						.findAnyMatching(QInvMultiTechnologyAccess.invMultiTechnologyAccess.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMduService()
				.findAnyMatching(QInvMdu.invMdu.versionId.eq(versionId))));

		return nodesByObjectId;
	}

	public Map<String, InvNode> getTelecomNodesByExternalCode(String versionId) {

		Map<String, InvNode> nodesByObjectId = new HashMap<String, InvNode>();

		Consumer<Collection<? extends InvNode>> addNeByObjectId = (collection) -> {
			for (InvNode ne : collection)
				if (ne.getExternalCode() != null && !ne.getExternalCode().isEmpty())
					nodesByObjectId.put(ne.getExternalCode(), ne);
		};

		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMiscTrafficService()
				.findAnyMatching(QInvMiscTraffic.invMiscTraffic.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvAdmService()
				.findAnyMatching(QInvAdm.invAdm.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvWdmService()
				.findAnyMatching(QInvWdm.invWdm.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvIduService()
				.findAnyMatching(QInvIdu.invIdu.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvRouterService()
				.findAnyMatching(QInvRouter.invRouter.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSmartExtensionService()
				.findAnyMatching(QInvSmartExtension.invSmartExtension.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvOdfService()
				.findAnyMatching(QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvEthernetSwitchService()
				.findAnyMatching(QInvEthernetSwitch.invEthernetSwitch.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvDxxService()
				.findAnyMatching(QInvDxx.invDxx.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvAtmSwitchService()
				.findAnyMatching(QInvAtmSwitch.invAtmSwitch.versionId.eq(versionId))));
//		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvGsmDfdService()
//				.findAnyMatching(QInvGsmDfd.invGsmDfd.versionId.eq(versionId))));
		addNeByObjectId.accept(getRealInvBtss(versionId));
		addNeByObjectId.accept(getRealInvNodeBs(versionId));
		addNeByObjectId.accept(getRealInvBscs(versionId));
		addNeByObjectId.accept(getRealInvRncs(versionId));
		addNeByObjectId.accept(getRealInvENodeBs(versionId));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvRanBsNodeService()
				.findAnyMatching(QInvRanBsNode.invRanBsNode.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvCoreElementService()
				.findAnyMatching(QInvCoreElement.invCoreElement.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMgwService()
				.findAnyMatching(QInvMgw.invMgw.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSgwService()
				.findAnyMatching(QInvSgw.invSgw.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSgsnService()
				.findAnyMatching(QInvSgsn.invSgsn.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvHssService()
				.findAnyMatching(QInvHss.invHss.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvPgwService()
				.findAnyMatching(QInvPgw.invPgw.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMssService()
				.findAnyMatching(QInvMss.invMss.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMscService()
				.findAnyMatching(QInvMsc.invMsc.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMfsService()
				.findAnyMatching(QInvMfs.invMfs.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvGgsnService()
				.findAnyMatching(QInvGgsn.invGgsn.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMmeService()
				.findAnyMatching(QInvMme.invMme.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvSRanControllerService()
				.findAnyMatching(QInvSRanController.invSRanController.versionId.eq(versionId))));
//		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvCgpService()
//				.findAnyMatching(QInvCgp.invCgp.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvIpclkService()
				.findAnyMatching(QInvIpclk.invIpclk.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvHlrService()
				.findAnyMatching(QInvHlr.invHlr.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvOpticalSplitterService()
				.findAnyMatching(QInvOpticalSplitter.invOpticalSplitter.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvOntService()
				.findAnyMatching(QInvOnt.invOnt.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvXDSLBoxService()
				.findAnyMatching(QInvXDSLBox.invXDSLBox.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvXdslSplitterService()
				.findAnyMatching(QInvXDSLSplitter.invXDSLSplitter.versionId.eq(versionId))));
		addNeByObjectId
				.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
						.findAnyMatching(QInvMultiTechnologyAccess.invMultiTechnologyAccess.versionId.eq(versionId))));
		addNeByObjectId.accept(Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvMduService()
				.findAnyMatching(QInvMdu.invMdu.versionId.eq(versionId))));

		return nodesByObjectId;
	}

	public Collection<InvBts> getRealInvBtss(String versionId) {
		List<InvBts> results = new ArrayList<InvBts>();
		for (InvBts bean : Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvBtsService()
				.findAnyMatching(QInvBts.invBts.versionId.eq(versionId))))
			if (!(bean.getdType().equals("Role2G")))
				results.add(bean);
		return results;
	}

	public Collection<InvNodeB> getRealInvNodeBs(String versionId) {
		List<InvNodeB> results = new ArrayList<InvNodeB>();
		for (InvNodeB bean : Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvNodeBService()
				.findAnyMatching(QInvNodeB.invNodeB.versionId.eq(versionId))))
			if (!(bean.getdType().equals("Role3G")))
				results.add(bean);
		return results;
	}

	public Collection<InvBsc> getRealInvBscs(String versionId) {
		List<InvBsc> bscs = new ArrayList<InvBsc>();
		for (InvBsc bscBean : Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvBscService()
				.findAnyMatching(QInvBsc.invBsc.versionId.eq(versionId))))
			if (!(bscBean.getdType().equals("Role2GController")))
				bscs.add(bscBean);
		return bscs;
	}

	public Collection<InvRnc> getRealInvRncs(String versionId) {
		List<InvRnc> results = new ArrayList<InvRnc>();
		for (InvRnc rncBean : Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvRncService()
				.findAnyMatching(QInvRnc.invRnc.versionId.eq(versionId))))
			if (!(rncBean.getdType().equals("Role3GController")))
				results.add(rncBean);
		return results;
	}

	public Collection<InvENodeB> getRealInvENodeBs(String versionId) {
		List<InvENodeB> results = new ArrayList<InvENodeB>();
		for (InvENodeB bean : Lists.newArrayList(UcmdbServiceProvider.getInstance().getInvENodeBService()
				.findAnyMatching(QInvENodeB.invENodeB.versionId.eq(versionId))))
			if (!(bean.getDtype().equals("Role4G")))
				results.add(bean);
		return results;
	}

	public Map<PossibleNodeType, Collection<NodeType>> getAllNodeTypes() {
		Map<PossibleNodeType, Collection<NodeType>> nodeTypes = new HashMap<PossibleNodeType, Collection<NodeType>>();
		nodeTypes.put(PossibleNodeType.BTS, getNodeTypeBeanByType(PossibleNodeType.BTS));
		nodeTypes.put(PossibleNodeType.BSC, getNodeTypeBeanByType(PossibleNodeType.BSC));
		nodeTypes.put(PossibleNodeType.NodeB, getNodeTypeBeanByType(PossibleNodeType.NodeB));
		nodeTypes.put(PossibleNodeType.eNodeB, getNodeTypeBeanByType(PossibleNodeType.eNodeB));
		nodeTypes.put(PossibleNodeType.RanBs, getNodeTypeBeanByType(PossibleNodeType.RanBs));
		nodeTypes.put(PossibleNodeType.RNC, getNodeTypeBeanByType(PossibleNodeType.RNC));
		nodeTypes.put(PossibleNodeType.MSC, getNodeTypeBeanByType(PossibleNodeType.MSC));
		nodeTypes.put(PossibleNodeType.IDU, getNodeTypeBeanByType(PossibleNodeType.IDU));
		nodeTypes.put(PossibleNodeType.ADM, getNodeTypeBeanByType(PossibleNodeType.ADM));
		nodeTypes.put(PossibleNodeType.Router, getNodeTypeBeanByType(PossibleNodeType.Router));
		nodeTypes.put(PossibleNodeType.EthernetSwitch, getNodeTypeBeanByType(PossibleNodeType.EthernetSwitch));
		nodeTypes.put(PossibleNodeType.MSS, getNodeTypeBeanByType(PossibleNodeType.MSS));
		nodeTypes.put(PossibleNodeType.MGW, getNodeTypeBeanByType(PossibleNodeType.MGW));
		nodeTypes.put(PossibleNodeType.ATMSwitch, getNodeTypeBeanByType(PossibleNodeType.ATMSwitch));
		nodeTypes.put(PossibleNodeType.WDM, getNodeTypeBeanByType(PossibleNodeType.WDM));
		nodeTypes.put(PossibleNodeType.ONT, getNodeTypeBeanByType(PossibleNodeType.ONT));
		nodeTypes.put(PossibleNodeType.XDSL_BOX, getNodeTypeBeanByType(PossibleNodeType.XDSL_BOX));
		nodeTypes.put(PossibleNodeType.XDSL_SPLITTER, getNodeTypeBeanByType(PossibleNodeType.XDSL_SPLITTER));
		nodeTypes.put(PossibleNodeType.SmartExtension, getNodeTypeBeanByType(PossibleNodeType.SmartExtension));
		nodeTypes.put(PossibleNodeType.ODF, getNodeTypeBeanByType(PossibleNodeType.ODF));
		nodeTypes.put(PossibleNodeType.MDF, getNodeTypeBeanByType(PossibleNodeType.MDF));
		nodeTypes.put(PossibleNodeType.MDU, getNodeTypeBeanByType(PossibleNodeType.MDU));
		nodeTypes.put(PossibleNodeType.GGSN, getNodeTypeBeanByType(PossibleNodeType.GGSN));
		nodeTypes.put(PossibleNodeType.SGSN, getNodeTypeBeanByType(PossibleNodeType.SGSN));
		nodeTypes.put(PossibleNodeType.HSS, getNodeTypeBeanByType(PossibleNodeType.HSS));
		nodeTypes.put(PossibleNodeType.PGW, getNodeTypeBeanByType(PossibleNodeType.PGW));
		nodeTypes.put(PossibleNodeType.DXX, getNodeTypeBeanByType(PossibleNodeType.DXX));
		nodeTypes.put(PossibleNodeType.TRAU, getNodeTypeBeanByType(PossibleNodeType.TRAU));
		nodeTypes.put(PossibleNodeType.MFS, getNodeTypeBeanByType(PossibleNodeType.MFS));
		nodeTypes.put(PossibleNodeType.MME, getNodeTypeBeanByType(PossibleNodeType.MME));
		nodeTypes.put(PossibleNodeType.SGW, getNodeTypeBeanByType(PossibleNodeType.SGW));
		nodeTypes.put(PossibleNodeType.SRanController, getNodeTypeBeanByType(PossibleNodeType.SRanController));
		nodeTypes.put(PossibleNodeType.COREELEMENT, getNodeTypeBeanByType(PossibleNodeType.COREELEMENT));
		nodeTypes.put(PossibleNodeType.MultiTechnologyAccess,
				getNodeTypeBeanByType(PossibleNodeType.MultiTechnologyAccess));
		nodeTypes.put(PossibleNodeType.Optical_Splitter, getNodeTypeBeanByType(PossibleNodeType.Optical_Splitter));
		nodeTypes.put(PossibleNodeType.HLR, getNodeTypeBeanByType(PossibleNodeType.HLR));
		nodeTypes.put(PossibleNodeType.CGP, getNodeTypeBeanByType(PossibleNodeType.CGP));
		nodeTypes.put(PossibleNodeType.IPCLK, getNodeTypeBeanByType(PossibleNodeType.IPCLK));
		nodeTypes.put(PossibleNodeType.Repeater, getNodeTypeBeanByType(PossibleNodeType.Repeater));
		nodeTypes.put(PossibleNodeType.Trau_Board, getNodeTypeBeanByType(PossibleNodeType.Trau_Board));
		nodeTypes.put(PossibleNodeType.PcuCard, getNodeTypeBeanByType(PossibleNodeType.PcuCard));
		nodeTypes.put(PossibleNodeType.RadioAntenna, getNodeTypeBeanByType(PossibleNodeType.RadioAntenna));
		nodeTypes.put(PossibleNodeType.Combiner, getNodeTypeBeanByType(PossibleNodeType.Combiner));
		nodeTypes.put(PossibleNodeType.TMA, getNodeTypeBeanByType(PossibleNodeType.TMA));
		nodeTypes.put(PossibleNodeType.TMB, getNodeTypeBeanByType(PossibleNodeType.TMB));
		nodeTypes.put(PossibleNodeType.Splitter, getNodeTypeBeanByType(PossibleNodeType.Splitter));
		nodeTypes.put(PossibleNodeType.Jumper, getNodeTypeBeanByType(PossibleNodeType.Jumper));
		nodeTypes.put(PossibleNodeType.Feeder, getNodeTypeBeanByType(PossibleNodeType.Feeder));
		nodeTypes.put(PossibleNodeType.AntennaArm, getNodeTypeBeanByType(PossibleNodeType.AntennaArm));
		nodeTypes.put(PossibleNodeType.AntennaSupport, getNodeTypeBeanByType(PossibleNodeType.AntennaSupport));

		return nodeTypes;
	}

	public Collection<NodeType> getNodeTypeBeanByType(PossibleNodeType nodeType) {
		List<NodeType> list = null;
		switch (nodeType) {
		case BTS:
			return Lists.newArrayList(getBtsTypes());
		case BSC:
			return Lists.newArrayList(getBscTypes());
		case NodeB:
			return Lists.newArrayList(getNodeBTypes());
		case eNodeB:
			return Lists.newArrayList(getENodeBTypes());
		case RanBs:
			return Lists.newArrayList(getRanBsNodeTypes());
		case RNC:
			return Lists.newArrayList(getRncTypes());
		case MSC:
			return Lists.newArrayList(getMscTypes());
		case IDU:
			return Lists.newArrayList(getIduTypes());
		case ADM:
			return Lists.newArrayList(getAdmTypes());
		case Router:
			return Lists.newArrayList(getRouterTypes());
		case EthernetSwitch:
			return Lists.newArrayList(getEthernetSwitchTypes());
		case MSS:
			return Lists.newArrayList(getMssTypes());
		case MGW:
			return Lists.newArrayList(getMgwTypes());
		case ATMSwitch:
			return Lists.newArrayList(getAtmSwitchTypes());
		case WDM:
			return Lists.newArrayList(getWdmTypes());
		case ONT:
			return Lists.newArrayList(getOntTypes());
		case XDSL_SPLITTER:
			return Lists.newArrayList(getXdslSplitterTypes());
		case XDSL_BOX:
			return Lists.newArrayList(getXdslBoxTypes());
		case SmartExtension:
			return Lists.newArrayList(getSmartExtensionTypes());
		case ODF:
			return Lists.newArrayList(getOdfTypes());
		case MDF:
			return Lists.newArrayList(getServicesProvider().getCopperDistributionFrameTypeService().findAnyMatching());
		case MDU:
			return Lists.newArrayList(getMduTypes());
		case GGSN:
			return Lists.newArrayList(getGgsnTypes());
		case SGSN:
			return Lists.newArrayList(getSgsnTypes());
		case DXX:
			return Lists.newArrayList(getDxxTypes());
		case TRAU:
			return Lists.newArrayList(getServicesProvider().getTrauTypeService().findAnyMatching());
		case MFS:
			return Lists.newArrayList(getMfsTypes());
		case MME:
			return Lists.newArrayList(getMmeTypes());
		case SGW:
			return Lists.newArrayList(getSgwTypes());
		case SRanController:
			return Lists.newArrayList(getSRanControllerTypes());
		case COREELEMENT:
			return Lists.newArrayList(getCoreElementTypes());
		case MultiTechnologyAccess:
			return Lists.newArrayList(getOLTTypes());
		case Optical_Splitter:
			return Lists.newArrayList(getOpticalSplitterTypes());
		case HLR:
			return Lists.newArrayList(getHlrTypes());
		case HSS:
			return Lists.newArrayList(getHssTypes());
		case PGW:
			return Lists.newArrayList(getPgwTypes());
		case Trau_Board:
			return Lists.newArrayList(getServicesProvider().getTrauBoardTypeService().findAnyMatching());
		case IPCLK:
			return Lists.newArrayList(getIpclkTypes());
//		case CGP:
//			return Lists.newArrayList(getServicesProvider().getCgpTypeService().findAnyMatching());
//		case MASK:
//			return Lists.newArrayList(getServicesProvider().getMaskTypeService().findAnyMatching());
//		case Repeater:
//			return Lists.newArrayList(getServicesProvider().getRepeaterTypeService().findAnyMatching());
//		case PcuCard:
//			return Lists.newArrayList(getServicesProvider().getPcuCardTypeService().findAnyMatching());
//		case RadioAntenna:
//			return Lists.newArrayList(getServicesProvider().getRadioAntennaTypeService().findAnyMatching());
//		case BATTERY:
//			return Lists.newArrayList(getBatteryTypes());
//		case GENERATOR:
//			return Lists.newArrayList(getGeneratorTypes());
//		case Combiner:
//			return Lists.newArrayList(getCombinerTypes());
//		case TMA:
//			return Lists.newArrayList(getTmaTypes());
//		case TMB:
//			return Lists.newArrayList(getTmbTypes());
//		case Splitter:
//			return Lists.newArrayList(getSplitterTypes());
//		case Feeder:
//			return Lists.newArrayList(getFeederTypes());
//		case Jumper:
//			return Lists.newArrayList(getJumperTypes());
//		case AntennaArm:
//			return Lists.newArrayList(getAntennaArmTypes());
//		case AntennaSupport:
//			return Lists.newArrayList(getAntennaSupportTypes());
		case TRX:
		case GSM_CELL:
			list = new ArrayList<NodeType>(getBtsTypes());
			list.addAll(getRanBsNodeTypes());
			return list;
		case ThreeGCarrier:
		case ThreeGCell:
			list = new ArrayList<NodeType>(getNodeBTypes());
			list.addAll(getRanBsNodeTypes());
			return list;
		case LTE_CELL:
			list = new ArrayList<NodeType>(getENodeBTypes());
			list.addAll(getRanBsNodeTypes());
			return list;
		default:
			return Lists.newArrayList();
		}
	}

	public TelecomNodeBean<?> getTelecomNodeByCircuitTrafficid(String versionId, String id) {
		CircuitTraffic circuit = getCircuitTrafficById(versionId, id);
		if (circuit != null) {
			if (circuit == null)
				return null;
			return getTelecomNode(versionId, circuit.getNodeId());
		}
		return null;
	}

	public List<NptObject<?>> getTelecomNodesById(String versionId, String objectId, String vendor,
			List<PossibleNodeType> nodeTypes) {
		List<NptObject<?>> filtredNodes = new ArrayList<NptObject<?>>();
		if (objectId != null && !objectId.isEmpty() && nodeTypes != null && !nodeTypes.isEmpty())
			for (PossibleNodeType nodeType : nodeTypes) {
				switch (nodeType) {
				case COREELEMENT:
					filtredNodes.addAll(getFilteredCoreElements(versionId, objectId, vendor, false));
					break;

				case IPCLK:
					filtredNodes.addAll(getFilteredIpclks(versionId, objectId, vendor, false));
					break;

				case MSC:
					filtredNodes.addAll(getFilteredMscs(versionId, objectId, vendor, false));
					break;

				case SGW:
					filtredNodes.addAll(getFilteredSgws(versionId, objectId, vendor, false));
					break;

				case SGSN:
					filtredNodes.addAll(getFilteredSgsns(versionId, objectId, vendor, false));
					break;

				case GGSN:
					filtredNodes.addAll(getFilteredGgsns(versionId, objectId, vendor, false));
					break;

				case MFS:
					filtredNodes.addAll(getFilteredMfss(versionId, objectId, vendor, false));
					break;

				case TRAU:
					filtredNodes.addAll(getFilteredTraus(versionId, objectId, vendor, false));
					break;

				case MSS:
					filtredNodes.addAll(getFilteredMsss(versionId, objectId, vendor, false));
					break;

				case MGW:
					filtredNodes.addAll(getFilteredMgws(versionId, objectId, vendor, false));
					break;

				case MME:
					filtredNodes.addAll(getFilteredMMEs(versionId, objectId, vendor, false));
					break;

				case TAC:
					filtredNodes.addAll(getFilteredTrackingAreas(versionId, objectId, vendor, false));
					break;

				case HLR:
					filtredNodes.addAll(getFilteredHlrs(versionId, objectId, vendor, false));
					break;

				case CGP:
					filtredNodes.addAll(getFilteredCgps(versionId, objectId, vendor, false));
					break;

				case HSS:
					filtredNodes.addAll(getFilteredHsss(versionId, objectId, vendor, false));
					break;

				case PGW:
					filtredNodes.addAll(getFilteredPgws(versionId, objectId, vendor, false));
					break;

				case Optical_Splitter:
					filtredNodes.addAll(getFilteredOpticalSplitters(versionId, objectId, vendor, false));
					break;

				case MDU:
					filtredNodes.addAll(getFilteredMDUs(versionId, objectId, vendor, false));
					break;

				case ONT:
					filtredNodes.addAll(getFilteredONTs(versionId, objectId, vendor, false));
					break;

				case MultiTechnologyAccess:
					filtredNodes.addAll(getFilteredMultiTechnologyAccesses(versionId, objectId, vendor, false));
					break;

				case XDSL_BOX:
					filtredNodes.addAll(getFilteredXDSLBoxs(versionId, objectId, vendor, false));
					break;

				case XDSL_SPLITTER:
					filtredNodes.addAll(getFilteredXDSLSplitters(versionId, objectId, vendor, false));
					break;

				case MiscTraffic:
					filtredNodes.addAll(getFilteredMiscTraffics(versionId, objectId, vendor, false));
					break;

				case Cloud:
					filtredNodes.addAll(getFilteredClouds(versionId, objectId, vendor, false));
					break;

				case Router:
					filtredNodes.addAll(getFilteredRouters(versionId, objectId, vendor, false));
					break;

				case EthernetSwitch:
					filtredNodes.addAll(getFilteredEthernetSwitchs(versionId, objectId, vendor, false));
					break;

				case SpliceModule:
					filtredNodes.addAll(getFilteredSpliceModules(versionId, objectId, vendor, false));
					break;

				case BTS:
					filtredNodes.addAll(getFilteredBtss(versionId, objectId, vendor, false));
					break;

				case BSC:
					filtredNodes.addAll(getFilteredBscs(versionId, objectId, vendor, false));
					break;

				case NodeB:
					filtredNodes.addAll(getFilteredNodeBs(versionId, objectId, vendor, false));
					break;

				case eNodeB:
					filtredNodes.addAll(getFilteredENodeBs(versionId, objectId, vendor, false));
					break;

				case RNC:
					filtredNodes.addAll(getFilteredRncs(versionId, objectId, vendor, false));
					break;

				case RanBs:
					filtredNodes.addAll(getFilteredRanBsNodes(versionId, objectId, vendor, false));
					break;

				case SRanController:
					filtredNodes.addAll(getFilteredSRanControllers(versionId, objectId, vendor, false));
					break;

				case TRX:
					filtredNodes.addAll(getFilteredTrxs(versionId, objectId, vendor, false));
					break;

				case ThreeGCell:
					filtredNodes.addAll(getFilteredThreeGCells(versionId, objectId, vendor, false));
					break;

				case GSM_CELL:
					filtredNodes.addAll(getFilteredGsmCells(versionId, objectId, vendor, false));
					break;

				case LTE_CELL:
//						filtredNodes.addAll(getFilteredLteCells(versionId, objectId,vendor, false));
					break;

				case AntennaSupport:
					filtredNodes.addAll(getFilteredAntennaSupports(versionId, objectId, vendor, false));
					break;

				case RadioAntenna:
					filtredNodes.addAll(getFilteredRadioAntennas(versionId, objectId, vendor, false));
					break;

				case Repeater:
					filtredNodes.addAll(getFilteredRepeaters(versionId, objectId, vendor, false));
					break;

				case Combiner:
					filtredNodes.addAll(getFilteredCombiners(versionId, objectId, vendor, false));
					break;

				case Splitter:
					filtredNodes.addAll(getFilteredSplitters(versionId, objectId, vendor, false));
					break;

				case TMA:
					filtredNodes.addAll(getFilteredTmas(versionId, objectId, vendor, false));
					break;

				case TMB:
					filtredNodes.addAll(getFilteredTmbs(versionId, objectId, vendor, false));
					break;

				case Jumper:
					filtredNodes.addAll(getFilteredJumpers(versionId, objectId, vendor, false));
					break;

				case Feeder:
					filtredNodes.addAll(getFilteredFeeders(versionId, objectId, vendor, false));
					break;

				case AntennaArm:
					filtredNodes.addAll(getFilteredAntennaArms(versionId, objectId, vendor, false));
					break;

				case AntennaSideArm:
					filtredNodes.addAll(getFilteredAntennaSideArms(versionId, objectId, vendor, false));
					break;

				case DXX:
					filtredNodes.addAll(getFilteredDxxs(versionId, objectId, vendor, false));
					break;

				case ATMSwitch:
					filtredNodes.addAll(getFilteredAtmSwitchs(versionId, objectId, vendor, false));
					break;

				case ADM:
					filtredNodes.addAll(getFilteredAdms(versionId, objectId, vendor, false));
					break;

				case SmartExtension:
					filtredNodes.addAll(getFilteredSmartExtensions(versionId, objectId, vendor, false));
					break;

				case IDU:
					filtredNodes.addAll(getFilteredIdus(versionId, objectId, vendor, false));
					break;

				case WDM:
					filtredNodes.addAll(getFilteredWdms(versionId, objectId, vendor, false));
					break;

				case DDF:
					filtredNodes.addAll(getFilteredGsmDfds(versionId, objectId, vendor, false));
					break;

				case MWANTENNA:
					// filtredNodes.addAll(getAntennaOnSites(versionId).stream().filter(obj ->
					// obj.getObjectId().equals(objectId)).collect(Collectors.toList()));
					break;

				case FIBER_DISTRIBUTION_FRAME:
					filtredNodes.addAll(getFilteredOdfs(versionId, objectId, vendor, false));
					break;

				case COPPER_DISTRIBUTION_FRAME:
					filtredNodes.addAll(getFilteredMdfs(versionId, objectId, vendor, false));
					break;

				default:
					break;
				}
			}
		return filtredNodes;
	}

	public List<NptObject<?>> getTelecomNodesByName(String versionId, String name, String vendor, String model,
			List<PossibleNodeType> nodeTypes) {

		List<NptObject<?>> filtredNodes = new ArrayList<NptObject<?>>();

		if (name != null && !name.isEmpty() && nodeTypes != null && !nodeTypes.isEmpty())
			for (PossibleNodeType nodeType : nodeTypes) {
				switch (nodeType) {
				case COREELEMENT:
					filtredNodes.addAll(getFilteredCoreElements(versionId, name, vendor, true));
					break;

				case IPCLK:
					filtredNodes.addAll(getFilteredIpclks(versionId, name, vendor, true));
					break;

				case MSC:
					filtredNodes.addAll(getFilteredMscs(versionId, name, vendor, true));
					break;

				case SGW:
					filtredNodes.addAll(getFilteredSgws(versionId, name, vendor, true));
					break;

				case SGSN:
					filtredNodes.addAll(getFilteredSgsns(versionId, name, vendor, true));
					break;

				case GGSN:
					filtredNodes.addAll(getFilteredGgsns(versionId, name, vendor, true));
					break;

				case MFS:
					filtredNodes.addAll(getFilteredMfss(versionId, name, vendor, true));
					break;

				case TRAU:
					filtredNodes.addAll(getFilteredTraus(versionId, name, vendor, true));
					break;

				case MSS:
					filtredNodes.addAll(getFilteredMsss(versionId, name, vendor, true));
					break;

				case MGW:
					filtredNodes.addAll(getFilteredMgws(versionId, name, vendor, true));
					break;

				case MME:
					filtredNodes.addAll(getFilteredMMEs(versionId, name, vendor, true));
					break;

				case TAC:
					filtredNodes.addAll(getFilteredTrackingAreas(versionId, name, vendor, true));
					break;

				case HLR:
					filtredNodes.addAll(getFilteredHlrs(versionId, name, vendor, true));
					break;

				case CGP:
					filtredNodes.addAll(getFilteredCgps(versionId, name, vendor, true));
					break;

				case HSS:
					filtredNodes.addAll(getFilteredHsss(versionId, name, vendor, true));
					break;

				case PGW:
					filtredNodes.addAll(getFilteredPgws(versionId, name, vendor, true));
					break;

				case Optical_Splitter:
					filtredNodes.addAll(getFilteredOpticalSplitters(versionId, name, vendor, true));
					break;

				case MDU:
					filtredNodes.addAll(getFilteredMDUs(versionId, name, vendor, true));
					break;

				case ONT:
					filtredNodes.addAll(getFilteredONTs(versionId, name, vendor, true));
					break;

				case MultiTechnologyAccess:
					filtredNodes.addAll(getFilteredMultiTechnologyAccesses(versionId, name, vendor, true));
					break;

				case XDSL_BOX:
					filtredNodes.addAll(getFilteredXDSLBoxs(versionId, name, vendor, true));
					break;

				case XDSL_SPLITTER:
					filtredNodes.addAll(getFilteredXDSLSplitters(versionId, name, vendor, true));
					break;

				case MiscTraffic:
					filtredNodes.addAll(getFilteredMiscTraffics(versionId, name, vendor, true));
					break;

				case Cloud:
					filtredNodes.addAll(getFilteredClouds(versionId, name, vendor, true));
					break;

				case Router:
					filtredNodes.addAll(getFilteredRouters(versionId, name, vendor, true));
					break;

				case EthernetSwitch:
					filtredNodes.addAll(getFilteredEthernetSwitchs(versionId, name, vendor, true));
					break;

				case SpliceModule:
					filtredNodes.addAll(getFilteredSpliceModules(versionId, name, vendor, true));
					break;

				case BTS:
					filtredNodes.addAll(getFilteredBtss(versionId, name, vendor, true));
					break;

				case BSC:
					filtredNodes.addAll(getFilteredBscs(versionId, name, vendor, true));
					break;

				case NodeB:
					filtredNodes.addAll(getFilteredNodeBs(versionId, name, vendor, true));
					break;

				case eNodeB:
					filtredNodes.addAll(getFilteredENodeBs(versionId, name, vendor, true));
					break;

				case RNC:
					filtredNodes.addAll(getFilteredRncs(versionId, name, vendor, true));
					break;

				case RanBs:
					filtredNodes.addAll(getFilteredRanBsNodes(versionId, name, vendor, true));
					break;

				case SRanController:
					filtredNodes.addAll(getFilteredSRanControllers(versionId, name, vendor, true));
					break;

				case TRX:
					filtredNodes.addAll(getFilteredTrxs(versionId, name, vendor, true));
					break;

				case ThreeGCell:
					filtredNodes.addAll(getFilteredThreeGCells(versionId, name, vendor, true));
					break;

				case GSM_CELL:
					filtredNodes.addAll(getFilteredGsmCells(versionId, name, vendor, true));
					break;

				case LTE_CELL:
//						filtredNodes.addAll(getFilteredLteCells(versionId, name,vendor, true));
					break;

				case AntennaSupport:
					filtredNodes.addAll(getFilteredAntennaSupports(versionId, name, vendor, true));
					break;

				case RadioAntenna:
					filtredNodes.addAll(getFilteredRadioAntennas(versionId, name, vendor, true));
					break;

				case Repeater:
					filtredNodes.addAll(getFilteredRepeaters(versionId, name, vendor, true));
					break;

				case Combiner:
					filtredNodes.addAll(getFilteredCombiners(versionId, name, vendor, true));
					break;

				case Splitter:
					filtredNodes.addAll(getFilteredSplitters(versionId, name, vendor, true));
					break;

				case TMA:
					filtredNodes.addAll(getFilteredTmas(versionId, name, vendor, true));
					break;

				case TMB:
					filtredNodes.addAll(getFilteredTmbs(versionId, name, vendor, true));
					break;

				case Jumper:
					filtredNodes.addAll(getFilteredJumpers(versionId, name, vendor, true));
					break;

				case Feeder:
					filtredNodes.addAll(getFilteredFeeders(versionId, name, vendor, true));
					break;

				case AntennaArm:
					filtredNodes.addAll(getFilteredAntennaArms(versionId, name, vendor, true));
					break;

				case AntennaSideArm:
					filtredNodes.addAll(getFilteredAntennaSideArms(versionId, name, vendor, true));
					break;

				case DXX:
					filtredNodes.addAll(getFilteredDxxs(versionId, name, vendor, true));
					break;

				case ATMSwitch:
					filtredNodes.addAll(getFilteredAtmSwitchs(versionId, name, vendor, true));
					break;

				case ADM:
					filtredNodes.addAll(getFilteredAdms(versionId, name, vendor, true));
					break;

				case SmartExtension:
					filtredNodes.addAll(getFilteredSmartExtensions(versionId, name, vendor, true));
					break;

				case IDU:
					filtredNodes.addAll(getFilteredIdus(versionId, name, vendor, true));
					break;

				case WDM:
					filtredNodes.addAll(getFilteredWdms(versionId, name, vendor, true));
					break;

				case DDF:
					filtredNodes.addAll(getFilteredGsmDfds(versionId, name, vendor, true));
					break;

				case MWANTENNA:
					// filtredNodes.addAll(getAntennaOnSites(versionId).stream().filter(obj ->
					// obj.getname().equals(name)).collect(Collectors.toList()));
					break;

				case FIBER_DISTRIBUTION_FRAME:
					filtredNodes.addAll(getFilteredOdfs(versionId, name, vendor, true));
					break;

				case COPPER_DISTRIBUTION_FRAME:
					filtredNodes.addAll(getFilteredMdfs(versionId, name, vendor, true));
					break;

				default:
					break;
				}
			}
		return filtredNodes;

	}

	public Collection<CoreElement> getFilteredCoreElements(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QCoreElement qCoreElement = QCoreElement.coreElement;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qCoreElement.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qCoreElement.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qCoreElement.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//	    	predicate.and(qCoreElement.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getCoreElementService().findAnyMatching(predicate);
	}

	public Collection<Ipclk> getFilteredIpclks(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QIpclk qIpclk = QIpclk.ipclk;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qIpclk.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qIpclk.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qIpclk.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qCoreElement.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getIpclkService().findAnyMatching(predicate);
	}

	public Collection<Msc> getFilteredMscs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMsc qMsc = QMsc.msc;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMsc.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMsc.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMsc.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qMsc.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMscService().findAnyMatching(predicate);
	}

	public Collection<SGW> getFilteredSgws(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QSGW qsgw = QSGW.sGW;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qsgw.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qsgw.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qsgw.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qsgw.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getSGWService().findAnyMatching(predicate);
	}

	public Collection<Sgsn> getFilteredSgsns(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QSgsn qsgsn = QSgsn.sgsn;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qsgsn.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qsgsn.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qsgsn.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qsgsn.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getSgsnService().findAnyMatching(predicate);
	}

	public Collection<Ggsn> getFilteredGgsns(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QGgsn qGgsn = QGgsn.ggsn;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qGgsn.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qGgsn.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qGgsn.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qsgsn.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getGgsnService().findAnyMatching(predicate);
	}

	public Collection<Mfs> getFilteredMfss(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMfs qMfs = QMfs.mfs;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMfs.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMfs.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMfs.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qMfs.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMfsService().findAnyMatching(predicate);
	}

	public Collection<Trau> getFilteredTraus(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QTrau qTrau = QTrau.trau;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qTrau.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qTrau.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qTrau.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qTrau.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getTrauService().findAnyMatching(predicate);
	}

	public Collection<Mss> getFilteredMsss(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMss qMss = QMss.mss;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMss.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMss.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMss.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qMss.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMssService().findAnyMatching(predicate);
	}

	public Collection<Mgw> getFilteredMgws(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMgw qMgw = QMgw.mgw;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMgw.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMgw.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMgw.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qMgw.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMgwService().findAnyMatching(predicate);
	}

	public Collection<MME> getFilteredMMEs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMME qMME = QMME.mME;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMME.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMME.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMME.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
			// predicate.and(qMME.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMmeService().findAnyMatching(predicate);
	}

	public Collection<TrackingArea> getFilteredTrackingAreas(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QTrackingArea qTrackingArea = QTrackingArea.trackingArea;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qTrackingArea.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qTrackingArea.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qTrackingArea.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//	    	predicate.and(qTrackingArea.ve.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getTrackingAreaService().findAnyMatching(predicate);
	}

	public Collection<Hlr> getFilteredHlrs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QHlr qHlr = QHlr.hlr;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qHlr.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qHlr.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qHlr.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qHlr.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getHlrService().findAnyMatching(predicate);
	}

	public Collection<Cgp> getFilteredCgps(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QCgp qCgp = QCgp.cgp;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qCgp.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qCgp.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qCgp.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qCgp.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getCgpService().findAnyMatching(predicate);
	}

	public Collection<Hss> getFilteredHsss(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QHss qHss = QHss.hss;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qHss.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qHss.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qHss.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qHss.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getHssService().findAnyMatching(predicate);
	}

	public Collection<Pgw> getFilteredPgws(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QPgw qPgw = QPgw.pgw;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qPgw.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qPgw.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qPgw.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qHss.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getPgwService().findAnyMatching(predicate);
	}

	public Collection<OpticalSplitter> getFilteredOpticalSplitters(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QOpticalSplitter qOpticalSplitter = QOpticalSplitter.opticalSplitter;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qOpticalSplitter.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qOpticalSplitter.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qOpticalSplitter.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qOpticalSplitter.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getOpticalSplitterService().findAnyMatching(predicate);
	}

	public Collection<MDU> getFilteredMDUs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMDU qmdu = QMDU.mDU;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qmdu.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qmdu.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qmdu.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qmdu.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMduService().findAnyMatching(predicate);
	}

	public Collection<ONT> getFilteredONTs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QONT qONT = QONT.oNT;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qONT.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qONT.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qONT.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qONT.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getOntService().findAnyMatching(predicate);
	}

	public Collection<MultiTechnologyAccess> getFilteredMultiTechnologyAccesses(String versionId, String identifier,
			String vendor, boolean isFilterByName) {
		QMultiTechnologyAccess qMultiTechnologyAccess = QMultiTechnologyAccess.multiTechnologyAccess;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMultiTechnologyAccess.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMultiTechnologyAccess.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMultiTechnologyAccess.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qMultiTechnologyAccess.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService().findAnyMatching(predicate);
	}

	public Collection<XDSLBox> getFilteredXDSLBoxs(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QXDSLBox qXDSLBox = QXDSLBox.xDSLBox;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qXDSLBox.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qXDSLBox.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qXDSLBox.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qXDSLBox.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getXdslBoxService().findAnyMatching(predicate);
	}

	public Collection<XDSLSplitter> getFilteredXDSLSplitters(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QXDSLSplitter qXDSLSplitter = QXDSLSplitter.xDSLSplitter;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qXDSLSplitter.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qXDSLSplitter.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qXDSLSplitter.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qXDSLSplitter.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getXdslSplitterService().findAnyMatching(predicate);
	}

	public Collection<MiscTraffic> getFilteredMiscTraffics(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QMiscTraffic qMiscTraffic = QMiscTraffic.miscTraffic;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMiscTraffic.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMiscTraffic.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMiscTraffic.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qMiscTraffic.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMiscTrafficService().findAnyMatching(predicate);
	}

	public Collection<Cloud> getFilteredClouds(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QCloud qCloud = QCloud.cloud;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qCloud.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qCloud.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qCloud.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qCloud.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getCloudService().findAnyMatching(predicate);
	}

	public Collection<Router> getFilteredRouters(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QRouter qRouter = QRouter.router;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qRouter.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qRouter.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qRouter.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qCloud.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getRouterService().findAnyMatching(predicate);
	}

	public Collection<EthernetSwitch> getFilteredEthernetSwitchs(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QEthernetSwitch qEthernetSwitch = QEthernetSwitch.ethernetSwitch;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qEthernetSwitch.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qEthernetSwitch.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qEthernetSwitch.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qEthernetSwitch.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getEthernetSwitchService().findAnyMatching(predicate);
	}

	public Collection<SpliceModule> getFilteredSpliceModules(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QSpliceModule qSpliceModule = QSpliceModule.spliceModule;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qSpliceModule.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qSpliceModule.id.equalsIgnoreCase(identifier));
//				predicate.and(qSpliceModule.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qSpliceModule.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qSpliceModule.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getSpliceModuleService().findAnyMatching(predicate);
	}

	public Collection<Bts> getFilteredBtss(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QBts qBts = QBts.bts;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qBts.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qBts.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qBts.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qBts.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getBtsService().findAnyMatching(predicate);
	}

	public Collection<Bsc> getFilteredBscs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QBsc qBsc = QBsc.bsc;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qBsc.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qBsc.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qBsc.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qBsc.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getBscService().findAnyMatching(predicate);
	}

	public Collection<NodeB> getFilteredNodeBs(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QNodeB qNodeB = QNodeB.nodeB;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qNodeB.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qNodeB.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qNodeB.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qNodeB.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getNodeBService().findAnyMatching(predicate);
	}

	public Collection<ENodeB> getFilteredENodeBs(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QENodeB qENodeB = QENodeB.eNodeB;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qENodeB.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qENodeB.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qENodeB.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qENodeB.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getEnodeBService().findAnyMatching(predicate);
	}

	public Collection<Rnc> getFilteredRncs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QRnc qRnc = QRnc.rnc;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qRnc.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qRnc.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qRnc.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qRnc.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getRncService().findAnyMatching(predicate);
	}

	public Collection<RanBsNode> getFilteredRanBsNodes(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QRanBsNode qRanBsNode = QRanBsNode.ranBsNode;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qRanBsNode.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qRanBsNode.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qRanBsNode.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qRanBsNode.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getRanBsNodeService().findAnyMatching(predicate);
	}

	public Collection<SRanController> getFilteredSRanControllers(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QSRanController qSRanController = QSRanController.sRanController;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qSRanController.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qSRanController.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qSRanController.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qSRanController.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getSRanControllerService().findAnyMatching(predicate);
	}

	public Collection<Trx> getFilteredTrxs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QTrx qTrx = QTrx.trx;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qTrx.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qTrx.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
//	        predicate.and(qTrx.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//	    	predicate.and(qTrx.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getTrxService().findAnyMatching(predicate);
	}

	public Collection<ThreeGCell> getFilteredThreeGCells(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QThreeGCell qThreeGCell = QThreeGCell.threeGCell;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qThreeGCell.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qThreeGCell.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
//	        predicate.and(qThreeGCell.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qSRanController.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getThreeGCellService().findAnyMatching(predicate);
	}

	public Collection<GsmCell> getFilteredGsmCells(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QGsmCell qGsmCell = QGsmCell.gsmCell;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qGsmCell.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qGsmCell.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
//	        predicate.and(qGsmCell.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qSRanController.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getGsmCellService().findAnyMatching(predicate);
	}

	public Collection<LteCell> getFilteredLteCells(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QLteCell qLteCell = QLteCell.lteCell;
		QNodeB qnode = QNodeB.nodeB;
		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qnode.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qnode.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
//	        predicate.and(qLteCell.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qLteCell.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getLteCellService().findAnyMatching(predicate);
	}

	public Collection<AntennaSupport> getFilteredAntennaSupports(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QAntennaSupport qAntennaSupport = QAntennaSupport.antennaSupport;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qAntennaSupport.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qAntennaSupport.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qAntennaSupport.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qAntennaSupport.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getAntennaSupportService().findAnyMatching(predicate);
	}

	public Collection<RadioAntenna> getFilteredRadioAntennas(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QRadioAntenna qRadioAntenna = QRadioAntenna.radioAntenna;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qRadioAntenna.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qRadioAntenna.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qRadioAntenna.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qSRanController.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getRadioAntennaService().findAnyMatching(predicate);
	}

	public Collection<Repeater> getFilteredRepeaters(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QRepeater qRepeater = QRepeater.repeater;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qRepeater.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qRepeater.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qRepeater.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qRepeater.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getRepeaterService().findAnyMatching(predicate);
	}

	public Collection<Combiner> getFilteredCombiners(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QCombiner qCombiner = QCombiner.combiner;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qCombiner.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qCombiner.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qCombiner.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qRepeater.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getCombinerService().findAnyMatching(predicate);
	}

	public Collection<Splitter> getFilteredSplitters(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QSplitter qSplitter = QSplitter.splitter;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qSplitter.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qSplitter.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qSplitter.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qRepeater.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getSplitterService().findAnyMatching(predicate);
	}

	public Collection<Tma> getFilteredTmas(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QTma qTma = QTma.tma;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qTma.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qTma.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qTma.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qRepeater.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getTmaService().findAnyMatching(predicate);
	}

	public Collection<Tmb> getFilteredTmbs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QTmb qTmb = QTmb.tmb;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qTmb.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qTmb.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qTmb.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qTmb.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getTmbService().findAnyMatching(predicate);
	}

	public Collection<Jumper> getFilteredJumpers(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QJumper qJumper = QJumper.jumper;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qJumper.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qJumper.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qJumper.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qJumper.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getJumperService().findAnyMatching(predicate);
	}

	public Collection<Feeder> getFilteredFeeders(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QFeeder qFeeder = QFeeder.feeder;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qFeeder.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qFeeder.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qFeeder.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qFeeder.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getFeederService().findAnyMatching(predicate);
	}

	public Collection<AntennaArm> getFilteredAntennaArms(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QAntennaArm qAntennaArm = QAntennaArm.antennaArm;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qAntennaArm.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qAntennaArm.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qAntennaArm.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qAntennaArm.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getAntennaArmService().findAnyMatching(predicate);
	}

	public Collection<AntennaSideArm> getFilteredAntennaSideArms(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QAntennaSideArm qAntennaSideArm = QAntennaSideArm.antennaSideArm;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qAntennaSideArm.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qAntennaSideArm.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qAntennaSideArm.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qAntennaArm.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getAntennaSideArmService().findAnyMatching(predicate);
	}

	public Collection<Dxx> getFilteredDxxs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QDxx qDxx = QDxx.dxx;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qDxx.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qDxx.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qDxx.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qDxx.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getDxxService().findAnyMatching(predicate);
	}

	public Collection<AtmSwitch> getFilteredAtmSwitchs(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QAtmSwitch qAtmSwitch = QAtmSwitch.atmSwitch;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qAtmSwitch.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qAtmSwitch.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qAtmSwitch.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qAtmSwitch.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getAtmSwitchService().findAnyMatching(predicate);
	}

	public Collection<Adm> getFilteredAdms(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QAdm qAdm = QAdm.adm;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qAdm.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qAdm.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qAdm.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qAdm.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getAdmService().findAnyMatching(predicate);
	}

	public Collection<SmartExtension> getFilteredSmartExtensions(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QSmartExtension qSmartExtension = QSmartExtension.smartExtension;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qSmartExtension.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qSmartExtension.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qSmartExtension.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qSmartExtension.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getSmartExtensionService().findAnyMatching(predicate);
	}

	public Collection<Idu> getFilteredIdus(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QIdu qIdu = QIdu.idu;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qIdu.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qIdu.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qIdu.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qIdu.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getIduService().findAnyMatching(predicate);
	}

	public Collection<Wdm> getFilteredWdms(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QWdm qWdm = QWdm.wdm;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qWdm.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qWdm.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qWdm.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qWdm.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getWdmService().findAnyMatching(predicate);
	}

	public Collection<GsmDfd> getFilteredGsmDfds(String versionId, String identifier, String vendor,
			boolean isFilterByName) {
		QGsmDfd qGsmDfd = QGsmDfd.gsmDfd;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qGsmDfd.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qGsmDfd.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qGsmDfd.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qGsmDfd.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getGsmDfdService().findAnyMatching(predicate);
	}

	public Collection<Odf> getFilteredOdfs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QOdf qOdf = QOdf.odf;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qOdf.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qOdf.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qOdf.versionId.equalsIgnoreCase(versionId));
		}

		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qOdf.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getOdfService().findAnyMatching(predicate);
	}

	public Collection<Mdf> getFilteredMdfs(String versionId, String identifier, String vendor, boolean isFilterByName) {
		QMdf qMdf = QMdf.mdf;

		BooleanBuilder predicate = new BooleanBuilder();

		if (identifier != null) {
			if (isFilterByName)
				predicate.and(qMdf.name.equalsIgnoreCase(identifier));
			else
				predicate.and(qMdf.objectId.equalsIgnoreCase(identifier));
		}

		if (versionId != null && !versionId.isEmpty()) {
			predicate.and(qMdf.versionId.equalsIgnoreCase(versionId));
		}
		if (vendor != null && !vendor.isEmpty()) {
//    	predicate.and(qMdf.vendor.equalsIgnoreCase(vendor));
		}
		return UcmdbServiceProvider.getInstance().getMdfService().findAnyMatching(predicate);
	}

	@SuppressWarnings("rawtypes")
	public List<TelecomNodeBean> getNodesOnSite(String versionId, boolean withxDF, boolean withNodeComponents,
			String siteId, NEPBundles module) {

		List<TelecomNodeBean> nodes = new ArrayList<TelecomNodeBean>();

		BscService bscService = UcmdbServiceProvider.getInstance().getBscService();
		BTSService btsService = UcmdbServiceProvider.getInstance().getBtsService();
		NodeBService nodeBService = UcmdbServiceProvider.getInstance().getNodeBService();
		ENodeBService eNodeBService = UcmdbServiceProvider.getInstance().getENodeBService();
		RncService rncService = UcmdbServiceProvider.getInstance().getRncService();
		RanBsNodeService ranBsNodeService = UcmdbServiceProvider.getInstance().getRanBsNodeService();
		SRanControllerService sRanControllerService = UcmdbServiceProvider.getInstance().getSRanControllerService();
		TrauService trauService = UcmdbServiceProvider.getInstance().getTrauService();
		MfsService mfsService = UcmdbServiceProvider.getInstance().getMfsService();
		CgpService cgpService = UcmdbServiceProvider.getInstance().getCgpService();
		IpclkService ipclkService = UcmdbServiceProvider.getInstance().getIpclkService();

		MscService mscService = UcmdbServiceProvider.getInstance().getMscService();
		MMEService mmeService = UcmdbServiceProvider.getInstance().getMmeService();
		GgsnService ggsnService = UcmdbServiceProvider.getInstance().getGgsnService();
		SgsnService sgsnService = UcmdbServiceProvider.getInstance().getSgsnService();
		HssService hssService = UcmdbServiceProvider.getInstance().getHssService();
		PgwService pgwService = UcmdbServiceProvider.getInstance().getPgwService();
		MssService mssService = UcmdbServiceProvider.getInstance().getMssService();
		MgwService mgwService = UcmdbServiceProvider.getInstance().getMgwService();

		GsmDfdService gsmDfdService = UcmdbServiceProvider.getInstance().getGsmDfdService();
		MdfService mdfService = UcmdbServiceProvider.getInstance().getMdfService();

		DxxService dxxService = UcmdbServiceProvider.getInstance().getDxxService();
		RouterService routerService = UcmdbServiceProvider.getInstance().getRouterService();
		EthernetSwitchService ethernetSwitchService = UcmdbServiceProvider.getInstance().getEthernetSwitchService();
		AdmService admService = UcmdbServiceProvider.getInstance().getAdmService();
		WdmService wdmService = UcmdbServiceProvider.getInstance().getWdmService();
		BatteryService batteryService = UcmdbServiceProvider.getInstance().getBatteryService();
		GeneratorService generatorService = UcmdbServiceProvider.getInstance().getGeneratorService();
		IduService iduService = UcmdbServiceProvider.getInstance().getIduService();
		AtmSwitchServcie atmSwitchService = UcmdbServiceProvider.getInstance().getAtmSwitchService();
		SmartExtensionService smartExtensionService = UcmdbServiceProvider.getInstance().getSmartExtensionService();
		MiscTrafficService miscTrafficService = UcmdbServiceProvider.getInstance().getMiscTrafficService();
		OdfService odfService = UcmdbServiceProvider.getInstance().getOdfService();
		MduService mduService = UcmdbServiceProvider.getInstance().getMduService();
		OntService ontService = UcmdbServiceProvider.getInstance().getOntService();
		XdslBoxService xdslBoxService = UcmdbServiceProvider.getInstance().getXdslBoxService();
		XdslSplitterService xdslSplitterService = UcmdbServiceProvider.getInstance().getXdslSplitterService();
		MultiTechnologyAccessService mtaService = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService();
		OpticalSplitterService opticalSplitterService = UcmdbServiceProvider.getInstance().getOpticalSplitterService();
		MaskService maskService = UcmdbServiceProvider.getInstance().getMaskService();
		CoreElementService coreElementService = UcmdbServiceProvider.getInstance().getCoreElementService();
		SGWService sgwService = UcmdbServiceProvider.getInstance().getSgwService();
		HlrService hlrService = UcmdbServiceProvider.getInstance().getHlrService();

		Collection<Bsc> bscsBySiteIds = bscService
				.findAnyMatching(QBsc.bsc.versionId.eq(versionId).and(QBsc.bsc.site.eq(siteId)));

		List<Bsc> realBscs = bscsBySiteIds.stream().filter(bsc -> !(bsc instanceof Role2GController))
				.collect(Collectors.toList());

		nodes.addAll(realBscs);

		nodes.addAll(btsService.findAnyMatching(QBts.bts.versionId.eq(versionId).and(QBts.bts.site.eq(siteId))));

		nodes.addAll(
				nodeBService.findAnyMatching(QNodeB.nodeB.versionId.eq(versionId).and(QNodeB.nodeB.site.eq(siteId))));

		nodes.addAll(eNodeBService
				.findAnyMatching(QENodeB.eNodeB.versionId.eq(versionId).and(QENodeB.eNodeB.site.eq(siteId))));

		nodes.addAll(rncService.findAnyMatching(QRnc.rnc.versionId.eq(versionId).and(QRnc.rnc.site.eq(siteId))));

		nodes.addAll(ranBsNodeService.findAnyMatching(
				QRanBsNode.ranBsNode.versionId.eq(versionId).and(QRanBsNode.ranBsNode.site.eq(siteId))));

		nodes.addAll(sRanControllerService.findAnyMatching(QSRanController.sRanController.versionId.eq(versionId)
				.and(QSRanController.sRanController.site.eq(siteId))));

		nodes.addAll(trauService.findAnyMatching(QTrau.trau.versionId.eq(versionId).and(QTrau.trau.site.eq(siteId))));

		nodes.addAll(mfsService.findAnyMatching(QMfs.mfs.versionId.eq(versionId).and(QMfs.mfs.site.eq(siteId))));

		nodes.addAll(cgpService.findAnyMatching(QCgp.cgp.versionId.eq(versionId).and(QCgp.cgp.site.eq(siteId))));

		nodes.addAll(
				ipclkService.findAnyMatching(QIpclk.ipclk.versionId.eq(versionId).and(QIpclk.ipclk.site.eq(siteId))));

		if (module == null || module == NEPBundles.npt) {
			nodes.addAll(mscService.findAnyMatching(QMsc.msc.versionId.eq(versionId).and(QMsc.msc.site.eq(siteId))));
			nodes.addAll(mmeService.findAnyMatching(QMME.mME.versionId.eq(versionId).and(QMME.mME.site.eq(siteId))));
			nodes.addAll(
					ggsnService.findAnyMatching(QGgsn.ggsn.versionId.eq(versionId).and(QGgsn.ggsn.site.eq(siteId))));
			nodes.addAll(
					sgsnService.findAnyMatching(QSgsn.sgsn.versionId.eq(versionId).and(QSgsn.sgsn.site.eq(siteId))));
			nodes.addAll(hssService.findAnyMatching(QHss.hss.versionId.eq(versionId).and(QHss.hss.site.eq(siteId))));
			nodes.addAll(pgwService.findAnyMatching(QPgw.pgw.versionId.eq(versionId).and(QPgw.pgw.site.eq(siteId))));
			nodes.addAll(mssService.findAnyMatching(QMss.mss.versionId.eq(versionId).and(QMss.mss.site.eq(siteId))));
			nodes.addAll(mgwService.findAnyMatching(QMgw.mgw.versionId.eq(versionId).and(QMgw.mgw.site.eq(siteId))));

			if (withxDF) {
				nodes.addAll(gsmDfdService
						.findAnyMatching(QGsmDfd.gsmDfd.versionId.eq(versionId).and(QGsmDfd.gsmDfd.site.eq(siteId))));
				nodes.addAll(
						mdfService.findAnyMatching(QMdf.mdf.versionId.eq(versionId).and(QMdf.mdf.site.eq(siteId))));
			}

			nodes.addAll(dxxService.findAnyMatching(QDxx.dxx.versionId.eq(versionId).and(QDxx.dxx.site.eq(siteId))));

			nodes.addAll(routerService
					.findAnyMatching(QRouter.router.versionId.eq(versionId).and(QRouter.router.site.eq(siteId))));

			nodes.addAll(ethernetSwitchService.findAnyMatching(QEthernetSwitch.ethernetSwitch.versionId.eq(versionId)
					.and(QEthernetSwitch.ethernetSwitch.site.eq(siteId))));

			nodes.addAll(admService.findAnyMatching(QAdm.adm.versionId.eq(versionId).and(QAdm.adm.site.eq(siteId))));

			nodes.addAll(wdmService.findAnyMatching(QWdm.wdm.versionId.eq(versionId).and(QWdm.wdm.site.eq(siteId))));

//		    nodes.addAll(batteryService.findAll(filters));
			nodes.addAll(generatorService.findAnyMatching(
					QGenerator.generator.versionId.eq(versionId).and(QGenerator.generator.site.eq(siteId))));

			nodes.addAll(iduService.findAnyMatching(QIdu.idu.versionId.eq(versionId).and(QIdu.idu.site.eq(siteId))));

			nodes.addAll(atmSwitchService.findAnyMatching(
					QAtmSwitch.atmSwitch.versionId.eq(versionId).and(QAtmSwitch.atmSwitch.site.eq(siteId))));

			nodes.addAll(smartExtensionService.findAnyMatching(QSmartExtension.smartExtension.versionId.eq(versionId)
					.and(QSmartExtension.smartExtension.site.eq(siteId))));

			nodes.addAll(miscTrafficService.findAnyMatching(
					QMiscTraffic.miscTraffic.versionId.eq(versionId).and(QMiscTraffic.miscTraffic.site.eq(siteId))));

			nodes.addAll(odfService.findAnyMatching(QOdf.odf.versionId.eq(versionId).and(QOdf.odf.site.eq(siteId))));

			nodes.addAll(mduService.findAnyMatching(QMDU.mDU.versionId.eq(versionId).and(QMDU.mDU.site.eq(siteId))));

			nodes.addAll(ontService.findAnyMatching(QONT.oNT.versionId.eq(versionId).and(QONT.oNT.site.eq(siteId))));

			nodes.addAll(xdslBoxService
					.findAnyMatching(QXDSLBox.xDSLBox.versionId.eq(versionId).and(QXDSLBox.xDSLBox.site.eq(siteId))));

			nodes.addAll(xdslSplitterService.findAnyMatching(QXDSLSplitter.xDSLSplitter.versionId.eq(versionId)
					.and(QXDSLSplitter.xDSLSplitter.site.eq(siteId))));

			nodes.addAll(mtaService.findAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(versionId)
					.and(QMultiTechnologyAccess.multiTechnologyAccess.site.eq(siteId))));

			nodes.addAll(opticalSplitterService.findAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(versionId)
					.and(QOpticalSplitter.opticalSplitter.site.eq(siteId))));

			nodes.addAll(
					maskService.findAnyMatching(QMask.mask.versionId.eq(versionId).and(QMask.mask.site.eq(siteId))));

			nodes.addAll(coreElementService.findAnyMatching(
					QCoreElement.coreElement.versionId.eq(versionId).and(QCoreElement.coreElement.site.eq(siteId))));

			nodes.addAll(sgwService.findAnyMatching(QSGW.sGW.versionId.eq(versionId).and(QSGW.sGW.site.eq(siteId))));

			nodes.addAll(hlrService.findAnyMatching(QHlr.hlr.versionId.eq(versionId).and(QHlr.hlr.site.eq(siteId))));
		}
		return nodes;

	}

	public List<NptObject<?>> getElementsOnSite(String versionId, String siteId, NEPBundles module) {
		List<NptObject<?>> nodes = new ArrayList<NptObject<?>>();
		if (module == NEPBundles.ran) {
			Map<String, String> filters = new HashMap<String, String>();
			filters.put("versionId", versionId);
			filters.put("site", siteId);

			RepeaterService repeaterService = UcmdbServiceProvider.getInstance().getRepeaterService();
			RadioAntennaService radioAntennaService = UcmdbServiceProvider.getInstance().getRadioAntennaService();
			AntennaArmService antennaArmService = UcmdbServiceProvider.getInstance().getAntennaArmService();
			AntennaSupportService antennaSupportService = UcmdbServiceProvider.getInstance().getAntennaSupportService();
			SplitterService splitterService = UcmdbServiceProvider.getInstance().getSplitterService();
			CombinerService combinerService = UcmdbServiceProvider.getInstance().getCombinerService();
			JumperService jumperService = UcmdbServiceProvider.getInstance().getJumperService();
			FeederService feederService = UcmdbServiceProvider.getInstance().getFeederService();
			TmaService tmaService = UcmdbServiceProvider.getInstance().getTmaService();
			TmbService tmbService = UcmdbServiceProvider.getInstance().getTmbService();

			nodes.addAll(repeaterService.findAnyMatching(
					QRepeater.repeater.versionId.eq(versionId).and(QRepeater.repeater.site.eq(siteId))));
			nodes.addAll(radioAntennaService.findAnyMatching(QRadioAntenna.radioAntenna.versionId.eq(versionId)
					.and(QRadioAntenna.radioAntenna.site.eq(siteId))));
			nodes.addAll(antennaArmService.findAnyMatching(
					QAntennaArm.antennaArm.versionId.eq(versionId).and(QAntennaArm.antennaArm.site.eq(siteId))));

			nodes.addAll(antennaSupportService.findAnyMatching(QAntennaSupport.antennaSupport.versionId.eq(versionId)
					.and(QAntennaSupport.antennaSupport.site.eq(siteId))));

			nodes.addAll(splitterService.findAnyMatching(
					QSplitter.splitter.versionId.eq(versionId).and(QSplitter.splitter.site.eq(siteId))));

			nodes.addAll(combinerService.findAnyMatching(
					QCombiner.combiner.versionId.eq(versionId).and(QCombiner.combiner.site.eq(siteId))));

			nodes.addAll(jumperService
					.findAnyMatching(QJumper.jumper.versionId.eq(versionId).and(QJumper.jumper.site.eq(siteId))));

			nodes.addAll(feederService
					.findAnyMatching(QFeeder.feeder.versionId.eq(versionId).and(QFeeder.feeder.site.eq(siteId))));

			nodes.addAll(tmaService.findAnyMatching(QTma.tma.versionId.eq(versionId).and(QTma.tma.site.eq(siteId))));

			nodes.addAll(tmbService.findAnyMatching(QTmb.tmb.versionId.eq(versionId).and(QTmb.tmb.site.eq(siteId))));

		}

		return nodes;
	}

	public Map<String, Set<CircuitTraffic>> getReservedInterfacesForCircuits(String versionId, String nodeId) {
		Map<String, Set<CircuitTraffic>> results = new HashMap<String, Set<CircuitTraffic>>();

		InvNode node = UcmdbServiceProvider.getInstance().getVersionService().findByVersionIdAndNodeId(versionId,
				nodeId);
		for (CircuitTraffic o : UcmdbServiceProvider.getInstance().getCircuitTrafficService()
				.getCircuitMainTraffics(versionId)) {
			String intOutInterface = null;

			if (o.getNodeId() != null && o.getNodeId().equals(nodeId))
				intOutInterface = o.getInInterface();

			else if (o.getNodeId() != null) {
//				InvNode node = findByVersionIdAndNodeId(versionId, o.getNodeId());
				String parent = node.getParentNodeId();

				if (parent != null && parent.equals(nodeId))
					intOutInterface = o.getOutInterface();
			}

			if (intOutInterface != null) {

				NodeInterface inOutNode = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.loadById(intOutInterface);
				String key = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getKey(inOutNode);

				Set<CircuitTraffic> value = results.get(key);

				if (value == null) {
					value = new HashSet<CircuitTraffic>();
					results.put(key, value);
				}

				value.add(o);
			}
		}

		return results;
	}

	public String getCGI(String versionId, Cell cell, CellTechnology type) {
		StringBuffer cgi = new StringBuffer();

		if (versionId == null || cell == null || type == null) {
			return "";
		}

		Version version = UcmdbServiceProvider.getInstance().getVersionService().loadById(versionId);
		if (version == null) {
			return "";
		}

		switch (type) {
		case GSM: {
			GsmCell gsmCell = (GsmCell) cell;

			Bts bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(gsmCell.getBts());
			cgi.append(getCGIFragment(version.getMcc(), 3)).append("-");
			cgi.append(getCGIFragment(version.getMnc(), 2)).append("-");

			String lac = UcmdbServiceProvider.getInstance().getGsmCellService()
					.findGsmLocationAreaObjectIdByCellId(gsmCell, bts);
			if (lac != null) {
				cgi.append(getCGIFragment(lac, 5)).append("-");
			}

			String cid = cell.getElementNodeId() == null ? "" : cell.getElementNodeId();
			if (lac != null) {
				cid = cid.replaceFirst(lac + "_", "");
			}
			cgi.append(getCGIFragment(cid, 5));
			break;
		}

		case UMTS: {
			ThreeGCell threeGcell = (ThreeGCell) cell;
			cgi.append(getCGIFragment(version.getMcc(), 3)).append("-");
			cgi.append(getCGIFragment(version.getMnc(), 2)).append("-");

			String lac = null;
			if (threeGcell != null)
				lac = UcmdbServiceProvider.getInstance().getThreeGCellService()
						.findThreeGLocationAreaObjectIdByCell(threeGcell);
			if (lac != null) {
				cgi.append(getCGIFragment(lac, 5)).append("-");
			}

			String cid = threeGcell.getElementNodeId() == null ? "" : threeGcell.getElementNodeId();
			if (lac != null) {
				cid = cid.replaceFirst(lac + "_", "");
			}
			cgi.append(getCGIFragment(cid, 5));
			break;
		}

		case LTE: {
			LteCell lteCell = (LteCell) cell;
			ENodeB eNodeB = UcmdbServiceProvider.getInstance().getEnodeBService().loadById(lteCell.getEnodeb());
			if (eNodeB == null)
				break;

			cgi.append(getCGIFragment(version.getMcc(), 3)).append("-");
			cgi.append(getCGIFragment(version.getMnc(), 2)).append("-");

			String tac = UcmdbServiceProvider.getInstance().getLteCellService()
					.findTrackingAreaObjectIdByCellId(lteCell);
			if (tac != null) {
				cgi.append(getCGIFragment(tac, 7)).append("-");
			}

			String cid = cell.getElementNodeId() == null ? "" : cell.getElementNodeId();
			if (tac != null) {
				cid = cid.replaceFirst(tac + "_", "");
			}
			cgi.append(getCGIFragment(cid, 3));
			break;
		}

		default:
			break;
		}

		return cgi.toString();
	}

	public String getCGIFragment(String value, int nb) {
		int X = 0;
		if (value != null) {
			X = value.length() - nb;
			if (X > 0) {
				value = value.substring(0, nb);
			} else if (X < 0) {
				for (int i = 0; i < Math.abs(X); i++) {
					value = value.replace(value, "0" + value);
				}
			}
		} else {
			value = "";
			for (int i = 0; i < nb - X; i++) {
				value += 0;
			}
		}
		return value;
	}

	public String getAdditionalInfoElementObjectId(String versionId, ElementAdditionalInfo info) {

		switch (info.getElementType()) {
		case Site:
			return getSite(versionId, info.getElementId()).getObjectId();
		case WDM:
			return getWdm(versionId, info.getElementId()).getObjectId();
		case BTS:
			return getBts(versionId, info.getElementId()).getObjectId();
		case BSC:
			return getBsc(versionId, info.getElementId()).getObjectId();
		case NodeB:
			return getNodeB(versionId, info.getElementId()).getObjectId();
		case eNodeB:
			return getENodeB(versionId, info.getElementId()).getObjectId();
		case RNC:
			return getRnc(versionId, info.getElementId()).getObjectId();
		case TrLink:
			return getTrLink(versionId, info.getElementId()).getObjectId();
		case IDU:
			return getIdu(versionId, info.getElementId()).getObjectId();
		case ADM:
			return getAdm(versionId, info.getElementId()).getObjectId();
		case AtmSwitch:
			return getAtmSwitch(versionId, info.getElementId()).getObjectId();
		case SmartExtension:
			return getSmartExtension(versionId, info.getElementId()).getObjectId();
		case EthernetSwitch:
			return getEthernetSwitch(versionId, info.getElementId()).getObjectId();
		case Router:
			return getRouter(versionId, info.getElementId()).getObjectId();
		case MSC:
			return getMsc(versionId, info.getElementId()).getObjectId();
		case MGW:
			return getMgw(versionId, info.getElementId()).getObjectId();
		case MSS:
			return getMss(versionId, info.getElementId()).getObjectId();
		case SGSN:
			return getSgsn(versionId, info.getElementId()).getObjectId();
		case GGSN:
			return getGgsn(versionId, info.getElementId()).getObjectId();
		case Circuit_Traffic:
			return getCircuitTrafficById(versionId, info.getElementId()).getObjectId();
		case SRanBS:
			return getRanBs(versionId, info.getElementId()).getObjectId();
		case Battery:
			return getBattery(versionId, info.getElementId()).getObjectId();
		case Generator:
			return getGenerator(versionId, info.getElementId()).getObjectId();
		case MDU:
			return getMdu(versionId, info.getElementId()).getObjectId();
		case MDF:
			return getMdf(versionId, info.getElementId()).getObjectId();
		case ONT:
			return getONT(versionId, info.getElementId()).getObjectId();
		case Optical_Splitter:
			return getOpticalSplitter(versionId, info.getElementId()).getObjectId();
		case MultiTechnologyAccess:
			return getMultiTechnologyAccess(versionId, info.getElementId()).getObjectId();
		case MASK:
			return getMask(versionId, info.getElementId()).getObjectId();
		case MME:
			return getMme(versionId, info.getElementId()).getObjectId();
		case SGW:
			return getSgw(versionId, info.getElementId()).getObjectId();
		case SRAN_Controllor:
			return getSRanController(versionId, info.getElementId()).getObjectId();
		case CoreElement:
			return getCoreElement(versionId, info.getElementId()).getObjectId();
		case Splitter:
			return getSplitter(versionId, info.getElementId()).getObjectId();
		case Combiner:
			return getCombiner(versionId, info.getElementId()).getObjectId();
		case TMA:
			return getTma(versionId, info.getElementId()).getObjectId();
		case TMB:
			return getTmb(versionId, info.getElementId()).getObjectId();
		case Jumper:
			return getJumper(versionId, info.getElementId()).getObjectId();
		case Feeder:
			return getFeeder(versionId, info.getElementId()).getObjectId();
		case Repeater:
			return getRepeater(versionId, info.getElementId()).getObjectId();
		case RadioAntenna:
			return getRadioAntenna(versionId, info.getElementId()).getObjectId();
		case AntennaArm:
			return getAntennaArm(versionId, info.getElementId()).getObjectId();
		case AntennaSupport:
			return getAntennaSupport(versionId, info.getElementId()).getObjectId();
		case TRX:
			return getTrx(versionId, info.getElementId()).getObjectId();
		case ThreeGCarrier:
			return getThreeGCarrier(versionId, info.getElementId()).getObjectId();
		case UMTSCell:
			return getThreegCell(versionId, info.getElementId()).getObjectId();
		case GSMCell:
			return getGsmCell(versionId, info.getElementId()).getObjectId();
		case LTECell:
			return getLteCell(versionId, info.getElementId()).getObjectId();
		case Cgp:
			return getCgp(versionId, info.getElementId()).getObjectId();
		case Ipclk:
			return getIpclk(versionId, info.getElementId()).getObjectId();
		case HLR:
			return getHlr(versionId, info.getElementId()).getObjectId();
		case MFS:
			return getMfs(versionId, info.getElementId()).getObjectId();
		case PcuCard:
			return getPcuCard(versionId, info.getElementId()).getObjectId();
		case TrauBoard:
			return getTrauBoardBeanById(versionId, info.getElementId()).getObjectId();
		case CELL:
			// return getCell(info.getElementId()).getObjectId();
			break;
		case AntennaOnSite:
			break;
		case AntennaSideArm:
			break;
		case Board: {
			/*
			 * BoardBean board = getBoardBean(versionId, info.getElementId()); return
			 * board.getNode().getObjectId() + "/c" + board.getCabinet() + "/sh" +
			 * board.getShelf() + "/s" + board.getSlot() + "/sb" + board.getIndexOnSlot();
			 */
		}
		case Cabinet: {
			NodeCabinet cabinet = getNodeCabinet(versionId, info.getElementId());
			TelecomNodeBean<?> node = getTelecomNode(versionId, cabinet.getNodeId());
			return node.getObjectId() + "/c" + cabinet.getCabinetIndex();
		}
		case CopperCable:
			return getCopperCable(versionId, info.getElementId()).getName();
		case Dxx:
			return getDxx(versionId, info.getElementId()).getObjectId();
		case FoCable:
			return getFoCable(versionId, info.getElementId()).getName();
		case GsmDfd:
			return getDfd(versionId, info.getElementId()).getObjectId();
		case MWAntenna:
			break;
		case Odf:
			return getOdf(versionId, info.getElementId()).getObjectId();
		case PassiveElement:
			return getPassiveNode(versionId, info.getElementId()).getName();
		case Shelf: {
			NodeShelf shelf = getNodeShelf(versionId, info.getElementId());
			if (shelf.getCabinet() == null || shelf.getCabinet() == null)
				return null;
			TelecomNodeBean<?> node = getTelecomNode(versionId, shelf.getCabinet());
			NodeCabinet cabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
					.findAnyMatching(QNodeShelf.nodeShelf.cabinet.eq(shelf.getCabinet())).stream().findFirst()
					.orElse(null);
			return node.getObjectId() + "/c" + cabinet.getName() + "/sh" + shelf.getShelfIndex();
		}
		case SpliceModule:
			return getSpliceModule(versionId, info.getElementId()).getObjectId();
		case Transceiver: {
			NodeInterfaceBean nodeInt = getNodeInterfaceBean(versionId, info.getElementId());
			return nodeInt.getNode().getObjectId() + "/c" + nodeInt.getCabinet() + "/sh" + nodeInt.getShelf() + "/s"
					+ nodeInt.getSlot() + "/sb" + nodeInt.getIndexOnSlot() + "/p" + nodeInt.getIndexOnBoard();
		}
		case Trau:
			return getTrau(versionId, info.getElementId()).getObjectId();
		case MiscTraffic:
			return getMiscTraffic(versionId, info.getElementId()).getObjectId();
		case UNKNOWN:
			break;
		default:
			break;
		}
		;

		return null;
	}

	private NodeShelf getNodeShelf(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getNodeShelfService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private PassiveNode getPassiveNode(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getPassiveElementService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private ThreeGCell getThreegCell(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getThreeGCellService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private NodeCabinet getNodeCabinet(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getNodeCabinetService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private ThreeGCarrier getThreeGCarrier(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getThreeGCarrierService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private Trx getTrx(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getTrxService().findByVersionIdAndElementId(versionId, elementId);
	}

	private NodeBoard getBoardBean(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getNodeBoardService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private TrauBoard getTrauBoardBeanById(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getTrauBoardService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private AntennaSupport getAntennaSupport(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getAntennaSupportService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private AntennaArm getAntennaArm(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getAntennaArmService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private PcuCard getPcuCard(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getPcuCardService().findByVersionIdAndElementId(versionId, elementId);
	}

	private GsmDfd getDfd(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getGsmDfdService().findByVersionIdAndElementId(versionId, elementId);
	}

	private Repeater getRepeater(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getRepeaterService().findByVersionIdAndElementId(versionId,
				elementId);
	}

	private Feeder getFeeder(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getFeederService().findByVersionIdAndElementId(versionId, elementId);
	}

	private Jumper getJumper(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getJumperService().findByVersionIdAndElementId(versionId, elementId);
	}

	private Tmb getTmb(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getTmbService().findByVersionIdAndElementId(versionId, elementId);
	}

	private Tma getTma(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getTmaService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Combiner getCombiner(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getCombinerService().findByVersionIdAndElementId(versionId, nodeID);

	}

	private Splitter getSplitter(String versionId, String nodeID) {
		return UcmdbServiceProvider.getInstance().getSplitterService().findByVersionIdAndElementId(versionId, nodeID);

	}

	public boolean isIntegerFormat(String string) {
		char[] chars = string.toCharArray();

		for (char c : chars)
			if (!Character.isDigit(c))
				return false;

		return true;
	}

	public String getElementNameByAdditionalInfo(String versionId, ElementAdditionalInfo info) {

		switch (info.getElementType()) {
		case Site:
			return getSite(versionId, info.getElementId()).getName();
		case WDM:
			return getWdm(versionId, info.getElementId()).getName();
		case BTS:
			return getBts(versionId, info.getElementId()).getName();
		case BSC:
			return getBsc(versionId, info.getElementId()).getName();
		case NodeB:
			return getNodeB(versionId, info.getElementId()).getName();
		case eNodeB:
			return getENodeB(versionId, info.getElementId()).getName();
		case RNC:
			return getRnc(versionId, info.getElementId()).getName();
		case TrLink:
			return getTrLink(versionId, info.getElementId()).getNptName();
		case IDU:
			return getIdu(versionId, info.getElementId()).getName();
		case ADM:
			return getAdm(versionId, info.getElementId()).getName();
		case AtmSwitch:
			return getAtmSwitch(versionId, info.getElementId()).getName();
		case SmartExtension:
			return getSmartExtension(versionId, info.getElementId()).getName();
		case EthernetSwitch:
			return getEthernetSwitch(versionId, info.getElementId()).getName();
		case Router:
			return getRouter(versionId, info.getElementId()).getName();
		case MSC:
			return getMsc(versionId, info.getElementId()).getName();
		case MGW:
			return getMgw(versionId, info.getElementId()).getName();
		case MSS:
			return getMss(versionId, info.getElementId()).getName();
		case SGSN:
			return getSgsn(versionId, info.getElementId()).getName();
		case GGSN:
			return getGgsn(versionId, info.getElementId()).getName();
		case Circuit_Traffic:
			return getCircuitTrafficById(versionId, info.getElementId()).getName();
		case SRanBS:
			return getRanBs(versionId, info.getElementId()).getName();
		case Battery:
			return getBattery(versionId, info.getElementId()).getName();
		case Generator:
			return getGenerator(versionId, info.getElementId()).getName();
		case MDU:
			return getMdu(versionId, info.getElementId()).getName();
		case MDF:
			return getMdf(versionId, info.getElementId()).getName();
		case ONT:
			return getONT(versionId, info.getElementId()).getName();
		case Optical_Splitter:
			return getOpticalSplitter(versionId, info.getElementId()).getName();
		case MultiTechnologyAccess:
			return getMultiTechnologyAccess(versionId, info.getElementId()).getName();
		case MASK:
			return getMask(versionId, info.getElementId()).getName();
		case MME:
			return getMme(versionId, info.getElementId()).getName();
		case SGW:
			return getSgw(versionId, info.getElementId()).getName();
		case SRAN_Controllor:
			return getSRanController(versionId, info.getElementId()).getName();
		case CoreElement:
			return getCoreElement(versionId, info.getElementId()).getName();
		case Splitter:
			return getSplitter(versionId, info.getElementId()).getName();
		case Combiner:
			return getCombiner(versionId, info.getElementId()).getName();
		case TMA:
			return getTma(versionId, info.getElementId()).getName();
		case TMB:
			return getTmb(versionId, info.getElementId()).getName();
		case Jumper:
			return getJumper(versionId, info.getElementId()).getName();
		case Feeder:
			return getFeeder(versionId, info.getElementId()).getName();
		case Repeater:
			return getRepeater(versionId, info.getElementId()).getName();
		case RadioAntenna:
			return getRadioAntenna(versionId, info.getElementId()).getName();
		case AntennaArm:
			return getAntennaArm(versionId, info.getElementId()).getName();
		case AntennaSupport:
			return getAntennaSupport(versionId, info.getElementId()).getName();
		case TRX:
			return getTrx(versionId, info.getElementId()).getName();
		case ThreeGCarrier:
			return getThreeGCarrier(versionId, info.getElementId()).getName();
		case UMTSCell:
			return getThreegCell(versionId, info.getElementId()).getName();
		case GSMCell:
			return getGsmCell(versionId, info.getElementId()).getName();
		case LTECell:
			return getLteCell(versionId, info.getElementId()).getName();
		case Cgp:
			return getCgp(versionId, info.getElementId()).getName();
		case Ipclk:
			return getIpclk(versionId, info.getElementId()).getName();
		case HLR:
			return getHlr(versionId, info.getElementId()).getName();
		case MFS:
			return getMfs(versionId, info.getElementId()).getName();
		case PcuCard:
			return getPcuCard(versionId, info.getElementId()).getName();
		case TrauBoard:
			return getTrauBoardBeanById(versionId, info.getElementId()).getName();
		case CELL:
			// return getCell(info.getElementId()).getName();
			break;
		case AntennaOnSite:
			return getAntennaOnSite(versionId, info.getElementId()).getName();
		case AntennaSideArm:
			return getAntennaSideArm(versionId, info.getElementId()).getName();
		case Board:
			return getBoardBean(versionId, info.getElementId()).getElementName();
		case Cabinet:
			return getNodeCabinet(versionId, info.getElementId()).getName();
		case CopperCable:
			return getCopperCable(versionId, info.getElementId()).getName();
		case Dxx:
			return getDxx(versionId, info.getElementId()).getName();
		case FoCable:
			return getFoCable(versionId, info.getElementId()).getName();
		case GsmDfd:
			return getDfd(versionId, info.getElementId()).getName();
		case MWAntenna:
			break;
		case Odf:
			return getOdf(versionId, info.getElementId()).getName();
		case PassiveElement:
			return getPassiveNode(versionId, info.getElementId()).getName();
		case Shelf:
			return getNodeShelf(versionId, info.getElementId()).getElementName();
		case SpliceModule:
			return getSpliceModule(versionId, info.getElementId()).getName();
		case Transceiver:
			return getNodeInterfaceBean(versionId, info.getElementId()).toString();
		case Trau:
			return getTrau(versionId, info.getElementId()).getName();
		case MiscTraffic:
			return getMiscTraffic(versionId, info.getElementId()).getName();
		case UNKNOWN:
			break;
		default:
			break;
		}
		;

		return null;
	}

	private AntennaSideArm getAntennaSideArm(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getAntennaSideArmService().getAntennaSideArm(versionId, elementId);
	}

	private AntennaOnSite getAntennaOnSite(String versionId, String elementId) {
		return UcmdbServiceProvider.getInstance().getAntennaOnSiteService().getAntennaOnSite(versionId, elementId);
	}

	@Deprecated
	public NodeInterface getNodeInterfaceByIp(String versionId, String ipAddresse) {

		if (ipAddresse == null || ipAddresse.isEmpty())
			return null;

//		IPData ipData = getVersionRegistry().getIPDataRepository().get(versionId, ipAddresse);
		IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,
				ipAddresse);

		if (ipData != null) {
			String ipInterfaceId = ipData.getNodeId();

			if (ipInterfaceId == null)
				return null;

			List<NodeInterface> nIList = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.findByVersionIdAndId(versionId, ipInterfaceId);

			NodeInterface ipInterface = null;

			if (nIList.size() > 0)
				ipInterface = nIList.get(0);

			if (ipInterface != null && ipInterface.getIpData() != null
					&& ipInterface.getIpData().equals(ipData.getId()))
				return ipInterface;

			SubInterface subInterface = UcmdbServiceProvider.getInstance().getSubInterfaceService()
					.findByIdAndVersionId(ipInterfaceId, versionId);

			if (subInterface != null) {
				return UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.findByVersionIdAndId(versionId, subInterface.getNodeInterfaceId()).get(0);
//				if (oNodeInterfaceBean != null)
//					return oNodeInterfaceBean.getNodeInterface();
			}
		}
		return null;
	}

	public LogicalInterface getLogicalInterfacesByIPV6(String versionId, String ipAddress) {
		if (ipAddress == null || ipAddress.isEmpty())
			return null;

		IPDataV6 ipData = UcmdbServiceProvider.getInstance().getIpDataV6Service().findByVersionIdAndIpAddress(versionId,
				ipAddress);

		if (ipData == null)
			return null;

		String ipInterfaceId = ipData.getNodeId();

		if (ipInterfaceId == null)
			return null;

		LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);

		if (logicalInterface != null && logicalInterface.getIpDataV6() != null
				&& logicalInterface.getIpDataV6().equals(ipData.getId()))
			return logicalInterface;

		SubInterface subInterface = UcmdbServiceProvider.getInstance().getSubInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);

		if (subInterface != null)
			return UcmdbServiceProvider.getInstance().getLogicalInterfaceService().findByIdAndVersionId(versionId,
					subInterface.getNodeInterfaceId());

		return null;
	}

	public LogicalInterface getLogicalInterfacesByIP(String versionId, String ipAddress) {
		if (ipAddress == null || ipAddress.isEmpty())
			return null;
		IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,
				ipAddress);

		if (ipData == null)
			return null;

		String ipInterfaceId = ipData.getNodeId();

		if (ipInterfaceId == null)
			return null;

		LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);
//				getVersionRegistry().getLogicalInterfaceRepository().findOne(versionId,
//				ipInterfaceId);

		if (logicalInterface != null && logicalInterface.getIpData() != null
				&& logicalInterface.getIpData().equals(ipData.getId()))
			return logicalInterface;

		SubInterface subInterface = UcmdbServiceProvider.getInstance().getSubInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);
//				getVersionRegistry().getSubInterfaceRepository().findOne(versionId, ipInterfaceId);

		if (subInterface != null)
			return UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);

		return null;
	}

	public AbstractInterface getInterfaceFromHsrpIp(String versionId, String ip) {
		if (ip == null || ip.isEmpty())
			return null;

		AbstractInterface interfaceToReturn = null;// can be NodeInterfaceBean or LogicalInterface
		Hsrp hsrp = UcmdbServiceProvider.getInstance().getHsrpService().findByVersionIdAndHsrpId(versionId, ip);

		if (hsrp != null && hsrp.getHsrpRecords().size() > 0) {
			HsrpRecord validRecord = null;

			for (HsrpRecord hsrpRecord : hsrp.getHsrpRecords())
				if (validRecord == null || hsrpRecord.getHsrpPriority() > validRecord.getHsrpPriority())
					validRecord = hsrpRecord;

			if (validRecord != null) {
				if (validRecord.getParentInterfaceId() != null) {
					NodeInterfaceBean nodeInterfaceBean = null;
					nodeInterfaceBean = getNodeInterfaceBean(versionId, validRecord.getParentInterfaceId());

					if (nodeInterfaceBean != null)
						interfaceToReturn = nodeInterfaceBean.getNodeInterface();
					else
						interfaceToReturn = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
								.findByIdAndVersionId(validRecord.getParentInterfaceId(), versionId);
				} else {
					NodeInterfaceBean nodeInterfaceBean = null;
					nodeInterfaceBean = getNodeInterfaceBean(versionId, validRecord.getNepInterfaceId());

					if (nodeInterfaceBean != null)
						interfaceToReturn = nodeInterfaceBean.getNodeInterface();
					else
						interfaceToReturn = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
								.findByIdAndVersionId(validRecord.getNepInterfaceId(), versionId);
				}
			}
		}

		return interfaceToReturn;
	}

	public VirtualInterface getVirtualInterfacesByIP(String versionId, String ipAddress) {
		if (ipAddress == null || ipAddress.trim().isEmpty())
			return null;

		IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,
				ipAddress);

		if (ipData == null)
			return null;

		String ipInterfaceId = ipData.getNodeId();

		if (ipInterfaceId == null)
			return null;

		VirtualInterface virtualInterface = UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);

		if (virtualInterface != null && virtualInterface.getIpData() != null
				&& virtualInterface.getIpData().equals(ipData.getId()))
			return virtualInterface;

		SubInterface subInterface = UcmdbServiceProvider.getInstance().getSubInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);

		if (subInterface != null)
			return UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
					.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);

		return null;
	}

	public VirtualInterface getVirtualInterfacesByIPV6(String versionId, String ipAddress) {
		if (ipAddress == null || ipAddress.trim().isEmpty())
			return null;

		IPDataV6 ipData = UcmdbServiceProvider.getInstance().getIpDataV6Service().findByVersionIdAndIpAddress(versionId,
				ipAddress);

		if (ipData == null)
			return null;

		String ipInterfaceId = ipData.getNodeId();

		if (ipInterfaceId == null)
			return null;

		VirtualInterface virtualInterface = UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);

		if (virtualInterface != null && virtualInterface.getIpDataV6() != null
				&& virtualInterface.getIpDataV6().equals(ipData.getId()))
			return virtualInterface;

		SubInterface subInterface = UcmdbServiceProvider.getInstance().getSubInterfaceService()
				.findByIdAndVersionId(ipInterfaceId, versionId);

		if (subInterface != null)
			return UcmdbServiceProvider.getInstance().getVirtualInterfaceService()
					.findByIdAndVersionId(subInterface.getNodeInterfaceId(), versionId);

		return null;
	}

	public Site getSiteFromAdditionalInfo(String versionId, ElementAdditionalInfo info) {
		switch (info.getElementType()) {
		case Site:
			return getSite(versionId, info.getElementId());
		case WDM:
			return getSite(versionId, getWdm(versionId, info.getElementId()).getSite());
		case BTS:
			return getSite(versionId, info.getElementId());
		case BSC:
			return getSite(versionId, info.getElementId());
		case NodeB:
			return getSite(versionId, info.getElementId());
		case eNodeB:
			return getSite(versionId, info.getElementId());
		case RNC:
			return getSite(versionId, info.getElementId());
		case TrLink:
			return null;
		case IDU:
			return getSite(versionId, getIdu(versionId, info.getElementId()).getSite());
		case ADM:
			return getSite(versionId, getAdm(versionId, info.getElementId()).getSite());
		case AtmSwitch:
			return getSite(versionId, getAtmSwitch(versionId, info.getElementId()).getSite());
		case SmartExtension:
			return getSite(versionId, getSmartExtension(versionId, info.getElementId()).getSite());
		case EthernetSwitch:
			return getSite(versionId, getEthernetSwitch(versionId, info.getElementId()).getSite());
		case Router:
			return getSite(versionId, getRouter(versionId, info.getElementId()).getSite());
		/*
		 * case MSC: return getMsc(versionId, info.getElementId()).getSiteid(); case
		 * MGW: return getMgw(versionId, info.getElementId()).getSite(); case MSS:
		 * return getMss(versionId, info.getElementId()).getSite(); case SGSN: return
		 * getSgsn(versionId, info.getElementId()).getSite(); case GGSN: return
		 * getGgsn(versionId, info.getElementId()).getSite(); case Circuit_Traffic:
		 * return getSite(versionId, getCircuitTrafficById(versionId,
		 * info.getElementId()).getSiteid()); case SRanBS: return getRanBs(versionId,
		 * info.getElementId()).getSite(); case Battery: return getSite(versionId,
		 * getBattery(versionId, info.getElementId()).getSiteid()); case Generator:
		 * return getSite(versionId, getGenerator(versionId,
		 * info.getElementId()).getSiteid()); case MDU: return getSite(versionId,
		 * getMdu(versionId, info.getElementId()).getSiteid()); case MDF: return
		 * getSite(versionId, getMdf(versionId, info.getElementId()).getSiteid()); case
		 * ONT: return getSite(versionId, getONT(versionId,
		 * info.getElementId()).getSiteid()); case Optical_Splitter: return
		 * getSite(versionId, getOpticalSplitter(versionId,
		 * info.getElementId()).getSiteid()); case MultiTechnologyAccess: return
		 * getSite(versionId, getMultiTechnologyAccess(versionId,
		 * info.getElementId()).getSiteid()); case MASK: return getSite(versionId,
		 * getMask(versionId, info.getElementId()).getSiteid()); case MME: return
		 * getSite(versionId, getMme(versionId, info.getElementId()).getSiteId()); case
		 * SGW: return getSite(versionId, getSgw(versionId,
		 * info.getElementId()).getSiteid()); case SRAN_Controllor: return
		 * getSRanController(versionId, info.getElementId()).getSite(); case
		 * CoreElement: return getSite(versionId, getCoreElement(versionId,
		 * info.getElementId()).getSiteid()); case Splitter: return
		 * getSplitter(versionId, info.getElementId()).getSiteBean(); case Combiner:
		 * return getCombiner(versionId, info.getElementId()).getSite(); case TMA:
		 * return getTma(versionId, info.getElementId()).getSiteBean(); case TMB: return
		 * getTmb(versionId, info.getElementId()).getSiteBean(); case Jumper: return
		 * getJumper(versionId, info.getElementId()).getSiteBean(); case Feeder: return
		 * getFeeder(versionId, info.getElementId()).getSiteBean(); case Repeater:
		 * return getRepeater(versionId, info.getElementId()).getSite(); case
		 * RadioAntenna: return getRadioAntenna(versionId,
		 * info.getElementId()).getSiteBean(); case AntennaArm: return
		 * getAntennaArm(versionId, info.getElementId()).getSite(); case AntennaSupport:
		 * return getAntennaSupport(versionId, info.getElementId()).getSite();
		 */
		case TRX:
			return null;
		case ThreeGCarrier:
			return null;
		case UMTSCell:
			return null;
		case GSMCell:
			return null;
		case LTECell:
			return null;
		case Cgp:
			return null;
		/*
		 * case Ipclk: return getIpclk(versionId, info.getElementId()).getSite(); case
		 * HLR: return getHlr(versionId, info.getElementId()).getSite(); case MFS:
		 * return getMfs(versionId, info.getElementId()).getSite();
		 */
		case PcuCard:
			return null;
		case TrauBoard:
			return null;
		case CELL:
			return null;
		case AntennaOnSite:
			break;
		case AntennaSideArm:
			return null;
		/*
		 * case Board: { BoardBean board = getBoardBean(versionId, info.getElementId());
		 * return board.getNode().getSite(); } case Cabinet: { NodeCabinet cabinet =
		 * getNodeCabinet(versionId, info.getElementId()); TelecomNodeBean<?> node =
		 * getTelecomNode(versionId, cabinet.getNodeId()); return node.getSite(); }
		 */
		case CopperCable:
			return null;
		case Dxx:
			return getSite(versionId, getDxx(versionId, info.getElementId()).getSiteid());
		case FoCable:
			return null;
		/*
		 * case GsmDfd: return getSite(versionId, getDfd(versionId,
		 * info.getElementId()).getSiteid()); case MWAntenna: return null; case Odf:
		 * return getSite(versionId, getOdf(versionId,
		 * info.getElementId()).getSiteid()); case PassiveElement: return
		 * getVersionRegistry().getPassiveNodeRepository().findOne(versionId,
		 * info.getElementId()).getSite(); case Shelf: { NodeShelf shelf =
		 * getNodeShelf(versionId, info.getElementId()); if(shelf.getCabinet() == null
		 * || shelf.getCabinet().getNodeId() == null) return null; TelecomNodeBean<?>
		 * node = getTelecomNode(versionId, shelf.getCabinet().getNodeId()); return
		 * node.getSite(); } case SpliceModule: return getSite(versionId,
		 * getSpliceModule(versionId, info.getElementId()).getSite().getId()); case
		 * Transceiver: { NodeInterfaceBean nodeInt = getNodeInterfaceBean(versionId,
		 * info.getElementId()); return nodeInt.getNode().getSite(); } case Trau: return
		 * getTrau(versionId, info.getElementId()).getSite(); case MiscTraffic: return
		 * getSite(versionId, getMiscTraffic(versionId,
		 * info.getElementId()).getSiteid());
		 */
		case UNKNOWN:
			break;
		}
		;
		return null;
	}

	public String getElementStatusFromAdditionalInfo(String versionId, ElementAdditionalInfo info) {

		switch (info.getElementType()) {
		case Site:
			return getSite(versionId, info.getElementId()).getNetStatus() != null
					? getSite(versionId, info.getElementId()).getNetStatus()
					: null;
		case WDM:
			return getWdm(versionId, info.getElementId()).getNetStatus() != null
					? getWdm(versionId, info.getElementId()).getNetStatus()
					: null;
		case BTS:
			return getBts(versionId, info.getElementId()).getNetStatus() != null
					? getBts(versionId, info.getElementId()).getNetStatus()
					: null;
		case BSC:
			return getBsc(versionId, info.getElementId()).getNetStatus() != null
					? getBsc(versionId, info.getElementId()).getNetStatus()
					: null;
		case NodeB:
			return getNodeB(versionId, info.getElementId()).getNetStatus() != null
					? getNodeB(versionId, info.getElementId()).getNetStatus()
					: null;
		case eNodeB:
			return getENodeB(versionId, info.getElementId()).getNetStatus() != null
					? getENodeB(versionId, info.getElementId()).getNetStatus()
					: null;
		case RNC:
			return getRnc(versionId, info.getElementId()).getNetStatus() != null
					? getRnc(versionId, info.getElementId()).getNetStatus()
					: null;
		case TrLink:
			return getTrLink(versionId, info.getElementId()).getNetStatus() != null
					? getTrLink(versionId, info.getElementId()).getNetStatus()
					: null;
		case IDU:
			return getIdu(versionId, info.getElementId()).getNetStatus() != null
					? getIdu(versionId, info.getElementId()).getNetStatus()
					: null;
		case ADM:
			return getAdm(versionId, info.getElementId()).getNetStatus() != null
					? getAdm(versionId, info.getElementId()).getNetStatus()
					: null;
		case AtmSwitch:
			return getAtmSwitch(versionId, info.getElementId()).getNetStatus() != null
					? getAtmSwitch(versionId, info.getElementId()).getNetStatus()
					: null;
		case SmartExtension:
			return getSmartExtension(versionId, info.getElementId()).getNetStatus() != null
					? getSmartExtension(versionId, info.getElementId()).getNetStatus()
					: null;
		case EthernetSwitch:
			return getEthernetSwitch(versionId, info.getElementId()).getNetStatus() != null
					? getEthernetSwitch(versionId, info.getElementId()).getNetStatus()
					: null;
		case Router:
			return getRouter(versionId, info.getElementId()).getNetStatus() != null
					? getRouter(versionId, info.getElementId()).getNetStatus()
					: null;
		case MSC:
			return getMsc(versionId, info.getElementId()).getNetStatus() != null
					? getMsc(versionId, info.getElementId()).getNetStatus()
					: null;
		case MGW:
			return getMgw(versionId, info.getElementId()).getNetStatus() != null
					? getMgw(versionId, info.getElementId()).getNetStatus()
					: null;
		case MSS:
			return getMss(versionId, info.getElementId()).getNetStatus() != null
					? getMss(versionId, info.getElementId()).getNetStatus()
					: null;
		case SGSN:
			return getSgsn(versionId, info.getElementId()).getNetStatus() != null
					? getSgsn(versionId, info.getElementId()).getNetStatus()
					: null;
		case GGSN:
			return getGgsn(versionId, info.getElementId()).getNetStatus() != null
					? getGgsn(versionId, info.getElementId()).getNetStatus()
					: null;
		case Circuit_Traffic:
			return getCircuitTrafficById(versionId, info.getElementId()).getNetStatus() != null
					? getCircuitTrafficById(versionId, info.getElementId()).getNetStatus()
					: null;
		case SRanBS:
			return getRanBs(versionId, info.getElementId()).getNetStatus() != null
					? getRanBs(versionId, info.getElementId()).getNetStatus()
					: null;
		case Battery:
			return getBattery(versionId, info.getElementId()).getNetStatus() != null
					? getBattery(versionId, info.getElementId()).getNetStatus()
					: null;
		case Generator:
			return getGenerator(versionId, info.getElementId()).getNetStatus() != null
					? getGenerator(versionId, info.getElementId()).getNetStatus()
					: null;
		case MDU:
			return getMdu(versionId, info.getElementId()).getNetStatus() != null
					? getMdu(versionId, info.getElementId()).getNetStatus()
					: null;
		case MDF:
			return getMdf(versionId, info.getElementId()).getNetStatus() != null
					? getMdf(versionId, info.getElementId()).getNetStatus()
					: null;
		case ONT:
			return getONT(versionId, info.getElementId()).getNetStatus() != null
					? getONT(versionId, info.getElementId()).getNetStatus()
					: null;
		case Optical_Splitter:
			return getOpticalSplitter(versionId, info.getElementId()).getNetStatus() != null
					? getOpticalSplitter(versionId, info.getElementId()).getNetStatus()
					: null;
		case MultiTechnologyAccess:
			return getMultiTechnologyAccess(versionId, info.getElementId()).getNetStatus() != null
					? getMultiTechnologyAccess(versionId, info.getElementId()).getNetStatus()
					: null;
		case MASK:
			return getMask(versionId, info.getElementId()).getNetStatus() != null
					? getMask(versionId, info.getElementId()).getNetStatus()
					: null;
		case MME:
			return getMme(versionId, info.getElementId()).getNetStatus() != null
					? getMme(versionId, info.getElementId()).getNetStatus()
					: null;
		case SGW:
			return getSgw(versionId, info.getElementId()).getNetStatus() != null
					? getSgw(versionId, info.getElementId()).getNetStatus()
					: null;
		case SRAN_Controllor:
			return getSRanController(versionId, info.getElementId()).getNetStatus() != null
					? getSRanController(versionId, info.getElementId()).getNetStatus()
					: null;
		case CoreElement:
			return getCoreElement(versionId, info.getElementId()).getNetStatus() != null
					? getCoreElement(versionId, info.getElementId()).getNetStatus()
					: null;
		case Splitter:
			return getSplitter(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getSplitter(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case Combiner:
			return getCombiner(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getCombiner(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case TMA:
			return getTma(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getTma(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case TMB:
			return getTmb(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getTmb(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case Jumper:
			return getJumper(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getJumper(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case Feeder:
			return getFeeder(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getFeeder(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case Repeater:
			return getRepeater(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getRepeater(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case RadioAntenna:
			return getRadioAntenna(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getRadioAntenna(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case AntennaArm:
			return getAntennaArm(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getAntennaArm(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case AntennaSupport:
			return getAntennaSupport(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getAntennaSupport(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case TRX:
			return getTrx(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getTrx(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case ThreeGCarrier:
			return getThreeGCarrier(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getThreeGCarrier(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case UMTSCell:
			return getThreegCell(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getThreegCell(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case GSMCell:
			return getGsmCell(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getGsmCell(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case LTECell:
			return getLteCell(versionId, info.getElementId()).getNptView().getNetStatus() != null
					? getLteCell(versionId, info.getElementId()).getNptView().getNetStatus()
					: null;
		case Cgp:
			return getCgp(versionId, info.getElementId()).getNetStatus() != null
					? getCgp(versionId, info.getElementId()).getNetStatus()
					: null;
		case Ipclk:
			return getIpclk(versionId, info.getElementId()).getNetStatus() != null
					? getIpclk(versionId, info.getElementId()).getNetStatus()
					: null;
		case HLR:
			return getHlr(versionId, info.getElementId()).getNetStatus() != null
					? getHlr(versionId, info.getElementId()).getNetStatus()
					: null;
		case MFS:
			return getMfs(versionId, info.getElementId()).getNetStatus() != null
					? getMfs(versionId, info.getElementId()).getNetStatus()
					: null;
		case PcuCard:
			return getPcuCard(versionId, info.getElementId()).getNetStatus() != null
					? getPcuCard(versionId, info.getElementId()).getNetStatus()
					: null;
		case TrauBoard:
			return getTrauBoardBeanById(versionId, info.getElementId()).getNetStatus() != null
					? getTrauBoardBeanById(versionId, info.getElementId()).getNetStatus()
					: null;
		case CELL:
			// return getCell(info.getElementId()).getNetStatus()!=null?;
			break;
		case AntennaOnSite:
			// return getAntennaOnSite(versionId,
			// info.getElementId()).getNptView().getNetStatus()!=null?;
		case AntennaSideArm:
			// return getAntennaSideArm(versionId,
			// info.getElementId()).getNptView().getNetStatus()!=null?;
		case Board:
			return null;
		case Cabinet:
			return null;
		case CopperCable:
			return getCopperCable(versionId, info.getElementId()).getNetStatus() != null
					? getCopperCable(versionId, info.getElementId()).getNetStatus()
					: null;
		case Dxx:
			return getDxx(versionId, info.getElementId()).getNetStatus() != null
					? getDxx(versionId, info.getElementId()).getNetStatus()
					: null;
		case FoCable:
			return getFoCable(versionId, info.getElementId()).getNetStatus() != null
					? getFoCable(versionId, info.getElementId()).getNetStatus()
					: null;
		case GsmDfd:
			return getDfd(versionId, info.getElementId()).getNetStatus() != null
					? getDfd(versionId, info.getElementId()).getNetStatus()
					: null;
		case MWAntenna:
			break;
		case Odf:
			return getOdf(versionId, info.getElementId()).getNetStatus() != null
					? getOdf(versionId, info.getElementId()).getNetStatus()
					: null;
		/*
		 * case PassiveElement: return
		 * getVersionRegistry().getPassiveNodeRepository().findOne(versionId,
		 * info.getElementId()).getNptView().getPassiveElementStatus() != null ?
		 * getVersionRegistry().getPassiveNodeRepository().findOne(versionId,
		 * info.getElementId()).getNptView().getPassiveElementStatus().getName() : null;
		 */
		case Shelf:
			return null;
		case SpliceModule:
			return getSpliceModule(versionId, info.getElementId()).getNetStatus() != null
					? getSpliceModule(versionId, info.getElementId()).getNetStatus()
					: null;
		case Transceiver:
			return getNodeInterfaceBean(versionId, info.getElementId()).getNodeInterfaceStatus() != null
					? getNodeInterfaceBean(versionId, info.getElementId()).getNodeInterfaceStatus()
					: null;
		case Trau:
			return getTrau(versionId, info.getElementId()).getNetStatus() != null
					? getTrau(versionId, info.getElementId()).getNetStatus()
					: null;
		case MiscTraffic:
			return getMiscTraffic(versionId, info.getElementId()).getNetStatus() != null
					? getMiscTraffic(versionId, info.getElementId()).getNetStatus()
					: null;
		case UNKNOWN:
			break;
		default:
			break;
		}
		;

		return null;
	}

	public MdfPort getMdfPort(String versionId, String portId) {
		return UcmdbServiceProvider.getInstance().getMdfPortService().loadById(portId);
	}

	public OdfPort getOdfPort(String versionId, String portId) {
		return UcmdbServiceProvider.getInstance().getOdfPortService().loadById(portId);
	}

	@ToBeImplemented
	public SubInterface getSubInterfaceByIndex(String versionId, InvNetworkElement peNe, String peInterfaceParentName,
			Integer peInterfaceIndex) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<NodeInterfaceBean> getEquivalentPorts(String versionId, NodeInterfaceBean nodeInterfaceBean) {
		List<NodeInterfaceBean> result = new ArrayList<>();
		BoardBean board = nodeInterfaceBean.getBoardBean();

		if (board != null) {
			if (board.getBoardView().getDumpsSerialNumber() != null
					&& !board.getBoardView().getDumpsSerialNumber().trim().isEmpty()) {
				List<BoardBean> twinBoards = getBoardBeansByDumpsSerialNumber(versionId,
						board.getBoardView().getDumpsSerialNumber());
				if (twinBoards != null) {
					for (BoardBean twinBoard : twinBoards) {

						Collection<NodeInterfaceBean> twinBoardPorts = twinBoard.buildNodeInterfaces();
						if (twinBoardPorts != null) {
							NodeInterfaceBean twinPort = twinBoardPorts.stream()
									.filter(port -> port.getIndexOnBoard() == nodeInterfaceBean.getIndexOnBoard())
									.findFirst().orElse(null);
							if (twinPort != null) {
								NodeInterfaceBean updatedPort = UcmdbServiceProvider.getInstance()
										.getNodeInterfaceService()
										.getNodeInterfaceByKey(twinPort.getNode(), twinPort.getKey());
								if (updatedPort != null) {
									updatedPort.setBoardBean(twinBoard);
									result.add(updatedPort);
								} else {
									twinPort.setBoardBean(twinBoard);
									result.add(twinPort);
								}
							}
						}
					}
				}
				// else
				// log.info("Couldn't find boards having dumps serial number = " +
				// board.getBoardDumpsSerialNumber());
			} else
				log.info("Board having id:" + board.getID_NPT() + " does not have dumps serial number");
		} else
			log.info("Couldn't find prent board for the port: " + nodeInterfaceBean.getID_NPT());

		return result;
	}

	@ToBeImplemented
	private List<BoardBean> getBoardBeansByDumpsSerialNumber(String versionId, String dumpsSerialNumber) {

		return null;
	}

	public LightFnObject getLightFnObjectById(OspParentType type, String id, String version) throws UcmdbException {
		String typeName = null;
		switch (type) {
		case MSAN:
			MultiTechnologyAccess msan = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
					.findAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess.id.eq(id)).stream().findFirst()
					.orElse(null);
			if (msan != null) {
				String objectId = null;
				if (msan.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(msan.getSite(), version).getObjectId();
				}
				if(msan.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessTypeService()
							.findAnyMatching(QMultiTechnologyAccessType.multiTechnologyAccessType.id.eq(msan.getType()))
							.stream()
							.findFirst()
							.map(MultiTechnologyAccessType::getName)
							.orElse(null);
					
				}
				
				return new LightFnObject(msan.getID_NPT(), msan.getObjectId(), msan.getName(),
						 typeName , msan.getExchangeCode(), objectId,
						null, null);

			}
			break;
		case CABINET:
			Mdf cab = UcmdbServiceProvider.getInstance().getMdfService().loadById(id);
			if (cab != null) {
				String objectId = null;
				if (cab.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(cab.getSite(), version).getObjectId();
				}
				if(cab.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService()
							.findAnyMatching(QCopperDistributionFrameType.copperDistributionFrameType.id.eq(cab.getType()))
							.stream()
							.findFirst()
							.map(CopperDistributionFrameType::getName)
							.orElse(null);
				}
				return new LightFnObject(cab.getID_NPT(), cab.getObjectId(), cab.getName(),
						typeName, cab.getExchangeCode(),
						cab.getSite() != null ? objectId : null,
						cab.getParentType() != null ? cab.getParentType().toString() : null, cab.getParentId());

			}
			break;
		case MDU:
			MDU mdu = UcmdbServiceProvider.getInstance().getMduService().loadById(id);
			if (mdu != null) {
				String objectId = null;
				if (mdu.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(mdu.getSite(), version).getObjectId();
				}
				if(mdu.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getMduTypeService()
							.findAnyMatching(QMduType.mduType.id.eq(mdu.getType()))
							.stream()
							.findFirst()
							.map(MduType::getName)
							.orElse(null);
					
				}
				return new LightFnObject(mdu.getID_NPT(), mdu.getObjectId(), mdu.getName(),
						typeName, mdu.getExchangeCode(),
						mdu.getSite() != null ? objectId : null, null, mdu.getParentId());

			}
			break;
		case MDF:
			Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(id);
			if (mdf != null) {
				String objectId = null;
				if (mdf.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(mdf.getSite(), version).getObjectId();
				}
				if(mdf.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService()
							.findAnyMatching(QCopperDistributionFrameType.copperDistributionFrameType.id.eq(mdf.getType()))
							.stream()
							.findFirst()
							.map(CopperDistributionFrameType::getName)
							.orElse(null);
					
				}
				return new LightFnObject(mdf.getID_NPT(), mdf.getObjectId(), mdf.getName(),
						typeName, mdf.getExchangeCode(), objectId,
						mdf.getParentType() != null ? mdf.getParentType().toString() : null, mdf.getParentId());

			}
			break;
		case ODF:
			Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(id);
			if (odf != null) {
				String objectId = null;
				if (odf.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(odf.getSite(), version).getObjectId();
				}
				if(odf.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getOdfTypeService()
							.findAnyMatching(QOdfType.odfType.id.eq(odf.getType()))
							.stream()
							.findFirst()
							.map(OdfType::getName)
							.orElse(null);
					
				}
				return new LightFnObject(odf.getID_NPT(), odf.getObjectId(), odf.getName(),
						typeName, odf.getExchangeCode(), objectId, null,
						null);

			}
			break;
		case AP:
			Odf ap = UcmdbServiceProvider.getInstance().getOdfService().loadById(id);
			if (ap != null) {
				String objectId = null;
				if (ap.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(ap.getSite(), version).getObjectId();
				}
				if(ap.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getOdfTypeService()
							.findAnyMatching(QOdfType.odfType.id.eq(ap.getType()))
							.stream()
							.findFirst()
							.map(OdfType::getName)
							.orElse(null);
					
				}
				return new LightFnObject(ap.getID_NPT(), ap.getObjectId(), ap.getName(),
						typeName, ap.getExchangeCode(), objectId, null,
						null);

			}
			break;
		case OPTICALSPLITTER:
			OpticalSplitter op = UcmdbServiceProvider.getInstance().getOpticalSplitterService().loadById(id);
			if (op != null) {
				String objectId = null;
				if (op.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(op.getSite(), version).getObjectId();
				}
				if(op.getType() != null) {
					typeName = UcmdbServiceProvider.getInstance().getOpticalSplitterTypeService()
							.findAnyMatching(QOpticalSplitterType.opticalSplitterType.id.eq(op.getType()))
							.stream()
							.findFirst()
							.map(OpticalSplitterType::getName)
							.orElse(null);
					
				}
				return new LightFnObject(op.getID_NPT(), op.getObjectId(), op.getName(),
						typeName, op.getExchangeCode(), objectId, null,
						null);

			}
			break;
		case EXCHANGE:
			Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().loadById(id);
			if (exchange != null) {
				/*
				 * String objectId=null; if(exchange.getSite() != null){ objectId
				 * =siteService.findByIdAndVersionId(exchange.getSite(),
				 * version.getId()).getObjectId(); }
				 */
				Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());
				return new LightFnObject(exchange.getId(), exchange.getCode(), exchange.getName(),
						exchange.getType() != null ? exchange.getType().toString() : null, exchange.getCode(),
						exchange.getSite() != null ? site.getObjectId() : null, null, null);

			}
			break;
		default:
			return new LightFnObject();
		}
		return new LightFnObject();
	}

	public LightFnObject getLightFnObjectByName(OspParentType type, String name, String version) throws UcmdbException {
		switch (type) {
		case MSAN:
			MultiTechnologyAccess msan = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
					.findAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess.name.eq(name)
							.and(QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(version)))
					.stream().findFirst().orElse(null);
			if (msan != null) {
				String objectId = null;
				if (msan.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(msan.getSite(), version).getObjectId();
				}
				return new LightFnObject(msan.getID_NPT(), msan.getObjectId(), msan.getName(),
						msan.getType() != null ? msan.getType().toString() : null, msan.getExchangeCode(), objectId,
						null, null);

			}
			break;
		case CABINET:
			Mdf cab = UcmdbServiceProvider.getInstance().getMdfService().findByNameAndVersionId(name, version);
			if (cab != null) {
				String objectId = null;
				if (cab.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(cab.getSite(), version).getObjectId();
				}
				return new LightFnObject(cab.getID_NPT(), cab.getObjectId(), cab.getName(),
						cab.getType() != null ? cab.getType().toString() : null, cab.getExchangeCode(),
						cab.getSite() != null ? objectId : null,
						cab.getParentType() != null ? cab.getParentType().toString() : null, cab.getParentId());

			}
			break;
		case MDU:
			MDU mdu = UcmdbServiceProvider.getInstance().getMduService().findByNameAndVersionId(name, version);
			if (mdu != null) {
				String objectId = null;
				if (mdu.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(mdu.getSite(), version).getObjectId();
				}
				return new LightFnObject(mdu.getID_NPT(), mdu.getObjectId(), mdu.getName(),
						mdu.getType() != null ? mdu.getType().toString() : null, mdu.getExchangeCode(),
						mdu.getSite() != null ? objectId : null, null, mdu.getParentId());

			}
			break;
		case MDF:
			Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().findByNameAndVersionId(name, version);
			if (mdf != null) {
				String objectId = null;
				if (mdf.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(mdf.getSite(), version).getObjectId();
				}
				return new LightFnObject(mdf.getID_NPT(), mdf.getObjectId(), mdf.getName(),
						mdf.getType() != null ? mdf.getType().toString() : null, mdf.getExchangeCode(), objectId,
						mdf.getParentType() != null ? mdf.getParentType().toString() : null, mdf.getParentId());

			}
			break;
		case ODF:
			Odf odf = UcmdbServiceProvider.getInstance().getOdfService().findByNameAndVersionId(name, version);
			if (odf != null) {
				String objectId = null;
				if (odf.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(odf.getSite(), version).getObjectId();
				}
				return new LightFnObject(odf.getID_NPT(), odf.getObjectId(), odf.getName(),
						odf.getType() != null ? odf.getType().toString() : null, odf.getExchangeCode(), objectId, null,
						null);

			}
			break;
		case AP:
			Odf ap = UcmdbServiceProvider.getInstance().getOdfService().findByNameAndVersionId(name, version);
			if (ap != null) {
				String objectId = null;
				if (ap.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(ap.getSite(), version).getObjectId();
				}
				return new LightFnObject(ap.getID_NPT(), ap.getObjectId(), ap.getName(),
						ap.getType() != null ? ap.getType().toString() : null, ap.getExchangeCode(), objectId, null,
						null);

			}
			break;
		case OPTICALSPLITTER:
			OpticalSplitter op = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
					.findByNameAndVersionId(name, version);
			if (op != null) {
				String objectId = null;
				if (op.getSite() != null) {
					objectId = UcmdbServiceProvider.getInstance().getSiteService()
							.findByIdAndVersionId(op.getSite(), version).getObjectId();
				}
				return new LightFnObject(op.getID_NPT(), op.getObjectId(), op.getName(),
						op.getType() != null ? op.getType().toString() : null, op.getExchangeCode(), objectId, null,
						null);

			}
			break;
		case EXCHANGE:
			Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService().findByNameAndVersionId(name,
					version);
			if (exchange != null) {
				/*
				 * String objectId=null; if(exchange.getSite() != null){ objectId
				 * =siteService.findByIdAndVersionId(exchange.getSite(),
				 * version.getId()).getObjectId(); }
				 */
				Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());
				return new LightFnObject(exchange.getId(), exchange.getCode(), exchange.getName(),
						exchange.getType() != null ? exchange.getType().toString() : null, exchange.getCode(),
						exchange.getSite() != null ? site.getObjectId() : null, null, null);

			}
			break;
		default:
			return new LightFnObject();
		}
		return new LightFnObject();
	}

	public LightFnObject getLightFnObjectByObjectId(OspParentType type, String objectId, String versionId)
			throws UcmdbException {
		try {
			switch (type) {
			case MSAN:
				MultiTechnologyAccess msan = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
						.findAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess.objectId.eq(objectId)
								.and(QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(versionId)))
						.stream().findFirst().orElse(null);

				if (msan != null) {
					String siteObjectId = null;
					if (msan.getSite() != null) {
						siteObjectId = UcmdbServiceProvider.getInstance().getSiteService()
								.findByIdAndVersionId(msan.getSite(), versionId).getObjectId();
					}

					return new LightFnObject(msan.getID_NPT(), msan.getObjectId(), msan.getName(),
							msan.getType() != null ? msan.getType().toString() : null, msan.getExchangeCode(),
							msan.getSite() != null ? siteObjectId : null, null, null);
				}
				break;

			case CABINET:
				Mdf cab = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(objectId,
						versionId);
				if (cab != null) {
					String SitebjectId = null;
					if (cab.getSite() != null) {
						SitebjectId = UcmdbServiceProvider.getInstance().getSiteService()
								.findByIdAndVersionId(cab.getSite(), versionId).getObjectId();
					}
					return new LightFnObject(cab.getID_NPT(), cab.getObjectId(), cab.getName(),
							cab.getType() != null ? cab.getType().toString() : null, cab.getExchangeCode(),
							cab.getSite() != null ? SitebjectId : null,
							cab.getParentType() != null ? cab.getParentType().toString() : null, cab.getParentId());

				}
				break;

			case MDU:
				MDU mdu = UcmdbServiceProvider.getInstance().getMduService().findByObjectIdAndVersionId(objectId,
						versionId);
				if (mdu != null) {
					String siteObjectId = null;
					if (mdu.getSite() != null) {
						siteObjectId = UcmdbServiceProvider.getInstance().getSiteService()
								.findByIdAndVersionId(mdu.getSite(), versionId).getObjectId();
					}
					return new LightFnObject(mdu.getID_NPT(), mdu.getObjectId(), mdu.getName(),
							mdu.getType() != null ? mdu.getType().toString() : null, mdu.getExchangeCode(),
							mdu.getSite() != null ? siteObjectId : null, null, mdu.getParentId());
				}
				break;

			case MDF:
				Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(objectId,
						versionId);
				if (mdf != null) {
					String siteObjectId = null;
					if (mdf.getSite() != null) {
						siteObjectId = UcmdbServiceProvider.getInstance().getSiteService()
								.findByIdAndVersionId(mdf.getSite(), versionId).getObjectId();
					}
					return new LightFnObject(mdf.getID_NPT(), mdf.getObjectId(), mdf.getName(),
							mdf.getType() != null ? mdf.getType().toString() : null, mdf.getExchangeCode(),
							mdf.getSite() != null ? siteObjectId : null,
							mdf.getParentType() != null ? mdf.getParentType().toString() : null, mdf.getParentId());

				}
				break;

			case ODF:
				Odf odf = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(objectId,
						versionId);
				if (odf != null) {
					String siteObjectId = null;
					if (odf.getSite() != null) {
						siteObjectId = UcmdbServiceProvider.getInstance().getSiteService()
								.findByIdAndVersionId(odf.getSite(), versionId).getObjectId();
					}
					return new LightFnObject(odf.getID_NPT(), odf.getObjectId(), odf.getName(),
							odf.getType() != null ? odf.getType().toString() : null, odf.getExchangeCode(),
							odf.getSite() != null ? siteObjectId : null, null, null);
				}
				break;
			// case EXCHANGE:
			// Exchange exc = versionService.getExchangeByExchangeCode(versionId, objectId);
			// if(exc != null)
			// return new LightFnObject(exc.getId(), exc.getCode(), exc.getName(),
			// exc.getType() != null ? exc.getType().toString() : null, exc.getCode(),
			// exc.getSite() != null ? exc.getSite().getObjectId() : null,
			// null, null);
			// break;
			default:
				return new LightFnObject();
			}

		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw e;
		}
		return null;
	}
	
	public LightTelecomNodeBeanContextHolder getLightTelecomNodeBeanContextHolder(String versionId,List<PossibleNodeType>possibleNodeTypes,Set<Enum<?>> filteredTypeCategories,List<String> neCustomizedAttributesNames,List<String> neCatalogueCustomizedAttributesNames){
		Map<String,Site> sitesById = new HashMap<>();
		Collection<Site> sites =getSites(versionId);
		for (Site site : sites) {
			sitesById.put(site.getID_NPT(), site);
		}

		List<LightTelecomNodeBean> lightTelecomNodeBeans =new ArrayList<LightTelecomNodeBean>();
		for (PossibleNodeType nodeType : possibleNodeTypes) 
			lightTelecomNodeBeans.addAll(getLightTelecomNodesByPossibleNodeType(versionId, nodeType));
		
		if(possibleNodeTypes.contains(PossibleNodeType.MultiTechnologyAccess) && filteredTypeCategories.contains(MTATypeCategory.OLT)){
			for(ONT ont : getOnts(versionId)){
				OntType ontType = UcmdbServiceProvider.getInstance().getOntTypeService().loadById(ont.getType());

				if(OntTypeCategory.BONT.equals(ontType.getOntTypeCategory())){
					LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, ont,ontType);
					lightNode.setTypeCategory(ontType.getOntTypeCategory());
					
					lightTelecomNodeBeans.add(lightNode);
					filteredTypeCategories.add(OntTypeCategory.BONT);
				}
			}
		}
			

			Map<String,Map<String,String>>  catalogueCustomAttibutesByNeIdAndAttribute=UcmdbServiceProvider.getInstance().getAdditionalInfoAttributeTypeService().getAdditionalInfoAttributesValuesByElementId(new HashSet<>(neCatalogueCustomizedAttributesNames), null);
			Map<String,Map<String,String>>  neCustomAttibutesByNeIdAndAttribute= UcmdbServiceProvider.getInstance().getAdditionalInfoAttributeTypeService().getAdditionalInfoAttributesValuesByElementId(new HashSet<>(neCustomizedAttributesNames), null);

			List<LightTelecomNodeBeanExtended> lightTelecomNodeBeanExtendeds=new ArrayList<LightTelecomNodeBeanExtended>();
			LightTelecomNodeBeanContextHolder result=new LightTelecomNodeBeanContextHolder(neCatalogueCustomizedAttributesNames,neCustomizedAttributesNames,lightTelecomNodeBeanExtendeds);

			LightTelecomNodeBeanExtended lightTelecomNodeBeanExtended;
			Site site=null;
			String value=null;
			Map<String,String> infoMap;
			
			for (LightTelecomNodeBean lightTelecomNodeBean : lightTelecomNodeBeans) {
				if(filteredTypeCategories!=null && !filteredTypeCategories.isEmpty() && lightTelecomNodeBean.getTypeCategory()!=null && !filteredTypeCategories.contains(lightTelecomNodeBean.getTypeCategory())){
					continue;
				}

				lightTelecomNodeBeanExtended=new LightTelecomNodeBeanExtended(lightTelecomNodeBean.getID_NPT(), lightTelecomNodeBean.getName(), lightTelecomNodeBean.getTypeId(), lightTelecomNodeBean.getOperator(), lightTelecomNodeBean.getGroupLabels(), lightTelecomNodeBean.getNodeType(),lightTelecomNodeBean.getZone(),lightTelecomNodeBean.getRegion(),lightTelecomNodeBean.getSiteId(),lightTelecomNodeBean.getObjectId(),lightTelecomNodeBean.getTypeName(),lightTelecomNodeBean.getManufacturer(),lightTelecomNodeBean.getTypeCategory());
				site=sitesById.get(lightTelecomNodeBean.getSiteId());
				lightTelecomNodeBeanExtended.setSiteName(site!=null?site.getName():null);

				for (String attributeName : neCatalogueCustomizedAttributesNames) {
					value=null;
					infoMap=catalogueCustomAttibutesByNeIdAndAttribute.get(attributeName);
					if(infoMap!=null){
						value= infoMap.get(lightTelecomNodeBean.getTypeId());
					}
					lightTelecomNodeBeanExtended.getCatalogueAdditionalInfo().add(value!=null?value:"");
				}

				for (String attributeName : neCustomizedAttributesNames) {
					value=null;
					infoMap=neCustomAttibutesByNeIdAndAttribute.get(attributeName);
					if(infoMap!=null){
						value= infoMap.get(lightTelecomNodeBean.getID_NPT());
					}

					lightTelecomNodeBeanExtended.getNeAdditionalInfo().add(value!=null?value:"");

				}
				lightTelecomNodeBeanExtendeds.add(lightTelecomNodeBeanExtended);
			}
			return result;
		}

		
		/**
		 * @return Collection of <code>LightTelecomNodeBean</code>
		 */
		public Collection<LightTelecomNodeBean> getLightTelecomNodesByPossibleNodeType(String versionId, PossibleNodeType nodeType) {
			Collection<LightTelecomNodeBean> lightNptObjects = new ArrayList<LightTelecomNodeBean>();
			
			if(nodeType == null)
				return lightNptObjects;
			
			switch (nodeType)
			{
				case BTS:
					for (Bts bean : getBtss(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getType(),
								UcmdbServiceProvider.getInstance().getOperatorService().loadById(bean.getOperator())
								, bean.getGroupLabels(), nodeType);
						lightNode.setSiteId(bean.getSite());
						lightNode.setParentId(bean.getParentTelecomComponent());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case BSC:
					for (Bsc bean : getBscs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getType(),
							UcmdbServiceProvider.getInstance().getOperatorService().loadById(bean.getOperator()), nodeType);
						BscType bscType = UcmdbServiceProvider.getInstance().getBscTypeService().loadById(bean.getBscType());
						lightNode.setSiteId(bean.getSite());
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setParentId(bean.getMscID() != null ? UcmdbServiceProvider.getInstance().getMscService().loadById( bean.getMscID()).getName(): "");
						lightNode.setParentId2(bean.getSgsnID() != null ? UcmdbServiceProvider.getInstance().getSgsnService().loadById( bean.getSgsnID()).getName() : "");
						fillCommonAttributesForLightTelecomNode(versionId, lightNode, bean.getSite(), bscType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case NodeB:
					for (NodeB bean : getNodeBs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getType(),
								UcmdbServiceProvider.getInstance().getOperatorService().loadById(bean.getOperator()), nodeType);
					
						lightNode.setSiteId(bean.getSiteid());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setTypeCategory(null);
						lightNode.setParentId(bean.getRnc());
						lightNptObjects.add(lightNode);
					}
					break;
				case IDU:
					for (Idu bean : getIdus(versionId)){
						IduType iduType = UcmdbServiceProvider.getInstance().getIduTypeService().loadById(bean.getType());
                        LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,iduType);
						lightNode.setTypeCategory(iduType.getIduTypeCategory());
						lightNptObjects.add(lightNode);
					}
					break;
				case ADM:
					for (Adm bean : getAdms(versionId)){
						AdmType admType = UcmdbServiceProvider.getInstance().getAdmTypeService().loadById(bean.getType());
						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,admType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case BATTERY:
					for (Battery bean : getBatteries(versionId)){
						//battery has no type in ucmdb so  i pass null
						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,null);
//						lightNode.setTypeCategory(bean.getTypeCategory());
						lightNptObjects.add(lightNode);
					}
					break;
				case GENERATOR:
					for (Generator bean : getGenerators(versionId)){
						//Generator not exist in UCMDB so i pass null 
						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean, null);
//						lightNode.setTypeCategory(bean.getTypeCategory());
						lightNptObjects.add(lightNode);
					}
					break;
				case Router:
					for (Router bean : getRouters(versionId)){
						RouterType routerType = UcmdbServiceProvider.getInstance().getRouterTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,routerType);
						lightNode.setTypeCategory(routerType.getRouterTypeCategory());
						lightNptObjects.add(lightNode);
					}
					break;
				case MSC:
					for (Msc bean : getMscs(versionId))
					{
						MscType mscType = UcmdbServiceProvider.getInstance().getMscTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,mscType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case EthernetSwitch:
					for (EthernetSwitch bean : getEthernetSwitches(versionId)){
						EthernetSwitchType ethernetSwitchType = UcmdbServiceProvider.getInstance().getEthernetSwitchTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,ethernetSwitchType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case MSS:
					for (Mss bean : getMsss(versionId))
					{
						MssType mssType = UcmdbServiceProvider.getInstance().getMssTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,mssType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case MGW:
					for (Mgw bean : getMgws(versionId))
					{
						MgwType mgwType = UcmdbServiceProvider.getInstance().getMgwTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,mgwType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case DDF:
					for (GsmDfd bean : getDfds(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), "", nodeType);
						lightNode.setSiteId(bean.getSite());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				
				case ATMSwitch:
					for (AtmSwitch bean : getAtmSwitches(versionId)){						
						AtmSwitchType atmSwitchType = UcmdbServiceProvider.getInstance().getAtmSwitchTypeService().loadById(bean.getType());
                    	LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,atmSwitchType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case WDM:
					for (Wdm bean : getWdms(versionId)){
						WdmType wdmType = UcmdbServiceProvider.getInstance().getWdmTypeService().loadById(bean.getType());
                        LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,wdmType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case ONT:
					for (ONT bean : getOnts(versionId)){
						OntType ontType = UcmdbServiceProvider.getInstance().getOntTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,ontType);
						lightNode.setTypeCategory(ontType.getOntTypeCategory());
						lightNode.setExchange(bean.getExchangeCode());
						lightNptObjects.add(lightNode);
					}
					break;
				case XDSL_BOX:
					for (XDSLBox bean : getXdslBoxs(versionId)){
						XdslBoxType xdslBoxType = UcmdbServiceProvider.getInstance().getXdslBoxTypeService().loadById(bean.getType());
                        LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,xdslBoxType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case XDSL_SPLITTER:
					for (XDSLSplitter bean : getXdslSplitters(versionId)){
						XDSLSplitterType xdslSplitterType = UcmdbServiceProvider.getInstance().getXdslSplitterTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,xdslSplitterType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case MultiTechnologyAccess:
					for (MultiTechnologyAccess bean : getMultiTechnologyAccesses(versionId))
					{
						MultiTechnologyAccessType multiTechnologyAccessType = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightObject = getLightTelecomNode(versionId, bean,multiTechnologyAccessType);
						//lightNptObjects.add(getLightTelecomNode(versionId, bean));
						lightObject.setTypeCategory(multiTechnologyAccessType.getMTATypeCategory());
						lightObject.setName(bean.getName());
						lightObject.setObjectId(bean.getObjectId());
						lightObject.setExchange(bean.getExchangeCode());
						lightNptObjects.add(lightObject);
					}
					break;
				case SmartExtension:
					for (SmartExtension bean : getSmartExtensions(versionId)){
						SmartExtensionType smartExtensionType = UcmdbServiceProvider.getInstance().getSmartExtensionTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,smartExtensionType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case Site:
					for (Site bean : getSites(versionId))
					{
						//IMT_GROUP not exist on UCMDB
//						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), null, bean.getGroupLabels(), nodeType);
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), null, nodeType);

						lightNode.setObjectId(bean.getObjectId());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNptObjects.add(lightNode);
					}
					break;
				case ODF:
					for (Odf bean : getOdfs(versionId)){
						OdfType odfType = UcmdbServiceProvider.getInstance().getOdfTypeService().loadById(bean.getType());
                     	LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,odfType);
						lightNode.setTypeCategory(odfType.getODFTypeCategory());
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setExchange(bean.getExchangeCode());
						lightNode.setParentId(bean.getParentId());
						lightNptObjects.add(lightNode);
					}
					break;
				case MDF:
					for (Mdf bean : getMdfs(versionId)){
						LightTelecomNodeBean lightNode=new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getCatalogType(), nodeType);
						
						lightNode.setTypeCategory(null);
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setExchange(bean.getExchangeCode());
						lightNode.setParentId(bean.getParentId());
						lightNptObjects.add(lightNode);
					}
					break;
				case MDU:
					for (MDU bean : getMdus(versionId)){
						MduType mduType = UcmdbServiceProvider.getInstance().getMduTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,mduType);
						lightNode.setTypeCategory(null);
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setExchange(bean.getExchangeCode());
						lightNptObjects.add(lightNode);
					}
					break;
				case GGSN:
					for (Ggsn bean : getGgsns(versionId))
					{
						GgsnType ggsnType = UcmdbServiceProvider.getInstance().getGgsnTypeService().loadById(bean.getType());
						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,ggsnType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case SGSN:
					for (Sgsn bean : getSgsns(versionId))
					{
						SgsnType sgsnType = UcmdbServiceProvider.getInstance().getSgsnTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,sgsnType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case HSS:
					for (Hss bean : getHsss(versionId))
					{
						HssType hssType = UcmdbServiceProvider.getInstance().getHssTypeService().loadById(bean.getType());
                		LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,hssType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case PGW:
					for (Pgw bean : getPgws(versionId))
					{
						PgwType pgwType = UcmdbServiceProvider.getInstance().getPgwTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,pgwType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case RanBs:
					for (RanBsNode bean : getRanBss(versionId))
					{
						RanBsNodeType ranBsNodeType = UcmdbServiceProvider.getInstance().getRanBsNodeTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,ranBsNodeType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case DXX:
					for (Dxx bean : getDxxs(versionId)){
						DxxType dxxType = UcmdbServiceProvider.getInstance().getDxxTypeService().loadById(bean.getType());
                      	LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,dxxType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case TRAU:
					for (Trau bean : getTraus(versionId))
					{
						TrauType trauType = UcmdbServiceProvider.getInstance().getTrauTypeService().loadById(bean.getType());
						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,trauType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case RNC:
					for (Rnc bean : getRncs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getType(),
								UcmdbServiceProvider.getInstance().getOperatorService().loadById(bean.getOperator()), nodeType);
						RncType rncType = UcmdbServiceProvider.getInstance().getRncTypeService().loadById(bean.getRncType());

						lightNode.setSiteId(bean.getSite());
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setParentId(bean.getMsc() != null ? UcmdbServiceProvider.getInstance().getMscService().loadById( bean.getMsc()).getObjectId(): "");
						lightNode.setParentId2(bean.getSgsn() != null ? UcmdbServiceProvider.getInstance().getSgsnService().loadById( bean.getSgsn()).getObjectId() : "");
					
						fillCommonAttributesForLightTelecomNode(versionId, lightNode, bean.getSite(),rncType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case MFS:
					for (Mfs bean : getMfss(versionId)){
						MfsType mfsType = UcmdbServiceProvider.getInstance().getMfsTypeService().loadById(bean.getType());
						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,mfsType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case eNodeB:
					for (ENodeB bean : getENodeBs(versionId))
					{

						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getType(),
								UcmdbServiceProvider.getInstance().getOperatorService().loadById(bean.getOperator()), bean.getNeType());
						lightNode.setSiteId(bean.getSite());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case MME:
					for (MME bean : getMmes(versionId)){
						MmeType mmeType = UcmdbServiceProvider.getInstance().getMmeTypeService().loadById(bean.getType());
						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,mmeType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case SGW:
					for (SGW bean : getSgws(versionId)){
						SgwType sgwType = UcmdbServiceProvider.getInstance().getSgwTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,sgwType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case SRanController:
					for (SRanController bean : getSRanControllers(versionId))
					{
						SRanControllerType sRanControllerType = UcmdbServiceProvider.getInstance().getSRanControllerTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode = getLightTelecomNode(versionId, bean,sRanControllerType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				case COREELEMENT:
					for (CoreElement bean : getCoreElements(versionId)){
						CoreelementType coreelementType = UcmdbServiceProvider.getInstance().getCoreElementTypeService().loadById(bean.getType());

						LightTelecomNodeBean lightNode=getLightTelecomNode(versionId, bean,coreelementType);
						lightNode.setTypeCategory(coreelementType.getCoreElementTypeCategory());
						lightNptObjects.add(lightNode);
					}
					break;
				case ThreeGCell:
					for (ThreeGCell bean : getThreegCells())
					{
						LightTelecomNodeBean lightTelecomNodeBean = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), null, nodeType);
						lightTelecomNodeBean.setParentId(bean.getNodeB() != null ? bean.getNodeB() : null);
						lightTelecomNodeBean.setElementNodeId(bean.getElementNodeId());
						lightNptObjects.add(lightTelecomNodeBean);
					}
					break;
				case LTE_CELL:
					for (LteCell bean : getLteCells())
					{
						LightTelecomNodeBean lightTelecomNodeBean = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), null, nodeType);
						lightTelecomNodeBean.setParentId(bean.getEnodeb());
						lightTelecomNodeBean.setElementNodeId(bean.getElementNodeId());
						lightNptObjects.add(lightTelecomNodeBean);
					}
					break;
				
				case GSM_CELL:
					for (GsmCell bean : getGsmCells())
					{
						Operator operator = null;
						
						if (bean.getBts() != null){
							Bts bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(bean.getBts());
							if(bts!=null){
								operator =  UcmdbServiceProvider.getInstance().getOperatorService().loadById(bean.getBts());
							}
						}
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), null, operator, nodeType);
						lightNode.setSiteId(bean.getBts()!= null? UcmdbServiceProvider.getInstance().getBtsService().loadById(bean.getBts()).getSite():null);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setParentId(bean.getBts());
						lightNptObjects.add(lightNode);
					}
					
					break;
				case RadioAntenna:
					for (RadioAntenna bean : getRadioAntennas(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getRadioAntennaType() == null ? "" : bean.getRadioAntennaType(),
						        nodeType);
						lightNode.setSiteId(bean.getSite());
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNptObjects.add(lightNode);
					}
				case HLR:
					for (Hlr bean : getHlrs(versionId))
					{
						HlrType hlrType = UcmdbServiceProvider.getInstance().getHlrTypeService().loadById(bean.getHlrType());

					
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), bean.getType(), nodeType);
						fillCommonAttributesForLightTelecomNode(versionId, lightNode, bean.getSite(), hlrType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
				
				case GSM_RAC:
					for (GsmRoutingArea bean : getGsmRacs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNptObjects.add(lightNode);
					}
					break;
				case UMTS_RAC:
					for (ThreeGRoutingArea bean : getThreegRacs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNptObjects.add(lightNode);
					}
					break;
				case GSM_LAC:
					for (GsmLocationArea bean : getGsmLacs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNptObjects.add(lightNode);
					}
					break;
				case UMTS_LAC:
					for (ThreeGLocationArea bean : getThreegLacs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNptObjects.add(lightNode);
					}
					break;
				case Repeater:
					for (Repeater bean : getRepeaters(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNptObjects.add(lightNode);
					}
					break;
				case AntennaSupport:
					for (AntennaSupport bean : getAntennaSupports(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNode.setElementNodeId(bean.getElementNodeId());
						lightNptObjects.add(lightNode);
					}
					break;
				case TAC:
					for (TrackingArea bean : getTacs(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNptObjects.add(lightNode);
					}
					break;
				case IPCLK:
					for (Ipclk bean : getIpclks(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNode.setTypeCategory(null);
						lightNptObjects.add(lightNode);
					}
					break;
					
				case Optical_Splitter:
					for (OpticalSplitter bean : getOpticalSplitters(versionId))
					{
						LightTelecomNodeBean lightNode = new LightTelecomNodeBean(bean.getID_NPT(), bean.getName(), nodeType);
						lightNode.setTypeCategory(null);
						lightNode.setObjectId(bean.getObjectId());
						lightNode.setExchange(bean.getExchangeCode());
						lightNptObjects.add(lightNode);
					}
					break;
					
				default:
					
					break;
			}
			
			return lightNptObjects;
		}
		
		
		private LightTelecomNodeBean getLightTelecomNode(String versionId, TelecomNodeBean<?> bean, NodeType nodeTypeBean) {
			LightTelecomNodeBean node = new LightTelecomNodeBean(bean.getID_NPT(), bean.getNptName(), bean.getCatalogType() == null ? "" : bean.getCatalogType(), bean.getNeType());
			node.setSiteId(bean.getSite());
			node.setObjectId(bean.getObjectId());
			fillCommonAttributesForLightTelecomNode(versionId, node, bean.getSite(),nodeTypeBean);
			return node;
		}
		private void fillCommonAttributesForLightTelecomNode(String versionId, LightTelecomNodeBean lightNode, String siteId, NodeType nodeTypeBean ) {
			if(siteId != null && !siteId.isEmpty())
			{
				Site siteBean = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
				if(siteBean !=null && siteBean.getZoneId()!=null && !siteBean.getZoneId().isEmpty()) {
 				NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(siteBean.getZoneId()); 
				
				if(zone != null)
				{
					lightNode.setZone(zone.toString());
					
					NpsArea areaBean = zone.getArea() != null ? UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(zone.getArea()) : null;
					if(areaBean != null)
					{
						lightNode.setRegion(areaBean.getName());
					}
				}
				
				}
			}
			
			if(nodeTypeBean != null)
			{
				lightNode.setManufacturer(nodeTypeBean.getManufacturerName());
				lightNode.setTypeId(nodeTypeBean.getId());
				lightNode.setTypeName(nodeTypeBean.getName());
			}
		}
		

	private List<OspPort> getCopperPorts(Mdf mdf, Set<String> usedPorts) {

		List<OspPort> result = new ArrayList<OspPort>();

		Collection<MdfCabinet> cabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService()
				.findByMdfId(mdf.getId());

		if (cabinets != null && cabinets.size() > 0) {
			for (MdfCabinet cabinet : cabinets) {
				List<MdfMagazine> magazines = UcmdbServiceProvider.getInstance().getMdfMagazineService()
						.findByCabinetId(cabinet.getId());

				if (magazines != null && magazines.size() > 0) {
					for (MdfMagazine magazine : magazines) {
						List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService()
								.findByMagazine(magazine.getId());
						for (MdfPort port : ports) {
							CopperPort copperPort = new CopperPort(port, cabinet);
							if (!usedPorts.contains(copperPort.getId()))
								result.add(copperPort);
						}
					}
				}
			}
		}

		return result;
	}

	private List<OspPort> getFiberPorts(Odf odf, Set<String> usedPorts) {

		List<OspPort> result = new ArrayList<OspPort>();

		Collection<OdfCabinet> cabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService()
				.findByOdfId(odf.getId());

		if (cabinets != null && cabinets.size() > 0) {
			for (OdfCabinet cabinet : cabinets) {
				List<OdfMagazine> magazines = UcmdbServiceProvider.getInstance().getOdfMagazineService()
						.findByCabinetId(cabinet.getId());

				if (magazines != null && magazines.size() > 0) {
					for (OdfMagazine magazine : magazines) {
						List<OdfPort> ports = UcmdbServiceProvider.getInstance().getOdfPortService()
								.findByMagazine(magazine.getId());
						for (OdfPort port : ports) {
							FiberPort foPort = new FiberPort(port, cabinet);
							if (!usedPorts.contains(foPort.getId()))
								result.add(foPort);
						}
					}
				}
			}
		}

		return result;
	}

	private List<OspPort> getActivePorts_(InvNetworkElement ne, Set<String> usedPorts) {

		List<OspPort> result = new ArrayList<OspPort>();

		Map<String, NodeInterfaceBean> interfaces = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getAllInterfacesMap(ne.getId(), ne.getNodeType(), ne.getVersionId());

		interfaces.values().stream().sorted().forEach(ni -> {
			ActivePort port = new ActivePort(ni);
			if (!usedPorts.contains(port.getId()))
				result.add(port);
		});

		return result;
	}

	public List<OspPort> getFreeOspPorts(String nodeId, String versionId) {

		InvNetworkElement ne = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(nodeId);
		if (ne != null) {
			Collection<OspConnection> exisitingConnections = getOspConnectionByNode1OrNode2(versionId, nodeId);

			Set<String> usedPorts = Collections.emptySet();
			if (exisitingConnections != null && !exisitingConnections.isEmpty())
				usedPorts = exisitingConnections.stream()
						.map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id() : o.getElement2Id())
						.collect(Collectors.toSet());

			if (ne.getNodeType().equals(PossibleNodeType.MDF))
				return getCopperPorts(UcmdbServiceProvider.getInstance().getMdfService().loadById(nodeId), usedPorts);
			else if (ne.getNodeType().equals(PossibleNodeType.ODF))
				return getFiberPorts(UcmdbServiceProvider.getInstance().getOdfService().loadById(nodeId), usedPorts);
			else
				return getActivePorts_(ne, usedPorts);
		}

		return Collections.emptyList();
	}

	public void validateHsrpIp(IPData interfaceIp, IPData hsrpIP, String versionId, HsrpType hsrpType)
			throws UcmdbException {
		String errorMessage = "";
		if ((interfaceIp == null || interfaceIp.getIpAddress() == null || interfaceIp.getMask() == null)
				&& !HsrpType.ANYCAST.equals(hsrpType))
			errorMessage = "The HSRP interface shall have an IP";
		if (hsrpIP == null)
			errorMessage += UcmdbI18nManager.getText("exception.hsrp.hsrpIp.notNull");
		else if (hsrpIP.getIpAddress() == null || hsrpIP.getMask() == null)
			errorMessage += UcmdbI18nManager.getText("exception.hsrp.hsrpIp.missingData");

		if (!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);
	}

	public void validateIpInterfaceProtocol(String nepInterfaceId, String parentInterfaceId, Long vlanId,
			IPData hsrpIpData, boolean isHsrp, HsrpType hsrpType, String versionId) throws UcmdbException {

		Category cat = null;
		String errorMessage = "";

		if (isHsrp
				&& (hsrpIpData == null || hsrpIpData.getIpAddress() == null || hsrpIpData.getIpAddress().isEmpty())) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.hsrp.hsrpIp.missingData"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		if (nepInterfaceId == null || nepInterfaceId.isEmpty()) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("exception.ipInterfaceProtocol.nepInterfaceId.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		Object nepInterface = null;
		InvNode telNode = null;

		if (parentInterfaceId == null || parentInterfaceId.isEmpty())// Abstract Interface
		{
			// search for NodeInterface
			NodeInterfaceBean nodeInterface = getNodeInterfaceBean(versionId, nepInterfaceId);

			if (nodeInterface == null) {
				// Search for logical interface
				LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
						.findByIdAndVersionId(parentInterfaceId, versionId);

				if (logicalInterface == null) {
					errorMessage += UcmdbI18nManager.getText("exception.interface.notFound");
					cat = Category.MISSING_INTERFACE;
				} else {
					nepInterface = logicalInterface;
					telNode = findByVersionIdAndNodeId(versionId, logicalInterface.getNodeId());
				}
			} else {
				nepInterface = nodeInterface.getNodeInterface();
				telNode = nodeInterface.getNode();
				List<Long> savedVlanIds = new ArrayList<Long>();

				try {
					savedVlanIds = getVlanIdsByNodeInterface(nodeInterface.getNodeInterface());
				} catch (Exception e) {
					errorMessage += "\n" + e.getMessage();
				}

				if (vlanId != null && savedVlanIds.size() > 0 && !savedVlanIds.contains(vlanId)) {
					errorMessage += "\n" + UcmdbI18nManager
							.getText(UcmdbI18nManager.getText("exception.ipInterfaceProtocol.vlanIdNotFound"));
					cat = Category.NOT_FOUND_FOR;
				}
			}
		}

		else
		// search for subInterface
		{
			try {
				SubInterface s = getSubInterfaceByIdAndInterfaceId(versionId, parentInterfaceId, nepInterfaceId);
				nepInterface = s;
				if (s == null) {
					errorMessage += "\n" + UcmdbI18nManager.getText("exception.interface.notFound");
					cat = Category.MISSING_INTERFACE;
				} else if (vlanId != null && s.getVlanId() != null && !s.getVlanId().trim().equals(vlanId + "")) {
					errorMessage += "\n" + UcmdbI18nManager
							.getText(UcmdbI18nManager.getText("exception.ipInterfaceProtocol.vlanIdNotFound"));
					cat = Category.NOT_FOUND_FOR;
				}

				NodeInterfaceBean nodeInterface = getNodeInterfaceBean(versionId, parentInterfaceId);
				if (nodeInterface != null)
					telNode = nodeInterface.getNode();
				else {
					LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
							.findByIdAndVersionId(parentInterfaceId, versionId);
					if (logicalInterface != null)
						telNode = findByVersionIdAndNodeId(versionId, logicalInterface.getNodeId());
				}
			} catch (UcmdbException e) {
				errorMessage += "\n" + e.getMessage();
			}
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		if (isHsrp && !HsrpType.LACP.equals(hsrpType)) {
			IPData interfaceIp = null;
			if (nepInterface instanceof AbstractInterface) {
				AbstractInterface abstractInterface = (AbstractInterface) nepInterface;

				if (abstractInterface != null && abstractInterface.getIpData() != null)
					interfaceIp = UcmdbServiceProvider.getInstance().getIpDataService()
							.loadById(abstractInterface.getIpData());
			} else if (nepInterface instanceof SubInterface) {
				SubInterface subInterface = (SubInterface) nepInterface;

				if (subInterface != null && subInterface.getIpdata() != null)
					interfaceIp = UcmdbServiceProvider.getInstance().getIpDataService()
							.loadById(subInterface.getIpdata());
			}

			validateHsrpIp(interfaceIp, hsrpIpData, versionId, hsrpType);

			if (telNode == null/* || !(telNode instanceof Router) */) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getText("exception.ipInterfacehsrp.hsrpOnlyForRouter"));
				e.setCat(Category.CREATED_FOR_ROUTER_ONLY);
				throw e;
			}
		}
	}
	
	public List<InvInterfaceAssociation> findInterfaceAssociationsByNodId(String nodeId, String versionId){
		return UcmdbServiceProvider.getInstance().getInvInterfaceAssociationService().findByVersionIdAndNodeId(versionId, nodeId);
	}

	public SubInterface getSubInterfaceByIdAndInterfaceId(String versionId, String parentInterfaceId,
			String subInterfaceId) throws UcmdbException {
		if (parentInterfaceId == null || parentInterfaceId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getText("exception.nodeId.notNull"));

		if (subInterfaceId == null || subInterfaceId.isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getText("exception.ipInterfaceProtocol.parentInterfaceId.notNull"));

		NodeInterface nodeInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.findByVersionIdAndId(versionId, parentInterfaceId).get(0);
		AbstractInterface abstractInterface = null;

		if (nodeInterface == null) {
			abstractInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findByIdAndVersionId(parentInterfaceId, versionId);
			if (abstractInterface == null)
				throw new UcmdbException(UcmdbI18nManager.getText("exception.interface.notFound"));
		} else
			abstractInterface = nodeInterface;

		for (SubInterface subI : abstractInterface.getSubInterfaces())
			if (subI.getId() != null && subI.getId().equals(subInterfaceId))
				return subI;

		throw new UcmdbException(UcmdbI18nManager.getText("exception.subInterface.notFound"));
	}

	private List<Long> getVlanIdsByNodeInterface(AbstractInterface nodeInterface) throws UcmdbException {
		List<Long> vlanids = new ArrayList<Long>();

		if (nodeInterface == null)
			return vlanids;

		String vlanIdsTrunk = nodeInterface.getVlanSetTrunk();

		if (vlanIdsTrunk != null && !vlanIdsTrunk.isEmpty()) {
			try {
				if (vlanIdsTrunk.contains(",")) {
					String[] vlanIds = vlanIdsTrunk.split(",");
					for (int i = 0; i < vlanIds.length; i++) {
						String vlanId = vlanIds[i].trim();
						if (vlanId != null && !vlanId.isEmpty())
							vlanids.addAll(getVlanIdTrunkRange(vlanId));
					}
				} else {
					vlanids.addAll(getVlanIdTrunkRange(vlanIdsTrunk));
				}
			} catch (NumberFormatException e) {
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("exception.vlan.idsTrunk.number.commas", vlanIdsTrunk));
			} catch (Exception e) {
				throw new UcmdbException(e.getMessage());
			}
		}

		if (nodeInterface.getVlanId() != null) {
			try {
				vlanids.add(Long.valueOf(nodeInterface.getVlanId()));
			} catch (Exception e) {
				throw new UcmdbException(e.getMessage());
			}
		}

		return vlanids;
	}

	private List<Long> getVlanIdTrunkRange(String vlanIdsTrunk) throws Exception {
		List<Long> vlanids = new ArrayList<Long>();
		// int max = 4094;
		if (vlanIdsTrunk.contains("-")) {
			String[] vlanTab = vlanIdsTrunk.split("-");
			if (vlanTab.length > 1) {
				int from = Integer.valueOf(vlanTab[0].trim());
				int to = Integer.valueOf(vlanTab[1].trim());
				if (from < to)
					for (int i = from; i <= to; i++)
						vlanids.add(Long.valueOf(i));
			} else {
				vlanids.add(Long.valueOf(vlanIdsTrunk.trim()));
			}
		} else
			vlanids.add(Long.valueOf(vlanIdsTrunk.trim()));

		return vlanids;
	}

	public RsvpDestination getRsvpDestByNodeId(String versionId, String destinationId) {
		if (destinationId == null)
			return null;
		List<RsvpDestination> lst = UcmdbServiceProvider.getInstance().getRsvpDestinationService()
				.findAnyMatching(QRsvpDestination.rsvpDestination.isNotNull()
						.and(QRsvpDestination.rsvpDestination.router.isNotNull())
						.and(QRsvpDestination.rsvpDestination.router.eq(destinationId)));
		if (!lst.isEmpty())
			return lst.get(0);
		return null;
	}

	

	public Set<String> getNumberedAccessNodes() {
	    if (numberedAccessNodes == null || numberedAccessNodes.isEmpty()) {
	        return new HashSet<>();
	    }
	    return new HashSet<>(Arrays.asList(numberedAccessNodes.split(",")));
	}

	public String getNeighborRecordPortCaptionByIp(String versionId, String ipAddresse) {
		if (ipAddresse == null || ipAddresse.isEmpty())
			return null;

		IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().findByVersionIdAndIpAddress(versionId,
				ipAddresse);

		if (ipData != null) {
			String ipInterfaceId = ipData.getNodeId();

			if (ipInterfaceId == null)
				return null;

			NodeInterface ipInterface = null;

			if (UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.findByVersionIdAndId(versionId, ipInterfaceId).size() > 0)
				ipInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.findByVersionIdAndId(versionId, ipInterfaceId).get(0);
			if (ipInterface != null && ipInterface.getIpData() != null
					&& ipInterface.getIpData().equals(ipData.getId()))
				return ipInterface.toString();

			LogicalInterface logicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
					.findByIdAndVersionId(ipInterfaceId, versionId);

			if (logicalInterface != null && logicalInterface.getIpData() != null
					&& logicalInterface.getIpData().equals(ipData.getId()))
				return logicalInterface.getInterfaceName();

			SubInterface subInterface = UcmdbServiceProvider.getInstance().getSubInterfaceService()
					.findByIdAndVersionId(ipInterfaceId, versionId);

			if (subInterface != null)
				return subInterface.getName();
		}
		return null;
	}
	public List<LightAbstractInterface> getPhysicalInterfacesByNeIdNeType(String versionId, String neId,
			PossibleNodeType neType) {
		List<LightAbstractInterface> result = new ArrayList<LightAbstractInterface>();
//
//		if(versionId == null || neId == null || neType == null)
//			return result;
//		TelecomNodeBean<?> node = getTelecomNodeByIdByType(versionId, neId, neType);
//		if(node == null)
//			return result;
//
//		Collection<NodeInterfaceBean> nodeInterfaces =  UcmdbServiceProvider.getInstance()
//				.getNodeInterfaceService().getAllInterfaces(node);
//		for(NodeInterfaceBean nodeInterface : nodeInterfaces)
//		{
//			result.add(LightAbstractInterface.fromNodeInterfaceBean(nodeInterface,neId,neType));
//
//		}
//		return result;
		return result; 
	}
	public TelecomNodeBean getTelecomNodeByIdByType(String versionId, String id, PossibleNodeType neType) {
		switch (neType)
		{
			case BTS:
				return getBts (versionId,id);
			case BSC:
				return getBsc (versionId,id);
			case NodeB:
				return getNodeB (versionId,id);
			case IDU:
				return getIdu (versionId,id);
			case ADM:
				return getAdm (versionId,id);
			case BATTERY:
				return getBattery (versionId,id);
			case GENERATOR:
				return getGenerator (versionId,id);
			case Router:
				return getRouter (versionId,id);
			case MSC:
				return getMsc (versionId,id);
			case EthernetSwitch:
				return getEthernetSwitch (versionId,id);
			case MSS:
				return getMss (versionId,id);
			case MGW:
				return getMgw (versionId,id);
			case DDF:
				return getDfd (versionId,id);
			case ATMSwitch:
				return getAtmSwitch(versionId,id);
			case WDM:
				return getWdm (versionId,id);
			case ONT:
				return getONT (versionId,id);
			case XDSL_BOX:
				return getXDSLBoxBeanById (versionId,id);
			case XDSL_SPLITTER:
				return getXDSLSplitterById(versionId,id);
			case MultiTechnologyAccess:
				return getMultiTechnologyAccess(versionId,id);
			case SmartExtension:
				return getSmartExtension (versionId,id);
			case ODF:
				return getOdf (versionId,id);
			case MDF:
				return getMdf (versionId,id);
			case MDU:
				return getMdu (versionId,id);
			case GGSN:
				return getGgsn (versionId,id);
			case SGSN:
				return getSgsn (versionId,id);
			case HSS:
				return getHss (versionId,id);
			case PGW:
				return getPgw (versionId,id);
			case RanBs:
				return getRanBs (versionId,id);
			case DXX:
				return getDxx (versionId,id);
			case TRAU:
				return getTrau (versionId,id);
			case RNC:
				return getRnc (versionId,id);
			case MFS:
				return getMfs (versionId,id);
			case eNodeB:
				return getENodeB (versionId,id);
			case MME:
				return getMme (versionId,id);
			case SGW:
				return getSgw (versionId,id);
			case SRanController:
				return getSRanController (versionId,id);
			case COREELEMENT:
				return getCoreElement (versionId,id);
			case HLR:
				return getHlr (versionId,id);
			case IPCLK:
				return getIpclk(versionId, id);
			case Optical_Splitter:
				return getOpticalSplitter(versionId, id);
			default:
				return null;
		}
	}
	
	public List<LightAbstractInterface> getAllInterfacesByNeIdNeType(String versionId, String neId,
			PossibleNodeType neType) {


		List<LightAbstractInterface> result= new ArrayList<>();
		TelecomNodeBean<?> node = getTelecomNode(versionId, neId);

		if(node == null)
			return result;
		
		//Management
		VirtualInterface management1=  UcmdbServiceProvider.getInstance().getVirtualInterfaceService().getManagementInterface1(node.getElementId());
		VirtualInterface management2=  UcmdbServiceProvider.getInstance().getVirtualInterfaceService().getManagementInterface2(node.getElementId());
		if(management1!=null){
			result.add(LightAbstractInterface.fromVirtualInterface(management1, VirtualInterfaceName.MANAGEMENT1,neId,neType));
		}
		if(management2!=null){
			result.add(LightAbstractInterface.fromVirtualInterface(management2, VirtualInterfaceName.MANAGEMENT2,neId,neType));
		}


		//Physical
//		Collection<NodeInterfaceBean> nodeInterfaces = NepServices.getPhyInfoService().getAllInterfaces(node);
//		if(nodeInterfaces != null && !nodeInterfaces.isEmpty())
//			for (NodeInterfaceBean nodeInterface : nodeInterfaces)
//			{
//				result.add(LightAbstractInterface.fromNodeInterfaceBean(nodeInterface,neId,neType));
//
//				for (SubInterface subInterface : nodeInterface.getSubInterfaces())
//				{
//					result.add(LightAbstractInterface.fromSubInterface(subInterface, nodeInterface.getKey(), nodeInterface.getPortCaption(),neId,neType));
//				}
//			}

		//Logical
		List<LogicalInterface> logicalInterfaces = getLogicalInterfacesByNodeId(versionId, neId);
		if(logicalInterfaces != null && !logicalInterfaces.isEmpty())
			for (LogicalInterface logicalInterface : logicalInterfaces)
			{
				result.add(LightAbstractInterface.fromLogicalInterface(logicalInterface,neId,neType));

				for (SubInterface subInterface : logicalInterface.getSubInterfaces())
				{
					result.add(LightAbstractInterface.fromSubInterface(subInterface, logicalInterface.getInterfaceName(), logicalInterface.getInterfaceName(),neId,neType));
				}
			}

		return result;
	}

	public CustomNeDetails getSubscriberCE(String subscriberNumber, String versionId) throws UcmdbException {

		CustomNeDetails result = null;
		TelecomNodeBean ce = null;

		log.info("The Version ID received in SubscriberManagementGatewayImpl.getSubscriberCE() equal : " + versionId);
		if (subscriberNumber == null || subscriberNumber.isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "subscriberNumber"));

		if (versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

		ServiceAccount serviceAccount = null;
		try {
			serviceAccount = UcmdbServiceProvider.getInstance().getServiceAccountService()
					.getServiceAccountByNumber(subscriberNumber);
		} catch (UcmdbException e) {
			log.info("Error while getting service Account not found for subscriber :  " + subscriberNumber, e);
		}

		if (serviceAccount != null) {
			List<ServiceAccountNeRelation> relations = UcmdbServiceProvider.getInstance()
					.getServiceAccountNeRelationService()
					.getServiceAccountNeRelationByServiceAccountId(serviceAccount.getId(), versionId);
			if (relations != null && !relations.isEmpty()) {
				log.info(relations.size() + "service account NE relations found for this Service Account ID : "
						+ serviceAccount.getId());
				Map<String, ServiceAccountNeRelation> neIds = relations.stream().collect(
						Collectors.toMap(ServiceAccountNeRelation::getNeId, Function.identity(), (k1, k2) -> k1));
				Map<String, String> networkPositionsByNeId = UcmdbServiceProvider.getInstance()
						.getElementAdditionalInfoService()
						.getAdditionalInfoAttributeValueByElementId("NE_Network_Position", versionId);
				log.info(networkPositionsByNeId.size()
						+ "Network Positions By NeId found for this Service Account ID : " + serviceAccount.getId());
				for (String neId : neIds.keySet()) {
					if (networkPositionsByNeId.containsKey(neId)
							&& networkPositionsByNeId.get(neId).equalsIgnoreCase("CE")) {

						ServiceAccountNeRelation relation = neIds.get(neId);
						log.info("One CE ServiceAccountNeRelation found of type : " + relation.getNeType());
						if (PossibleNodeType.ONT.equals(relation.getNeType())) {
							ce = getONT(versionId, relation.getNeId());
//							log.info("One CE found of ONT type : " + ce.getNeType());
						} else if (PossibleNodeType.Router.equals(relation.getNeType())) {
							ce = getRouter(versionId, relation.getNeId());
//							log.info("One CE found of ROUTER type : " + ce.getNeType());
						}
						break;
					}
				}
			} else
				log.info("No service account NE relations found for this Service Account ID : "
						+ serviceAccount.getId());
		}

		else {
			log.info("Service Account not found for subscriber :  " + subscriberNumber);
		}
		if (ce == null) {
			List<MplsDetails> mplsDetails = UcmdbServiceProvider.getInstance().getMplsDetailsService()
					.getMplsDetailsBySubno(versionId, subscriberNumber);
			log.info(mplsDetails.size() + "Mpls Details found for this subscriber number : " + subscriberNumber);
			for (MplsDetails details : mplsDetails) {
				if (details.getAccessDeviceType() != null) {
					log.info("One Access Device found of type : " + details.getCeNeType());
					if (PossibleNodeType.ONT.equals(details.getCeNeType())) {
						ce = getONT(versionId, details.getCeId());
//						log.info("One CE found of ONT type : " + ce.getNeType());
					} else if (PossibleNodeType.Router.equals(details.getCeNeType())) {
						ce = getRouter(versionId, details.getCeId());
//						log.info("One CE found of ROUTER type : " + ce.getNeType());
					}
				}
			}
		}

		if (ce != null) {
			result = new CustomNeDetails();
			result.setId(ce.getID_NPT());
			result.setName(ce.getNptName());
			result.setObjectId(ce.getObjectId());
			result.setType(ce.getNeType());
		} else
			log.info("No CE found for this request.");

		return result;
	}

	public Map<String, Map<String, InvNode>> getNptObjectsMapByNodeType(String versionId) {
		Map<String, Map<String, InvNode>> objectIdMap = new HashMap<String, Map<String, InvNode>>();
		Collection<InvNode> telNodes = getAllNetworkElement(versionId).values();
		for (InvNode oNode : telNodes) {
			if (oNode.getNodeType() != null) {
				Map<String, InvNode> oMap = objectIdMap.get(oNode.getNodeType().toString());
				if (oMap == null) {
					oMap = new HashMap<String, InvNode>();
					objectIdMap.put(oNode.getNodeType().toString(), oMap);
				}
				oMap.put(oNode.getObjectId(), oNode);
				if (oNode.getExternalCode() != null)
					oMap.put(oNode.getExternalCode(), oNode);
			}
		}

//		Map<String, InvNode> cloudsMap = versionService.getClouds(versionId).stream()
//				.collect(Collectors.toMap((Cloud o) -> o.getObjectId(), Function.identity(), (key1, key2) -> key2));
//		objectIdMap.put(PossibleNodeType.Cloud.toString(), cloudsMap);

		return objectIdMap;
	}

	public InvNode findByVersionIdAndObjectIdOrName(String versionId, String nodeId) {
		List<NetworkElementService<? extends InvNode, String, ? extends NetworkElementRepository<? extends InvNode, String>>> services = Arrays
				.asList(UcmdbServiceProvider.getInstance().getInvBtsService(),
						UcmdbServiceProvider.getInstance().getInvRouterService(),
						UcmdbServiceProvider.getInstance().getInvIduService(),
						UcmdbServiceProvider.getInstance().getInvAdmService(),
						UcmdbServiceProvider.getInstance().getInvWdmService(),
						UcmdbServiceProvider.getInstance().getInvEthernetSwitchService(),
						UcmdbServiceProvider.getInstance().getInvMgwService(),
						UcmdbServiceProvider.getInstance().getInvMmeService(),
						UcmdbServiceProvider.getInstance().getInvNodeBService(),
						UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService(),
						UcmdbServiceProvider.getInstance().getInvOpticalSplitterService(),
						UcmdbServiceProvider.getInstance().getInvOntService(),
						UcmdbServiceProvider.getInstance().getInvXDSLBoxService(),
						UcmdbServiceProvider.getInstance().getInvXdslSplitterService(),
						UcmdbServiceProvider.getInstance().getInvGgsnService(),
						UcmdbServiceProvider.getInstance().getInvCoreElementService(),
						UcmdbServiceProvider.getInstance().getInvMssService(),
						UcmdbServiceProvider.getInstance().getInvRncService(),
						UcmdbServiceProvider.getInstance().getInvSgsnService(),
						UcmdbServiceProvider.getInstance().getInvSgwService(),
						UcmdbServiceProvider.getInstance().getInvSRanControllerService());

		for (NetworkElementService<? extends InvNode, String, ? extends NetworkElementRepository<? extends InvNode, String>> service : services) {
			InvNode node = service.findByNameAndVersionId(nodeId, versionId);
			InvNode node_ = service.findByObjectIdAndVersionId(nodeId, versionId);

			if (node != null)
				return node;
			else if (node_ != null)
				return node_;
		}
		return null;
	}

	public boolean compare(Object object1, Object object2) {

		if (object1 == null && object2 == null)
			return true;

		else if (object1 == null && object2 != null)
			return false;

		else if (object2 == null && object1 != null)
			return false;

		else {
			if (object1.equals(object2))
				return true;
			else
				return false;
		}
	}

	public void checkUpdateTransmossionLinkTypeConstraint(TransmissionLinkType currentInstance,
			TransmissionLinkType modifiedInstance) throws UcmdbException {
		if (!compare(currentInstance.getTransmissionMode(), modifiedInstance.getTransmissionMode())
				|| !compare(currentInstance.getMediumType(), modifiedInstance.getMediumType())
				|| !compare(currentInstance.getTransmissionTechnology(), modifiedInstance.getTransmissionTechnology()))
			for (Version versionBean : findAnyMatching()) {
				Collection<TransmissionLink> trlinks = UcmdbServiceProvider.getInstance().getTransmissionLinkService()
						.findAnyMatching(QTransmissionLink.transmissionLink.isNotNull()
								.and(QTransmissionLink.transmissionLink.type.isNotNull()
										.and(QTransmissionLink.transmissionLink.type.eq(currentInstance.getID_NPT()))));
				if (trlinks.size() != 0)
					throw new UcmdbException(
							UcmdbI18nManager.getTextParam("exception.modify.trlink.havingInstance", trlinks.size()));
			}
	}

	public TransmissionLinkType getTrLinkTypeById(String typeId) {
		TransmissionLinkType aTrLinkType = UcmdbServiceProvider.getInstance().getNonLeasedLineLinkService()
				.loadById(typeId);

		if (aTrLinkType == null) {
			aTrLinkType = UcmdbServiceProvider.getInstance().getLeasedLineOfferedCapacityService().loadById(typeId);
			if (aTrLinkType == null)
				aTrLinkType = UcmdbServiceProvider.getInstance().getInternalLinkTypeService().loadById(typeId);
		}

		return aTrLinkType;
	}

	public boolean modifyTrLinkTypeName(TransmissionLinkType trLinkTypeBean, String oldName) throws UcmdbException {
		boolean shouldUpdateNetworkTree = false;

		for (Version versionBean : findAnyMatching()) {
			String versionId = versionBean.getID_NPT();

			for (TransmissionLink trLinkBean : (Collection<TransmissionLink>) UcmdbServiceProvider.getInstance()
					.getTransmissionLinkService().findAnyMatching())
				if (trLinkBean.getType() != null)
					if (trLinkBean.getType().equals(trLinkTypeBean.getID_NPT())) {
						// name
						trLinkBean.setType(trLinkTypeBean.getId());
						shouldUpdateNetworkTree = true;
						String trLinkName = trLinkBean.getNptName().replace(oldName, trLinkTypeBean.getName());

						if (trLinkName != null && trLinkName.length() > 400)
							throw new UcmdbException(
									UcmdbI18nManager.getText("exception.transmissionLink.name.less400.characters"));

						trLinkBean.setName(trLinkName);
						trLinkBean.setExternalCode(
								trLinkBean.getExternalCode().replace(oldName, trLinkTypeBean.getName()));
					}
		}

		return shouldUpdateNetworkTree;
	}
	public Map<Integer, Map<IsisInterfaceConfiguration, NepObject>> getIsisInterfaceByProcess(String versionId,
			String nodeId, Collection<Integer> processs) {
		Map<String, NepObject> interfaces = new HashMap<>();
		for (LogicalInterface o : getLogicalInterfacesByNodeId(versionId, nodeId))
		{
			interfaces.put(o.getId(), o);
			if(o.getSubInterfaces() != null)
				o.getSubInterfaces().forEach(s -> interfaces.put(s.getId(), s));
		}
		
		TelecomNodeBean<?> oNode = getTelecomNode(versionId, nodeId);
		InvNetworkElement networkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService()
				.findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.id.eq(nodeId)))
				.stream().findFirst().orElse(null);
		List<NodeInterfaceBean> nodeInterfaceBeans = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
				.getNodeInterfacesList(networkElement);
		for (NodeInterfaceBean o : nodeInterfaceBeans)
		{
			interfaces.put(o.getId(), o.getNptView());
			if(o.getSubInterfaces() != null)
				o.getSubInterfaces().forEach(s -> interfaces.put(s.getId(), s));
		}
		
		List<IsisInterfaceConfiguration> isisInterfaceConfigurations = UcmdbServiceProvider.getInstance()
				.getIsisInterfaceConfigurationService().findByInterfaceId(versionId, interfaces.keySet());
		
		Map<Integer, Map<IsisInterfaceConfiguration, NepObject>> results =
			    isisInterfaceConfigurations.stream()
			        .filter(o -> interfaces.containsKey(o.getNepInterfaceId()))
			        .collect(Collectors.groupingBy(
			            IsisInterfaceConfiguration::getProcessId,
			            Collectors.toMap(Function.identity(),
			                             o -> interfaces.get(o.getNepInterfaceId()))
			        ));
		
		
		
		if(processs != null && !processs.isEmpty())
		{
			Set<Integer> processSet = new HashSet<>(processs);
			Set<Integer> processToRemove = new HashSet<>();
			
			for(Integer process : results.keySet())
			{
				if(!processSet.contains(process))
					processToRemove.add(process);
			}
			
			for(Integer process :processToRemove)
				results.remove(process);
		}
		
		return results;
	}
	//start nonrouted site logic
	
     public Page<NonRoutedSiteDto> findNonRoutedSites(
            String versionId,
            Pageable pageable,
            Predicate... filters) {

        List<NonRoutedSiteDto> all = compute(versionId);

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), all.size());

        if (start > end) {
            return Page.empty(pageable);
        }

        return new PageImpl<>(
                all.subList(start, end),
                pageable,
                all.size()
        );
    }

     
    public long countNonRoutedSites(String versionId, Predicate... filters) {
        return compute(versionId).size();
    }

    // =================== CORE LOGIC ===================

    private List<NonRoutedSiteDto> compute(String versionId) {

        Set<String> routedSites = loadRoutedSites(versionId);
        Map<String, Set<String>> adjacentSites = loadAdjacentSites(versionId);
        Map<String, Set<String>> dependentSites =
                UcmdbServiceProvider.getInstance().getRouteDependencyCalculator().calculate(versionId);

        List<NonRoutedSiteDto> result = new ArrayList<>();

        for (Site site : UcmdbServiceProvider.getInstance().getSiteService().findAnyMatching(QSite.site.versionId.eq(versionId))) {

            if (routedSites.contains(site.getName())) continue;

            NonRoutedSiteDto dto = new NonRoutedSiteDto();
            dto.setSiteName(site.getName());

            Set<String> adj = adjacentSites.get(site.getName());
            dto.setAdjSites(adj == null ? 0 : adj.size());

            int adjRouted = 0;
            if (adj != null) {
                for (String s : adj) {
                    if (routedSites.contains(s)) adjRouted++;
                }
            }
            dto.setAdjRoutedSites(adjRouted);

            Set<String> deps = dependentSites.get(site.getName());
            dto.setDependentSites(deps == null ? 0 : deps.size());

            // TODO replace with InvNetworkElement logic
            dto.setMisc(0);
            dto.setRan(0);
            dto.setRanController(0);
            dto.setCore(0);

            result.add(dto);
        }

        return result;
    }

    private Set<String> loadRoutedSites(String versionId) {
        Set<String> routed = new HashSet<>();

     List<String> btss = UcmdbServiceProvider.getInstance().getBtsService().findAnyMatching(QBts.bts.versionId.eq(versionId)).stream().map(Bts::getId).collect(Collectors.toList());
     UcmdbServiceProvider.getInstance().getBtsPieceService().findAnyMatching(QBtsPiece.btsPiece.bts.in(btss)).stream()
                .filter(BtsPiece::hasRoute)
                .forEach(b -> {
                	Site site= UcmdbServiceProvider.getInstance().getSiteService().loadById(b.getSite()); 
                	routed.add(site.getName());
                });

     UcmdbServiceProvider.getInstance().getCircuitService()
     .findAnyMatching(QCircuit.circuit.versionId.eq(versionId).and(QCircuit.circuit.protectedId.isNull()))
     
                .stream()
                .filter(Circuit::hasRoute)
                .forEach(c ->{
                	Site site= UcmdbServiceProvider.getInstance().getSiteService().loadById(c.getSite()); 
                	routed.add(site.getName());
                });

        return routed;
    }

    private Map<String, Set<String>> loadAdjacentSites(String versionId) {
        Map<String, Set<String>> map = new HashMap<>();
// remove cloud node 
        for (TransmissionLink link : UcmdbServiceProvider.getInstance().getTransmissionLinkService().findAll()) {
        	Site siteFrom= UcmdbServiceProvider.getInstance().getSiteService().loadById(link.getSite1Id()); 
        	Site siteTo= UcmdbServiceProvider.getInstance().getSiteService().loadById(link.getSite2Id()); 
            map.computeIfAbsent(siteFrom.getName(), k -> new HashSet<>())
                    .add(siteTo.getName());

            map.computeIfAbsent(siteTo.getName(), k -> new HashSet<>())
                    .add(siteFrom.getName());
        }

        return map;
    }

	 //end non routed site logic
    
    public void testPhysicalConfiguration(String objectId, String nodeType, String cabinet, String shelf, String slot, String indexOnSlot, String boardType, String interfaceType, String indexOnBoard,
	        String state, String transceiverDescription) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		boolean added = true;
		
		if(objectId.contains("<!--0-->"))
		{
			objectId = objectId.substring(0, objectId.indexOf("<!--0-->"));
			added = false;
		}
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.missingData", nodeType, objectId);
		
		if(!added)
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.nodeNotFound", objectId);
			cat = Category.MISSING_NODE;
			added = false;
		}
		
		if(cabinet.isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.physicalConfiguration.cabinetShouldBeFilled");
			cat = Category.SHOULD_BE_FILLED;
			added = false;
		}
		else
		{
			try
			{
				int cabinetIndex = Integer.parseInt(cabinet);
				if(cabinetIndex < 0)
				{
					message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.cabinetGreaterThenZero", slot);
					cat = Category.SHOULD_BE_GREATER_THAN;
					added = false;
				}
			}
			catch(Exception ex)
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.cabinetShouldBeNumber", slot);
				cat = Category.MUST_BE_NB;
				added = false;
			}
		}
		
		if(shelf.isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.physicalConfiguration.shelfShouldBeFilled");
			cat = Category.SHOULD_BE_FILLED;
			added = false;
		}
		else
		{
			try
			{
				int shlefIndex = Integer.parseInt(shelf);
				if(shlefIndex < 0)
				{
					message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.shelfGreaterThenZero", slot);
					cat = Category.SHOULD_BE_GREATER_THAN;
					added = false;
				}
			}
			catch(Exception ex)
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.shelfShouldBeNumber", slot);
				cat = Category.MUST_BE_NB;
				added = false;
			}
		}
		
		if(slot.isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.physicalConfiguration.slotShouldBeFilled");
			cat = Category.SHOULD_BE_FILLED;
			added = false;
		}
		else
		{
			try
			{
				int slotIndex = Integer.parseInt(slot);
				if(slotIndex < 0)
				{
					message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.slotGreaterThenZero", slot);
					cat = Category.SHOULD_BE_GREATER_THAN;
					added = false;
				}
			}
			catch(Exception ex)
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.slotShouldBeNumber", slot);
				cat = Category.MUST_BE_NB;
				added = false;
			}
		}
		
		if(indexOnSlot.isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.physicalConfiguration.indexOnSlot");
			cat = Category.SHOULD_BE_FILLED;
			added = false;
		}
		else
		{
			try
			{
				int boardIndex = Integer.parseInt(indexOnSlot);
				boolean negativeValues = false;// boardIndex < 0;
				if(nodeType.equals(PossibleNodeType.EthernetSwitch.toString()) && boardIndex == -1)
					negativeValues = false;
				if(negativeValues)
				{
					message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.indexOnSlotGreaterThenZero", indexOnSlot);
					cat = Category.SHOULD_BE_GREATER_THAN;
					added = false;
				}
			}
			catch(Exception ex)
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.indexOnSlotShouldBeNumber", indexOnSlot);
				cat = Category.MUST_BE_NB;
				added = false;
			}
		}
		
		BoardType boardDictionnary = getBoardDictionnaryByCode(boardType);
		if(boardDictionnary == null)
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.invalidBoardDictionnary", boardType);
			cat = Category.INVALID_BOARD;
			added = false;
		}
		else if(boardDictionnary.getBoardTypeCode() == null)
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.invalidBoardDictionnary", boardType);
			cat = Category.INVALID_BOARD;
			added = false;
		}
		
		if(!indexOnBoard.isEmpty() || !state.isEmpty())
		{
			/*
			 * if(interfaceType.isEmpty()) { message += I18nManager.getTextParam("exception.physicalConfiguration.invalidInterfaceTypeShouldBeFiled"); added = false; }
			 */
			if(indexOnBoard.isEmpty())
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.indexOnBoardShouldBeFiled");
				cat = Category.SHOULD_BE_FILLED;
				added = false;
			}
			if(state.isEmpty())
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.stateShouldBeFiled");
				cat = Category.SHOULD_BE_FILLED;
			}
		}
		
		if(!interfaceType.isEmpty())
		{
			if(NodeInterfaceType.valueOfNodeInterface(interfaceType) == null)
			{
				message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.invalidInterfaceType", interfaceType);
				cat = Category.INVALID_INTERFACE_TYPE;
				added = false;
			}
		}
		
		try
		{
			if(!indexOnBoard.isEmpty())
			{
				int interfaceIndex = Integer.parseInt(indexOnBoard);
				if(interfaceIndex < 0)
				{
					message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.indexOnBoardGreaterThenZero", indexOnBoard);
					cat = Category.SHOULD_BE_GREATER_THAN;
					added = false;
				}
			}
		}
		catch(Exception ex)
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.indexOnBoardShouldBeNumber", indexOnBoard);
			cat = Category.MUST_BE_NB;
			added = false;
		}
		
		
		
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
	}
    
    public BoardType getBoardDictionnaryByCode(String boardTypeCode) {
		if(boardTypeCode == null)
			return null;
		List<BoardType> boardTypes = UcmdbServiceProvider.getInstance()
				.getBoardTypeService().findAll();
		for (BoardType board : boardTypes)
		{
			if(board.getBoardTypeCode().equalsIgnoreCase(boardTypeCode))
				return board;
		}
		return null;
	}

	public boolean updateMultiplexingNodeRatio(MultiplexingNode<?> clientNode, TrafficManagerDto result,
			String versionId) throws UcmdbException {
		log.debug("Calling Service 'setMuxRatio'");
		boolean shouldRedimension = false;
		MultiplexingRatioVw node = UcmdbServiceProvider.getInstance().getMultiplexingRatioVwService().loadById(clientNode.getID_NPT());
		if (node == null )
			throw new UcmdbException("Mux node not found!");
		MultiplexingNode<?> currentNode = (MultiplexingNode<?>) clientNode;
		if (clientNode.getAf11MuxRatio() != currentNode.getAf11MuxRatio())
			shouldRedimension = true;
		if (clientNode.getAf12MuxRatio() != currentNode.getAf12MuxRatio())
			shouldRedimension = true;
		if (clientNode.getBeMuxRatio() != currentNode.getBeMuxRatio())
			shouldRedimension = true;
		if (clientNode.getMultiplexingRatio() != currentNode.getMultiplexingRatio())
			shouldRedimension = true;
		if (clientNode.getMultiplexingMode() != currentNode.getMultiplexingMode())
			shouldRedimension = true;
		if (clientNode.getMuxParam1() != currentNode.getMuxParam1())
			shouldRedimension = true;
		if (clientNode.getMuxParam2() != currentNode.getMuxParam2())
			shouldRedimension = true;
		if (clientNode.getApplyMux() != currentNode.getApplyMux())
			shouldRedimension = true;
		if (clientNode.getApplyMux())
			if (clientNode.getMultiplexingMode() == MultiplexingMode.RULE_BASED) {
				if (clientNode.getMuxParam1() + clientNode.getMuxParam2() != 1)
					throw new UcmdbException(
							"The sum 'MuxParam1 + MuxParam2' for node " + clientNode.getName() + " must be equal 1");
			}
		boolean updateRouting = false;
		if (!clientNode.getEthOverMlppp().equals(currentNode.getEthOverMlppp())) {
			shouldRedimension = true;
			updateRouting = true;
		}

		if (!currentNode.getEnablePW().equals(clientNode.getEnablePW())) {
			deleteAffectedTrafficByPWChange(versionId, Arrays.asList(currentNode));
		}
		currentNode.setEnablePW(clientNode.getEnablePW());

		currentNode.setEthOverMlppp(clientNode.getEthOverMlppp());

		currentNode.setAf11MuxRatio(clientNode.getAf11MuxRatio());
		currentNode.setAf12MuxRatio(clientNode.getAf12MuxRatio());
		currentNode.setBeMuxRatio(clientNode.getBeMuxRatio());
		currentNode.setMultiplexingRatio(clientNode.getMultiplexingRatio());
		currentNode.setMultiplexingMode(clientNode.getMultiplexingMode());
		currentNode.setApplyMux(clientNode.getApplyMux());
		currentNode.setMuxParam1(clientNode.getMuxParam1());
		currentNode.setMuxParam2(clientNode.getMuxParam2());
		/*VersionUpdateManager.getInstance().addNode(versionId, (DimNode) currentNode.getNptView());
		if (shouldRedimension) {
			Iterator<? extends Node> routeriter = currentNode.getPieces().iterator();
			while (routeriter.hasNext()) {
				Node piece = routeriter.next();
				VersionUpdateManager.getInstance().addNode(versionId, piece);

			}
			if (updateRouting) {
				RoutingNetwork routingNetwork = trafficManager.getNetworkGraphManager().getRoutingNetwork(versionId);
				NetworkRoutingManager networkRoutingManager = new NetworkRoutingManager(routingNetwork);
				result.getTrafficRows()
						.addAll(networkRoutingManager.updateAfterEthOverMlpppModified(clientNode.getID_NPT()));
			}
		}*/
		if (currentNode instanceof Router)
			UcmdbServiceProvider.getInstance().getRouterService().save((Router) currentNode);
		else if (currentNode instanceof EthernetSwitch)
			UcmdbServiceProvider.getInstance().getEthernetSwitchService().save((EthernetSwitch) currentNode);
		else if (currentNode instanceof AtmSwitch)
			UcmdbServiceProvider.getInstance().getAtmSwitchService().save((AtmSwitch) currentNode);
		else if (currentNode instanceof Idu)
			UcmdbServiceProvider.getInstance().getIduService().save((Idu) currentNode);
		else if (currentNode instanceof Adm)
			UcmdbServiceProvider.getInstance().getAdmService().save((Adm) currentNode);
		return shouldRedimension;
	}

	public ProcessingBoardMappingSet getProcessingBoardMappingSet(NodeType nodeType) {
		ProcessingBoardMappingSet procBoardMappingSet = new ProcessingBoardMappingSet(nodeType.getModel(),new HashSet<ProcessingBoardMapping>());
		if (nodeType.getModel() != null) {
			Iterable<ProcessingBoardMapping> iter = UcmdbServiceProvider.getInstance()
					.getProcessingBoardMappingService().findByModelName(nodeType.getModel());
			if (iter != null && iter.iterator().hasNext()) {
				procBoardMappingSet = new ProcessingBoardMappingSet(nodeType.getModel(), new HashSet<ProcessingBoardMapping>());
				procBoardMappingSet.addAll(IterableUtil.toList(iter));
			}
		}
		return procBoardMappingSet;
	}
	@Override
	@Transactional
	public void delete(Version version) {
		deleteVersion_(version.getId());
		super.delete(version);
	}
	
	@Override
	@Transactional
	public Version save(Version entity) {
		try {
			if(entity.getId() == null)
				entity.setId(UUID.randomUUID().toString().replace("-", "").toLowerCase());
			
			if(entity.getNetwork() == null) {
				NpsNetwork network = UcmdbServiceProvider.getInstance().getNpsNetworkService().findAny();
				entity.setNetwork(network != null ? network.getId() : null);
			}
			
			if(entity.getVersionType() == null)
				entity.setVersionType(VersionType.VALID);
			super.save(entity);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return entity;
	}
  	public Version emptyVersion(String versionId) throws UcmdbException {
		getLogger().info("START emptyVersion: "+versionId);
		
		try
		{
			SecurityContext securityContext = SecurityContextHolder.getContext();
			String username = securityContext == null?"":securityContext.getAuthentication() == null?"":securityContext.getAuthentication().getPrincipal() == null?"":securityContext.getAuthentication().getPrincipal().toString();

			emptyVersion_(versionId);
			
			Version oldVersionBean = loadById(versionId);
			VersionBackupConfiguration backupConfiguration = UcmdbServiceProvider.getInstance()
					.getVersionBackupConfigurationService().loadById(oldVersionBean.getID_NPT());
			
			deleteById(versionId);
//			networkGraphManager.removeVersion(oldVersionBean.getIdVersion());
			
			Version versionBean = oldVersionBean;
			
			oldVersionBean = null;
			
			getLogger().debug("Adding the copied version to maps and services...");
			loadById(versionBean.getId());
			
			getLogger().debug("Initializing the copied version...");
			
			return versionBean;
		}
		catch(Exception e) {
			getLogger().error("Error while emptying version", e);
			if(e instanceof UcmdbException)
				throw (UcmdbException) e;
			throw new UcmdbException(UcmdbI18nManager.getText("exception.during.empty.version.action"));
		}
		finally {
			getLogger().info("END emptyVersion: "+versionId);
		}
	}
	
    public void emptyVersion_(@PathVariable String versionId) {
		getRepository().emptyVersion(versionId);
    }
	
    public void deleteVersion_(@PathVariable String versionId) {
		getRepository().deleteVersion(versionId);
    }
	
	public void deleteDecomissionedAssetHistory(String versionId) throws UcmdbException {
//		HashMap<String, Object> newParams = new HashMap<String, Object>();
//		String hql = " from AssetChangeLog where elementid in (select elementid from HistoryReference where isDecomissioned =1 ) and versionid =:versionId";
//		newParams.put("versionId", versionId);
		//List<AssetChangeLog> records = UcmdbServiceProvider.getInstance().getAssetChangeLogService().
				//findByIsDecomissionedAndVersionId(1, versionId);
		
		//if(records != null && records.size() > 0)
			//for (AssetChangeLog changeLog : records)
			//	UcmdbServiceProvider.getInstance().getAssetChangeLogService().delete(changeLog);
			
//		fetchHistoryReferenceCache().getPerVersion(versionId).removeDecommissioned();
			
//		hql = " delete from HistoryReference where isDecomissioned=1  and versionid =:versionId";
//		newParams.put("versionId", versionId);
//		dao.executeUpdateQuery(hql, newParams);
		UcmdbServiceProvider.getInstance().getHistoryReferenceService().deleteByVersionIdAndIsDecomissioned(versionId, 1);
	}
	// return the transmission link type that could be connected to the interfaceType
	
		public TransmissionLinkType getTrLinkType(String trLinkId, InvNetworkElement node1Bean, InvNetworkElement node2Bean,
				NodeInterfaceBean nodeInterface1, NodeInterfaceBean nodeInterface2, NodeInterfaceType firstTypeStr,
				NodeInterfaceType secondTypeStr, String versionId) throws UcmdbException{
				TransmissionLinkType linkType = null;
				if(firstTypeStr != null)
				{
					Boolean isInternal = false;
					if(node1Bean.getSiteId().equalsIgnoreCase(node2Bean.getSiteId()))
					{
						isInternal = true;
					}
					
					NodeInterfaceType lowestType = firstTypeStr.getLowestType(secondTypeStr);
					if(lowestType == null)
						log.error("could not detect interfaces capacities: " + firstTypeStr + " and "  + secondTypeStr);
					
					NodeInterfaceType prefType = firstTypeStr.getLowestType(secondTypeStr);
					
					if(lowestType != null)
						prefType = lowestType;
					
					if(UcmdbServiceProvider.getInstance().getNodeInterfaceService().
							isNodeInterfaceCompatibleWithWDM(nodeInterface1) && 
							UcmdbServiceProvider.getInstance().getNodeInterfaceService().isNodeInterfaceCompatibleWithWDM(nodeInterface2))
						prefType = NodeInterfaceType.WDM;
					
					TrLinkPreferences linkPreference = UcmdbServiceProvider.getInstance().getTrLinkPreferencesService()
							.findAnyMatching(QTrLinkPreferences.trLinkPreferences.preferredLinkType.equalsIgnoreCase(prefType.toString())).stream()
							.findFirst().orElse(null);
					if(linkPreference != null)
					{
						if(isInternal)
						{
							if(linkPreference.getPreferredInternalLinkType() != null)
								return getTrLinkTypeById(linkPreference.getPreferredInternalLinkType());
							
						}
						else
						{
							if(linkPreference.getPreferredLinkType() != null)
								return getTrLinkTypeById(linkPreference.getPreferredLinkType());
						}
					}
					
					if(lowestType == null)
					{
						throw new UcmdbException("find transmission link type with Transmission Mode: " + lowestType + " for transmission link: " + trLinkId);
					}
					String type = lowestType == null ? null : lowestType.toString();
					NodeInterfaceBean lowestNodeInterface = nodeInterface2;
					if(lowestType.equals(getInterfaceType(nodeInterface1)))
					{
						lowestNodeInterface = nodeInterface1;
					}
					if(firstTypeStr.equals("TENGTH")){
								@SuppressWarnings("unused")
		                        int i = 2;
								i++;
										}
					if(!NodeInterfaceType.IF.equals(lowestType))
					{
						Collection<? extends TransmissionLinkType> internalLinkTypes = getPossibleLinkTypes(lowestNodeInterface, isInternal, !isInternal, versionId);
						if(internalLinkTypes.size() > 0)
						{
							for (TransmissionLinkType transmissionLinkTypeBean : internalLinkTypes)
							{
								// if(isInternal || transmissionLinkTypeBean.getName().toUpperCase().contains(node1Bean.getManufacturer().toString().toUpperCase()))
								{
									if(linkType == null && transmissionLinkTypeBean.getTransmissionMode() != null
									        && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()) != null
									        && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()).equals(lowestType))
									{
										linkType = transmissionLinkTypeBean;
										type = linkType.getName();
									}
									
									if(linkType == null && transmissionLinkTypeBean.getTransmissionMode() != null
									        && transmissionLinkTypeBean.getTransmissionMode().equals(TransmissionMode.ETHERNET)
									        && lowestType.isXDSL())
									{
										linkType = transmissionLinkTypeBean;
										type = linkType.getName();
									}
									if(linkType == null && transmissionLinkTypeBean.getTransmissionMode() != null
									        && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()) != null
									        && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()).isEthernet() && lowestType.isEthernet()
									        && lowestType.getCapacity() != null && transmissionLinkTypeBean.getCapacity() != null
									        && transmissionLinkTypeBean.getCapacity().equals(Float.valueOf(lowestType.getCapacity().toString())))
									{
										if(transmissionLinkTypeBean.getLinkType().equals(LinkType.FiberOptic))
										{
											linkType = transmissionLinkTypeBean;
											type = linkType.getName();
										}
										else
										{
											linkType = transmissionLinkTypeBean;
											type = linkType.getName();
										}
									}
									if(transmissionLinkTypeBean.getTransmissionMode() != null && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()) != null
									        && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()).equals(lowestType)
									        && transmissionLinkTypeBean.getLinkType().equals(LinkType.FiberOptic))
									{
										linkType = transmissionLinkTypeBean;
										type = linkType.getName();
										break;
									}
									
									if(transmissionLinkTypeBean.getTransmissionMode() != null && NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString()) != null
									        && transmissionLinkTypeBean.getTransmissionMode().equals(TransmissionMode.GPON)
									        && NodeInterfaceType.validateODfPort(lowestNodeInterface.getInterfaceType(), lowestNodeInterface.getTechnologies())
									        && transmissionLinkTypeBean.getLinkType().equals(LinkType.FiberOptic))
									{
										linkType = transmissionLinkTypeBean;
										type = linkType.getName();
										break;
									}
									
									if(transmissionLinkTypeBean.getLinkType().equals(LinkType.FiberOptic) && transmissionLinkTypeBean.isDWDMLink() && UcmdbServiceProvider.getInstance().getNodeInterfaceService().isNodeInterfaceCompatibleWithWDM(nodeInterface1)
									        && UcmdbServiceProvider.getInstance().getNodeInterfaceService()
									        .isNodeInterfaceCompatibleWithWDM(nodeInterface2))
									{
										linkType = transmissionLinkTypeBean;
										type = linkType.getName();
										break;
									}
									
									NodeInterfaceType linkInterfaceType = NodeInterfaceType.valueOfNodeInterface(transmissionLinkTypeBean.getTransmissionMode().toString());
									if(lowestType == NodeInterfaceType.RPR && validateInterfaceWithType(linkInterfaceType, lowestType) && transmissionLinkTypeBean.getLinkType().equals(LinkType.FiberOptic))
									{
										linkType = transmissionLinkTypeBean;
										type = linkType.getName();
										break;
									}
								}
							}
							if(linkType == null && !type.equals("TENGETH"))
							{
								if(isInternal)
								{
									type = null;
									throw new UcmdbException("Cannot find transmission link type with Transmission Mode: " + lowestType + " for transmission link: " + trLinkId);
								}
								else
								{
									type = null;
									throw new UcmdbException("Cannot find transmission link type with Transmission Mode: " + lowestType + " and Manufacturer: " + node1Bean.getManufacturer().toString()
									        + " for transmission link: " + trLinkId + "\n");
								}
							}
							
							if(type.equals("TENGTH"))
							{
								return linkType = getTrType(LinkType.Electrical.toString());
							}
						}
						else
						{
							type = null;
							BoardType boardType1 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeInterface1.getBoardBean().getBoardTypeCode());
							BoardType boardType2 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeCode(nodeInterface2.getBoardBean().getBoardTypeCode());
							
							throw new UcmdbException("Cannot add transmission link between the following interface type: " + boardType1.getLogicalRole() + " "
							        + firstTypeStr + " and " + boardType2.getLogicalRole() + " " + secondTypeStr + " for transmission link: " + trLinkId);
						}
					}
					if(type == null || type.isEmpty())
					{
						throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.linkException.typeNotDefinedForLink", trLinkId));
					}
				}
				return linkType;
			}
			


	/**
	 * @param nodeInterface
	 * @return
	 */
	private NodeInterfaceType getInterfaceType(NodeInterfaceBean nodeInterface) {
	    
		NodeInterfaceType interfaceType = nodeInterface.getInterfaceType();
		if(interfaceType != null)
			return interfaceType;
		
		return NodeInterfaceType.UNKNOWN;
	}
	public Collection<? extends TransmissionLinkType> getPossibleLinkTypes(NodeInterfaceBean nodeInterface, boolean isInternalLink, boolean isNonLeasedLine, String versionId) {
		NodeInterfaceType interfaceType = null;
		if(getInterfaceType(nodeInterface) != null)
			interfaceType = getInterfaceType(nodeInterface);
		
		if(isInternalLink)
		{
			Map<String, InternalLinkType> internalLinkMap = new TreeMap<String, InternalLinkType>();
			if(interfaceType != null)
			{
				Collection<InternalLinkType> internalLinks = UcmdbServiceProvider.getInstance().getInternalLinkTypeService().findAll();
				for (InternalLinkType linkType : internalLinks)
				{
					NodeInterfaceType linkTransmissionMode = null;
					if(linkType.isDWDMLink())
						linkTransmissionMode = NodeInterfaceType.WDM;
					if(linkType.isXDSLLink())
						linkTransmissionMode = NodeInterfaceType.xDSL;
					else if(linkType.getTransmissionMode() != null)
						linkTransmissionMode = NodeInterfaceType.valueOfNodeInterface(linkType.getTransmissionMode().toString());
					if(linkTransmissionMode == null)
						continue;
					if(linkTransmissionMode.isCompatible(interfaceType, UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible()))
					{
						boolean add = false;
						if(UcmdbServiceProvider.getInstance().getNodeInterfaceService().isNodeInterfaceCompatibleWithWDM(nodeInterface))
						{
							add = true;
						}
						if(validateInterfaceWithType(linkTransmissionMode, interfaceType))
						{
							add = true;
						}
						if((UcmdbServiceProvider.getInstance().getTransmissionLinkService().isOlpMain(nodeInterface.getBoardId(),nodeInterface.getInterfaceType().toString()) || UcmdbServiceProvider.getInstance().getTransmissionLinkService().isOlpProtection(nodeInterface.getBoardId(),nodeInterface.getInterfaceType().toString())) && linkTransmissionMode.getPortType() == PortType.Client)
							add = true;
						if(add)
							internalLinkMap.put(linkType.getName(), linkType);
					}
				}
			}
			return new ArrayList<InternalLinkType>(internalLinkMap.values());
		}
		if(isNonLeasedLine)
		{
			Map<String, NonLeasedLineLink> nonLsdLinkMap = new TreeMap<String, NonLeasedLineLink>();
			Collection<NonLeasedLineLink> nonLsdLineLinks = UcmdbServiceProvider.getInstance().getNonLeasedLineLinkService().findAll();
			for (NonLeasedLineLink linkType : nonLsdLineLinks)
			{
				if(isCompatibleLink(linkType, nodeInterface))
				{
					nonLsdLinkMap.put(linkType.getName(), linkType);
				}
				
				if(UcmdbServiceProvider.getInstance().getNodeInterfaceService().isNodeInterfaceCompatibleWithWDM(nodeInterface) && linkType.isDWDMLink())
				{
					nonLsdLinkMap.put(linkType.getName(), linkType);
				}
			}
			
			if(!nonLsdLinkMap.isEmpty())
				return new ArrayList<NonLeasedLineLink>(nonLsdLinkMap.values());
		}
		// Case Leased Line
		Map<String, LeasedLineOfferedCapacity> lsdLineLinkMap = new TreeMap<String, LeasedLineOfferedCapacity>();
		Collection<LeasedLineOfferedCapacity> lsdLineLinks = UcmdbServiceProvider.getInstance().getLeasedLineOfferedCapacityService().findAll();
		for (LeasedLineOfferedCapacity linkType : lsdLineLinks)
		{
			if(isCompatibleLink(linkType, nodeInterface))
			{
				lsdLineLinkMap.put(linkType.getName(), linkType);
			}
		}
		return new ArrayList<LeasedLineOfferedCapacity>(lsdLineLinkMap.values());
	}
	private boolean isCompatibleLink(TransmissionLinkType linkType, NodeInterfaceBean nodeInterface) {
		NodeInterfaceType interfaceType = null;
		if(getInterfaceType(nodeInterface) != null)
			interfaceType = getInterfaceType(nodeInterface);
		LinkType type = linkType.getLinkType();
		NodeInterfaceType linkTransmissionMode = NodeInterfaceType.UNKNOWN;
		if(linkType.isDWDMLink())
			linkTransmissionMode = NodeInterfaceType.WDM;
		if(linkType.isXDSLLink())
			linkTransmissionMode = NodeInterfaceType.xDSL;
		else if(linkType.getTransmissionMode() != null)
			linkTransmissionMode = NodeInterfaceType.valueOfNodeInterface(linkType.getTransmissionMode().toString());
		
		if(type == LinkType.MW)
		{
			if(linkType.getLinkTypeModel() != null && linkType.getLinkTypeModel().equals(TrLinkTypes.Alu9500MPRFamily))
			{
				if(TrLinkIduBoardTypes.MSS1c.equals(nodeInterface.getBoardBean().getBoardType()))
				{
					if(linkType.getOduConnectionType() == OduConnectionType.ELECTRICAL)
					{
						if(interfaceType == NodeInterfaceType.GETH)
						{
							return true;
						}
					}
					if(linkType.getOduConnectionType() == OduConnectionType.OPTICAL)
					{
						if(interfaceType == NodeInterfaceType.GETH)
						{
							return true;
						}
					}
				}
				else if(TrLinkIduBoardTypes.IDU_9500_CORE_BOARD.equals(nodeInterface.getBoardBean().getBoardType())
				        || TrLinkIduBoardTypes.MPT_ACCESS_CARD.equals(nodeInterface.getBoardBean().getBoardType())
				        || TrLinkIduBoardTypes.MPT_ACCESS_CARD_SPARE.equals(nodeInterface.getBoardBean().getBoardType()))
				{
					if(linkType.getOduConnectionType() == OduConnectionType.ELECTRICAL)
					{
						if(interfaceType == NodeInterfaceType.GETH)
						{
							return true;
						}
					}
					if(linkType.getOduConnectionType() == OduConnectionType.OPTICAL)
					{
						if(interfaceType == NodeInterfaceType.GETH)
						{
							return true;
						}
						
					}
					
				}
				else
				{
					if(interfaceType.isModem())
					{
						return true;
					}
					
				}
			}
			else
			{
				// Check if link type is microwave
				if(interfaceType.isModem())
				{
					return true;
				}
				
			}
		}
		
		else if(type == LinkType.FiberOptic)
		{
			if(interfaceType.isOptical())
			{
				boolean valid = false;
				if(validateInterfaceWithType(linkTransmissionMode, interfaceType))
				{
					valid = true;
				}
				if(valid)
				{
					return true;
				}
			}
			
		}
		else if(type == LinkType.Electrical)
		{
			if(linkTransmissionMode.isElectrical())
			{
				if(validateInterfaceWithType(linkTransmissionMode, interfaceType))
					return true;
			}
		}
		return false;
	}
	public boolean validateInterfaceWithType(NodeInterfaceType interfaceType, NodeInterfaceType nodeInterfaceBType) {
		
		if(interfaceType == NodeInterfaceType.ETH)
		{
			if(nodeInterfaceBType == NodeInterfaceType.ETH || nodeInterfaceBType == NodeInterfaceType.FETH || nodeInterfaceBType == NodeInterfaceType.GETH
			        || nodeInterfaceBType == NodeInterfaceType.TENGETH || nodeInterfaceBType == NodeInterfaceType.FortyGETH || nodeInterfaceBType == NodeInterfaceType.HundredGETH || nodeInterfaceBType == NodeInterfaceType.RPR)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.FETH)
		{
			if(nodeInterfaceBType == NodeInterfaceType.FETH || nodeInterfaceBType == NodeInterfaceType.GETH || nodeInterfaceBType == NodeInterfaceType.ETH
			        || nodeInterfaceBType == NodeInterfaceType.TENGETH || nodeInterfaceBType == NodeInterfaceType.FortyGETH || nodeInterfaceBType == NodeInterfaceType.HundredGETH || nodeInterfaceBType == NodeInterfaceType.RPR)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.GETH)
		{
			if(nodeInterfaceBType == NodeInterfaceType.GETH || nodeInterfaceBType == NodeInterfaceType.FETH || nodeInterfaceBType == NodeInterfaceType.ETH
			        || nodeInterfaceBType == NodeInterfaceType.TENGETH || nodeInterfaceBType == NodeInterfaceType.FortyGETH || nodeInterfaceBType == NodeInterfaceType.HundredGETH || nodeInterfaceBType == NodeInterfaceType.RPR)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.TENGETH)
		{
			if(nodeInterfaceBType == NodeInterfaceType.TENGETH || nodeInterfaceBType == NodeInterfaceType.FortyGETH || nodeInterfaceBType == NodeInterfaceType.HundredGETH)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.FortyGETH)
		{
			if(nodeInterfaceBType == NodeInterfaceType.FortyGETH || nodeInterfaceBType == NodeInterfaceType.HundredGETH)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.HundredGETH)
		{
			if(nodeInterfaceBType == NodeInterfaceType.HundredGETH)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.STM1 || interfaceType == NodeInterfaceType.POS  || interfaceType == NodeInterfaceType.CPOS)
		{
			if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible())
			{
				if(interfaceType.equals(nodeInterfaceBType))
					return true;
			}
			else
			{
				if(nodeInterfaceBType == NodeInterfaceType.STM1 || nodeInterfaceBType == NodeInterfaceType.STM4 || nodeInterfaceBType == NodeInterfaceType.STM16 || nodeInterfaceBType == NodeInterfaceType.POS || nodeInterfaceBType == NodeInterfaceType.CPOS)
				{
					return true;
				}
			}
		}
		else if(interfaceType == NodeInterfaceType.STM4)
		{
			if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible())
			{
				if(interfaceType.equals(nodeInterfaceBType))
					return true;
			}
			else
			{
				if(nodeInterfaceBType == NodeInterfaceType.STM4 || nodeInterfaceBType == NodeInterfaceType.STM16 || nodeInterfaceBType == NodeInterfaceType.STM64)
				{
					return true;
				}
			}
		}
		else if(interfaceType == NodeInterfaceType.STM16)
		{
			if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible())
			{
				if(interfaceType.equals(nodeInterfaceBType))
					return true;
			}
			else
			{
				if(nodeInterfaceBType == NodeInterfaceType.STM16 || nodeInterfaceBType == NodeInterfaceType.STM64 || nodeInterfaceBType == NodeInterfaceType.RPR)
				{
					return true;
				}
			}
		}
		else if(interfaceType == NodeInterfaceType.STM64)
		{
			if(UcmdbServiceProvider.getInstance().getTransmissionLinkService().isStmCompatible())
			{
				if(interfaceType.equals(nodeInterfaceBType))
					return true;
			}
			else
			{
				if(nodeInterfaceBType == NodeInterfaceType.STM64 || nodeInterfaceBType == NodeInterfaceType.STM256)
				{
					return true;
				}
			}
		}
		else if(interfaceType == NodeInterfaceType.STM256)
		{
			if(nodeInterfaceBType == NodeInterfaceType.STM256)
			{
				return true;
			}
		}
		else if(interfaceType == NodeInterfaceType.WDM)
		{
			if(nodeInterfaceBType == NodeInterfaceType.WDM)
			{
				return true;
			}
		}
		else if(interfaceType.isXDSL() && nodeInterfaceBType.isXDSL())
		{
			return true;
		}
		else if(interfaceType.equals(NodeInterfaceType._10GPON) || interfaceType.equals(NodeInterfaceType.GPON) || interfaceType.equals(NodeInterfaceType.NGPON)
				|| interfaceType.equals(NodeInterfaceType.XGPON))
		{
			if(nodeInterfaceBType.equals(interfaceType) || nodeInterfaceBType == NodeInterfaceType.OLT || nodeInterfaceBType == NodeInterfaceType.ONT)
					return true;
		}
		else if(nodeInterfaceBType == NodeInterfaceType.OLT || nodeInterfaceBType == NodeInterfaceType.ONT)
		{
			if(interfaceType.equals(NodeInterfaceType._10GPON) || interfaceType.equals(NodeInterfaceType.GPON) || interfaceType.equals(NodeInterfaceType.NGPON)
					|| interfaceType.equals(NodeInterfaceType.XGPON) || nodeInterfaceBType == NodeInterfaceType.OLT || nodeInterfaceBType == NodeInterfaceType.ONT)
					return true;
		}
		else if(nodeInterfaceBType.isXDSL())
		{
			if(interfaceType.isXDSL())
				return true;
		}
		else if(interfaceType.equals(nodeInterfaceBType))
		{
			return true;
		}
		return false;
	}
	public TransmissionLinkType getTrType(String type) {
		// search by name for type in leasedline type
		LeasedLineOfferedCapacity mylkSet = UcmdbServiceProvider.getInstance().getLeasedLineOfferedCapacityService()
				.findAnyMatching(QLeasedLineOfferedCapacity.leasedLineOfferedCapacity.name.equalsIgnoreCase(type)).stream().findFirst().orElse(null);
		if(mylkSet!=null)
						return mylkSet;
		
		// search by name for type in nonleasedline type
		NonLeasedLineLink mylkSet2 = UcmdbServiceProvider.getInstance().getNonLeasedLineLinkService()
				.findAnyMatching(QNonLeasedLineLink
						.nonLeasedLineLink.name.equalsIgnoreCase(type)).stream().findFirst().orElse(null);
		if(mylkSet2!=null)
						return mylkSet2;
		
		// search by name for type in internal type
		InternalLinkType mylkSet3 = UcmdbServiceProvider.getInstance().getInternalLinkTypeService()
				.findAnyMatching(QInternalLinkType
						.internalLinkType.name.equalsIgnoreCase(type)).stream().findFirst().orElse(null);
		if(mylkSet3!=null)
						return mylkSet3;
		
		
		return null;
	}

	public List<TransmissionLink> getTrLinks(String versionId){
		QTransmissionLink tl = QTransmissionLink.transmissionLink;
	    QInvNetworkElement ne = QInvNetworkElement.invNetworkElement;
		return  getJPAQueryFactory()
		        .select(tl)
		        .from(tl)
		        .innerJoin(ne)
		        .on(
		            tl.node1Id.isNotNull()
		                .and(ne.id.eq(tl.node1Id))
		            .or(
		                tl.node1Id.isNull()
		                    .and(ne.id.eq(tl.node2Id))
		            )
		        )
		        .where(ne.versionId.eq(versionId))
		        .fetch();
	}
	public String findDefaultManualByType(PointElementType elementType) {
		return findDefaultManual(UcmdbServiceProvider.getInstance().getNepStatusAttributeService().getNepStatusAttributesByElementType(elementType));
	}
	public String findDefaultManual(Collection<NepStatusAttribute> nepStatusAttributes) {
		
		if(nepStatusAttributes != null)
			for (NepStatusAttribute attribute : nepStatusAttributes)
			{
				if(attribute.getDefaultManual())
					return attribute.getNepStatus();
			}
		
		return null;
	}
	public void persistPort(String portKey, InvNetworkElement ne, String versionId) {
		//only save here with validation
		NodeInterfaceBean ni =  UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(ne, portKey);
		if(ni != null)
		{
			if(ni.getId() == null)
				ni.setId(getIdStatic());
			
			//ni.getBoardBean().getBoardView().getNodeInterfaces().remove(ni.getNptView());
		//	ni.getBoardBean().getBoardView().getNodeInterfaces().add(ni.getNptView());
			
		/*	getPhyInfoService().quickRemoveInterface(ne,ni);
			getPhyInfoService().quickAddInterface(ne,ni);
			
			VersionUpdateManager.getInstance().addNodeInterfaceBean(versionId, ni);
			*/
			 UcmdbServiceProvider.getInstance().getNodeInterfaceService().save(ni.getNodeInterface());
		}
	}
	public static String getIdStatic() {
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}

	public TransmissionLink getTrLinkByObjectId(String id, String versionId) {
		QTransmissionLink tl = QTransmissionLink.transmissionLink;
	    QInvNetworkElement ne = QInvNetworkElement.invNetworkElement;
		return  getJPAQueryFactory()
		        .select(tl)
		        .from(tl)
		        .innerJoin(ne)
		        .on(
		            tl.node1Id.isNotNull()
		                .and(ne.id.eq(tl.node1Id))
		            .or(
		                tl.node1Id.isNull()
		                    .and(ne.id.eq(tl.node2Id))
		            )
		        )
		        .where(ne.versionId.eq(versionId),tl.objectId.eq(id)).stream()
		        .findFirst().orElse(null);
	}
	public boolean hasVersionId(IElementWithAdditionalInfo element) {
		if(element != null && (element instanceof NpsZone || element instanceof INodeType || element instanceof CabinetType || element instanceof BoardType || element instanceof ShelfType
				|| element instanceof NonLeasedLineLink /*|| element instanceof HandHoleType|| element instanceof ManHoleType|| element instanceof PoleType|| element instanceof StreetCabinetType
				|| element instanceof CustomDemarcationType|| element instanceof CartRidgeType*/|| element instanceof Tranceiver/* ||element instanceof MdfType|| element instanceof FOCableType*/
				|| element instanceof SpliceModuleType|| element instanceof MaskType|| element instanceof LeasedLineCatalog|| element instanceof InternalLinkType))
			return false;
		return true;
	}
}