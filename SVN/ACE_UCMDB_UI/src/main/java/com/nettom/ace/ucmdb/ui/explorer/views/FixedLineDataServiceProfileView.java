package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;

import com.hazelcast.util.function.BiConsumer;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.QFixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.service.common.FixedLineDataServiceProfileService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.FixedLineDataServiceProfileEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.crud.Crud.EditMode;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class FixedLineDataServiceProfileView extends GenericEntityCrudView<FixedLineDataServiceProfile, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final String NEW_SERVICE_PROFILE = getTranslation("ucmdb.view.service-profile.add-buttom");
	private static final String EDIT_TITLE = getTranslation("ucmdb.view.edit.service-profile.edit");
	private static final String NEW_TITLE = getTranslation("ucmdb.view.edit.service-profile.new");
	public static final String DEACTIVE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.service-profile.deactive.confirm.message");
	private static final String DISABLED_SUCCESS = getTranslation("ucmdb.view.service-profile.disabled");
	private static final String DISABLED_CONFIRM = getTranslation("ucmdb.view.service-profile.disabled-confirm");
	private static final String DISABLED_MESSAGE = getTranslation("ucmdb.view.service-profile.disabled-message");
	private static final String DISABLED_CANCEL = getTranslation("ucmdb.view.service-profile.disabled-cancel");

	public FixedLineDataServiceProfileView() {
		super(QFixedLineDataServiceProfile.fixedLineDataServiceProfile,
				UcmdbServiceProvider.getInstance().getFixedLineDataServiceProfileService());
 	}
	
	public FixedLineDataServiceProfileView(FixedLineDataServiceProfileService serviceProfileService) {
		super(QFixedLineDataServiceProfile.fixedLineDataServiceProfile, serviceProfileService);
		
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setEditItem(EDIT_TITLE);
		crudI18n.setNewItem(NEW_TITLE);
		setI18n(crudI18n);
//		addCrudEditColumn();
		
		 getGrid().addComponentColumn(item ->{
				Button editButton = new Button(new IronIcon("vaadin", "edit"), e ->{
					edit(item, EditMode.EXISTING_ITEM);
				});
				
				editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
						ButtonVariant.LUMO_LARGE);
				editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);
				
				if(!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_SERVICE_PROFILE))
					editButton.setEnabled(false);
		        else
		        	editButton.setEnabled(true);
				return editButton;
			});
		 
		Button newB = new Button(NEW_SERVICE_PROFILE);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		
		if(!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_SERVICE_PROFILE))
			addNewItemButton(newB).setEnabled(false);
        else
        	addNewItemButton(newB).setEnabled(true);
		
		
		setEditor(createServiceProfileEditor(serviceProfileService));
		exportItem(UcmdbActionConst.EXPORT_SERVICE_PROFILE);
 	}
	

	@Override
	protected void setupGrid() {
	
		super.setupGrid();
		
		addColumn(FixedLineDataServiceProfile::getProfileName, "PROFILE_ID", "Profile Id", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.profileName);
		addColumn(FixedLineDataServiceProfile::getProfileType, "TYPE", "Type", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.profileType);
		addNumberColumn(FixedLineDataServiceProfile::getDownstreamMinimumRateMb, "DOWNSTREAM_MINIMUM_RATE", "Downstream Minimum Rate(Mbps)", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.downstreamMinimumRate);
		addNumberColumn(FixedLineDataServiceProfile::getDownstreamMaximumRateMb, "DOWNSTREAM_MAXIMUM_RATE", "Downstream Maximum Rate(Mbps)", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.downstreamMaximumRate);
		addNumberColumn(FixedLineDataServiceProfile::getUpstreamMinimumRateMb, "UPSTREAM_MINIMUM_RATE", "Upstream Minimum Rate(Mbps)", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.upstreamMinimumRate);
		addNumberColumn(FixedLineDataServiceProfile::getUpstreamMaximumRateMb, "UPSTREAM_MAXIMUM_RATE", "Upstream Maximum Rate(Mbps)", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.upstreamMaximumRate);
		addColumn(FixedLineDataServiceProfile::getIsStandardMb, "IS_STANDARD", "Is Standard", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.isStandard);
		addColumn(FixedLineDataServiceProfile::getDisabledMb, "DISABLED", "Disabled", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.disabled);
		addColumn(FixedLineDataServiceProfile::getDescription, "PROFILE_NAME", "Profile Name", QFixedLineDataServiceProfile.fixedLineDataServiceProfile.description);
		addLocaleDateColumn(FixedLineDataServiceProfile::getStartDate, "startDate", "Start Date",UcmdbConstantUtils.getChoiceOfDateFormat(), QFixedLineDataServiceProfile.fixedLineDataServiceProfile.startDate);
		addLocaleDateColumn(FixedLineDataServiceProfile::getEndDate, "endDate", "End Date",UcmdbConstantUtils.getChoiceOfDateFormat(), QFixedLineDataServiceProfile.fixedLineDataServiceProfile.endDate);
		
	}
	
	public  BinderCrudEditor<FixedLineDataServiceProfile> createServiceProfileEditor(FixedLineDataServiceProfileService service) {
		FixedLineDataServiceProfileEditForm serviceProfileEditForm = new FixedLineDataServiceProfileEditForm(service);
		return  new BinderCrudEditor<FixedLineDataServiceProfile>(serviceProfileEditForm.getBinder(),serviceProfileEditForm)
		{
			private static final long serialVersionUID = 1L;

			@Override
			public FixedLineDataServiceProfile getItem() {
				return super.getItem();
			}

			@Override
			public void setItem(FixedLineDataServiceProfile item) {
				super.setItem(item);
			}

		};
	}
	
	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(item -> {
	        HorizontalLayout actionLayout = new HorizontalLayout();
	        actionLayout.setPadding(false); 
	        actionLayout.setMargin(false); 
	        actionLayout.getStyle().set("gap", "0px");

	      
	        IronIcon trashIcon = new IronIcon("vaadin", "trash");
	        Button deleteButton = new Button(trashIcon);
	        deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_SMALL);
	        deleteButton.getElement().setAttribute("title", DELETE_ITEM);
	        IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			eyeIcon.getStyle().set("color", "var(--lumo-success-text-color)");
			editButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
	        
			Boolean disabled = null;
			if (item != null && item.getDisabled() != null) {
				disabled = item.getDisabled();
			}
			
			Icon icon = createStatusIcon(disabled);
			Button deactiveButton = new Button(icon);
			Button enableButton = new Button();
			
			
			deactiveButton.getElement().setAttribute("title", getTranslation("ucmdb.view.service-profile.deactive.element"));
			deactiveButton.getStyle().set("background-color", "transparent");
			deactiveButton.getStyle().set("border", "none");
			enableButton.getStyle().set("background-color", "transparent");
			enableButton.getStyle().set("border", "none");
			deactiveButton.getStyle().set("margin","0");
			
			//deactiveButton.getStyle().set("box-shadow", "none");
			enableButton.getStyle().set("margin", "0");
			enableButton.setEnabled(false);
			
			deactiveButton.addClickListener(event -> {
				Dialog confirmDialog = disabledConfirmDialog(item, (e, id) -> deactiveFixedLineDataServiceProfile((FixedLineDataServiceProfile) e));
				confirmDialog.open();
			});
		 	
			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = createConfirmDialog(item, (e, id) -> deleteFixedLineDataServiceProfile((FixedLineDataServiceProfile) e));
				confirmDialog.open();
			});
	        
			editButton.addClickListener(e -> {
		          
	            edit(item, Crud.EditMode.EXISTING_ITEM);
	        });
			
			if (disabled != null && !disabled)
		 		actionLayout.add(editButton,deleteButton,deactiveButton);
		 	if (disabled != null && disabled)
		 		actionLayout.add(editButton,deleteButton,enableButton);
	    
	        return actionLayout;
	    });
	}
	
	private Icon createStatusIcon(Boolean disabled) {
		if (disabled == null) {
	        Icon icon = VaadinIcon.QUESTION.create();
	        icon.getElement().getThemeList().add("badge");
	        icon.getStyle().set("color", "gray");
	        return icon;
	    }
        boolean isAvailable = disabled;
        Icon icon;
        if (isAvailable) {
            icon = VaadinIcon.CLOSE_SMALL.create();
            icon.getElement().getThemeList().add("badge success");
            icon.getStyle().set("color", "red");
        } else {
            icon = VaadinIcon.CHECK.create();
            icon.getElement().getThemeList().add("badge error");
            icon.getStyle().set("color", "red");
            
        }
        icon.getStyle().set("padding", "var(--lumo-space-xs");
        return icon;
    }

	private Dialog createConfirmDialog(FixedLineDataServiceProfile fixedLineDataServiceProfile, BiConsumer<FixedLineDataServiceProfile, String> action) {
		   
	    Dialog confirmDialog = new Dialog();
	 
	    Text headline = new Text(DELETE_MESSAGE);
	  	
	  	Button confirmButton = new Button(DELETE_CONFIRM);
	    confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY,ButtonVariant.LUMO_ERROR);
	    
	    confirmDialog.add(headline);
	    
	    confirmButton.addClickListener(event -> {
	        action.accept(fixedLineDataServiceProfile, fixedLineDataServiceProfile.getId());
	        confirmDialog.close();
	    });

	    Button cancelButton = new Button(DELETE_CANCEL, event -> confirmDialog.close());
	    cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

	    HorizontalLayout buttonsLayout = new HorizontalLayout();
	    buttonsLayout.setWidthFull();

	    FlexLayout horizontalLayout = new FlexLayout();
	    horizontalLayout.setWidthFull();
	    horizontalLayout.setJustifyContentMode(JustifyContentMode.BETWEEN); 

	    horizontalLayout.add(cancelButton,confirmButton);

	    confirmDialog.add(buttonsLayout, horizontalLayout);

	    return confirmDialog;
	}
	
	private Dialog disabledConfirmDialog(FixedLineDataServiceProfile fixedLineDataServiceProfile, BiConsumer<FixedLineDataServiceProfile, String> action) {
		   
	    Dialog confirmDialog = new Dialog();
	 
	    Text headline = new Text(DISABLED_MESSAGE);
	  	
	  	Button confirmButton = new Button(DISABLED_CONFIRM);
	    confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY,ButtonVariant.LUMO_ERROR);
	    
	    confirmDialog.add(headline);
	    
	    confirmButton.addClickListener(event -> {
	        action.accept(fixedLineDataServiceProfile, fixedLineDataServiceProfile.getId());
	        confirmDialog.close();
	    });

	    Button cancelButton = new Button(DISABLED_CANCEL, event -> confirmDialog.close());
	    cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

	    HorizontalLayout buttonsLayout = new HorizontalLayout();
	    buttonsLayout.setWidthFull();

	    FlexLayout horizontalLayout = new FlexLayout();
	    horizontalLayout.setWidthFull();
	    horizontalLayout.setJustifyContentMode(JustifyContentMode.BETWEEN); 

	    horizontalLayout.add(cancelButton,confirmButton);

	    confirmDialog.add(buttonsLayout, horizontalLayout);

	    return confirmDialog;
	}
	
	private void deleteFixedLineDataServiceProfile(FixedLineDataServiceProfile fixedLineDataServiceProfile) {
		
		try {
			UcmdbServices.getInstance().getFixedLineDataServiceProfileService().deleteFixedLineDataServiceProfile(FixedLineDataServiceProfile.getIdsSet(Arrays.asList(fixedLineDataServiceProfile)));
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting FixedLineDataServiceProfile", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}

	}
	
	private void deactiveFixedLineDataServiceProfile(FixedLineDataServiceProfile fixedLineDataServiceProfile) {
		
		try {
			UcmdbServices.getInstance().getFixedLineDataServiceProfileService().deactiveFixedLineDataServiceProfile(fixedLineDataServiceProfile);
			NotificationManager.autoCloseableSuccessNotification(DISABLED_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while disabling FixedLineDataServiceProfile", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}

	}
	@Override
	protected void onSaveSuccess(FixedLineDataServiceProfile entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}

}
