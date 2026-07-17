package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.dto.ServedNode;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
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

public class PgwNetworkingForm extends AbstractAceElementEditComponent<InvPgw>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private PgwType pgwType;
	
	protected static final String SERVEDSGW = getTranslation("ucmdb.form.pgw.servedsgw");
	
	public PgwNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvPgwService(), elementObjectId, possibleNodeType);

		
		Label connectionsLabel = new Label("Connections");
		Hr connectionsHr = new Hr();

		HorizontalLayout connectionsLayout = new HorizontalLayout(connectionsLabel, connectionsHr);
		connectionsLayout.setWidthFull();
		connectionsLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel.getElement().getStyle().set("flexGrow", "0");
		connectionsHr.getElement().getStyle().set("flexGrow", "1");
		
		
		List<ServedNode> servedNodes=new ArrayList<ServedNode>();
		servedNodes.add(new ServedNode(SERVEDSGW, PossibleNodeType.SGW));
		
		ServedNodeForm servedNodeForm = new ServedNodeForm(editedElement == null?null:editedElement.getId(), servedNodes);
		
		Set<InvSgw> selectedSgw = UcmdbServices.getInstance().getInvSgwService()
                .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType);

		Set<InvNode> selectedSgwtoInvNode = selectedSgw.stream()
			    .map(InvNode.class::cast)
			    .collect(Collectors.toSet());
		
		for (Entry<PossibleNodeType, MultiComboBox<InvNode>> comboNode : servedNodeForm.getNodeTypeComboBoxes().entrySet()) {

			switch (comboNode.getKey()) {
			case SGW:
				this.invElementBinder.forField(comboNode.getValue()).bind(InvPgw::getServedSgw, InvPgw::setServedSgw);
				comboNode.getValue().setValue(selectedSgwtoInvNode);
				this.editedElement.setServedSgw(selectedSgwtoInvNode);
				break;
			default:
				break;
			}
		}

		elementDetailsLayout.add(connectionsLayout,servedNodeForm);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(servedNodeForm.getFormLayout().getChildren());
		}
	
	public InvPgw getinvPgw() {
		return editedElement;
	}

	public Binder<InvPgw> getBinder() {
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
		return PointElementType.PGW;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getPgwService().saveNetworkingPgw(editedElement, getSelectedVersionId());
	    }
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
	public PgwType getPgwType() {
		return pgwType;
	}

	public void setPgwType(PgwType pgwType) {
		this.pgwType = pgwType;
	}

	
	@Override
	protected InvPgw loadElement(String elementObjectId) {
		
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvPgwService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
		invElementBinder = new Binder<InvPgw>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
