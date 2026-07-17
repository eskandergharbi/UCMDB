package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.graphicalportmapping.EquipmentTypes;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class MiscTrafficEditComponent extends AbstractAceElementEditComponent<InvMiscTraffic> {

	private static final long serialVersionUID = 1906000499151760212L;

	private TextField nodeNameField;
	private TextField nodeObjectIdField;
	private ComboBox<InvSite> siteObjectdField;
	private DatePicker insertDate;
	private DatePicker updateDate;
	private TextField insertedBy;
	private TextField updatedBy;
	private ComboBox<String> modelField;
	private String[] list;

	public MiscTrafficEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvMiscTrafficService(), elementId, PossibleNodeType.MiscTraffic,
				mapBuilder, InvMiscTraffic.class, queryParameters);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Misc_Traffic;
	}

	@Override
	protected Component getElementPropertiesLayout() {

		super.getElementPropertiesLayout();
		nodeNameField = new TextField(UcmdbConstant.NAME);
		nodeNameField.setWidthFull();
		nodeObjectIdField = new TextField(UcmdbConstant.OBJECT_ID);
		nodeObjectIdField.setWidthFull();

		siteObjectdField = new ComboBox<InvSite>(UcmdbConstant.SITE_OBJECT_ID);
		siteObjectdField.setItemLabelGenerator(new ItemLabelGenerator<InvSite>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvSite item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		siteObjectdField.setWidthFull();
		siteObjectdField.setDataProvider(
				UcmdbServices.getInstance().getUcmdbDataProvider().fetchInvSite(getSelectedVersionId()));
		siteObjectdField.setValue(editedElement.getInvSite());
		siteObjectdField.addValueChangeListener(listener -> {
			initMap();
		});
		
		if (queryParameters != null && queryParameters.containsKey(AppConst.SITEID)
				&& queryParameters.get(AppConst.SITEID) != null) {
			String siteObjectId = queryParameters.get(AppConst.SITEID).get(0);
			if (siteObjectId != null) {
				InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService()
						.findByObjectIdAndVersionId(siteObjectId, getSelectedVersionId());
				siteObjectdField.setValue(site);
				editedElement.setInvSite(site);
				siteObjectdField.setEnabled(false);
			}
		}

		modelField = new ComboBox<String>(UcmdbConstant.NE_MODEL);
		modelField.setWidthFull();
		list = new String[] { "none", EquipmentTypes.NEP_Misc_10.toString(), EquipmentTypes.NEP_Misc_20.toString(),
				EquipmentTypes.NEP_Misc_40.toString() };

		modelField.setItems(list);
		elementPropertiesformLayout.add(nodeObjectIdField, nodeNameField, siteObjectdField, modelField);
		addCommonFields();
		insertDate = new DatePicker(UcmdbConstant.INSERT_DATE);
		insertDate.setWidthFull();
		insertDate.setReadOnly(true);

		updateDate = new DatePicker(UcmdbConstant.UPDATE_DATE);
		updateDate.setWidthFull();
		updateDate.setReadOnly(true);

		insertedBy = new TextField(UcmdbConstant.INSERTED_BY);
		insertedBy.setWidthFull();
		insertedBy.setReadOnly(true);
		updatedBy = new TextField(UcmdbConstant.UPDATED_BY);
		updatedBy.setWidthFull();
		updatedBy.setReadOnly(true);

		invElementBinder.forField(nodeNameField).asRequired("Name is required").withValidator((v, c) -> {
			if (v == null || v.isEmpty())
				return ValidationResult.error("Name is required");
			else {
				/*
				 * E e=getEntityService().findByNameAndVersionId(v, getSelectedVersionId()) ;
				 * if(!e.getId().equals(this.editedElement.getId())) return
				 * ValidationResult.error("Name already exist");
				 */
			}
			return ValidationResult.ok();
		}).bind(InvNode::getName, InvNode::setName);
		invElementBinder.forField(nodeObjectIdField).asRequired("Object Id is required").withValidator((v, c) -> {
			if (v == null || v.isEmpty())
				return ValidationResult.error("Object is required");
			else {
				/*
				 * E e=getEntityService().findByObjectIdAndVersionId(v, getSelectedVersionId())
				 * ; if(!e.getId().equals(this.editedElement.getId())) return
				 * ValidationResult.error("ObjectId already exist");
				 */
			}
			return ValidationResult.ok();
		}).bind(InvNode::getObjectId, InvNode::setObjectId);
		invElementBinder.forField(siteObjectdField).asRequired().withValidator((v, c) -> {
			if (v == null || v.getId() == null)
				return ValidationResult.error("Site is required");
			return ValidationResult.ok();
		}).bind(InvNode::getInvSite, InvNode::setInvSite);

		invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvNode::getInvNetStatus,
				InvNode::setInvNetStatus);
		invElementBinder.forField(insertDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvNode::getInsertdate, InvNode::setInsertdate);
		invElementBinder.forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvNode::getChangedate, InvNode::setChangedate);
		invElementBinder.forField(netStatusComponent.getProvisionnedDate())
				.withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvNode::getProvisionedDate, InvNode::setProvisionedDate);
		invElementBinder.forField(insertedBy).bind(InvNode::getInsertBy, InvNode::setInsertBy);
		invElementBinder.forField(updatedBy).bind(InvNode::getChangedby, InvNode::setChangedby);

		/*
		 * invElementBinder.forField(modelField).asRequired("Ne Type is required").
		 * withValidator((v, c) -> { if (v == null || v.isEmpty()) return
		 * ValidationResult.error("Ne Type is required");
		 * 
		 * return ValidationResult.ok(); }).bind(InvMiscTraffic::getModel,
		 * InvMiscTraffic::setModel);
		 */
		invElementBinder.forField(modelField).withNullRepresentation(list[0]).bind(InvMiscTraffic::getModel,
				InvMiscTraffic::setModel);

		netStatusComponent.getFollowedAttLayout().add(insertedBy, updatedBy, insertDate, updateDate);
		elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
		return elementDetailsLayout;

	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMiscTrafficService().saveMiscTraffic((InvMiscTraffic) this.getInvNode(),
				getSelectedVersionId(), false);
		this.forcePageLeaving = true;
//		UcmdbUIUtils.navigate("inv/misc-traffic/" + this.editedElement.getObjectId() + "/general");
		UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_MISC_TRAFFIC);
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvMiscTraffic loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvMiscTrafficService()
					.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvMiscTraffic();
		}
		invElementBinder = new Binder<InvMiscTraffic>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public InvMiscTraffic getInvNode() {
		return editedElement;
	}

	@Override
	protected void initMap() {
		if (editedElement != null && editedElement.getId() != null) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getiT_MiscLayerService().getLayerId(),
					editedElement.getId(), true, feature -> {
						feature.setIcon(AppConst.GMAP_DEFAULT_ICON);
					});
		}
	}

}
