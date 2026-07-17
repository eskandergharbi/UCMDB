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
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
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

public class BscNetworkingForm extends AbstractAceElementEditComponent<InvBsc>{

	/**
	 *
	 */
	private static final long serialVersionUID = 334478617717355019L;

	protected static final String TRAU_BOARDS = getTranslation("ucmdb.form.srancontroller.trauBoards");
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private ComboBox<Operator> operatorField;

	private List<Operator> operators;

	public BscNetworkingForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvBscService(),elementObjectId,possibleNodeType);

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
		
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(UcmdbConstant.SERVING_MSCMSS, PossibleNodeType.MSC, PossibleNodeType.MSS));
		servedNodes.add(new ServedNode(UcmdbConstant.SERVING_MGW, PossibleNodeType.MGW));
		servedNodes.add(new ServedNode(UcmdbConstant.SERVING_SGSN, PossibleNodeType.SGSN));

		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
 
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);
		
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
		
		Set<InvNode> selectedMssMscNodes = new HashSet<>();
		selectedMssMscNodes.addAll(UcmdbServices.getInstance().getInvMssService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));
		selectedMssMscNodes.addAll(UcmdbServices.getInstance().getInvMscService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));

	
		 for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 	case MSS: case MSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvBsc::getServingMssMsc,InvBsc::setServingMssMsc);
			 		comboNode.getValue().setValue(selectedMssMscNodes);
		            this.editedElement.setServingSgsn(selectedMssMscNodes); 
			 		break;
			 	case MGW:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvBsc::getServingMgw, InvBsc::setServingMgw);
		            comboNode.getValue().setValue(selectedMgwtoInvNode);
		            this.editedElement.setServingMgw(selectedMgwtoInvNode); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvBsc::getServingSgsn,InvBsc::setServingSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setServingSgsn(selectedSgsntoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
		 }
		elementPropertiesformLayout.add(operatorField);
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		this.invElementBinder.forField(operatorField).bind(InvBsc::getOperator,InvBsc::setOperator);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.BSC;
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
	@Override
	protected InvBsc loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			if( PossibleNodeType.BSC.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvBscService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			}else if(PossibleNodeType.SRanController.equals(nodeType)) {
				InvSRanController sranController =  UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(sranController.getId(), getSelectedVersionId());
			}
		}
		invElementBinder = new Binder<InvBsc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		 getLogger().info(this.editedElement.toString());
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getBscService().saveNetworkingBsc(editedElement, getSelectedVersionId());
	    }
	}
}
