package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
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

public class MmeNetworkingForm extends AbstractAceElementEditComponent<InvMme> {

	protected static final String CONNECTEDMME = getTranslation("ucmdb.form.mme.connectedmme");
	protected static final String CONNECTEDMSS = getTranslation("ucmdb.form.mme.connectedmss");
	protected static final String CONNECTEDSGSN = getTranslation("ucmdb.form.mme.connectedsgsn");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	protected static final String SERVEDENODEB = getTranslation("ucmdb.form.mme.servedenodeb");
	protected static final String SERVEDSGW = getTranslation("ucmdb.form.mme.servedsgw");
	protected static final String SERVINGHSS = getTranslation("ucmdb.form.mme.servinghss");

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private MmeType mmeType;

	public MmeNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMmeService(), elementObjectId, possibleNodeType);

		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();
		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		
		List<ServedNode> servedNodes = new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode("Tracking Areas", PossibleNodeType.TAC));
		servedNodes.add(new ServedNode(SERVEDENODEB, PossibleNodeType.eNodeB));
		servedNodes.add(new ServedNode(SERVEDSGW, PossibleNodeType.SGW));
		servedNodes.add(new ServedNode(SERVINGHSS, PossibleNodeType.HSS));
		servedNodes.add(new ServedNode(CONNECTEDMME, PossibleNodeType.MME));
		servedNodes.add(new ServedNode(CONNECTEDSGSN, PossibleNodeType.SGSN));
		servedNodes.add(new ServedNode(CONNECTEDMSS, PossibleNodeType.MSS));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);

		Set<InvTrackingArea> selectedTacs = UcmdbServices.getInstance().getInvTrackingAreaService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);
		
		Set<InvENodeB> selectedENodeB =  UcmdbServices.getInstance().getInvENodeBService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedENodeBtoInvNode = selectedENodeB.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvSgw> selectedSgw =  UcmdbServices.getInstance().getInvSgwService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgwtoInvNode = selectedSgw.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvMme> selectedMme =  UcmdbServices.getInstance().getInvMmeService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMmetoInvNode = selectedMme.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvSgsn> selectedSgsn =  UcmdbServices.getInstance().getInvSgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgsntoInvNode = selectedSgsn.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvMss> selectedMss = UcmdbServices.getInstance().getInvMssService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedMsstoInvNode = selectedMss.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		Set<InvHss> selectedHss = UcmdbServices.getInstance().getInvHssService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedHsstoInvNode = selectedHss.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 	case eNodeB:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getServedENodeB,InvMme::setServedENodeB);
			 		comboNode.getValue().setValue(selectedENodeBtoInvNode);
		            this.editedElement.setServedENodeB(selectedENodeBtoInvNode); 
			 		break;
			 	case MME:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getServedMme,InvMme::setServedMme);
			 		comboNode.getValue().setValue(selectedMmetoInvNode);
		            this.editedElement.setServedMme(selectedMmetoInvNode); 
			 		break;
			 	case SGW:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getServedSgw, InvMme::setServedSgw);
		            comboNode.getValue().setValue(selectedSgwtoInvNode);
		            this.editedElement.setServedSgw(selectedSgwtoInvNode); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getServedSgsn,InvMme::setServedSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setServedSgsn(selectedSgsntoInvNode); 
			 		break;
			 	case MSS:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getServedMss,InvMme::setServedMss);
			 		comboNode.getValue().setValue(selectedMsstoInvNode);
		            this.editedElement.setServedMss(selectedMsstoInvNode); 
			 		break;
			 	case HSS:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getServedHss,InvMme::setServedHss);
			 		comboNode.getValue().setValue(selectedHsstoInvNode);
		            this.editedElement.setServedHss(selectedHsstoInvNode); 
			 		break;
				default:
					break;
				}
			}
		
		for (Entry<PossibleNodeType, MultiComboBox<InvTrackingArea>> comboNode : servedNodeForm.getTrackingAreaComboBoxes()
				.entrySet()) {
			switch (comboNode.getKey()) {
			case TAC:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMme::getTrackingArea,InvMme::setTrackingArea);
				comboNode.getValue().setValue(selectedTacs);
				this.editedElement.setTrackingArea(selectedTacs);
			default:
				break;
			}
		}
		
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}

	public Binder<InvMme> getBinder() {
		return invElementBinder;
	}

	public InvMme getinvMme() {
		return editedElement;
	}

	public MmeType getMmeType() {
		return mmeType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MME;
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
	protected InvMme loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvMmeService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				mmeType = UcmdbServices.getInstance().getMmeTypeService().loadById(editedElement.getTypeId());
		}
		invElementBinder = new Binder<InvMme>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMmeService().saveNetworkingMme(editedElement, getSelectedVersionId());
	    }
	}

	public void setMssType(MmeType mmeType) {
		this.mmeType = mmeType;
	}

}
