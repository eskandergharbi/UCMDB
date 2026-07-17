package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.ActiveNeAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.AttributeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.BooleanAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DateAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DecimalAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.EnumAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.IntegerAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.TextAttribute;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.QInvAttribute;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.Notification.Position;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.renderer.ComponentRenderer;

public class InvPassiveCategoryNodeEditForm extends AbstractAceElementEditComponent<InvPassiveCategory>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3537330001295754648L;
	
	private TextField categoryNameField;
	private TextField descriptionField;
	private TextField id;
	private TextField catalogCategoryId;
	private TextField passiveElementStatusDefaultValueField;
	private InvPassiveCategory invPassiveCategory;
	private ComboBox<InvPassiveCategory> vertextypeCbx;
	private List<InvPassiveCategory> categories;
	
	private ComboBox<PassiveElementStatus> passiveElementStatusCbx;
	private List<PassiveElementStatus> passiveElementStatus;
	List<AttributeType> attributeTypes;
	private List<Role> roles = new ArrayList<Role>();
	private ComboBox<Role> rolesCbx;
	private Grid<InvAttribute> attributesGrid;
	private Checkbox mandatory;
	private List<InvAttribute> attributes;
	private ComboBox<AttributeType> typeCbx;
	
	private static final String CATEGORYNAME = getTranslation("ucmdb.view.edit.invpassive-node.name");
	private static final String DESCRIPTION= getTranslation("ucmdb.view.edit.invpassive-node.description");
	private static final String VERTEXTYPE = getTranslation("ucmdb.view.edit.invpassive-node.vertextype");
	private static final String PASSIVEELEMENTSTATUS = getTranslation("ucmdb.view.edit.invpassive-node.passive-element-status");
	private static final String NEW_ATTRIBUTE = getTranslation("ucmdb.view.edit.invpassive-category.node.attributes.new");
	private static final String ATTRIBUTENAME = getTranslation("ucmdb.view.edit.invpassive-category.node.attributeName");
	private static final String ROLE = getTranslation("ucmdb.view.edit.invpassive-category.node.role");
	private static final String MANDATORY = getTranslation("ucmdb.view.edit.invpassive-category.node.mandatory");
	private static final String TYPE = getTranslation("ucmdb.view.edit.invpassive-category.node.type");
	private static final String ADD = getTranslation("ucmdb.view.edit.invpassive-category.node.attributes.add");
	private static final String ATTRIBUTES = getTranslation("ucmdb.view.edit.invpassive-category.node.attributes");
	private int attribIndex = 1;
	
	public InvPassiveCategoryNodeEditForm(String elementObjectId) {
		super(UcmdbServices.getInstance().getInvPassiveCategoryService(),elementObjectId,PossibleNodeType.PASSIVENODE);
		roles = UcmdbServices.getInstance().getRoleService().findAnyMatching();
		if (roles == null) {
			roles = new ArrayList<>();
		}
	}
	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		invPassiveCategory = UcmdbServices.getInstance().getInvPassiveCategoryService().findPassiveCategoryByNameAndVertexCategory(editedElement.getName(), CategoryType.NODE);
		passiveElementStatus = UcmdbServices.getInstance().getPassiveElementStatusService().findAnyMatching();
		id = new TextField("id");
		id.setVisible(false);
		if (attributes != null && !attributes.isEmpty()) {
		    attribIndex = attributes.stream()
		        .mapToInt(InvAttribute::getIndex)
		        .max()
		        .orElse(0) + 1;
		}
		
		catalogCategoryId = new TextField("catalogCategory");
		catalogCategoryId.setVisible(false);
		passiveElementStatusDefaultValueField = new TextField("passiveElementStatusDefaultValue");
		passiveElementStatusDefaultValueField.setVisible(false);
	
		attributeTypes = new ArrayList<AttributeType>();
		attributeTypes.add(new ActiveNeAttribute());
        attributeTypes.add(new BooleanAttribute());
        attributeTypes.add(new DateAttribute());
        attributeTypes.add(new DecimalAttribute());
        attributeTypes.add(new EnumAttribute());
        attributeTypes.add(new IntegerAttribute());
        attributeTypes.add(new TextAttribute());
        
		categoryNameField = new TextField(CATEGORYNAME);
		categoryNameField.setWidthFull();
		descriptionField = new TextField(DESCRIPTION);
		descriptionField.setWidthFull();
		
		
		vertextypeCbx = new ComboBox<InvPassiveCategory>(VERTEXTYPE);
		vertextypeCbx.setWidthFull();
		categories = UcmdbServices.getInstance().getInvPassiveCategoryService().findCategoryByVertexCategory(CategoryType.NODE);
		vertextypeCbx.setItems(categories);
		vertextypeCbx.setItemLabelGenerator(new ItemLabelGenerator<InvPassiveCategory>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 812532108482163973L;

			@Override
			public String apply(InvPassiveCategory item) {
				return item != null && item.getCatalogName() != null ? item.getCatalogName() : "";
			}
		});
		
		passiveElementStatusCbx = new ComboBox<PassiveElementStatus>(PASSIVEELEMENTSTATUS);
		passiveElementStatusCbx.setWidthFull();
		passiveElementStatusCbx.setItems(passiveElementStatus);
		passiveElementStatusCbx.setItemLabelGenerator(new ItemLabelGenerator<PassiveElementStatus>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = -8264138166124000928L;

			@Override
			public String apply(PassiveElementStatus item) {

				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		
		attributesGrid = new Grid<>(InvAttribute.class,false);
		attributesGrid.setItems(attributes);

		attributesGrid.addColumn(
		    new ComponentRenderer<HorizontalLayout, InvAttribute>(attribute -> {
		        HorizontalLayout buttonsLayout = new HorizontalLayout();
		        buttonsLayout.setPadding(false);
		        buttonsLayout.setMargin(false);
		        buttonsLayout.setSpacing(false);
		        buttonsLayout.setWidth(null); 

		        Button editButton = new Button(new Icon(VaadinIcon.EDIT));
		        editButton.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
		        editButton.addClickListener(e -> handleAttribute(attribute));
		        editButton.getStyle()
	            .set("margin", "0")
	            .set("padding", "0");
		        
		        Button deleteButton = new Button(new Icon(VaadinIcon.TRASH));
		        deleteButton.getStyle()
	            .set("margin", "0")
	            .set("padding", "0")
	            .set("background", "none");
		        deleteButton.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_ERROR);
		        deleteButton.addClickListener(e -> {
		            if (attribute != null) {
		                Dialog confirmationDialog = new Dialog();
		            
		                VerticalLayout dialogLayout = new VerticalLayout();
		                dialogLayout.add(new Span("Are you sure you want to delete the attribute \"" + attribute.getName() + "\"?"));

		                Button confirmButton = new Button("Delete", click -> {
		                    Attribute convertedAttribute = attribute.toAttribute();
		                    if (convertedAttribute != null) {
		                        UcmdbServiceProvider.getInstance().getAttributeService().delete(convertedAttribute);
		                        attributesGrid.setItems(new ArrayList<>(
		                        		UcmdbServiceProvider.getInstance()
		                        		.getInvAttributeService().findAttributeByCategory(categoryNameField.getValue())));
		                    } 
		                    confirmationDialog.close();
		                });
		                confirmButton.addThemeVariants(ButtonVariant.LUMO_ERROR);

		                Button cancelButton = new Button("Cancel", click -> confirmationDialog.close());
		                cancelButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

		                HorizontalLayout buttons = new HorizontalLayout(cancelButton, confirmButton);
		                dialogLayout.add(buttons);

		                confirmationDialog.add(dialogLayout);
		                confirmationDialog.open();
		            } else {
		                Notification.show("Error: null attribute", 3000, Position.MIDDLE);
		            }
		        });
		        buttonsLayout.add(editButton, deleteButton);
		        return buttonsLayout;
		    })
		).setHeader("")
		.setWidth("80px")
		.setFlexGrow(0);  

		attributesGrid.addColumn(InvAttribute::getName)
		.setHeader(ATTRIBUTENAME)
		.setAutoWidth(true);
		attributesGrid.setWidthFull();
		
        rolesCbx = new ComboBox<Role>();
        
        
		attributesGrid.addColumn(new ComponentRenderer<>(attribute -> {
		    rolesCbx = new ComboBox<>();
		    rolesCbx.setItems(roles);
		    rolesCbx.setItemLabelGenerator(role -> role != null ? role.getRoleName() : "");
		    rolesCbx.setValue(attribute.getRoles()); 

		    rolesCbx.addValueChangeListener(event -> {
		        Role selectedRole = event.getValue();
		        attribute.setRoles(selectedRole); 
		    });

		    //rolesCbx.setWidthFull();
		    return rolesCbx;
		})).setHeader(ROLE).setAutoWidth(true);
		
		attributesGrid.addColumn(new ComponentRenderer<>(attribute -> {
		    mandatory = new Checkbox();
		    mandatory.setValue(Boolean.TRUE.equals(attribute.getMandatory()));
		    
		    mandatory.addValueChangeListener(event -> {
		        attribute.setMandatory(event.getValue());
		    });
		    
		    return mandatory;
		})).setHeader(MANDATORY).setAutoWidth(true);
		
        
        attributesGrid.addColumn(new ComponentRenderer<>(attribute -> {
        	 typeCbx = new ComboBox<>();
             typeCbx.setItems(attributeTypes);
             typeCbx.setItemLabelGenerator(type -> type != null ? type.getQualifiedName() : "");
             typeCbx.setValue(attribute.getAttributeType());

             typeCbx.addValueChangeListener(event -> {
                 AttributeType selectedType = event.getValue();
                 attribute.setAttributeType(selectedType);
             });

             return typeCbx;
        })).setHeader(TYPE).setAutoWidth(true);
		
        Button addAttributeButton = new Button(ADD, new Icon(VaadinIcon.PLUS));
        addAttributeButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        addAttributeButton.addClickListener(e -> handleAttribute(new InvAttribute()));

        HorizontalLayout buttonLayout = new HorizontalLayout(addAttributeButton);
        buttonLayout.setWidthFull();
        buttonLayout.setJustifyContentMode(JustifyContentMode.END);
        buttonLayout.setPadding(false);
        buttonLayout.setMargin(false);
        buttonLayout.setSpacing(false);
        buttonLayout.setWidth(null);
        invElementBinder.forField(id).bind(InvPassiveCategory::getId, (invPassiveCategory, value) -> {
			if (!"".equals(value.trim()))
				invPassiveCategory.setId(value.trim());
		});
        
        invElementBinder.forField(catalogCategoryId).bind(InvPassiveCategory::getCatalogCategory,InvPassiveCategory::setCatalogCategory);
        invElementBinder.forField(passiveElementStatusDefaultValueField).bind(InvPassiveCategory::getPassiveElementStatusDefaultValue,InvPassiveCategory::setPassiveElementStatusDefaultValue);
        getBinder().forField(categoryNameField).bind(InvPassiveCategory::getName, InvPassiveCategory::setName);
		getBinder().forField(descriptionField).bind(InvPassiveCategory::getDescription, InvPassiveCategory::setDescription);
		getBinder().forField(vertextypeCbx).bind(InvPassiveCategory::getCategory, InvPassiveCategory::setCategory);
		getBinder().forField(passiveElementStatusCbx).bind(InvPassiveCategory::getPassiveElementStatus, InvPassiveCategory::setPassiveElementStatus);
		setWidthFull();
		elementPropertiesformLayout.add(categoryNameField,descriptionField,vertextypeCbx,passiveElementStatusCbx);
		
		
		VerticalLayout grid = new VerticalLayout();
		grid.setPadding(false);
		grid.setSpacing(false);
		grid.setMargin(false);

		H4 attributeGridTitle = new H4(ATTRIBUTES);
		grid.add(attributeGridTitle,buttonLayout,attributesGrid);
		elementPropertiesformLayout.add(grid);
		elementPropertiesformLayout.setColspan(grid, 4);
 		return elementDetailsLayout;
	}

	private void handleAttribute(InvAttribute attribute) {
	    Dialog dialog = new Dialog();
	    FormLayout formLayout = new FormLayout();

	    if (attribute.getId() == null) {
	        attribute.setName(NEW_ATTRIBUTE);
	        attribute.setIndex(attribIndex++);
	    }

	    Binder<InvAttribute> binder = new Binder<>(InvAttribute.class);
	    binder.setBean(attribute);

	    TextField nameField = new TextField(ATTRIBUTENAME);
	    nameField.setValue(attribute.getName() != null ? attribute.getName() : "");
	    binder.forField(nameField)
	          .withValidator(name -> name != null && !name.trim().isEmpty(), "Attribute name cannot be empty")
	          .withValidator(name -> isAttributeNameUnique(name, attribute), "Attribute name shall be unique")
	          .bind(InvAttribute::getName, InvAttribute::setName);

	    ComboBox<Role> roleCombo = new ComboBox<>(ROLE);
	    roleCombo.setItems(roles);
	    roleCombo.setItemLabelGenerator(role -> role != null ? role.getRoleName() : "");
	    roleCombo.setValue(attribute.getRoles());

	    ComboBox<AttributeType> typeCombo = new ComboBox<>(TYPE);
	    typeCombo.setItems(attributeTypes);
	    typeCombo.setItemLabelGenerator(type -> type != null ? type.getQualifiedName() : "");
	    typeCombo.setValue(attribute.getAttributeType());

	    Checkbox mandatoryBox = new Checkbox(MANDATORY);
	    mandatoryBox.setValue(Boolean.TRUE.equals(attribute.getMandatory()));
	    mandatoryBox.addValueChangeListener(event -> attribute.setMandatory(event.getValue()));

	    Button saveButton = new Button("Save", event -> {
	    	 if (binder.validate().isOk()) {
	    	        attribute.setName(nameField.getValue());
	    	        attribute.setRoles(roleCombo.getValue());
	    	        attribute.setAttributeType(typeCombo.getValue());

	    	        addAttributeIfNotExists(attribute);

	    	        if (editedElement != null && editedElement.getId() != null) {
	    	            attributes.forEach(att -> att.setCategory(editedElement.getId()));
	    	        }

	    	        attributesGrid.setItems(attributes);

	    	        dialog.close(); 
	    	    }
	    	   
	    });

	    Button cancelButton = new Button("Cancel", event -> dialog.close());
	    cancelButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

	    HorizontalLayout buttons = new HorizontalLayout(cancelButton, saveButton);
	    formLayout.add(nameField, mandatoryBox, typeCombo, roleCombo);
	    dialog.add(formLayout, buttons);
	    dialog.open();
	}

	private boolean isAttributeNameUnique(String name, InvAttribute currentAttribute) {
	    if (name == null || name.trim().isEmpty() || attributes == null || attributes.isEmpty()) {
	        return true;
	    }

	    String trimmedName = name.trim();

	    return attributes.stream()
	        .filter(Objects::nonNull)
	        .filter(attr -> !isSameAttribute(attr, currentAttribute))
	        .map(InvAttribute::getName)
	        .filter(Objects::nonNull)
	        .noneMatch(existingName -> trimmedName.equalsIgnoreCase(existingName.trim()));
	}

	private boolean isSameAttribute(InvAttribute a, InvAttribute b) {
	    if (a == null || b == null) return false;
	    if (a == b) return true;
	    if (a.getId() != null && a.getId().equals(b.getId())) return true;
	    return false;
	}

	private void addAttributeIfNotExists(InvAttribute attribute) {
	    if (attributes == null) {
	        attributes = new ArrayList<>();
	    }

	    boolean alreadyExists = attributes.stream()
	        .filter(attr -> attr.getName() != null && attribute.getName() != null)
	        .anyMatch(attr -> attr.getName().trim().equalsIgnoreCase(attribute.getName().trim()));

	    if (!alreadyExists) {
	        attributes.add(attribute);
	    }
	}

	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.PASSIVENODE;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		List<InvPassiveCategory> categories = new ArrayList<>();
	    categories.add(this.editedElement);
	    categories.forEach(c -> c.setAttributes(attributes));
	
		UcmdbServices.getInstance().getCategoryService().saveCategories(categories,CategoryType.NODE);
	
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("settings/passive_category/node/" + this.editedElement.getName() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.SETTINGS_PASSIVE_NODE);
		
	}

	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	protected InvPassiveCategory loadElement(String elementObjectId) {
		 if (elementObjectId != null) {
		        this.editedElement = UcmdbServiceProvider.getInstance()
		            .getInvPassiveCategoryService()
		            .findPassiveCategoryByNameAndVertexCategory(elementObjectId, CategoryType.NODE);
		        
		        this.isEditView = true;
		        List<InvAttribute> loadedAttributes = UcmdbServiceProvider.getInstance()
		            .getInvAttributeService()
		            .findAnyMatching(QInvAttribute.invAttribute.category.eq(this.editedElement.getId()));

		        this.editedElement.setAttributes(loadedAttributes);
		        this.attributes = loadedAttributes;

		    } else {
		        this.editedElement = new InvPassiveCategory();
		        this.isEditView = false;
		        this.attributes = new ArrayList<>();
		    }

		    this.invElementBinder = new Binder<>();
		    this.invElementBinder.setBean(editedElement);
		    return editedElement;
	}

}
