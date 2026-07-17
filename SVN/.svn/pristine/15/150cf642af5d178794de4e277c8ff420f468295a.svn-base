package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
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

public class MscNetworkingForm extends AbstractAceElementEditComponent<InvMsc>{

	private MscType mscType;
	protected static final String CONNECTEDMSCMSS = getTranslation("ucmdb.form.msc.connectedmscmss");
	protected static final String SERVEDMGW = getTranslation("ucmdb.form.msc.servedmgw");
	protected static final String SERVINGHLRHSS = getTranslation("ucmdb.form.msc.servinghlrhss");
	protected static final String CONNECTEDSGSN = getTranslation("ucmdb.form.msc.connectedsgsn");
	protected static final String SERVEDBSC = getTranslation("ucmdb.form.msc.servedbsc");
	protected static final String SERVEDRNC = getTranslation("ucmdb.form.msc.servedrnc");

	
	public MscNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMscService(), elementObjectId, possibleNodeType);

		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode("2G Location Areas", PossibleNodeType.GSM_LAC));
		servedNodes.add(new ServedNode("3G Location Areas", PossibleNodeType.UMTS_LAC));
		servedNodes.add(new ServedNode(CONNECTEDMSCMSS, PossibleNodeType.MSC, PossibleNodeType.MSS));
		servedNodes.add(new ServedNode(SERVEDMGW, PossibleNodeType.MGW));
		servedNodes.add(new ServedNode(SERVINGHLRHSS, PossibleNodeType.HLR, PossibleNodeType.HSS));
		servedNodes.add(new ServedNode(CONNECTEDSGSN, PossibleNodeType.SGSN));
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
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>>  comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {
			
			 switch (comboNode.getKey()) {
			 case HSS: case HLR:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMsc::getServingHlrHss,InvMsc::setServingHlrHss);
			 		comboNode.getValue().setValue(selectedHlrHssNodes);
		            this.editedElement.setServingHlrHss(selectedHlrHssNodes); 
			 		break;
				case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMsc::getConnectedSgsn,InvMsc::setConnectedSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setConnectedSgsn(selectedSgsntoInvNode); 
			 		break;
				case MSS: case MSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMsc::getConnectedMscMss,InvMsc::setConnectedMscMss);
			 		comboNode.getValue().setValue(selectedMssMscNodes);
		            this.editedElement.setConnectedMscMss(selectedMssMscNodes); 
			 		break;
			 	case BSC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMsc::getServedBsc,InvMsc::setServedBsc);
			 		comboNode.getValue().setValue(selectedBsctoInvNode);
		            this.editedElement.setServedBsc(selectedBsctoInvNode); 
			 		break;
			 	case RNC:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMsc::getServedRnc,InvMsc::setServedRnc);
			 		comboNode.getValue().setValue(selectedRnctoInvNode);
		            this.editedElement.setServedRnc(selectedRnctoInvNode); 
			 		break;
			 	case MGW:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvMsc::getServedRnc,InvMsc::setServedMgw);
			 		comboNode.getValue().setValue(selectedMgwtoInvNode);
		            this.editedElement.setServedMgw(selectedMgwtoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
		 }
		
		
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
	}

	public InvMsc getinvMsc() {
		return editedElement;
	}

	public Binder<InvMsc> getBinder() {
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
		return PointElementType.MSC;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMscService().saveNetworkingMsc(editedElement, getSelectedVersionId());
	    }
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
	public MscType getMscType() {
		return mscType;
	}

	public void setMscType(MscType mscType) {
		this.mscType = mscType;
	}

	@Override
	protected InvMsc loadElement(String elementObjectId) {
		if (PossibleNodeType.MSC.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvMscService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				mscType = UcmdbServices.getInstance().getMscTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvMsc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
