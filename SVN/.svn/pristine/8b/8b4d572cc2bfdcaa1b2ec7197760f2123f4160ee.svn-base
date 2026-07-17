package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class ThreeGDimensioningForm extends AbstractAceElementEditComponent<InvNodeB>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private NumberField availableCesPerCellinDownLink;
	private NumberField availableCesPerCellinUpLink;
	private NumberField availablechannelelementsDownlink;
	private NumberField availablechannelelementsUplink;
	private NumberField maxCsDLTrput;
	private NumberField maxCsULTrput;
	private NumberField maxDLTrput;
	private NumberField maxnbearlangs;
	private NumberField maxnbofcells;
	private NumberField maxnbofcsusers;
	private NumberField maxnbofpsusers;
	private NumberField maxPsDLTrput;
	private NumberField maxPsULTrput;
	private NumberField maxRtwpPerCell;
	private NumberField maxTransmitPower;
	private NumberField maxTransmitPowerPerCell;
	private NumberField maxULTrput;
	private NodeBType nodeBType;

	public ThreeGDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {

		super(UcmdbServices.getInstance().getInvNodeBService(),elementObjectId,possibleNodeType);

	    availableCesPerCellinDownLink = new NumberField(UcmdbConstant.CES_PER_DOWNLINK);
	    availableCesPerCellinUpLink = new NumberField(UcmdbConstant.CES_PER_UPLINK);
	    availablechannelelementsDownlink = new NumberField(UcmdbConstant.ELEMENTS_DOWNLINK);
	    availablechannelelementsUplink = new NumberField(UcmdbConstant.ELEMENTS_UPLINK);
	    maxCsDLTrput = new NumberField(UcmdbConstant.MAX_CS_DL);
	    maxCsULTrput = new NumberField(UcmdbConstant.MAX_CS_UL);
	    maxDLTrput = new NumberField(UcmdbConstant.MAX_DL);
	    maxnbearlangs = new NumberField(UcmdbConstant.MAX_NB_EARLANGS);
	    maxnbofcells = new NumberField(UcmdbConstant.MAX_NB_CELLS);
	    maxnbofcsusers = new NumberField(UcmdbConstant.MAX_NB_CS_USERS);
	    maxnbofpsusers = new NumberField(UcmdbConstant.MAX_NB_FP_USERS);
	    maxPsDLTrput = new NumberField(UcmdbConstant.MAX_PS_DL);
	    maxPsULTrput = new NumberField(UcmdbConstant.MAX_PS_UL);
	    maxRtwpPerCell = new NumberField(UcmdbConstant.TRANSMIT_POWER_CELL);
	    maxTransmitPower = new NumberField(UcmdbConstant.TRANSMIT_POWER);
	    maxTransmitPowerPerCell = new NumberField(UcmdbConstant.RTWP);
	    maxULTrput = new NumberField(UcmdbConstant.MAX_UL);
		
		invElementBinder.forField(maxnbofcells)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.longValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CELLS))
	    .bind(InvNodeB::getMaxNbCells, InvNodeB::setMaxNbCells);

		invElementBinder.forField(maxnbearlangs)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_EARLANGS))
	    .bind(InvNodeB::getMaxNbErlangs, InvNodeB::setMaxNbErlangs);

	invElementBinder.forField(maxnbofpsusers)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.intValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_FP_USERS))
	    .bind(InvNodeB::getMaxNbPsUsersSupp, InvNodeB::setMaxNbPsUsersSupp);

	invElementBinder.forField(maxnbofcsusers)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.intValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CS_USERS))
	    .bind(InvNodeB::getMaxNbCsUsersSupp, InvNodeB::setMaxNbCsUsersSupp);

	invElementBinder.forField(maxCsDLTrput)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_CS_DL))
	    .bind(InvNodeB::getMaxCsdltrPut, InvNodeB::setMaxCsdltrPut);

	invElementBinder.forField(maxCsULTrput)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_CS_UL))
	    .bind(InvNodeB::getMaxCsultrPut, InvNodeB::setMaxCsultrPut);

	invElementBinder.forField(maxPsDLTrput)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_PS_DL))
	    .bind(InvNodeB::getMaxPsdltrPut, InvNodeB::setMaxPsdltrPut);

	invElementBinder.forField(maxPsULTrput)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_PS_UL))
	    .bind(InvNodeB::getMaxPsultrPut, InvNodeB::setMaxPsultrPut);

	invElementBinder.forField(maxDLTrput)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_DL))
	    .bind(InvNodeB::getMaxDltrPut, InvNodeB::setMaxDltrPut);

	invElementBinder.forField(maxULTrput)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_UL))
	    .bind(InvNodeB::getMaxUltrPut, InvNodeB::setMaxUltrPut);

	invElementBinder.forField(availablechannelelementsDownlink)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.intValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.ELEMENTS_DOWNLINK))
	    .bind(InvNodeB::getMaxAvailableChannelDownlink, InvNodeB::setMaxAvailableChannelDownlink);

	invElementBinder.forField(availablechannelelementsUplink)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.intValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.ELEMENTS_UPLINK))
	    .bind(InvNodeB::getMaxAvailableChannelUplink, InvNodeB::setMaxAvailableChannelUplink);

	invElementBinder.forField(availableCesPerCellinDownLink)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.intValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.CES_PER_DOWNLINK))
	    .bind(InvNodeB::getAvailableCesPerCellIndl, InvNodeB::setAvailableCesPerCellIndl);

	invElementBinder.forField(availableCesPerCellinUpLink)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.intValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.CES_PER_UPLINK))
	    .bind(InvNodeB::getAvailableCesPerCellInul, InvNodeB::setAvailableCesPerCellInul);

	invElementBinder.forField(maxRtwpPerCell)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.TRANSMIT_POWER_CELL))
	    .bind(InvNodeB::getMaxRtwpPerCell, InvNodeB::setMaxRtwpPerCell);

	invElementBinder.forField(maxTransmitPowerPerCell)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.RTWP))
	    .bind(InvNodeB::getMaxTrPowerPerCell, InvNodeB::setMaxTrPowerPerCell);

	invElementBinder.forField(maxTransmitPower)
	    .withNullRepresentation(null)
	    .withConverter(
	            value -> value == null ? null : value.floatValue(),
	            value -> value == null ? null : value.doubleValue()
	        )
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.TRANSMIT_POWER))
	    .bind(InvNodeB::getMaxTrPower, InvNodeB::setMaxTrPower);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && nodeBType != null) {
			if (nodeBType.getMaxNbErlangs() != null) maxnbearlangs.setValue(nodeBType.getMaxNbErlangs().doubleValue());
			if (nodeBType.getMaxNbCells() != null) maxnbofcells.setValue(nodeBType.getMaxNbCells().doubleValue());
			if (nodeBType.getMaxNbPsUsersSupp() != null) maxnbofpsusers.setValue(nodeBType.getMaxNbPsUsersSupp());
			if (nodeBType.getMaxNbCsUsersSupp() != null) maxnbofcsusers.setValue(nodeBType.getMaxNbCsUsersSupp());
			if (nodeBType.getMaxCsDLTrput() != null) maxCsDLTrput.setValue(nodeBType.getMaxCsDLTrput().doubleValue());
			if (nodeBType.getMaxCsULTrput() != null) maxCsULTrput.setValue(nodeBType.getMaxCsULTrput());
			if (nodeBType.getMaxPsULTrput() != null) maxPsDLTrput.setValue(nodeBType.getMaxPsULTrput());
			if (nodeBType.getMaxPsULTrput() != null) maxPsULTrput.setValue(nodeBType.getMaxPsULTrput());
			if (nodeBType.getMaxDLTrput() != null) maxDLTrput.setValue(nodeBType.getMaxDLTrput().doubleValue());
			if (nodeBType.getMaxULTrput() != null) maxULTrput.setValue(nodeBType.getMaxULTrput().doubleValue());
			if (nodeBType.getMaxAvailableChannelDownlink() != null) availablechannelelementsDownlink.setValue(nodeBType.getMaxAvailableChannelDownlink());
			if (nodeBType.getMaxAvailableChannelUplink() != null) availablechannelelementsUplink.setValue(nodeBType.getMaxAvailableChannelUplink());
			if (nodeBType.getAvailableCesPerCellinDL() != null) availableCesPerCellinDownLink.setValue(nodeBType.getAvailableCesPerCellinDL());
			if (nodeBType.getAvailableCesPerCellinUL() != null) availableCesPerCellinUpLink.setValue(nodeBType.getAvailableCesPerCellinUL());
			if (nodeBType.getMaxRtwpPerCell() != null) maxRtwpPerCell.setValue(nodeBType.getMaxRtwpPerCell());
			if (nodeBType.getMaxTrPowerPerCell() != null) maxTransmitPowerPerCell.setValue(nodeBType.getMaxTrPowerPerCell());
			if (nodeBType.getMaxTrPower() != null) maxTransmitPower.setValue(nodeBType.getMaxTrPower());
		}
		elementPropertiesformLayout.add(maxnbofcells, maxnbearlangs, maxnbofpsusers, maxnbofcsusers, maxCsDLTrput,
				maxCsULTrput, maxPsDLTrput, maxPsULTrput, maxDLTrput, maxULTrput, availablechannelelementsDownlink,
				availablechannelelementsUplink, availableCesPerCellinDownLink, availableCesPerCellinUpLink, maxRtwpPerCell,
				maxTransmitPowerPerCell, maxTransmitPower);

		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public NodeBType getNodeBType() {
		return nodeBType;
	}
	public Binder<InvNodeB> getBinder() {
		return invElementBinder;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.NodeB;
	}
	@Override
	public boolean includeMap() {
		return false;
	}
	
	public InvNodeB getRole3G() {
		return editedElement;
	}

	@Override
	protected InvNodeB loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if(PossibleNodeType.NodeB.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvNodeBService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				nodeBType = UcmdbServices.getInstance().getNodeBTypeService().loadById(editedElement.getTypeId());
			}else if(PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs =  UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(ranBs.getId(), getSelectedVersionId());
				nodeBType = UcmdbServices.getInstance().getNodeBTypeService().findByRoleTypeContainer(ranBs.getTypeId());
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
	        UcmdbServices.getInstance().getNodeBService().saveDimensioningNodeB(editedElement, getSelectedVersionId());
	    }
	}

	public void setNodeBType(NodeBType nodeBType) {
		this.nodeBType = nodeBType;
	}
}
