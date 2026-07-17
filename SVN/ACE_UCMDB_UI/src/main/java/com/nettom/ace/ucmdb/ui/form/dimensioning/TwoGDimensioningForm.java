package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class TwoGDimensioningForm extends AbstractAceElementEditComponent<InvBts>{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private BtsType btsType;
	private ComboBox<Integer> lapdBandwidthField;
	private NumberField maxAssignedPdchField;
	private NumberField maxAssignedPdchForUplinkField;
	private NumberField maxAssignedPdchUplinkField;
	private NumberField maxDLThroughputCellField;
	private NumberField maxDLThroughputField;
	private NumberField maxErlangsCellField;
	private NumberField maxErlangsField;
	private NumberField maxNbAssignedPdch4eachCellDownlinkField;
	private NumberField maxnbofcellsField;
	private NumberField maxnboftrxField;
	private NumberField maxOutgoingPortsField;
	private NumberField maxTrxsCellField;
	private NumberField maxULThroughputCellField;
	private NumberField maxULThroughputField;
	private ComboBox<Integer> omlBandwidthField;
	private Integer[] pcmValues;

	public TwoGDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvBtsService(),elementObjectId,possibleNodeType);

		maxnboftrxField = new NumberField(UcmdbConstant.MAX_NB_TRX);
		maxnbofcellsField = new NumberField(UcmdbConstant.MAX_NB_CELL);
		maxTrxsCellField = new NumberField( UcmdbConstant.MAX_NB_TRX_CELL);
		maxAssignedPdchField = new NumberField(UcmdbConstant.MAX_ASSIGNED_PDCH);
		maxAssignedPdchUplinkField = new NumberField(UcmdbConstant.MAX_ASSIGNED_PDCH_LINK);
		maxAssignedPdchForUplinkField = new NumberField( UcmdbConstant.MAX_ASSIGNED_PDCH_UPLINK);
		maxErlangsField = new NumberField(UcmdbConstant.MAX_ERLANGS);
		maxErlangsCellField = new NumberField(UcmdbConstant.MAX_ERLANGS_CELL);
		maxDLThroughputField = new NumberField(UcmdbConstant.MAX_DL);
		maxDLThroughputCellField = new NumberField(UcmdbConstant.MAX_DL_CELL);
		maxULThroughputField = new NumberField(UcmdbConstant.MAX_UL);
		maxULThroughputCellField = new NumberField(UcmdbConstant.MAX_CELL);
		lapdBandwidthField = new ComboBox<>(UcmdbConstant.MAX_LAP);
		pcmValues = new Integer[] { 16, 32, 64 };
		lapdBandwidthField.setItems(pcmValues);

		omlBandwidthField = new ComboBox<>(UcmdbConstant.MAX_OML);
		omlBandwidthField.setItems(pcmValues);

		maxOutgoingPortsField = new NumberField(UcmdbConstant.MAX_PORTS);
		maxNbAssignedPdch4eachCellDownlinkField = new NumberField(UcmdbConstant.MAX_NB_ASSIGNED_PDCH4);
		maxNbAssignedPdch4eachCellDownlinkField.setWidthFull();
		maxnboftrxField.setWidthFull();
		maxAssignedPdchField.setWidthFull();
		maxnbofcellsField.setWidthFull();
		maxTrxsCellField.setWidthFull();
		maxAssignedPdchUplinkField.setWidthFull();
		maxAssignedPdchForUplinkField.setWidthFull();
		maxErlangsField.setWidthFull();
		maxErlangsCellField.setWidthFull();
		maxDLThroughputField.setWidthFull();
		maxDLThroughputCellField.setWidthFull();
		maxULThroughputField.setWidthFull();
		lapdBandwidthField.setWidthFull();
		maxOutgoingPortsField.setWidthFull();
		omlBandwidthField.setWidthFull();
		maxOutgoingPortsField.setWidthFull();
		maxULThroughputCellField.setWidthFull();

		//binder = new Binder<>(InvBts.class);


		invElementBinder.forField(maxnboftrxField)
	    .withNullRepresentation(null)
	    .withConverter(
	        value -> value == null ? null : value.longValue(), 
	        value -> value == null ? null : value.doubleValue(), 
	        "Conversion error"
	    )
	    .withValidator(
	        value -> value == null || value >= 0,
	        UcmdbI18NProvider.getTranslation(
	            "ucmdb.exception.logical.config.fields",
	            UcmdbConstant.MAX_NB_TRX
	        )
	    )
	    .bind(InvBts::getMaxNbTrx, InvBts::setMaxNbTrx);

	invElementBinder.forField(maxnbofcellsField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.longValue(), 
		        value -> value == null ? null : value.doubleValue(), 
		        "Conversion error"
		    )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_CELL))
	    .bind(InvBts::getMaxNbCells, InvBts::setMaxNbCells);

	invElementBinder.forField(maxTrxsCellField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.longValue(), 
		        value -> value == null ? null : value.doubleValue(), 
		        "Conversion error"
		    )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_TRX_CELL))
	    .bind(InvBts::getMaxNbTrx4eachCell, InvBts::setMaxNbTrx4eachCell);

	invElementBinder.forField(maxAssignedPdchField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.longValue(), 
		        value -> value == null ? null : value.doubleValue(), 
		        "Conversion error"
		    )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_ASSIGNED_PDCH))
	    .bind(InvBts::getMaxNbAssignedPdchDownlink, InvBts::setMaxNbAssignedPdchDownlink);

	invElementBinder.forField(maxNbAssignedPdch4eachCellDownlinkField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.longValue(), 
		        value -> value == null ? null : value.doubleValue(), 
		        "Conversion error"
		    )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_NB_ASSIGNED_PDCH4))
	    .bind(InvBts::getMaxNbAssignedPdch4eachCellDownlink, InvBts::setMaxNbAssignedPdch4eachCellDownlink);

	invElementBinder.forField(maxAssignedPdchUplinkField)
	    .withNullRepresentation(null)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.intValue(), 
		        value -> value == null ? null : value.doubleValue(), 
		        "Conversion error"
		    )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_ASSIGNED_PDCH_LINK))
	    .bind(InvBts::getMaxNbAssignedPdchUplink, InvBts::setMaxNbAssignedPdchUplink);

	invElementBinder.forField(maxAssignedPdchForUplinkField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.intValue(), 
		        value -> value == null ? null : value.doubleValue(), 
		        "Conversion error"
		    )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_ASSIGNED_PDCH_UPLINK))
	    .bind(InvBts::getMaxNbAssignedPdchPerCellUplink, InvBts::setMaxNbAssignedPdchPerCellUplink);

	invElementBinder.forField(maxErlangsField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.floatValue(), 
		        value -> value == null ? null : value.doubleValue(), 
        "Erlangs conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_ERLANGS))
	    .bind(InvBts::getMaxNbErlangs, InvBts::setMaxNbErlangs);

	invElementBinder.forField(maxErlangsCellField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.floatValue(), 
		        value -> value == null ? null : value.doubleValue(), 
        "Erlangs Cell conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_ERLANGS_CELL))
	    .bind(InvBts::getMaxNbErlangs4eachCell, InvBts::setMaxNbErlangs4eachCell);

	invElementBinder.forField(maxDLThroughputField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.floatValue(), 
		        value -> value == null ? null : value.doubleValue(), 
        "Conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_DL))
	    .bind(InvBts::getMaxGprsDLTrput, InvBts::setMaxGprsDLTrput);

	invElementBinder.forField(maxDLThroughputCellField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.floatValue(), 
		        value -> value == null ? null : value.doubleValue(), 
        "Conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_DL_CELL))
	    .bind(InvBts::getMaxGprsDLTrput4eachCell, InvBts::setMaxGprsDLTrput4eachCell);

	invElementBinder.forField(maxULThroughputField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.floatValue(), 
		        value -> value == null ? null : value.doubleValue(), 
        "Conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_UL))
	    .bind(InvBts::getMaxULThroughput, InvBts::setMaxULThroughput);

	invElementBinder.forField(maxULThroughputCellField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.floatValue(), 
		        value -> value == null ? null : value.doubleValue(), 
        "Conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_CELL))
	    .bind(InvBts::getMaxULThroughput4eachCell, InvBts::setMaxULThroughput4eachCell);

	invElementBinder.forField(lapdBandwidthField)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_LAP))
	    .bind(InvBts::getNbPcmChanPerTrx, InvBts::setNbPcmChanPerTrx);

	invElementBinder.forField(omlBandwidthField)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0,UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_OML))
	    .bind(InvBts::getNbPcmChan4Bts, InvBts::setNbPcmChan4Bts);

	invElementBinder.forField(maxOutgoingPortsField)
	    .withNullRepresentation(null)
	    .withConverter(
		        value -> value == null ? null : value.longValue(), 
		        value -> value == null ? null : value.doubleValue(),  
        "Conversion error")
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", UcmdbConstant.MAX_PORTS))
	    .bind(InvBts::getMaxNbOutgoingPorts, InvBts::setMaxNbOutgoingPorts);


		if(editedElement!=null) {
			invElementBinder.readBean(editedElement);
		}

		else if(editedElement==null && btsType!=null) {
			if (btsType.getMaxNbTrx() != null) {
				maxnboftrxField.setValue(btsType.getMaxNbTrx().doubleValue());
			}
			if (btsType.getMaxNbCells() != null) {
				maxnbofcellsField.setValue(btsType.getMaxNbCells().doubleValue());
			}
			if (btsType.getMaxNbTrx4eachCell() != null) {
				maxTrxsCellField.setValue(btsType.getMaxNbTrx4eachCell().doubleValue());
			}
			if (btsType.getMaxNbAssignedPdch() != null) {
				maxAssignedPdchField.setValue(btsType.getMaxNbAssignedPdch().doubleValue());
			}
			if (btsType.getMaxNbAssignedPdchUplink() != null) {
				maxAssignedPdchUplinkField.setValue(btsType.getMaxNbAssignedPdchUplink().doubleValue());
			}
			if (btsType.getMaxNbAssignedPdchPerCellUplink() != null) {
				maxAssignedPdchForUplinkField.setValue(btsType.getMaxNbAssignedPdchPerCellUplink().doubleValue());
			}
			if (btsType.getMaxNbErlangs() != null) {
				maxErlangsField.setValue(btsType.getMaxNbErlangs().doubleValue());
			}
			if (btsType.getMaxNbErlangs4eachCell() != null) {
				maxErlangsCellField.setValue(btsType.getMaxNbErlangs4eachCell().doubleValue());
			}
			if (btsType.getMaxGprsDLTrput() != null) {
				maxDLThroughputField.setValue(btsType.getMaxGprsDLTrput().doubleValue());
			}
			if (btsType.getMaxGprsDLTrput4eachCell() != null) {
				maxDLThroughputCellField.setValue(btsType.getMaxGprsDLTrput4eachCell().doubleValue());
			}
			if (btsType.getMaxULThroughput() != null) {
				maxULThroughputField.setValue(btsType.getMaxULThroughput().doubleValue());
			}
			if (btsType.getMaxULThroughput4eachCell() != null) {
				maxULThroughputCellField.setValue(btsType.getMaxULThroughput4eachCell().doubleValue());
			}
			if (btsType.getNbPcmChanPerTrx() != null) {
				lapdBandwidthField.setValue(btsType.getNbPcmChanPerTrx().intValue());
			}
			if (btsType.getNbPcmChan4Bts() != null) {
				omlBandwidthField.setValue(btsType.getNbPcmChan4Bts().intValue());
			}
			if (btsType.getMaxNbOutgoingPorts() != null) {
				maxOutgoingPortsField.setValue(btsType.getMaxNbOutgoingPorts().doubleValue());
			}

			if(btsType.getMaxNbAssignedPdch4eachCellDownlink() != null) {
				maxNbAssignedPdch4eachCellDownlinkField.setValue(btsType.getMaxNbAssignedPdch4eachCellDownlink().doubleValue());
			}

		}
		elementPropertiesformLayout.add(maxnboftrxField,maxnbofcellsField,maxTrxsCellField,
				maxAssignedPdchField,maxNbAssignedPdch4eachCellDownlinkField,
				maxAssignedPdchUplinkField, maxAssignedPdchForUplinkField,maxErlangsField,
				maxErlangsCellField,maxDLThroughputField,maxDLThroughputCellField,maxULThroughputField,maxULThroughputCellField,
				lapdBandwidthField,omlBandwidthField,
				maxOutgoingPortsField);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public Binder<InvBts> getBinder() {
		return invElementBinder;
	}
	public BtsType getBtsType() {
		return btsType;
	}


	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.BTS;
	}

	public InvBts getRole2G() {
		return editedElement;
	}
	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvBts loadElement(String elementObjectId) {

		if (elementObjectId != null) {
			if(PossibleNodeType.BTS.equals(nodeType)) {
				editedElement = UcmdbServices.getInstance().getInvBtsService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				if(editedElement!=null&&editedElement.getTypeId()!=null)
				btsType = UcmdbServices.getInstance().getBtsTypeService().loadById(editedElement.getTypeId());
			}else if(PossibleNodeType.RanBs.equals(nodeType)) {
				InvRanBsNode ranBs =  UcmdbServices.getInstance().getInvRanBsNodeService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
				editedElement = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(ranBs.getId(), getSelectedVersionId());
				btsType = UcmdbServices.getInstance().getBtsTypeService().findByRoleTypeContainer(ranBs.getTypeId());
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
	        UcmdbServices.getInstance().getBtsService().saveDimensioningBts(editedElement, getSelectedVersionId());
	    }
	}





	public void setBtsType(BtsType btsType) {
		this.btsType = btsType;
	}
}
