package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class CopperCableEditComponent extends CableElementEditComponent<InvCopperCable, CopperCableType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5972057778859453021L;

	public CopperCableEditComponent(String elementId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvCopperCableService(), elementId, PossibleNodeType.CopperCable, gmapBuilder);
		
	}
	
	@Override
	protected DataProvider<CopperCableType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchCopperCableTypes();
	}


	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.CopperCable;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		List<InvOspPathway> invOspPathways = new ArrayList<>();
		if (editedElement.getOspPathWays() != null) {
		    invOspPathways.addAll(editedElement.getOspPathWays());
		}
		UcmdbServices.getInstance().getCopperCableService().saveCopperCable(this.getEditedElement(),false,invOspPathways, getSelectedVersionId());
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/copper-cable/" + this.editedElement.getName()+ "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_COPPER_CABLE);
	}

	@Override
	public boolean includeMap() {
		return true;
	}
	
	@Override
	protected InvCopperCable loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvCopperCableService().findByNameAndVersionId(elementObjectId,getSelectedVersionId());
		else {
			this.editedElement=new InvCopperCable();
		}
		invElementBinder = new Binder<InvCopperCable>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected DataProvider<InvOspPathway, String> getOspPathways() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchOspPathways(editedElement.getOspPathwayId(),editedElement.getVersionId());
	}

	@Override
	protected void initMap() {
		if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getCopperCableLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setStrokeColor("red");
			});
		}
	}

}
