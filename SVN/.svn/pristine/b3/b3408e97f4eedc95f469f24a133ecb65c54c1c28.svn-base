package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class MssDimensioningForm extends AbstractAceElementEditComponent<InvMss> {

	public static final String MAX_2G_CELLS = getTranslation("ucmdb.form.mss.max2GCells");
	public static final String MAX_2G_CELLS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.mss.max2GCells4EachLocArea");
	public static final String MAX_2G_ERLANGS = getTranslation("ucmdb.form.mss.max2GErlangs");
	public static final String MAX_2G_ERLANGS_FOR_EACH_LOC_AREA = getTranslation(
			"ucmdb.form.mss.max2GErlangs4EachLocArea");
	public static final String MAX_2G_SUBSCRIBERS = getTranslation("ucmdb.form.mss.max2GSubscribers");
	public static final String MAX_2G_SUBSCRIBERS_FOR_EACH_LOC_AREA = getTranslation(
			"ucmdb.form.mss.max2GSubscribers4EachLocArea");
	public static final String MAX_3G_CELLS = getTranslation("ucmdb.form.mss.max3GCells");

	public static final String MAX_3G_CELLS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.mss.max3GCells4EachLocArea");
	public static final String MAX_3G_ERLANGS = getTranslation("ucmdb.form.mss.max3GErlangs");
	public static final String MAX_3G_ERLANGS_FOR_EACH_LOC_AREA = getTranslation(
			"ucmdb.form.mss.max3GErlangs4EachLocArea");
	public static final String MAX_3G_SUBSCRIBERS = getTranslation("ucmdb.form.mss.max3GSubscribers");
	public static final String MAX_3G_SUBSCRIBERS_FOR_EACH_LOC_AREA = getTranslation(
			"ucmdb.form.mss.max3GSubscribers4EachLocArea");
	public static final String MAX_BCCH_SDCCH = getTranslation("ucmdb.form.mss.maxBcchSdcch");
	public static final String MAX_BCCH_SDCCH_FOR_EACH_LOC_AREA = getTranslation(
			"ucmdb.form.mss.maxBcchSdcch4EachLocArea");
	public static final String MAX_BSCS = getTranslation("ucmdb.form.mss.maxBscs");
	public static final String MAX_ERLANGS = getTranslation("ucmdb.form.mss.maxErlangs");
	public static final String MAX_PAGING_CAP = getTranslation("ucmdb.form.mss.maxPagingCap");

	public static final String MAX_RNCS = getTranslation("ucmdb.form.mss.maxRncs");
	public static final String MAX_SUBSCRIBERS = getTranslation("ucmdb.form.mss.maxSubscribers");
	public static final String MAX_TRXS = getTranslation("ucmdb.form.mss.maxTrxs");
	public static final String MAX_TRXS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.mss.maxTrxs4EachLocArea");
	public static final String MSS_BHCA = getTranslation("ucmdb.form.mss.mssBhca");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private IntegerField IMaxBscs;
	private IntegerField IMaxErlangs;
	private IntegerField IMaxPagingCap;
	private IntegerField IMaxRncs;
	private IntegerField IMaxSubscribers;
	private IntegerField IMssBhca;
	private IntegerField Max2GCells;

	private IntegerField Max2GCells4EachLocArea;
	private NumberField Max2GErlangs;
	private IntegerField Max2GErlangs4EachLocArea;
	private IntegerField Max2GSubscribers;
	private IntegerField Max2GSubscribers4EachLocArea;
	private IntegerField Max3GCells;
	private IntegerField Max3GCells4EachLocArea;
	private NumberField Max3GErlangs;
	private NumberField Max3GErlangs4EachLocArea;
	private IntegerField Max3GSubscribers;

	private IntegerField Max3GSubscribers4EachLocArea;
	private IntegerField MaxBcchSdcch;
	private IntegerField MaxBcchSdcch4EachLocArea;
	private IntegerField MaxTrxs;
	private IntegerField MaxTrxs4EachLocArea;
	private MssType mssType;

	public MssDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMssService(), elementObjectId, possibleNodeType);

		IMaxErlangs = new IntegerField(MAX_ERLANGS);
		IMaxSubscribers = new IntegerField(MAX_SUBSCRIBERS);
		IMaxBscs = new IntegerField(MAX_BSCS);
		IMaxRncs = new IntegerField(MAX_RNCS);
		IMaxPagingCap = new IntegerField(MAX_PAGING_CAP);
		IMssBhca = new IntegerField(MSS_BHCA);
		Max2GErlangs = new NumberField(MAX_2G_ERLANGS);
		Max2GCells = new IntegerField(MAX_2G_CELLS);
		Max2GSubscribers = new IntegerField(MAX_2G_SUBSCRIBERS);
		MaxBcchSdcch = new IntegerField(MAX_BCCH_SDCCH);
		MaxTrxs = new IntegerField(MAX_TRXS);
		Max2GErlangs4EachLocArea = new IntegerField(MAX_2G_ERLANGS_FOR_EACH_LOC_AREA);
		Max2GCells4EachLocArea = new IntegerField(MAX_2G_CELLS_FOR_EACH_LOC_AREA);
		Max2GSubscribers4EachLocArea = new IntegerField(MAX_2G_SUBSCRIBERS_FOR_EACH_LOC_AREA);
		MaxBcchSdcch4EachLocArea = new IntegerField(MAX_BCCH_SDCCH_FOR_EACH_LOC_AREA);
		MaxTrxs4EachLocArea = new IntegerField(MAX_TRXS_FOR_EACH_LOC_AREA);
		Max3GErlangs = new NumberField(MAX_3G_ERLANGS);
		Max3GCells = new IntegerField(MAX_3G_CELLS);
		Max3GSubscribers = new IntegerField(MAX_3G_SUBSCRIBERS);
		Max3GErlangs4EachLocArea = new NumberField(MAX_3G_ERLANGS_FOR_EACH_LOC_AREA);
		Max3GCells4EachLocArea = new IntegerField(MAX_3G_CELLS_FOR_EACH_LOC_AREA);
		Max3GSubscribers4EachLocArea = new IntegerField(MAX_3G_SUBSCRIBERS_FOR_EACH_LOC_AREA);

		IMaxErlangs.setWidthFull();
		IMaxSubscribers.setWidthFull();
		IMaxBscs.setWidthFull();
		IMaxRncs.setWidthFull();
		IMaxPagingCap.setWidthFull();
		IMssBhca.setWidthFull();
		Max2GErlangs.setWidthFull();
		Max2GCells.setWidthFull();
		Max2GSubscribers.setWidthFull();
		MaxBcchSdcch.setWidthFull();
		MaxTrxs.setWidthFull();
		Max2GErlangs4EachLocArea.setWidthFull();
		Max2GCells4EachLocArea.setWidthFull();
		Max2GSubscribers4EachLocArea.setWidthFull();
		MaxBcchSdcch4EachLocArea.setWidthFull();
		MaxTrxs4EachLocArea.setWidthFull();
		Max3GErlangs.setWidthFull();
		Max3GCells.setWidthFull();
		Max3GSubscribers.setWidthFull();
		Max3GErlangs4EachLocArea.setWidthFull();
		Max3GCells4EachLocArea.setWidthFull();
		Max3GSubscribers4EachLocArea.setWidthFull();

		invElementBinder.forField(IMaxErlangs)
	    .withNullRepresentation(null)
	    .withConverter(
	            Integer::floatValue,
	            Float::intValue
	        )
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_ERLANGS))
	    .bind(InvMss::getMaxerLangs, InvMss::setMaxerLangs);

	invElementBinder.forField(IMaxSubscribers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_SUBSCRIBERS))
	    .bind(InvMss::getMaxSubscribers, InvMss::setMaxSubscribers);

	invElementBinder.forField(IMaxBscs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_BSCS))
	    .bind(InvMss::getMaxBscs, InvMss::setMaxBscs);

	invElementBinder.forField(IMaxRncs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_RNCS))
	    .bind(InvMss::getMaxRncs, InvMss::setMaxRncs);

	invElementBinder.forField(IMaxPagingCap)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_PAGING_CAP))
	    .bind(InvMss::getMaxPagingCap, InvMss::setMaxPagingCap);

	invElementBinder.forField(IMssBhca)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MSS_BHCA))
	    .bind(InvMss::getMssBhCa, InvMss::setMssBhCa);

	invElementBinder.forField(Max2GErlangs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_ERLANGS))
	    .bind(InvMss::getMax2GErlangs, InvMss::setMax2GErlangs);

	invElementBinder.forField(Max2GCells)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_CELLS))
	    .bind(InvMss::getMax2GCells, InvMss::setMax2GCells);

	invElementBinder.forField(Max2GSubscribers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_SUBSCRIBERS))
	    .bind(InvMss::getMax2GSubscribers, InvMss::setMax2GSubscribers);

	invElementBinder.forField(MaxBcchSdcch)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_BCCH_SDCCH))
	    .bind(InvMss::getMaxBcChSDcCh, InvMss::setMaxBcChSDcCh);

	invElementBinder.forField(MaxTrxs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_TRXS))
	    .bind(InvMss::getMaxTrxs, InvMss::setMaxTrxs);

	invElementBinder.forField(Max2GErlangs4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_ERLANGS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMax2GErlangs4EachLocarea, InvMss::setMax2GErlangs4EachLocarea);

	invElementBinder.forField(Max2GCells4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_CELLS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMax2GCells4EachLocarea, InvMss::setMax2GCells4EachLocarea);

	invElementBinder.forField(Max2GSubscribers4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_SUBSCRIBERS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMax2GSubscribers4EachLocarea, InvMss::setMax2GSubscribers4EachLocarea);

	invElementBinder.forField(MaxBcchSdcch4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_BCCH_SDCCH_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMaxBcChsDcch4EachLocarea, InvMss::setMaxBcChsDcch4EachLocarea);

	invElementBinder.forField(MaxTrxs4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_TRXS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMaxTrxs4EachLocarea, InvMss::setMaxTrxs4EachLocarea);

	invElementBinder.forField(Max3GErlangs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_ERLANGS))
	    .bind(InvMss::getMax3GErlangs, InvMss::setMax3GErlangs);

	invElementBinder.forField(Max3GCells)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_CELLS))
	    .bind(InvMss::getMax3GCells, InvMss::setMax3GCells);

	invElementBinder.forField(Max3GSubscribers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_SUBSCRIBERS))
	    .bind(InvMss::getMax3GSubscribers, InvMss::setMax3GSubscribers);

	invElementBinder.forField(Max3GErlangs4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_ERLANGS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMax3GErlangs4EachLocarea, InvMss::setMax3GErlangs4EachLocarea);

	invElementBinder.forField(Max3GCells4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_CELLS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMax3GCells4EachLocarea, InvMss::setMax3GCells4EachLocarea);

	invElementBinder.forField(Max3GSubscribers4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_SUBSCRIBERS_FOR_EACH_LOC_AREA))
	    .bind(InvMss::getMax3GSubscribers4EachLocarea, InvMss::setMax3GSubscribers4EachLocarea);


		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && mssType != null) {
			if (mssType.getMaxSubscribers() != null)
				IMaxSubscribers.setValue(mssType.getMaxSubscribers());
			if (mssType.getMaxBscs() != null)
				IMaxBscs.setValue(mssType.getMaxBscs());
			if (mssType.getMaxRncs() != null)
				IMaxRncs.setValue(mssType.getMaxRncs());
			if (mssType.getMaxPagingCap() != null)
				IMaxPagingCap.setValue(mssType.getMaxPagingCap());

			if (mssType.getMssBhCa() != null)
				IMssBhca.setValue(mssType.getMssBhCa());

			if (mssType.getMax2GErlangs() != null)
				Max2GErlangs.setValue(mssType.getMax2GErlangs());
			if (mssType.getMax2GCells() != null)
				Max2GCells.setValue(mssType.getMax2GCells());
			if (mssType.getMax2GSubscribers() != null)
				Max2GSubscribers.setValue(mssType.getMax2GSubscribers());
			if (mssType.getMaxBcChSDcCh() != null)
				MaxBcchSdcch.setValue(mssType.getMaxBcChSDcCh());
			if (mssType.getMaxTrxs() != null)
				MaxTrxs.setValue(mssType.getMaxTrxs());
			if (mssType.getMax2GErlangs4EachLocarea() != null)
				Max2GErlangs4EachLocArea.setValue(mssType.getMax2GErlangs4EachLocarea().intValue());
			if (mssType.getMax2GCells4EachLocarea() != null)
				Max2GCells4EachLocArea.setValue(mssType.getMax2GCells4EachLocarea());
			if (mssType.getMax2GSubscribers4EachLocarea() != null)
				Max2GSubscribers4EachLocArea.setValue(mssType.getMax2GSubscribers4EachLocarea().intValue());
			if (mssType.getMaxBcChsDcch4EachLocarea() != null)
				MaxBcchSdcch4EachLocArea.setValue(mssType.getMaxBcChsDcch4EachLocarea());
			if (mssType.getMaxTrxs4EachLocarea() != null)
				MaxTrxs4EachLocArea.setValue(mssType.getMaxTrxs4EachLocarea());

			if (mssType.getMax3GErlangs() != null)
				Max3GErlangs.setValue(mssType.getMax3GErlangs());
			if (mssType.getMax3GCells() != null)
				Max3GCells.setValue(mssType.getMax3GCells());
			if (mssType.getMax3GSubscribers() != null)
				Max3GSubscribers.setValue(mssType.getMax3GSubscribers());
			if (mssType.getMax3GErlangs4EachLocarea() != null)
				Max3GErlangs4EachLocArea.setValue(mssType.getMax3GErlangs4EachLocarea());
			if (mssType.getMax3GCells4EachLocarea() != null)
				Max3GCells4EachLocArea.setValue(mssType.getMax3GCells4EachLocarea());
			if (mssType.getMax3GSubscribers4EachLocarea() != null)
				Max3GSubscribers4EachLocArea.setValue(mssType.getMax3GSubscribers4EachLocarea());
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

		elementPropertiesformLayout.add(IMaxErlangs, IMaxSubscribers, IMaxBscs, IMaxRncs, IMaxPagingCap, IMssBhca);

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

		elementPropertiesformLayout.add(Max2GErlangs);
		elementPropertiesformLayout.add(Max2GCells);
		elementPropertiesformLayout.add(Max2GSubscribers);
		elementPropertiesformLayout.add(MaxBcchSdcch);
		elementPropertiesformLayout.add(MaxTrxs);
		elementPropertiesformLayout.add(Max2GErlangs4EachLocArea);
		elementPropertiesformLayout.add(Max2GCells4EachLocArea);
		elementPropertiesformLayout.add(Max2GSubscribers4EachLocArea);
		elementPropertiesformLayout.add(MaxBcchSdcch4EachLocArea);
		elementPropertiesformLayout.add(MaxTrxs4EachLocArea);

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

		elementPropertiesformLayout.add(Max3GErlangs);
		elementPropertiesformLayout.add(Max3GCells);
		elementPropertiesformLayout.add(Max3GSubscribers);
		elementPropertiesformLayout.add(Max3GErlangs4EachLocArea);
		elementPropertiesformLayout.add(Max3GCells4EachLocArea);
		elementPropertiesformLayout.add(Max3GSubscribers4EachLocArea);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
	}

	public InvMss getInvMss() {
		return editedElement;
	}

	public MssType getMssType() {
		return mssType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MSS;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvMss loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvMssService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if(editedElement.getTypeId()!=null)
				mssType = UcmdbServices.getInstance().getMssTypeService().loadById(editedElement.getTypeId());
		}
		invElementBinder = new Binder<InvMss>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMssService().saveDimensioningMss(editedElement, getSelectedVersionId());
	    }
	}

	public void setInvMss(InvMss invMss) {
		this.editedElement = invMss;
	}

	public void setMssType(MssType mssType) {
		this.mssType = mssType;
	}
}
