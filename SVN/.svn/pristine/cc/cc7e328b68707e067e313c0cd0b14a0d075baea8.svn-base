package com.nettom.ace.ucmdb.ui.views.location;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.model.view.warehouse.InvWarehouseView;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.converter.LocalDateToDateConverter;

public class SiteMiscellaneousDetailsEdit extends AbstractAceElementEditComponent<InvSite>{
	private static final long serialVersionUID = 1L;
	private static final String ON_AIR_DATE = getTranslation("ucmdb.view.on.air.date");
	private static final String IS_HUB_SITE = getTranslation("ucmdb.view.isHubSite");
	
	private static final String PARENT_ID = getTranslation("ucmdb.view.parentId");
	private static final String CHILDREN_SITES = getTranslation("ucmdb.view.childrenSites");
	private static final String MANAGED_BY = getTranslation("ucmdb.view.managedBy");

	private static final String EXCHANGE_CODE = getTranslation("ucmdb.view.exchangeCode");
	private static final String WAREHOUSE = getTranslation("ucmdb.view.warehouse");

	private static final String SITE_CATEGORY = getTranslation("ucmdb.view.siteCategory");
	private static final String IS_HUB_SITE_MSG = getTranslation("ucmdb.view.isHubSite.popup.message");
	
	private DatePicker onAirDate;
	private MultiComboBox<InvSite> childrenSiteCombo;
	private ComboBox<Boolean> isHubSite;
	private ComboBox<InvSite> parentCombo;
	private ComboBox<SiteManager> managedByCombo;
	private ComboBox<SitePriority> sitePriorityCombo;
	private ComboBox<SiteCategory> siteCategoryCombo;
	private TextField exchangeCode;
	private ComboBox<InvWarehouseView> warehouseCombo;
	
	public SiteMiscellaneousDetailsEdit(String elementObjectId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvSiteService(), elementObjectId, PossibleNodeType.Site,gmapBuilder);
	
		
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		
		onAirDate = new DatePicker(ON_AIR_DATE);

		invElementBinder.forField(onAirDate).withConverter(new LocalDateToDateConverter())
				.bind(InvSite::getOnAirDate, InvSite::setOnAirDate);
		isHubSite = new ComboBox<Boolean>();
		isHubSite.setLabel(IS_HUB_SITE);
		isHubSite.setItems(true,false);
		isHubSite.setValue(false);
		
