package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class CoaxCableEditComponent extends CableElementEditComponent<InvCoaxCable, CoaxCableType>{
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4957462917911442510L;

	public CoaxCableEditComponent(String elementId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvCoaxCableService(), elementId, PossibleNodeType.COAX_CABLE, gmapBuilder);
		
	}

	@Override
	protected DataProvider<CoaxCableType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchCoaxCableTypes();
	}

	@Override
	protected DataProvider<InvOspPathway, String> getOspPathways() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchOspPathways(editedElement.getOspPathwayId(),editedElement.getVersionId());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.COAX_CABLE;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		List<InvOspPathway> invOspPathways = new ArrayList<>();
		if (editedElement.getOspPathWays() != null) {
		    invOspPathways.addAll(editedElement.getOspPathWays());
		}
		UcmdbServices.getInstance().getCoaxCableService().saveCoaxCable(this.getEditedElement(),false,invOspPathways, getSelectedVersionId());
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/coax-cable/" + this.editedElement.getName()+ "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_COAX_CABLE);
	}

	@Override
	protected InvCoaxCable loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvCoaxCableService().findByNameAndVersionId(elementObjectId,getSelectedVersionId());
		else {
			this.editedElement=new InvCoaxCable();
		}
		invElementBinder = new Binder<InvCoaxCable>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	@Override
	public boolean includeMap() {
		return true;
	}
	
	@Override
	protected void initMap() {
		if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getCoaxCableLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setStrokeColor("red");
			});
		}
	}

}
