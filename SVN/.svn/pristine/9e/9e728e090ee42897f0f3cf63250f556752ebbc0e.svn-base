package com.nettom.ace.ucmdb.domain.service.common;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.service.Role2GControllerService;
import com.nettom.ace.ucmdb.domain.service.Role3GControllerService;
import com.nettom.ace.ucmdb.domain.service.SRanControllerService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SRanControllerTypeService;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;

//TODO
//We didn't find the attributes of the 2G Controller and 3G Controller
//So we keep the form as is, and we can add it in the future

public class RanRanControllerServerCsvHandler extends ServerCsvHandler {

	private SiteService siteService;
	private SRanControllerService sRanControllerService;
	private SRanControllerTypeService sRanControllerTypeService;
	private BscTypeService bscTypeService;
	private RncTypeService rncTypeService;
	private Role2GControllerService role2gControllerService;
	private Role3GControllerService role3gControllerService;

	public RanRanControllerServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService,
			Role2GControllerService role2gControllerService, BscTypeService bscTypeService,
			SRanControllerService sRanControllerService, RncTypeService rncTypeService,
			Role3GControllerService role3gControllerService, SRanControllerTypeService sRanControllerTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.sRanControllerService = sRanControllerService;
		this.sRanControllerTypeService = sRanControllerTypeService;
		this.bscTypeService = bscTypeService;
		this.rncTypeService = rncTypeService;
		this.role2gControllerService = role2gControllerService;
		this.role3gControllerService = role3gControllerService;
	}

	// to be rejected
//	protected Object getTabValue(String proName, Object value) throws UcmdbException {
//		try {
//			if (proInfos.get(proName).getPropertyDesc().getPropertyType() == SRanControllerType.class) {
//				SRanControllerType sranControllernodetype = new SRanControllerType();
//				sranControllernodetype.setName(value.toString());
//				value = sranControllernodetype;
//			} else if ((proInfos.get(proName).getPropertyDesc().getPropertyType() == Msc.class)
//					&& proName.toLowerCase().contains("msc".toLowerCase())) {
//				Msc msc = new Msc();
//				msc.setName(value.toString());
//				value = msc;
//			} else if ((proInfos.get(proName).getPropertyDesc().getPropertyType() == Sgsn.class)
//					&& proName.toLowerCase().contains("sgsn".toLowerCase())) {
//				Sgsn sgsn = new Sgsn();
//				sgsn.setName(value.toString());
//				value = sgsn;
//			} else if (proInfos.get(proName).getPropertyDesc().getPropertyType() == Operator.class) {
//				Operator operator = operators.get(value.toString());
//				value = operator;
//			} else if (proInfos.get(proName).getPropertyDesc().getPropertyType() == VCMapping.class) {
//				value = VCMapping.valueOf(value.toString());
//			} else
//				value = super.getTabValue(proName, value);
//		} catch (Exception e) {
////			buffer.append(e.getMessage());
////			ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SRanController, Category.UNKNOWN_CATEGORY);
//		}
//
//		return value;
//	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String sranControlelrobjId = valueTab[0];
				String sranControllername = valueTab[1];
				String id = valueTab[2];
				String siteid = valueTab[3];
				String sranControllertype = valueTab[4];
				String status = valueTab[5];

				boolean result = true;
				boolean isOk = true;

