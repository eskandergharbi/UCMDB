package com.nettom.ace.ucmdb.ui.form;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.common.YesNoOption;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile.DataProfilType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.service.common.FixedLineDataServiceProfileService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;

public class FixedLineDataServiceProfileEditForm extends CommonEditForm<FixedLineDataServiceProfile> {

    private static final long serialVersionUID = 1L;

    private static final String PROFILE_ID = getTranslation("ucmdb.view.edit.service.profile.profileid");
    private static final String PROFILE_NAME = getTranslation("ucmdb.view.edit.service.profile.profile-name");
    private static final String TYPE = getTranslation("ucmdb.view.edit.service.profile.type");
    private static final String DOWNSTREAM_MINIMUM_RATE = getTranslation("ucmdb.view.edit.service.profile.downstream-minimum-rate");
    private static final String DOWNSTREAM_MAXIMUM_RATE = getTranslation("ucmdb.view.edit.service.profile.downstream-maximum-rate");
    private static final String UPSTREAM_MINIMUM_RATE = getTranslation("ucmdb.view.edit.service.profile.upstream-minimum-rate");
    private static final String UPSTREAM_MAXIMUM_RATE = getTranslation("ucmdb.view.edit.service.profile.upstream-maximum-rate");
    private static final String STANDARD_PROFILE = getTranslation("ucmdb.view.edit.service.profile.standard-profile");
    private static final String NET_STATUS = getTranslation("ucmdb.view.edit.service.profile.net-status");
    private static final String CIR = getTranslation("ucmdb.view.edit.service.profile.cir");
    private static final String CBS = getTranslation("ucmdb.view.edit.service.profile.cbs");
    private static final String PIR = getTranslation("ucmdb.view.edit.service.profile.pir");
    private static final String PBS = getTranslation("ucmdb.view.edit.service.profile.pbs");
    private static final String UNLIMITED = getTranslation("ucmdb.view.edit.service.profile.unlimited");
	private static final String MIN_DOWNSTREAM = getTranslation("ucmdb.view.edit.service.profile.min-downstream");
	private static final String MAX_DOWNSTREAM = getTranslation("ucmdb.view.edit.service.profile.max-downstream");
	private static final String MIN_UPSTREAM = getTranslation("ucmdb.view.edit.service.profile.min-upstream");
	private static final String MAX_UPSTREAM = getTranslation("ucmdb.view.edit.service.profile.max-upstream");
	private static final String CIR_REQUIRED = getTranslation("ucmdb.view.edit.service.profile.cir-required");
	private static final String CBS_REQUIRED = getTranslation("ucmdb.view.edit.service.profile.cbs-required");
	private static final String PIR_REQUIRED = getTranslation("ucmdb.view.edit.service.profile.pir-required");
	private static final String PBS_REQUIRED = getTranslation("ucmdb.view.edit.service.profile.pbs-required");

   
    private TextField id;
    private TextField profileIdTxt;
    private TextField profileNameTxt;
    private ComboBox<DataProfilType> profileTypeCbx;
    private ComboBox<YesNoOption> standardProfileCbx;
    private ComboBox<NetStatus> statusCbx;


    private NumberField downstreamMinimumRateField;
    private NumberField downstreamMaximumRateField;
    private NumberField upstreamMinimumRateField;
    private NumberField upstreamMaximumRateField;

   
    
    private Checkbox chkCir;
    private Checkbox chkCbs;
    private Checkbox chkPir;
    private Checkbox chkPbs;

