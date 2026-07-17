package com.nettom.ace.ucmdb.domain.service.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.OdfTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;

public class FiberDistributionFrameServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(FiberDistributionFrameServerCsvHandler.class);

	private SiteService siteService;
	private ExchangeService exchangeService;
	private OdfTypeService odfTypeService;
	private OpticalSplitterService opticalSplitterService;
	private OdfService odfService;

	public FiberDistributionFrameServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService,
			OdfService odfService, OdfTypeService odfTypeService, OpticalSplitterService opticalSplitterService,
			ExchangeService exchangeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.odfService = odfService;
		this.odfTypeService = odfTypeService;
		this.opticalSplitterService = opticalSplitterService;
		this.exchangeService = exchangeService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String id = valueTab[0];
				String name = valueTab[1];
				String siteId = valueTab[2];
				String type = valueTab[3];
				String parentType = valueTab[4];
				String parentObjectId = valueTab[5];
				String changedBy = valueTab[6];
				String workArea = valueTab[7];
				String work = valueTab[8];
				String workBy = valueTab[9];
				String code = valueTab[10];
				String code2 = valueTab[11];
				String exchange = valueTab[12];

				if ((id == null || id.trim().isEmpty()) && (name == null || name.trim().isEmpty())) {
					addError("error.opticalsplitter.import.missing_mandatory_attribute",
									Category.VALIDATION_FAILED, _lineNumber, name + " " + id);
					return;
				}

				Site site = null;
				if (siteId != null && !siteId.trim().isEmpty())
					site = siteService.findByObjectIdAndVersionId(siteId, versionId);

				Exchange existingExchange = null;
				if (exchange != null) {
					existingExchange = exchangeService.findByCodeAndVersionId(exchange, versionId);
				}

				if (existingExchange == null) {
					addError("exception.exchange.notFound",
							Category.VALIDATION_FAILED, _lineNumber, exchange,
							UcmdbI18nManager.getTextParam("ucmdb.exception.fiber.distribution.frame"), id);
					return;
				}

