package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMasks;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class MasksEditComponent extends AbstractAceElementEditComponent<InvMasks> {

	private static final long serialVersionUID = 1240631385794896081L;

	private ComboBox<InvSite> siteIdCombo;
	private ComboBox<MaskType> maskTypeCombo;
	private TextField maskId;
	private TextField maskName;
	private DatePicker insertDate;
	private DatePicker updateDate;

	private static final String MASK_ID = getTranslation("ucmdb.page.tab.mask.id");
	private static final String MASK_NAME = getTranslation("ucmdb.page.tab.mask.name");
	private static final String SITE_ID = getTranslation("ucmdb.form.bts.site.object.id");
	private static final String MASK_TYPE = getTranslation("ucmdb.page.tab.mask.type");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String UPDATE_DATE = getTranslation("ucmdb.view.nodeb.update.date.report");

	public MasksEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvMasksService(), elementId, PossibleNodeType.MASK, gmapBuilder,
				InvMasks.class);
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMasksService().saveMask(editedElement);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/masks-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MASKS_PAGE);
		}
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		maskId = new TextField(MASK_ID);
		maskId.setWidthFull();

		maskName = new TextField(MASK_NAME);
		maskName.setWidthFull();

		siteIdCombo = new ComboBox<InvSite>(SITE_ID);
		siteIdCombo.setWidthFull();
		siteIdCombo.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSites(getSelectedVersionId()));

		siteIdCombo.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			@Override
			public String apply(InvSite item) {
				if (item != null) {
					return item.getObjectId();
				}
				return "";
			}
		});

		maskTypeCombo = new ComboBox<MaskType>(MASK_TYPE);
		maskTypeCombo.setWidthFull();
		maskTypeCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchMaskTypes());

		maskTypeCombo.setItemLabelGenerator(new ItemLabelGenerator<MaskType>() {

			@Override
			public String apply(MaskType item) {
				if (item != null) {
					return item.getName();
				}
				return "";
			}
		});

		insertDate = new DatePicker(INSERT_DATE);
		insertDate.setWidthFull();

		updateDate = new DatePicker(UPDATE_DATE);
		updateDate.setWidthFull();

		invElementBinder.forField(maskId).asRequired().bind(InvMasks::getObjectId, InvMasks::setObjectId);
		invElementBinder.forField(maskName).asRequired().bind(InvMasks::getName, InvMasks::setName);
		invElementBinder.forField(siteIdCombo).asRequired().bind(InvMasks::getInvSite, InvMasks::setInvSite);
		invElementBinder.forField(maskTypeCombo).asRequired().bind(InvMasks::getMaskTypeValue, InvMasks::setMaskTypeValue);
		invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvMasks::getInvNetStatus,
				InvMasks::setInvNetStatus);
		invElementBinder.forField(insertDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvMasks::getInsertdate, InvMasks::setInsertdate);
		invElementBinder.forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvMasks::getChangedate, InvMasks::setChangedate);
		invElementBinder.forField(netStatusComponent.getProvisionnedDate())
				.withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvMasks::getProvisionedDate, InvMasks::setProvisionedDate);

		elementPropertiesformLayout.add(maskId, maskName, siteIdCombo, maskTypeCombo, insertDate, updateDate);
		addCommonFields();
		netStatusComponent.getFollowedAttLayout().add(insertDate, updateDate);
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MASK;
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvMasks loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvMasksService().findByObjectIdAndVersionId(elementObjectId,
					getSelectedVersionId());
		else
			this.editedElement = new InvMasks();

		invElementBinder = new Binder<InvMasks>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}