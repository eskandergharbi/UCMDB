package com.nettom.ace.ucmdb.ui.views;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
public class PassiveNodeEditComponent extends AbstractAceElementEditComponent<InvPassiveElement> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final String CATEGORY = getTranslation("ucmdb.passive.element.form.category");
	private static String NODE_OBJECT_ID = "Object ID";
	private static String SITE_NAME = "Site";
	private static String PASSIVE_CATALOG = "Passive Catalog";
	private static String CATALOG_MANUFACTURER = "Catalog Manufacturer";
	private TextField nodeName;
	private ComboBox<InvSite> siteName;
	private ComboBox<InvPassiveElement> passiveCatalog;
	private TextField catalogManufacturer;
	private ComboBox<InvPassiveCategory> categoryField;
	private TextField categoryEditField;
	private ComboBox<PassiveElementStatus> passiveStatusComboBox;
	private TextField id;
	private List<InvPassiveElement> passiveCatalogItems=new ArrayList<InvPassiveElement>();
	public PassiveNodeEditComponent(String elementId,
			GisContext gmapBuilder,Map<String, List<String>> parameters) {
		super(UcmdbServices.getInstance().getInvPassiveElementService(), elementId, PossibleNodeType.PASSIVENODE, gmapBuilder,parameters);
	 
	}

	@Override
	protected void saveAction() throws UcmdbException {
		try {
			UcmdbServices.getInstance().getPassiveElementService().savePassiveElement(editedElement, getSelectedVersionId());
			this.forcePageLeaving=true ;

//			UcmdbUIUtils.navigate("inv/passivenode/" + editedElement.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(editedElement.getName(), AppRouteConstant.INV_PASSIVE_NODE);
		} catch (Exception e) {
			getLogger().error("Error while Saving Element :", e);
			NotificationManager.autoCloseableErrorNotification(
					e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);

		}

	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.PASSIVENODE;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		nodeName = new TextField();
		nodeName.setWidthFull();
		siteName = new ComboBox<InvSite>();
		siteName.setWidthFull();
		passiveCatalog = new ComboBox<InvPassiveElement>();
		passiveCatalog.setWidthFull();
		
		if(this.editedElement.getId()!=null) {
			 passiveCatalogItems=UcmdbServices.getInstance().getInvPassiveElementService()
					.findAnyMatching(
							QInvPassiveElement.invPassiveElement.dtype.eq("PassiveCatalog")

							/*.and(QInvPassiveElement.invPassiveElement.versionId.eq(getSelectedVersionId()))*/
							.and(QInvPassiveElement.invPassiveElement.categoryId.equalsIgnoreCase(editedElement.getCategoryId())));
			passiveCatalog.setItems(passiveCatalogItems
					);

		}
		passiveCatalog.setItemLabelGenerator(new ItemLabelGenerator<InvPassiveElement>() {

			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvPassiveElement item) {
				if(item!=null)
					return item.getName();
				return "";
			}
		});
		catalogManufacturer = new TextField();
		catalogManufacturer.setWidthFull();
		catalogManufacturer.setReadOnly(true);
		 id = new TextField("id");
			id.setVisible(false);
			elementPropertiesformLayout.add(id);
			
		if(editedElement.getId()==null) {
			categoryField = new ComboBox<InvPassiveCategory>();
			categoryField.setWidthFull();
			categoryField.setItemLabelGenerator(new ItemLabelGenerator<InvPassiveCategory>() {

				/**
				 *
				 */
				private static final long serialVersionUID = 1L;

				@Override
				public String apply(InvPassiveCategory item) {
					if(item!=null)
						return item.getName();

					return "";
				}
			});
			passiveCatalog.getElement().addEventListener("click", e -> {
			    
			    		if (passiveCatalogItems==null || passiveCatalogItems.isEmpty()) {
			    	        passiveCatalog.setInvalid(true);                  
			    	        passiveCatalog.setErrorMessage(UcmdbI18nManager.getText("ucmdb.passiveCatalog.error.msg"));  
			    	       
			    	    }else {
			    	    	 passiveCatalog.setInvalid(false);                
				    	        passiveCatalog.setErrorMessage("");               
			    	    }
			});

			 invElementBinder.forField(id).bind(InvPassiveElement::getId, (element, value) -> {
				if (!"".equals(value.trim()))
					element.setId(value.trim());

			});

			categoryField.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchPassiveCategory());
			categoryField.addValueChangeListener(listener->{
				 passiveCatalog.setInvalid(false);                 
	    	        passiveCatalog.setErrorMessage(""); 
				passiveCatalog.clear();
				passiveCatalog.setItems(Collections.emptyList());
				
				if(listener.getValue()!=null ) {
					 passiveCatalogItems = UcmdbServices.getInstance().getInvPassiveElementService()
							.findAnyMatching(
									QInvPassiveElement.invPassiveElement.dtype.eq("PassiveCatalog")

									/*.and(QInvPassiveElement.invPassiveElement.versionId.eq(getSelectedVersionId()))*/
									.and(QInvPassiveElement.invPassiveElement.categoryId.equalsIgnoreCase(listener.getValue().getId())));
					passiveCatalog.setItems(passiveCatalogItems
							);


				}
			});
			if (editedElement.getId() == null) {
			    List<String> siteIdParams = queryParameters.get(AppConst.SITEID);
			    if (siteIdParams != null && !siteIdParams.isEmpty()) {
			        String siteObjectId = siteIdParams.get(0).trim();
			        
			        if (!siteObjectId.isEmpty()) {
			            InvSite selectedSite = UcmdbServices.getInstance()
			                    .getInvSiteService()
			                    .findByObjectIdAndVersionId(siteObjectId, getSelectedVersionId());
			            
			            if (selectedSite != null) { 
			                editedElement.setInvSite(selectedSite);
			                siteName.setReadOnly(true);
			            }
			        }
			    }
			}
		}else {
			categoryEditField = new TextField();
			categoryEditField.setReadOnly(true);
			categoryEditField.setWidthFull();
			categoryEditField.setValue(editedElement.getCategoryName());
		}
		siteName.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
	 
		siteName.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId()));
		 siteName.addValueChangeListener(listener -> {
			initMap();
		});
		passiveStatusComboBox = new ComboBox<PassiveElementStatus>();
		passiveStatusComboBox.setWidthFull();
		passiveStatusComboBox.setItemLabelGenerator(new ItemLabelGenerator<PassiveElementStatus>() {

			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(PassiveElementStatus item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		passiveStatusComboBox.setItems(UcmdbServices.getInstance().getPassiveElementStatusService().findAll());
		invElementBinder.forField(nodeName).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServices.getInstance().getPassiveElementService().validateName( id.getValue(),value, getSelectedVersionId());
				return ValidationResult.ok();
			} catch (UcmdbException ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvPassiveElement::getName, InvPassiveElement::setName);
		invElementBinder.forField(siteName).asRequired().bind(InvPassiveElement::getInvSite, InvPassiveElement::setInvSite);
		if(editedElement.getId()==null)
			invElementBinder.forField(categoryField).asRequired().bind(InvPassiveElement::getInvVertexType, InvPassiveElement::setInvVertexType);
		invElementBinder.forField(passiveCatalog).asRequired().bind(InvPassiveElement::getVertexParentNode, InvPassiveElement::setVertexParentNode);

		invElementBinder.forField(passiveStatusComboBox).bind(InvPassiveElement::getInvNetStatus,
				InvPassiveElement::setInvNetStatus);

		this.elementPropertiesformLayout.addFormItem(nodeName, NODE_OBJECT_ID);
		this.elementPropertiesformLayout.addFormItem(siteName, SITE_NAME);
		this.elementPropertiesformLayout.addFormItem(passiveCatalog, PASSIVE_CATALOG);
		this.elementPropertiesformLayout.addFormItem(catalogManufacturer, CATALOG_MANUFACTURER);
		if(editedElement.getId()==null)
			this.elementPropertiesformLayout.addFormItem(categoryField, CATEGORY);
		else
			this.elementPropertiesformLayout.addFormItem(categoryEditField,CATEGORY );
		this.elementPropertiesformLayout.addFormItem(passiveStatusComboBox, UcmdbConstant.STATUS);
		elementDetailsLayout.add(new VerticalLayout(elementPropertiesformLayout));

		return this.elementDetailsLayout;
	}

	@Override
	protected InvPassiveElement loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvPassiveElementService().findByNameAndVersionId(elementObjectId,getSelectedVersionId());
		else {
			this.editedElement=new InvPassiveElement();
		}
		invElementBinder = new Binder<InvPassiveElement>();
		invElementBinder.setBean(editedElement);
		return editedElement;


	}

	@Override
	public boolean includeMap() {
		return true;
	}

}
