package com.nettom.ace.ucmdb.domain.service.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameService;
import com.nettom.ace.ucmdb.domain.service.view.InvMduService;
import com.nettom.ace.ucmdb.domain.service.view.InvMultiTechnologyAccessService;

public class CopperDistributionServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(CopperDistributionServerCsvHandler.class);

	private SiteService siteService;
	private ExchangeService exchangeService;
	private MdfService mdfService;
	private CopperDistributionFrameTypeService copperDistributionFrameTypeService;
	private InvMultiTechnologyAccessService mtaService;
	private InvMduService mduService;
	private InvCopperDistributionFrameService invCopperDistributionFrameService;

	public CopperDistributionServerCsvHandler(Attribute[] attribute, String versionId, ExchangeService exchangeService,
			SiteService siteService, MdfService mdfService, InvMultiTechnologyAccessService mtaService,
			CopperDistributionFrameTypeService copperDistributionFrameTypeService, InvMduService mduService
			,InvCopperDistributionFrameService invCopperDistributionFrameService) {
		super(attribute, versionId);
		this.exchangeService = exchangeService;
		this.siteService = siteService;
		this.mdfService = mdfService;
		this.mtaService = mtaService;
		this.copperDistributionFrameTypeService = copperDistributionFrameTypeService;
		this.mduService = mduService;
		this.invCopperDistributionFrameService = invCopperDistributionFrameService;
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
				String changedBy = valueTab[4];
				String workArea = valueTab[5];
				String work = valueTab[6];
				String workBy = valueTab[7];
				String parentName = valueTab[8];
				String parentType = valueTab[9];
				String code = valueTab[10];
				String code2 = valueTab[11];
				String exchange = valueTab[12];

				if ((id == null || id.trim().isEmpty()) && (name == null || name.trim().isEmpty()))
					return;// ignore line

				Site site = null;
				if (siteId != null && !siteId.trim().isEmpty())
					site = siteService.findByObjectIdAndVersionId(siteId, versionId);

				Exchange existingExchange = null;
				if (exchange != null)
					existingExchange = exchangeService.findByIdAndVersionId(exchange, versionId);

				if (existingExchange == null) {
					addError("exception.exchange.notFound",
							Category.VALIDATION_FAILED, _lineNumber, exchange,
							UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame"), id);
					return;
				}

				OspParentType ospParentType = null;
				String parentId = null;

				try {
					if (parentType != null && !parentType.trim().isEmpty())
						ospParentType = OspParentType.valueOfString(parentType);
				} catch (Exception e) {
					addError("ucmdb.exception.unknown.parent.type",
							Category.MISSING_DATA, _lineNumber, parentType,
							UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame"), id);
					return;
				}

				InvNode parent = null;
				if (parentName != null && !parentName.trim().isEmpty() && ospParentType != null) {

					switch (ospParentType) {
					case MSAN:
						parent = mtaService.findByNameAndVersionId(parentName, versionId);
						if (parent == null)
							parent = mtaService.findByObjectIdAndVersionId(parentName, versionId);
						break;
					case MDU:
						parent = mduService.findByNameAndVersionId(parentName, versionId);
						if (parent == null)
							parent = mduService.findByObjectIdAndVersionId(parentName, versionId);
						break;
					default:
						parent = invCopperDistributionFrameService.findByNameAndVersionId(parentName, versionId);
						if (parent == null)
							parent = invCopperDistributionFrameService.findByObjectIdAndVersionId(parentName, versionId);
						break;
					}

					if (parent == null) {
						addError("ucmdb.exception.parent.not.found",
								Category.MISSING_DATA, _lineNumber, parentName,
								UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame"), id);
						ospParentType = null;
						return;
					} else
						parentId = parent.getId();
				}


				Mdf existingMdf = mdfService.findByObjectIdAndVersionId(id, versionId);
				Mdf existingMdfByName = mdfService.findByNameAndVersionId(name.trim(), versionId);

				if (existingMdf == null) {
					boolean isValid = true;

					if (site == null) {
						isValid = false;
						addError("exception.ne.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteId,
								UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame") + ": ",
								type);
					}

					if (existingMdfByName != null) {
						isValid = false;
						addError("exception.ne.same.nameOrId",
								Category.DUPLICATED, _lineNumber,
								UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame"), id, name);
					}
					
					CopperDistributionFrameType mdfType = copperDistributionFrameTypeService.findByName(type);

					if (mdfType == null) {
						isValid = false;
						addError("general.exception.error.invalid.mdf.type",
								Category.MISSING_TYPE, _lineNumber, type);
					}
					
					if (mdfType != null && CopperDistributionCategoryType.DP
							.equals(CopperDistributionCategoryType.fromString(mdfType.getTypeCategory()))) {

						if (parent == null) {
							isValid = false;
							addError("ucmdb.exception.parent.should.be.filled.for.dp",
											Category.MISSING_DATA, _lineNumber, id);
						} else if(!CopperDistributionCategoryType.IDF.equals(parent.getTypeCategory())) {
							 isValid = false;
							 addError("Invalid Parent for DP: " + id + "\n", _lineNumber); 
							 return; }
					}

					if (isValid) {
						try {

							InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
							invCopperDistributionFrame.setObjectId(id);
							invCopperDistributionFrame.setName(name);
							invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
							invCopperDistributionFrame.setSiteId(site.getId());
							invCopperDistributionFrame.setTypeName(mdfType.getId());
							invCopperDistributionFrame.setTypeId(mdfType.getId());
							invCopperDistributionFrame.setWorkBy(workBy);
							invCopperDistributionFrame.setChangedby(changedBy);
							invCopperDistributionFrame.setCode(code);
							invCopperDistributionFrame.setCode2(code2);
							invCopperDistributionFrame.setExchangeCode(exchange);
							invCopperDistributionFrame.setNetStatus(getDefaultManual(PointElementType.MDF));
//							invCopperDistributionFrame.setParentId(mdu.getParentId());

							invCopperDistributionFrame.setParentType(ospParentType);
							invCopperDistributionFrame.setParentName(parentName);
							
							Mdf addedObject = mdfService.saveMdf(invCopperDistributionFrame, versionId, true);
						} catch (UcmdbException e) {
							addError(e.getMessage(), e.getCat(), _lineNumber);
							return;
						} catch (Exception e) {
							log.error(e.getMessage(), e);
							addError(name + ": " + e.getMessage(),
									Category.UNKNOWN_CATEGORY, _lineNumber);
							return;
						}
					}
				} else {
					if (site == null) {
						addError("exception.ne.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteId,
								UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame"), id);
						site = siteService.findByIdAndVersionId(existingMdf.getSite(), versionId);
					}

					if (existingMdfByName != null && !existingMdfByName.equals(existingMdf)) {
						addError("exception.ne.same.nameOrId",
								Category.DUPLICATED, _lineNumber,
								UcmdbI18nManager.getTextParam("ucmdb.exception.copper.distribution.frame"), id, name);
						return;
					}

					if (CopperDistributionCategoryType.DP.toString().equals(type)) {
						if (parent == null) {
							addError("ucmdb.exception.parent.should.be.filled.for.dp",
											Category.MISSING_DATA, _lineNumber, id);
							return;
						}
						else if(!CopperDistributionCategoryType.IDF.equals(parent.getTypeCategory())) {
							addError("Invalid Parent for DP: " + id + "\n", _lineNumber); 
							return;
						}
					}

					try {
CopperDistributionFrameType mdfType = copperDistributionFrameTypeService.findByName(type);
						
						String oldName = existingMdf.getName();

						InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
						invCopperDistributionFrame = invCopperDistributionFrame.toInvCopperDistributionFrame(existingMdf);
						invCopperDistributionFrame.setName(name);
						invCopperDistributionFrame.setType(mdfType);
						invCopperDistributionFrame.setSiteId(site.getId());
						invCopperDistributionFrame.setSiteObjectId(site.getObjectId());
						invCopperDistributionFrame.setSiteName(site.getName());
						invCopperDistributionFrame.setChangedby(changedBy);
						invCopperDistributionFrame.setWorkBy(workBy);
						invCopperDistributionFrame.setCode(code);
						invCopperDistributionFrame.setCode2(code2);
						invCopperDistributionFrame.setExchangeCode(exchange);
						
						invCopperDistributionFrame.setParentType(ospParentType);
						invCopperDistributionFrame.setParentName(parentName);

						Mdf editedBox = mdfService.saveMdf(invCopperDistributionFrame, versionId, true);
//								getDefaultManual(PointElementType.MDF), null);
					} catch (UcmdbException e) {
						addError(e.getMessage(), e.getCat(), _lineNumber);
						return;
					} catch (Exception e) {
						log.error(e.getMessage(), e);
						addError(name + ": " + e.getMessage(),
								Category.UNKNOWN_CATEGORY, _lineNumber);
						return;
					}
				}
			}

			catch (Exception e) {
				addError(
						"ucmdb.exception.error.while.parsing.line" + _lineNumber + ": " + e.getMessage(), _lineNumber);
				log.error(e.getMessage(), e);
				return;
			}
		}
	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}