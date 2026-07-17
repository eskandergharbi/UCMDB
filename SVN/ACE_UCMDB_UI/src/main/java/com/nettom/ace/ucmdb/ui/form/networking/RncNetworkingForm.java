package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.form.ServedNodeForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.binder.Binder;

public class RncNetworkingForm extends AbstractAceElementEditComponent<InvRnc> {

	protected static final String CONNECTEDRNC = getTranslation("ucmdb.form.srancontroller.connectedRnc");

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private ComboBox<Operator> operatorField;
	private List<Operator> operators;

	public RncNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvRncService(), elementObjectId, possibleNodeType);

		operatorField = new ComboBox<Operator>(UcmdbConstant.OPERATOR);
		operatorField.setWidthFull();
		operators = UcmdbServices.getInstance().getOperatorService().findAnyMatching();
		operatorField.setItems(operators);
		operatorField.setItemLabelGenerator(new ItemLabelGenerator<Operator>() {
			private static final long serialVersionUID = 1L;
			@Override
			public String apply(Operator item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});

		if (editedElement != null) {
			operatorField.setValue(editedElement.getOperator());
		}
		
		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");

		List<ServedNode> servedNodes = new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(UcmdbConstant.CONNECTEDRNC, PossibleNodeType.RNC));
		servedNodes.add(new ServedNode(UcmdbConstant.SERVING_MSCMSS, PossibleNodeType.MSC, PossibleNodeType.MSS));
		servedNodes.add(new ServedNode(UcmdbConstant.SERVING_MGW, PossibleNodeType.MGW));
		servedNodes.add(new ServedNode(UcmdbConstant.SERVING_SGSN, PossibleNodeType.SGSN));

		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);
		
		Set<InvRnc> selectedRncs = UcmdbServices.getInstance().getInvRncService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), nodeType);

		Set<InvNode> selectedRnctoInvNode = selectedRncs.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvNode> selectedMssMscNodes = new HashSet<>();
		selectedMssMscNodes.addAll(UcmdbServices.getInstance().getInvMssService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));
		selectedMssMscNodes.addAll(UcmdbServices.getInstance().getInvMscService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));

		Set<InvMgw> selectedMgws = UcmdbServices.getInstance().getInvMgwService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMgwtoInvNode = selectedMgws.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvSgsn> selectedSgsn =  UcmdbServices.getInstance().getInvSgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgsntoInvNode = selectedSgsn.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 	case RNC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvRnc::getServingRnc,InvRnc::setServingRnc);
			 		comboNode.getValue().setValue(selectedRnctoInvNode);
		            this.editedElement.setServingRnc(selectedRnctoInvNode); 
			 		break;
			 	case MSS: case MSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvRnc::getServingMssMsc,InvRnc::setServingMssMsc);
			 		comboNode.getValue().setValue(selectedMssMscNodes);
		            this.editedElement.setServingMssMsc(selectedMssMscNodes); 
			 		break;
			 	case MGW:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvRnc::getServingMgw, InvRnc::setServingMgw);
		            comboNode.getValue().setValue(selectedMgwtoInvNode);
		            this.editedElement.setServingMgw(selectedMgwtoInvNode); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvRnc::getServingSgsn,InvRnc::setServingSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setServingSgsn(selectedSgsntoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
		 }
		
		elementPropertiesformLayout.add(operatorField);
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		this.invElementBinder.forField(operatorField).bind(InvRnc::getOperator,InvRnc::setOperator);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}


	public Binder<InvRnc> getBinder() {
		return invElementBinder;
	}

	public InvRnc getInvRnc() {
		return editedElement;
	}

	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.RNC;
	}

	@Override
	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	public void setInvRnc(InvRnc invRnc) {
		this.editedElement = invRnc;
	}

	@Override
	protected InvRnc loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			if( PossibleNodeType.RNC.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvRncService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			}else if(PossibleNodeType.SRanController.equals(nodeType)) {
				InvSRanController sranController =  UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(sranController.getId(), getSelectedVersionId());
			}
		}
		invElementBinder = new Binder<InvRnc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	@Override
	protected void saveAction() throws UcmdbException {
		 getLogger().info(this.editedElement.toString());
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getRncService().saveNetworkingRnc(editedElement, getSelectedVersionId());
	    }
	}
}
