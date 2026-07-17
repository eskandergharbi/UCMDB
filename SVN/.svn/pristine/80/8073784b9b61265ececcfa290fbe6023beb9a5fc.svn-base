package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.CiscoClassMapView;
import com.nettom.ace.ucmdb.ui.explorer.views.CiscoPolicyMapView;
import com.nettom.ace.ucmdb.ui.explorer.views.HuaweiBehaviorView;
import com.nettom.ace.ucmdb.ui.explorer.views.HuaweiClassifierView;
import com.nettom.ace.ucmdb.ui.explorer.views.HuaweiPolicyView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.binder.Binder;

public class QosRouterForm extends AbstractAceElementEditComponent<InvRouter> {

	private static final long serialVersionUID = -7507948882255056642L;
	private static final String BASIC_QOS = getTranslation("ucmdb.view.router.edit.basic-qos");
	private static final String OS_QOS = getTranslation("ucmdb.view.router.edit.os-qos");
	private static final String PRIORITY_TRAFFIC = getTranslation("ucmdb.view.router.edit.priority-traffic");
	private static final String INTERACTIVE_TRAFFIC = getTranslation("ucmdb.view.router.edit.interactive-traffic");
	private static final String BEST_EFFORT_TRAFFIC = getTranslation("ucmdb.view.router.edit.best-effort-traffic");
	private static final String SPE = getTranslation("ucmdb.view.router.edit.spe");
	private static final String CLASSIFIER = getTranslation("ucmdb.view.router.edit.classifier");
	private static final String BEHAVIOR = getTranslation("ucmdb.view.router.edit.behavior");
	private static final String POLICY = getTranslation("ucmdb.view.router.edit.policy");
	private static final String CLASS_MAP = getTranslation("ucmdb.view.router.edit.class-map");
	private static final String POLICY_MAP = getTranslation("ucmdb.view.router.edit.policy-map");
	public static final String VALIDATION_VALUE_RANGE =getTranslation("ucmdb.view.router.edit.qos.os.configuration.validation.value.range");

	private int minValue = 1, maxValue = 100;

	private RouterType routerType;
	private IntegerField txtAF11BwPercentageField;
	private IntegerField txtAF12BwPercentageField;
	private IntegerField txtBeBwPercentage;
	private Checkbox speCheckBox;
	private String manufacturerName;

