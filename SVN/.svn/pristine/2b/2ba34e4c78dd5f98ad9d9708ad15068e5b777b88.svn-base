package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.form.ServedNodeForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.binder.Binder;

public class SgsnNetworkingForm extends AbstractAceElementEditComponent<InvSgsn> {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected static final String _2GROUTINGAREAS = getTranslation("ucmdb.form.sgsn.2groutingareas");

	protected static final String _3GROUTINGAREAS = getTranslation("ucmdb.form.sgsn.3groutingareas");
	protected static final String CONNECTEDMME = getTranslation("ucmdb.form.sgsn.connectedmme");
	protected static final String CONNECTEDMSCMSS = getTranslation("ucmdb.form.sgsn.connectedmscmss");
	protected static final String CONNECTEDSGSN = getTranslation("ucmdb.form.sgsn.connectedsgsn");
	protected static final String CONNECTEDSGW = getTranslation("ucmdb.form.sgsn.connectedsgw");
	protected static final String SERVEDBSC = getTranslation("ucmdb.form.sgsn.servedbsc");
	protected static final String SERVEDRNC = getTranslation("ucmdb.form.sgsn.servedrnc");
	protected static final String SERVINGGGSN = getTranslation("ucmdb.form.sgsn.servingGgsn");
	protected static final String SERVINGHLRHSS = getTranslation("ucmdb.form.sgsn.servingHlrHss");
	
	private SgsnType sgsnType;
	
	public SgsnNetworkingForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvSgsnService(), elementObjectId, possibleNodeType);

		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(_2GROUTINGAREAS, PossibleNodeType.GSM_LAC));
		servedNodes.add(new ServedNode(_3GROUTINGAREAS, PossibleNodeType.UMTS_LAC));
		servedNodes.add(new ServedNode(SERVINGHLRHSS, PossibleNodeType.HLR, PossibleNodeType.HSS));
		servedNodes.add(new ServedNode(SERVINGGGSN, PossibleNodeType.GGSN));
		servedNodes.add(new ServedNode(CONNECTEDSGW, PossibleNodeType.SGW));
		servedNodes.add(new ServedNode(CONNECTEDSGSN, PossibleNodeType.SGSN));
		servedNodes.add(new ServedNode(CONNECTEDMME, PossibleNodeType.MME));
		servedNodes.add(new ServedNode(CONNECTEDMSCMSS, PossibleNodeType.MSC, PossibleNodeType.MSS));
		servedNodes.add(new ServedNode(SERVEDBSC, PossibleNodeType.BSC));
		servedNodes.add(new ServedNode(SERVEDRNC, PossibleNodeType.RNC));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);

		Set<InvLocationArea> selected2GLacs = UcmdbServices.getInstance().getInvLocationAreaService()
			    .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType)
			    .stream()
			    .filter(locationArea -> PossibleNodeType.GSM_LAC.equals(locationArea.getNodeType()))
			    .collect(Collectors.toSet());

			Set<InvLocationArea> selected3GLacs = UcmdbServices.getInstance().getInvLocationAreaService()
			    .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType)
			    .stream()
			    .filter(locationArea -> PossibleNodeType.UMTS_LAC.equals(locationArea.getNodeType()))
			    .collect(Collectors.toSet());
			
		//get selected Served Rnc
		Set<InvRnc> selectedRncs = UcmdbServices.getInstance().getInvRncService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedRnctoInvNode = selectedRncs.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		//get selected Served Bsc
		Set<InvBsc> selectedBscs = UcmdbServices.getInstance().getInvBscService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedBsctoInvNode = selectedBscs.stream()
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

		Set<InvMme> selectedMme =  UcmdbServices.getInstance().getInvMmeService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMmetoInvNode = selectedMme.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		
		Set<InvSgw> selectedSgw =  UcmdbServices.getInstance().getInvSgwService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgwtoInvNode = selectedSgw.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvGgsn> selectedGgsn =  UcmdbServices.getInstance().getInvGgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedGgsntoInvNode = selectedGgsn.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		
		Set<InvNode> selectedHlrHssNodes = new HashSet<>();
		selectedHlrHssNodes.addAll(UcmdbServices.getInstance().getInvHssService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));
		selectedHlrHssNodes.addAll(UcmdbServices.getInstance().getInvHlrService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));

		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 case HSS: case HLR:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getServingHlrHss,InvSgsn::setServingHlrHss);
			 		comboNode.getValue().setValue(selectedHlrHssNodes);
		            this.editedElement.setServingHlrHss(selectedHlrHssNodes); 
			 		break;
			 	case GGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getServingGgsn,InvSgsn::setServingGgsn);
			 		comboNode.getValue().setValue(selectedGgsntoInvNode);
		            this.editedElement.setServingGgsn(selectedGgsntoInvNode); 
			 		break;
			 	case SGW:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getConnectedSgw, InvSgsn::setConnectedSgw);
		            comboNode.getValue().setValue(selectedSgwtoInvNode);
		            this.editedElement.setConnectedSgw(selectedSgwtoInvNode); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getConnectedSgsn,InvSgsn::setConnectedSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setConnectedSgsn(selectedSgsntoInvNode); 
			 		break;
			 	case MME:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getConnectedMme,InvSgsn::setConnectedMme);
			 		comboNode.getValue().setValue(selectedMmetoInvNode);
		            this.editedElement.setConnectedMme(selectedMmetoInvNode); 
			 		break;
			 		
			 	case MSS: case MSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getConnectedMscMss,InvSgsn::setConnectedMscMss);
			 		comboNode.getValue().setValue(selectedMssMscNodes);
		            this.editedElement.setConnectedMscMss(selectedMssMscNodes); 
			 		break;
			 	case BSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getServedBsc,InvSgsn::setServedBsc);
			 		comboNode.getValue().setValue(selectedBsctoInvNode);
		            this.editedElement.setServedBsc(selectedBsctoInvNode); 
			 		break;
			 	case RNC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getServedRnc,InvSgsn::setServedRnc);
			 		comboNode.getValue().setValue(selectedRnctoInvNode);
		            this.editedElement.setServedRnc(selectedRnctoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
		 }
		
		for (Entry<PossibleNodeType, MultiComboBox<InvLocationArea>> comboNode : servedNodeForm.getLocationAreaComboBoxes()
		        .entrySet()) {
		    switch (comboNode.getKey()) {
		    
		        case GSM_LAC:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getServing2GLac, InvSgsn::setServing2GLac);
		            comboNode.getValue().setValue(selected2GLacs);
		            this.editedElement.setServing2GLac(selected2GLacs);
		            break;
		            
		        case UMTS_LAC:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvSgsn::getServing3GLac, InvSgsn::setServing3GLac);
		            comboNode.getValue().setValue(selected3GLacs);
		            this.editedElement.setServing3GLac(selected3GLacs);
		            break;
		        default:
		            break;
		    }
		}
		
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}

	public SgsnType getSgsnType() {
		return sgsnType;
	}

	public Binder<InvSgsn> getBinder() {
		return invElementBinder;
	}

	public InvSgsn getInvSgsn() {
		return editedElement;
	}
	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SGSN;
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	public void setInvSgsn(InvSgsn invSgsn) {
		this.editedElement = invSgsn;
	}
	@Override
	protected InvSgsn loadElement(String elementObjectId) {
		if (PossibleNodeType.SGSN.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvSgsnService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				sgsnType = UcmdbServices.getInstance().getSgsnTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvSgsn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getSgsnService().saveNetworkingSgsn(editedElement, getSelectedVersionId());
	    }
	}
	
}
