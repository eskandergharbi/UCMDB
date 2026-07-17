package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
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

public class GgsnNetworkingForm extends AbstractAceElementEditComponent<InvGgsn>{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private GgsnType ggsnType;
	protected static final String SERVEDSGSN = getTranslation("ucmdb.form.ggsn.servedsgsn");
	protected static final String SERVEDHLRHSS = getTranslation("ucmdb.form.ggsn.servedhlrhss");

	
	public GgsnNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvGgsnService(), elementObjectId, possibleNodeType);
		
		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
	
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(SERVEDSGSN, PossibleNodeType.SGSN));
		servedNodes.add(new ServedNode(SERVEDHLRHSS, PossibleNodeType.HLR, PossibleNodeType.HSS));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);
		
		Set<InvSgsn> selectedSgsn =  UcmdbServices.getInstance().getInvSgsnService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgsntoInvNode = selectedSgsn.stream()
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
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvGgsn::getServedHlrHss,InvGgsn::setServedHlrHss);
			 		comboNode.getValue().setValue(selectedHlrHssNodes);
		            this.editedElement.setServedHlrHss(selectedHlrHssNodes); 
			 		break;
			 	case SGSN:
			 		this.invElementBinder.forField(comboNode.getValue()).bind(InvGgsn::getServedSgsn,InvGgsn::setServedSgsn);
			 		comboNode.getValue().setValue(selectedSgsntoInvNode);
		            this.editedElement.setServedSgsn(selectedSgsntoInvNode); 
			 		break;
			 	default:
			 		break;
			 }
		 }
		
		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
		
	}
	
	public InvGgsn getinvGgsn() {
		return editedElement;
	}

	public Binder<InvGgsn> getBinder() {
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
		return PointElementType.GGSN;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getGgsnService().saveNetworkingGgsn(editedElement, getSelectedVersionId());
	    }
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
	public GgsnType getGgsnType() {
		return ggsnType;
	}

	public void setGgsnType(GgsnType ggsnType) {
		this.ggsnType = ggsnType;
	}

	
	@Override
	protected InvGgsn loadElement(String elementObjectId) {
		if (PossibleNodeType.GGSN.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvGgsnService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				ggsnType = UcmdbServices.getInstance().getGgsnTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvGgsn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