//				String sranControllername = map.get("name") != null ? map.get("name").toString() : null;
//				String sranControlelrobjId = map.get("objectId") != null ? map.get("objectId").toString() : null;
//				String bscname = map.get("bscname") != null ? map.get("bscname").toString() : null;
//				String bscobjid = map.get("bscobjectId") != null ? map.get("bscobjectId").toString() : null;
//				String rncname = map.get("rncname") != null ? map.get("rncname").toString() : null;
//				String rncobjid = map.get("rncobjectId") != null ? map.get("rncobjectId").toString() : null;
//				String siteid = map.get("site") != null ? ((Site) map.get("site")).getObjectId() : null;
//				String sranControllertype = map.get("SRanControllerTypeBean") != null
//						? ((SRanControllerType) map.get("SRanControllerTypeBean")).getName()
//						: null;
//				String rncSgsnParentName = map.get("rncsgsn") != null ? ((Sgsn) map.get("rncsgsn")).getName() : "";
//				String rncMscParentName = map.get("rncmsc") != null ? ((Msc) map.get("rncmsc")).getName() : "";
//				String bscSgsnParentName = map.get("bscsgsn") != null ? ((Sgsn) map.get("bscsgsn")).getName() : "";
//				String bscMscParentName = map.get("bscmsc") != null ? ((Msc) map.get("bscmsc")).getName() : "";
//
//				Sgsn bscSgsn = sgsnService.findByNameAndVersionId(bscSgsnParentName, versionId);
//				Sgsn rncSgsn = sgsnService.findByNameAndVersionId(rncSgsnParentName, versionId);
//				Msc bscMsc = mscService.findByNameAndVersionId(bscMscParentName, versionId);
//				Msc rncMsc = mscService.findByNameAndVersionId(rncMscParentName, versionId);
//				String oamip = map.get("oamIp") != null ? map.get("oamIp").toString() : null;

				if (sranControllername != null && sranControlelrobjId != null) {
					try {
						testNameObj(sranControllername, sranControlelrobjId);
					} catch (UcmdbException e) {
						isOk = false;
						addError(UcmdbI18nManager.getTextParam("ucmdb.item.sran.controller", e.getMessage().toString()),
								Category.UNKNOWN_CATEGORY, _lineNumber);
						result = isOk;
					}
				} else {
					isOk = false;
					addError("ucmdb.exception.sran.controller.fillNameAndId.notfilled", Category.MISSING_DATA,
							String.valueOf(_lineNumber));
					result = isOk;
				}

				if (siteid != null) {
					Site aSite = siteService.findSiteByObjectId(siteid, versionId);

					if (aSite == null) {
						isOk = false;
						addError("ucmdb.exception.sranc.site.notFound.at.line", Category.MISSING_SITE, _lineNumber,
								siteid, String.valueOf(_lineNumber));
						result = isOk;
					}
				} else {
					isOk = false;
					addError("ucmdb.exception.sranc.shouldhave.site.at.line", Category.MISSING_SITE, _lineNumber,
							String.valueOf(_lineNumber));
					result = isOk;
				}

				if (sranControllertype != null) {
					SRanControllerType sranControllertypebean = sRanControllerTypeService
							.findByName(sranControllertype);
					if (sranControllertypebean == null) {
						isOk = false;
						addError("ucmdb.exception.sranc.type.undefined.at.line", Category.UNDEFINED_TYPE, _lineNumber,
								sranControllertype, sranControllername, String.valueOf(_lineNumber));
						result = isOk;
					} else if (bscTypeService.findByRoleTypeContainer(sranControllertypebean.getId()) == null
							&& rncTypeService.findByRoleTypeContainer(sranControllertypebean.getId()) == null) {
						isOk = false;
						addError("ucmdb.exception.sranc.type.should.have.capability.at.line", Category.MISSING_TYPE,
								_lineNumber, sranControllertype, String.valueOf(_lineNumber));
						result = isOk;
					}
				} else {
					isOk = false;
					addError("ucmdb.exception.sranc.shouldhave.type.at.line", Category.MISSING_TYPE, _lineNumber,
							sranControllername, String.valueOf(_lineNumber));
					result = isOk;
				}

