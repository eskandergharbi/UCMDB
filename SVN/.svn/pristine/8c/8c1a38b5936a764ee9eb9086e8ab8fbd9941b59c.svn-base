package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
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
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class OspPathwaysEditComponent extends AbstractAceElementEditComponent<InvOspPathway>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2885747311981596868L;
	private static final String OSP_PATHWAYS_NAME = getTranslation("ucmdb.osp-pathways.name");
	private static final String INSTALL_DATE = getTranslation("ucmdb.osp-pathways.install-date");
	private static final String OPERATOR = getTranslation("ucmdb.osp-pathways.operator");
	private static final String WO = getTranslation("ucmdb.osp-pathways.wo");
	private static final String TYPE = getTranslation("ucmdb.osp-pathways.type");
	private static final String FROM_SITE = getTranslation("ucmdb.osp-pathways.from-site");
	private static final String TO_SITE = getTranslation("ucmdb.osp-pathways.to-site");
	private static final String STATUS = getTranslation("ucmdb.osp-pathways.status");
	private static final String SITE_REQUIRED = getTranslation("ucmdb.view.osp-pathway.required");
	
	private TextField nodeNameField,operatorField,workOrderField;
	private DatePicker installDateField;
	private ComboBox<OspPathwayType> ospPathwayTypeCb;
	private ComboBox<InvSite> fromSiteCb,toSiteCb;
	private TextField id;
	
	public OspPathwaysEditComponent(String elementId,GisContext gmapBuilder,Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvOspPathwayService(), elementId, PossibleNodeType.OspPathway, gmapBuilder);
		
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		{
			// handle url values
 		}
		nodeNameField = new TextField();
		nodeNameField.setWidthFull();
		installDateField = new DatePicker();
		installDateField.setWidthFull();
		operatorField = new TextField();
		operatorField.setWidthFull();
		workOrderField = new TextField();
		workOrderField.setWidthFull();
		ospPathwayTypeCb = new ComboBox<OspPathwayType>();
		ospPathwayTypeCb.setWidthFull();
		fromSiteCb = new ComboBox<InvSite>();
		fromSiteCb.setWidthFull();
		
		toSiteCb = new ComboBox<InvSite>();
		toSiteCb.setWidthFull();
		if(editedElement.getId() != null) {
			fromSiteCb.setEnabled(false);
			toSiteCb.setEnabled(false);
		}
		
		fromSiteCb.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				 return (item != null && item.getName() != null) ? item.getName() : "";
			}
		});
		
		toSiteCb.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				 return (item != null && item.getName() != null) ? item.getName() : "";
			}
		});
		ospPathwayTypeCb.setItemLabelGenerator(new ItemLabelGenerator<OspPathwayType>() {
			
			/**
			 * 
			 */
			private static final long serialVersionUID = -798493635527354518L;

			@Override
			public String apply(OspPathwayType item) {
				 return (item != null && item.getName() != null) ? item.getName() : "";
			}
		});
		
        List<NetStatus> netStatus = UcmdbServices.getInstance().getNetStatusService()
            .findByNepStatusAttributeElementType(PointElementType.OspPathway);
        
        id = new TextField("id");
        id.setVisible(false);
        invElementBinder.forField(id).bind(
            osp -> {
                if (osp.getId() != null) {
                    UcmdbServices.getInstance().getInvOspPathwayService()
                                 .loadById(osp.getId());
                }
                return osp.getId();
            },
            (osp, value) -> {
                if (!"".equals(value.trim())) {
                	osp.setId(value.trim());
                }
            }
        );
		ospPathwayTypeCb.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchOspPathwayType());
		fromSiteCb.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId()));
		toSiteCb.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId()));
		invElementBinder.forField(nodeNameField).asRequired().bind(InvOspPathway::getName, InvOspPathway::setName);
		invElementBinder.forField(installDateField).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvOspPathway::getInstallDate, InvOspPathway::setInstallDate);
		invElementBinder.forField(operatorField).bind(InvOspPathway::getOperatorName, InvOspPathway::setOperatorName);
		invElementBinder.forField(workOrderField).bind(InvOspPathway::getWorkOrder, InvOspPathway::setWorkOrder);
		invElementBinder.forField(ospPathwayTypeCb).asRequired().bind(InvOspPathway::getOspPathwayType, InvOspPathway::setOspPathwayType);
		invElementBinder.forField(fromSiteCb).asRequired().withValidator((v,c) -> {
			if(v == null || v.getId() == null) return ValidationResult.error(SITE_REQUIRED);
			return ValidationResult.ok();
		}).bind(InvOspPathway::getInvSite1, InvOspPathway::setInvSite1);
		invElementBinder.forField(toSiteCb).asRequired().withValidator((v,c) -> {
			if(v == null || v.getId() == null) return ValidationResult.error(SITE_REQUIRED);
			return ValidationResult.ok();
		}).bind(InvOspPathway::getInvSite2, InvOspPathway::setInvSite2);
		invElementBinder.forField(netStatusComponent.getNepStatusCombo()).asRequired().bind(InvOspPathway::getInvNetStatus, InvOspPathway::setInvNetStatus);
		this.elementPropertiesformLayout.addFormItem(nodeNameField, OSP_PATHWAYS_NAME);
		this.elementPropertiesformLayout.addFormItem(installDateField, INSTALL_DATE);
		this.elementPropertiesformLayout.addFormItem(operatorField, OPERATOR);
		this.elementPropertiesformLayout.addFormItem(workOrderField, WO);
		this.elementPropertiesformLayout.addFormItem(ospPathwayTypeCb, TYPE);
		this.elementPropertiesformLayout.addFormItem(fromSiteCb, FROM_SITE);
		this.elementPropertiesformLayout.addFormItem(toSiteCb, TO_SITE);
		elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
	
		addCommonFields();
		return this.elementDetailsLayout;
	}
	
	@Override
	protected void initMap() {
		if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getOspPathwayLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setStrokeColor("red");
			});
		}
	}
	
	
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.OspPathway;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		UcmdbServices.getInstance().getOspPathwayService().saveOspPathway(this.getEditedElement(), getSelectedVersionId(),false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/osp-pathway/" + this.editedElement.getName()+ "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_OSP_PATHWAY);
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvOspPathway loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvOspPathwayService().findByNameAndVersionId(elementObjectId,getSelectedVersionId());
		}
			
		else {
			this.editedElement=new InvOspPathway();
		}
		invElementBinder = new Binder<InvOspPathway>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

}
