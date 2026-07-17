package com.nettom.ace.ucmdb.config.history;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.history.utils.FieldCalculationScope;
import com.nettom.ace.ucmdb.domain.dto.CustomNeInterfaceDetails;
import com.nettom.ace.ucmdb.domain.dto.IpDataDetails;
import com.nettom.ace.ucmdb.domain.model.Antenna;
import com.nettom.ace.ucmdb.domain.model.Antennacfg;
import com.nettom.ace.ucmdb.domain.model.BsMw;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.NptObjectEntry;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.QAntennacfg;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.AntennaSupportType;
import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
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
import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.model.catalog.JumperType;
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
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.common.configuredring.ConfiguredRingNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.customer.CustomerNERelation;
import com.nettom.ace.ucmdb.domain.model.common.hq.ce.HqCeRelation;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccount;
import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.ServiceAccountNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaNERelation;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.ELineLogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.network.AbstractCircuitType;
import com.nettom.ace.ucmdb.domain.model.network.AntennaArm;
import com.nettom.ace.ucmdb.domain.model.network.AntennaSupport;
import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.Combiner;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Feeder;
import com.nettom.ace.ucmdb.domain.model.network.GsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.Jumper;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.QRingNE;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.Repeater;
import com.nettom.ace.ucmdb.domain.model.network.RingNE;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.Splitter;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.Tma;
import com.nettom.ace.ucmdb.domain.model.network.Tmb;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.GNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.Role4G;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2G;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mpls.MplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3G;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.ServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.vlan.Dot1QVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.OuterVlanType;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQMplsVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQP2PIllVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QinQServiceOuterVlan;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Service
@Transactional(readOnly = true)
public class FieldCalculator implements HasLogger {
 

	public FieldCalculator() {
	}

	//
	// Site fields
	//


	/*
	public Object getNetStatus(FieldCalculationScope scope, Site ent) {
		return ent.getNetStatus() != null
				? UcmdbServiceProvider.getInstance().getNetStatusService().loadById(ent.getNetStatus())
						: null;
	}
	*/
	
	public Object getZone(FieldCalculationScope scope, Site ent) {
		return ent.getZoneId() != null ? UcmdbServiceProvider.getInstance().getNpsZoneService().findByElementId(ent.getZoneId()) : null;
	}
	public String getNetStatusName(FieldCalculationScope scope, Followed ent) {
		if(ent.getNetStatus() == null) return null;
		String statusId = null;
		NetStatus netStatus = null;
		statusId = ent.getNetStatus();
		if(statusId != null) {
			netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(statusId);
		}
		if(netStatus != null) return netStatus.getName();
		return null;
	}
	
	public String getSubNetStatusName(FieldCalculationScope scope, Followed ent) {
		if(ent.getSubNetStatus() == null) return null;
		return ent.getSubNetStatus() != null
				? UcmdbServiceProvider.getInstance().getSubNetStatusService().loadById(ent.getNetStatus()).getName()
						: null;
	}
	
	public Object getParentHubSite(FieldCalculationScope scope, Site ent) {
		return ent.getParentHubSiteID() != null
				? UcmdbServiceProvider.getInstance().getSiteService().loadById(ent.getParentHubSiteID())
						: null;
	}
	//
	// GsmCell fields
	//
	
	public String getCGI(FieldCalculationScope scope, GsmCell gsmCell) {

			String cgi = null;
			Bts bts = null;
			String versionId = null;
			if(gsmCell != null && gsmCell.getBts() != null) {
				bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(gsmCell.getBts());
				if(bts != null) versionId = bts.getVersionId();
				cgi = UcmdbServiceProvider.getInstance().getVersionService().getCGI(versionId,gsmCell,gsmCell.getCellTechnology());
			}
				
			return cgi;
	}
	
	public String getParentsiteID(FieldCalculationScope scope, GsmCell ent) {
		String siteName = null;
		if(ent != null && ent.getBts() != null)
		siteName = UcmdbServiceProvider.getInstance().getGsmCellService().getParentsiteID(ent.getBts());
		
		return siteName;
	}
	
	public Long getFrequencyBand1(FieldCalculationScope scope, GsmCell cell) {
		try {
			RadioFreqChannelNum radioFreqChannelNum = null;
			if(cell.getId() == null) return null;
			Bts bts = null;
			GsmCell gsmCell = (GsmCell) cell;
			String versionId = null;
			if(gsmCell.getBts() != null) {
				bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(gsmCell.getBts());
				if(bts != null) {
					versionId = bts.getVersionId();
				}
			}
			
			if(bts != null) {
				radioFreqChannelNum = UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService().getFrequencyBand1(cell,bts);
			}
			if(radioFreqChannelNum != null && radioFreqChannelNum.getFrequencyBand() != null) return radioFreqChannelNum.getFrequencyBand();
			return 0L;
		} catch (Exception e) {
			e.printStackTrace();
			return 1L;
		}
	}
	
