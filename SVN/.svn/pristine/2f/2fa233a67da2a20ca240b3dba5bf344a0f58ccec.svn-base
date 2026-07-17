package com.nettom.ace.ucmdb.ui.form.hqce;

import java.util.Collections;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class CeDetailsSection {

	private static final Logger logger = LoggerFactory.getLogger(CeDetailsSection.class);

	private static final String CE_CUSTOMER_NAME_LABEL = "ucmdb.form.hqce.ce-customer-name";
	private static final String CE_NAME_LABEL = "ucmdb.form.hqce.ce-name";
	private static final String CE_MONITORED_LABEL = "ucmdb.form.hqce.ce-monitored";
	private static final String CE_LOOPBACK_IP_LABEL = "ucmdb.form.hqce.ce-loopback-ip";
	private static final String CE_NE_ID_LABEL = "ucmdb.form.hqce.ce-ne-id";
	private static final String CE_VENDOR_LABEL = "ucmdb.form.hqce.ce-vendor";
	private static final String CE_WAN_IP_LABEL = "ucmdb.form.hqce.ce-wan-ip";
	private static final String REQUIRED = "ucmdb.validation.required";
	private final ComboBox<LightCustomer> ceCustomerName;
	private final ComboBox<InvRouter> ceName;
	private final TextField ceNeId;
	private final TextField monitored;
	private final TextField ceLoopbackIP;
	private final TextField ceVendor;
	private final ComboBox<String> ceWanIP;

	private final String selectedVersionId;
	private InvIPData invIpData;

	public CeDetailsSection(Binder<InvHqCeRelation> binder, String selectedVersionId, InvHqCeRelation editedElement) {
		this.selectedVersionId = selectedVersionId;

		this.ceCustomerName = FieldFactory.createCustomerComboBox(getTranslation(CE_CUSTOMER_NAME_LABEL));
		this.ceName = FieldFactory.createRouterComboBox(getTranslation(CE_NAME_LABEL));
		this.monitored = FieldFactory.createReadOnlyTextField(getTranslation(CE_MONITORED_LABEL));
		this.ceLoopbackIP = FieldFactory.createReadOnlyTextField(getTranslation(CE_LOOPBACK_IP_LABEL));
		this.ceNeId = FieldFactory.createReadOnlyTextField(getTranslation(CE_NE_ID_LABEL));
		this.ceVendor = FieldFactory.createReadOnlyTextField(getTranslation(CE_VENDOR_LABEL));
		this.ceWanIP = FieldFactory.createComboBox(getTranslation(CE_WAN_IP_LABEL));

		ceWanIP.setItems(Collections.emptyList());

		setupBindings(binder, editedElement);

		setupInteractions();
	}

	private void setupBindings(Binder<InvHqCeRelation> binder, InvHqCeRelation editedElement) {
		binder.forField(ceCustomerName)
				.asRequired(e -> getTranslationWithParams(REQUIRED, getTranslation(CE_CUSTOMER_NAME_LABEL)))
				.bind(InvHqCeRelation::getInvCustomerCE, InvHqCeRelation::setInvCustomerCE);

		if (editedElement != null && editedElement.getInvCustomerCE() != null
				&& editedElement.getInvCustomerCE().getId() != null) {
			ceName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchCeRoutersByCustomer(editedElement.getInvCustomerCE().getId(), selectedVersionId));
		} else {
			ceName.setItems(Collections.emptyList());
		}

		binder.forField(ceName).asRequired(e -> getTranslationWithParams(REQUIRED, getTranslation(CE_NAME_LABEL)))
				.bind(InvHqCeRelation::getCeNEs, InvHqCeRelation::setCeNEs);

		binder.forField(monitored).bind(InvHqCeRelation::getMonitored, InvHqCeRelation::setMonitored);
		binder.forField(ceNeId).bind(InvHqCeRelation::getCeNeId, InvHqCeRelation::setCeNeId);
		binder.forField(ceVendor).bind(InvHqCeRelation::getCeVendor, InvHqCeRelation::setCeVendor);

		binder.forField(ceWanIP).asRequired(e -> getTranslationWithParams(REQUIRED, getTranslation(CE_WAN_IP_LABEL)))
				.bind(InvHqCeRelation::getCeWanIp, InvHqCeRelation::setCeWanIp);
	}

	private void setupInteractions() {
		ceCustomerName.addValueChangeListener(event -> {
			LightCustomer selectedCustomer = event.getValue();
			if (selectedCustomer != null && selectedCustomer.getId() != null) {
				ceName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchCeRoutersByCustomer(selectedCustomer.getId(), selectedVersionId));
			} else {
				ceName.clear();
				ceName.setItems(Collections.emptyList());
			}
		});

		ceName.addValueChangeListener(event -> {
			InvRouter selectedRouter = event.getValue();
			if (selectedRouter != null) {
				updateRouterDetails(selectedRouter);
			} else {
				clearRouterDetails();
			}
		});
	}

	private void updateRouterDetails(InvRouter router) {
		try {
			if (router != null && router.getId() != null) {
				String monitoredValue = UcmdbServices.getInstance().getInvHqCeRelationService()
						.fetchMonitoredValue(router.getId());
				monitored.setValue(monitoredValue != null ? monitoredValue : "");

				ceNeId.setValue(router.getObjectId() != null ? router.getObjectId() : "");
				ceVendor.setValue(router.getManufacturer() != null ? router.getManufacturer() : "");

				invIpData = UcmdbServices.getInstance().getInvHqCeRelationService().getNeIpDetails(router.getId(),
						selectedVersionId);
				ceLoopbackIP.setValue(invIpData.getLoopbBackIP() != null ? invIpData.getLoopbBackIP() : "");

				if (invIpData != null && invIpData.getWanIps() != null) {
					ceWanIP.setItems(invIpData.getWanIps());
				} else {
					ceWanIP.setItems(Collections.emptyList());
				}
			}
		} catch (Exception e) {
			logger.error("Error updating CE router details for router ID: {}", router.getId(), e);
			clearRouterDetails();
		}
	}

	private void clearRouterDetails() {
		monitored.clear();
		ceNeId.clear();
		ceVendor.clear();
		ceLoopbackIP.clear();
		ceWanIP.clear();
		ceWanIP.setItems(Collections.emptyList());
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private static String getTranslationWithParams(String key, Object... params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	public String getSelectedCeRouterId() {
		InvRouter selectedRouter = ceName.getValue();
		return selectedRouter != null ? selectedRouter.getId() : null;
	}

	public ComboBox<LightCustomer> getCeCustomerName() {
		return ceCustomerName;
	}

	public ComboBox<InvRouter> getCeName() {
		return ceName;
	}

	public TextField getMonitored() {
		return monitored;
	}

	public TextField getCeLoopbackIP() {
		return ceLoopbackIP;
	}

	public TextField getCeNeId() {
		return ceNeId;
	}

	public TextField getCeVendor() {
		return ceVendor;
	}

	public ComboBox<String> getCeWanIP() {
		return ceWanIP;
	}
}
