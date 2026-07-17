package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class FoCableEditComponent extends CableElementEditComponent<InvFOCable, FoCableType>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 9132821071165029322L;
	
	public FoCableEditComponent(String elementId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvFOCableService(), elementId, PossibleNodeType.FoCable, gmapBuilder);
		
	}


	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.FoCable;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
	    invElementBinder.writeBeanIfValid(editedElement);
	    
	    Set<InvOspPathway> selectedPathways = ospPathwayCb.getValue();
	    if (selectedPathways != null && !selectedPathways.isEmpty()) {
	        String pathwayIds = selectedPathways.stream()
	            .map(InvOspPathway::getId)
	            .filter(id -> id != null && !id.isEmpty())
	            .collect(Collectors.joining(","));
	            
	        String pathwayNames = selectedPathways.stream()
	            .map(InvOspPathway::getName)
	            .filter(name -> name != null && !name.isEmpty())
	            .collect(Collectors.joining(","));
	        
	        editedElement.setOspPathwayId(pathwayIds);
	        editedElement.setOspPathwayName(pathwayNames);
	       
	        editedElement.setOspPathways(selectedPathways);
	    } else {
	        editedElement.setOspPathwayId("");
	        editedElement.setOspPathwayName("");
	        editedElement.setOspPathways(new HashSet<>());
	    }
	    
	    List<InvOspPathway> invOspPathways = new ArrayList<>(selectedPathways);
	    UcmdbServices.getInstance().getFoCableService()
	        .saveFoCable(this.getEditedElement(), getSelectedVersionId(), false, invOspPathways);

	    this.forcePageLeaving = true;
	    UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_FO_CABLE);
	}
	@Override
	protected void initMap() {
		if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getFoCableLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setStrokeColor("red");
			});
		}
	}
	
	@Override
	public boolean includeMap() {

		return true;
	}

	@Override
	protected InvFOCable loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvFOCableService().findByNameAndVersionId(elementObjectId,getSelectedVersionId());
		else {
			this.editedElement=new InvFOCable();
		}
		invElementBinder = new Binder<InvFOCable>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected DataProvider<FoCableType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchFoCableTypes();
	}


	@Override
	protected DataProvider<InvOspPathway, String> getOspPathways() {
		if (editedElement.getId() == null) {
		   
		    return UcmdbServices.getInstance()
		                        .getUcmdbDataProvider()
		                        .fetchOspPathways(null, editedElement.getVersionId());
		}
		return UcmdbServices.getInstance()
		                    .getUcmdbDataProvider()
		                    .fetchOspPathways(editedElement.getOspPathwayId(), editedElement.getVersionId());

	}

}
