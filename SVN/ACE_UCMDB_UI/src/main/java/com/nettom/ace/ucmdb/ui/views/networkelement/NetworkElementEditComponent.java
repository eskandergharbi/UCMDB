package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Location;
import com.vaadin.flow.router.QueryParameters;

/**
 * 
 * @author bmanita
 *
 * @param <E>
 * @param <T>
 */
public abstract class NetworkElementEditComponent<E extends InvNode, T extends NodeType>
		extends AbstractAceElementEditComponent<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>> entityTypeService;

	private TextField nodeNameField;
	private TextField nodeObjectIdField;
	private ComboBox<InvSite> siteObjectdField;
	protected ComboBox<NodeType> modelField;
	private TextField nodeTypeField;
	private TextField vendorField;
	private TextField familyField;
	private TextField typeCategoryField;

	protected List<NodeType> nodeTypes;
	protected String selectedRanInterfaceName = null;

	public NetworkElementEditComponent(
			NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementId, PossibleNodeType nodeType, GisContext gmapBuilder, Class clazz) {
		super(entityService, elementId, nodeType, gmapBuilder, clazz);

	}

	public NetworkElementEditComponent(
			NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementId, PossibleNodeType nodeType, GisContext mapBuilder, Class clazz,
			Map<String, List<String>> queryParameters) {
		super(entityService, elementId, nodeType, mapBuilder, clazz, queryParameters);
	}

	public NetworkElementEditComponent(
			NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementId, PossibleNodeType nodeType, GisContext gmapBuilder) {
		super(entityService, elementId, nodeType, gmapBuilder);
	}

	protected double getLatitude() {
		if (editedElement != null && this.editedElement.getSiteLat() != null)
			return this.editedElement.getSiteLat();
		return Double.valueOf(0);
	}

	protected double getLongitude() {
		if (editedElement != null && this.editedElement.getSiteLong() != null)
			return this.editedElement.getSiteLong();
		return Double.valueOf(0);
	}

	@Override
	protected List<LatLng> getLocations() {
		return Arrays.asList(new LatLng(getLatitude(), getLongitude()));
	}

	@Override
	protected VerticalLayout getElementPropertiesLayout() {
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
				return item != null && item.getObjectId() != null ? item.getObjectId() : "";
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

		nodeTypeField = new TextField();
		nodeTypeField.setWidthFull();
		modelField = new ComboBox<NodeType>(UcmdbConstant.NE_MODEL);
		modelField.setDataProvider((DataProvider<NodeType, String>) getNodeTypes());
		/*
		 * if (editedElement.getType() != null && editedElement.getType().getId() !=
		 * null) modelField.setValue(editedElement.getType());
		 */
		modelField.setItemLabelGenerator(new ItemLabelGenerator<NodeType>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = 2384336987940749056L;

			@Override
			public String apply(NodeType item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});

		modelField.addValueChangeListener(event -> {
			if (event.getSource().getValue() != null) {
				if (event.getSource().getValue().getTypeCategory() != null)
					typeCategoryField.setValue(event.getValue().getTypeCategory().toString());
				else {
					typeCategoryField.clear();
					;
				}
				if (event.getValue().getEqModelfamily() != null)
					familyField.setValue(event.getValue().getEqModelfamily());
				else {
					typeCategoryField.clear();
					;
				}
				if (event.getValue().getManufacturerName() != null)
					vendorField.setValue(event.getValue().getManufacturerName());
				else {
					typeCategoryField.clear();
					;
				}
			}

		});
		modelField.setWidthFull();
		typeCategoryField = new TextField(UcmdbConstant.TYPE_CATEGORY);
		typeCategoryField.setWidthFull();
		typeCategoryField.setReadOnly(true);
		vendorField = new TextField(UcmdbConstant.VENDER);
		vendorField.setWidthFull();
		vendorField.setReadOnly(true);
		familyField = new TextField(UcmdbConstant.FAMILY);
		familyField.setWidthFull();
		familyField.setReadOnly(true);
		elementPropertiesformLayout.add(nodeObjectIdField, nodeNameField, siteObjectdField, modelField, vendorField,
				familyField, typeCategoryField);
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

		invElementBinder.forField(modelField).asRequired("Ne Type is required").withValidator((v, c) -> {
			if (v == null || v.getId() == null)
				return ValidationResult.error("Ne Type is required");

			return ValidationResult.ok();
		}).bind(InvNode::getType, InvNode::setType);
		invElementBinder.forField(vendorField).bind(InvNode::getManufacturerName, InvNode::setManufacturerName);
		invElementBinder.forField(familyField).bind(InvNode::getEquipementModelFamily,
				InvNode::setEquipementModelFamily);
		invElementBinder.forField(typeCategoryField).bind(InvNode::getTypeCategory, InvNode::setTypeCategory);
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

		netStatusComponent.getFollowedAttLayout().add(insertedBy, updatedBy, insertDate, updateDate);
		elementDetailsLayout.add(netStatusComponent.getFollowedAttLayout());
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
		return elementDetailsLayout;
	}

	private E createNewInstance() {
		Constructor<?> ctor;
		try {
			ctor = clazz.getConstructor();
			E object = (E) ctor.newInstance(new Object[] {});
			return object;
		} catch (Exception e) {
			getLogger().error("Error ", e);
		}
		return null;
	}

	protected abstract DataProvider<? extends NodeType, String> getNodeTypes();

	public E getInvNode() {
		return editedElement;
	}

	public Binder<E> getInvElementBinder() {
		return invElementBinder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		Location location = event.getLocation();
		QueryParameters queryParameters = location.getQueryParameters();

		Map<String, List<String>> parametersMap = queryParameters.getParameters();
		if (parametersMap.containsKey(UcmdbConstant.RAN_INTERFACE_NAME)
				&& parametersMap.get(UcmdbConstant.RAN_INTERFACE_NAME).size() == 1) {
			this.selectedRanInterfaceName = parametersMap.get(UcmdbConstant.RAN_INTERFACE_NAME).get(0);
		}

	}

	protected E loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = ((NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>>) entityService)
					.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());

			this.isEditView = true;
		} else {
			this.editedElement = createNewInstance();
			this.isEditView = false;
			this.editedElement.setVersionId(getSelectedVersionId());

			QueryParameters queryParameters = UI.getCurrent().getInternals().getActiveViewLocation()
					.getQueryParameters();

			Map<String, List<String>> parametersMap = queryParameters.getParameters();

			String objectId = "";
			if (parametersMap.containsKey("siteId"))
				System.out.println(parametersMap.get("siteId").get(0));
//				objectId = parametersMap.get("siteId").get(0);
		}

		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}

	protected void addFieldToPropertiesLayout(AbstractField field, String label) {

		if (field == null)
			return;
		if (elementPropertiesformLayout != null)
			this.elementPropertiesformLayout.addFormItem(field, label);
	}

	protected void addFieldToPropertiesLayout(AbstractField field) {

		if (field == null)
			return;
		if (elementPropertiesformLayout != null)
			this.elementPropertiesformLayout.add(field);
	}

	protected void addFieldsToPropertiesLayout(AbstractField... fields) {

		for (AbstractField field : fields) {
			addFieldToPropertiesLayout(field);
		}
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		if (editedElement == null)
			return new NetStatus();
		return editedElement.getInvNetStatus();
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		// TODO
		return null;
	}

	@Override
	public NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>> getEntityService() {
		return ((NetworkElementService<E, String, ? extends AbstractEntityRepository<E, String>>) super.getEntityService());
	}
	@Override
	protected void initMap() {
		if (editedElement != null && editedElement.getId() != null && getLayerId()!=null) {
			googleMapOverlay.selectItem(getLayerId(),
					editedElement.getId(), true, feature -> {
						feature.setTitle(editedElement.getName());
						feature.setIcon(AppConst.GMAP_DEFAULT_ICON);
					});
		}
	}

	protected  String getLayerId() {
		return null;
	}

}
