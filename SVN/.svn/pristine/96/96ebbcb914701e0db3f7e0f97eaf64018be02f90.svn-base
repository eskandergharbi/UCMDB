package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class FourGDimensioningForm extends AbstractAceElementEditComponent<InvENodeB> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private NumberField downlinkPeakThroughput;
	private ENodeBType eNodeBType;
	private NumberField maxnbofcells;
	private NumberField maxnbofusersSupp;
	private NumberField maxnbOutgoingsPorts;
	private NumberField txtMaxPowerinDownlink;
	private NumberField uplinkPeakThroughput;

	public FourGDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvENodeBService(), elementObjectId, possibleNodeType);
		maxnbOutgoingsPorts = new NumberField(UcmdbConstant.MAX_NB_OUT_GOINGS);
		maxnbofusersSupp = new NumberField(UcmdbConstant.MAX_NB_USERS_SUPP);
		uplinkPeakThroughput = new NumberField(UcmdbConstant.UPLINK_PEAK);
		downlinkPeakThroughput = new NumberField(UcmdbConstant.DOWNLINK_PEAK);
		txtMaxPowerinDownlink = new NumberField(UcmdbConstant.MAX_POWER_DOWNLINK);
		maxnbofcells = new NumberField(UcmdbConstant.MAX_NB_CELLS);

		invElementBinder.forField(maxnbofcells)
		 .withNullRepresentation(null)
		 .withConverter(
		            value -> value == null ? null : value.longValue(),
		            value -> value == null ? null : value.doubleValue()
		        )
				.withValidator(value -> value == null || value >= 0,
					UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CELLS))
				.bind(InvENodeB::getMaxNbOfCells, InvENodeB::setMaxNbOfCells);

		invElementBinder.forField(maxnbOutgoingsPorts)
		.withConverter(
	            value -> value == null ? null : value.longValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
				.withValidator(value -> value == null || value >= 0,
						UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields",
								UcmdbConstant.MAX_NB_OUT_GOINGS))
				.bind(InvENodeB::getMaxNbOutgoingsPorts, InvENodeB::setMaxNbOutgoingsPorts);

		invElementBinder.forField(maxnbofusersSupp)
		.withConverter(
	            value -> value == null ? null : value.longValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
				.withValidator(value -> value == null || value >= 0,
						UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields",
								UcmdbConstant.MAX_NB_USERS_SUPP))
				.bind(InvENodeB::getMaxNbUsersSupported, InvENodeB::setMaxNbUsersSupported);

		invElementBinder.forField(uplinkPeakThroughput)
		.withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
				.withValidator(value -> value == null || value >= 0,
						UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.UPLINK_PEAK))
				.bind(InvENodeB::getUplinkPeakThroughput, InvENodeB::setUplinkPeakThroughput);

		invElementBinder.forField(downlinkPeakThroughput)
		.withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
				.withValidator(value -> value == null || value >= 0,
						UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.DOWNLINK_PEAK))
				.bind(InvENodeB::getDownlinkPeakThroughput, InvENodeB::setDownlinkPeakThroughput);

		invElementBinder.forField(txtMaxPowerinDownlink)
		.withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
				.withValidator(value -> value == null || value >= 0,
						UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields",
								UcmdbConstant.MAX_POWER_DOWNLINK))
				.bind(InvENodeB::getMaxPowerInDownlink, InvENodeB::setMaxPowerInDownlink);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		}

		else if (editedElement == null && eNodeBType != null) {
			if (eNodeBType.getMaxNbCells() != null)
				maxnbofcells.setValue(eNodeBType.getMaxNbCells().doubleValue());
			if (eNodeBType.getMaxNbOutgoingPorts() != null)
				maxnbOutgoingsPorts.setValue(eNodeBType.getMaxNbOutgoingPorts().doubleValue());
			if (eNodeBType.getMaxNbUsersSupp() != null)
				maxnbofusersSupp.setValue(eNodeBType.getMaxNbUsersSupp().doubleValue());
			if (eNodeBType.getUplinkPeakThroughput() != null)
				uplinkPeakThroughput.setValue(eNodeBType.getUplinkPeakThroughput().doubleValue());
			if (eNodeBType.getDownlinkPeakThroughput() != null)
				downlinkPeakThroughput.setValue(eNodeBType.getDownlinkPeakThroughput().doubleValue());
			if (eNodeBType.getMaxPowerInDownlink() != null)
				txtMaxPowerinDownlink.setValue(eNodeBType.getMaxPowerInDownlink().doubleValue());
		}
		elementPropertiesformLayout.add(maxnbofcells, maxnbOutgoingsPorts, maxnbofusersSupp, uplinkPeakThroughput,
				downlinkPeakThroughput, txtMaxPowerinDownlink);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public Binder<InvENodeB> getBinder() {
		return invElementBinder;
	}

	public ENodeBType geteNodeBType() {
		return eNodeBType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.eNodeB;
	}

	public InvENodeB getRole4G() {
		return editedElement;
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
				eNodeBType = UcmdbServices.getInstance().geteNodeBTypeService().loadById(editedElement.getTypeId());
			} else if (PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs = UcmdbServices.getInstance().getInvRanBsNodeService()
						.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(ranBs.getId(),
						getSelectedVersionId());
				eNodeBType = UcmdbServices.getInstance().geteNodeBTypeService()
						.findByRoleTypeContainer(ranBs.getTypeId());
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
			UcmdbServices.getInstance().getENodeBService().saveDimensioningENodeB(editedElement,
					getSelectedVersionId());
		}
	}

	public void seteNodeBType(ENodeBType eNodeBType) {
		this.eNodeBType = eNodeBType;
	}
}
