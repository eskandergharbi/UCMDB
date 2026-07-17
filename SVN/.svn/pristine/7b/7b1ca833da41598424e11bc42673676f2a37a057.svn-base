package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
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

public class SpliceModulesEditComponent extends AbstractAceElementEditComponent<InvSpliceModules> {

	private static final long serialVersionUID = 1240631385794896081L;

	private ComboBox<InvSite> siteIdCombo;
	private ComboBox<SpliceModuleType> spliceModuleTypeCombo;
	private TextField spliceModulesName;
	private DatePicker insertDate;
	private DatePicker updateDate;

	private static final String SPLICE_MODULE_NAME = getTranslation("ucmdb.page.tab.splice.module.name");
	private static final String SITE_ID = getTranslation("ucmdb.form.bts.site.object.id");
	private static final String SPLICE_MODULE_TYPE = getTranslation("ucmdb.page.tab.splice.module.type");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String UPDATE_DATE = getTranslation("ucmdb.view.nodeb.update.date.report");

	public SpliceModulesEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvSpliceModulesService(), elementId, PossibleNodeType.SpliceModule,
				gmapBuilder, InvSpliceModules.class);
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getSpliceModuleService().saveSpliceModule(editedElement, false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/splice-modules-page/" + this.editedElement.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_SPLICE_MODULES_PAGE);
		}
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		spliceModulesName = new TextField(SPLICE_MODULE_NAME);
		spliceModulesName.setWidthFull();

		siteIdCombo = new ComboBox<InvSite>(SITE_ID);
		siteIdCombo.setWidthFull();
		siteIdCombo.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSites(getSelectedVersionId()));

		siteIdCombo.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			@Override
			public String apply(InvSite item) {
				if (item != null) {
					return item.getName();
				}
				return "";
			}
		});

		spliceModuleTypeCombo = new ComboBox<SpliceModuleType>(SPLICE_MODULE_TYPE);
		spliceModuleTypeCombo.setWidthFull();
		spliceModuleTypeCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchSpliceModuleTypes());

		spliceModuleTypeCombo.setItemLabelGenerator(new ItemLabelGenerator<SpliceModuleType>() {

			@Override
			public String apply(SpliceModuleType item) {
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

		invElementBinder.forField(spliceModulesName).asRequired().bind(InvSpliceModules::getName, InvSpliceModules::setName);
		invElementBinder.forField(siteIdCombo).asRequired().bind(InvSpliceModules::getInvSite, InvSpliceModules::setInvSite);
		invElementBinder.forField(spliceModuleTypeCombo).asRequired().bind(InvSpliceModules::getSpliceModuleTypeValue, InvSpliceModules::setSpliceModuleTypeValue);
		invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvSpliceModules::getInvNetStatus,
				InvSpliceModules::setInvNetStatus);
		invElementBinder.forField(insertDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvSpliceModules::getInsertdate, InvSpliceModules::setInsertdate);
		invElementBinder.forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvSpliceModules::getChangedate, InvSpliceModules::setChangedate);
		invElementBinder.forField(netStatusComponent.getProvisionnedDate())
				.withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvSpliceModules::getProvisionedDate, InvSpliceModules::setProvisionedDate);

		elementPropertiesformLayout.add(spliceModulesName, siteIdCombo, spliceModuleTypeCombo/*, insertDate, updateDate*/);
		addCommonFields();
//		netStatusComponent.getFollowedAttLayout().add(insertDate, updateDate);
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.SpliceModule;
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvSpliceModules loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvSpliceModulesService().findByNameAndVersionId(elementObjectId,
					getSelectedVersionId());
		else
			this.editedElement = new InvSpliceModules();

		invElementBinder = new Binder<InvSpliceModules>();
		editedElement.setVersionId(getSelectedVersionId());
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}