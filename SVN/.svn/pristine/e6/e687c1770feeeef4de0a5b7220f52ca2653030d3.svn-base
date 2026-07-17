package com.nettom.ace.ucmdb.domain.service.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.network.XDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.XDSLSplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.network.XdslSplitterService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class XDSLSplitterServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(XDSLSplitterServerCsvHandler.class);

	private XdslSplitterService xdslSplitterService;
	private XDSLSplitterTypeService xdslSplitterTypeService;
	private SiteService siteService;

	public XDSLSplitterServerCsvHandler(Attribute[] attribute, String versionId,
			XdslSplitterService xdslSplitterService, XDSLSplitterTypeService xdslSplitterTypeService,
			SiteService siteService) {
		super(attribute, versionId);
		this.xdslSplitterService = xdslSplitterService;
		this.xdslSplitterTypeService = xdslSplitterTypeService;
		this.siteService = siteService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String id = valueTab[0];
				String name = valueTab[1];
				String siteId = valueTab[2];
				String typeName = valueTab[3];

				if ((id == null || id.trim().isEmpty()) && (name == null || name.trim().isEmpty()))
					return;// ignore line

//				if (xdslSplitterService.countAnyMatching(QXDSLSplitter.xDSLSplitter.versionId.eq(versionId)
//						.and(QXDSLSplitter.xDSLSplitter.name.eq(name))) > 0) {
//					addError("ucmdb.exception.item.already.exist",
//							Category.MISSING_TYPE, _lineNumber, name));
//					return;
//				}


				InvSite site = null;
				if (siteId != null && !siteId.trim().isEmpty())
					site = UcmdbServiceProvider.getInstance().getInvSiteService() 
							.findByObjectIdAndVersionId(siteId, versionId);
				
				XDSLSplitterType type = null;
				if (typeName != null && !typeName.trim().isEmpty())
					type = xdslSplitterTypeService.findXDSLSplitterTypeByName(typeName);

				XDSLSplitter existingSplitter = xdslSplitterService.findByNameAndVersionId(id, versionId);

				if (existingSplitter == null) {
					boolean isValid = true;

					if (site == null) {
						isValid = false;
						addError("ucmdb.exception.xdsl_splitter.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteId, id);
						return;
					}

					if (type == null) {
						isValid = false;
						addError("ucmdb.exception.type.undefined.xdsl_splitter",
								Category.MISSING_TYPE, _lineNumber, typeName, id);
						return;
					}

					if (isValid) {
						try {

							InvXDSLSplitter invXDSLSplitter = new InvXDSLSplitter();
							invXDSLSplitter.setObjectId(id);
							invXDSLSplitter.setName(name);		
							invXDSLSplitter.setType(type);	
							invXDSLSplitter.setInvSite(site);	
							invXDSLSplitter.setNetStatus(getDefaultManual(PointElementType.XDSL_SPLITTER));
							invXDSLSplitter.setVersionId(versionId);

							XDSLSplitter addedObject = xdslSplitterService.saveXDSLSplitter(invXDSLSplitter, versionId,
									true);
						} catch (UcmdbException e) {
							addError(e.getMessage() + " " + e.getCat(), _lineNumber);
						} catch (Exception e) {
							log.error(e.getMessage(), e);
							addError(name + ": " + e.getMessage(),
									Category.UNKNOWN_CATEGORY, _lineNumber);
						}
					}
				} else {
					if (site == null)
						site =  UcmdbServiceProvider.getInstance().getInvSiteService() 
								.findByIdAndVersionId(existingSplitter.getSite(), versionId);
					if (type == null)
						type = xdslSplitterTypeService.loadById(existingSplitter.getType());

					try {
						InvXDSLSplitter invXDSLSplitter = new InvXDSLSplitter();
						invXDSLSplitter = invXDSLSplitter.toInvXDSLSplitter(existingSplitter);
						
						invXDSLSplitter.setType(type);
						invXDSLSplitter.setInvSite(site);
						invXDSLSplitter.setName(name);
						invXDSLSplitter.setVersionId(versionId);
						invXDSLSplitter.setNetStatus(getDefaultManual(PointElementType.XDSL_SPLITTER));
						
						xdslSplitterService.saveXDSLSplitter(invXDSLSplitter, versionId, true);
					} catch (UcmdbException e) {
						addError(e.getMessage() + " " + e.getCat(), _lineNumber);
					} catch (Exception e) {
						log.error(e.getMessage(), e);
						addError(name + ": " + e.getMessage(),
								Category.UNKNOWN_CATEGORY, _lineNumber);
					}
				}
			}

			catch (Exception e) {
				addError(
						"Error while parsing line: " + _lineNumber + ": " + e.getMessage() + "\n", _lineNumber);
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
