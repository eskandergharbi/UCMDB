package com.nettom.ace.ucmdb.ui.form.dimensioning;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;

public class MscDimensioningForm extends AbstractAceElementEditComponent<InvMsc> {

	public static final String MAX_2G_CELLS = getTranslation("ucmdb.form.msc.max2GCells");
	public static final String MAX_2G_CELLS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.max2GCells4EachLocArea");
	public static final String MAX_2G_ERLANGS = getTranslation("ucmdb.form.msc.max2GErlangs");
	public static final String MAX_2G_ERLANGS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.max2GErlangs4EachLocArea");
	public static final String MAX_2G_SUBSCRIBERS = getTranslation("ucmdb.form.msc.max2GSubscribers");
	public static final String MAX_2G_SUBSCRIBERS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.max2GSubscribers4EachLocArea");
	
	public static final String MAX_3G_CELLS = getTranslation("ucmdb.form.msc.max3GCells");
	public static final String MAX_3G_CELLS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.max3GCells4EachLocArea");
	public static final String MAX_3G_ERLANGS = getTranslation("ucmdb.form.msc.max3GErlangs");
	public static final String MAX_3G_ERLANGS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.max3GErlangs4EachLocArea");
	public static final String MAX_3G_SUBSCRIBERS = getTranslation("ucmdb.form.msc.max3GSubscribers");
	public static final String MAX_3G_SUBSCRIBERS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.max3GSubscribers4EachLocArea");
	public static final String MAX_BCCH_SDCCH = getTranslation("ucmdb.form.msc.maxBcchSdcch");
	public static final String MAX_BCCH_SDCCH_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.maxBcchSdcch4EachLocArea");
	public static final String MAX_BSCS = getTranslation("ucmdb.form.msc.maxBscs");
	public static final String MAX_ERLANGS = getTranslation("ucmdb.form.msc.maxErlangs");
	public static final String MAX_PAGING_CAP = getTranslation("ucmdb.form.msc.maxPagingCap");
	public static final String MAX_RNCS = getTranslation("ucmdb.form.msc.maxRncs");
	public static final String MAX_SUBSCRIBERS = getTranslation("ucmdb.form.msc.maxSubscribers");
	public static final String MAX_TRXS = getTranslation("ucmdb.form.msc.maxTrxs");
	public static final String MAX_TRXS_FOR_EACH_LOC_AREA = getTranslation("ucmdb.form.msc.maxTrxs4EachLocArea");
	public static final String MSC_BHCA = getTranslation("ucmdb.form.msc.mscBhca");
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private IntegerField IMaxBscs;
	private NumberField IMaxErlangs;
	private IntegerField IMaxPagingCap;
	private IntegerField IMaxRncs;
	private NumberField IMaxSubscribers;
	private IntegerField IMscBhca;

	private NumberField Max2GCells;
	private NumberField Max2GCells4EachLocArea;
	private NumberField Max2GErlangs;
	private NumberField Max2GErlangs4EachLocArea;
	private NumberField Max2GSubscribers;
	private NumberField Max2GSubscribers4EachLocArea;
	private NumberField Max3GCells;
	private NumberField Max3GCells4EachLocArea;
	private NumberField Max3GErlangs;
	private NumberField Max3GErlangs4EachLocArea;

	private NumberField Max3GSubscribers;
	private NumberField Max3GSubscribers4EachLocArea;
	private NumberField MaxBcchSdcch;
	private NumberField MaxBcchSdcch4EachLocArea;
	private NumberField MaxTrxs;
	private NumberField MaxTrxs4EachLocArea;

	private MscType mscType;