		invElementBinder.forField(isHubSite).bind(InvSite::isHubSite, InvSite::setHubSite);
		childrenSiteCombo = new MultiComboBox<InvSite>();
		childrenSiteCombo.setLabel(CHILDREN_SITES);
		if(this.editedElement!=null)
		childrenSiteCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
				.fetchInvSite(getSelectedVersionId(), QInvSite.invSite.id.ne(this.editedElement.getId())));
		else
			childrenSiteCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchInvSite(getSelectedVersionId()));
		childrenSiteCombo.setEnabled(false);
		List<InvSite> childrens = Collections.emptyList();
		if(this.editedElement!=null)
		UcmdbServices.getInstance().getInvSiteService()
				.getHubSiteChildrens(this.editedElement.getId(), getSelectedVersionId());
		else {
			//TODO
		}
		if (!childrens.isEmpty()) {
			childrenSiteCombo.setValue(childrens.stream().collect(Collectors.toSet()));
		}
		if (this.editedElement!=null && this.editedElement.isHubSite()) {
			childrenSiteCombo.setEnabled(true);
		}
		isHubSite.addValueChangeListener(listener -> {
			if (isHubSite.getValue() == false) {
				if (!childrenSiteCombo.getValue().isEmpty()) {
					Dialog confirmDialog = new Dialog();
					confirmDialog.add(new Text(IS_HUB_SITE_MSG));

					Button confirmButton = new Button(CONFIRM_BUTTON, event -> {

						childrenSiteCombo.setEnabled(false);
						childrenSiteCombo.clear();
						confirmDialog.close();
					});
					Button cancelButton = new Button(BUTTON_CANCEL, event -> {
						isHubSite.setValue(true);
						confirmDialog.close();

					});
					cancelButton.addClassName("verticalLayout-resize");
					HorizontalLayout btns = new HorizontalLayout();
					btns.add(confirmButton, cancelButton);
					btns.setJustifyContentMode(JustifyContentMode.CENTER);
					confirmDialog.add(btns);

					confirmDialog.open();
				} else {
					childrenSiteCombo.setEnabled(false);
				}
			} else {

				childrenSiteCombo.setEnabled(true);
			}

		});
		parentCombo = new ComboBox<InvSite>();
		parentCombo.setLabel(PARENT_ID);
		parentCombo.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				if (item != null && item.getObjectId() != null)
					return item.getObjectId();

				return "";
			}
		});
		if(this.editedElement!=null)
		parentCombo
				.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId(),
						QInvSite.invSite.id.ne(this.editedElement.getId()), QInvSite.invSite.hubSite.eq(true)));
		else
			parentCombo
			.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId(), QInvSite.invSite.hubSite.eq(true)));
		invElementBinder.forField(parentCombo).bind(InvSite::getInvParentHubSite, InvSite::setInvParentHubSite);
		managedByCombo = new ComboBox<SiteManager>();

		managedByCombo.setLabel(MANAGED_BY);
		managedByCombo.setItemLabelGenerator(new ItemLabelGenerator<SiteManager>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(SiteManager item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		managedByCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchSiteManagers());
		invElementBinder.forField(managedByCombo).bind(InvSite::getInvSiteManager, InvSite::setInvSiteManager);
		sitePriorityCombo = new ComboBox<SitePriority>();
		sitePriorityCombo.setLabel(UcmdbConstant.SITE_PRIORITY);
		sitePriorityCombo.setItemLabelGenerator(new ItemLabelGenerator<SitePriority>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(SitePriority item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		sitePriorityCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchSitePriorities());
		invElementBinder.forField(sitePriorityCombo).bind(InvSite::getInvSitePriority, InvSite::setInvSitePriority);
		siteCategoryCombo = new ComboBox<SiteCategory>();
		siteCategoryCombo.setLabel(SITE_CATEGORY);
		siteCategoryCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchSiteCategories());
		siteCategoryCombo.setItemLabelGenerator(new ItemLabelGenerator<SiteCategory>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(SiteCategory item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});
		invElementBinder.forField(siteCategoryCombo).bind(InvSite::getInvSiteCategory, InvSite::setInvSiteCategory);

		exchangeCode = new TextField();
		exchangeCode.setLabel(EXCHANGE_CODE);
		siteCategoryCombo.addValueChangeListener(listener -> {
			if (listener.getValue() != null) {
				exchangeCode.setEnabled(listener.getValue().isExchange());
			}else {
				exchangeCode.setEnabled(false);
			}

		});
		exchangeCode.setEnabled(false);
		invElementBinder.forField(exchangeCode).withValidator((value,context) ->{
			try {
			UcmdbServices.getInstance().getSiteService().validateExchangeCode(editedElement.getId(),editedElement.getName(),editedElement.getObjectId(),  value,getSelectedVersionId()) ;
			return ValidationResult.ok();
			}catch(UcmdbException ex) {
				return ValidationResult.error(ex.getMessage());
			}
		}).bind(InvSite::getExchangeCode, InvSite::setExchangeCode);
		
		warehouseCombo = new ComboBox<InvWarehouseView>();
		warehouseCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchWarehouses());
		warehouseCombo.setLabel(WAREHOUSE);
		warehouseCombo.setItemLabelGenerator(new ItemLabelGenerator<InvWarehouseView>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvWarehouseView item) {
				if (item != null && item.getWarehouseName() != null)
					return item.getWarehouseName();

				return "";
			}
		});
		invElementBinder.forField(warehouseCombo).bind(InvSite::getInvWarehouseView, InvSite::setInvWarehouseView);

		elementPropertiesformLayout.add(onAirDate, isHubSite, childrenSiteCombo, parentCombo, managedByCombo,
				sitePriorityCombo, siteCategoryCombo, exchangeCode, warehouseCombo);
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		
		return elementDetailsLayout;
	}

	@Override
	protected void saveAction() {
		try {

				UcmdbServices.getInstance().getSiteService().siteDetailsMiscellaneousSave(this.editedElement,
						getSelectedVersionId(), new ArrayList<>(childrenSiteCombo.getValue()));
			} catch (Exception e) {
			getLogger().error("Error while Saving Element :", e);
				NotificationManager.autoCloseableErrorNotification(
						e.getMessage() != null ? e.getMessage() : "Error while Saving  :", 3000);

			}
			
		
		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Site;
	}

	@Override
	protected InvSite loadElement(String elementObjectId) {
		editedElement = UcmdbServices.getInstance().getInvSiteService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
		invElementBinder = new Binder<InvSite>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return true;
	}
}