//				if (odfService.countAnyMatching(QOdf.odf.versionId.eq(versionId).and(QOdf.odf.name.eq(name))) > 0) {
//					addError("ucmdb.exception.item.already.exist",
//							Category.VALIDATION_FAILED, _lineNumber, name));
//					return;
//				}

				Odf existingOdf = odfService.findByObjectIdAndVersionId(id, versionId);
				Odf existingOdfByName = odfService.findByNameAndVersionId(name, versionId);

				OdfType odfType = null;

				if (type != null)
					odfType = odfTypeService.findByName(type);

				if (odfType == null) {
					addError("ucmdb.exception.error.invalid.odf.type",
							Category.MISSING_TYPE, _lineNumber, type, String.valueOf(_lineNumber));
					return;
				}

				if (odfType != null && (FiberDistributionCategoryType.AP
						.equals(FiberDistributionCategoryType.fromString(odfType.getTypeCategory()))
						|| FiberDistributionCategoryType.FTP
								.equals(FiberDistributionCategoryType.fromString(odfType.getTypeCategory())))) {
					if (parentObjectId == null || parentObjectId.isEmpty() || parentType == null
							|| parentType.isEmpty()) {
						addError("ucmdb.exception.parent.should.be.filled", Category.MISSING_DATA,
										_lineNumber, odfType.getTypeCategory(), String.valueOf(_lineNumber));
						return;
					}
				}

				OspParentType ospParentType = OspParentType.valueOfString(parentType);
				if (ospParentType == null && parentType != null && !parentType.trim().isEmpty()) {
					addError("ucmdb.exception.error.invalid.parent.type",
							Category.VALIDATION_FAILED, _lineNumber, parentType, String.valueOf(_lineNumber));
					return;
				}
				String ospParentId = null;

				if (odfType != null && parentObjectId != null && !parentObjectId.trim().isEmpty()) {
					if (FiberDistributionCategoryType.AP
							.equals(FiberDistributionCategoryType.fromString(odfType.getTypeCategory()))) {
						if (ospParentType != null && ospParentType.equals(OspParentType.EXCHANGE)) {
							Site parentSite = siteService.findByObjectIdAndVersionId(parentObjectId, versionId);
							if (parentSite == null)
								parentSite = siteService.findByNameAndVersionId(parentObjectId, versionId);
							if (parentSite == null) {
								addError(
										"ucmdb.exception.error.invalid.exchange.parent", Category.VALIDATION_FAILED,
										_lineNumber, parentObjectId, String.valueOf(_lineNumber));
								return;
							} else {
								ospParentId = parentSite.getID_NPT();
							}
						}

						if (ospParentType != null && ospParentType.equals(OspParentType.OPTICALSPLITTER)) {
							OpticalSplitter opSp = opticalSplitterService.findByObjectIdAndVersionId(parentObjectId,
									versionId);
							if (opSp == null)
								opSp = opticalSplitterService.findByNameAndVersionId(parentObjectId, versionId);

							if (opSp == null) {
								addError(
										"ucmdb.exception.error.invalid.optical.splitter", Category.VALIDATION_FAILED,
										_lineNumber, parentObjectId, String.valueOf(_lineNumber));
								return;
							} else {
								ospParentId = opSp.getID_NPT();
							}
						}

						if (ospParentType != null && ospParentType.equals(OspParentType.ODF)) {
							Odf odfParent = odfService.findByObjectIdAndVersionId(parentObjectId, versionId);
							if (odfParent == null)
								odfParent = odfService.findByNameAndVersionId(parentObjectId, versionId);
							if (odfParent == null) {
								addError("ucmdb.exception.error.invalid.odf",
										Category.VALIDATION_FAILED, _lineNumber, parentObjectId,
										String.valueOf(_lineNumber));
								return;
							} else {
								OdfType parentOdfType = odfTypeService.findByName(odfParent.getType());

								if (ospParentType.equals(OspParentType.ODF) && parentOdfType != null
										&& !FiberDistributionCategoryType.fromString(parentOdfType.getTypeCategory())
												.equals(FiberDistributionCategoryType.ODF)) {
									addError(
											"ucmdb.exception.error.parent.is.not.odf", Category.VALIDATION_FAILED,
											_lineNumber, parentObjectId, String.valueOf(_lineNumber));
									return;
								}
								if (ospParentType.equals(OspParentType.ODF) && parentOdfType != null
										&& FiberDistributionCategoryType.fromString(parentOdfType.getTypeCategory())
												.equals(FiberDistributionCategoryType.ODF)) {
									ospParentId = odfParent.getID_NPT();
								}
							}
						}
					}

					else if (FiberDistributionCategoryType.FTP
							.equals(FiberDistributionCategoryType.fromString(odfType.getTypeCategory()))) {

						if (ospParentType != null && ospParentType.equals(OspParentType.AP)) {
							Odf odfParent = odfService.findByObjectIdAndVersionId(parentObjectId, versionId);
							if (odfParent == null)
								odfParent = odfService.findByNameAndVersionId(parentObjectId, versionId);
							if (odfParent == null) {
								addError("ucmdb.exception.error.invalid.odf",
										Category.VALIDATION_FAILED, _lineNumber, parentObjectId,
										String.valueOf(_lineNumber));
								return;
							} else {
								OdfType parentOdfType = odfTypeService.findByName(odfParent.getType());

								if (ospParentType.equals(OspParentType.AP) && parentOdfType != null
										&& !FiberDistributionCategoryType.fromString(parentOdfType.getTypeCategory())
												.equals(FiberDistributionCategoryType.AP)) {
									addError("ucmdb.exception.error.parent.is.not.odf", Category.VALIDATION_FAILED,
											_lineNumber, parentObjectId, String.valueOf(_lineNumber));
									return;
								}
								if (ospParentType.equals(OspParentType.AP) && parentOdfType != null
										&& FiberDistributionCategoryType.fromString(parentOdfType.getTypeCategory())
												.equals(FiberDistributionCategoryType.AP)) {
									ospParentId = odfParent.getID_NPT();
								}
							}
						}
					} else {
						addError("ucmdb.exception.error.fiber.distribution.frame.type.category",
										Category.VALIDATION_FAILED, _lineNumber, String.valueOf(_lineNumber));
						ospParentId = null;
						ospParentType = null;
						return;
					}
				}

				if (existingOdf == null) {
					boolean isValid = true;

					if (site == null) {
						isValid = false;
						addError("exception.ne.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteId,
								UcmdbI18nManager.getTextParam("ucmdb.exception.fiber.distribution.frame"), id);
//						return;
					}

					if (existingOdfByName != null) {
						isValid = false;
						addError("exception.ne.same.nameOrId",
								Category.DUPLICATED, _lineNumber, id, name);
//						return;
					}

					if (isValid) {
						try {
							InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
							invFiberDistributionFrame.setName(name);
							invFiberDistributionFrame.setObjectId(id);
							invFiberDistributionFrame.setTypeName(type);
							invFiberDistributionFrame.setNetStatus(getDefaultManual(PointElementType.ODF));
							invFiberDistributionFrame.setSiteObjectId(siteId);
							invFiberDistributionFrame.setSiteId(site.getId());
							invFiberDistributionFrame.setParentName(parentObjectId);
							invFiberDistributionFrame.setParentId(ospParentId);
							invFiberDistributionFrame.setParentType(ospParentType);
							invFiberDistributionFrame.setTypeId(odfType.getId());
							invFiberDistributionFrame.setCode(code);
							invFiberDistributionFrame.setCode2(code2);
							invFiberDistributionFrame.setWorkArea(workArea);
							invFiberDistributionFrame.setWorkBy(workBy);
							invFiberDistributionFrame.setParentNodeObjectId(parentObjectId);
							invFiberDistributionFrame.setExchangeCode(exchange);
							invFiberDistributionFrame.setVersionId(versionId);

							Odf addedObject = odfService.saveOdf(invFiberDistributionFrame, versionId, true);

//							addError("error.handler.ne.successfullyAdded",
//									Category.SUCCESSFULLY_ADDED, _lineNumber, "Fiber Distribution Frame", name,
//									addedObject.getID_NPT(), addedObject.getName()));
//							return;
						} catch (UcmdbException e) {
							addError(e.getMessage(), e.getCat(), _lineNumber);
						} catch (Exception e) {
							log.error(e.getMessage(), e);
							addError(name + ": " + e.getMessage(),
									Category.UNKNOWN_CATEGORY, _lineNumber);
						}
					}
				} else {
					if (site == null) {
						addError("exception.ne.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteId,
								UcmdbI18nManager.getTextParam("ucmdb.exception.fiber.distribution.frame"), id);
						site = siteService.findByIdAndVersionId(existingOdf.getSite(), versionId);
					}

					if (existingOdfByName != null && !existingOdfByName.equals(existingOdf)) {
						addError("exception.ne.same.nameOrId",
								Category.DUPLICATED, _lineNumber,
								UcmdbI18nManager.getTextParam("ucmdb.exception.fiber.distribution.frame"), id, name);
						return;
					}

					try {
						String oldName = existingOdf.getName();

						String[] data = new String[14];
						data[0] = id;
						data[1] = name;
						data[2] = site.getObjectId();
						data[3] = type;
						data[4] = changedBy;
						data[5] = workArea;
						data[6] = work;
						data[7] = workBy;
						data[8] = workArea;
						data[9] = ospParentId;// work;
						data[10] = ospParentType != null ? ospParentType.toString() : null;
						data[11] = code;
						data[12] = code2;
						data[13] = exchange;

						InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
						invFiberDistributionFrame = invFiberDistributionFrame.toInvFiberDistributionFrame(existingOdf);
						invFiberDistributionFrame.setTypeName(odfType.getName());
						invFiberDistributionFrame.setTypeId(odfType.getId());
						invFiberDistributionFrame.setSiteName(site.getName());
						invFiberDistributionFrame.setSiteObjectId(site.getObjectId());
						invFiberDistributionFrame.setSiteId(site.getId());
						invFiberDistributionFrame.setName(name);
						invFiberDistributionFrame.setObjectId(id);
						
						invFiberDistributionFrame.setParentName(parentObjectId);
						invFiberDistributionFrame.setParentId(ospParentId);
						invFiberDistributionFrame.setParentType(ospParentType);
			
						invFiberDistributionFrame.setCode(code);
						invFiberDistributionFrame.setCode2(code2);
						invFiberDistributionFrame.setWorkArea(workArea);
						invFiberDistributionFrame.setWorkBy(workBy);
						invFiberDistributionFrame.setExchangeCode(exchange);
						
						invFiberDistributionFrame.setVersionId(versionId);
						
						
						Odf editedBox = odfService.saveOdf(invFiberDistributionFrame, versionId, true);

					} catch (UcmdbException e) {
						addError(e.getMessage(), e.getCat(), _lineNumber);
						return;
					} catch (Exception e) {
						log.error(e.getMessage(), e);
						addError(name + ": " + e.getMessage(),
								Category.UNKNOWN_CATEGORY, _lineNumber);
					}
				}
			}

			catch (Exception e) {
				addError("ucmdb.exception.error.while.parsing.line", _lineNumber,
						_lineNumber + ": " + e.getMessage() + "\n");
				log.error(e.getMessage(), e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
