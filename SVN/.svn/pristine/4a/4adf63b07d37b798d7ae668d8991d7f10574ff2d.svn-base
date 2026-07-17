package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dto.BgpVpnDto;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.RoutingProtocolEnum;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPVpnInstance.BgpPreference;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPVpnInstance;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPVpnInstanceRecord;
import com.nettom.ace.ucmdb.domain.service.BgpVpnInstanceRecordService;
import com.nettom.ace.ucmdb.domain.service.BgpVpnInstanceService;
import com.nettom.ace.ucmdb.domain.service.IsisRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.OspfRoutingProtocolService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.Binder.Binding;

public class BgpVpnDtoView extends GenericView<BgpVpnDto> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 7966889784226398858L;
	private static final String ROUTE_POLICY = getTranslation("ucmdb.view.router.edit.route-policy");
	private static final String ADD_NEW_ITEM = getTranslation("ucmdb.view.router.edit.routing-protocol.add");
	private static final String VNP_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn.vpn-name");
	private static final String PREFERENCE = getTranslation("ucmdb.view.router.edit.routing-protocol.preference");
	private static final String PREFERENCE_VALUE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn.preference-value");
	private static final String DEFAULT_ROUTE = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn.default-route");
	private static final String IMPORT_ROUTE_PROTOCOL = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn.import-route-protocol");
	private static final String PROCESS_ID = getTranslation("ucmdb.view.router.edit.routing-protocol.process-id");
	private static final String MED = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn.med");
	public static final String NONE_PREFERENCE_VALUE = "";
	public static final String ROUTE_POLICY_VALUE = "routePolicy";
	public static final String EXTERNAL_INTERNAL_LOCAL_VALUE = "External|Internal|Local";
	private Pattern Pattern_1_255 = Pattern.compile(
			"^([1-9][0-9]?|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\s+([1-9][0-9]?|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\s+([1-9][0-9]?|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");

	// validation
	private static final String EXTERNAL_PREF_VALUE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.external.preference.value.validation");
	private static final String ROUTE_PREF_VALUE_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.policy.preference.value.validation");
	private static final String PROCESS_ID_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.process.id.validation");
	private static final String ROUTE_POLICY_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.policy.validation");
	private static final String CONFIRM_TITLE = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.confirm.title");
	private static final String CONTINUE_SAVING = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.confirm.continue.saving");
	private static final String VPN_FAMILY_NEEDED = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.vpn.family.needed");
	private static final String ISIS_PORCESS_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.process.isis.not.found");
	private static final String OSPF_PORCESS_NOT_FOUND = getTranslation(
			"ucmdb.view.router.edit.bgp.vpn.family.route.bgp.process.ospf.not.found");

	private String vpnFamilyId;
	private QBGPVpnInstance vpnInstance;
	private QBGPVpnInstanceRecord vpnInstanceRecord;
	private BgpVpnInstanceService bgpVpnInstanceService;
	BgpVpnInstanceRecordService bgpVpnInstanceRecordService;
	private long count = 0L;
	private ComboBox<String> vpnNameComboBox;
	private ComboBox<BgpPreference> preferenceComboBox;
	private TextField preferenceValueField;
	private Checkbox defaultRouteCheckBox;
	private ComboBox<RoutingProtocolEnum> importRouteProtocolComboBox;
	private TextField processIdField;
	private TextField medField;
	private ComboBox<String> routePolicyComboBox;
	private Dialog formDialog;
	private Button cancelButton, saveButton;
	private CommonEditForm<BgpVpnDto> formLayout;
	private Button deleteButton;
	private Binder<BgpVpnDto> binder;
	private Button createButton;
	private IsisRoutingProtocolService isisRoutingProtocolService;
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	private String versionId, routerId;
	private Binding<BgpVpnDto, String> prefValueBinding;

	public BgpVpnDtoView(String routerId, String vpnFamilyId) {
		super();
		this.vpnFamilyId = vpnFamilyId;
		this.routerId = routerId;
		this.versionId = getSelectedVersionId();
		isisRoutingProtocolService = UcmdbServiceProvider.getInstance().getIsisRoutingProtocolService();
		ospfRoutingProtocolService = UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService();
		vpnInstance = QBGPVpnInstance.bGPVpnInstance;
		vpnInstanceRecord = QBGPVpnInstanceRecord.bGPVpnInstanceRecord;
		bgpVpnInstanceService = UcmdbServiceProvider.getInstance().getBgpVpnInstanceService();
		bgpVpnInstanceRecordService = UcmdbServiceProvider.getInstance().getBgpVpnInstanceRecordService();
		createButton = new Button(ADD_NEW_ITEM);
		createButton.addClickListener(event -> {
			openFormDialog(new BgpVpnDto());
		});
		super.addToolbarButton(createButton);
		addFullScreenBtn();
		setWidthFull();
		setHeightFull();
		setPadding(false);
		setHeight("35rem");
		getGrid().getColumns().stream().skip(2).forEach(col -> col.setFlexGrow(1));
		setupEditFormFields();
		configureBinder();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		vpnInstance = QBGPVpnInstance.bGPVpnInstance;
		vpnInstanceRecord = QBGPVpnInstanceRecord.bGPVpnInstanceRecord;
		return Arrays.asList(vpnInstance.id, vpnInstance.vpnName, vpnInstance.preference, vpnInstance.preferenceValue,
				vpnInstance.defaultRoute, vpnInstance.vpnFamilyId, vpnInstanceRecord.id,
				vpnInstanceRecord.routeProtocol, vpnInstanceRecord.processId, vpnInstanceRecord.med,
				vpnInstanceRecord.routePolicy);
	}

	@Override
	public long count(Predicate... filters) {
		if (vpnFamilyId == null) {
			return 0L;
		}

		BooleanExpression predicate = vpnInstance.vpnFamilyId.eq(vpnFamilyId);

		for (Predicate filter : filters) {
			predicate = predicate == null ? (BooleanExpression) filter : predicate.and(filter);
		}
		count = bgpVpnInstanceService.getJPAQueryFactory().select(vpnInstanceRecord.id.countDistinct())
				.from(vpnInstance).innerJoin(vpnInstanceRecord).on(vpnInstance.id.eq(vpnInstanceRecord.vpnInstanceId))
				.where(predicate).fetchOne();

		return count;
	}

	@Override
	public List<BgpVpnDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		if (vpnFamilyId == null) {
			return Collections.emptyList();
		}

		BooleanExpression predicate = vpnInstance.vpnFamilyId.eq(vpnFamilyId);

		for (Predicate filter : filters) {
			predicate = predicate == null ? (BooleanExpression) filter : predicate.and(filter);
		}

		List<BgpVpnDto> results = bgpVpnInstanceService.getJPAQueryFactory()
				.select(Projections.constructor(BgpVpnDto.class, vpnInstance.id, vpnInstance.vpnName,
						vpnInstance.preference, vpnInstance.preferenceValue, vpnInstance.defaultRoute,
						vpnInstance.vpnFamilyId, vpnInstanceRecord.id, vpnInstanceRecord.routeProtocol,
						vpnInstanceRecord.processId, vpnInstanceRecord.med, vpnInstanceRecord.routePolicy))
				.from(vpnInstance).innerJoin(vpnInstanceRecord).on(vpnInstance.id.eq(vpnInstanceRecord.vpnInstanceId))
				.where(predicate).offset(pageable.getOffset()).limit(pageable.getPageSize()).fetch();

		return results;
	}

	@Override
	protected void setupGrid() {
		addActionsColumn(this::openFormDialog, this::deleteBgpVpnDTO);

		// VPN name
		addColumn(BgpVpnDto::getVpnName, "vpnName", VNP_NAME, vpnInstance.vpnName);
		// Preference
		addColumn(BgpVpnDto::getPreference, "preference", PREFERENCE, vpnInstance.preference);
		// Preference value
		addColumn(BgpVpnDto::getPreferenceValue, "preferenceValue", PREFERENCE_VALUE, vpnInstance.preferenceValue);
		// Default route
		addColumn(BgpVpnDto::getDefaultRoute, "defaultRoute", DEFAULT_ROUTE, vpnInstance.defaultRoute);
		// Routing protocol
		addColumn(BgpVpnDto::getRouteProtocol, "routeProtocol", IMPORT_ROUTE_PROTOCOL, vpnInstanceRecord.routeProtocol);
		// Process id
		addColumn(BgpVpnDto::getProcessId, "processId", PROCESS_ID, vpnInstanceRecord.processId);
		// MED
		addColumn(BgpVpnDto::getMed, "med", MED, vpnInstanceRecord.med);
		// Route policy
		addColumn(BgpVpnDto::getRoutePolicy, "routePolicy", ROUTE_POLICY, vpnInstanceRecord.routePolicy);
		super.setupGrid();
	}

	private void setupEditFormFields() {
		vpnNameComboBox = new ComboBox<String>(VNP_NAME);
		List<String> vpnNames = new ArrayList<String>();
		vpnNames.addAll(UcmdbServiceProvider.getInstance().getVpnService()
				.getVpnNamesByVersionIdAndRouterIdAndTechnology(versionId, routerId, CloudTechnology.L3VPN));
		vpnNameComboBox.setItems(vpnNames);
		preferenceComboBox = new ComboBox<BgpPreference>(PREFERENCE);
		preferenceComboBox.setValue(null);
		preferenceComboBox.setItems(BgpPreference.values());
		preferenceValueField = new TextField(PREFERENCE_VALUE);
		defaultRouteCheckBox = new Checkbox(DEFAULT_ROUTE);
		importRouteProtocolComboBox = new ComboBox<>(IMPORT_ROUTE_PROTOCOL);
		importRouteProtocolComboBox.setItems(RoutingProtocolEnum.values());
		importRouteProtocolComboBox.addValueChangeListener(evenet -> handleImportRouteProtocolCBoxChange());
		importRouteProtocolComboBox.setValue(null);

		processIdField = new TextField(PROCESS_ID);
		medField = new TextField(MED);
		routePolicyComboBox = new ComboBox<String>(ROUTE_POLICY);

		vpnNameComboBox.setWidthFull();
		preferenceComboBox.setWidthFull();
		preferenceValueField.setWidthFull();
		defaultRouteCheckBox.setWidthFull();
		importRouteProtocolComboBox.setWidthFull();
		processIdField.setWidthFull();
		medField.setWidthFull();
		routePolicyComboBox.setWidthFull();
		preferenceComboBox.setItemLabelGenerator(pref -> pref.toString());
		// adding value change listener to handle the field
		preferenceComboBox.addValueChangeListener(event -> handlePreferenceComboBox());
		preferenceComboBox.setValue(BgpPreference.none);
		handleImportRouteProtocolCBoxChange();
	}

	private void handleImportRouteProtocolCBoxChange() {
		RoutingProtocolEnum protocol = importRouteProtocolComboBox.getValue();
		String prevValue = processIdField.getValue();

		if (protocol == RoutingProtocolEnum.OSPF) {
			processIdField.setEnabled(true);
			processIdField.setValue(prevValue);
		} else if (protocol == RoutingProtocolEnum.ISIS) {
			processIdField.setEnabled(true);
			processIdField.setValue(prevValue);
		} else if (protocol == RoutingProtocolEnum.RIP) {
			processIdField.setEnabled(true);
			processIdField.setValue(prevValue);
		} else {
			processIdField.setEnabled(false);
			processIdField.setValue("");
		}
	}

	private void handlePreferenceComboBox() {
		// Remove old binding
		if (prefValueBinding != null) {
			formLayout.getBinder().removeBinding(prefValueBinding);
			prefValueBinding = null;
		}

		BgpPreference value = preferenceComboBox.getValue();
		String fieldValue = preferenceValueField.getValue();
		preferenceValueField.setEnabled(true);
		// check the chosen pref to bind and apply validation
		// route policy validation
		if (value == BgpPreference.route_policy) {
			prefValueBinding = formLayout.getBinder().forField(preferenceValueField).withNullRepresentation("")
					.asRequired().withValidator(val -> validateRoutePolicyValue(val), ROUTE_PREF_VALUE_VALIDATION)
					.bind(BgpVpnDto::getPreferenceValue, BgpVpnDto::setPreferenceValue);
		}
		// External Internal Local validation
		else if (value == BgpPreference.external_internal_local) {
			prefValueBinding = formLayout.getBinder().forField(preferenceValueField).withNullRepresentation("")
					.asRequired()
					.withValidator(val -> validateExternalInternalLocalValue(val), EXTERNAL_PREF_VALUE_VALIDATION)
					.bind(BgpVpnDto::getPreferenceValue, BgpVpnDto::setPreferenceValue);
		} else {
			preferenceValueField.setEnabled(false);
			preferenceValueField.setValue("");
		}

		if (fieldValue != null && !fieldValue.isEmpty() && preferenceValueField.isEnabled())
			preferenceValueField.setValue(fieldValue);

	}

	private void configureBinder() {
		binder = new Binder<BgpVpnDto>();

		binder.forField(vpnNameComboBox).asRequired().bind(BgpVpnDto::getVpnName, BgpVpnDto::setVpnName);
		binder.forField(preferenceComboBox).withNullRepresentation(BgpPreference.none).bind(BgpVpnDto::getPreference,
				BgpVpnDto::setPreference);
		binder.forField(preferenceValueField).withNullRepresentation("").bind(BgpVpnDto::getPreferenceValue,
				BgpVpnDto::setPreferenceValue);
		binder.forField(defaultRouteCheckBox).bind(BgpVpnDto::getDefaultRoute, BgpVpnDto::setDefaultRoute);
		binder.forField(importRouteProtocolComboBox).bind(BgpVpnDto::getRouteProtocol, BgpVpnDto::setRouteProtocol);
		binder.forField(processIdField).withNullRepresentation("")
				.withValidator(val -> processIdField.isEnabled() ? val != null && !val.isEmpty() : true,
						PROCESS_ID_VALIDATION)
				.bind(BgpVpnDto::getProcessId, BgpVpnDto::setProcessId);
		binder.forField(medField).bind(BgpVpnDto::getMed, BgpVpnDto::setMed);
		binder.forField(routePolicyComboBox)
				.withValidator(value -> validateStringWithoutSpaces(value, 40), ROUTE_POLICY_VALIDATION)
				.bind(BgpVpnDto::getRoutePolicy, BgpVpnDto::setRoutePolicy);
	}

	// this is for preference value when preference is route policy
	private boolean validateRoutePolicyValue(String value) {
		if (value == null || value.isEmpty())
			return false;

		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(value);
		if (matcher.find())
			return false;
		if (value.length() > 40)
			return false;
		return true;
	}

	// this is for preference value when preference is external internal local
	private boolean validateExternalInternalLocalValue(String value) {
		return Pattern_1_255.matcher(value).matches();
	}

	private boolean validateStringWithoutSpaces(String grpName, int length) {
		if (grpName == null || grpName.trim().isEmpty())
			return true;
		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(grpName.trim());
		if (matcher.find())
			return false;
		if (grpName.length() > length)
			return false;
		return true;
	}

	// handling editing/creating
	private void openFormDialog(BgpVpnDto item) {
		formDialog = new Dialog();
		formDialog.setCloseOnEsc(true);
		formDialog.setCloseOnOutsideClick(false);

		// title
		String dialogTitle = "edit Vpn";
		H3 title = new H3(dialogTitle);
		title.getStyle().set("margin-top", "0.5em");

		// form and binder
		formLayout = new CommonEditForm<BgpVpnDto>();
		formLayout.setBinder(binder);
		formLayout.getBinder().setBean(item);

		formLayout.add(vpnNameComboBox, preferenceComboBox, preferenceValueField, defaultRouteCheckBox,
				importRouteProtocolComboBox, processIdField, medField, routePolicyComboBox);

		// layout for the buttons
		HorizontalLayout buttonLayout = new HorizontalLayout();
		buttonLayout.setWidthFull();
		// Creating buttons
		saveButton = new Button(SAVE_BTN);
		cancelButton = new Button(CANCEL_BTN);
		// handle cancel and save
		cancelButton.addClickListener(e -> {
//			formLayout.getBinder().readBean(null);
			formDialog.close();
		});
		saveButton.addClickListener(e -> saveBgpVpnDTO(item));
		// creating delete button and handling delete if we are editing
		if (item.getVpnId() != null) {
			deleteButton = new Button(DELETE_BTN);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
			deleteButton.addClickListener(e -> {
				openDeleteConfirmDialog(item);
			});
			buttonLayout.add(deleteButton);
		}

		// expanding spacer (pushes cancel/save to the right)
		Div spacer = new Div();
		buttonLayout.add(spacer);
		buttonLayout.setFlexGrow(1, spacer);

		// Add cancel and save to the right
		buttonLayout.add(cancelButton, saveButton);

		VerticalLayout dialogContent = new VerticalLayout(title, formLayout, buttonLayout);
		dialogContent.getStyle().set("padding", "0");
		dialogContent.setSpacing(true);
		dialogContent.setWidth("600px");

		formDialog.add(dialogContent);
		formDialog.open();
	}

	// dialog to confirm delete
	public void openDeleteConfirmDialog(BgpVpnDto item) {
		Dialog confirmDialog = DialogUtils.createConfirmDialog(GridUtils.DELETE_BTN, GridUtils.DELETE_CONFIRM_MESSAGE,
				(e) -> deleteBgpVpnDTO(item));
		confirmDialog.open();
	}

	private void deleteBgpVpnDTO(BgpVpnDto item) {
		try {
			// check if multiple records use the same vpn instance
			boolean isUsedByMany = bgpVpnInstanceRecordService.isUsedByManyRecords(item.getVpnId());
			if (isUsedByMany)
				bgpVpnInstanceRecordService.deleteById(item.getVpnRecordId());
			else
				bgpVpnInstanceService.deleteBgpVpnInstance(item.getVpnId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getGrid().setDataProvider(super.getDataProvider());
			formDialog.close();
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while deleting BGP VPN DTO: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	private void saveBgpVpnDTO(BgpVpnDto item) {
		try {
			if (vpnFamilyId == null) {
				throw new UcmdbException(VPN_FAMILY_NEEDED);
			}

			if (binder.validate().isOk()) {
				item.setVpnFamilyId(vpnFamilyId);

				// processId Check
				RoutingProtocolEnum protocol = importRouteProtocolComboBox.getValue();
				Integer processId = null;
				if (protocol == RoutingProtocolEnum.OSPF || protocol == RoutingProtocolEnum.ISIS) {
					try {
						processId = Integer.parseInt(processIdField.getValue());
					} catch (NumberFormatException ex) {
						processId = null;
						item.setProcessId(null);
						item.setRouteProtocol(null);
					}
				}
				Boolean isisProcessExists = true, ospfProcessExists = true;
				// checking if the process id exists in OSPF or ISIS
				if (processId != null) {
					if (protocol == RoutingProtocolEnum.OSPF) {
						ospfProcessExists = ospfRoutingProtocolService.checkIfProcessIdExists(routerId, versionId,
								processId);
					} else if (protocol == RoutingProtocolEnum.ISIS) {
						isisProcessExists = isisRoutingProtocolService.checkIfProcessIdExists(routerId, versionId,
								processId);
					}
				}

				StringBuilder missing = new StringBuilder();
				// process
				if (!ospfProcessExists)
					missing.append(OSPF_PORCESS_NOT_FOUND + "\n");
				else if (!isisProcessExists)
					missing.append(ISIS_PORCESS_NOT_FOUND + "\n");

				if (missing.length() > 0) {
					DialogUtils.createConfirmationDialog(CONFIRM_TITLE,
							missing.toString() + CONTINUE_SAVING, s -> {
								doSave(item);
							});

				} else {
					doSave(item);
				}
			}
		} catch (Exception e) {
			// log the error and display error notification
			getLogger().error("Error while saving BGP VPN DTO: ", e);
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}

	private void doSave(BgpVpnDto item) {
		bgpVpnInstanceService.saveBgpVpnDTO(item);
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
		formDialog.close();
		getGrid().setDataProvider(super.getDataProvider());
		formLayout.getBinder().readBean(new BgpVpnDto());
	}
}