//				if (bscname == null && bscobjid == null && rncname == null && rncobjid == null) {
//					isOk = false;
//					addError("ucmdb.exception.nodes.atleastOne.sranc.shouldBefilled", Category.MISSING_TYPE,
//							_lineNumber, sranControllername);
//				} else {
//
//					if (bscname != null && bscobjid != null) {
//						try {
//							testNameObj(bscname, bscobjid);
//						} catch (UcmdbException e) {
//							isOk = false;
//							addError("ucmdb.item.sran.controller.2g.capability", Category.UNKNOWN_CATEGORY,
//									_lineNumber);
//						}
//					}
//
//					if (rncname != null && rncobjid != null) {
//						try {
//							testNameObj(rncname, rncobjid);
//						} catch (UcmdbException e) {
//							isOk = false;
//							addError("ucmdb.item.sran.controller.2g.capability", Category.UNKNOWN_CATEGORY,
//									_lineNumber);
//						}
//					}
//				}
//				if (oamip != null && !oamip.isEmpty()) {
//					if (!validateIp(oamip)) {
//						addError("ucmdb.exception.srancontroller.oamip.invalid", Category.INVALID_IP_FORMAT,
//								_lineNumber, oamip, sranControlelrobjId);
//						map.put("oamIp", null);
//					}
//				}
//				if (isOk && bscMscParentName != null && !bscMscParentName.isEmpty() && bscMsc == null) {
//					addError("ucmdb.exception.missing.element", Category.MISSING_PARENT_ELEMENT, bscMscParentName,
//							sranControlelrobjId);
//				}
//				if (isOk && bscSgsnParentName != null && !bscSgsnParentName.isEmpty() && bscSgsn == null) {
//					addError("ucmdb.exception.missing.element", Category.MISSING_PARENT_ELEMENT, bscSgsnParentName,
//							sranControlelrobjId);
//				}
//
//				if (isOk && rncMscParentName != null && !rncMscParentName.isEmpty() && rncMsc == null) {
//					addError("ucmdb.exception.missing.element", Category.MISSING_PARENT_ELEMENT, rncMscParentName,
//							sranControlelrobjId);
//				}
//				if (isOk && rncSgsnParentName != null && !rncSgsnParentName.isEmpty() && rncSgsn == null) {
//					addError("ucmdb.exception.missing.element", Category.MISSING_PARENT_ELEMENT, rncSgsnParentName,
//							sranControlelrobjId);
//				}

				if (!result && isOk)
					addError("ucmdb.error.handler.mgw.exist", Category.NE_AlREADY_EXIST, _lineNumber,
							sranControlelrobjId, sranControllername);

				if (result) {
					List<String> eb = new ArrayList<>();
					eb.add(0, sranControlelrobjId);
					eb.add(1, sranControllername);
					eb.add(2, id);
					eb.add(3, siteid);
					eb.add(4, sranControllertype);
					eb.add(5, status);

					lineList.add(eb);
				}

			} catch (Exception e) {
				addError(e.getMessage(), Category.UNKNOWN_CATEGORY, _lineNumber);
			}
		}
	}

	@Override
	public void endDocument() {

		if (lineList.size() != 0) {
			for (int i = 0; i < lineList.size(); i++) {
				try {
					List<String> link = lineList.get(i);

//					String sranControllername = link.get("name") != null ? link.get("name").toString() : null;
					String sranControllername = link.get(1);
					String sranControlelrobjId = link.get(0);
//					String sranControlelrobjId = link.get("objectId") != null ? link.get("objectId").toString() : null;
//					String sranControlelrElementNodeId = link.get("elementNodeId") != null
//							? link.get("elementNodeId").toString()
//							: null;
//					String bscname = link.get("bscname") != null ? link.get("bscname").toString() : null;
//					String bscobjid = link.get("bscobjectId") != null ? link.get("bscobjectId").toString() : null;
//					String rncname = link.get("rncname") != null ? link.get("rncname").toString() : null;
//					String rncobjid = link.get("rncobjectId") != null ? link.get("rncobjectId").toString() : null;
//					String siteid = link.get("site") != null ? ((Site) link.get("site")).getObjectId() : null;
//					Site aSite = siteService.findSiteByObjectId(siteid, versionId);
//					NetStatus status = link.get("netStatus") != null ? (NetStatus) link.get("netStatus") : null;
//					SubNetStatus substatus = link.get("subNetStatus") != null ? (SubNetStatus) link.get("subNetStatus")
//							: null;
//					Date provDate = link.get("provisionedDate") != null ? (Date) link.get("provisionedDate") : null;
//					NetStatus bscstatus = link.get("bscnetStatus") != null ? (NetStatus) link.get("bscnetStatus")
//							: null;
//					SubNetStatus bscsubstatus = link.get("bscsubNetStatus") != null
//							? (SubNetStatus) link.get("bscsubNetStatus")
//							: null;
//					Date bscprovDate = link.get("bscprovisionedDate") != null ? (Date) link.get("bscprovisionedDate")
//							: null;
//					NetStatus rncstatus = link.get("rncnetStatus") != null ? (NetStatus) link.get("rncnetStatus")
//							: null;
//					SubNetStatus rncsubstatus = link.get("rncsubNetStatus") != null
//							? (SubNetStatus) link.get("rncsubNetStatus")
//							: null;
//					Date rncprovDate = link.get("rncprovisionedDate") != null ? (Date) link.get("rncprovisionedDate")
//							: null;
//					String sranControllertype = link.get("SRanControllerTypeBean") != null
//							? ((SRanControllerType) link.get("SRanControllerTypeBean")).getName()
//							: null;
					String id = link.get(2);
					String siteid = link.get(3);
					String sranControllertype = link.get(4);
					String status = link.get(5);
					Map<String, Object> data2g = null;
					Map<String, Object> data3g = null;
					boolean canedit2g = false;
					boolean canedit3g = false;
//					String oamip = (String) link.get("oamIp");
					SRanControllerType sranControllerTypeBean = sRanControllerTypeService
							.findByName(sranControllertype);

					SRanController sranBean = sRanControllerService.findByObjectIdAndVersionId(sranControlelrobjId,
							versionId);

					if (sranBean == null) {
						sranBean = new SRanController();
						sranBean.setName(sranControllername);
						sranBean.setObjectId(sranControlelrobjId);
						Site site = siteService.findByObjectIdAndVersionId(siteid, versionId);
						if (site != null)
							sranBean.setSite(site.getId());
						SRanControllerType type = sRanControllerTypeService
								.findByName(sranControllerTypeBean.getName());
						if (type != null)
							sranBean.setType(type.getId());
						sranBean.setVersionId(versionId);
//						sranBean.setElementNodeId(sranControlelrElementNodeId);
						sranBean.setNetStatus(status);
//						sranBean.setSubNetStatus(substatus.getId());
						sranBean.setProvisionedDate(
								new Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());

						EnumSet<UserTypes.UsedTechnology> capabilites = EnumSet.noneOf(UserTypes.UsedTechnology.class);
						sranBean.setAvailableTech(capabilites);
//						if (bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()) != null
//								&& bscname != null && bscobjid != null) {
//							capabilites.add(UsedTechnology.TwoG);
//							Role2GController role2g = new Role2GController();
//							role2g.setName(bscname);
//							role2g.setObjectId(bscobjid);
//							role2g.setType(
//									bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//							role2g.setNetStatus(bscstatus.getId());
//							role2g.setSubNetStatus(bscsubstatus.getId());
//							role2g.setProvisionedDate(
//									bscprovDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
//							String mscname = link.get("bscmsc") != null ? ((Msc) link.get("bscmsc")).getName() : null;
//							if (mscname != null) {
//								Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//								role2g.setBscmsc(msc.getId());
//							}
//							String sgsnname = link.get("bscsgsn") != null ? ((Sgsn) link.get("bscsgsn")).getName()
//									: null;
//							if (sgsnname != null) {
//								Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//								role2g.setBscsgsn(sgsn.getId());
//							}
//							sranBean.setRole2GController(role2g);
//
//							canedit2g = true;
					}
//
//						if (rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()) != null
//								&& rncname != null && rncobjid != null) {
//							capabilites.add(UsedTechnology.ThreeG);
//							Role3GController role3g = new Role3GController();
//							role3g.setName(rncname);
//							role3g.setObjectId(rncobjid);
//							role3g.setRncType(
//									rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//							role3g.setNetStatus(rncstatus.getId());
//							role3g.setSubNetStatus(rncsubstatus.getId());
//							role3g.setProvisionedDate(
//									rncprovDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
//
//							String mscname = link.get("rncmsc") != null ? ((Msc) link.get("rncmsc")).getName() : null;
//							if (mscname != null) {
//								Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//								role3g.setMsc(msc.getId());
//							}
//							String sgsnname = link.get("rncsgsn") != null ? ((Sgsn) link.get("rncsgsn")).getName()
//									: null;
//							if (sgsnname != null) {
//								Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//								role3g.setSgsn(sgsn.getId());
//							}
//							sranBean.setRole3GController(role3g);
//
//							canedit3g = true;
//						}

					SRanController addedobject = null;
					try {

						InvSRanController invSran = new InvSRanController();
						invSran = invSran.toInvSRanController(sranBean);

						addedobject = sRanControllerService.saveSRanController(invSran, versionId, true);
					} catch (UcmdbException e) {
//								if (e.getResult() != null && e.getResult() instanceof SRanController) {
//									addedobject = (SRanController) e.getResult();
//									buffer.append(e.getMessage());
//									ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SRanController, e.getCat());
						addError(e.getMessage(), e.getCat());
//								}
					}
					if (addedobject != null) {
						SRanController clonenewsranController = (SRanController) addedobject.copy();

						if (canedit2g) {
							Role2GController role2g = role2gControllerService
									.findByRoleContainer(clonenewsranController.getId());
//									(Role2GController) clonenewsranController.getRole2GController().copy();

//								fillFromMap(role2g, link);
//								role2g.setType(
//										bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//								String mscname = link.get("bscmsc") != null ? ((Msc) link.get("bscmsc")).getName()
//										: null;
//								if (mscname != null) {
//									Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//									role2g.setBscmsc(msc.getId());
//								}
//								String sgsnname = link.get("bscsgsn") != null ? ((Sgsn) link.get("bscsgsn")).getName()
//										: null;
//								if (sgsnname != null) {
//									Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//									role2g.setBscsgsn(sgsn.getId());
//								}
//
//								toMap(role2g);
						}
						if (canedit3g) {
							Role3GController role3g = role3gControllerService
									.findByRoleContainer(clonenewsranController.getId());
//									(Role3GController) clonenewsranController.getRole3GController().copy();
//								fillFromMap(role3g, link);
//								role3g.setRncType(
//										rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//								String mscname = link.get("rncmsc") != null ? ((Msc) link.get("rncmsc")).getName()
//										: null;
//								if (mscname != null) {
//									Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//									role3g.setMsc(msc.getId());
//								}
//								String sgsnname = link.get("rncsgsn") != null ? ((Sgsn) link.get("rncsgsn")).getName()
//										: null;
//								if (sgsnname != null) {
//									Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//									role3g.setSgsn(sgsn.getId());
//								}

//								data3g = toMap(role3g);
//							}
//							link = toMap(clonenewsranController);
//							link.put("oamIp", oamip);
							try {

								InvSRanController invSran = new InvSRanController();
								invSran.toInvSRanController(clonenewsranController);

								sRanControllerService.saveSRanController(invSran, versionId, true);
//										editNetworkService.editSRanController(clonenewsranController.getID_NPT(), link,
//												data2g, data3g, true, versionId);
								modifiedNodes.add(addedobject.getID_NPT());
							} catch (UcmdbException e) {
//										buffer.append(e.getMessage());
//										ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SRanController, e.getCat());
								addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
							}
//								saveAdditionalInfos(clonenewsranController.getID_NPT(),
//										clonenewsranController.getObjectId());
						}
					} else {
						SRanController clonesranbs = (SRanController) sranBean.copy();

						clonesranbs.setName(sranControllername);
						clonesranbs.setObjectId(sranControlelrobjId);

						clonesranbs.setSite(siteid);
						clonesranbs.setType(sranControllerTypeBean.getName());
//						clonesranbs.setElementNodeId(sranControlelrElementNodeId);
//						clonesranbs.setNetStatus(status.getId());
//						clonesranbs.setSubNetStatus(substatus.getId());
//						clonesranbs.setProvisionedDate(
//								provDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());

						EnumSet<UserTypes.UsedTechnology> capabilites = clonesranbs.getAvailableTech();

						if (clonesranbs.has2GCapability()
								&& bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()) != null) {
							Role2GController role2g = role2gControllerService.findByRoleContainer(clonesranbs.getId());
//							(Role2GController) clonesranbs.getRole2GController().copy();

//							fillFromMap(role2g, link);
							role2g.setType(
									bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());

//							String mscname = link.get("bscmsc") != null ? ((Msc) link.get("bscmsc")).getName() : null;
//							if (mscname != null) {
//								Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//								role2g.setBscmsc(msc.getId());
//							}
//							String sgsnname = link.get("bscsgsn") != null ? ((Sgsn) link.get("bscsgsn")).getName()
//									: null;
//							if (sgsnname != null) {
//								Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//								role2g.setBscsgsn(sgsn.getId());
//							}
//
//							data2g = toMap(role2g);
//						} else if (bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()) != null
//								&& bscname != null && bscobjid != null) {
//							capabilites.add(UsedTechnology.TwoG);
//							Role2GController role2GBean = new Role2GController();
//							fillFromMap(role2GBean, link);
//							role2GBean.setName(bscname);
//							role2GBean.setObjectId(bscobjid);
//							role2GBean.setType(
//									bscTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//							role2GBean.setSite(clonesranbs.getSite());
//							role2GBean.setRoleContainer(clonesranbs.getId());
//
//							String mscname = link.get("bscmsc") != null ? ((Msc) link.get("bscmsc")).getName() : null;
//							if (mscname != null) {
//								Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//								role2GBean.setBscmsc(msc.getId());
//							}
//							String sgsnname = link.get("bscsgsn") != null ? ((Sgsn) link.get("bscsgsn")).getName()
//									: null;
//							if (sgsnname != null) {
//								Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//								role2GBean.setBscsgsn(sgsn.getId());
//							}
//
//							data2g = toMap(role2GBean);
						}
						if (clonesranbs.has3GCapability()
								&& rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()) != null) {
							Role3GController role3g = role3gControllerService.findByRoleContainer(clonesranbs.getId());
//							(Role3GController) clonesranbs.getRole3GController().copy();
//							
//							fillFromMap(role3g, link);
//							role3g.setRncType(
//									rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//							String mscname = link.get("rncmsc") != null ? ((Msc) link.get("rncmsc")).getName() : null;
//							if (mscname != null) {
//								Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//								role3g.setMsc(msc.getId());
//							}
//							String sgsnname = link.get("rncsgsn") != null ? ((Sgsn) link.get("rncsgsn")).getName()
//									: null;
//							if (sgsnname != null) {
//								Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//								role3g.setSgsn(sgsn.getId());
//							}
//
//							data3g = toMap(role3g);
//						} else if (rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()) != null
//								&& rncname != null && rncobjid != null) {
//							capabilites.add(UsedTechnology.ThreeG);
//							Role3GController role3GBean = new Role3GController();
//							fillFromMap(role3GBean, link);
//							role3GBean.setName(rncname);
//							role3GBean.setObjectId(rncobjid);
//							role3GBean.setRncType(
//									rncTypeService.findByRoleTypeContainer(sranControllerTypeBean.getId()).getId());
//							role3GBean.setSite(clonesranbs.getSite());
//							role3GBean.setRoleContainer(clonesranbs.getId());
//
//							String mscname = link.get("rncmsc") != null ? ((Msc) link.get("rncmsc")).getName() : null;
//							if (mscname != null) {
//								Msc msc = mscService.findByNameAndVersionId(mscname, versionId);
//								role3GBean.setMsc(msc.getId());
//							}
//							String sgsnname = link.get("rncsgsn") != null ? ((Sgsn) link.get("rncsgsn")).getName()
//									: null;
//							if (sgsnname != null) {
//								Sgsn sgsn = sgsnService.findByNameAndVersionId(sgsnname, versionId);
//								role3GBean.setSgsn(sgsn.getId());
//							}
//
//							data3g = toMap(role3GBean);
						}
//
//						if (bscname == null || bscobjid == null)
//							data2g = null;
//
//						if (rncname == null || rncobjid == null)
//							data3g = null;
//
//						clonesranbs.setAvailableTech(capabilites);
//						link = toMap(clonesranbs);
//						link.put("oamIp", oamip);

						try {

							InvSRanController invSran = new InvSRanController();
							invSran.toInvSRanController(clonesranbs);

							sRanControllerService.saveSRanController(invSran, versionId, true);
//								editNetworkService.editSRanController(clonesranbs.getID_NPT(), link, data2g, data3g,
//										true, versionId);
							modifiedNodes.add(clonesranbs.getID_NPT());
						} catch (UcmdbException e) {
//								buffer.append(e.getMessage());
//								ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SRanController, e.getCat());
							addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
						}
					}
				} catch (Exception e) {
//					buffer.append(e.getMessage());
//					ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SRanController, Category.UNKNOWN_CATEGORY);
					addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
				}
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

//	protected void fillProInfo(Class<?> clazz) {
//		if (proInfos == null)
//			proInfos = new HashMap<String, PropertyInfo>();
//		BeanInfo beanInfo;
//		try {
//			beanInfo = Introspector.getBeanInfo(clazz);
//
//			for (PropertyDescriptor propertyDesc : beanInfo.getPropertyDescriptors()) {
//				Method method = propertyDesc.getWriteMethod();// .getAnnotation(NEPEditable.class) ;//invoke(bean);
//				if (method == null) {
//					method = findMethod(propertyDesc, clazz);
//					if (method != null) {
//						propertyDesc.setReadMethod(null);
//						propertyDesc.setWriteMethod(method);
//						propertyDesc.setReadMethod(findReadMethod(propertyDesc, clazz));
//					}
//				}
//				if (method == null)
//					method = propertyDesc.getReadMethod();
//				if (method != null) {
////					if (method.getAnnotations() != null)
////						for (Annotation annotation : method.getAnnotations()) {
////							if (annotation instanceof NEPEditable) {
////								NEPEditable temp = (NEPEditable) annotation;
////								if (temp.importModules().length > 0) {
////									if (temp.category() != null && temp.category() == LogicalCategory.Extended2G)
////										fillProInfo(Role2GController.class);
////									else if (temp.category() != null && temp.category() == LogicalCategory.Extended3G)
////										fillProInfo(Role3GController.class);
////
////									else if (temp.category() != null && !temp.category().equals(LogicalCategory.NONE)) {
////										FillAttribute(propertyDesc, temp, temp.importModules()[0], temp.category());
////									} else
////										FillAttribute(propertyDesc, temp, temp.importModules()[0]);
////
////								}
////
////							}
////						}
//				}
//			}
//		} catch (IntrospectionException e) {
//			e.printStackTrace();
//		} catch (IllegalArgumentException e) {
//			e.printStackTrace();
//		}
//
//		if (proInfos.size() <= 0) {
//			Exception e = new Exception("Missing Anootion on class " + clazz.getName());
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		}
//	}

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

	public Boolean validateIp(String ipToValidate) {
		IPAddressValidation ipValidation = new IPAddressValidation();
		try {
			ipValidation.validateIpData(ipToValidate, "255.255.255.0", null, false);
		} catch (Exception e) {
			return false;
		}

		return true;
	}

	protected Method findMethod(PropertyDescriptor pd, Class clazz) // fix bug in JAVA 1.6 musth remove when we move to
																	// JDK 1.7
	{
		for (Method method : clazz.getMethods())
			if (method.getName().equalsIgnoreCase("set" + pd.getName()))
				return method;

		return null;
	}

	protected Method findReadMethod(PropertyDescriptor pd, Class clazz) // fix bug in JAVA 1.6 musth remove when we move
																		// to JDK 1.7
	{
		for (Method method : clazz.getMethods())
			if (method.getName().equalsIgnoreCase("get" + pd.getName()))
				return method;

		return null;
	}