	public String getFrequencyBand2(FieldCalculationScope scope, GsmCell ent) {
		String radioFreqChannelNumId = null;
		RadioFreqChannelNum radioFreqChannelNum = null;
		
		List<GsmCellBand> gsmCellBands = new ArrayList<GsmCellBand>();
		try {
			gsmCellBands = UcmdbServiceProvider.getInstance().getGsmCellBandService().getFrequencyBand(ent.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(gsmCellBands != null && !gsmCellBands.isEmpty()) {
			for(GsmCellBand band : gsmCellBands)
			{
				if(band.getOrder() == 1) {
					radioFreqChannelNumId = band.getFrequencyBand();
				}
				if(radioFreqChannelNumId != null) radioFreqChannelNum = UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService().loadById(radioFreqChannelNumId);
					
			}
		}
		return radioFreqChannelNum == null ? "FrequencyBand2" : radioFreqChannelNum.getName();
		
		
	}
	
	public long getNbTrxs_carriers(FieldCalculationScope scope, GsmCell gsmCell) {
		if(gsmCell == null || gsmCell.getBts() == null) return 0;
		return gsmCell.getNbTrx();
	}
	
	public Integer getBcch_sc(FieldCalculationScope scope, Cell cell) {
		if(cell.getId() == null) return null;
		Bts bts = null;
		GsmCell gsmCell = (GsmCell) cell;
		String versionId = null;
		if(gsmCell.getBts() != null) {
			bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(gsmCell.getBts());
			if(bts != null) {
				versionId = bts.getVersionId();
			}
		}
		Integer bcc = UcmdbServiceProvider.getInstance().getTrxService().getBcchArfcn(versionId,cell);
		return bcc;
	}
	
	
	public String getBsic_sac(FieldCalculationScope scope, GsmCell ent) {
		if(ent.getId() == null) return null;
		return ent.getBsic();
	}
	
	
	public String getRoutingArea(FieldCalculationScope scope, GsmCell ent) {
		if(ent == null) return null;
		return UcmdbServiceProvider.getInstance().getGsmCellService().getRoutingArea(ent);
	}
	
	
	public Object getGSMCellParentHubSite(FieldCalculationScope scope, GsmCell ent) {
		return ent.getBts() != null
				? UcmdbServiceProvider.getInstance().getBtsService().findBtsSiteObjectId(ent.getBts())
						: null;
	}
	
	
	private String getGsmCellVersionId(GsmCell ent) {
		Bts bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(ent.getBts());
		if(bts != null)
		return bts.getVersionId();
		return null;
	}
	
	//
	// ThreeGCell fields
	//
	
	public String getCGI(FieldCalculationScope scope, ThreeGCell threeGCell) {
		String cgi = null;
		NodeB nodeB = null;
		String versionId = null;
		if(threeGCell != null && threeGCell.getNodeB() != null) {
			nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(threeGCell.getNodeB());
			if(nodeB != null) versionId = nodeB.getVersionId();
			cgi = UcmdbServiceProvider.getInstance().getVersionService().getCGI(versionId,threeGCell,threeGCell.getCellTechnology());
		}
			
		return cgi;
	}

	public String getParentsiteID(FieldCalculationScope scope, ThreeGCell threeGCell) {
		String siteName = null;
		if(threeGCell != null && threeGCell.getNodeB() != null)
		siteName = UcmdbServiceProvider.getInstance().getThreeGCellService().getParentsiteID(threeGCell.getNodeB());
		return siteName;
	
	}

 
	public String getFrequencyBand1(FieldCalculationScope scope, ThreeGCell threeGCell) {
		String radioFreqChannelNumId = null;
		RadioFreqChannelNum radioFreqChannelNum = null;
		
		radioFreqChannelNumId = threeGCell.getFrequencyBand();
		if(radioFreqChannelNumId!=null)
		radioFreqChannelNum = UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService().loadById(radioFreqChannelNumId);
		 
		return  radioFreqChannelNum ==null ? "" : radioFreqChannelNum.getName();
		
	}
	
	public int getNbTrxs_carriers(FieldCalculationScope scope, ThreeGCell threeGCell) {
		int nbOfCarriers = 0;
		try {
			nbOfCarriers= UcmdbServiceProvider.getInstance().getThreeGCellService().getNbOfCarriers(threeGCell);
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		return nbOfCarriers;
	}
	
	public Integer getBcch_sc(FieldCalculationScope scope, ThreeGCell ent) {
		return ent.getPscrambcode() == null ? 0 : ent.getPscrambcode();
	}
	
	public String getBsic_sac(FieldCalculationScope scope, ThreeGCell ent) {
		String serviceAreaId = null;
		ServiceArea serviceArea = null;
		serviceAreaId = ent.getServiceArea();
		if(serviceAreaId != null) {
			serviceArea = UcmdbServiceProvider.getInstance().getServiceAreaService().loadById(serviceAreaId);
		}
		return serviceArea == null ? "" : serviceArea.getName();
	}
	
	public String getRoutingArea(FieldCalculationScope scope, ThreeGCell ent) {
		String threeGRoutingAreaId = null;
		ThreeGRoutingArea threeGRoutingArea = null;
		threeGRoutingAreaId = ent.getThreeGRoutingArea();
		if(threeGRoutingAreaId != null) {
			threeGRoutingArea = UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService().loadById(threeGRoutingAreaId);
		}
		return threeGRoutingArea == null ? "" : threeGRoutingArea.getName();
	}
	
	public String getSiteId(FieldCalculationScope scope, Cell cell) {
		ThreeGCell threeGCell = (ThreeGCell) cell;
		NodeB nodeB = null;
		String siteId = null;
		if(threeGCell != null && threeGCell.getNodeB() != null) {
			nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(threeGCell.getNodeB());
		}
		if(nodeB != null) {
			siteId = nodeB.getSite();
		}
		return siteId;
	}
	
	public String getSiteObjectId(FieldCalculationScope scope, Cell cell) {
		
		ThreeGCell threeGCell = (ThreeGCell) cell;
		NodeB nodeB = null;
		String siteId = null;
		Site site = null;
		if(threeGCell != null && threeGCell.getNodeB() != null) {
			nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(threeGCell.getNodeB());
		}
		if(nodeB != null) {
			siteId = nodeB.getSite();
		}
		if(siteId != null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
		}
		if(site != null)
		return site.getObjectId();
		return null;
	}

	public String getSiteName(FieldCalculationScope scope, Cell cell) {
		ThreeGCell threeGCell = (ThreeGCell) cell;
		NodeB nodeB = null;
		String siteId = null;
		Site site = null;
		if(threeGCell != null && threeGCell.getNodeB() != null) {
			nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(threeGCell.getNodeB());
		}
		if(nodeB != null) {
			siteId = nodeB.getSite();
		}
		if(siteId != null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
		}
		if(site != null)
		return site.getName();
		return null;
	}


	public Integer getNbUmtsCells(FieldCalculationScope scope, Cell cell) {
		ThreeGCell threeGCell = (ThreeGCell) cell;
		NodeB nodeB = null;
		String siteId = null;
		Integer numberCells = null;
		PossibleNodeType nodeType = null;
		if(threeGCell != null && threeGCell.getNodeB() != null)
			nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(threeGCell.getNodeB());
		String versionId = null;
		if(nodeB != null) {
			siteId = nodeB.getSite();
			versionId = nodeB.getVersionId();
			nodeType = PossibleNodeType.ThreeGCell;
		}
		
		numberCells = UcmdbServiceProvider.getInstance().getThreeGCellService().getCellsBySite(siteId,
				nodeType,versionId);
		return numberCells;
	}
	//
	// LteCell fields
	//
	
	public String getCGI(FieldCalculationScope scope, LteCell lteCell) {
		ENodeB eNodeB = null;
		String versionId = null;
		if(lteCell != null) {
			eNodeB = UcmdbServiceProvider.getInstance().getEnodeBService().loadById(lteCell.getEnodeb());
			if(eNodeB != null) {
				versionId = eNodeB.getVersionId();
			}
		}
		return UcmdbServiceProvider.getInstance().getVersionService().getCGI(versionId,lteCell, lteCell.getCellTechnology());
	}

	public String getParentsiteID(FieldCalculationScope scope, LteCell lteCell) {
		String siteName = null;
		if(lteCell != null && lteCell.getEnodeb() != null)
		siteName = UcmdbServiceProvider.getInstance().getLteCellService().getParentsiteID(lteCell.getEnodeb());
		
		return siteName;
	}

	public String getFrequencyBand1(FieldCalculationScope scope, LteCell lteCell) {
		ENodeB eNodeB = null;
		String versionId = null;
		if(lteCell != null) {
			eNodeB = UcmdbServiceProvider.getInstance().getEnodeBService().loadById(lteCell.getEnodeb());
			if(eNodeB != null) versionId = eNodeB.getVersionId();
		}
		return UcmdbServiceProvider.getInstance().getLteCellService().getLteCellFrequencyBand(lteCell,versionId,eNodeB);
	}

	//
	// ThreeGCarrier fields
	//
	public Object getNbTrxs_carriers(FieldCalculationScope scope, ThreeGCarrier ent) {
		return UcmdbServiceProvider.getInstance().getThreeGCarrierService().getNbOfCarriers(ent.getId());
	}


	public String getVersionId(FieldCalculationScope scope, NepObject ent) {

	    if (ent == null) {
	        return null;
	    }

	    String versionId = null;

	    if (ent instanceof Site) {
	        versionId = ((Site) ent).getVersionId();
	    }
	    else if (ent instanceof GsmCell) {
	        versionId = getGsmCellVersionId((GsmCell) ent);
	    }
	    else if (ent instanceof ThreeGCell) {
	        versionId = getThreeGCellVersionId((ThreeGCell) ent);
	    }
	    else if (ent instanceof LteCell) {
	        versionId = getLteCellVersionId((LteCell) ent);
	    }
	    else if (ent instanceof MultiTechnologyAccess) {
	        versionId = ((MultiTechnologyAccess) ent).getVersionId();
	    }
	    else if (ent instanceof MDU) {
	        versionId = ((MDU) ent).getVersionId();
	    }
	    else if (ent instanceof Bts) {
	        versionId = ((Bts) ent).getVersionId();
	    }
	    else if (ent instanceof Bsc) {
	        versionId = ((Bsc) ent).getVersionId();
	    }
	    else if (ent instanceof Router) {
	        versionId = ((Router) ent).getVersionId();
	    }
	    else if (ent instanceof NodeB) {
	        versionId = ((NodeB) ent).getVersionId();
	    }
	    else if (ent instanceof ENodeB) {
	        versionId = ((ENodeB) ent).getVersionId();
	    }
	    else if (ent instanceof GNodeB) {
	        versionId = ((GNodeB) ent).getVersionId();
	    }
	    else if (ent instanceof Rnc) {
	        versionId = ((Rnc) ent).getVersionId();
	    }
	    else if (ent instanceof CustomerNERelation) {
	        versionId = ((CustomerNERelation) ent).getVersionId();
	    }
	    else if (ent instanceof ConfiguredRingNeRelation) {
	        versionId = ((ConfiguredRingNeRelation) ent).getVersionId();
	    }
	    else if (ent instanceof QinQMplsVlan) {
	        versionId = ((QinQMplsVlan) ent).getVersionId();
	    }
	    else if (ent instanceof MplsDetails) {
	        versionId = ((MplsDetails) ent).getVersionId();
	    }
	    else if (ent instanceof ServiceAccountNeRelation) {
	        versionId = ((ServiceAccountNeRelation) ent).getVersionId();
	    }
	    else if (ent instanceof SlaNERelation) {
	        versionId = ((SlaNERelation) ent).getVersionId();
	    }
	    else if (ent instanceof HqCeRelation) {
	        versionId = ((HqCeRelation) ent).getVersionId();
	    }
	    else if (ent instanceof ELineLogicalCircuit) {
	        versionId = ((ELineLogicalCircuit) ent).getVersionId();
	    }
	    else if (ent instanceof ConfiguredRing) {
	        versionId = ((ConfiguredRing) ent).getVersionId();
	    }
	    else if (ent instanceof Exchange) {
	        versionId = ((Exchange) ent).getVersionId();
	    }
	    else if (ent instanceof OspConnection) {
	        versionId = ((OspConnection) ent).getVersionId();
	    }
	    else if (ent instanceof GsmDfd) {
	        versionId = ((GsmDfd) ent).getVersionId();
	    }
	    else if (ent instanceof Jumper) {
	        versionId = ((Jumper) ent).getVersionId();
	    }
	    else if (ent instanceof AntennaSupport) {
	        versionId = ((AntennaSupport) ent).getVersionId();
	    }

	    if (versionId == null) {
	        return null;
	    }

	    return versionId;
	}

	
	private String getLteCellVersionId(LteCell ent) {
		ENodeB nodeB = UcmdbServiceProvider.getInstance().getENodeBService().loadById(ent.getEnodebBean());
		if(nodeB != null)
		return nodeB.getVersionId();
		return null;
	}

	private String getThreeGCellVersionId(ThreeGCell ent) {
		NodeB nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(ent.getNodeB());
		if(nodeB != null)
		return nodeB.getVersionId();
		return null;
	}

	public String getSiteName(FieldCalculationScope scope, Node<?> ent) {
		if(ent.getId() == null) return null;
			Site site= UcmdbServiceProvider.getInstance().getSiteService().loadById(ent.getSite()) ;
			if(site==null)
				return "" ;
			return site.getName();
		
	}
	
	public String getSiteObjectId(FieldCalculationScope scope, Node<Followed> ent) {

        if(ent== null) return null;
		Site site= UcmdbServiceProvider.getInstance().getSiteService().loadById(ent.getSite()) ;
		if(site==null)
			return "" ;
		return site.getObjectId();
	}
	
	//
	// ElementAdditionalInfo fields
	//
	public Object getAdditionalInfoElementObjectId(FieldCalculationScope scope, ElementAdditionalInfo ent) {
		return UcmdbServiceProvider.getInstance().getVersionService().getAdditionalInfoElementObjectId(ent.getVersionId(),ent);
	}

	public String getAdditionalInfoElementTypeCategory(FieldCalculationScope scope, ElementAdditionalInfo ent) {
		PassiveNode passiveNode=null;
		if(ElementType.PassiveElement.equals(ent.getElementType())){
			passiveNode=UcmdbServiceProvider.getInstance().getPassiveElementService().getPassiveNodeById(ent.getElementId(), ent.getVersionId());
		}
		if(passiveNode!=null && passiveNode.getCategory()!=null) {
			Category category = UcmdbServiceProvider.getInstance().getCategoryService().loadById(passiveNode.getCatalog());
			return category.getName();
		}
			
		return null;
	}

	public Object getElementNameByAdditionalInfo(FieldCalculationScope scope, ElementAdditionalInfo ent) {
		return UcmdbServiceProvider.getInstance().getVersionService().getElementNameByAdditionalInfo(ent.getVersionId(),ent);
	}

	public Object getElementStatusFromAdditionalInfo(FieldCalculationScope scope, ElementAdditionalInfo ent) {
		return UcmdbServiceProvider.getInstance().getVersionService().getElementStatusFromAdditionalInfo(ent.getVersionId(),ent);
	}

	public Object getSiteIdFromAdditionalInfo(FieldCalculationScope scope, ElementAdditionalInfo elementAdditionalInfo) {
		Site site = UcmdbServiceProvider.getInstance().getVersionService().getSiteFromAdditionalInfo(elementAdditionalInfo.getVersionId(), elementAdditionalInfo);
		if(site != null) return site.getID_NPT();
		return null;
	}

	public Object getSiteObjectIdFromAdditionalInfo(FieldCalculationScope scope, ElementAdditionalInfo elementAdditionalInfo) {
		Site site = UcmdbServiceProvider.getInstance().getVersionService().getSiteFromAdditionalInfo(elementAdditionalInfo.getVersionId(), elementAdditionalInfo);
		if(site != null) return site.getObjectId();
		return null;
	}

	public Object getSiteNameFromAdditionalInfo(FieldCalculationScope scope, ElementAdditionalInfo elementAdditionalInfo) {
		Site site = UcmdbServiceProvider.getInstance().getVersionService().getSiteFromAdditionalInfo(elementAdditionalInfo.getVersionId(), elementAdditionalInfo);
		if(site != null) return site.getName();
		return null;
	}
	public Boolean isConsiderable(FieldCalculationScope scope, ElementAdditionalInfo ent) {

		if (ent instanceof ElementAdditionalInfoFixed && ((ElementAdditionalInfoFixed) ent).getFixedRef() != null) {
			ElementAdditionalInfoFixed additionalInfoFixed = (ElementAdditionalInfoFixed) ent;
			ElementCustomizedAttribute customizedAttribute = null;
			if(additionalInfoFixed != null && additionalInfoFixed.getFixedRef() != null) {
				customizedAttribute = UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService()
						.loadById(additionalInfoFixed.getFixedRef());
			}
		
			
			if(customizedAttribute != null)
			return customizedAttribute.isHistoryConsiderable();
		}
		return false;
	}
 	
	
	public Boolean isAssetConsiderable(FieldCalculationScope scope, ElementAdditionalInfo ent) {
		
		if (ent instanceof ElementAdditionalInfoFixed && ((ElementAdditionalInfoFixed) ent).getFixedRef() != null) {

			ElementAdditionalInfoFixed additionalInfoFixed = (ElementAdditionalInfoFixed) ent;
		
			ElementCustomizedAttribute customizedAttribute = null;
			if(additionalInfoFixed != null && additionalInfoFixed.getFixedRef() != null) {
				customizedAttribute = UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService()
						.loadById(additionalInfoFixed.getFixedRef());
			}
		
			
			if(customizedAttribute != null)
			return customizedAttribute.isAssetConsiderable();
			        
			
			
		}
		return false;
		
	}
	
	//LogicalInterface fields
	
	public String getLogicalInterfaceObjectId(FieldCalculationScope scope, LogicalInterface ent) {
		if (ent == null || ent.getNodeId() == null || ent.getNodeType() == null)
			return null;
		return getNeObjectId(ent.getVersionId(), ent.getNodeId(), ent.getNodeType());
	}

	public String getLogicalInterfaceElementName(FieldCalculationScope scope, LogicalInterface ent) {
		if (ent == null || ent.getNodeId() == null || ent.getNodeType() == null)
			return null;
		return getNeName(ent.getVersionId(), ent.getNodeId(), ent.getNodeType());
	}

	public String getLoopBackIpData(FieldCalculationScope scope, LogicalInterface ent) {
		if(ent!=null && ent.getIpData()!=null && "loopback0".equalsIgnoreCase(ent.getInterfaceName()) )
			return UcmdbServiceProvider.getInstance().getIpDataService().loadById(ent.getIpData()).getIpAddress();
		return null;

	}
	
	public String getLogicalInterfaceElementType(FieldCalculationScope scope, LogicalInterface ent){
		ElementType type=null;
		if(ent!=null && ent.getNodeId()!=null && ent.getNodeType()!=null)
			 type= ent.getNodeType().toElementType();
		return type==null ? "" : type.toString();
	}
	public Object isConsiderable(FieldCalculationScope scope, LogicalInterface ent) {
		if (ent != null && ent.getNodeId() != null && ent.getNodeType() != null && ent.getInterfaceName() != null
				&& "loopback0".equalsIgnoreCase(ent.getInterfaceName()))
			return true;
		return false;
	}

	//VirtualInterface
	public Object isConsiderable(FieldCalculationScope scope, VirtualInterface ent) {
		if (ent != null && ent.getNodeId() != null && ent.getNodeType() != null && ent.getInterfaceName() != null
				&& "management1".equalsIgnoreCase(ent.getInterfaceName()))
			return true;
		return false;
	}
	
	public String getVirtualInterfaceElementType(FieldCalculationScope scope, VirtualInterface ent) {
		ElementType type = null;
		if (ent != null && ent.getNodeId() != null && ent.getNodeType() != null)
			type = ent.getNodeType().toElementType();
		return type.toString();
	}

	public String getVirtualInterfaceObjectId(FieldCalculationScope scope, VirtualInterface ent) {
		if (ent == null || ent.getNodeId() == null || ent.getNodeType() == null)
			return null;
		return getNeObjectId(ent.getVersionId(), ent.getNodeId(), ent.getNodeType());
	}

	public String getVirtualInterfaceElementName(FieldCalculationScope scope, VirtualInterface ent) {
		if (ent == null || ent.getNodeId() == null || ent.getNodeType() == null)
			return null;
		return getNeName(ent.getVersionId(), ent.getNodeId(), ent.getNodeType());
	}

	public String getManagementIpData(FieldCalculationScope scope, VirtualInterface ent) {
		if(ent!=null && ent.getIpData()!=null && "management1".equalsIgnoreCase(ent.getInterfaceName()) ) {
			IPData ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(ent.getIpData());
			if(ipData != null) return ipData.getIpAddress();
			
		}
		
		return null;

	}

	
	//CustomerNERelation
	public Object isConsiderable(FieldCalculationScope scope, CustomerNERelation customerNERelation) {
		if(customerNERelation!=null && customerNERelation.getNeType()!=null && customerNERelation.getNeType().toElementType()!=null && customerNERelation.getCustomerId()!=null)
			return true;
		return false;
	}
	

	public Object getCustomerNeRelationElementType(FieldCalculationScope scope, CustomerNERelation customerNERelation) {
		return customerNERelation.getNeType().toElementType();
	}

	public Object getCustomerNeRelationElementObjectId(FieldCalculationScope scope, CustomerNERelation customerNERelation) {
		return getNeID(customerNERelation.getVersionId(), customerNERelation.getNeId(), customerNERelation.getNeType());
	}

	public Object getCustomerNeRelationElementName(FieldCalculationScope scope, CustomerNERelation customerNERelation) {
		return getNeName(customerNERelation.getVersionId(), customerNERelation.getNeId(), customerNERelation.getNeType());
	}
	public String getCustomerNERelationCustomerName(FieldCalculationScope scope, CustomerNERelation customerNERelation) {
		return UcmdbServiceProvider.getInstance().getCustomerNERelationService().getCustomerName(customerNERelation);
	}
	
	//ConfiguredRingNeRelation
	public Object isConsiderable(FieldCalculationScope scope, ConfiguredRingNeRelation configuredRingNeRelation) {
		if (configuredRingNeRelation != null && configuredRingNeRelation.getNeType() != null && configuredRingNeRelation.getNeType().toElementType() != null)
			return true;
		return false;
	}
	
	public Object getConfiguredRingNeRelationElementType(FieldCalculationScope scope, ConfiguredRingNeRelation ent) {
		return ent.getNeType().toElementType();
	}

	public Object getConfiguredRingNeRelationElementObjectId(FieldCalculationScope scope,
			ConfiguredRingNeRelation ent) {
		return getNeID(ent.getVersionId(), ent.getNeId(), ent.getNeType());
	}

	public Object getConfiguredRingNeRelationElementName(FieldCalculationScope scope, ConfiguredRingNeRelation ent) {
		return getNeName(ent.getVersionId(), ent.getNeId(), ent.getNeType());
	}
	
	public String getConfiguredRingName(FieldCalculationScope scope, ConfiguredRingNeRelation ent) {
		return UcmdbServiceProvider.getInstance().getConfiguredRingNeRelationService().getConfiguredRingName(ent);
	}

	//ServiceAccountNeRelation
	public Object isConsiderable(FieldCalculationScope scope, ServiceAccountNeRelation ent) {
		if(ent!=null && ent.getNeType()!=null && ent.getNeType().toElementType()!=null && ent.getServiceAccount()!=null)
			return true;
		return false;
	}
	public Object getServiceAccountNeRelationElementType(FieldCalculationScope scope, ServiceAccountNeRelation ent) {
		return ent.getNeType().toElementType();
	}

	public Object getServiceAccountNeRelationElementObjectId(FieldCalculationScope scope, ServiceAccountNeRelation ent){
		return getNeID(ent.getVersionId(), ent.getNeId(), ent.getNeType());
	}

	public Object getServiceAccountNeRelationElementName(FieldCalculationScope scope, ServiceAccountNeRelation ent) {
		return getNeName(ent.getVersionId(), ent.getNeId(), ent.getNeType());
	}

	public Object getServiceAccountAccountNumber(FieldCalculationScope scope, ServiceAccountNeRelation ent) {
		return UcmdbServiceProvider.getInstance().getServiceAccountNeRelationService().getServiceAccountAccountNumber(ent);
	}
	
	public Object getServiceAccountBandwidth(FieldCalculationScope scope, ServiceAccountNeRelation ent) {
		return UcmdbServiceProvider.getInstance().getServiceAccountNeRelationService().getServiceAccountBandwidth(ent);
	}
	
	//SlaNERelation
	public Object isConsiderable(FieldCalculationScope scope, SlaNERelation ent) {
		if(ent!=null && ent.getNeType()!=null && ent.getNeType().toElementType()!=null && ent.getSlaConfiguration()!=null)
			return true;
		return false;
	}

	public Object getSlaNeRelationElementType(FieldCalculationScope scope, SlaNERelation ent) {
		return ent.getNeType().toElementType();
	}

	public Object getSlaNeRelationElementObjectId(FieldCalculationScope scope, SlaNERelation ent) {
		return getNeID(ent.getVersionId(), ent.getNeId(), ent.getNeType());
	}

	public Object getSlaNeRelationElementName(FieldCalculationScope scope, SlaNERelation ent) {
		return getNeName(ent.getVersionId(), ent.getNeId(), ent.getNeType());
	}
	
	public Object getSlaConfigurationCategory(FieldCalculationScope scope, SlaNERelation ent) {
		return UcmdbServiceProvider.getInstance().getSlaNERelationService().getSlaConfigurationCategory(ent);
	}

	//
	// NepObject
	//
	public Object getRfid(FieldCalculationScope scope, NepObject ent) {

		return null;
	}

	public Object getSerialNumber(FieldCalculationScope scope, NepObject ent) {
		return null;
	}

	public Object getTag(FieldCalculationScope scope, NepObject ent) {
		return null;
	}

	//
	// AntennaArm
	//

	public String getAntennaArmParent(FieldCalculationScope scope, AntennaArm ent) { 
		if(ent==null)
			return null;
		AntennaSupport antennaSupport = null;
		Site site = null;
		if(ent.getAntennaSupport()!=null) {
			antennaSupport = UcmdbServiceProvider.getInstance().getAntennaSupportService().loadById(ent.getAntennaSupport());
			if(antennaSupport != null) {
				site = UcmdbServiceProvider.getInstance().getSiteService().loadById(antennaSupport.getSite());
			}
		}
		if(site != null)
			return site.getName();
		site = UcmdbServiceProvider.getInstance().getSiteService().loadById(ent.getSite());
		return site.getName();
	}

	public String getAntennaArmTypeName(FieldCalculationScope scope, AntennaArm ent) { 
		if(ent==null || ent.getAntennaArmType() == null)
			return null;
		
		return UcmdbServiceProvider.getInstance().getAntennaArmTypeService().loadById(ent.getAntennaArmType()).getName();
	}
	


	//
	// SpliceModule
	//

	public String getParentSiteName(FieldCalculationScope scope, SpliceModule spliceModule) {
		return null;
	}

	public String getParentSiteObjectId(FieldCalculationScope scope, SpliceModule spliceModule) {
		return null;
	}
	
	//
	// FoCable
	//
	/**
	 *
	 * @param ent
	 * @return max(siteName1, siteName2) + " - " + min(siteName1, siteName2)
	 */
	public Object getParentName(FieldCalculationScope scope, FoCable ent) {

		return null;
	}

	//
	// CopperCable
	//

	/**
	 *
	 * @param ent
	 * @return max(siteName1, siteName2) + " - " + min(siteName1, siteName2)
	 */
	public Object getParentName(FieldCalculationScope scope, CopperCable ent) {
		return null;
	}

	public Object getParentName(FieldCalculationScope scope, CoaxCable ent) {

		return null;
	}

	
	public String getBusinessId(FieldCalculationScope scope, QinQP2PIllVlan qinQP2PIllVlan) {

		String serviceVlanId = null;
		QinQServiceOuterVlan qinQServiceOuterVlan = null;
		serviceVlanId = qinQP2PIllVlan.getServiceVlan();
		if (serviceVlanId != null)
			qinQServiceOuterVlan = UcmdbServiceProvider.getInstance().getQinQServiceOuterVlanService()
					.loadById(serviceVlanId);
		OuterVlanType outerVlanType = qinQServiceOuterVlan.getServiceType();

		return outerVlanType.name() + "(" + qinQServiceOuterVlan.getOuterVlan() + ")" + "-"
				+ qinQP2PIllVlan.getInnerVlan();
	}

	public String getBusinessId(FieldCalculationScope scope, QinQMplsVlan qinqMplsVlan) {
		return null;
	}

	public String getSiteName(FieldCalculationScope scope, QinQMplsVlan qinqMplsVlan) {
		return UcmdbServiceProvider.getInstance().getQinQMplsVlanService().getSiteName(qinqMplsVlan);

	}

	public String getCustomerName(FieldCalculationScope scope, QinQMplsVlan qinqMplsVlan) {

		return UcmdbServiceProvider.getInstance().getQinQMplsVlanService().getCustomerName(qinqMplsVlan);
	}

	//MplsDetails
	public String getBusinessId(FieldCalculationScope scope,MplsDetails mplsDetails){
		ServiceAccount serviceAccount = null;
		if(mplsDetails != null && mplsDetails.getServiceAccount() != null) {
			serviceAccount = UcmdbServiceProvider.getInstance().getServiceAccountService().loadById(mplsDetails.getServiceAccount());
		}
		if(serviceAccount != null)
		return serviceAccount.getAccountNumber()+"_"+ getCeRouterName(scope,mplsDetails); 
		return null;
	}

	public String getSiteName(FieldCalculationScope scope, MplsDetails mplsDetails) {
		TelecomNodeBean<?> ceNe =null;
		Site site = null;
		if(mplsDetails!=null && mplsDetails.getVersionId()!=null)
			ceNe= UcmdbServiceProvider
			.getInstance()
			.getVersionService()
			.getTelecomNodeByIdByType(mplsDetails.getVersionId(), mplsDetails.getCeId(), mplsDetails.getCeNeType());
		
		if(ceNe!=null && ceNe.getSite()!=null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(ceNe.getSite());
			return site.getName();
		}
			
		return null;
	}

	public String getSiteId(MplsDetails mplsDetails) {

		TelecomNodeBean<?> ceNe =null;
		Site site = null;
		if(mplsDetails!=null && mplsDetails.getVersionId()!=null)
			ceNe= UcmdbServiceProvider
			.getInstance()
			.getVersionService()
			.getTelecomNodeByIdByType(mplsDetails.getVersionId(), mplsDetails.getCeId(), mplsDetails.getCeNeType());
		
		if(ceNe!=null && ceNe.getSite()!=null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(ceNe.getSite());
			return site.getObjectId();
		}
			
		return null;
	}

	public String getZoneName(FieldCalculationScope scope, MplsDetails mplsDetails) {

		TelecomNodeBean<?> ceNe =null;
		Site site = null;
		NpsZone zone = null;
		if(mplsDetails!=null && mplsDetails.getVersionId()!=null)
			ceNe= UcmdbServiceProvider
			.getInstance()
			.getVersionService()
			.getTelecomNodeByIdByType(mplsDetails.getVersionId(), mplsDetails.getCeId(), mplsDetails.getCeNeType());
		
		if(ceNe!=null && ceNe.getSite()!=null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(ceNe.getSite());
			if(site != null && site.getZoneId() != null) {
				zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(site.getZoneId());
				return zone.getName();
			}
			return null;
		}
			
		return null;
	}

	public Object getServiceAccountAccountNumber(FieldCalculationScope scope, MplsDetails ent) {
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getServiceAccountAccountNumber(ent);
	}
	public Object getCustomerEmail(FieldCalculationScope scope, MplsDetails ent) {
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCustomerEmail(ent);
	}
	
	public String getCeRouterName(FieldCalculationScope scope,MplsDetails mplsDetails){
		if(mplsDetails.getVersionId()!=null && mplsDetails.getCeId()!=null)
			return getNeName(mplsDetails.getVersionId(), mplsDetails.getCeId(), PossibleNodeType.Router);
		return null;
	}

	public String getCeRouterModel(FieldCalculationScope scope, MplsDetails mplsDetails) {
		if(mplsDetails.getVersionId()!=null && mplsDetails.getCeId()!=null){
			TelecomNodeBean<?> ce = UcmdbServiceProvider
					.getInstance()
					.getVersionService().getTelecomNodeByIdByType(mplsDetails.getVersionId(), mplsDetails.getCeId(), PossibleNodeType.Router);
			if(ce != null) {
				return ce.getCatalogType()!=null?ce.getCatalogType():"";
			}
				
		}
		return null;
	}

	public String getAccessDeviceName(FieldCalculationScope scope,MplsDetails mplsDetails){
		if(mplsDetails.getVersionId()!=null && mplsDetails.getAccessDeviceId()!=null && mplsDetails.getAccessNodeType()!=null)
			return getNeName(mplsDetails.getVersionId(), mplsDetails.getAccessDeviceId(), mplsDetails.getAccessNodeType());
		return null;
	}

	/*public String getPeTerminatedDeviceName(FieldCalculationScope scope,MplsDetails mplsDetails){
		if(mplsDetails.getVersionId()!=null && mplsDetails.getPeTerminatedDeviceId()!=null ){
			TelecomNodeBean<?> node =  UcmdbServiceProvider.getInstance().getVersionService().getTelecomNode(mplsDetails.getVersionId(), mplsDetails.getPeTerminatedDeviceId());
			if(node!=null)
				return node.getElementName();
		}
		return null;
	}*/

	public String getPeRouterName(FieldCalculationScope scope,MplsDetails mplsDetails){
		if(mplsDetails.getVersionId()!=null && mplsDetails.getPeTerminatedDeviceId()!=null)
			return getNeName(mplsDetails.getVersionId(), mplsDetails.getPeTerminatedDeviceId(), PossibleNodeType.Router);
		return null;
	}
	
	public String getCustomerName(FieldCalculationScope scope, MplsDetails mplsDetails) {
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCustomerName(mplsDetails);
	}
	
	public Boolean getCustomerHasSla(FieldCalculationScope scope, MplsDetails mplsDetails) {
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCustomerHasSla(mplsDetails);
	}

	public String getMonitored(FieldCalculationScope scope, MplsDetails mplsDetails) {

		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), mplsDetails.getCeId()));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_ATTIBUTE_MONITORED);
	}

	public String getDeviceSerialNo(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), mplsDetails.getCeId()));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.SERIAL_NUMBER);
	}

	public String getSnmpRead(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), mplsDetails.getCeId()));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_READ_COMMUNITY);
	}

	public String getSnmpWrite(FieldCalculationScope scope, MplsDetails mplsDetails) {

		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), mplsDetails.getCeId()));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_WRITE_COMMUNITY);
	}

	public String getSnmpVersion(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), mplsDetails.getCeId()));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_ATTIBUTE_SNMP_VERSION);
	}

	public String getIOSVersion(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), mplsDetails.getCeId()));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.SOFTWARE_VERSION);
	}

	public String getCustomerSiteContact(FieldCalculationScope scope, MplsDetails mplsDetails) {

		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), getSiteId(mplsDetails)));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NAME);
	}

	public String getCustomerSiteContact1(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), getSiteId(mplsDetails)));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NAME);
	}

	public String getCustomerSiteContact2(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), getSiteId(mplsDetails)));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NAME);
	}

	public String getCustomerContactNO(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), getSiteId(mplsDetails)));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_SITE_MAIN_CONTACT_NO);
	}

	public String getCustomerContactNO1(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), getSiteId(mplsDetails)));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT1_NO);
	}

	public String getCustomerContactNO2(FieldCalculationScope scope, MplsDetails mplsDetails) {
		Map<String, ElementAdditionalInfo> additionalInfo = UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().getElementAdditionalInfoByAttributeName(
						UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
								.getElementAdditionalInfo(mplsDetails.getVersionId(), getSiteId(mplsDetails)));
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.geElementAdditionalInfoValueByAttributeName(additionalInfo,
						CustomizableAttributesConstants.NE_SITE_AUXILIARY_CONTACT2_NO);
	}

	//Dot1QVlan
	public String getBusinessId(FieldCalculationScope scope, Dot1QVlan ent) {
		return ent.getCustomerVlan() + "";
	}

	/*public String getBusinessId(FieldCalculationScope scope, OspConnection ent) {
		TelecomNodeBean<?> node1 = UcmdbServiceProvider.getInstance().getVersionService().getTelecomNode(ent.getVersionId(), ent.getNodeId());
		String node1Name = node1!=null?node1.getElementName():"";
		TelecomNodeBean node2 = UcmdbServiceProvider.getInstance().getVersionService().getTelecomNode(ent.getVersionId(), ent.getNode2Id());
		String node2Name = node2!=null?node2.getElementName():"";
		String port1 =  getPortKey(ent.getVersionId(),ent.getElement1Id());
		String port2 =  getPortKey(ent.getVersionId(),ent.getElement2Id());
		return node1+"_"+port1+"_"+node2+"_"+port2;
	}*/

	private String getPortKey(String versionId, String portId) {

		NodeInterfaceBean port1 = UcmdbServiceProvider.getInstance().getVersionService().getNodeInterfaceBean(versionId, portId);
		if(port1!=null)
			return port1.getKey();
		MdfPort mdfPort1 = UcmdbServiceProvider.getInstance().getVersionService().getMdfPort(versionId, portId);
		if(mdfPort1!=null)
			return mdfPort1.getKey();
		OdfPort odfPort1 = UcmdbServiceProvider.getInstance().getVersionService().getOdfPort(versionId, portId);
		if(odfPort1!=null)
			return odfPort1.getKey();
		return "";
	}


	public String getServiceType(FieldCalculationScope scope, Dot1QVlan ent) {
		return ent.getServiceType().name();
	}

	public String getCustomerName(FieldCalculationScope scope, Dot1QVlan dot1qVlan) {
		return UcmdbServiceProvider.getInstance().getDot1QVlanService().getCustomerName(dot1qVlan);
	}

	public String getBandwidthName(FieldCalculationScope scope, Dot1QVlan dot1qVlan) {
		return UcmdbServiceProvider.getInstance().getDot1QVlanService().getBandwidthName(dot1qVlan);
	}

	public String getServiceAccountName(FieldCalculationScope scope, Dot1QVlan dot1qVlan) {
		return UcmdbServiceProvider.getInstance().getDot1QVlanService().getServiceAccountName(dot1qVlan);
	}

	public String getActivationStatus(FieldCalculationScope scope, Dot1QVlan ent) {
		return ent.getActivationStatus().name();
	}

	public String getFarEndSite(FieldCalculationScope scope, Idu idu) {
		return UcmdbServiceProvider.getInstance().getIduService().getFarEndSite(idu.getId());
	}
	
	//HqCeRelation
	public String getNetStatusName(FieldCalculationScope scope, HqCeRelation ent) {
		if(ent.getNetStatus() == null) return null;
		return ent.getNetStatus();
	}
	
	public String getHqName(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
		return getNeName(hqCeRelation.getVersionId(), hqCeRelation.getHqId(), hqCeRelation.getHqType());
	}
	
	@SuppressWarnings("rawtypes")
	public String getBusinessId(FieldCalculationScope scope, HqCeRelation hqCeRelation){
		if(hqCeRelation == null) return null;
		InvNetworkElement hq = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(hqCeRelation.getHqId());
		
		InvNetworkElement ce = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(hqCeRelation.getCeId());
		if(hq == null || ce == null)
			return null;
		return hq.getNodeType()+"_"+hq.getNodeName()+"_"+ce.getNodeType()+"_"+ce.getNodeName();
	}
	
	public String getCeName(FieldCalculationScope scope, HqCeRelation hqCeRelation){
		return getNeName(hqCeRelation.getVersionId(), hqCeRelation.getCeId(), hqCeRelation.getCeType());
	}
	
	public String getHqID(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
		return getNeID(hqCeRelation.getVersionId(), hqCeRelation.getHqId(), hqCeRelation.getHqType());
	}

	public String getCeID(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
		return getNeID(hqCeRelation.getVersionId(), hqCeRelation.getCeId(), hqCeRelation.getCeType());
	}
	
	public String getHqVendor(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
		return getNeVendor(hqCeRelation.getVersionId(), hqCeRelation.getHqId(), hqCeRelation.getHqType());
	}
	
	public String getCeVendor(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
		return getNeVendor(hqCeRelation.getVersionId(), hqCeRelation.getCeId(), hqCeRelation.getCeType());
	}
	
	public String getCeLoopBackIp(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
	    return getNeLoopBackIp(scope,
	            hqCeRelation.getVersionId(),
	            hqCeRelation.getCeId());
	}

	public String getHqLoopBackIp(FieldCalculationScope scope, HqCeRelation hqCeRelation) {
	    return getNeLoopBackIp(scope,
	            hqCeRelation.getVersionId(),
	            hqCeRelation.getHqId());
	}

	public String getNeLoopBackIp(FieldCalculationScope scope, String versionId, String neId) {

	    if (scope == null || neId == null || versionId == null) {
	        return "";
	    }

	    String key = "IP_DETAILS_" + versionId + "_" + neId;

	    @SuppressWarnings("unchecked")
	    Collection<IpDataDetails> ipDetails =
	            scope.getMemorized(Collection.class, key);

	    if (ipDetails == null || ipDetails.isEmpty()) {
	        return "";
	    }

	    return ipDetails.stream()
	            .filter(ip -> CustomNeInterfaceDetails.INTERFACE_NAME_LOOPBACK0
	                    .equalsIgnoreCase(ip.getInterfaceName()))
	            .map(ip -> ip.getIpData().getIpAddress())
	            .findFirst()
	            .orElse("");
	}

	public String getMonitored(FieldCalculationScope scope, HqCeRelation hqCeRelation) {

	    if (hqCeRelation == null || scope == null) {
	        return "";
	    }

	    String key = "EAI_MONITORED_" + hqCeRelation.getCeId();

	    @SuppressWarnings("unchecked")
	    Collection<ElementAdditionalInfo> infos =
	            scope.getMemorized(Collection.class, key);

	    if (infos == null || infos.isEmpty()) {
	        return "";
	    }

	    for (ElementAdditionalInfo eai : infos) {
	        if (eai != null
	                && eai.getAttribute() != null
	                && eai.getAttribute().contains("Monitored")) {
	            return eai.getValue() != null ? eai.getValue() : "";
	        }
	    }

	    return "";
	}



	//ELineLogicalCircuit
	public String getTunnelStartNode(FieldCalculationScope scope, ELineLogicalCircuit eLineLogicalCircuit) {
		return getNeName(eLineLogicalCircuit.getVersionId(), eLineLogicalCircuit.getStartNodeId(),
				eLineLogicalCircuit.getStartNodeType());
	}

	public String getTunnelEndNode(FieldCalculationScope scope, ELineLogicalCircuit eLineLogicalCircuit) {
		return getNeName(eLineLogicalCircuit.getVersionId(), eLineLogicalCircuit.getEndNodeId(),
				eLineLogicalCircuit.getEndNodeType());
	}
	
	public String getTunnelStartNodeInInterfaceCaption(FieldCalculationScope scope,
			ELineLogicalCircuit eLineLogicalCircuit) {
		return getInterfaceCaptionByKey(eLineLogicalCircuit.getVersionId(), eLineLogicalCircuit.getStartNodeId(),
				eLineLogicalCircuit.getStartNodeType(), eLineLogicalCircuit.getInInterface());
	}

	public String getTunnelEndNodeOutInterfaceCaption(FieldCalculationScope scope,
			ELineLogicalCircuit eLineLogicalCircuit) {
		return getInterfaceCaptionByKey(eLineLogicalCircuit.getVersionId(), eLineLogicalCircuit.getEndNodeId(),
				eLineLogicalCircuit.getEndNodeType(), eLineLogicalCircuit.getOutInterface());
	}

	public String getTunnelServiceTypeId(FieldCalculationScope scope, ELineLogicalCircuit eLineLogicalCircuit) {
		AbstractCircuitType serviceType=null;
		if(eLineLogicalCircuit != null && eLineLogicalCircuit.getServiceTypeId() != null) {
			serviceType = UcmdbServiceProvider.getInstance().getAbstractCircuitTypeService()
					.loadById(eLineLogicalCircuit.getServiceTypeId());
		}

  		if(serviceType!=null)
  			return serviceType.getValue();
  		return"";
	}
	//ConfiguredRing
	public String getConfiguredRingNumberOfNes(FieldCalculationScope scope, ConfiguredRing configuredRing) {
		List<RingNE> ringNEs = new ArrayList<RingNE>();
		if(configuredRing != null && configuredRing.getObjectId() != null) {
			ringNEs = UcmdbServiceProvider.getInstance().getRingNEService().
					findAnyMatching(QRingNE.ringNE.ringId.eq(configuredRing.getObjectId()));
		}
  		if(ringNEs==null)
  			return "0";
 		return ringNEs.size()+"";
	}
	 
	//Subscriber
	public String getServiceType(FieldCalculationScope scope, Subscriber subscriber) {
		 		if(subscriber.getServiceTypeId()==null)
				return null;
				ServiceTypeConfiguration serviceTypeConfiguration=null;
				if(subscriber != null && subscriber.getServiceTypeId() != null) {
					serviceTypeConfiguration = UcmdbServiceProvider.getInstance()
							.getServiceTypeConfigurationService().loadById(subscriber.getServiceTypeId());
				}
		
			if(serviceTypeConfiguration==null)
					return null;
		
			return serviceTypeConfiguration.getServiceType();
		
	}

	public String getClassOfService(FieldCalculationScope scope, Subscriber subscriber) {
		if(subscriber.getServiceTypeId()==null)
			return null;
			ServiceTypeConfiguration serviceTypeConfiguration=null;
			if(subscriber != null && subscriber.getServiceTypeId() != null) {
				serviceTypeConfiguration = UcmdbServiceProvider.getInstance()
						.getServiceTypeConfigurationService().loadById(subscriber.getServiceTypeId());
			}
	
		if(serviceTypeConfiguration==null)
				return null;

	    return serviceTypeConfiguration.getClassOfService();
	   
	}


	public String getServiceProfile(FieldCalculationScope scope, Subscriber subscriber) {
	    if (subscriber.getServiceProfileId() == null)
	        return null;

	    FixedLineDataServiceProfile fixedLineDataServiceProfile = null;
	    	 fixedLineDataServiceProfile = UcmdbServiceProvider.getInstance()
		        		.getFixedLineDataServiceProfileService().loadById(subscriber.getServiceProfileId());
	   

	    if (fixedLineDataServiceProfile == null)
	        return null;

	    return fixedLineDataServiceProfile.getProfileName();
	   
	}


	public Float getServiceProfileRate(FieldCalculationScope scope, Subscriber subscriber) {
	    if (subscriber.getServiceProfileId() == null)
	        return null;

	    FixedLineDataServiceProfile fixedLineDataServiceProfile = null;
	    fixedLineDataServiceProfile = UcmdbServiceProvider.getInstance()
        		.getFixedLineDataServiceProfileService().loadById(subscriber.getServiceProfileId());

	    if (fixedLineDataServiceProfile == null)
	        return null;

	    return fixedLineDataServiceProfile.getDownstreamMaximumRate() / 1024;
	   
	}


	public String getServiceProfile2(FieldCalculationScope scope, Subscriber subscriber) {
	    if (subscriber.getServiceProfileId2() == null)
	        return null;
	    FixedLineDataServiceProfile fixedLineDataServiceProfile = null;
	    fixedLineDataServiceProfile = UcmdbServiceProvider.getInstance()
        		.getFixedLineDataServiceProfileService().loadById(subscriber.getServiceProfileId2());

	    if (fixedLineDataServiceProfile == null)
	        return null;

	    return fixedLineDataServiceProfile.getProfileName();
	   
	}


	@SuppressWarnings("rawtypes")
	private String getNeName(String versionId, String neId, PossibleNodeType neType) {
	    String nodeName = UcmdbServiceProvider.getInstance()
	            .getInvNetworkElementService()
	            .loadById(neId)
	            .getNodeName();

	    return nodeName != null ? nodeName : "";
	}


	@SuppressWarnings("rawtypes")
	private String getNeObjectId(String versionId, String neId, PossibleNodeType neType) {
		String objectId = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(neId).getObjectId();
		return objectId != null ? objectId : "";
		}
	
	private String getInterfaceCaptionByKey(String versionId, String neId, PossibleNodeType neType,String interfaceKey){
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().findByObjectIdAndNodeType(neId, neType, versionId);
		String nInterfaceCaption = null;
		if(invNetworkElement != null){
			NodeInterfaceBean  nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(invNetworkElement, interfaceKey);	
			if(nodeInterfaceBean!=null) {
				nInterfaceCaption = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getPortCaption(nodeInterfaceBean.getNode(), nodeInterfaceBean.getNodeInterface(),null);
			}
			return nInterfaceCaption;
		}
		return null;
	}

	
	@SuppressWarnings("rawtypes")
	private String getNeID(String versionId, String neId, PossibleNodeType neType) {
		if(neId == null) return null;
		InvNetworkElement element = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(neId);
		if(element != null)
			return element.getObjectId();
		return null;
	}

	@SuppressWarnings("rawtypes")
	private String getNeVendor(String versionId, String neId, PossibleNodeType neType) {
		InvNetworkElement invNetworkElement = null;
		if(neId == null) return null;
		invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(neId);
		String manufacturer = null;
		if(invNetworkElement != null) {
			manufacturer = invNetworkElement.getManufacturer();
		}
		if (manufacturer != null)
			return manufacturer;
		return null;
	}
	
	
	
	
	//
	// NodeShelf
	//
	public String getShelfParentSiteName(FieldCalculationScope scope, NodeShelf ent) {
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteName();
	}

	public String getShelfManufacturerName(FieldCalculationScope scope, NodeShelf ent) { 
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getManufacturer();
	}
	
	
	public String getShelfParentSiteObjectId(FieldCalculationScope scope, NodeShelf ent) { 
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteObjectId();
	}
	public String getShelfParentSiteId(FieldCalculationScope scope, NodeShelf ent) { 
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteId();
	}
	
	public String getParentNodeName(FieldCalculationScope scope, NodeShelf ent) {
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getNodeName();
	}

	public String getParentNodeType(FieldCalculationScope scope, NodeShelf ent) {
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getNodeType().toString();
	}

	public String getBusinessId(FieldCalculationScope scope, NodeShelf ent) {
		try {
			
			if(ent == null)
				return null;
			NodeCabinet nodeCabinet = null;
			nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
			if(nodeCabinet == null) return null;
			InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
					.getInvNetworkElementService().loadById(nodeCabinet.getNodeId());
			if(invNetworkElement == null) return null;
			return invNetworkElement.getObjectId()+"/c" + nodeCabinet.getCabinetIndex()+"/sh" + ent.getShelfIndex();
		
		} catch (Exception e) {
			getLogger().error("Error in getBusinessId for NodeShelf", e);
			return null ;
		}
	}
	
	public String getCabinetTypeCode(FieldCalculationScope scope, NodeShelf ent) {
		if(ent == null)
			return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(ent.getCabinet());
		if(nodeCabinet == null) return null;
		CabinetType cabinetType = UcmdbServiceProvider.getInstance().getCabinetTypeService().loadById(nodeCabinet.getCabinetType());
		if(cabinetType == null) return null;
		return cabinetType.getCabinetTypeCode();
	}
	
	public String getShelfTypeCode(FieldCalculationScope scope, NodeShelf ent) {
		try {
			if(ent == null)
				return null;
			List<ShelfType> shelfTypes = UcmdbServiceProvider.getInstance().getShelfTypeService()
					.findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(ent.getShelfType()));
			return shelfTypes.get(0).getShelfTypeCode();
		} catch (Exception e) {
			getLogger().error("Error in getShelfTypeCode for NodeShelf", e);
			return null ;
		}
	}
	
	//NodeCabinet
	
	public String getParentNodeName(FieldCalculationScope scope, NodeCabinet ent) {
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getNodeName();
	}

	public String getParentNodeType(FieldCalculationScope scope, NodeCabinet ent) {
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getNodeType().toString();

	}
	
	public String getBusinessId(FieldCalculationScope scope, NodeCabinet ent) { 	
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getObjectId()+"/c" + ent.getCabinetIndex();
	}
	public String getParentNodeObjectId(FieldCalculationScope scope, NodeCabinet ent) { 	
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getObjectId();
	}
	
	public String getCabinetParentSiteName(FieldCalculationScope scope, NodeCabinet ent) { 
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteName();
	}
	
	public String getCabinetParentSiteId(FieldCalculationScope scope, NodeCabinet ent) { 
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteId();
	}
	
	public String getCabinetParentSiteObjectId(FieldCalculationScope scope, NodeCabinet ent) { 
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteObjectId();
	}

	public String getCabinetVendorName(FieldCalculationScope scope, NodeCabinet ent) { 
		if(ent.getNodeId()==null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
				getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getManufacturer();
	}
	
	public String getCabinetTypeCode(FieldCalculationScope scope, NodeCabinet ent) {
		if(ent.getNodeId()==null)
			return null;
		CabinetType cabinetType = UcmdbServiceProvider.getInstance().getCabinetTypeService().loadById(ent.getCabinetType());
		if(cabinetType == null) return null;
		return cabinetType.getCabinetTypeCode();
	}
	// BTS
	public String getParentBsc(FieldCalculationScope scope, Bts bts) {

		return "";
	}

	public String getOamIp(FieldCalculationScope scope, NepObject ent) {
		if (!(ent instanceof TelecomNodeBean<?>))
			return null;

		LogicalInterface oampInterface = UcmdbServiceProvider.getInstance().getVersionService()
				.getOamInterface(((NptObjectEntry) ent).getID_NPT());

		if (oampInterface != null && oampInterface.getIpData() != null)

			return UcmdbServiceProvider.getInstance().getIpDataService().loadById(oampInterface.getIpData())
					.getIpAddress();

		return "";
	}

	public String getRanType(FieldCalculationScope scope, NepObject ent) {

		if (ent instanceof Role2G)
			return PossibleNodeType.Role2G.toString();

		if (ent instanceof Bts)
			return PossibleNodeType.BTS.toString();

		if (ent instanceof Role3G)
			return PossibleNodeType.Role3G.toString();

		if (ent instanceof NodeB)
			return PossibleNodeType.NodeB.toString();

		if (ent instanceof Role4G)
			return PossibleNodeType.Role4G.toString();

		if (ent instanceof ENodeB)
			return PossibleNodeType.eNodeB.toString();
		return null;
	}
	
	
	//
	// NodeBoard
	//
	
	public String getParentShelfName(FieldCalculationScope scope, NodeBoard ent) { 

		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		NodeShelf nodeShelf = null;
		if(nodeSlot != null) {
			nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		}
		if(nodeShelf == null) return null;
		return nodeShelf.getShelfIndex()+"";
	}
	

	public String getBoardParentSiteName(FieldCalculationScope scope, NodeBoard ent) { 
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteName();
	}
	

	public String getBoardParentSiteObjectId(FieldCalculationScope scope, NodeBoard ent) { 
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteObjectId();
	}
	
	public String getBoardParentSiteId(FieldCalculationScope scope, NodeBoard ent) { 
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getSiteId();
	}
	public String getParentNodeName(FieldCalculationScope scope, NodeBoard ent) {
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getNodeName();
	}

	public String getParentNodeType(FieldCalculationScope scope, NodeBoard ent) {
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getNodeType().toString();
	}

	public String getSlot(FieldCalculationScope scope, NodeBoard ent) {
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		return nodeSlot.getSlotIndex()+"";
	}

	public String getBusinessId(FieldCalculationScope scope, NodeBoard ent) {
		NodeSlot nodeSlot = null;
		if(ent==null)
			return null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		NodeShelf nodeShelf = null;
		if(nodeSlot != null) {
			nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		}
		if(nodeShelf == null) return null;
		NodeCabinet nodeCabinet = null;
		nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(nodeShelf.getCabinet());
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getObjectId()
				+"/c"+nodeCabinet.getCabinetIndex()
				+"/sh"+nodeShelf.getShelfIndex()+"/s"+nodeSlot.getSlotIndex()
				+"/sb"+ent.getBoardIndexOnSlot();
	}

	public String getBoardManufacturerName(FieldCalculationScope scope, NodeBoard ent) {
		NodeSlot nodeSlot = null;
		if(ent != null && ent.getSlotId() != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(ent.getSlotId());
		}
		if(nodeSlot == null) return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(nodeSlot.getNodeId());
		if(invNetworkElement == null) return null;
		return invNetworkElement.getManufacturer();
	}
	public String getBoardTypeCode(FieldCalculationScope scope, NodeBoard ent) {
		if(ent == null || ent.getBoardTypeCode() == null) return null;
		String boardTypeCode = ent.getBoardTypeCode();
		return boardTypeCode;
	}
	
	public String getSerialNumber(FieldCalculationScope scope, NodeBoard ent) {
		if(ent == null || ent.getBoardSerialNumber() == null) return null;
		return ent.getBoardSerialNumber();
	}
	// Mdf
	public Integer getMDFMaxPortCount(FieldCalculationScope scope, Mdf ent) {
		return null;
	}

	@SuppressWarnings("rawtypes")
	public String getMDFParentName(FieldCalculationScope scope, Mdf ent) {

		return null;
	}

	public Integer getODFMaxPortCount(FieldCalculationScope scope, Odf ent) {
		return null;
	}

	@SuppressWarnings("rawtypes")
	public String getODFParentName(FieldCalculationScope scope, Odf ent) {

		return null;
	}

	public String getParentRnc(FieldCalculationScope scope, NodeB nodeB) {
		Rnc rnc = null;
		if(nodeB == null || nodeB.getRncID() == null)
			return null;
		String versionId = nodeB.getVersionId();
		String rncId = nodeB.getRnc();
		if(rncId != null && versionId != null)
			rnc = UcmdbServiceProvider.getInstance().getRncService()
			.findAnyMatching(QRnc.rnc.versionId.eq(versionId).and(QRnc.rnc.id.eq(rncId)))
			.stream()
			.findFirst()
			.orElse(null);
			
		if(rnc!=null)
			return rnc.getNptName();

		return "";
	}

	public String getFoCableManufacturerName(FieldCalculationScope scope, FoCable ent) {
		return null;
	}

	public String getCopperCableManufacturerName(FieldCalculationScope scope, CopperCable ent) {
		return null;
	}

	public String getCombinerManufacturerName(FieldCalculationScope scope, Combiner ent) {
		if(ent.getType()==null)
			return null;
		return UcmdbServiceProvider.getInstance().getCombinerTypeService().loadById(ent.getType()).getManufacturerName();
	}

	public String getSplitterManufacturerName(FieldCalculationScope scope, Splitter ent) {
		if(ent.getType()==null)
			return null;
		return UcmdbServiceProvider.getInstance().getSplitterTypeService().loadById(ent.getType())
				.getManufacturerName();
	}

	public String getTmaManufacturerName(FieldCalculationScope scope, Tma ent) {
		if(ent.getType()==null)
			return null;
		return UcmdbServiceProvider.getInstance().getTmaTypeService().loadById(ent.getType()).getManufacturerName();
	}
	
	public String getTmbManufacturerName(FieldCalculationScope scope, Tmb ent) {
		if(ent.getType()==null)
			return null;
		
		return UcmdbServiceProvider.getInstance().getTmbTypeService().loadById(ent.getType()).getManufacturerName();
	}


	public String getFeederManufacturerName(FieldCalculationScope scope, Feeder ent) {
		if(ent.getType()==null)
			return null;
		
		return UcmdbServiceProvider.getInstance().getFeederTypeService().loadById(ent.getType()).getManufacturerName();
	}
	
	public String getRepeaterManufacturerName(FieldCalculationScope scope, Repeater ent) {
		return null;
	}


	public String getAntennaArmManufacturerName(FieldCalculationScope scope, AntennaArm ent) {
		if(ent.getAntennaArmType()==null)
			return null;
		return UcmdbServiceProvider.getInstance().getAntennaArmTypeService().loadById(ent.getAntennaArmType()).getManufacturerName();
	}

	// RadioAntenna
	public String getRadioAntennaManufacturerName(FieldCalculationScope scope, RadioAntenna ent) {
		if(ent.getRadioAntennaType()==null)
			return null;
		
		return UcmdbServiceProvider.getInstance().getRadioAntennaTypeService().loadById(ent.getRadioAntennaType()).getManufacturerName();
	}
	
	public String getRadioAntennaTypeName(FieldCalculationScope scope, RadioAntenna ent) {
		if(ent == null || ent.getRadioAntennaType() == null) return null;
		return UcmdbServiceProvider.getInstance().getRadioAntennaTypeService().loadById(ent.getRadioAntennaType()).getName();
	}
	
	public String getRadioAntennaParent(FieldCalculationScope scope, RadioAntenna ent) {
		if(ent==null)
			return null;
		AntennaSupport antennaSupport = null;
		Site site = null;
		if(ent.getAntennaSupport()!=null) {
			antennaSupport = UcmdbServiceProvider.getInstance().getAntennaSupportService().loadById(ent.getAntennaSupport());
			if(antennaSupport != null) site = UcmdbServiceProvider.getInstance().getSiteService().loadById(antennaSupport.getSite());
		}
		if(site != null)
			return site.getName();
		site = UcmdbServiceProvider.getInstance().getSiteService().loadById(ent.getSite());
		return site.getName();
	}
	
	
	
	public String getPassiveNodeManufacturerName(FieldCalculationScope scope, PassiveNode ent) {
		return null;
	}
	
	//
	// NodeInterface
	//
	
	public Object getPortInterfaceName(FieldCalculationScope scope, NodeInterface ent) { 
		if(ent.getNodeId()==null)
			return null;
		NodeInterfaceBean nodeInterfaceBean = new NodeInterfaceBean(ent.getNodeId(), ent);
		return nodeInterfaceBean.toString();

	}
	
	public String getParentBoardName(FieldCalculationScope scope, NodeInterface ent) {

		if(ent == null || ent.getNodeBoardId()==null)
			return null;
		NodeBoard nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(ent.getNodeBoardId());
		if(nodeBoard == null) return null;
		BoardType boardType = null;
		if(nodeBoard != null && nodeBoard.getBoardTypeCode() != null && nodeBoard.getId() != null) {
			boardType = UcmdbServiceProvider.getInstance().getBoardTypeService().
					loadById(nodeBoard.getBoardTypeCode());
		}
		if(boardType == null) return null;
			return boardType.getBoardTypeCode();
		
	}

	public String getParentNodeName(FieldCalculationScope scope, NodeInterface ent) { 
		if(ent == null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
			
		return invNetworkElement.getNodeName();
	}
	public String getParentNodeType(FieldCalculationScope scope, NodeInterface ent) { 
		if(ent == null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
			
		return invNetworkElement.getNodeType().toString();
	}
	public String getParentSiteName(FieldCalculationScope scope, NodeInterface ent) {
		if(ent == null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
			
		return invNetworkElement.getSiteName();
	}

	
	public String getParentSiteObjectId(FieldCalculationScope scope, NodeInterface ent) { 
		if(ent == null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
			
		return invNetworkElement.getSiteObjectId();
	}
	public String getParentSiteId(FieldCalculationScope scope, NodeInterface ent) {
		if(ent == null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
			
		return invNetworkElement.getSiteId();
	}

	public String getBusinessId(FieldCalculationScope scope, NodeInterface ent) { 
		if(ent==null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
		NodeBoard nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(ent.getNodeBoardId());
		NodeSlot nodeSlot = null;
		NodeShelf nodeShelf = null;
		NodeCabinet nodeCabinet = null;
		if(nodeBoard != null) {
			nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(nodeBoard.getSlotId());
		}
		if(nodeSlot != null) {
			nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		}
		if(nodeShelf != null) {
			nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(nodeShelf.getCabinet());
		}
		return invNetworkElement.getObjectId()+"/c"+nodeCabinet.getCabinetIndex()+"/sh"+nodeShelf.getShelfIndex()
		+"/s"+nodeSlot.getSlotIndex()+"/sb"+nodeBoard.getBoardIndexOnSlot()+"/p"+ ent.getInterfaceIndex();
		
		
	}

	public Object isSfpdescription(FieldCalculationScope scope, NodeInterface ent) {
		return ent.getSfpDescription() != null;
	}

	public Object sfpdescriptionIsRemoved(FieldCalculationScope scope, NodeInterface ent) {
		return ent.getSfpDescription() == null && ent.getLastSfpdescription() != null;
	}

	public String getNodeInterfaceStatusName(FieldCalculationScope scope, NodeInterface ent) {

		if(ent == null || ent.getNodeId() == null)
			return null;
		InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance()
				.getInvNetworkElementService().loadById(ent.getNodeId());
		if(invNetworkElement == null) return null;
			
		return invNetworkElement.getNetStatusName();
	}


	// TransmissionLink
	/*public Object getTrLinkSite1(FieldCalculationScope scope, TransmissionLink transmissionLink) {
		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		InvNetworkElement invNetworkElement = null;
		PathMw pathMw = null;
		BsMw bsMw = null;
		Site site = null;
		if(transmissionLink.getNode1Id() != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(transmissionLink.getNode1Id());
		}
		if(invNetworkElement != null)
			return invNetworkElement.getSiteName();
		else if(transmissionLink.getPathMw() != null) {
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService().loadById(transmissionLink.getPathMw().getId());//getPathMw must add check TransmissionLink
			if(pathMw != null && pathMw.getBsMwByNodeidx1() != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
			}
		}
		if(bsMw != null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(bsMw.getLocation());
		}
		if(site != null) return site.getName();
		return null;
	}

	public Object getTrLinkSite2(FieldCalculationScope scope, TransmissionLink transmissionLink) {

		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		InvNetworkElement invNetworkElement = null;
		PathMw pathMw = null;
		BsMw bsMw = null;
		Site site = null;
		if(transmissionLink.getNode2Id() != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(transmissionLink.getNode2Id());
		}
		if(invNetworkElement != null)
			return invNetworkElement.getSiteName();
		else if(transmissionLink.getPathMw() != null) {
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService().loadById(transmissionLink.getPathMw().getId());
			if(pathMw != null && pathMw.getBsMwByNodeidx2() != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx2());
			}
		}
		if(bsMw != null) {
			site = UcmdbServiceProvider.getInstance().getSiteService().loadById(bsMw.getLocation());
		}
		if(site != null) return site.getName();
		
		return null;
	}

	public Object getTrLinkNode1(FieldCalculationScope scope, TransmissionLink transmissionLink) {

		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		InvNetworkElement invNetworkElement = null;
		
		if(transmissionLink.getNode1Id() != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(transmissionLink.getNode1Id());
		}
		if(invNetworkElement != null) return invNetworkElement.getNodeName();
		return null;
	}

	public Object getTrLinkNode2(FieldCalculationScope scope, TransmissionLink transmissionLink) {

		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		InvNetworkElement invNetworkElement = null;
		
		if(transmissionLink.getNode2Id() != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(transmissionLink.getNode2Id());
		}
		if(invNetworkElement != null) return invNetworkElement.getNodeName();
		return null;
	}*/

	/*public Object getTrLinkBoard1(FieldCalculationScope scope, TransmissionLink transmissionLink) {
		
		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		LevelXLink levelXLink = null;
		if(transmissionLink != null && transmissionLink.getLevelxlink() != null) {
			levelXLink = UcmdbServiceProvider.getInstance().getLevelXLinkService().loadById(transmissionLink.getLevelxlink());
		}
		TransmissionLink link = null;
		InvNetworkElement invNetworkElement = null;
		if(levelXLink != null)
		link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTrLink(levelXLink, transmissionLink.getId());
		if(link != null && link.getNodeInterface1Id() != null) {
			//return NepServices.getPhyInfoService().getBoardCaption(link.getNode1(), link.getNodeInterface1().getBoardBean().getKey());
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(link.getNodeInterface1Id());
			if(invNetworkElement != null) {
				return invNetworkElement.getTypeName();
			}
		}
			
		return null;
	}*/
	
	/*public Object getTrLinkBoard2(FieldCalculationScope scope, TransmissionLink transmissionLink) {
		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		LevelXLink levelXLink = null;
		if(transmissionLink != null && transmissionLink.getLevelxlink() != null) {
			levelXLink = UcmdbServiceProvider.getInstance().getLevelXLinkService().loadById(transmissionLink.getLevelxlink());
		}
		TransmissionLink link = null;
		InvNetworkElement invNetworkElement = null;
		if(levelXLink != null)
		link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTrLink(levelXLink, transmissionLink.getId());
		if(link != null && link.getNodeInterface2Id() != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(link.getNodeInterface2Id());
			if(invNetworkElement != null) {
				return invNetworkElement.getTypeName();
			}
		}
			
		return null;
	}*/

	/*public Object getTrLinkPort1(FieldCalculationScope scope, TransmissionLink transmissionLink) {
		if(transmissionLink == null || transmissionLink.getId() == null) return null;
	
		LevelXLink levelXLink = null;
		if(transmissionLink.getLevelxlink() != null) {
			levelXLink = UcmdbServiceProvider.getInstance().getLevelXLinkService().loadById(transmissionLink.getLevelxlink());
		}
		TransmissionLink link = null;
		if(levelXLink != null)
		link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTrLink(levelXLink, transmissionLink.getId());
		NodeInterface interface1 = null;
		if(link != null && link.getNodeInterface1Id() != null) {
			interface1 = UcmdbServiceProvider.getInstance().getNodeInterfaceService().loadById(link.getNodeInterface1Id());
		}
		if(interface1 != null) return interface1.getInterfaceName();
		return null;
	}*/

	/*public Object getTrLinkPort2(FieldCalculationScope scope, TransmissionLink transmissionLink) {
		if(transmissionLink == null || transmissionLink.getId() == null) return null;
		
		LevelXLink levelXLink = null;
		if(transmissionLink.getLevelxlink() != null) {
			levelXLink = UcmdbServiceProvider.getInstance().getLevelXLinkService().loadById(transmissionLink.getLevelxlink());
		}
		TransmissionLink link = null;
		if(levelXLink != null)
		link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTrLink(levelXLink, transmissionLink.getId());
		NodeInterface interface2 = null;
		if(link != null && link.getNodeInterface2Id() != null) {
			interface2 = UcmdbServiceProvider.getInstance().getNodeInterfaceService().loadById(link.getNodeInterface2Id());
		}
		if(interface2 != null) return interface2.getInterfaceName();
		return null;
	}*/

	/*public Object getPathMwAntenna1(FieldCalculationScope scope, TransmissionLink ent) {
		PathMw pathMw = null;
		BsMw bsMw = null;
		Antenna antenna = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			Antennacfg antennacfg = null;
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null)
				antennacfg = bsMw.getAntennacfg1();
			}
			if(antennacfg != null && antennacfg.getAntenna() != null)
				antenna = UcmdbServiceProvider.getInstance().getAntennaService().loadById(antennacfg.getAntenna());
			if(antenna != null)
				return antenna.getDevname();
			
		}
		return null;
	}*/
	
	public Object getPathMwAntenna2(FieldCalculationScope scope, TransmissionLink ent) {

	    if (scope == null || ent == null || ent.getPathMw() == null) {
	        return "";
	    }

	    String bsMwId = ent.getPathMw().getBsMwByNodeidx2();
	    if (bsMwId == null) {
	        return "";
	    }

	    // Global anti-recursion
	    String guardKey = "PATH_MW_ANTENNA2_GUARD_" + bsMwId;
	    if (Boolean.TRUE.equals(scope.getMemorized(Boolean.class, guardKey))) {
	        return "";
	    }
	    scope.memorize(guardKey, Boolean.TRUE);

	    BsMw bsMw = UcmdbServiceProvider.getInstance()
	            .getBsMwService()
	            .loadById(bsMwId);

	    if (bsMw == null) {
	        return "";
	    }

	    // Antennacfg cache
	    String cacheKey = "ANTENNACFG_" + bsMwId;

	    List<Antennacfg> antennacfgs =
	            scope.getMemorized(List.class, cacheKey);

	    if (antennacfgs == null) {
	        // DB access lock (prevents looping)
	        scope.memorize(cacheKey, java.util.Collections.emptyList());

	        antennacfgs = UcmdbServiceProvider.getInstance()
	                .getAntennacfgService()
	                .findAnyMatching(
	                        QAntennacfg.antennacfg.bsMw.eq(bsMwId)
	                );

	        scope.memorize(cacheKey, antennacfgs);
	    }

	    if (antennacfgs == null || antennacfgs.isEmpty()) {
	        return "";
	    }

	    // Antenna selection (~1)
	    Antennacfg antennacfg = null;
	    String tag = "~1";

	    for (Antennacfg cfg : antennacfgs) {
	        if (cfg.getCellname() != null && cfg.getCellname().endsWith(tag)) {
	            antennacfg = cfg;
	            break;
	        }
	    }

	    if (antennacfg == null) {
	        return "";
	    }

	    // Antenna charging (protected)
	    String antennaKey = "ANTENNA_" + antennacfg.getAntenna();
	    Antenna antenna = scope.getMemorized(Antenna.class, antennaKey);

	    if (antenna == null && antennacfg.getAntenna() != null) {
	        scope.memorize(antennaKey, null); 

	        antenna = UcmdbServiceProvider.getInstance()
	                .getAntennaService()
	                .loadById(antennacfg.getAntenna());

	        scope.memorize(antennaKey, antenna);
	    }

	    if (antenna != null) {
	        return antenna.getDevname();
	    }

	    return "";
	}

	/*public Object  getPathMwAntennaHeight1(FieldCalculationScope scope, TransmissionLink ent)
	{
		if(ent.getPathMw() != null)
		{
			Antennacfg antennacfg = ent.getPathMw().getBsMwByNodeidx1().getAntennacfg1();
			if(antennacfg != null)
				return antennacfg.getAntheight();
			
		}
		return null;
	}

	public Object getPathMwAntenna2(FieldCalculationScope scope, TransmissionLink ent) {

		PathMw pathMw = null;
		BsMw bsMw = null;
		Antenna antenna = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx2.eq(ent.getPathMw().getBsMwByNodeidx2()))
					.stream().findFirst().orElse(null);
			Antennacfg antennacfg = null;
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx2());
				if(bsMw != null)
				antennacfg = bsMw.getAntennacfg1();
			}
			if(antennacfg != null && antennacfg.getAntenna() != null)
				antenna = UcmdbServiceProvider.getInstance().getAntennaService().loadById(antennacfg.getAntenna());
			if(antenna != null)
				return antenna.getDevname();
			
		}
		return null;
	}*/

	/*public Object getPathMwAntennaHeight1(FieldCalculationScope scope, TransmissionLink ent) {
		PathMw pathMw = null;
		BsMw bsMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			Antennacfg antennacfg = null;
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());*/
//				if(bsMw != null)
//				antennacfg = bsMw.getAntennacfg1();
			/*}
			
			if(antennacfg != null && antennacfg.getAntheight() != null) return antennacfg.getAntheight();
		}
		
		return null;
	}*/

	/*public Object getPathMwAntennaHeight2(FieldCalculationScope scope, TransmissionLink ent) {
		PathMw pathMw = null;
		BsMw bsMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx2.eq(ent.getPathMw().getBsMwByNodeidx2()))
					.stream().findFirst().orElse(null);
			Antennacfg antennacfg = null;
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx2());*/
//				if(bsMw != null)
//				antennacfg = bsMw.getAntennacfg1();
			/*}
			
			if(antennacfg != null && antennacfg.getAntheight() != null) return antennacfg.getAntheight();
		}
		
		return null;
	}*/

	/*public Object isTrLinkConfigured(FieldCalculationScope scope, TransmissionLink ent) {
		if(ent == null || ent.getId() == null) return null;
		LevelXLink levelXLink = null;
		if(ent.getLevelxlink() != null) {
			levelXLink = UcmdbServiceProvider.getInstance().getLevelXLinkService().loadById(ent.getLevelxlink());
		}
		TransmissionLink link = null;
		if(levelXLink != null)
		link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getTrLink(levelXLink, ent.getId());
		if(link != null)
			return link.isConfigured();
		return false;

	}*/

	/*public Object getPathMwConfiguration(FieldCalculationScope scope, TransmissionLink ent) {
		if(ent.getPathMw() != null)
			return ent.getPathMw().getConfiguration() == null ? ChangeLogPreparationManager.WRONG_VALUE : ent.getPathMw().getConfiguration();
		return null;
	}*/

	/*public Object getPathMwEquipment1(FieldCalculationScope scope, TransmissionLink ent) {
		Equipment equipment = null;
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null && bsMw.getEquipment() != null)
				equipment = UcmdbServiceProvider.getInstance().getEquipmentService().loadById(bsMw.getEquipment());
			}
			
			if(equipment != null && equipment.getTransmissionLinkType() != null) {
				return equipment.getTransmissionLinkType().getName();
			}
		}
		return null;
	}

	public Object getPathMwEquipment2(FieldCalculationScope scope, TransmissionLink ent) {
		Equipment equipment = null;
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx2.eq(ent.getPathMw().getBsMwByNodeidx2()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx2());
				if(bsMw != null && bsMw.getEquipment() != null)
				equipment = UcmdbServiceProvider.getInstance().getEquipmentService().loadById(bsMw.getEquipment());
			}
			
			if(equipment != null && equipment.getTransmissionLinkType() != null) {
				return equipment.getTransmissionLinkType().getName();
			}
		}
		return null;
	}

	public Object getPathMwChanplan(FieldCalculationScope scope, TransmissionLink ent) {
		Chanplan chanplan = null;
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null && bsMw.getChanplan() != null)
					chanplan = UcmdbServiceProvider.getInstance().getChanplanService().loadById(bsMw.getChanplan());
			}
			
			if(chanplan != null) {
				return chanplan.getName();
			}
		}
		return null;
	}

	public Object getPathMwChannel(FieldCalculationScope scope, TransmissionLink ent) {
		List<Devtrx> devtrxs = new ArrayList<Devtrx>();
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null && bsMw.getChanplan() != null)
					devtrxs = UcmdbServiceProvider.getInstance().getDevtrxService()
					.findAnyMatching(QDevtrx.devtrx.bsMw.eq(bsMw.getId()));
				if(devtrxs != null) {
					Devtrx devTrx = getaDevtrx(1d,devtrxs);
					Channel channel = null;
					if(devTrx != null) {
						channel = UcmdbServiceProvider.getInstance().getChannelService().loadById(devTrx.getChannel());
						if(channel != null) return channel.getName();
					}
				}
			}
		}

		return null;
	}

	public Object getPathMwParity(FieldCalculationScope scope, TransmissionLink ent) {
		List<Devtrx> devtrxs = new ArrayList<Devtrx>();
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null && bsMw.getChanplan() != null)
					devtrxs = UcmdbServiceProvider.getInstance().getDevtrxService()
					.findAnyMatching(QDevtrx.devtrx.bsMw.eq(bsMw.getId()));
				if(devtrxs != null) {
					Devtrx devTrx = getaDevtrx(1d,devtrxs);
					if(devTrx != null) return devTrx.getChtype();
				}
			}
		}

		return null;
	}

	private Devtrx getaDevtrx(double chseq, List<Devtrx> devtrxes) {
	    if (devtrxes == null || devtrxes.isEmpty()) {
	        return null;
	    }

	    for (Devtrx temp : devtrxes) {
	        if (temp != null && temp.getChsequence() != null 
	                && temp.getChsequence().doubleValue() == chseq) {
	            return temp;
	        }
	    }

	    return null;
	}

	public Object getPathMwType(FieldCalculationScope scope, TransmissionLink ent) {
		if(ent.getPathMw() != null)
			return ent.getPathMw().getPathtype() == null ? ChangeLogPreparationManager.WRONG_VALUE : ent.getPathMw().getPathtype();
		return null;
	}

	public Object getPathMwPolarization(FieldCalculationScope scope, TransmissionLink ent) {
		
		List<Devtrx> devtrxs = new ArrayList<Devtrx>();
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null && bsMw.getChanplan() != null)
					devtrxs = UcmdbServiceProvider.getInstance().getDevtrxService()
					.findAnyMatching(QDevtrx.devtrx.bsMw.eq(bsMw.getId()));
				if(devtrxs != null) {
					Devtrx devTrx = getaDevtrx(1d,devtrxs);
					if(devTrx != null) return devTrx.getPolarisation();
				}
			}
		}
		return null;
		
	}

	public Object getPathMwPower1(FieldCalculationScope scope, TransmissionLink ent) {
		
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx1.eq(ent.getPathMw().getBsMwByNodeidx1()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx1());
				if(bsMw != null && bsMw.getPower() != null)
					return bsMw.getPower();
			}
		}
		return null;
	}

	public Object getPathMwPower2(FieldCalculationScope scope, TransmissionLink ent) {
		BsMw bsMw = null;
		PathMw pathMw = null;
		if(ent.getPathMw() != null)
		{
			pathMw = UcmdbServiceProvider.getInstance().getPathMwService()
					.findAnyMatching(QPathMw.pathMw.bsMwByNodeidx2.eq(ent.getPathMw().getBsMwByNodeidx2()))
					.stream().findFirst().orElse(null);
			
			if(pathMw != null) {
				bsMw = UcmdbServiceProvider.getInstance().getBsMwService().loadById(pathMw.getBsMwByNodeidx2());
				if(bsMw != null && bsMw.getPower() != null)
					return bsMw.getPower();
			}
		}
		return null;
	}

	public Object isPathMwConfigured(FieldCalculationScope scope, TransmissionLink ent) {
		if(ent.getPathMw() != null)
			return ent.getPathMw().getBsMwByNodeidx1() == null ? ChangeLogPreparationManager.WRONG_VALUE : ent.getPathMw().getIsMwConfigured();
		return null;
	}*/
	
	//	public Object getProtectionPorts(FieldCalculationScope scope, InterfaceProtection ent)
	//	{
	//		VersionService versionService = NepServices.getVersionService();
	//		versionService.getNodeInterfaceBean(nodeIntId)
	//
	//	}

	
	// NE
	public String getOperatorName(FieldCalculationScope scope, Node node) {
		if(node.getOperator()==null)
			return null ;
		Operator operator=UcmdbServiceProvider.getInstance().getOperatorService().loadById(node.getOperator()) ;
		if(operator!=null)
		return operator.getName();
		return "" ;
	}
	
	public String getTelNodeManufacturerName(FieldCalculationScope scope, Node ent) {
		if(!(ent instanceof TelecomNodeBean<?>))
			return null;
		
		TelecomNodeBean<?> node= (TelecomNodeBean<?>) ent;
		PossibleNodeType nodeType = node.getNeType();
		switch (nodeType) {
		case BTS:
			BtsType btsType = null;
			String btsTypeId = node.getCatalogType();
			if(btsTypeId != null) {
				btsType = UcmdbServiceProvider.getInstance().getBtsTypeService().loadById(btsTypeId);
			}
			if(btsType != null) return btsType.getManufacturerName();
			break;
		case NodeB:
			NodeBType nodeBType = null;
			String nodeBTypeId = node.getCatalogType();
			if(nodeBTypeId != null) {
				nodeBType = UcmdbServiceProvider.getInstance().getNodeBTypeService().loadById(nodeBTypeId);
			}
			if(nodeBType != null) return nodeBType.getManufacturerName();
			break;
			
		case eNodeB:
			ENodeBType eNodeBType = null;
			String eNodeBTypeId = node.getCatalogType();
			if(eNodeBTypeId != null) {
				eNodeBType = UcmdbServiceProvider.getInstance().geteNodeBTypeService().loadById(eNodeBTypeId);
			}
			if(eNodeBType != null) return eNodeBType.getManufacturerName();
			break;
			
		case MASK:
			MaskType maskType = null;
			String maskTypeId = node.getCatalogType();
			if(maskTypeId != null) {
				maskType = UcmdbServiceProvider.getInstance().getMaskTypeService().loadById(maskTypeId);
			}
			if(maskType != null) return maskType.getManufacturerName();
			break;
			
		case MFS:
			MfsType mfsType = null;
			String mfsTypeId = node.getCatalogType();
			if(mfsTypeId != null) {
				mfsType = UcmdbServiceProvider.getInstance().getMfsTypeService().loadById(mfsTypeId);
			}
			if(mfsType != null) return mfsType.getManufacturerName();
			break;
			
		case TRAU:
			TrauType trauType = null;
			String trauTypeId = node.getCatalogType();
			if(trauTypeId != null) {
				trauType = UcmdbServiceProvider.getInstance().getTrauTypeService().loadById(trauTypeId);
			}
			if(trauType != null) return trauType.getManufacturerName();
			break;
			
		/*case CGP:
			Cgp trauType = null;
			String trauTypeId = node.getCatalogType();
			if(trauTypeId != null) {
				trauType = UcmdbServiceProvider.getInstance().getTrauTypeService().loadById(trauTypeId);
			}
			if(trauType != null) return trauType.getManufacturerName();
			break;*/
			
			
		case COREELEMENT:
			CoreelementType coreelementType = null;
			String coreElementTypeId = node.getCatalogType();
			if(coreElementTypeId != null) {
				coreelementType = UcmdbServiceProvider.getInstance().getCoreElementTypeService().loadById(coreElementTypeId);
			}
			if(coreelementType != null) return coreelementType.getManufacturerName();
			break;
		case GGSN:
			GgsnType ggsnType = null;
			String ggsnTypeId = node.getCatalogType();
			if(ggsnTypeId != null) {
				ggsnType = UcmdbServiceProvider.getInstance().getGgsnTypeService().loadById(ggsnTypeId);
			}
			if(ggsnType != null) return ggsnType.getManufacturerName();
			break;
			
		case HLR:
			HlrType hlrType = null;
			String hlrTypeId = node.getCatalogType();
			if(hlrTypeId != null) {
				hlrType = UcmdbServiceProvider.getInstance().getHlrTypeService().loadById(hlrTypeId);
			}
			if(hlrType != null) return hlrType.getManufacturerName();
			break;
			
		case HSS:
			HssType hssType = null;
			String hssTypeId = node.getCatalogType();
			if(hssTypeId != null) {
				hssType = UcmdbServiceProvider.getInstance().getHssTypeService().loadById(hssTypeId);
			}
			if(hssType != null) return hssType.getManufacturerName();
			break;
			
		case IPCLK:
			IpclkType ipclkType = null;
			String ipclkTypeId = node.getCatalogType();
			if(ipclkTypeId != null) {
				ipclkType = UcmdbServiceProvider.getInstance().getIpclkTypeService().loadById(ipclkTypeId);
			}
			if(ipclkType != null) return ipclkType.getManufacturerName();
			break;

		/*case MDF:
			CopperDistributionFrameType copperDistributionFrameType = null;
			String copperDistributionFrameTypeId = node.getCatalogType();
			if(copperDistributionFrameTypeId != null) {
				copperDistributionFrameType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(copperDistributionFrameTypeId);
			}
			if(copperDistributionFrameType != null) return copperDistributionFrameType.getManufacturerName();
			break;
			*/
		case MDU:
			MduType mduType = null;
			String mduTypeId = node.getCatalogType();
			if(mduTypeId != null) {
				mduType = UcmdbServiceProvider.getInstance().getMduTypeService().loadById(mduTypeId);
			}
			if(mduType != null) return mduType.getManufacturerName();
			break;
			
		case MGW:
			MgwType mgwType = null;
			String mgwTypeId = node.getCatalogType();
			if(mgwTypeId != null) {
				mgwType = UcmdbServiceProvider.getInstance().getMgwTypeService().loadById(mgwTypeId);
			}
			if(mgwType != null) return mgwType.getManufacturerName();
			break;
			
		/*case MiscTraffic:
			BoardType boardType = null;
			String boardTypeId = node.getCatalogType();
			if(boardTypeId != null) {
				boardType = UcmdbServiceProvider.getInstance().getBoardTypeService().loadById(boardTypeId);
			}
			if(boardType != null) return boardType.get;
			break;
		 	*/
			
		case MSC:
			MscType mscType = null;
			String mscTypeId = node.getCatalogType();
			if(mscTypeId != null) {
				mscType = UcmdbServiceProvider.getInstance().getMscTypeService().loadById(mscTypeId);
			}
			if(mscType != null) return mscType.getManufacturerName();
			break;
			
		case MSS:
			MssType mssType = null;
			String mssTypeId = node.getCatalogType();
			if(mssTypeId != null) {
				mssType = UcmdbServiceProvider.getInstance().getMssTypeService().loadById(mssTypeId);
			}
			if(mssType != null) return mssType.getManufacturerName();
			break;
			
		case MultiTechnologyAccess:
			MultiTechnologyAccessType multiTechnologyAccessType = null;
			String multiTechnologyAccessTypeId = node.getCatalogType();
			if(multiTechnologyAccessTypeId != null) {
				multiTechnologyAccessType = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessTypeService().loadById(multiTechnologyAccessTypeId);
			}
			if(multiTechnologyAccessType != null) return multiTechnologyAccessType.getManufacturerName();
			break;
			
		case ODF:
			OdfType odfType = null;
			String odfTypeId = node.getCatalogType();
			if(odfTypeId != null) {
				odfType = UcmdbServiceProvider.getInstance().getOdfTypeService().loadById(odfTypeId);
			}
			if(odfType != null) return odfType.getManufacturerName();
			break;
			
		case ONT:
			OntType ontType = null;
			String ontTypeId = node.getCatalogType();
			if(ontTypeId != null) {
				ontType = UcmdbServiceProvider.getInstance().getOntTypeService().loadById(ontTypeId);
			}
			if(ontType != null) return ontType.getManufacturerName();
			break;
			
		case Optical_Splitter:
			OpticalSplitterType opticalSplitterType = null;
			String opticalSplitterTypeId = node.getCatalogType();
			if(opticalSplitterTypeId != null) {
				opticalSplitterType = UcmdbServiceProvider.getInstance().getOpticalSplitterTypeService().loadById(opticalSplitterTypeId);
			}
			if(opticalSplitterType != null) return opticalSplitterType.getManufacturerName();
			break;
			
		case PGW:
			PgwType pgwType = null;
			String pgwTypeId = node.getCatalogType();
			if(pgwTypeId != null) {
				pgwType = UcmdbServiceProvider.getInstance().getPgwTypeService().loadById(pgwTypeId);
			}
			if(pgwType != null) return pgwType.getManufacturerName();
			break;
			
		case Router:
			RouterType routerType = null;
			String routerTypeId = node.getCatalogType();
			if(routerTypeId != null) {
				routerType = UcmdbServiceProvider.getInstance().getRouterTypeService().loadById(routerTypeId);
			}
			if(routerType != null) return routerType.getManufacturerName();
			break;
			
		case SGSN:
			SgsnType sgsnType = null;
			String sgsnTypeId = node.getCatalogType();
			if(sgsnTypeId != null) {
				sgsnType = UcmdbServiceProvider.getInstance().getSgsnTypeService().loadById(sgsnTypeId);
			}
			if(sgsnType != null) return sgsnType.getManufacturerName();
			break;

		case SpliceModule:
			SpliceModuleType spliceModuleType = null;
			String spliceModuleTypeId = node.getCatalogType();
			if(spliceModuleTypeId != null) {
				spliceModuleType = UcmdbServiceProvider.getInstance().getSpliceModuleTypeService().loadById(spliceModuleTypeId);
			}
			if(spliceModuleType != null) return spliceModuleType.getManufacturerName();
			break;
			
		case XDSL_BOX:
			XdslBoxType xdslBoxType = null;
			String xdslBoxTypeId = node.getCatalogType();
			if(xdslBoxTypeId != null) {
				xdslBoxType = UcmdbServiceProvider.getInstance().getXdslBoxTypeService().loadById(xdslBoxTypeId);
			}
			if(xdslBoxType != null) return xdslBoxType.getManufacturerName();
			break;
			
		case XDSL_SPLITTER:
			XDSLSplitterType xdslSplitterType = null;
			String xdslSplitterTypeId = node.getCatalogType();
			if(xdslSplitterTypeId != null) {
				xdslSplitterType = UcmdbServiceProvider.getInstance().getXdslSplitterTypeService().loadById(xdslSplitterTypeId);
			}
			if(xdslSplitterType != null) return xdslSplitterType.getManufacturerName();
			break;
			
		case RanBs:
			RanBsNodeType ranBsNodeType = null;
			String ranBsNodeTypeId = node.getCatalogType();
			if(ranBsNodeTypeId != null) {
				ranBsNodeType = UcmdbServiceProvider.getInstance().getRanBsNodeTypeService().loadById(ranBsNodeTypeId);
			}
			if(ranBsNodeType != null) return ranBsNodeType.getManufacturerName();
			break;
			
		case SRanController:
			SRanControllerType sRanControllerType = null;
			String sRanControllerTypeId = node.getCatalogType();
			if(sRanControllerTypeId != null) {
				sRanControllerType = UcmdbServiceProvider.getInstance().getSRanControllerTypeService().loadById(sRanControllerTypeId);
			}
			if(sRanControllerType != null) return sRanControllerType.getManufacturerName();
			break;
			
		case SmartExtension:
			SmartExtensionType SmartExtensionType = null;
			String SmartExtensionTypeId = node.getCatalogType();
			if(SmartExtensionTypeId != null) {
				SmartExtensionType = UcmdbServiceProvider.getInstance().getSmartExtensionTypeService().loadById(SmartExtensionTypeId);
			}
			if(SmartExtensionType != null) return SmartExtensionType.getManufacturerName();
			break;
			
		case Trau_Board:
			TrauBoardType trauBoardType = null;
			String trauBoardTypeId = node.getCatalogType();
			if(trauBoardTypeId != null) {
				trauBoardType = UcmdbServiceProvider.getInstance().getTrauBoardTypeService().loadById(trauBoardTypeId);
			}
			if(trauBoardType != null) return trauBoardType.getManufacturerName();
			break;
			
		case WDM:
			WdmType wdmType = null;
			String wdmTypeId = node.getCatalogType();
			if(wdmTypeId != null) {
				wdmType = UcmdbServiceProvider.getInstance().getWdmTypeService().loadById(wdmTypeId);
			}
			if(wdmType != null) return wdmType.getManufacturerName();
			break;
			
		case RNC:
			RncType rncType = null;
			String rncTypeId = node.getCatalogType();
			if(rncTypeId != null) {
				rncType = UcmdbServiceProvider.getInstance().getRncTypeService().loadById(rncTypeId);
			}
			if(rncType != null) return rncType.getManufacturerName();
			break;
			
		case BSC:
			BscType bscType = null;
			String bscTypeId = node.getCatalogType();
			if(bscTypeId != null) {
				bscType = UcmdbServiceProvider.getInstance().getBscTypeService().loadById(bscTypeId);
			}
			if(bscType != null) return bscType.getManufacturerName();
			break;
			
		case COPPER_DISTRIBUTION_FRAME:
			CopperDistributionFrameType copperDistributionFrameType = null;
			String copperDistributionFrameTypeId = node.getCatalogType();
			if(copperDistributionFrameTypeId != null) {
				copperDistributionFrameType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(copperDistributionFrameTypeId);
			}
			if(copperDistributionFrameType != null) return copperDistributionFrameType.getManufacturerName();
			break;
			
		case EthernetSwitch:
			EthernetSwitchType ethernetSwitchType = null;
			String ethernetSwitchTypeId = node.getCatalogType();
			if(ethernetSwitchTypeId != null) {
				ethernetSwitchType = UcmdbServiceProvider.getInstance().getEthernetSwitchTypeService().loadById(ethernetSwitchTypeId);
			}
			if(ethernetSwitchType != null) return ethernetSwitchType.getManufacturerName();
			break;
			
		case gNodeB:
			GNodeBType gNodeBType = null;
			String gNodeBTypeId = node.getCatalogType();
			if(gNodeBTypeId != null) {
				gNodeBType = UcmdbServiceProvider.getInstance().getgNodeBTypeService().loadById(gNodeBTypeId);
			}
			if(gNodeBType != null) return gNodeBType.getManufacturerName();
			break;
			
		case IDU:
			IduType iduType = null;
			String iduTypeId = node.getCatalogType();
			if(iduTypeId != null) {
				iduType = UcmdbServiceProvider.getInstance().getIduTypeService().loadById(iduTypeId);
			}
			if(iduType != null) return iduType.getManufacturerName();
			break;
			
		case DXX:
			DxxType dxxType = null;
			String dxxTypeId = node.getCatalogType();
			if(dxxTypeId != null) {
				dxxType = UcmdbServiceProvider.getInstance().getDxxTypeService().loadById(dxxTypeId);
			}
			if(dxxType != null) return dxxType.getManufacturerName();
			break;
			
		case ADM:
			AdmType admType = null;
			String admTypeId = node.getCatalogType();
			if(admTypeId != null) {
				admType = UcmdbServiceProvider.getInstance().getAdmTypeService().loadById(admTypeId);
			}
			if(admType != null) return admType.getManufacturerName();
			break;
		
		case ATMSwitch:
			AtmSwitchType atmSwitchType = null;
			String atmSwitchTypeId = node.getCatalogType();
			if(atmSwitchTypeId != null) {
				atmSwitchType = UcmdbServiceProvider.getInstance().getAtmSwitchTypeService().loadById(atmSwitchTypeId);
			}
			if(atmSwitchType != null) return atmSwitchType.getManufacturerName();
			break;
			
		case MME:
			MmeType mmeType = null;
			String mmeTypeId = node.getCatalogType();
			if(mmeTypeId != null) {
				mmeType = UcmdbServiceProvider.getInstance().getMmeTypeService().loadById(mmeTypeId);
			}
			if(mmeType != null) return mmeType.getManufacturerName();
			break;
			
		case SGW:
			SgwType sgwType = null;
			String sgwId = node.getCatalogType();
			if(sgwId != null) {
				sgwType = UcmdbServiceProvider.getInstance().getSgwTypeService().loadById(sgwId);
			}
			if(sgwType != null) return sgwType.getManufacturerName();
			break;
		default:
			break;
		}
		return null;
	}	
		
	
	public String getTypeTypeCategory(FieldCalculationScope scope, Node ent) {
		if(ent.getId() == null) return null;
		NodeType type=null;
		try {
			switch (ent.getNeType()) {
			case IDU:
				type= UcmdbServiceProvider.getInstance().getIduTypeService().loadById(ent.getCatalogType());
				break;

			default:
				break;
			}
			
			if(type!=null)
				return type.getTypeCategory() ;
			return null ;
		} catch (Exception e) {
			return null;
		}
		
	
	}

	public String getSatelliteCategory(FieldCalculationScope scope, Idu ent) {
		if(ent.getSatelliteCategory() == null) return null;
		return UcmdbServiceProvider.getInstance().getIduService().getSatelliteCategory(ent.getId());
	}
	public String getTypeName(FieldCalculationScope scope, Node ent) {
		if(ent.getId() == null) return null;
			NodeType type=null;
			MaskType maskType = null;
			try {
				switch (ent.getNeType()) {
				case IDU:
					type= UcmdbServiceProvider.getInstance().getIduTypeService().loadById(ent.getCatalogType());
					break;
				case NodeB:
					type= UcmdbServiceProvider.getInstance().getNodeBTypeService().loadById(ent.getCatalogType());
					break;
				case MASK:
					maskType= UcmdbServiceProvider.getInstance().getMaskTypeService().loadById(ent.getCatalogType());
					break;
				case Splitter:
					type = UcmdbServiceProvider.getInstance().getSplitterTypeService().loadById(ent.getCatalogType());
				case TMA:
					type = UcmdbServiceProvider.getInstance().getTmaTypeService().loadById(ent.getCatalogType());
				case TMB:
					type = UcmdbServiceProvider.getInstance().getTmbTypeService().loadById(ent.getCatalogType());
				case Feeder:
					type = UcmdbServiceProvider.getInstance().getFeederTypeService().loadById(ent.getCatalogType());

				default:
					break;
				}
				
				if(type!=null)
					return type.getName() ;
				if(maskType != null) return maskType.getName();
				return null ;
			} catch (Exception e) {
				return null;
			}
	}
	
	
	public String getTypeName(FieldCalculationScope scope, Repeater repeater) {
		return UcmdbServiceProvider.getInstance().getRepeaterService().getTypeName(repeater);
	}

	public String getSiteName(FieldCalculationScope scope, Repeater repeater) {
		return UcmdbServiceProvider.getInstance().getRepeaterService().getSiteName(repeater);
	}
	
	public String getTypeName(FieldCalculationScope scope, FoCable foCable) {
		return UcmdbServiceProvider.getInstance().getFoCableService().getTypeName(foCable);
	}
	
	public String getTypeName(FieldCalculationScope scope, CopperCable copperCable) {
		return UcmdbServiceProvider.getInstance().getCopperCableService().getTypeName(copperCable);
	}
	
	public String getServiceVlanServiceType(FieldCalculationScope scope, QinQP2PIllVlan qinQP2PIllVlan) {
		return UcmdbServiceProvider.getInstance().getQinQP2PIllVlanService().getServiceType(qinQP2PIllVlan);
	}
	
	public String getCustomerCustomerName(FieldCalculationScope scope, QinQP2PIllVlan qinQP2PIllVlan) {
		return UcmdbServiceProvider.getInstance().getQinQP2PIllVlanService().getCustomerName(qinQP2PIllVlan);
	}
	
	public String getServiceAccountAccountNumber(FieldCalculationScope scope, QinQP2PIllVlan qinQP2PIllVlan) {
		return UcmdbServiceProvider.getInstance().getQinQP2PIllVlanService().getServiceAccount(qinQP2PIllVlan);
	}
	
	public String getServiceBandwidthBwName(FieldCalculationScope scope, QinQP2PIllVlan qinQP2PIllVlan) {
		return UcmdbServiceProvider.getInstance().getQinQP2PIllVlanService().getServiceBandwidth(qinQP2PIllVlan);
	}
	
	public String getCustomerVlanServiceVlan(FieldCalculationScope scope, QinQMplsVlan qinQMplsVlan) {
		return UcmdbServiceProvider.getInstance().getQinQMplsVlanService().getCustomerVlan(qinQMplsVlan);
	}
	
	public String getServiceAccountAccountNumber(FieldCalculationScope scope, QinQMplsVlan qinQMplsVlan) {
		return UcmdbServiceProvider.getInstance().getQinQMplsVlanService().getServiceAccount(qinQMplsVlan);
	}
	
	public String getBandwidthBwName(FieldCalculationScope scope, QinQMplsVlan qinQMplsVlan) {
		return UcmdbServiceProvider.getInstance().getQinQMplsVlanService().getBandwidthBwName(qinQMplsVlan);
	}
	

	/*public String getZone(FieldCalculationScope scope, Site site) {
		return UcmdbServiceProvider.getInstance().getSiteService().getZoneName(site);
	}*/
	
	public String getPassiveNodeCategory(FieldCalculationScope scope,PassiveNode ent){
		if(ent.getCategory() == null || ent.getId() == null)
			return null;
		return getPassiveElementTypeCategory(ent.getCategory());
	}
	
	private String getPassiveElementTypeCategory(String categoryId){
		Category category = UcmdbServiceProvider.getInstance().getCategoryService().loadById(categoryId);
		if(category!=null)
			return category.getName();
		return null;

	}
	
	public String getCatalogName(FieldCalculationScope scope,PassiveNode ent){
		if(ent.getCatalog() == null || ent.getId() == null)
			return null;
		return getPassiveCatalog(ent.getCatalog());
	}
	
	private String 	getPassiveCatalog(String catalogId){
		PassiveCatalog catalog = UcmdbServiceProvider.getInstance().getPassiveCatalogService().loadById(catalogId);
		if(catalog!=null)
			return catalog.getName();
		return null;

	}
	
	public String getPassiveElementStatusName(FieldCalculationScope scope,PassiveNode ent){
		if(ent.getPassiveElementStatus() == null || ent.getId() == null)
			return null;
		PassiveElementStatus passiveElementStatus = UcmdbServiceProvider
				.getInstance()
				.getPassiveElementStatusService().loadById(ent.getPassiveElementStatus());
		if(passiveElementStatus != null)
		return passiveElementStatus.getName();
		return null;
	}
	
	public String getSiteName(FieldCalculationScope scope,PassiveNode ent){
		if(ent.getSite() == null || ent.getId() == null)
			return null;
		Site site = UcmdbServiceProvider
				.getInstance()
				.getSiteService().loadById(ent.getSite());
		if(site != null)
		return site.getObjectId();
		return null;
	}
	
	// IPData
	public String getSite(FieldCalculationScope scope, IPData ipData) {
		String siteId = ipData.getSite();
		if(siteId == null) return null; 
		Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
		if(site != null)
		return site.getName();
		return null;
	}
	
	public String getZone(FieldCalculationScope scope, IPData ipData) {
		String zoneId = ipData.getZoneId();
		if(zoneId == null) return null;
		NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(zoneId);
		if(zone != null)
		return zone.getName();
		return null;
	}
	
	// IPDataV6
		public String getSite(FieldCalculationScope scope, IPDataV6 ipDataV6) {
			String siteId = ipDataV6.getSite();
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
			if(site != null)
			return site.getName();
			return null;
		}
		
		public String getZone(FieldCalculationScope scope, IPDataV6 ipDataV6) {
			String zoneId = ipDataV6.getZoneId();
			if(zoneId == null) return null;
			NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(zoneId);
			if(zone != null)
			return zone.getName();
			return null;
		}
		
		// Exchange	
		public Double getSiteLongitude(FieldCalculationScope scope, Exchange exchange) {
			String siteId = exchange.getSite();
			if(siteId == null) return null;
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
			if(site != null)
			return site.getLongitude();
			return null;
		}
		
		public Double getSiteLatitude(FieldCalculationScope scope, Exchange exchange) {
			String siteId = exchange.getSite();
			if(siteId == null) return null;
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
			if(site != null)
			return site.getLatitude();
			return null;
		}
		
		public String getExchangeCity(FieldCalculationScope scope, Exchange ent){
			String siteId = ent.getSite();
			if(siteId == null) return null;
			NpsZone zone = null;
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
			if(site != null && site.getZoneId() != null) {
				zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(site.getZoneId());
			}
		 
			if(zone==null)
				return null;
			return zone.getDisplayName();
		}

		/*public Integer getExchangeGovernorate(FieldCalculationScope scope, Exchange ent){
			String siteId = ent.getSite();
			NpsArea npsArea = null;
			if(siteId == null) return null;
			NpsZone zone = null;
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
			if(site != null && site.getZoneId() != null) {
				zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(site.getZoneId());
			}
		 
			if(zone==null)
				return null;
			npsArea = UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(zone.getArea());
			if(npsArea==null) return null;
			return npsArea.getAreaLevel();
		}

		public String getExchangeWilayat(FieldCalculationScope scope, Exchange ent) {

			return null;
		}*/
		
		//GsmDfd
		public String getSiteName(FieldCalculationScope scope,GsmDfd ent){
			if(ent == null || ent.getSite() == null)
				return null;
			Site site = UcmdbServiceProvider
					.getInstance()
					.getSiteService().loadById(ent.getSite());
			if(site != null)
			return site.getName();
			return null;
		}
		
		public String getSiteObjectId(FieldCalculationScope scope,GsmDfd ent){
			if(ent == null || ent.getSite() == null)
				return null;
			Site site = UcmdbServiceProvider
					.getInstance()
					.getSiteService().loadById(ent.getSite());
			if(site != null)
			return site.getObjectId();
			return null;
		}
		
		public String getNetStatusName(FieldCalculationScope scope, GsmDfd ent) {
			if(ent.getNetStatus() == null) return null;
			String statusId = null;
			NetStatus netStatus = null;
			statusId = ent.getNetStatus();
			if(statusId != null) {
				netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(statusId);
			}
			if(netStatus != null) return netStatus.getName();
			return null;
		}
		
		//Jumper
		public String getSiteName(FieldCalculationScope scope,Jumper ent){
			if(ent == null || ent.getSite() == null)
				return null;
			Site site = UcmdbServiceProvider
					.getInstance()
					.getSiteService().loadById(ent.getSite());
			if(site != null)
			return site.getName();
			return null;
		}
		
		public String getSiteObjectId(FieldCalculationScope scope,Jumper ent){
			if(ent == null || ent.getSite() == null)
				return null;
			Site site = UcmdbServiceProvider
					.getInstance()
					.getSiteService().loadById(ent.getSite());
			if(site != null)
			return site.getObjectId();
			return null;
		}
		
		public String getTypeName(FieldCalculationScope scope,Jumper ent) {
			if(ent == null || ent.getType() == null) return null;
			JumperType jumperType = UcmdbServiceProvider.getInstance().getJumperTypeService().loadById(ent.getType());
			if(jumperType == null) return null;
			return jumperType.getName();
		}
		
		public String getJumperManufacturerName(FieldCalculationScope scope,Jumper ent) {
			if(ent == null || ent.getType() == null) return null;
			JumperType jumperType = UcmdbServiceProvider.getInstance().getJumperTypeService().loadById(ent.getType());
			if(jumperType == null) return null;
			return jumperType.getManufacturerName();
		}
		
		//AntennaSupport
		public String getSiteName(FieldCalculationScope scope,AntennaSupport ent){
			if(ent == null || ent.getSite() == null)
				return null;
			Site site = UcmdbServiceProvider
					.getInstance()
					.getSiteService().loadById(ent.getSite());
			if(site != null)
			return site.getName();
			return null;
		}
		
		public String getSiteObjectId(FieldCalculationScope scope,AntennaSupport ent){
			if(ent == null || ent.getSite() == null)
				return null;
			Site site = UcmdbServiceProvider
					.getInstance()
					.getSiteService().loadById(ent.getSite());
			if(site != null)
			return site.getObjectId();
			return null;
		}
		
		public String getAntennaSupportTypeName(FieldCalculationScope scope,AntennaSupport ent){
			if(ent == null || ent.getAntennaSupportType() == null)
				return null;
			AntennaSupportType antennaSupportType = UcmdbServiceProvider.getInstance()
					.getAntennaSupportTypeService().loadById(ent.getAntennaSupportType());
			if(antennaSupportType == null) return null;
			return antennaSupportType.getName();
		}
		
		public String getAntennaSupportManufacturerName(FieldCalculationScope scope,AntennaSupport ent){
			if(ent == null || ent.getAntennaSupportType() == null)
				return null;
			AntennaSupportType antennaSupportType = UcmdbServiceProvider.getInstance()
					.getAntennaSupportTypeService().loadById(ent.getAntennaSupportType());
			if(antennaSupportType == null) return null;
			return antennaSupportType.getManufacturerName();
		}
		
		//Trx
		public String getVersionId(FieldCalculationScope scope,Trx ent){
			if(ent == null || ent.getGsmcell() == null)
				return null;
			GsmCell gsmCell = UcmdbServiceProvider.getInstance().getGsmCellService().loadById(ent.getGsmcell());
			if(gsmCell == null || gsmCell.getBts() == null) return null;
			Bts bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(gsmCell.getBts());
			if(bts == null || bts.getVersionId() == null) return null;
			return bts.getVersionId();
		}
		
		public Object getNbTrxs_carriers(FieldCalculationScope scope, Trx ent) {
			return UcmdbServiceProvider.getInstance().getTrxService().getNbTrxsCarriers(ent);
		}
		
		public String gsmcellObjectId(FieldCalculationScope scope, Trx ent) {
			return UcmdbServiceProvider.getInstance().getTrxService().gsmcellObjectId(ent);
		}

		public Object getBcch_sc(FieldCalculationScope scope, Trx ent) {
			if(ent == null || ent.getGsmcell() == null) return null;
			GsmCell gsmCell = UcmdbServiceProvider.getInstance().getGsmCellService().loadById(ent.getGsmcell());
			return UcmdbServiceProvider.getInstance().getTrxService().getBcchArfcn(gsmCell);
		}
}
