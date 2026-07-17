package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.vaadin.gatanaso.MultiselectComboBox;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class ThreeGNetworkingForm extends AbstractAceElementEditComponent<InvNodeB>{

	protected static final String CONNECTED_RADIO_ANTENNA = getTranslation("ucmdb.view.node.connected.radio.antenna");
	protected static final String OPERATOR = getTranslation("ucmdb.form.bts.operator");
	private static final String PARENT_RNC = getTranslation("ucmdb.form.nodeb.parentNode");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	Set<String> excludedNodes = new HashSet<>();
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private MultiselectComboBox<InvRadioAntenna> connectedRadioantennaField;
	private ComboBox<Operator> operatorField;
	private List<Operator> operators;

	private ComboBox<InvRnc> parentRncField;

	public ThreeGNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvNodeBService(),elementObjectId,possibleNodeType);


		operatorField = new ComboBox<Operator>(OPERATOR);
		parentRncField = new ComboBox<InvRnc>(PARENT_RNC);
		connectedRadioantennaField = new MultiselectComboBox<InvRadioAntenna>(CONNECTED_RADIO_ANTENNA);
		operatorField.setWidthFull();
		parentRncField.setWidthFull();
		connectedRadioantennaField.setWidthFull();
		excludedNodes.add(this.editedElement.getId());

		operators = UcmdbServices.getInstance().getOperatorService().findAnyMatching();
		operatorField.setItems(operators);
		operatorField.setItemLabelGenerator(new ItemLabelGenerator<Operator>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(Operator item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});

		parentRncField.setItemLabelGenerator(new ItemLabelGenerator<InvRnc>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvRnc item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		parentRncField.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvRnc(getSelectedVersionId(),excludedNodes));
		parentRncField.setItemLabelGenerator(new ItemLabelGenerator<InvRnc>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvRnc item) {
				return item != null && item.getObjectId() != null ? item.getObjectId() : "";
			}
		});


		connectedRadioantennaField.setItemLabelGenerator(new ItemLabelGenerator<InvRadioAntenna>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvRadioAntenna item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		
		Set<InvRadioAntenna> selectedRadioAntennas = UcmdbServices.getInstance()
		        .getInvRadioAntennaService()
		        .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(), this.nodeType.toString());

		if(this.editedElement != null && this.editedElement.getInvSite() != null) {
			List<InvRadioAntenna> invRadioAntennas = UcmdbServices.getInstance()
					.getInvRadioAntennaService()
					.findByVersionIdAndSite(getSelectedVersionId(),this.editedElement.getSiteId());

			if(invRadioAntennas != null) {
				connectedRadioantennaField.setItems(invRadioAntennas);
			} else {
				System.out.println("No antennas found for the given versionId: "+this.editedElement.getVersionId()+", and siteId: "+this.editedElement.getSiteId());
			}
		}else {
			System.out.println("Role3G or SiteId is null. Cannot populate connectedRadioantennaField.");
		}

		if (editedElement != null) {
			operatorField.setValue(editedElement.getOperator());
			parentRncField.setValue(editedElement.getParentNodeRnc());
		}
		this.editedElement.setRadioAntennas(selectedRadioAntennas);
		connectedRadioantennaField.setValue(selectedRadioAntennas);
		this.invElementBinder.forField(operatorField).bind(InvNodeB::getOperator,InvNodeB::setOperator);
		this.invElementBinder.forField(parentRncField).bind(InvNodeB::getParentNodeRnc,InvNodeB::setParentNodeRnc);
		this.invElementBinder.forField(connectedRadioantennaField).bind(InvNodeB::getRadioAntennas,InvNodeB::setRadioAntennas);
		elementPropertiesformLayout.add(operatorField, parentRncField, connectedRadioantennaField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());

	}



	protected DataProvider<InvRadioAntenna, String> getConnectedRadioAntenna() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvRadioAntenna(getSelectedVersionId());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.NodeB;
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
	protected InvNodeB loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			if(PossibleNodeType.NodeB.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvNodeBService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			}else if(PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs =  UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(ranBs.getId(), getSelectedVersionId());
			}
		}
		invElementBinder = new Binder<InvNodeB>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getNodeBService().saveNetworkingNodeB(editedElement, getSelectedVersionId());
	    }
	}

}