	public MscDimensioningForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvMscService(), elementObjectId, possibleNodeType);

		IMaxErlangs = new NumberField(MAX_ERLANGS);
		IMaxSubscribers = new NumberField(MAX_SUBSCRIBERS);
		IMaxBscs = new IntegerField(MAX_BSCS);
		IMaxRncs = new IntegerField(MAX_RNCS);
		IMaxPagingCap = new IntegerField(MAX_PAGING_CAP);
		IMscBhca = new IntegerField(MSC_BHCA);
		Max2GErlangs = new NumberField(MAX_2G_ERLANGS);
		Max2GCells = new NumberField(MAX_2G_CELLS);
		Max2GSubscribers = new NumberField(MAX_2G_SUBSCRIBERS);
		MaxBcchSdcch = new NumberField(MAX_BCCH_SDCCH);
		MaxTrxs = new NumberField(MAX_TRXS);
		Max2GErlangs4EachLocArea = new NumberField(MAX_2G_ERLANGS_FOR_EACH_LOC_AREA);
		Max2GCells4EachLocArea = new NumberField(MAX_2G_CELLS_FOR_EACH_LOC_AREA);
		Max2GSubscribers4EachLocArea = new NumberField(MAX_2G_SUBSCRIBERS_FOR_EACH_LOC_AREA);
		MaxBcchSdcch4EachLocArea = new NumberField(MAX_BCCH_SDCCH_FOR_EACH_LOC_AREA);
		MaxTrxs4EachLocArea = new NumberField(MAX_TRXS_FOR_EACH_LOC_AREA);
		Max3GErlangs = new NumberField(MAX_3G_ERLANGS);
		Max3GCells = new NumberField(MAX_3G_CELLS);
		Max3GSubscribers = new NumberField(MAX_3G_SUBSCRIBERS);
		Max3GErlangs4EachLocArea = new NumberField(MAX_3G_ERLANGS_FOR_EACH_LOC_AREA);
		Max3GCells4EachLocArea = new NumberField(MAX_3G_CELLS_FOR_EACH_LOC_AREA);
		Max3GSubscribers4EachLocArea = new NumberField(MAX_3G_SUBSCRIBERS_FOR_EACH_LOC_AREA);

		IMaxErlangs.setWidthFull();
		IMaxSubscribers.setWidthFull();
		IMaxBscs.setWidthFull();
		IMaxRncs.setWidthFull();
		IMaxPagingCap.setWidthFull();
		IMscBhca.setWidthFull();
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
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_ERLANGS))
	    .bind(InvMsc::getMaxNbErlangs, InvMsc::setMaxNbErlangs);

	invElementBinder.forField(IMaxSubscribers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_SUBSCRIBERS))
	    .bind(InvMsc::getMaxNbCsSubscribers, InvMsc::setMaxNbCsSubscribers);

	invElementBinder.forField(IMaxBscs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_BSCS))
	    .bind(InvMsc::getMaxBscs, InvMsc::setMaxBscs);

	invElementBinder.forField(IMaxRncs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_RNCS))
	    .bind(InvMsc::getMaxRncs, InvMsc::setMaxRncs);

	invElementBinder.forField(IMaxPagingCap)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_PAGING_CAP))
	    .bind(InvMsc::getMaxPagingCap, InvMsc::setMaxPagingCap);

	invElementBinder.forField(IMscBhca)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MSC_BHCA))
	    .bind(InvMsc::getMscBhca, InvMsc::setMscBhca);

	invElementBinder.forField(Max2GErlangs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_ERLANGS))
	    .bind(InvMsc::getMax2GNbErlangs, InvMsc::setMax2GNbErlangs);

	invElementBinder.forField(Max2GCells)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_CELLS))
	    .bind(InvMsc::getMaxNb2GCells, InvMsc::setMaxNb2GCells);

	invElementBinder.forField(Max2GSubscribers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_SUBSCRIBERS))
	    .bind(InvMsc::getMaxNb2GCsSubscribers, InvMsc::setMaxNb2GCsSubscribers);

	invElementBinder.forField(MaxBcchSdcch)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_BCCH_SDCCH))
	    .bind(InvMsc::getMaxNbBcchSdcch, InvMsc::setMaxNbBcchSdcch);

	invElementBinder.forField(MaxTrxs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_TRXS))
	    .bind(InvMsc::getMaxNbTrxs, InvMsc::setMaxNbTrxs);

	invElementBinder.forField(Max2GErlangs4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_ERLANGS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNbErlangs4each2GLA, InvMsc::setMaxNbErlangs4each2GLA);

	invElementBinder.forField(Max2GCells4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_CELLS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNb2GCells4eachLA, InvMsc::setMaxNb2GCells4eachLA);

	invElementBinder.forField(Max2GSubscribers4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_2G_SUBSCRIBERS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNbCsSubscribers4each2GLA, InvMsc::setMaxNbCsSubscribers4each2GLA);

	invElementBinder.forField(MaxBcchSdcch4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_BCCH_SDCCH_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNbBcchSdcch4eachLA, InvMsc::setMaxNbBcchSdcch4eachLA);

	invElementBinder.forField(MaxTrxs4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_TRXS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNbTrx4eachLA, InvMsc::setMaxNbTrx4eachLA);

	invElementBinder.forField(Max3GErlangs)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_ERLANGS))
	    .bind(InvMsc::getMax3GNbErlangs, InvMsc::setMax3GNbErlangs);

	invElementBinder.forField(Max3GCells)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_CELLS))
	    .bind(InvMsc::getMaxNb3GCells, InvMsc::setMaxNb3GCells);

	invElementBinder.forField(Max3GSubscribers)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_SUBSCRIBERS))
	    .bind(InvMsc::getMaxNb3GCsSubscribers, InvMsc::setMaxNb3GCsSubscribers);

	invElementBinder.forField(Max3GErlangs4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_ERLANGS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNbErlangs4each3GLA, InvMsc::setMaxNbErlangs4each3GLA);

	invElementBinder.forField(Max3GCells4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_CELLS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNb3GCells4eachLA, InvMsc::setMaxNb3GCells4eachLA);

	invElementBinder.forField(Max3GSubscribers4EachLocArea)
	    .withNullRepresentation(null)
	    .withValidator(value -> value == null || value >= 0, 
	        UcmdbI18NProvider.getTranslation("ucmdb.exception.logical.config.fields", MAX_3G_SUBSCRIBERS_FOR_EACH_LOC_AREA))
	    .bind(InvMsc::getMaxNbCsSubscribers4each3GLA, InvMsc::setMaxNbCsSubscribers4each3GLA);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		} else if (editedElement == null && mscType != null) {
			
			if (mscType.getMaxBscs() != null)
				IMaxBscs.setValue(mscType.getMaxBscs());
			if (mscType.getMaxRncs() != null)
				IMaxRncs.setValue(mscType.getMaxRncs());
			if (mscType.getMaxPagingCap() != null)
				IMaxPagingCap.setValue(mscType.getMaxPagingCap());
			if (mscType.getMscBhca() != null)
				IMscBhca.setValue(mscType.getMscBhca());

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

		elementPropertiesformLayout.add(IMaxErlangs);
		elementPropertiesformLayout.add(IMaxSubscribers);
		elementPropertiesformLayout.add(IMaxBscs);
		elementPropertiesformLayout.add(IMaxRncs);
		elementPropertiesformLayout.add(IMaxPagingCap);
		elementPropertiesformLayout.add(IMscBhca);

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

	public Binder<InvMsc> getBinder() {
		return invElementBinder;
	}

	public InvMsc getInvMsc() {
		return editedElement;
	}

	public MscType getMscType() {
		return mscType;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MSC;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvMsc loadElement(String elementObjectId) {
		if (PossibleNodeType.MSC.equals(nodeType)) {
			editedElement = UcmdbServices.getInstance().getInvMscService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				mscType = UcmdbServices.getInstance().getMscTypeService().loadById(editedElement.getTypeId());

		}
		invElementBinder = new Binder<InvMsc>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	protected void saveAction() throws UcmdbException {
	    if (invElementBinder.isValid()) {
	        invElementBinder.writeBeanIfValid(editedElement);
	        UcmdbServices.getInstance().getMscService().saveDimensioningMsc(editedElement, getSelectedVersionId());
	    }
	}
	public void setInvMsc(InvMsc editedElement) {
		this.editedElement = editedElement;
	}

	public void setMscType(MscType MscType) {
		this.mscType = MscType;
	}
}
