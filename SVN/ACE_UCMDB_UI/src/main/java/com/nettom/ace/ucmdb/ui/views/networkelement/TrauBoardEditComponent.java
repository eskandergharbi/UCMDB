package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauBoardType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class TrauBoardEditComponent extends NetworkElementEditComponent<InvTrauBoard, TrauBoardType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3181344626970963033L;

	public TrauBoardEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvTrauBoardService(), elementId, PossibleNodeType.Trau_Board, gmapBuilder,InvTrauBoard.class);

	}

	@Override
	protected DataProvider<TrauBoardType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchTrauBoardTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getTrauBoardService().saveTrauBoard(editedElement,getSelectedVersionId(),false);
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/trau-board/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_TRAU_BOARD);
		}
		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Trau_Board;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getTrauLayerService().getLayerId();
	}
}
