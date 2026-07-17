package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.form.ServedNodeForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.binder.Binder;

public class MgwNetworkingForm extends AbstractAceElementEditComponent<InvMgw>{

	
	private MgwType mgwType;
	protected static final String SERVEDBSC = getTranslation("ucmdb.form.mgw.servedbsc");
	protected static final String SERVEDRNC = getTranslation("ucmdb.form.mgw.servedrnc");
	protected static final String SERVINGMSS = getTranslation("ucmdb.form.mgw.servingmss");
	protected static final String CONNECTEDMGW = getTranslation("ucmdb.form.mgw.connectedmgw");
	
	public MgwNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMgwService(), elementObjectId, possibleNodeType);
		
		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();
		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(SERVINGMSS, PossibleNodeType.MSS));
		servedNodes.add(new ServedNode(CONNECTEDMGW, PossibleNodeType.MGW));
		servedNodes.add(new ServedNode(SERVEDBSC, PossibleNodeType.BSC));
		servedNodes.add(new ServedNode(SERVEDRNC, PossibleNodeType.RNC));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);

		Set<InvMgw> selectedMgws = UcmdbServices.getInstance().getInvMgwService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMgwtoInvNode = selectedMgws.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvRnc> selectedRncs = UcmdbServices.getInstance().getInvRncService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedRnctoInvNode = selectedRncs.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvBsc> selectedBscs = UcmdbServices.getInstance().getInvBscService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedBsctoInvNode = selectedBscs.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvMss> selectedMss = UcmdbServices.getInstance().getInvMssService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMsstoInvNode = selectedMss.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		

		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 	case BSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMgw::getServingBsc,InvMgw::setServingBsc);
			 		comboNode.getValue().setValue(selectedBsctoInvNode);
		            this.editedElement.setServingBsc(selectedBsctoInvNode); 
			 		break;
			 	case RNC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMgw::getServingRnc,InvMgw::setServingRnc);
			 		comboNode.getValue().setValue(selectedRnctoInvNode);
		            this.editedElement.setServingRnc(selectedRnctoInvNode); 
			 		break;
			 	case MGW:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMgw::getServingRnc,InvMgw::setServingMgw);
			 		comboNode.getValue().setValue(selectedMgwtoInvNode);
		            this.editedElement.setServingMgw(selectedMgwtoInvNode); 
			 		break;
			 	case MSS:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMgw::getServingMss,InvMgw::setServingMss);
			 		comboNode.getValue().setValue(selectedMsstoInvNode);
		            this.editedElement.setServingMss(selectedMsstoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
		}
			 
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}
	
	public InvMgw getinvMgw() {
		return editedElement;
	}

	public Binder<InvMgw> getBinder() {
		return invElementBinder;
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MGW;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMgwService().saveNetworkingMgw(editedElement, getSelectedVersionId());
	    }
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
	public MgwType getMgwType() {
		return mgwType;
	}

	public void setMgwType(MgwType mgwType) {
		this.mgwType = mgwType;
	}


	@Override
	protected InvMgw loadElement(String elementObjectId) {
		if (PossibleNodeType.MGW.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvMgwService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				mgwType = UcmdbServices.getInstance().getMgwTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvMgw>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
