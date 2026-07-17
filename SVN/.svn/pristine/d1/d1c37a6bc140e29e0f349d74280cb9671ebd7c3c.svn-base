package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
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

public class MssNetworkingForm extends AbstractAceElementEditComponent<InvMss> {

	private static final long serialVersionUID = 3375827726719342486L;

	protected static final String CONNECTEDMME = getTranslation("ucmdb.form.mss.connectedmme");
	protected static final String CONNECTEDMSCMSS = getTranslation("ucmdb.form.mss.connectedmscmss");
	protected static final String CONNECTEDRNC = getTranslation("ucmdb.form.srancontroller.connectedRnc");
	protected static final String CONNECTEDSGSN = getTranslation("ucmdb.form.mss.connectedsgsn");
	protected static final String SERVEDBSC = getTranslation("ucmdb.form.mss.servedbsc");
	protected static final String SERVEDMGW = getTranslation("ucmdb.form.mss.servedmgw");
	protected static final String SERVEDRNC = getTranslation("ucmdb.form.mss.servedrnc");
	protected static final String TWOGLAC = getTranslation("ucmdb.form.mss.twoglac");
	protected static final String THREEGLAC = getTranslation("ucmdb.form.mss.threeglac");
	protected static final String SERVINGHLRHSS = getTranslation("ucmdb.form.mss.servinghlrhss");
	private MssType mssType;

	public MssNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMssService(), elementObjectId, possibleNodeType);

		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		List<ServedNode> servedNodes = new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(TWOGLAC, PossibleNodeType.GSM_LAC));
		servedNodes.add(new ServedNode(THREEGLAC, PossibleNodeType.UMTS_LAC));
		servedNodes.add(new ServedNode(CONNECTEDMSCMSS, PossibleNodeType.MSC, PossibleNodeType.MSS));
		servedNodes.add(new ServedNode(SERVEDMGW, PossibleNodeType.MGW));
		servedNodes.add(new ServedNode(SERVINGHLRHSS, PossibleNodeType.HLR, PossibleNodeType.HSS));
		servedNodes.add(new ServedNode(CONNECTEDSGSN, PossibleNodeType.SGSN));
		servedNodes.add(new ServedNode(CONNECTEDMME, PossibleNodeType.MME));
		servedNodes.add(new ServedNode(SERVEDBSC, PossibleNodeType.BSC));
		servedNodes.add(new ServedNode(SERVEDRNC, PossibleNodeType.RNC));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);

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

		
		Set<InvNode> selectedHlrHssNodes = new HashSet<>();
		selectedHlrHssNodes.addAll(UcmdbServices.getInstance().getInvHssService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));
		selectedHlrHssNodes.addAll(UcmdbServices.getInstance().getInvHlrService()
		                                  .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType));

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
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>> comboNode : servedNodeForm.getNodeTypeComboBoxes()
				.entrySet()) {

			switch (comboNode.getKey()) {
			case HSS:
			case HLR:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getServingHlrHss,
						InvMss::setServingHlrHss);
				comboNode.getValue().setValue(selectedHlrHssNodes);
				this.editedElement.setServingHlrHss(selectedHlrHssNodes);
				break;
			case MGW:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getServingMgw, InvMss::setServingMgw);
				comboNode.getValue().setValue(selectedMgwtoInvNode);
				this.editedElement.setServingMgw(selectedMgwtoInvNode);
				break;
			case SGSN:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getConnectedSgsn,
						InvMss::setConnectedSgsn);
				comboNode.getValue().setValue(selectedSgsntoInvNode);
				this.editedElement.setConnectedSgsn(selectedSgsntoInvNode);
				break;
			case MME:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getConnectedMme,
						InvMss::setConnectedMme);
				comboNode.getValue().setValue(selectedMmetoInvNode);
				this.editedElement.setConnectedMme(selectedMmetoInvNode);
				break;

			case MSS:
			case MSC:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getConnectedMscMss,
						InvMss::setConnectedMscMss);
				comboNode.getValue().setValue(selectedMssMscNodes);
				this.editedElement.setConnectedMscMss(selectedMssMscNodes);
				break;
			case BSC:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getServedBsc, InvMss::setServedBsc);
				comboNode.getValue().setValue(selectedBsctoInvNode);
				this.editedElement.setServedBsc(selectedBsctoInvNode);
				break;
			case RNC:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getServedRnc, InvMss::setServedRnc);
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
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getServing2GLac, InvMss::setServing2GLac);
		            comboNode.getValue().setValue(selected2GLacs);
		            this.editedElement.setServing2GLac(selected2GLacs);
		            break;
		            
		        case UMTS_LAC:
		            this.invElementBinder.forField(comboNode.getValue()).bind(InvMss::getServing3GLac, InvMss::setServing3GLac);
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

	public Binder<InvMss> getBinder() {
		return invElementBinder;
	}

	public InvMss getinvMss() {
		return editedElement;
	}

	public MssType getMssType() {
		return mssType;
	}
	public void setMssType(MssType mssType) {
		this.mssType = mssType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MSS;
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
	protected InvMss loadElement(String elementObjectId) {
		
		if (PossibleNodeType.MSS.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvMssService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				mssType = UcmdbServices.getInstance().getMssTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvMss>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMssService().saveNetworkingMss(editedElement, getSelectedVersionId());
	    }
	}

}