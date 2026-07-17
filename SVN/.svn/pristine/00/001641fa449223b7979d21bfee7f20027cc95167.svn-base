package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.UsedTechnology;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.network.RanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.service.RanBsNodeService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.RanBsNodeTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class RanBsServerCsvHandler extends ServerCsvHandler {
    
    private SiteService siteService;
    private RanBsNodeTypeService ranBsNodeTypeService;
    private RanBsNodeService ranBsNodeService;
    private InvRanBsNode invRanBsNode = null;
  
    private String btsName = null;
    private String btsObjId = null;
    private String nodebName = null;
    private String nodebObjId = null;
    private String enodebName = null;
    private String enodebObjId = null;
    private String typeTechnology = null;
    private InvBts role2g = null;
    private InvNodeB role3g = null;
    private InvENodeB role4g = null;
    
    public RanBsServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,
            RanBsNodeTypeService ranBsNodeTypeService, RanBsNodeService ranBsNodeService, String type) {
        super(attributes, versionId);
        this.siteService = siteService;
        this.ranBsNodeTypeService = ranBsNodeTypeService;
        this.ranBsNodeService = ranBsNodeService;
        this.typeTechnology = type;
    }
    
    @Override
    public void line(String[] _cols, int _lineNumber) {
        super.line(_cols, _lineNumber);
         BtsType role2GType = null;
         NodeBType role3GType = null;
         ENodeBType role4GType = null;
         RanBsNodeType ranBsNodeType = null;
        if(valueTab != null) {
            try {
                StringBuffer message = new StringBuffer();
                Category cat = null;
                boolean isOk = true;
                boolean isOk2g = true;
                boolean isOk3g = true;
                boolean isOk4g = true;
                
                String sranbsObjId = null;
                String sranbsName = null;
                String siteId = null;
                String sranbsType = null;
                String btsParentName = null;
                String nodebParentName = null;
                String maxNbTrx = null;
                String maxNbCells = null;
                String maxNbTrx4eachCell = null;
                String maxNbAssignedPdch4eachCellDownlink = null;
                String maxNbErlangs = null;
                String maxNbErlangs4eachCell = null;
                String maxGprsDLTrput = null;
                String maxGprsDLTrput4eachCell = null;
                String maxULThroughput = null;
                String maxnbofcells = null;
                String maxNbOfCellsEnodeB = null;
                String maxNbOutgoingsPorts = null;
                String maxNbUsersSupported = null;
                String uplinkPeakThroughput = null;
                String downlinkPeakThroughput = null;
                String maxPowerInDownlink = null;
                String maxNbErlangsNodeB = null;
                String maxNbPsUsersSupp = null;
                String maxNbCsUsersSupp = null;
                String maxCsDLTrput = null;
                String maxCsULTrput = null;
                String maxPsDLTrput = null;
                String maxPsULTrput = null;
                String maxDLTrput = null;
                String maxULTrput = null;
                String maxAvailableChannelDownlink = null;
                String maxAvailableChannelUplink = null;
                String availableCesPerCellinDownLink = null;
                String availableCesPerCellinUpLink = null;
                String maxTransmitPowerPerCell = null;
                String maxRtwpPerCell = null;
                String maxTransmitPower = null;
                String maxULThroughput4eachCell = null;
                String nbPcmChanPerTrx = null;
                String nbPcmChan4Bts = null;
                String dynamicAbisSupported = null;
                String maxNbOutgoingPorts = null;
                String maxNbAssignedPdchUplink = null;
                String maxNbAssignedPdchPerCellUplink = null;
                List<String> eb = new ArrayList<>();
                
                switch(typeTechnology.toUpperCase()) {
                    case NptConstants.ROLE2G:
                        sranbsObjId = valueTab[0];
                        sranbsName = valueTab[1];
                        siteId = valueTab[2];
                        sranbsType = valueTab[3];
                        btsObjId = valueTab[4];
                        btsName = valueTab[5];
                        nodebName = null;
                        nodebObjId = null;
                        enodebName = null;
                        enodebObjId = null;
                        maxNbTrx = valueTab[6];
                        maxNbCells = valueTab[7];
                        
                        maxNbTrx4eachCell = valueTab[8];
    					maxNbAssignedPdch4eachCellDownlink = valueTab[9];
    					maxNbErlangs = valueTab[10];
    					maxNbErlangs4eachCell = valueTab[11];
    					maxGprsDLTrput = valueTab[12];
    					maxGprsDLTrput4eachCell = valueTab[13];
    					maxULThroughput = valueTab[14];
    					maxULThroughput4eachCell = valueTab[15];
    					
    					
    					nbPcmChanPerTrx = valueTab[16];
    					nbPcmChan4Bts = valueTab[17];
    					dynamicAbisSupported = valueTab[18];
    					maxNbOutgoingPorts = valueTab[19]; 
    					maxNbAssignedPdchUplink = valueTab[20];
    					maxNbAssignedPdchPerCellUplink = valueTab[21];


                        
    					Collections.addAll(eb, 
    						    sranbsObjId, sranbsName, siteId, sranbsType, btsObjId, btsName,
    						    maxNbTrx, maxNbCells, maxNbTrx4eachCell, maxNbAssignedPdch4eachCellDownlink,
    						    maxNbErlangs, maxNbErlangs4eachCell, maxGprsDLTrput, maxGprsDLTrput4eachCell,
    						    maxULThroughput, maxULThroughput4eachCell, nbPcmChanPerTrx, nbPcmChan4Bts,
    						    dynamicAbisSupported, maxNbOutgoingPorts, maxNbAssignedPdchUplink,
    						    maxNbAssignedPdchPerCellUplink
    						);

                        lineList.add(eb);
                        break;
                        
                    case NptConstants.ROLE3G:
                        btsName = null;
                        btsObjId = null;
                        sranbsObjId = valueTab[0];
                        sranbsName = valueTab[1];
                        siteId = valueTab[2];
                        sranbsType = valueTab[3];
                        nodebObjId = valueTab[4];
                        nodebName = valueTab[5];
                        enodebName = null;
                        enodebObjId = null;
                        maxnbofcells = valueTab[6];
                        maxNbErlangsNodeB = valueTab[7];
                        maxNbPsUsersSupp = valueTab[8];
                        maxNbCsUsersSupp = valueTab[9];
                        maxCsDLTrput = valueTab[10];
                        maxCsULTrput = valueTab[11];
                        maxPsDLTrput = valueTab[12];
                        maxPsULTrput = valueTab[13];
                        maxDLTrput = valueTab[14];
                        maxULTrput = valueTab[15];
                        maxAvailableChannelDownlink = valueTab[16];
                        maxAvailableChannelUplink = valueTab[17];
                        availableCesPerCellinDownLink = valueTab[18];
                        availableCesPerCellinUpLink = valueTab[19];
                        maxTransmitPowerPerCell = valueTab[20];
                        maxRtwpPerCell = valueTab[21];
                        maxTransmitPower = valueTab[22];
                        
                        Collections.addAll(eb, sranbsObjId, sranbsName, siteId, sranbsType, 
                            nodebName, nodebObjId, maxnbofcells,maxNbErlangsNodeB,maxNbPsUsersSupp,maxNbCsUsersSupp,
                            maxCsDLTrput,maxCsULTrput,maxPsDLTrput,maxPsULTrput,maxDLTrput,maxULTrput,maxAvailableChannelDownlink,
                            maxAvailableChannelUplink,availableCesPerCellinDownLink,availableCesPerCellinUpLink,maxTransmitPowerPerCell,
                            maxRtwpPerCell,maxTransmitPower);
                        lineList.add(eb);
                        break;
                        
                    case NptConstants.ROLE4G:
                        btsName = null;
                        btsObjId = null;
                        nodebName = null;
                        nodebObjId = null;
                        sranbsObjId = valueTab[0];
                        sranbsName = valueTab[1];
                        siteId = valueTab[2];
                        sranbsType = valueTab[3];
                        enodebObjId = valueTab[4];
                        enodebName = valueTab[5];
                        maxNbOfCellsEnodeB = valueTab[6];
                        maxNbOutgoingsPorts = valueTab[7];
                        maxNbUsersSupported = valueTab[8];
                        uplinkPeakThroughput = valueTab[9];
                        downlinkPeakThroughput = valueTab[10];
                        maxPowerInDownlink = valueTab[11];
                        
                        Collections.addAll(eb, sranbsObjId, sranbsName, siteId, sranbsType, 
                            enodebName, enodebObjId, maxNbOfCellsEnodeB,maxNbOutgoingsPorts,maxNbUsersSupported,uplinkPeakThroughput,
                            downlinkPeakThroughput,maxPowerInDownlink);
                        lineList.add(eb);
                        break;
                        
                    case NptConstants.RAN_BS:
                        sranbsObjId = valueTab[0];
                        sranbsName = valueTab[1];
                        siteId = valueTab[2];
                        sranbsType = valueTab[3];
                        
                        Collections.addAll(eb, sranbsObjId, sranbsName, siteId, sranbsType);
                        lineList.add(eb);
                        break;
                }
                
                Bsc btsParent = UcmdbServiceProvider.getInstance().getBscService().findByNameAndVersionId(btsParentName, versionId);
                Rnc nodebParent = UcmdbServiceProvider.getInstance().getRncService().findByNameAndVersionId(nodebParentName, versionId);
                        
                if(sranbsName != null && sranbsObjId != null) {
                    try {
                        testNameObj(sranbsName, sranbsObjId);
                    } catch(UcmdbException e) {
                        isOk = false;
                        message.append("SRAN-BS " + e.getMessage().toString() + "\n");
                    }
                } else {
                    isOk = false;
                    String error = "SRAN-BS " + UcmdbI18nManager.getTextParam("exception.node.fillNameAndId.notfilled", _lineNumber) + "\n";
                    message.append(error);
                    cat = Category.MISSING_DATA;
                }
                
                if(siteId != null) {
                    Site aSite = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(versionId, siteId);
                    
                    if(aSite == null) {
                        isOk = false;
                        String error = UcmdbI18nManager.getTextParam("ucmdb.exception.ran-bs.site.not.found", siteId, sranbsName) + " at line " + _lineNumber+ "\n";
                        message.append(error);
                    }
                } else {
                    isOk = false;
                    String error = UcmdbI18nManager.getText("ucmdb.exception.ran-bs.shouldhave.site") + " at line " + _lineNumber + "\n";
                    message.append(error);
                }
                
                if(sranbsType != null) {
                    ranBsNodeType = ranBsNodeTypeService.findRanBsTypeByName(sranbsType);
                    role2GType = UcmdbServiceProvider.getInstance().getBtsTypeService().findByRoleTypeContainer(ranBsNodeType.getId());
                    role3GType = UcmdbServiceProvider.getInstance().getNodeBTypeService().findByRoleTypeContainer(ranBsNodeType.getId());
                    role4GType = UcmdbServiceProvider.getInstance().geteNodeBTypeService().findByRoleTypeContainer(ranBsNodeType.getId());
                   
                    if(ranBsNodeType == null) {
                        isOk = false;
                        String error = UcmdbI18nManager.getTextParam("ucmdb.exception.ranBsType.undefined.ranBs", sranbsType, sranbsName) + "at line " + _lineNumber;
                        message.append(error);
                    } else if(role2GType == null && role3GType == null && role4GType == null) {
                        isOk = false;
                        String error = UcmdbI18nManager.getTextParam("ucmdb.exception.ranBsType.type.should.have.capability", sranbsType) + "at line " + _lineNumber;
                        message.append(error);
                    }            
                } else {
                    isOk = false;
                    String error = UcmdbI18nManager.getTextParam("ucmdb.exception.ran-bs.shouldhave.type",sranbsName) + " at line " + _lineNumber + "\n";
                    message.append(error);
                    cat = Category.MISSING_TYPE;
                }
                
                if(btsName != null && btsObjId != null) {
                    try {
                        testNameObj(btsName, btsObjId);
                    } catch(UcmdbException e) {
                        isOk2g = false;
                        String error = "SRAN-BS 2G capability " + e.getMessage().toString() + "\n";
                        message.append(error);
                    }
                }
                
                if(nodebName != null && nodebObjId != null) {
                    try {
                        testNameObj(nodebName, nodebObjId);
                    } catch(UcmdbException e) {
                        isOk3g = false;
                        String error = "SRAN-BS 3G capability " + e.getMessage().toString() + "\n";
                        message.append(error);
                    }
                }
                
                if(enodebName != null && enodebObjId != null) {
                    try {
                        testNameObj(enodebName, enodebObjId);
                    } catch(UcmdbException e) {
                        isOk4g = false;
                        String error = "SRAN-BS 4G capability " + e.getMessage().toString() + "\n";
                        message.append(error);
                    }
                }
                
                if(isOk2g && btsParentName != null && !btsParentName.isEmpty() && btsParent == null) {
                    message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.element", btsParentName, btsObjId ) + "\n");
                }
                if(isOk3g && nodebParentName != null && !nodebParentName.isEmpty() && nodebParent == null) {
                    message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.element", nodebParentName, nodebObjId ) + "\n");
                }
                
                if(!isOk2g && !isOk3g && !isOk4g) {
                    isOk = false;
                }
                
                if(!isOk) {
                    message.append(message.toString());
                }
            } catch(Exception e) {
                addError("ucmdb.exception.ranbs.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
            }
        }
    }
    
    @Override
    public void endDocument() {
        if(lineList.size() != 0) {
            for (int i = 0; i < lineList.size(); i++) {
                try {
                	     BtsType role2GType = null;
                	     NodeBType role3GType = null;
                	     ENodeBType role4GType = null;
                	     RanBsNodeType ranBsNodeType = null;
                	     Site site = null;
                    List<String> link = lineList.get(i);
                    if(link != null) {
                        RanBsNode ranBsNode = UcmdbServiceProvider.getInstance().getRanBsNodeService().findByObjectIdAndVersionId(link.get(0), versionId);
                        invRanBsNode = UcmdbServiceProvider.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(link.get(0), versionId);
                        ranBsNodeType = UcmdbServiceProvider.getInstance().getRanBsNodeTypeService().findRanBsTypeByName(link.get(3));
                        site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
                        
                        if(invRanBsNode == null) {
                            invRanBsNode = new InvRanBsNode();
                        }
                        
                        if(ranBsNode == null) {
                            try {
                                invRanBsNode.setObjectId(link.get(0));
                                invRanBsNode.setName(link.get(1));
                                invRanBsNode.setNetStatus(getDefaultManual(PointElementType.RanBs));
                                invRanBsNode.setSiteObjectId(link.get(2));
                                invRanBsNode.setTypeName(link.get(3));
                                
                                
                                if(ranBsNodeType != null) invRanBsNode.setTypeId(ranBsNodeType.getId());
                                
                               
                                invRanBsNode.setSiteId(site.getId());
                                EnumSet<UserTypes.UsedTechnology> capabilites = EnumSet.noneOf(UserTypes.UsedTechnology.class);
                                if(ranBsNodeType != null) {
                                	role2GType = UcmdbServiceProvider.getInstance().getBtsTypeService().findByRoleTypeContainer(ranBsNodeType.getId());
                                    role3GType = UcmdbServiceProvider.getInstance().getNodeBTypeService().findByRoleTypeContainer(ranBsNodeType.getId());
                                    role4GType = UcmdbServiceProvider.getInstance().geteNodeBTypeService().findByRoleTypeContainer(ranBsNodeType.getId());
                                }
                                
                                switch(typeTechnology.toUpperCase()) {
                                    case NptConstants.ROLE2G:
                                        if(role2GType != null && role2GType.getName() != null && btsObjId != null) {
                                            capabilites.add(UsedTechnology.TwoG);
                                            role2g = new InvBts();
                                            role2g.setName(btsName);
                                            role2g.setObjectId(btsObjId);
                                            role2g.setType(role2GType);
                                            role2g.setSiteId(site.getId());
                                            role2g.setSiteObjectId(site.getObjectId());
                                            role2g.setSiteName(site.getName());
                                            role2g.setNetStatus(getDefaultManual(PointElementType.BTS));
                                            role2g.setMaxNbTrx(safeParseLong(link.get(6),0L));
                                            role2g.setMaxNbCells(safeParseLong(link.get(7),0L));
                                            role2g.setMaxNbTrx4eachCell(safeParseLong(link.get(8),0L));
                                            role2g.setMaxNbAssignedPdch4eachCellDownlink(safeParseLong(link.get(9),0L));
                                            role2g.setMaxNbErlangs(safeParseFloat(link.get(10),0.0f));
                                            role2g.setMaxNbErlangs4eachCell(safeParseFloat(link.get(11),0.0f));
                                            role2g.setMaxGprsDLTrput(safeParseFloat(link.get(12),0.0f));
                                            role2g.setMaxGprsDLTrput4eachCell(safeParseFloat(link.get(13),0.0f));
                                            role2g.setMaxULThroughput(safeParseFloat(link.get(14),0.0f));
                                            role2g.setMaxULThroughput4eachCell(safeParseFloat(link.get(15),0.0f));
                                            role2g.setNbPcmChanPerTrx(safeParseInt(link.get(16),0));
                                            role2g.setNbPcmChan4Bts(safeParseInt(link.get(17),0));
                                            role2g.setDynamicAbisSupported(safeParseBoolean(link.get(18),false));
                                            role2g.setMaxNbOutgoingPorts(safeParseLong(link.get(19),0L));
                                            role2g.setMaxNbAssignedPdchUplink(safeParseInt(link.get(20),0));
                                            role2g.setMaxNbAssignedPdchPerCellUplink(safeParseInt(link.get(21),0));
                                            invRanBsNode.setRole2G(role2g);
                                        }
                                        break;
                                        
                                    case NptConstants.ROLE3G:
                                        if(role3GType != null && role3GType.getName() != null && nodebObjId != null) {
                                            capabilites.add(UsedTechnology.ThreeG);
                                            role3g = new InvNodeB();
                                            role3g.setName(nodebName);
                                            role3g.setObjectId(nodebObjId);
                                            role3g.setType(role3GType);
                                            role3g.setSiteId(site.getId());
                                            role3g.setSiteObjectId(site.getObjectId());
                                            role3g.setSiteName(site.getName());
                                            role3g.setNetStatus(getDefaultManual(PointElementType.NodeB));
                                            role3g.setMaxNbCells(safeParseLong(link.get(6), 0L));
                                            role3g.setMaxNbErlangs(safeParseFloat(link.get(7), 0.0f));
                                            role3g.setMaxNbPsUsersSupp(safeParseInt(link.get(8), 0));
                                            role3g.setMaxNbCsUsersSupp(safeParseInt(link.get(9), 0));
                                            role3g.setMaxCsdltrPut(safeParseFloat(link.get(10), 0.0f));
                                            role3g.setMaxCsultrPut(safeParseFloat(link.get(11), 0.0f));
                                            role3g.setMaxPsdltrPut(safeParseFloat(link.get(12), 0.0f));
                                            role3g.setMaxPsultrPut(safeParseFloat(link.get(13), 0.0f));
                                            role3g.setMaxDltrPut(safeParseFloat(link.get(14), 0.0f));
                                            role3g.setMaxUltrPut(safeParseFloat(link.get(15), 0.0f));
                                            role3g.setMaxAvailableChannelDownlink(safeParseInt(link.get(16), 0));
                                            role3g.setMaxAvailableChannelUplink(safeParseInt(link.get(17), 0));
                                            role3g.setAvailableCesPerCellinDownLink(safeParseInt(link.get(18), 0));
                                            role3g.setAvailableCesPerCellinUpLink(safeParseInt(link.get(19), 0));
                                            role3g.setMaxTransmitPowerPerCell(safeParseFloat(link.get(20), 0.0f));
                                            role3g.setMaxRtwpPerCell(safeParseFloat(link.get(21), 0.0f));
                                            role3g.setMaxTransmitPower(safeParseFloat(link.get(22), 0.0f));
                                            invRanBsNode.setRole3G(role3g);
                                        }
                                        break;
                                        
                                    case NptConstants.ROLE4G:
                                        if(role4GType != null && role4GType.getName() != null && enodebObjId != null) {
                                            capabilites.add(UsedTechnology.FourG);
                                            role4g = new InvENodeB();
                                            role4g.setName(enodebName);
                                            role4g.setObjectId(enodebObjId);
                                            role4g.setType(role4GType);
                                            role4g.setSiteId(site.getId());
                                            role4g.setSiteObjectId(site.getObjectId());
                                            role4g.setSiteName(site.getName());
                                            role4g.setNetStatus(getDefaultManual(PointElementType.eNodeB));
                                            role4g.setMaxNbOfCells(safeParseLong(link.get(6), 0L));
                                            role4g.setMaxNbOutgoingsPorts(safeParseLong(link.get(7), 0L));
                                            role4g.setMaxNbUsersSupported(safeParseLong(link.get(8), 0L));
                                            role4g.setUplinkPeakThroughput(safeParseFloat(link.get(9), 0.0f));
                                            role4g.setDownlinkPeakThroughput(safeParseFloat(link.get(10), 0.0f));
                                            role4g.setMaxPowerInDownlink(safeParseFloat(link.get(11), 0.0f));
                                            invRanBsNode.setRole4G(role4g);
                                        }
                                        break;
                                }
                                
                                UcmdbServiceProvider.getInstance().getRanBsNodeService().saveRanBs(invRanBsNode, versionId, true);
                               
                                if(btsObjId != null) {
                                    UcmdbServiceProvider.getInstance().getBtsService().saveDimensioningBts(role2g, versionId);
                                }
                                if(nodebObjId != null) {
                                    UcmdbServiceProvider.getInstance().getNodeBService().saveDimensioningNodeB(role3g, versionId);
                                }
                                if(enodebObjId != null) {
                                	UcmdbServiceProvider.getInstance().getENodeBService().saveDimensioningENodeB(role4g, versionId);
                                }
                            } catch(UcmdbException e) {
                                addError("ucmdb.exception.ranbs.importerror", e.getCat(), e.getMessage());
                            }
                        } else {
                           
                            invRanBsNode.setObjectId(link.get(0));
                            invRanBsNode.setName(link.get(1));
                            invRanBsNode.setNetStatus(getDefaultManual(PointElementType.RanBs));
                            invRanBsNode.setSiteObjectId(link.get(2));
                            invRanBsNode.setTypeName(link.get(3));
                            invRanBsNode.setTypeId(ranBsNodeType.getId()); 
                            invRanBsNode.setSiteId(site.getId());
                            
							switch (typeTechnology.toUpperCase()) {
							case NptConstants.ROLE2G:
								role2g = UcmdbServiceProvider.getInstance().getInvBtsService()
										.findByRoleContainer(ranBsNode.getId(), versionId);
								role2g.setName(btsName);
								role2g.setObjectId(btsObjId);
								role2g.setType(role2GType);
								role2g.setSiteId(site.getId());
								role2g.setSiteObjectId(site.getObjectId());
								role2g.setSiteName(site.getName());
								role2g.setNetStatus(getDefaultManual(PointElementType.BTS));
								role2g.setMaxNbTrx(safeParseLong(link.get(6),0L));
                                role2g.setMaxNbCells(safeParseLong(link.get(7),0L));
                                role2g.setMaxNbTrx4eachCell(safeParseLong(link.get(8),0L));
                                role2g.setMaxNbAssignedPdch4eachCellDownlink(safeParseLong(link.get(9),0L));
                                role2g.setMaxNbErlangs(safeParseFloat(link.get(10),0.0f));
                                role2g.setMaxNbErlangs4eachCell(safeParseFloat(link.get(11),0.0f));
                                role2g.setMaxGprsDLTrput(safeParseFloat(link.get(12),0.0f));
                                role2g.setMaxGprsDLTrput4eachCell(safeParseFloat(link.get(13),0.0f));
                                role2g.setMaxULThroughput(safeParseFloat(link.get(14),0.0f));
                                role2g.setMaxULThroughput4eachCell(safeParseFloat(link.get(15),0.0f));
                                role2g.setNbPcmChanPerTrx(safeParseInt(link.get(16),0));
                                role2g.setNbPcmChan4Bts(safeParseInt(link.get(17),0));
                                role2g.setDynamicAbisSupported(safeParseBoolean(link.get(18),false));
                                role2g.setMaxNbOutgoingPorts(safeParseLong(link.get(19),0L));
                                role2g.setMaxNbAssignedPdchUplink(safeParseInt(link.get(20),0));
                                role2g.setMaxNbAssignedPdchPerCellUplink(safeParseInt(link.get(21),0));
								invRanBsNode.setRole2G(role2g);

								break;
								
							 case NptConstants.ROLE3G:
								 role3g = UcmdbServiceProvider.getInstance().getInvNodeBService()
									.findByRoleContainer(ranBsNode.getId(), versionId);
								 	role3g.setName(nodebName);
								 	role3g.setObjectId(nodebObjId);
								 	role3g.setType(role3GType);
								 	role3g.setSiteId(site.getId());
								 	role3g.setSiteObjectId(site.getObjectId());
								 	role3g.setSiteName(site.getName());
								 	role3g.setNetStatus(getDefaultManual(PointElementType.NodeB));
								 	role3g.setMaxNbCells(safeParseLong(link.get(6), 0L));
								 	role3g.setMaxNbErlangs(safeParseFloat(link.get(7), 0.0f));
								 	role3g.setMaxNbPsUsersSupp(safeParseInt(link.get(8), 0));
                                    role3g.setMaxNbCsUsersSupp(safeParseInt(link.get(9), 0));
                                    role3g.setMaxCsdltrPut(safeParseFloat(link.get(10), 0.0f));
                                    role3g.setMaxCsultrPut(safeParseFloat(link.get(11), 0.0f));
                                    role3g.setMaxPsdltrPut(safeParseFloat(link.get(12), 0.0f));
                                    role3g.setMaxPsultrPut(safeParseFloat(link.get(13), 0.0f));
                                    role3g.setMaxDltrPut(safeParseFloat(link.get(14), 0.0f));
                                    role3g.setMaxUltrPut(safeParseFloat(link.get(15), 0.0f));
                                    role3g.setMaxAvailableChannelDownlink(safeParseInt(link.get(16), 0));
                                    role3g.setMaxAvailableChannelUplink(safeParseInt(link.get(17), 0));
                                    role3g.setAvailableCesPerCellinDownLink(safeParseInt(link.get(18), 0));
                                    role3g.setAvailableCesPerCellinUpLink(safeParseInt(link.get(19), 0));
                                    role3g.setMaxTransmitPowerPerCell(safeParseFloat(link.get(20), 0.0f));
                                    role3g.setMaxRtwpPerCell(safeParseFloat(link.get(21), 0.0f));
                                    role3g.setMaxTransmitPower(safeParseFloat(link.get(22), 0.0f));
								 	invRanBsNode.setRole3G(role3g);
								 
								 break;
								 
							 case NptConstants.ROLE4G:
								 role4g = UcmdbServiceProvider.getInstance().getInvENodeBService()
									.findByRoleContainer(ranBsNode.getId(), versionId);
								 role4g.setName(enodebName);
                                 role4g.setObjectId(enodebObjId);
                                 role4g.setType(role4GType);
                                 role4g.setSiteId(site.getId());
                                 role4g.setSiteObjectId(site.getObjectId());
                                 role4g.setSiteName(site.getName());
                                 role4g.setNetStatus(getDefaultManual(PointElementType.eNodeB));
                                 role4g.setMaxNbOfCells(safeParseLong(link.get(6), 0L));
                                 role4g.setMaxNbOutgoingsPorts(safeParseLong(link.get(7), 0L));
                                 role4g.setMaxNbUsersSupported(safeParseLong(link.get(8), 0L));
                                 role4g.setUplinkPeakThroughput(safeParseFloat(link.get(9), 0.0f));
                                 role4g.setDownlinkPeakThroughput(safeParseFloat(link.get(10), 0.0f));
                                 role4g.setMaxPowerInDownlink(safeParseFloat(link.get(11), 0.0f));
                                 invRanBsNode.setRole4G(role4g);
								 
								 break;
							}
							
                            UcmdbServiceProvider.getInstance().getRanBsNodeService().saveRanBs(invRanBsNode, versionId, true);
							
                            if(btsObjId != null) {
                                UcmdbServiceProvider.getInstance().getBtsService().saveDimensioningBts(role2g, versionId);
                            }
                            if(nodebObjId != null) {
                                UcmdbServiceProvider.getInstance().getNodeBService().saveDimensioningNodeB(role3g, versionId);
                            }
                            if(enodebObjId != null) {
                            	UcmdbServiceProvider.getInstance().getENodeBService().saveDimensioningENodeB(role4g, versionId);
                            }
                        }
                    }
                } catch(Exception e) {
                    addError("ucmdb.exception.ranbs.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
                }
            }
        }
        
        if (!getErrorList().isEmpty() && getErrorList().size() > 0) {
            ucmdbErrorImportLineService.saveAll(getErrorList());
        }
    }

    public void testNameObj(String name, String objId) throws UcmdbException {
        Category cat = null;
        boolean added = true;
        String message = "";

        if (name != null && name.length() > 100) {
            message = UcmdbI18nManager.getTextParam("exception.name.less.characters", name);
            cat = Category.LESS_CHARACTTERS;
            added = false;
        }
        if (objId != null && objId.length() > 100) {
            message = UcmdbI18nManager.getTextParam("exception.id.less.characters", objId);
            cat = Category.LESS_CHARACTTERS;
            added = false;
        }
        if (!added) {
            UcmdbException e = new UcmdbException(message);
            e.setCat(cat);
            throw e;
        }
    }

    private Long safeParseLong(String value, Long defaultValue) {
        try {
            return (value == null || value.trim().isEmpty()) ? defaultValue : Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    private Boolean safeParseBoolean(String value, Boolean defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        String normalized = value.trim().toLowerCase();
        return normalized.equals("true") || normalized.equals("1") || normalized.equals("yes");
    }

    private Integer safeParseInt(String value, Integer defaultValue) {
        try {
            return (value == null || value.trim().isEmpty()) ? defaultValue : Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private Float safeParseFloat(String value, Float defaultValue) {
        try {
            return (value == null || value.trim().isEmpty()) ? defaultValue : Float.parseFloat(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    
    private Double safeParseDouble(String value, Double defaultValue) {
        try {
            return (value == null || value.trim().isEmpty()) ? defaultValue : Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}