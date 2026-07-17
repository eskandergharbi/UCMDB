package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class BscDimensioningForm extends AbstractAceElementEditComponent<InvBsc>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private BscType bscType;
	private NumberField maxDownlinkthroughput;
	private NumberField maxNbAbisPorts;
	private NumberField maxNbAlterCSports;
	private NumberField maxNbBTS;
	private NumberField maxNbCells;
	private NumberField maxNbCSUsersSupported;
	private NumberField maxNbE1Interfaces;
	private NumberField maxNbErlangs;
	private NumberField maxNbEthernetInterfaces;
	private NumberField maxNbGbPorts;
	private NumberField maxNbLDAP16kbpsChannel;
	private NumberField maxNbofPSuserssupported;
	private NumberField maxNbPCU;
	private NumberField maxNbSTMInterfaces;
	private NumberField maxNbTRX;
	private NumberField maxUplinkThroughput;
	public BscDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvBscService(),elementObjectId,possibleNodeType);
		// Initialize fields
		maxNbPCU = new NumberField(UcmdbConstant.MAX_NB_PCU_CARDS);
		maxNbBTS = new NumberField(UcmdbConstant.MAX_NB_BTSS);
		maxNbCells = new NumberField(UcmdbConstant.MAX_NB_CELLS);
		maxNbTRX = new NumberField(UcmdbConstant.MAX_NB_TRXS);
		maxNbErlangs = new NumberField(UcmdbConstant.MAX_NB_ERLANGS);
		maxNbLDAP16kbpsChannel = new NumberField(UcmdbConstant.MAX_NB_LAPD_16_KBPS_CHANNELS);
		maxNbE1Interfaces = new NumberField(UcmdbConstant.MAX_NB_E1_INTERFACES);
		maxNbSTMInterfaces = new NumberField(UcmdbConstant.MAX_NB_STM_INTERFACES);
		maxNbEthernetInterfaces = new NumberField(UcmdbConstant.MAX_NB_ETHERNET_INTERFACES);
		maxNbofPSuserssupported = new NumberField(UcmdbConstant.MAX_NB_PS_USERS_SUPPORTED);
		maxNbCSUsersSupported = new NumberField(UcmdbConstant.MAX_NB_CS_USERS_SUPPORTED);
		maxDownlinkthroughput = new NumberField(UcmdbConstant.MAX_DOWNLINK_THROUGHPUT);
		maxUplinkThroughput = new NumberField(UcmdbConstant.MAX_UPLINK_THROUGHPUT);
		maxNbAbisPorts = new NumberField(UcmdbConstant.MAX_NB_ABIS_PORTS);
		maxNbAlterCSports = new NumberField(UcmdbConstant.MAX_NB_ALTER_CS_PORTS);
		maxNbGbPorts = new NumberField(UcmdbConstant.MAX_NB_GB_PORTS);
		maxNbPCU.setWidthFull();
		maxNbBTS.setWidthFull();
		maxNbCells.setWidthFull();
		maxNbTRX.setWidthFull();
		maxNbErlangs.setWidthFull();
		maxNbLDAP16kbpsChannel.setWidthFull();
		maxNbE1Interfaces.setWidthFull();
		maxNbSTMInterfaces.setWidthFull();
		maxNbEthernetInterfaces.setWidthFull();
		maxNbofPSuserssupported.setWidthFull();
		maxNbCSUsersSupported.setWidthFull();
		maxDownlinkthroughput.setWidthFull();
		maxUplinkThroughput.setWidthFull();
		maxNbAbisPorts.setWidthFull();
		maxNbAlterCSports.setWidthFull();
		maxNbGbPorts.setWidthFull();
		
		
		invElementBinder.forField(maxNbPCU)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_PCU_CARDS))
	    .bind(InvBsc::getMaxNbPcuCards, InvBsc::setMaxNbPcuCards);

	invElementBinder.forField(maxNbBTS)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_BTSS))
	    .bind(InvBsc::getMaxNbBts, InvBsc::setMaxNbBts);

	invElementBinder.forField(maxNbCells)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CELLS))
	    .bind(InvBsc::getMaxNbCells, InvBsc::setMaxNbCells);

	invElementBinder.forField(maxNbTRX)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	    		UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_TRXS))
	    .bind(InvBsc::getMaxNbTrxs, InvBsc::setMaxNbTrxs);

	invElementBinder.forField(maxNbErlangs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_ERLANGS))
	    .bind(InvBsc::getMaxNbErlangs, InvBsc::setMaxNbErlangs);

	invElementBinder.forField(maxNbLDAP16kbpsChannel)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_LAPD_16_KBPS_CHANNELS))
	    .bind(InvBsc::getMaxNbLapbdChannels, InvBsc::setMaxNbLapbdChannels);

	invElementBinder.forField(maxNbE1Interfaces)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_E1_INTERFACES))
	    .bind(InvBsc::getMaxNbE1, InvBsc::setMaxNbE1);

	invElementBinder.forField(maxNbSTMInterfaces)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_STM_INTERFACES))
	    .bind(InvBsc::getMaxNbStm, InvBsc::setMaxNbStm);

	invElementBinder.forField(maxNbEthernetInterfaces)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_ETHERNET_INTERFACES))
	    .bind(InvBsc::getMaxNbEth, InvBsc::setMaxNbEth);

	invElementBinder.forField(maxNbofPSuserssupported)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_PS_USERS_SUPPORTED))
	    .bind(InvBsc::getMaxNbPsSubscribers, InvBsc::setMaxNbPsSubscribers);

	invElementBinder.forField(maxNbCSUsersSupported)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CS_USERS_SUPPORTED))
	    .bind(InvBsc::getMaxNbcsSubscribers, InvBsc::setMaxNbcsSubscribers);

	invElementBinder.forField(maxDownlinkthroughput)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_DOWNLINK_THROUGHPUT))
	    .bind(InvBsc::getMaxTrPut, InvBsc::setMaxTrPut);

	invElementBinder.forField(maxUplinkThroughput)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_UPLINK_THROUGHPUT))
	    .bind(InvBsc::getMaxUpLinkThroughPut, InvBsc::setMaxUpLinkThroughPut);

	invElementBinder.forField(maxNbAbisPorts)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_ABIS_PORTS))
	    .bind(InvBsc::getMaxNbAbisPorts, InvBsc::setMaxNbAbisPorts);

	invElementBinder.forField(maxNbAlterCSports)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_ALTER_CS_PORTS))
	    .bind(InvBsc::getMaxNbAterCsPorts, InvBsc::setMaxNbAterCsPorts);

	invElementBinder.forField(maxNbGbPorts)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_GB_PORTS))
	    .bind(InvBsc::getMaxNbAterPsgbPorts, InvBsc::setMaxNbAterPsgbPorts);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && bscType != null) {
			if (bscType.getMaxNbPcuCards() != null) {
				maxNbPCU.setValue(bscType.getMaxNbPcuCards().doubleValue());
			}
			if (bscType.getMaxNbBts() != null) {
				maxNbBTS.setValue(bscType.getMaxNbBts().doubleValue());
			}
			if (bscType.getMaxNbCells() != null) {
				maxNbCells.setValue(bscType.getMaxNbCells().doubleValue());
			}
			if (bscType.getMaxNbTrxs() != null) {
				maxNbTRX.setValue(bscType.getMaxNbTrxs().doubleValue());
			}
			if (bscType.getMaxNbErlangs() != null) {
				maxNbErlangs.setValue(bscType.getMaxNbErlangs().doubleValue());
			}
			if (bscType.getMaxNbLapbdChannels() != null) {
				maxNbLDAP16kbpsChannel.setValue(bscType.getMaxNbLapbdChannels().doubleValue());
			}
			if (bscType.getMaxNbE1() != null) {
				maxNbE1Interfaces.setValue(bscType.getMaxNbE1().doubleValue());
			}
			if (bscType.getMaxNbStm() != null) {
				maxNbSTMInterfaces.setValue(bscType.getMaxNbStm().doubleValue());
			}
			if (bscType.getMaxNbEth() != null) {
				maxNbEthernetInterfaces.setValue(bscType.getMaxNbEth().doubleValue());
			}
			if (bscType.getMaxNbPsSubscribers() != null) {
				maxNbofPSuserssupported.setValue(bscType.getMaxNbPsSubscribers().doubleValue());
			}
			if (bscType.getMaxNbcsSubscribers() != null) {
				maxNbCSUsersSupported.setValue(bscType.getMaxNbcsSubscribers().doubleValue());
			}
			if (bscType.getMaxTrPut() != null) {
				maxDownlinkthroughput.setValue(bscType.getMaxTrPut().doubleValue());
			}
			if (bscType.getMaxUpLinkThroughPut() != null) {
				maxUplinkThroughput.setValue(bscType.getMaxUpLinkThroughPut().doubleValue());
			}
			if (bscType.getMaxNbAbisPorts() != null) {
				maxNbAbisPorts.setValue(bscType.getMaxNbAbisPorts().doubleValue());
			}
			if (bscType.getMaxNbAterCsPorts() != null) {
				maxNbAlterCSports.setValue(bscType.getMaxNbAterCsPorts().doubleValue());
			}
			if (bscType.getMaxNbAterPsgbPorts() != null) {
				maxNbGbPorts.setValue(bscType.getMaxNbAterPsgbPorts().doubleValue());
			}
		}

		elementPropertiesformLayout.add(maxNbPCU);
		elementPropertiesformLayout.add(maxNbBTS);
		elementPropertiesformLayout.add(maxNbCells);
		elementPropertiesformLayout.add(maxNbTRX);
		elementPropertiesformLayout.add(maxNbErlangs);
		elementPropertiesformLayout.add(maxNbLDAP16kbpsChannel);
		elementPropertiesformLayout.add(maxNbE1Interfaces);
		elementPropertiesformLayout.add(maxNbSTMInterfaces);
		elementPropertiesformLayout.add(maxNbEthernetInterfaces);
		elementPropertiesformLayout.add(maxNbofPSuserssupported);
		elementPropertiesformLayout.add(maxNbCSUsersSupported);
		elementPropertiesformLayout.add(maxDownlinkthroughput);
		elementPropertiesformLayout.add(maxUplinkThroughput);
		elementPropertiesformLayout.add(maxNbAbisPorts);
		elementPropertiesformLayout.add(maxNbAlterCSports);
		elementPropertiesformLayout.add(maxNbGbPorts);

		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public BscType getBscType() {
		return bscType;
	}
	public Binder<InvBsc> getInvElementBinder() {
		return invElementBinder;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.BSC;
	}

	public InvBsc getRole2G() {
		return editedElement;
	}


	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return false;
	}


	@Override
	protected InvBsc loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if( PossibleNodeType.BSC.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvBscService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				if(editedElement!=null && editedElement.getTypeId()!=null)
					bscType = UcmdbServices.getInstance().getBscTypeService().loadById(editedElement.getTypeId());
			}else if(PossibleNodeType.SRanController.equals(nodeType)) {
				InvSRanController sranController =  UcmdbServices.getInstance().getInvSRanControllerService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(sranController.getId(), getSelectedVersionId());
				if(editedElement!=null && editedElement.getTypeId()!=null)
					bscType = UcmdbServices.getInstance().getBscTypeService().findByRoleTypeContainer(sranController.getTypeId());

			}
		}
		invElementBinder = new Binder<InvBsc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getBscService().saveDimensioningBsc(editedElement, getSelectedVersionId());
	    }
	}


	public void setBscType(BscType bscType) {
		this.bscType = bscType;
	}
}
