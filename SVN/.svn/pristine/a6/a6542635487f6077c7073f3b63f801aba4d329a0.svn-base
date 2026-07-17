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
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class TwoGNetworkingForm extends AbstractAceElementEditComponent<InvBts> {

	protected static final String CONNECTED_RADIO_ANTENNA = getTranslation("ucmdb.view.node.connected.radio.antenna");
	protected static final String OPERATOR = getTranslation("ucmdb.form.bts.operator");
	private static final String PARENT_BSC = getTranslation("ucmdb.form.bts.parentNode");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private MultiselectComboBox<InvRadioAntenna> connectedRadioantennaField;
	private ComboBox<Operator> operatorField;
	private List<Operator> operators;

	private ComboBox<InvBsc> parentNodeField;
	Set<String> excludedNodes = new HashSet<>();

	public TwoGNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvBtsService(), elementObjectId, possibleNodeType);

		operatorField = new ComboBox<Operator>(OPERATOR);
		parentNodeField = new ComboBox<InvBsc>(PARENT_BSC);
		connectedRadioantennaField = new MultiselectComboBox<InvRadioAntenna>(CONNECTED_RADIO_ANTENNA);
		operatorField.setWidthFull();
		parentNodeField.setWidthFull();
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

		parentNodeField.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvBsc(getSelectedVersionId(),excludedNodes));
 		parentNodeField.setItemLabelGenerator(new ItemLabelGenerator<InvBsc>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvBsc item) {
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

		if (this.editedElement != null && this.editedElement.getInvSite() != null) {
			List<InvRadioAntenna> invRadioAntennas = UcmdbServices.getInstance().getInvRadioAntennaService()
					.findByVersionIdAndSite(getSelectedVersionId(), this.editedElement.getSiteId());

			if (invRadioAntennas != null) {
				connectedRadioantennaField.setItems(invRadioAntennas);
			} else {
				System.out.println("No antennas found for the given versionId: " + this.editedElement.getVersionId()
						+ ", and siteId: " + this.editedElement.getSiteId());
			}
		} else {
			getLogger().warn("Role2G or SiteId is null. Cannot populate connectedRadioantennaField.");
		}
		
		if (editedElement != null) {
			operatorField.setValue(editedElement.getOperator());
			parentNodeField.setValue(editedElement.getParentNode());
		}
		this.editedElement.setRadioAntennas(selectedRadioAntennas);
		connectedRadioantennaField.setValue(selectedRadioAntennas);
		this.invElementBinder.forField(operatorField).bind(InvBts::getOperator,InvBts::setOperator);
		this.invElementBinder.forField(parentNodeField).bind(InvBts::getParentNode,InvBts::setParentNode);
		this.invElementBinder.forField(connectedRadioantennaField).bind(InvBts::getRadioAntennas,InvBts::setRadioAntennas);
		elementPropertiesformLayout.add(operatorField, parentNodeField, connectedRadioantennaField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());

	}

	protected DataProvider<InvRadioAntenna, String> getConnectedRadioAntenna() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvRadioAntenna(getSelectedVersionId());
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.BTS;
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
	protected InvBts loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if (PossibleNodeType.BTS.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvBtsService()
						.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
			} else if (PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs = UcmdbServices.getInstance().getInvRanBsNodeService()
						.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(ranBs.getId(),
						getSelectedVersionId());
			}
		}
		invElementBinder = new Binder<InvBts>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getBtsService().saveNetworkingBts(editedElement, getSelectedVersionId());
	    }
	}

}
