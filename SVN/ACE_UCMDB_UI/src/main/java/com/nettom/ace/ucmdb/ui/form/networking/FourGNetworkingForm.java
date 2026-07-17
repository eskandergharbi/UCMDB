package com.nettom.ace.ucmdb.ui.form.networking;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;

public class FourGNetworkingForm extends AbstractAceElementEditComponent<InvENodeB> {

	protected static final String CONNECTED_RADIO_ANTENNA = getTranslation("ucmdb.view.node.connected.radio.antenna");
	private static final String ENODEB = getTranslation("ucmdb.view.node.connected.enodeb");
	private static final String MME = getTranslation("ucmdb.view.node.parent.mme");
	protected static final String OPERATOR = getTranslation("ucmdb.form.bts.operator");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final String SGW = getTranslation("ucmdb.view.node.parent.sgw");

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private MultiComboBox<InvENodeB> connectedEnodeBField;
	private MultiComboBox<InvRadioAntenna> connectedRadioantennaField;
	private ComboBox<Operator> operatorField;
	private List<Operator> operators;
	private MultiComboBox<InvMme> parentMmeField;

	private MultiComboBox<InvSgw> parentSgwField;
	Set<String> excludedNodes = new HashSet<>();

	public FourGNetworkingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvENodeBService(), elementObjectId, possibleNodeType);
		operatorField = new ComboBox<Operator>(OPERATOR);
		connectedRadioantennaField = new MultiComboBox<InvRadioAntenna>(CONNECTED_RADIO_ANTENNA);
		parentMmeField = new MultiComboBox<InvMme>(MME);
		parentSgwField = new MultiComboBox<InvSgw>(SGW);
		connectedEnodeBField = new MultiComboBox<InvENodeB>(ENODEB);
		
		excludedNodes.add(this.editedElement.getId());
		
		// Operator field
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
		
		
		//Connected SGW field
		parentSgwField.setWidthFull();
		parentSgwField.setItemLabelGenerator(new ItemLabelGenerator<InvSgw>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSgw item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		
		Set<InvSgw> selectedParentSGW = UcmdbServices.getInstance()
		        .getInvSgwService()
		        .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(),this.nodeType);
		parentSgwField.setDataProvider(getParentSGW());

		
		
		//Connected ENodeB Field
		connectedEnodeBField.setWidthFull();
		connectedEnodeBField.setItemLabelGenerator(new ItemLabelGenerator<InvENodeB>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvENodeB item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		Set<InvENodeB> selectedENodeB = UcmdbServices.getInstance()
		        .getInvENodeBService()
		        .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(),this.nodeType);
		connectedEnodeBField.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvENodeB(getSelectedVersionId(),excludedNodes));

		
		//Connected Radio Antenna
		connectedRadioantennaField.setWidthFull();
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
			System.out.println("Role4G or SiteId is null. Cannot populate connectedRadioantennaField.");
		}


		//Connected MME Field
		parentMmeField.setWidthFull();
		parentMmeField.setItemLabelGenerator(new ItemLabelGenerator<InvMme>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvMme item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		Set<InvMme> selectedParentMME = UcmdbServices.getInstance()
		        .getInvMmeService()
		        .findByVersionIdAndConnectedNode(getSelectedVersionId(), this.editedElement.getId(),this.nodeType);
		parentMmeField.setDataProvider(getParentMME());

		if (editedElement != null) {
			operatorField.setValue(editedElement.getOperator());
		    parentMmeField.setValue(editedElement.getParentMme());
		}
		
		this.editedElement.setParentSgw(selectedParentSGW);
		parentSgwField.setValue(selectedParentSGW);
		
		this.editedElement.setParentMme(selectedParentMME);
		parentMmeField.setValue(selectedParentMME);
		
		this.editedElement.setConnectedENodeB(selectedENodeB);
		connectedEnodeBField.setValue(selectedENodeB);
		
		this.editedElement.setRadioAntennas(selectedRadioAntennas);
		connectedRadioantennaField.setValue(selectedRadioAntennas);
		
		this.invElementBinder.forField(operatorField).bind(InvENodeB::getOperator,InvENodeB::setOperator);
		this.invElementBinder.forField(parentMmeField).bind(InvENodeB::getParentMme,InvENodeB::setParentMme);
		this.invElementBinder.forField(parentSgwField).bind(InvENodeB::getParentSgw,InvENodeB::setParentSgw);
		this.invElementBinder.forField(connectedEnodeBField).bind(InvENodeB::getConnectedENodeB,InvENodeB::setConnectedENodeB);
		this.invElementBinder.forField(connectedRadioantennaField).bind(InvENodeB::getRadioAntennas,InvENodeB::setRadioAntennas);
		elementPropertiesformLayout.add(operatorField, parentMmeField, parentSgwField, connectedEnodeBField,connectedRadioantennaField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	protected DataProvider<InvRadioAntenna, String> getConnectedRadioAntenna() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvRadioAntenna(getSelectedVersionId());
	}

	protected DataProvider<InvMme, String> getParentMME() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvMME(getSelectedVersionId(), excludedNodes);
	}

	protected DataProvider<InvSgw, String> getParentSGW() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSGW(getSelectedVersionId(), excludedNodes);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.eNodeB;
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
	protected InvENodeB loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if (PossibleNodeType.eNodeB.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvENodeBService()
						.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
			} else if (PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs = UcmdbServices.getInstance().getInvRanBsNodeService()
						.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(ranBs.getId(),
						getSelectedVersionId());
			}
		}
		invElementBinder = new Binder<InvENodeB>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getENodeBService().saveNetworkingENodeB(editedElement, getSelectedVersionId());
	    }
	}

}
