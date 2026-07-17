package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.form.ServedNodeForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.binder.Binder;

public class SgwNetworkingForm extends AbstractAceElementEditComponent<InvSgw> {

	protected static final String CONNECTEDSGSN = getTranslation("ucmdb.form.sgw.connectedsgsn");

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	protected static final String SERVEDENODEB = getTranslation("ucmdb.form.sgw.servedenodeb");
	protected static final String SERVINGMME = getTranslation("ucmdb.form.sgw.servingmme");
	protected static final String SERVINGPGW = getTranslation("ucmdb.form.sgw.servingpgw");

	private SgwType sgwType;


	public SgwNetworkingForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvSgwService(), elementObjectId, possibleNodeType);

		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		List<ServedNode> servedNodes = new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(SERVEDENODEB, PossibleNodeType.eNodeB));
		servedNodes.add(new ServedNode(SERVINGMME, PossibleNodeType.MME));
		servedNodes.add(new ServedNode(CONNECTEDSGSN, PossibleNodeType.SGSN));
		
		servedNodes.add(new ServedNode(SERVINGPGW, PossibleNodeType.PGW));
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);

		Set<InvENodeB> selectedENodeB =  UcmdbServices.getInstance().getInvENodeBService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedENodeBtoInvNode = selectedENodeB.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvSgsn> selectedSgsn =  UcmdbServices.getInstance().getInvSgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgsntoInvNode = selectedSgsn.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvMme> selectedMme =  UcmdbServices.getInstance().getInvMmeService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMmetoInvNode = selectedMme.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvPgw> selectedPgw =  UcmdbServices.getInstance().getInvPgwService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedPgwtoInvNode = selectedPgw.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 	case eNodeB:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgw::getServedENodeB,InvSgw::setServedENodeB);
			 		comboNode.getValue().setValue(selectedENodeBtoInvNode);
		            this.editedElement.setServedENodeB(selectedENodeBtoInvNode); 
			 		break;
			 	case MME:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgw::getServingMme,InvSgw::setServingMme);
			 		comboNode.getValue().setValue(selectedMmetoInvNode);
		            this.editedElement.setServingMme(selectedMmetoInvNode); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgw::getConnectedSgsn,InvSgw::setConnectedSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setConnectedSgsn(selectedSgsntoInvNode); 
			 		break;
			 	case PGW:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgw::getServingPgw,InvSgw::setServingPgw);
			 		comboNode.getValue().setValue(selectedPgwtoInvNode);
		            this.editedElement.setServingPgw(selectedPgwtoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
			 }
		
		
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}

	public Binder<InvSgw> getBinder() {
		return invElementBinder;
	}

	public InvSgw getInvSgw() {
		return editedElement;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SGW;
	}

	public SgwType getSgwType() {
		return sgwType;
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	@Override
	protected InvSgw loadElement(String elementObjectId) {
		if (PossibleNodeType.SGW.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvSgwService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				sgwType = UcmdbServices.getInstance().getSgwTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvSgw>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getsGWService().saveNetworkingSgw(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvSgw(InvSgw invSgw) {
		this.editedElement = invSgw;
	}

}