    public FixedLineDataServiceProfileEditForm(FixedLineDataServiceProfileService service) {

        layoutTitle = new HorizontalLayout();
        layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
        layoutTitle.setSpacing(true);
        layoutTitle.setPadding(true);
        layoutTitle.setWidthFull();

        
        id = new TextField("id");
        id.setVisible(false);
        binder.forField(id).bind(
            serviceProfile -> {
                if (serviceProfile.getId() != null) {
                    UcmdbServices.getInstance().getFixedLineDataServiceProfileService()
                                 .loadById(serviceProfile.getId());
                }
                return serviceProfile.getId();
            },
            (serviceProfile, value) -> {
                if (!"".equals(value.trim())) {
                    serviceProfile.setId(value.trim());
                }
            }
        );

        
        profileIdTxt = new TextField(PROFILE_ID);
        profileIdTxt.setEnabled(false); 
        profileIdTxt.setWidthFull();

        profileNameTxt = new TextField(PROFILE_NAME);
        profileNameTxt.setWidthFull();

        
        profileTypeCbx = new ComboBox<>(TYPE);
        profileTypeCbx.setItems(DataProfilType.values());
        profileTypeCbx.setWidthFull();

       
        downstreamMinimumRateField = new NumberField();
        downstreamMinimumRateField.setWidthFull();
        downstreamMaximumRateField = new NumberField();
        downstreamMaximumRateField.setWidthFull();
        upstreamMinimumRateField = new NumberField();
        upstreamMinimumRateField.setWidthFull();
        upstreamMaximumRateField = new NumberField();
        upstreamMaximumRateField.setWidthFull();

        
       
        chkCir = new Checkbox(UNLIMITED);
        chkCbs = new Checkbox(UNLIMITED);
        chkPir = new Checkbox(UNLIMITED);
        chkPbs = new Checkbox(UNLIMITED);

        
        HorizontalLayout cirLayout = new HorizontalLayout(downstreamMinimumRateField, chkCir);
        cirLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

        HorizontalLayout cbsLayout = new HorizontalLayout(downstreamMaximumRateField, chkCbs);
        cbsLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

        HorizontalLayout pirLayout = new HorizontalLayout(upstreamMinimumRateField, chkPir);
        pirLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

        HorizontalLayout pbsLayout = new HorizontalLayout(upstreamMaximumRateField, chkPbs);
        pbsLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

        
        chkCir.addValueChangeListener(event -> {
            boolean checked = event.getValue();
            downstreamMinimumRateField.setEnabled(!checked);
            if (checked) {
            	downstreamMinimumRateField.setValue(null);
            }
        });
        chkCbs.addValueChangeListener(event -> {
            boolean checked = event.getValue();
            downstreamMaximumRateField.setEnabled(!checked);
            if (checked) {
            	downstreamMaximumRateField.setValue(null);
            }
        });
        chkPir.addValueChangeListener(event -> {
            boolean checked = event.getValue();
            upstreamMinimumRateField.setEnabled(!checked);
            if (checked) {
            	upstreamMinimumRateField.setValue(null);
            }
        });
        chkPbs.addValueChangeListener(event -> {
            boolean checked = event.getValue();
            upstreamMaximumRateField.setEnabled(!checked);
            if (checked) {
            	upstreamMaximumRateField.setValue(null);
            }
        });

        layoutTitle.add(profileTypeCbx);
        add(
            layoutTitle,
            id,
            profileIdTxt, profileNameTxt, profileTypeCbx,cirLayout, cbsLayout, pirLayout, pbsLayout
        );

       
        standardProfileCbx = new ComboBox<>(STANDARD_PROFILE);
        standardProfileCbx.setItems(YesNoOption.values());
        add(standardProfileCbx);

        statusCbx = new ComboBox<>(NET_STATUS);
        statusCbx.setWidthFull();
        List<NetStatus> netStatus = UcmdbServices.getInstance().getNetStatusService()
            .findByNepStatusAttributeElementType(PointElementType.FIXED_LINE_SERVICE_PROFILE);
        statusCbx.setItems(netStatus);
        statusCbx.setItemLabelGenerator(new ItemLabelGenerator<NetStatus>() {
            private static final long serialVersionUID = 1L;
            @Override
            public String apply(NetStatus item) {
                return (item != null && item.getName() != null) ? item.getName() : "";
            }
        });
        add(statusCbx);

        
        binder.forField(statusCbx)
              .bind(FixedLineDataServiceProfile::getInvNetStatus,
                    FixedLineDataServiceProfile::setInvNetStatus);

        binder.forField(profileIdTxt)
        .withValidator((value, context) -> {
            try {
                UcmdbServices.getInstance().getFixedLineDataServiceProfileService()
                             ._validateFixedLineDataServiceProfileUniqueness(id.getValue(),id.getValue(),id.getValue());
            } catch (Exception ex) {
                return ValidationResult.error(ex.getMessage());
            }
            return ValidationResult.ok();
        	})
              .bind(FixedLineDataServiceProfile::getProfileName,
                    FixedLineDataServiceProfile::setProfileName);

        binder.forField(profileNameTxt)
              .bind(FixedLineDataServiceProfile::getDescription,
                    FixedLineDataServiceProfile::setDescription);

        binder.forField(profileTypeCbx)
              .asRequired()
              .bind(FixedLineDataServiceProfile::getProfileType,
                    FixedLineDataServiceProfile::setProfileType);

        binder.forField(standardProfileCbx)
              .asRequired()
              .withConverter(
                  yesNoOption -> (yesNoOption != null) ? yesNoOption.toBooleanValue() : null,
                  boolVal -> YesNoOption.fromBooleanValue(boolVal)
              )
              .bind(FixedLineDataServiceProfile::getIsStandard,
                    FixedLineDataServiceProfile::setIsStandard);

       
        binder.forField(downstreamMinimumRateField).asRequired((value, context) -> {
        	if ((Boolean.TRUE.equals(chkCir.getValue()) && profileTypeCbx.getValue() == DataProfilType.GPON) || value!=null) {
                return ValidationResult.ok();
            } else {
                return ValidationResult.error(CIR_REQUIRED);
            }
        	})
              .withValidator((value, context) -> {
                  try {
                	  
                	  
                      UcmdbServices.getInstance().getFixedLineDataServiceProfileService()
                                   .compareDownStreamRate(
                                       downstreamMinimumRateField.getValue(),
                                       downstreamMaximumRateField.getValue()
                                   );
                  } catch (Exception ex) {
                      return ValidationResult.error(ex.getMessage());
                  }
                  return ValidationResult.ok();
              })
              .withConverter(
            		  modelValue -> (modelValue != null) ? modelValue.floatValue()*1024: null,
                      uiValue -> (uiValue != null) ? uiValue / 1024D : null
              )
              .bind(FixedLineDataServiceProfile::getDownstreamMinimumRate,
                    FixedLineDataServiceProfile::setDownstreamMinimumRate);

        binder.forField(downstreamMaximumRateField).asRequired((value, context) -> {
        	if ((Boolean.TRUE.equals(chkCbs.getValue()) && profileTypeCbx.getValue() == DataProfilType.GPON)|| value!=null) {
                return ValidationResult.ok();
            } else {
                return ValidationResult.error(CBS_REQUIRED);
            }
       
        	})
              .withConverter(
            		  modelValue -> (modelValue != null) ? modelValue.floatValue()*1024 : null,
                      uiValue -> (uiValue != null) ? uiValue / 1024D : null
              )
              .bind(FixedLineDataServiceProfile::getDownstreamMaximumRate,
                    FixedLineDataServiceProfile::setDownstreamMaximumRate);

        binder.forField(upstreamMinimumRateField)
        .asRequired((value, context) -> {
        	if ((Boolean.TRUE.equals(chkPir.getValue()) && profileTypeCbx.getValue() == DataProfilType.GPON)|| value!=null) {
                return ValidationResult.ok();
            } else {
                return ValidationResult.error(PIR_REQUIRED);
            }
        	})
        .withValidator((value, context) -> {
            try {
                UcmdbServices.getInstance().getFixedLineDataServiceProfileService()
                             .compareUpStreamRate(
                                 upstreamMinimumRateField.getValue(),
                                 upstreamMaximumRateField.getValue()
                             );
            } catch (Exception ex) {
                return ValidationResult.error(ex.getMessage());
            }
            return ValidationResult.ok();
        })
        .withConverter(
            modelValue -> (modelValue != null) ? modelValue.floatValue() * 1024 : null,
            uiValue -> (uiValue != null) ? uiValue / 1024D : null
        )
        .bind(FixedLineDataServiceProfile::getUpstreamMinimumRate,
              FixedLineDataServiceProfile::setUpstreamMinimumRate);

        binder.forField(upstreamMaximumRateField).asRequired((value, context) -> {
        	if ((Boolean.TRUE.equals(chkPbs.getValue()) && profileTypeCbx.getValue() == DataProfilType.GPON)|| value!=null) {
                return ValidationResult.ok();
            } else {
                return ValidationResult.error(PBS_REQUIRED);
            }
        	})
              .withConverter(
            		  modelValue -> (modelValue != null) ? modelValue.floatValue()*1024 : null,
                      uiValue -> (uiValue != null) ? uiValue / 1024D : null
              )
              .bind(FixedLineDataServiceProfile::getUpstreamMaximumRate,
                    FixedLineDataServiceProfile::setUpstreamMaximumRate);

        
        binder.forField(chkCir)
              .bind(FixedLineDataServiceProfile::getCirUnlimited,
                    FixedLineDataServiceProfile::setCirUnlimited);

        binder.forField(chkCbs)
              .bind(FixedLineDataServiceProfile::getCbsUnlimited,
                    FixedLineDataServiceProfile::setCbsUnlimited);

        binder.forField(chkPir)
              .bind(FixedLineDataServiceProfile::getPirUnlimited,
                    FixedLineDataServiceProfile::setPirUnlimited);

        binder.forField(chkPbs)
              .bind(FixedLineDataServiceProfile::getPbsUnlimited,
                    FixedLineDataServiceProfile::setPbsUnlimited);
        
        
		
       
        profileTypeCbx.addValueChangeListener(event -> {
            DataProfilType oldValue = event.getOldValue();
            DataProfilType newValue = event.getValue();
            boolean newIsGpon = (newValue == DataProfilType.GPON);
            boolean oldWasGpon = (oldValue == DataProfilType.GPON);

       
            if (!oldWasGpon && newIsGpon) {
              
                downstreamMinimumRateField.setValue(null);
                downstreamMaximumRateField.setValue(null);
                upstreamMaximumRateField.setValue(null);
                upstreamMinimumRateField.setValue(null);
                chkCir.setValue(false);
                chkCbs.setValue(false);
                chkPir.setValue(false);
                chkPbs.setValue(false);
            }else  if (oldWasGpon && !newIsGpon) {
              
                downstreamMinimumRateField.setValue(null);
                downstreamMaximumRateField.setValue(null);
                upstreamMaximumRateField.setValue(null);
                upstreamMinimumRateField.setValue(null);
                chkCir.setValue(false);
                chkCbs.setValue(false);
                chkPir.setValue(false);
                chkPbs.setValue(false);
            }

           
            setGponVisibility(newIsGpon);
        });

      
        setGponVisibility(profileTypeCbx.getValue() == DataProfilType.GPON);
    }

    
   
    private void setGponVisibility(boolean isGpon) {
        
    	if(isGpon) {
    		downstreamMinimumRateField.setLabel(CIR);
    		downstreamMaximumRateField.setLabel(CBS);
    		upstreamMinimumRateField.setLabel(PIR);
    		upstreamMaximumRateField.setLabel(PBS);
            chkCir.setVisible(true);
            chkCbs.setVisible(true);
            chkPir.setVisible(true);
            chkPbs.setVisible(true);
    	}else {
    		downstreamMinimumRateField.setLabel(DOWNSTREAM_MINIMUM_RATE);
    		downstreamMaximumRateField.setLabel(DOWNSTREAM_MAXIMUM_RATE);
    		upstreamMinimumRateField.setLabel(UPSTREAM_MINIMUM_RATE);
    		upstreamMaximumRateField.setLabel(UPSTREAM_MAXIMUM_RATE);
    		chkCir.setVisible(false);
            chkCbs.setVisible(false);
            chkPir.setVisible(false);
            chkPbs.setVisible(false);
    	}
        

    }
}
