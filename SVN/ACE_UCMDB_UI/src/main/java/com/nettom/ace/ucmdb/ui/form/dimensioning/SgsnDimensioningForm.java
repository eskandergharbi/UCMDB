package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class SgsnDimensioningForm extends AbstractAceElementEditComponent<InvSgsn>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final String MAX_NB_2G_CELLS = getTranslation("ucmdb.form.sgsn.max_nb_2g_cells");
	public static final String MAX_NB_2G_PS_SUBSCRIBERS = getTranslation("ucmdb.form.sgsn.max_nb_2g_ps_subscribers");
	public static final String MAX_NB_2G_THROUGHPUT = getTranslation("ucmdb.form.sgsn.max_nb_2g_throughput");
	public static final String MAX_NB_3G_CELLS = getTranslation("ucmdb.form.sgsn.max_nb_3g_cells");
	public static final String MAX_NB_3G_PS_SUBSCRIBERS = getTranslation("ucmdb.form.sgsn.max_nb_3g_ps_subscribers");
	public static final String MAX_NB_3G_THROUGHPUT = getTranslation("ucmdb.form.sgsn.max_nb_3g_throughput");
	public static final String MAX_NB_ASSIGNED_PDCH = getTranslation("ucmdb.form.sgsn.max_nb_assigned_pdch");
	public static final String MAX_NB_ASSIGNED_PDCH_4EACH_RA = getTranslation("ucmdb.form.sgsn.max_nb_assigned_pdch_4each_ra");
	public static final String MAX_NB_BCCH_SDCCH = getTranslation("ucmdb.form.sgsn.max_nb_bcch_sdcch");
	public static final String MAX_NB_BCCH_SDCCH_4EACH_RA = getTranslation("ucmdb.form.sgsn.max_nb_bcch_sdcch_4each_ra");
	public static final String MAX_NB_CELLS_4EACH_2GRA = getTranslation("ucmdb.form.sgsn.max_nb_cells_4each_2gra");
	public static final String MAX_NB_CELLS_4EACH_3GRA = getTranslation("ucmdb.form.sgsn.max_nb_cells_4each_3gra");
	public static final String MAX_NB_OF_BSCS = getTranslation("ucmdb.form.sgsn.max_nb_of_bscs");
	public static final String MAX_NB_OF_RNCS = getTranslation("ucmdb.form.sgsn.max_nb_of_rncs");
	public static final String MAX_NB_PS_SUBSCRIBERS_4EACH_2GRA = getTranslation("ucmdb.form.sgsn.max_nb_ps_subscribers_4each_2gra");
	public static final String MAX_NB_TRX_4EACH_RA = getTranslation("ucmdb.form.sgsn.max_nb_trx_4each_ra");
	public static final String MAX_NB_TRXS = getTranslation("ucmdb.form.sgsn.max_nb_trxs");
	public static final String MAX_NUMBER_OF_ATTACHED_SUBSCRIBERS = getTranslation("ucmdb.form.sgsn.max_number_of_attached_subscribers");
	public static final String MAX_PAGING_CAPACITY = getTranslation("ucmdb.form.sgsn.max_paging_capacity");
	public static final String MAX_PS_SUBSCRIBERS_4EACH_3GRA = getTranslation("ucmdb.form.sgsn.max_ps_subscribers_4each_3gra");
	public static final String MAX_THROUGHPUT = getTranslation("ucmdb.form.sgsn.max_throughput");
	public static final String MAX_TRPUT_KBPS_4EACH_2GRA = getTranslation("ucmdb.form.sgsn.max_trput_kbps_4each_2gra");
	public static final String MAX_TRPUT_KBPS_4EACH_3GRA = getTranslation("ucmdb.form.sgsn.max_trput_kbps_4each_3gra");

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private SgsnType sgsnType;
	private NumberField txtMaxNb2gCells;
	private NumberField txtMaxNb2gPsSubscribers;
	private NumberField txtMaxNb2gThroughput;
	private NumberField txtMaxNb3gCells;
	private NumberField txtMaxNb3gPsSubscribers;
	private NumberField txtMaxNb3gThroughput;
	private NumberField txtMaxNbAssignedPdch;
	private NumberField txtMaxNbAssignedPdch4eachRA;
	private NumberField txtMaxNbBcchSdcch;
	private NumberField txtMaxNbBcchSdcch4eachRA;
	private NumberField txtMaxNbCells4each2GRA;
	private NumberField txtMaxNbCells4each3GRA;
	private NumberField txtMaxNbOfBscs;
	private NumberField txtMaxNbOfRncs;
	private NumberField txtMaxNbPsSubscribers4each2GRA;
	private NumberField txtMaxNbTrx4eachRA;
	private NumberField txtMaxNbTrxs;
	private NumberField txtMaxNumberOfAttachedSubscribers;
	private NumberField txtMaxPagingCapacity;
	private NumberField txtMaxPsSubscribers4each3GRA;
	private NumberField txtMaxThroughput;

	private NumberField txtMaxTrputKbps4each2GRA;

	private NumberField txtMaxTrputKbps4each3GRA;

	public SgsnDimensioningForm(String elementObjectId,PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvSgsnService(), elementObjectId, possibleNodeType);

		txtMaxThroughput = new NumberField(MAX_THROUGHPUT);
		txtMaxNbOfBscs = new NumberField(MAX_NB_OF_BSCS);
		txtMaxNbOfRncs = new NumberField(MAX_NB_OF_RNCS);
		txtMaxNumberOfAttachedSubscribers = new NumberField(MAX_NUMBER_OF_ATTACHED_SUBSCRIBERS);
		txtMaxPagingCapacity = new NumberField(MAX_PAGING_CAPACITY);
		txtMaxNb2gCells = new NumberField(MAX_NB_2G_CELLS);
		txtMaxNbTrxs = new NumberField(MAX_NB_TRXS);
		txtMaxNb2gPsSubscribers = new NumberField(MAX_NB_2G_PS_SUBSCRIBERS);
		txtMaxNb2gThroughput = new NumberField(MAX_NB_2G_THROUGHPUT);
		txtMaxNbBcchSdcch = new NumberField(MAX_NB_BCCH_SDCCH);
		txtMaxNbAssignedPdch = new NumberField(MAX_NB_ASSIGNED_PDCH);
		txtMaxNbCells4each2GRA = new NumberField(MAX_NB_CELLS_4EACH_2GRA);
		txtMaxNbTrx4eachRA = new NumberField(MAX_NB_TRX_4EACH_RA);
		txtMaxNbPsSubscribers4each2GRA = new NumberField(MAX_NB_PS_SUBSCRIBERS_4EACH_2GRA);
		txtMaxTrputKbps4each2GRA = new NumberField(MAX_TRPUT_KBPS_4EACH_2GRA);
		txtMaxNbBcchSdcch4eachRA = new NumberField(MAX_NB_BCCH_SDCCH_4EACH_RA);
		txtMaxNbAssignedPdch4eachRA = new NumberField(MAX_NB_ASSIGNED_PDCH_4EACH_RA);
		txtMaxNb3gCells = new NumberField(MAX_NB_3G_CELLS);
		txtMaxNb3gPsSubscribers = new NumberField(MAX_NB_3G_PS_SUBSCRIBERS);
		txtMaxNb3gThroughput = new NumberField(MAX_NB_3G_THROUGHPUT);
		txtMaxNbCells4each3GRA = new NumberField(MAX_NB_CELLS_4EACH_3GRA);
		txtMaxPsSubscribers4each3GRA = new NumberField(MAX_PS_SUBSCRIBERS_4EACH_3GRA);
		txtMaxTrputKbps4each3GRA = new NumberField(MAX_TRPUT_KBPS_4EACH_3GRA);

		txtMaxThroughput.setWidthFull();
		txtMaxNbOfBscs.setWidthFull();
		txtMaxNbOfRncs.setWidthFull();
		txtMaxNumberOfAttachedSubscribers.setWidthFull();
		txtMaxPagingCapacity.setWidthFull();
		txtMaxNb2gCells.setWidthFull();
		txtMaxNbTrxs.setWidthFull();
		txtMaxNb2gPsSubscribers.setWidthFull();
		txtMaxNb2gThroughput.setWidthFull();
		txtMaxNbBcchSdcch.setWidthFull();
		txtMaxNbAssignedPdch.setWidthFull();
		txtMaxNbCells4each2GRA.setWidthFull();
		txtMaxNbTrx4eachRA.setWidthFull();
		txtMaxNbPsSubscribers4each2GRA.setWidthFull();
		txtMaxTrputKbps4each2GRA.setWidthFull();
		txtMaxNbBcchSdcch4eachRA.setWidthFull();
		txtMaxNbAssignedPdch4eachRA.setWidthFull();
		txtMaxNb3gCells.setWidthFull();
		txtMaxNb3gPsSubscribers.setWidthFull();
		txtMaxNb3gThroughput.setWidthFull();
		txtMaxNbCells4each3GRA.setWidthFull();
		txtMaxPsSubscribers4each3GRA.setWidthFull();
		txtMaxTrputKbps4each3GRA.setWidthFull();

		invElementBinder.forField(txtMaxThroughput)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_THROUGHPUT))
		    .bind(InvSgsn::getMaxThroughput, InvSgsn::setMaxThroughput);

		invElementBinder.forField(txtMaxNbOfBscs)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_OF_BSCS))
		    .bind(InvSgsn::getMaxNbOfBscs, InvSgsn::setMaxNbOfBscs);

		invElementBinder.forField(txtMaxNbOfRncs)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_OF_RNCS))
		    .bind(InvSgsn::getMaxNbOfRncs, InvSgsn::setMaxNbOfRncs);

		invElementBinder.forField(txtMaxNumberOfAttachedSubscribers)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NUMBER_OF_ATTACHED_SUBSCRIBERS))
		    .bind(InvSgsn::getMaxAttachedSubscribers, InvSgsn::setMaxAttachedSubscribers);

		invElementBinder.forField(txtMaxPagingCapacity)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_PAGING_CAPACITY))
		    .bind(InvSgsn::getMaxPagCapacity, InvSgsn::setMaxPagCapacity);

		invElementBinder.forField(txtMaxNb2gCells)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_2G_CELLS))
		    .bind(InvSgsn::getMaxNb2gCells, InvSgsn::setMaxNb2gCells);

		invElementBinder.forField(txtMaxNbTrxs)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_TRXS))
		    .bind(InvSgsn::getMaxNbTrxs, InvSgsn::setMaxNbTrxs);

		invElementBinder.forField(txtMaxNb2gPsSubscribers)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_2G_PS_SUBSCRIBERS))
		    .bind(InvSgsn::getMaxNb2gPsSubscribers, InvSgsn::setMaxNb2gPsSubscribers);

		invElementBinder.forField(txtMaxNb2gThroughput)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_2G_THROUGHPUT))
		    .bind(InvSgsn::getMaxNb2gThroughput, InvSgsn::setMaxNb2gThroughput);

		invElementBinder.forField(txtMaxNbBcchSdcch)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_BCCH_SDCCH))
		    .bind(InvSgsn::getMaxNbBcchSdcch, InvSgsn::setMaxNbBcchSdcch);

		invElementBinder.forField(txtMaxNbAssignedPdch)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_ASSIGNED_PDCH))
		    .bind(InvSgsn::getMaxNbAssignedPdch, InvSgsn::setMaxNbAssignedPdch);

		invElementBinder.forField(txtMaxNbCells4each2GRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_CELLS_4EACH_2GRA))
		    .bind(InvSgsn::getMaxNbCells4each2GRA, InvSgsn::setMaxNbCells4each2GRA);

		invElementBinder.forField(txtMaxNbTrx4eachRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_TRX_4EACH_RA))
		    .bind(InvSgsn::getMaxNbTrx4eachRA, InvSgsn::setMaxNbTrx4eachRA);

		invElementBinder.forField(txtMaxNbPsSubscribers4each2GRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_PS_SUBSCRIBERS_4EACH_2GRA))
		    .bind(InvSgsn::getMaxNbPsSubscribers4each2GRA, InvSgsn::setMaxNbPsSubscribers4each2GRA);

		invElementBinder.forField(txtMaxTrputKbps4each2GRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_TRPUT_KBPS_4EACH_2GRA))
		    .bind(InvSgsn::getMaxTrputKbps4each2GRA, InvSgsn::setMaxTrputKbps4each2GRA);

		invElementBinder.forField(txtMaxNbBcchSdcch4eachRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_BCCH_SDCCH_4EACH_RA))
		    .bind(InvSgsn::getMaxNbBcchSdcch4eachRA, InvSgsn::setMaxNbBcchSdcch4eachRA);

		invElementBinder.forField(txtMaxNbAssignedPdch4eachRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_ASSIGNED_PDCH_4EACH_RA))
		    .bind(InvSgsn::getMaxNbAssignedPdch4eachRA, InvSgsn::setMaxNbAssignedPdch4eachRA);

		invElementBinder.forField(txtMaxNb3gCells)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_3G_CELLS))
		    .bind(InvSgsn::getMaxNb3gCells, InvSgsn::setMaxNb3gCells);

		invElementBinder.forField(txtMaxNb3gPsSubscribers)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_3G_PS_SUBSCRIBERS))
		    .bind(InvSgsn::getMaxNb3gPsSubscribers, InvSgsn::setMaxNb3gPsSubscribers);

		invElementBinder.forField(txtMaxNb3gThroughput)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_3G_THROUGHPUT))
		    .bind(InvSgsn::getMaxNb3gThroughput, InvSgsn::setMaxNb3gThroughput);

		invElementBinder.forField(txtMaxNbCells4each3GRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_NB_CELLS_4EACH_3GRA))
		    .bind(InvSgsn::getMaxNbCells4each3GRA, InvSgsn::setMaxNbCells4each3GRA);

		invElementBinder.forField(txtMaxPsSubscribers4each3GRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_PS_SUBSCRIBERS_4EACH_3GRA))
		    .bind(InvSgsn::getMaxNbPsSubscribers4each3GRA, InvSgsn::setMaxNbPsSubscribers4each3GRA);

		invElementBinder.forField(txtMaxTrputKbps4each3GRA)
		    .withNullRepresentation(null)
		    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_TRPUT_KBPS_4EACH_3GRA))
		    .bind(InvSgsn::getMaxTrputKbps4each3GRA, InvSgsn::setMaxTrputKbps4each3GRA);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && sgsnType != null) {
			if (sgsnType.getMaxThroughput() != null) txtMaxThroughput.setValue(sgsnType.getMaxThroughput());
			if (sgsnType.getMaxNbOfBscs() != null) txtMaxNbOfBscs.setValue(sgsnType.getMaxNbOfBscs());
			if (sgsnType.getMaxNbOfRncs() != null) txtMaxNbOfRncs.setValue(sgsnType.getMaxNbOfRncs());
			if (sgsnType.getMaxAttachedSubscribers() != null) txtMaxNumberOfAttachedSubscribers.setValue(sgsnType.getMaxAttachedSubscribers());
			if (sgsnType.getMaxPagCapacity() != null) txtMaxPagingCapacity.setValue(sgsnType.getMaxPagCapacity());
			if (sgsnType.getMaxNb2gCells() != null) txtMaxNb2gCells.setValue(sgsnType.getMaxNb2gCells());
			if (sgsnType.getMaxNbTrxs() != null) txtMaxNbTrxs.setValue(sgsnType.getMaxNbTrxs());
			if (sgsnType.getMaxNb2gPsSubscribers() != null) txtMaxNb2gPsSubscribers.setValue(sgsnType.getMaxNb2gPsSubscribers());
			if (sgsnType.getMaxNb2gThroughput() != null) txtMaxNb2gThroughput.setValue(sgsnType.getMaxNb2gThroughput());
			if (sgsnType.getMaxNbBcchSdcch() != null) txtMaxNbBcchSdcch.setValue(sgsnType.getMaxNbBcchSdcch());
			/*
			 * if (sgsnType.getMaxNbAssignedPdch() != null)
			 * txtMaxNbAssignedPdch.setValue(sgsnType.getMaxNbAssignedPdch()); if
			 * (sgsnType.getMaxNbCells4each2GRA() != null)
			 * txtMaxNbCells4each2GRA.setValue(sgsnType.getMaxNbCells4each2GRA()); if
			 * (sgsnType.getMaxNbTrx4eachRA() != null)
			 * txtMaxNbTrx4eachRA.setValue(sgsnType.getMaxNbTrx4eachRA()); if
			 * (sgsnType.getMaxNbPsSubscribers4each2GRA() != null)
			 * txtMaxNbPsSubscribers4each2GRA.setValue(sgsnType.
			 * getMaxNbPsSubscribers4each2GRA()); if (sgsnType.getMaxTrputKbps4each2GRA() !=
			 * null) txtMaxTrputKbps4each2GRA.setValue(sgsnType.getMaxTrputKbps4each2GRA());
			 * if (sgsnType.getMaxNbBcchSdcch4eachRA() != null)
			 * txtMaxNbBcchSdcch4eachRA.setValue(sgsnType.getMaxNbBcchSdcch4eachRA()); if
			 * (sgsnType.getMaxNbAssignedPdch4eachRA() != null)
			 * txtMaxNbAssignedPdch4eachRA.setValue(sgsnType.getMaxNbAssignedPdch4eachRA());
			 */
			if (sgsnType.getMaxNb3gCells() != null) txtMaxNb3gCells.setValue(sgsnType.getMaxNb3gCells());
			if (sgsnType.getMaxNb3gPsSubscribers() != null) txtMaxNb3gPsSubscribers.setValue(sgsnType.getMaxNb3gPsSubscribers());
			if (sgsnType.getMaxNb3gThroughput() != null) txtMaxNb3gThroughput.setValue(sgsnType.getMaxNb3gThroughput());
			/*
			 * if (sgsnType.getMaxNbCells4each3GRA() != null)
			 * txtMaxNbCells4each3GRA.setValue(sgsnType.getMaxNbCells4each3GRA()); if
			 * (sgsnType.getMaxNbPsSubscribers4each3GRA() != null)
			 * txtMaxPsSubscribers4each3GRA.setValue(sgsnType.getMaxNbPsSubscribers4each3GRA
			 * ());
			 */
			//if (sgsnType.getMaxTrputKbps4each3GRA() != null) txtMaxTrputKbps4each3GRA.setValue(sgsnType.getMaxTrputKbps4each3GRA());
		}

		Label connectionsLabel1 = new Label("Dimensioning");
		Hr connectionsHr1 = new Hr();
		HorizontalLayout connectionsLayout1 = new HorizontalLayout(connectionsLabel1, connectionsHr1);
		connectionsLayout1.setWidthFull();
		connectionsLayout1.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel1.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel1.getElement().getStyle().set("flexGrow", "0");
		connectionsHr1.getElement().getStyle().set("flexGrow", "1");
		elementPropertiesformLayout.add(connectionsLayout1);
		elementPropertiesformLayout.setColspan(connectionsLayout1, 3);

		elementPropertiesformLayout.add(txtMaxThroughput);
		elementPropertiesformLayout.add(txtMaxNbOfBscs);
		elementPropertiesformLayout.add(txtMaxNbOfRncs);
		elementPropertiesformLayout.add(txtMaxNumberOfAttachedSubscribers);
		elementPropertiesformLayout.add(txtMaxPagingCapacity);

		Label connectionsLabel2 = new Label("2G Dimensioning");
		Hr connectionsHr2 = new Hr();
		HorizontalLayout connectionsLayout2 = new HorizontalLayout(connectionsLabel2, connectionsHr2);
		connectionsLayout2.setWidthFull();
		connectionsLayout2.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel2.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel2.getElement().getStyle().set("flexGrow", "0");
		connectionsHr2.getElement().getStyle().set("flexGrow", "1");
		elementPropertiesformLayout.add(connectionsLayout2);
		elementPropertiesformLayout.setColspan(connectionsLayout2, 3);

		elementPropertiesformLayout.add(txtMaxNb2gCells);
		elementPropertiesformLayout.add(txtMaxNbTrxs);
		elementPropertiesformLayout.add(txtMaxNb2gPsSubscribers);
		elementPropertiesformLayout.add(txtMaxNb2gThroughput);
		elementPropertiesformLayout.add(txtMaxNbBcchSdcch);
		elementPropertiesformLayout.add(txtMaxNbAssignedPdch);
		elementPropertiesformLayout.add(txtMaxNbCells4each2GRA);
		elementPropertiesformLayout.add(txtMaxNbTrx4eachRA);
		elementPropertiesformLayout.add(txtMaxNbPsSubscribers4each2GRA);
		elementPropertiesformLayout.add(txtMaxTrputKbps4each2GRA);
		elementPropertiesformLayout.add(txtMaxNbBcchSdcch4eachRA);
		elementPropertiesformLayout.add(txtMaxNbAssignedPdch4eachRA);

		Label connectionsLabel3 = new Label("3G Dimensioning");
		Hr connectionsHr3 = new Hr();
		HorizontalLayout connectionsLayout3 = new HorizontalLayout(connectionsLabel3, connectionsHr3);
		connectionsLayout3.setWidthFull();
		connectionsLayout3.setAlignItems(FlexComponent.Alignment.CENTER);
		connectionsLabel3.getElement().getStyle().set("marginRight", "10px");
		connectionsLabel3.getElement().getStyle().set("flexGrow", "0");
		connectionsHr3.getElement().getStyle().set("flexGrow", "1");
		elementPropertiesformLayout.add(connectionsLayout3);
		elementPropertiesformLayout.setColspan(connectionsLayout3, 3);

		elementPropertiesformLayout.add(txtMaxNb3gCells);
		elementPropertiesformLayout.add(txtMaxNb3gPsSubscribers);
		elementPropertiesformLayout.add(txtMaxNb3gThroughput);
		elementPropertiesformLayout.add(txtMaxNbCells4each3GRA);
		elementPropertiesformLayout.add(txtMaxPsSubscribers4each3GRA);
		elementPropertiesformLayout.add(txtMaxTrputKbps4each3GRA);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}
	public Binder<InvSgsn> getBinder() {
		return invElementBinder;
	}

	public InvSgsn getInvSgsn() {
		return editedElement;
	}
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SGSN;
	}

	public SgsnType getSgsnType() {
		return sgsnType;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvSgsn loadElement(String elementObjectId) {
		if(PossibleNodeType.SGSN.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvSgsnService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			if(editedElement.getTypeId()!=null)
				sgsnType = UcmdbServices.getInstance().getSgsnTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvSgsn>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getSgsnService().saveDimensioningSgsn(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvSgsn(InvSgsn editedElement) {
		this.editedElement = editedElement;
	}

	public void setSgsnType(SgsnType sgsnType) {
		this.sgsnType = sgsnType;
	}

}