	public QosRouterForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super(UcmdbServices.getInstance().getInvRouterService(), elementObjectId, possibleNodeType);
		setWidthFull();
		manufacturerName = this.editedElement.getManufacturer();
		elementPropertiesformLayout.add(buildQoSProfile(), 3);
	}

	protected VerticalLayout buildQoSProfile() {
		VerticalLayout contentLayout = new VerticalLayout();
		contentLayout.setWidthFull();
		contentLayout.setPadding(false);
		contentLayout.setSpacing(false);
		contentLayout.setSizeFull();

		Tabs subTabs = new Tabs();
		Tab basicQosTab = new Tab(BASIC_QOS);
		Tab osQosTab = new Tab(OS_QOS);

		subTabs.add(basicQosTab, osQosTab);
		basicQosTab.setSelected(true);

		contentLayout.add(buildBasicQoSProfile());

		subTabs.addSelectedChangeListener(event -> {
			contentLayout.removeAll();
			if (event.getSelectedTab().equals(basicQosTab)) {
				contentLayout.add(buildBasicQoSProfile());
			} else {
				contentLayout.add(buildOsQos());
			}
		});

		VerticalLayout qoSProfile = new VerticalLayout(subTabs, contentLayout);
		qoSProfile.setWidthFull();
		qoSProfile.setPadding(false);
		qoSProfile.setSpacing(false);
		return qoSProfile;
	}

	protected HorizontalLayout buildBasicQoSProfile() {
		if (this.editedElement == null) {

			throw new IllegalStateException("editedElement is null");
		}

		String typeId = this.editedElement.getTypeId();
		if (typeId == null) {
			throw new IllegalStateException("editedElement typeId is null");
		}

		InvSupportedProtocol supportedProtocol = null;
		try {
			supportedProtocol = UcmdbServices.getInstance().getInvRouterService().getSupportedProtocols(typeId,
					SupportedProtocols.LSP_AWARE);
		} catch (IllegalStateException | IllegalArgumentException e) {
			System.err.println(e.getMessage());
		}

		HorizontalLayout basicQoSProfile = new HorizontalLayout();
		txtAF11BwPercentageField = new IntegerField();
		txtAF11BwPercentageField.setLabel(PRIORITY_TRAFFIC);
		txtAF11BwPercentageField.setWidthFull();
//
//		if (this.editedElement.getAf11BwPriority() != null) {
//			txtAF11BwPercentageField.setValue(this.editedElement.getAf11BwPriority().intValue());
//		}

		txtAF12BwPercentageField = new IntegerField();
		txtAF12BwPercentageField.setLabel(INTERACTIVE_TRAFFIC);
		txtAF12BwPercentageField.setWidthFull();

//		if (this.editedElement.getAf12BwPriority() != null) {
//			txtAF12BwPercentageField.setValue(this.editedElement.getAf12BwPriority().intValue());
//		}

		txtBeBwPercentage = new IntegerField();
		txtBeBwPercentage.setLabel(BEST_EFFORT_TRAFFIC);
		txtBeBwPercentage.setWidthFull();

//		if (this.editedElement.getBeBwPriority() != null) {
//			txtBeBwPercentage.setValue(this.editedElement.getBeBwPriority().intValue());
//		}

		speCheckBox = new Checkbox();
		speCheckBox.setLabel(SPE);
		speCheckBox.setWidthFull();
//		speCheckBox.setValue(this.editedElement.isSwitchingProviderEdge());

		if (supportedProtocol == null) {
			speCheckBox.setVisible(false);
		}
		configureBinder();
		basicQoSProfile.add(txtAF11BwPercentageField, txtAF12BwPercentageField, txtBeBwPercentage, speCheckBox);
		return basicQoSProfile;
	}

	protected VerticalLayout buildOsQos() {
		VerticalLayout osQos = new VerticalLayout();
		osQos.setWidthFull();
		VerticalLayout osQosContent = new VerticalLayout();
		osQosContent.setWidthFull();
		Tabs osQosTabs = new Tabs();
		boolean isHuaweiManufcaturer = ManufacturerValue.Huawei
				.equals(ManufacturerValue.valueOfManufacturer(manufacturerName));

		Tab classifierTab = new Tab();
		Tab policyTab = new Tab();
		Component classifierComponent;

		if (isHuaweiManufcaturer) {
			classifierTab.setLabel(CLASSIFIER);
			policyTab.setLabel(POLICY);
			classifierComponent = buildHuaweiClassifierComponent();
			Tab behaviorTab = new Tab(BEHAVIOR);

			osQosTabs.add(classifierTab, behaviorTab, policyTab);

			osQosTabs.addSelectedChangeListener(event -> {
				if (event.getSelectedTab().equals(classifierTab)) {
					osQosContent.removeAll();
					osQosContent.add(buildHuaweiClassifierComponent());
				} else if (event.getSelectedTab().equals(behaviorTab)) {
					osQosContent.removeAll();
					osQosContent.add(buildBehaviorComponent());
				} else if (event.getSelectedTab().equals(policyTab)) {
					osQosContent.removeAll();
					osQosContent.add(buildHuaweiPolicyComponent());
				}
			});

			osQosContent.add(classifierComponent);
		} else {
			classifierTab.setLabel(CLASS_MAP);
			policyTab.setLabel(POLICY_MAP);
			classifierComponent = buildCiscoClassComponent();
			osQosTabs.add(classifierTab, policyTab);

			osQosTabs.addSelectedChangeListener(event -> {
				if (event.getSelectedTab().equals(classifierTab)) {
					osQosContent.removeAll();
					osQosContent.add(buildCiscoClassComponent());
				} else if (event.getSelectedTab().equals(policyTab)) {
					osQosContent.removeAll();
					osQosContent.add(buildCiscoPolicyComponent());
				}
			});

			osQosContent.add(classifierComponent);
		}

		osQosTabs.setOrientation(Orientation.HORIZONTAL);
		osQos.add(osQosTabs, osQosContent);
		return osQos;
	}

	private Component buildHuaweiPolicyComponent() {
		HuaweiPolicyView huaweiPolicyView = new HuaweiPolicyView(
				UcmdbServices.getInstance().getInvHuaweiPolicyService(), this.editedElement.getId());
		huaweiPolicyView.setWidthFull();
		return huaweiPolicyView;
	}

	private Component buildBehaviorComponent() {
		HuaweiBehaviorView huaweiBehaviorView = new HuaweiBehaviorView(
				UcmdbServices.getInstance().getInvHuaweiBehaviorService(), this.editedElement.getId());
		huaweiBehaviorView.setWidthFull();
		return huaweiBehaviorView;
	}

	protected Component buildHuaweiClassifierComponent() {
		HuaweiClassifierView huaweiClassifierView = new HuaweiClassifierView(
				UcmdbServices.getInstance().getInvHuaweiClassifierService(), this.editedElement.getId());
		huaweiClassifierView.setWidthFull();
		return huaweiClassifierView;
	}

	private Component buildCiscoPolicyComponent() {
		CiscoPolicyMapView ciscoPolicyMapView = new CiscoPolicyMapView(
				UcmdbServices.getInstance().getInvCiscoPolicyMapService(), this.editedElement.getId());
		ciscoPolicyMapView.setWidthFull();
		return ciscoPolicyMapView;
	}

	private Component buildCiscoClassComponent() {
		CiscoClassMapView ciscoClassMapView = new CiscoClassMapView(
				UcmdbServices.getInstance().getInvCiscoClassMapService(), this.editedElement.getId());
		ciscoClassMapView.setWidthFull();
		return ciscoClassMapView;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public String getSelectedVersion() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Router;
	}

	// this overridden version of the save is only for the basic qos profile
	@Override
	protected void saveAction() throws UcmdbException {
		if(invElementBinder.validate().isOk()) {
			InvRouter bean = invElementBinder.getBean();
			UcmdbServiceProvider.getInstance().getRouterService().saveRouterQosProfile(bean);
		}
	}

	// configure binder for these fields of Qos basic profile
	private void configureBinder() {
		invElementBinder.forField(txtAF11BwPercentageField)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.intValue() : null)
				.withValidator(value -> validatePercentageField(value), VALIDATION_VALUE_RANGE)
				.bind(InvRouter::getAf11BwPriority, InvRouter::setAf11BwPriority);

		invElementBinder.forField(txtAF12BwPercentageField)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.intValue() : null)
				.withValidator(value -> validatePercentageField(value), VALIDATION_VALUE_RANGE)
				.bind(InvRouter::getAf12BwPriority, InvRouter::setAf12BwPriority);

		invElementBinder.forField(txtBeBwPercentage)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.intValue() : null)
				.withValidator(value -> validatePercentageField(value), VALIDATION_VALUE_RANGE)
				.bind(InvRouter::getBeBwPriority, InvRouter::setBeBwPriority);

		invElementBinder.forField(speCheckBox).bind(InvRouter::isSwitchingProviderEdge,
				InvRouter::setSwitchingProviderEdge);
	}
	
	// validate the percentage fields
	private boolean validatePercentageField(Long value) {
		if(value == null)
			return false;
		if(value >= minValue && value <= maxValue)
			return true;
		
		return false;
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	public RouterType getRouterType() {
		return routerType;
	}

	@Override
	protected InvRouter loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvRouterService()
					.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
			if (editedElement.getTypeId() != null)
				routerType = UcmdbServices.getInstance().getRouterTypeService().loadById(editedElement.getTypeId());
		}
		invElementBinder = new Binder<InvRouter>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}
}
