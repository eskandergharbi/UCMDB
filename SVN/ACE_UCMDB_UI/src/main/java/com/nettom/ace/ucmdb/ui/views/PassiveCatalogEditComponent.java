package com.nettom.ace.ucmdb.ui.views;

import java.util.Arrays;
import java.util.List;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvManufacturer;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveElementService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class PassiveCatalogEditComponent extends AbstractAceElementEditComponent<InvPassiveElement> {

	private static final long serialVersionUID = 1L;

	private static String NODE_NAME = "Name";
	private static String CATALOG_MANUFACTURER = "Catalog Manufacturer";
	private static final String CATEGORY = getTranslation("ucmdb.passive.element.form.category");

	private TextField nodeName;
	private ComboBox<InvManufacturer> catalogManufacturer;
	private ComboBox<InvPassiveCategory> categoryField;

	public PassiveCatalogEditComponent(InvPassiveElementService entityService, String elementId,
			PossibleNodeType nodeType, GisContext gmapBuilder) {
		super(entityService, elementId, PossibleNodeType.PassiveCatalog, gmapBuilder);
	}

	@Override
	protected void saveAction() throws UcmdbException {
		try {
			UcmdbServices.getInstance().getInvPassiveElementService().savePassiveCatalog(editedElement,
					getSelectedVersionId());
			this.forcePageLeaving = true;

//			UcmdbUIUtils.navigate("inv/passivecatalog/" + editedElement.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(editedElement.getName(), AppRouteConstant.INV_PASSIVE_CATALOG);
		} catch (Exception e) {
			getLogger().error("Error while Saving Element :", e);
			NotificationManager.autoCloseableErrorNotification(
					e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);

		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.PassiveCatalog;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		elementDetailsLayout = new VerticalLayout();
		elementPropertiesformLayout = new FormLayout();
		elementPropertiesformLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		elementDetailsLayout.addClassName("border-resize");
		nodeName = new TextField();
		nodeName.setWidthFull();
		catalogManufacturer = new ComboBox<InvManufacturer>();
		catalogManufacturer.setWidthFull();
		catalogManufacturer.setItems(UcmdbServices.getInstance().getManufacturerService().findAll());
		catalogManufacturer.setItemLabelGenerator(new ItemLabelGenerator<InvManufacturer>() {

			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvManufacturer item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});

		categoryField = new ComboBox<InvPassiveCategory>();
		
		if (editedElement.getId() != null)
			categoryField.setReadOnly(true);
		else
			categoryField.setReadOnly(false);
		
		categoryField.setWidthFull();
		categoryField.setItems(UcmdbServices.getInstance().getInvPassiveCategoryService().findAll());

		categoryField.setItemLabelGenerator(new ItemLabelGenerator<InvPassiveCategory>() {

			@Override
			public String apply(InvPassiveCategory item) {
				if (item != null)
					return item.getName();
				return "";
			}
		});

		invElementBinder.forField(nodeName).bind(InvPassiveElement::getName, InvPassiveElement::setName);
		invElementBinder.forField(categoryField).bind(InvPassiveElement::getInvVertexType,
				InvPassiveElement::setInvVertexType);
		invElementBinder.forField(catalogManufacturer).bind(InvPassiveElement::getInvManufacturer,
				InvPassiveElement::setInvManufacturer);

		this.elementPropertiesformLayout.addFormItem(nodeName, NODE_NAME);
		this.elementPropertiesformLayout.addFormItem(catalogManufacturer, CATALOG_MANUFACTURER);
		this.elementPropertiesformLayout.addFormItem(categoryField, CATEGORY);

		elementDetailsLayout.add(new VerticalLayout(elementPropertiesformLayout));

		return this.elementDetailsLayout;
	}

	@Override
	protected List<LatLng> getLocations() {

		return Arrays.asList();
	}

	@Override
	protected InvPassiveElement loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvPassiveElementService().findById(elementObjectId);
		else
			editedElement = new InvPassiveElement();
		invElementBinder = new Binder<InvPassiveElement>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

}