//	public void saveAdditionalInfos(String elementId, String objectId) throws UcmdbException {
//
//		if (elementId == null)
//			return;
//
//		List<ElementAdditionalInfoFixed> fixedAdditionalInfos = elementAdditionalInfoFixedService
//				.findByElementId(elementId).stream().collect(Collectors.toList());
////				.getElementAdditionalInfoFixedList(objectId);
//		if (fixedAdditionalInfos != null && !fixedAdditionalInfos.isEmpty()) {
//			StringBuffer buffer = new StringBuffer();
//			AdditionalInfoReportingElement transporter = new AdditionalInfoReportingElement(elementId, versionId);
//			transporter.setFixedAdditionalInfos(
//					validateForAsset(fixedAdditionalInfos, elementId, objectId, versionId, buffer));
//			transporter.setImporter(true);
//
//			UcmdbServiceProvider.getInstance().getAdditionalInfoReportingElementService()
//					.saveAllElementAdditionalInfo(transporter);
//			if (buffer.length() > 0)
//				throw new UcmdbException(buffer.toString());
//		}
//	}
//
//	private List<ElementAdditionalInfoFixed> validateForAsset(List<ElementAdditionalInfoFixed> fixedAdditionalInfos,
//			String elementId, String objectId, String versionId, StringBuffer buffer) {
//		List<ElementAdditionalInfoFixed> result = new ArrayList<ElementAdditionalInfoFixed>();
//
//		for (ElementAdditionalInfoFixed elementAdditionalInfoFixed : fixedAdditionalInfos) {
//			String elementRef = versionService.getElementReference(versionId, elementId,
//					elementAdditionalInfoFixed.getElementType());
//			if (isAssetIdAvailable(elementId, elementRef, elementAdditionalInfoFixed.getAttribute(),
//					elementAdditionalInfoFixed.getValue(), elementAdditionalInfoFixed.getElementType(), buffer,
//					objectId, objectId, versionId))
//				result.add(elementAdditionalInfoFixed);
//		}
//
//		return result;
//	}
}
