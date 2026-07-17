package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class RncDimensioningForm extends AbstractAceElementEditComponent<InvRnc>{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private NumberField availableDownlinkElements = new NumberField(UcmdbConstant.AVAILABLE_DOWNLINK_ELEMENTS);
	private NumberField availableUplinkElements = new NumberField(UcmdbConstant.AVAILABLE_UPLINK_ELEMENTS);
	private NumberField maxCsDlThroughputKbps = new NumberField(UcmdbConstant.MAX_CS_DL_THROUGHPUT_KBPS);
	private NumberField maxCsUlThroughputKbps = new NumberField(UcmdbConstant.MAX_CS_UL_THROUGHPUT_KBPS);
	private NumberField maxDlThroughputKbps = new NumberField(UcmdbConstant.MAX_DL_THROUGHPUT_KBPS);
	private NumberField maxIubThroughputPerExtensionSubtrack = new NumberField(UcmdbConstant.MAX_IUB_THROUGHPUT_PER_EXTENSION_SUBTRACK);
	private NumberField maxIubThroughputPerLicenseMbps = new NumberField(UcmdbConstant.MAX_IUB_THROUGHPUT_PER_LICENSE_MBPS);
	private NumberField maxIubThroughputPerMainSubtrack = new NumberField(UcmdbConstant.MAX_IUB_THROUGHPUT_PER_MAIN_SUBTRACK);
	private NumberField maxNbCells = new NumberField(UcmdbConstant.MAX_NB_CELLS);
	private NumberField maxNbErlangs = new NumberField(UcmdbConstant.MAX_NB_ERLANGS);
	private NumberField maxNbNodebs = new NumberField(UcmdbConstant.MAX_NB_NODEBS);
	private NumberField maxNbSimultaneousUsers = new NumberField(UcmdbConstant.MAX_NB_SIMULTANEOUS_USERS);
	private NumberField maxPsDlThroughputKbps = new NumberField(UcmdbConstant.MAX_PS_DL_THROUGHPUT_KBPS);
	private NumberField maxPsUlThroughputKbps = new NumberField(UcmdbConstant.MAX_PS_UL_THROUGHPUT_KBPS);
	private NumberField maxUlThroughputKbps = new NumberField(UcmdbConstant.MAX_UL_THROUGHPUT_KBPS);
	private RncType rncType;
	
	public RncDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvRncService(),elementObjectId,possibleNodeType);
		maxNbNodebs.setWidthFull();
		maxNbCells.setWidthFull();
		maxNbErlangs.setWidthFull();
		maxNbSimultaneousUsers.setWidthFull();
		maxCsDlThroughputKbps.setWidthFull();
		maxPsDlThroughputKbps.setWidthFull();
		maxDlThroughputKbps.setWidthFull();
		maxCsUlThroughputKbps.setWidthFull();
		maxPsUlThroughputKbps.setWidthFull();
		maxUlThroughputKbps.setWidthFull();
		availableDownlinkElements.setWidthFull();
		availableUplinkElements.setWidthFull();
		maxIubThroughputPerLicenseMbps.setWidthFull();
		maxIubThroughputPerExtensionSubtrack.setWidthFull();
		maxIubThroughputPerMainSubtrack.setWidthFull();
		
	invElementBinder.forField(maxNbNodebs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_NODEBS))
	    .bind(InvRnc::getMaxNbNodeb, InvRnc::setMaxNbNodeb);

	invElementBinder.forField(maxNbCells)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CELLS))
	    .bind(InvRnc::getMaxNbCells, InvRnc::setMaxNbCells);

	invElementBinder.forField(maxNbErlangs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_ERLANGS))
	    .bind(InvRnc::getMaxNbErlangs, InvRnc::setMaxNbErlangs);

	invElementBinder.forField(maxNbSimultaneousUsers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_SIMULTANEOUS_USERS))
	    .bind(InvRnc::getMaxNbSimUser, InvRnc::setMaxNbSimUser);

	invElementBinder.forField(maxCsDlThroughputKbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_CS_DL_THROUGHPUT_KBPS))
	    .bind(InvRnc::getMaxCsDLTrput, InvRnc::setMaxCsDLTrput);

	invElementBinder.forField(maxPsDlThroughputKbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_PS_DL_THROUGHPUT_KBPS))
	    .bind(InvRnc::getMaxPsDLTrput, InvRnc::setMaxPsDLTrput);

	invElementBinder.forField(maxDlThroughputKbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_DL_THROUGHPUT_KBPS))
	    .bind(InvRnc::getMaxDLTrput, InvRnc::setMaxDLTrput);

	invElementBinder.forField(maxCsUlThroughputKbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_CS_UL_THROUGHPUT_KBPS))
	    .bind(InvRnc::getMaxCsULTrput, InvRnc::setMaxCsULTrput);

	invElementBinder.forField(maxPsUlThroughputKbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_PS_UL_THROUGHPUT_KBPS))
	    .bind(InvRnc::getMaxPsULTrput, InvRnc::setMaxPsULTrput);

	invElementBinder.forField(maxUlThroughputKbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_UL_THROUGHPUT_KBPS))
	    .bind(InvRnc::getMaxULTrput, InvRnc::setMaxULTrput);

	invElementBinder.forField(availableDownlinkElements)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.AVAILABLE_DOWNLINK_ELEMENTS))
	    .bind(InvRnc::getAvailableChanelEmentsDownLink, InvRnc::setAvailableChanelEmentsDownLink);

	invElementBinder.forField(availableUplinkElements)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.AVAILABLE_UPLINK_ELEMENTS))
	    .bind(InvRnc::getAvailableChanelEmentSupLink, InvRnc::setAvailableChanelEmentSupLink);

	invElementBinder.forField(maxIubThroughputPerLicenseMbps)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_IUB_THROUGHPUT_PER_LICENSE_MBPS))
	    .bind(InvRnc::getMaxIubPerLicense, InvRnc::setMaxIubPerLicense);

	invElementBinder.forField(maxIubThroughputPerExtensionSubtrack)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_IUB_THROUGHPUT_PER_EXTENSION_SUBTRACK))
	    .bind(InvRnc::getMaxIubTrputPerES, InvRnc::setMaxIubTrputPerES);

	invElementBinder.forField(maxIubThroughputPerMainSubtrack)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_IUB_THROUGHPUT_PER_MAIN_SUBTRACK))
	    .bind(InvRnc::getMaxIubTrputPerMS, InvRnc::setMaxIubTrputPerMS);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && rncType != null) {
			if (rncType.getMaxNbNodeb() != null) maxNbNodebs.setValue(rncType.getMaxNbNodeb().doubleValue());
			if (rncType.getMaxNbCells() != null) maxNbCells.setValue(rncType.getMaxNbCells().doubleValue());
			if (rncType.getMaxNbErlangs() != null) maxNbErlangs.setValue(rncType.getMaxNbErlangs().doubleValue());
			if (rncType.getMaxNbSimUser() != null) maxNbSimultaneousUsers.setValue(rncType.getMaxNbSimUser().doubleValue());
			if (rncType.getMaxCsDLTrput() != null) maxCsDlThroughputKbps.setValue(rncType.getMaxCsDLTrput().doubleValue());
			if (rncType.getMaxPsDLTrput() != null) maxPsDlThroughputKbps.setValue(rncType.getMaxPsDLTrput().doubleValue());
			if (rncType.getMaxDLTrput() != null) maxDlThroughputKbps.setValue(rncType.getMaxDLTrput().doubleValue());
			if (rncType.getMaxCsULTrput() != null) maxCsUlThroughputKbps.setValue(rncType.getMaxCsULTrput().doubleValue());
			if (rncType.getMaxPsULTrput() != null) maxPsUlThroughputKbps.setValue(rncType.getMaxPsULTrput().doubleValue());
			if (rncType.getMaxULTrput() != null) maxUlThroughputKbps.setValue(rncType.getMaxULTrput().doubleValue());
			if (rncType.getAvailableChanelEmentsDownLink() != null) availableDownlinkElements.setValue(rncType.getAvailableChanelEmentsDownLink().doubleValue());
			if (rncType.getAvailableChanelEmentSupLink() != null) availableUplinkElements.setValue(rncType.getAvailableChanelEmentSupLink().doubleValue());
			if (rncType.getMaxIubPerLicense() != null) maxIubThroughputPerLicenseMbps.setValue(rncType.getMaxIubPerLicense().doubleValue());
			if (rncType.getMaxIubTrputPerES() != null) maxIubThroughputPerExtensionSubtrack.setValue(rncType.getMaxIubTrputPerES().doubleValue());
			if (rncType.getMaxIubTrputPerMS() != null) maxIubThroughputPerMainSubtrack.setValue(rncType.getMaxIubTrputPerMS().doubleValue());
		}

		elementPropertiesformLayout.add(maxNbNodebs,maxNbCells,maxNbErlangs,maxNbSimultaneousUsers,
				maxCsDlThroughputKbps,maxPsDlThroughputKbps,maxDlThroughputKbps,maxCsUlThroughputKbps,maxPsUlThroughputKbps,
				maxUlThroughputKbps,availableDownlinkElements,availableUplinkElements,
				maxIubThroughputPerLicenseMbps,maxIubThroughputPerExtensionSubtrack,maxIubThroughputPerMainSubtrack);
		storeOriginalValues(elementPropertiesformLayout.getChildren());

	}

	public Binder<InvRnc> getBinder() {
		return invElementBinder;
	}

	public InvRnc getInvRnc() {
		return editedElement;
	}
	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.RNC;
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	
	public RncType getRncType() {
		return rncType;
	}
	
	public void setInvRnc(InvRnc invRnc) {
		this.editedElement = invRnc;
	}

	public void setSgwType(RncType rncType) {
		this.rncType = rncType;
	}
	
	@Override
	protected InvRnc loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if(PossibleNodeType.RNC.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvRncService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				if(editedElement.getTypeId()!=null)
					rncType = UcmdbServices.getInstance().getRncTypeService().loadById(editedElement.getTypeId());

			}else if(PossibleNodeType.SRanController.equals(nodeType)) {
				InvSRanController sranController =  UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());

				editedElement = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(sranController.getId(), getSelectedVersionId());
				if(editedElement.getTypeId()!=null)
					rncType = UcmdbServices.getInstance().getRncTypeService().findByRoleTypeContainer(sranController.getTypeId());
			}
		}
		invElementBinder = new Binder<InvRnc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		if (invElementBinder.isValid()) {
			invElementBinder.writeBeanIfValid(editedElement);
			UcmdbServices.getInstance().getRncService().saveDimensioningRnc(editedElement, getSelectedVersionId());
		}
	}
}
