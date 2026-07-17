package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauBoardType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class TrauBoardServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private InvTrauBoard invTrauBoard;
	
	
	public TrauBoardServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService) {
		super(attributes, versionId);
		this.siteService = siteService;

	}
	
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String objectId = valueTab[0];
				String name = valueTab[1];
				String nameWithinParent = valueTab[2];
				String trauName = valueTab[3];
				String typeName = valueTab[4];
				String allocatedPool = valueTab[5];
				String siteId = valueTab[6];
				
				

				List<String> eb = new ArrayList<>();

				boolean result = true;
				boolean isOk = true;
				try {
					StringBuffer message = new StringBuffer();

					if (objectId == null || nameWithinParent == null) {
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING,
								_lineNumber);
						return;
					}

					Site aSite = siteService.findByObjectIdAndVersionId(siteId, versionId);
					TrauBoard trauBoard = UcmdbServiceProvider.getInstance().getTrauBoardService().findTrauBoardByObjectId(objectId);
					
					Trau trau = UcmdbServiceProvider.getInstance().getTrauService().findByNameAndVersionId(trauName, versionId);
					
					if (trauBoard == null) {
						if (aSite == null) {
							isOk = false;
							addError("ucmdb.exception.trau-board.site.not.found", Category.MISSING_SITE, _lineNumber, siteId,
									objectId + " , " + name);
							return;
						}

						if (trauBoard == null) {
							try {
								UcmdbServiceProvider.getInstance().getTrauBoardService().testTrauBoard(objectId,nameWithinParent, trau,
						versionId);
							} catch (UcmdbException e) {
								isOk = false;
								message.append(e.getMessage());
							}
						}
						result = isOk && test(objectId, nameWithinParent, message);
					}

					if (!result && isOk)
						addError("ucmdb.error.handler.trau-board.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId,
								nameWithinParent);

					if (result) {
						Collections.addAll(eb, objectId,name,nameWithinParent, trauName,typeName,allocatedPool,siteId);
						lineList.add(eb);
					}
				} catch (Exception e) {
					addError("ucmdb.exception.trau-board.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.trau-board.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
			}
		}
	}
	
	@Override
	public void endDocument() {
	    if(lineList.size() != 0) {
	        for (int i = 0; i < lineList.size(); i++) {
	            try {
	                List<String> link = lineList.get(i);
	                if(link != null) {
	                	TrauBoard trauBoardBean = UcmdbServiceProvider.getInstance().getTrauBoardService().findTrauBoardByObjectId(link.get(0));
	                	invTrauBoard = new InvTrauBoard();
	                	if(trauBoardBean == null){
	                        try {
	                        	invTrauBoard.setObjectId(link.get(0));
	                        	invTrauBoard.setName(link.get(1));
	                        	invTrauBoard.setNetStatus(getDefaultManual(PointElementType.Trau_Board));
	                        	invTrauBoard.setParentNodeObjectId(link.get(2));
	                        	Trau trau = UcmdbServiceProvider.getInstance().getTrauService().findByNameAndVersionId(link.get(3),versionId);
	                        	invTrauBoard.setTrauId(trau.getId());
	                        	invTrauBoard.setTypeName(link.get(4));
	                        	invTrauBoard.setAterCsReqNbpCmChanBsFalloc(Long.parseLong(link.get(5)));
	                        	invTrauBoard.setSiteObjectId(link.get(6));
	                            TrauBoardType trauBoardType = UcmdbServiceProvider.getInstance().getTrauBoardTypeService().findTrauBoardTypeByName(link.get(4));
	                            trauBoardType.setId(trauBoardType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(6),versionId);
	                            invTrauBoard.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getTrauBoardService().saveTrauBoard(invTrauBoard, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.trau-board.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	invTrauBoard = UcmdbServiceProvider.getInstance().getInvTrauBoardService().findByObjectIdAndVersionId(link.get(0),versionId);
	                    	invTrauBoard.setObjectId(link.get(0));
                        	invTrauBoard.setName(link.get(1));
                        	invTrauBoard.setNetStatus(getDefaultManual(PointElementType.Trau_Board));
                        	invTrauBoard.setParentNodeObjectId(link.get(2));
                        	Trau trau = UcmdbServiceProvider.getInstance().getTrauService().findByNameAndVersionId(link.get(3),versionId);
                        	invTrauBoard.setTrauId(trau.getId());
                        	invTrauBoard.setTypeName(link.get(4));
                        	invTrauBoard.setAterCsReqNbpCmChanBsFalloc(Long.parseLong(link.get(5)));
                        	invTrauBoard.setSiteObjectId(link.get(6));
                            TrauBoardType trauBoardType = UcmdbServiceProvider.getInstance().getTrauBoardTypeService().findTrauBoardTypeByName(link.get(4));
                            trauBoardType.setId(trauBoardType.getId());
                            Site site = siteService.findByObjectIdAndVersionId(link.get(6),versionId);
                            invTrauBoard.setSiteId(site.getId());
                            UcmdbServiceProvider.getInstance().getTrauBoardService().saveTrauBoard(invTrauBoard, versionId, true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.trau-board.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}



}
