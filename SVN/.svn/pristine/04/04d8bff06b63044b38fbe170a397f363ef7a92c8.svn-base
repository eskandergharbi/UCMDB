package com.nettom.ace.ucmdb.ui.form.hqce;

import java.util.Collections;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.FieldFactory;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class HqDetailsSection {

	private static final Logger logger = LoggerFactory.getLogger(HqDetailsSection.class);

	private static final String REQUIRED = "ucmdb.validation.required";

	public static final String HQ_CUSTOMER_NAME = "ucmdb.form.hqce.hq-customer-name";
	public static final String HQ_NAME = "ucmdb.form.hqce.hq-name";
	public static final String HQ_LOOPBACK_IP = "ucmdb.form.hqce.hq-loopback-ip";
	public static final String HQ_NE_ID = "ucmdb.form.hqce.hq-ne-id";
	public static final String HQ_VENDOR = "ucmdb.form.hqce.hq-vendor";

	private final ComboBox<LightCustomer> hqCustomerName;
	private final ComboBox<InvRouter> hqName;
	private final TextField hqLoopbackIP;
	private final TextField hqNeId;
	private final TextField hqVendor;

	private final String selectedVersionId;

	public HqDetailsSection(Binder<InvHqCeRelation> binder, String selectedVersionId, InvHqCeRelation editedElement) {
		this.selectedVersionId = selectedVersionId;

		this.hqCustomerName = FieldFactory.createCustomerComboBox(getTranslation(HQ_CUSTOMER_NAME));
		this.hqName = FieldFactory.createRouterComboBox(getTranslation(HQ_NAME));
		this.hqLoopbackIP = FieldFactory.createReadOnlyTextField(getTranslation(HQ_LOOPBACK_IP));
		this.hqNeId = FieldFactory.createReadOnlyTextField(getTranslation(HQ_NE_ID));
		this.hqVendor = FieldFactory.createReadOnlyTextField(getTranslation(HQ_VENDOR));

		setupBindings(binder, editedElement);

		setupInteractions();
	}

	private void setupBindings(Binder<InvHqCeRelation> binder, InvHqCeRelation editedElement) {
		binder.forField(hqCustomerName)
				.asRequired(e -> getTranslationWithParams(REQUIRED, getTranslation(HQ_CUSTOMER_NAME)))
				.bind(InvHqCeRelation::getInvCustomerHQ, InvHqCeRelation::setInvCustomerHQ);

		if (editedElement != null && editedElement.getInvCustomerHQ() != null
				&& editedElement.getInvCustomerHQ().getId() != null) {
			hqName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
					.fetchRoutersByCustomer(editedElement.getInvCustomerHQ().getId(), selectedVersionId));
		} else {
			hqName.setItems(Collections.emptyList());
		}

		binder.forField(hqName).asRequired(e -> getTranslationWithParams(REQUIRED, getTranslation(HQ_NAME)))
				.bind(InvHqCeRelation::getHqNEs, InvHqCeRelation::setHqNEs);

		binder.forField(hqNeId).bind(InvHqCeRelation::getHqNeId, InvHqCeRelation::setHqNeId);
		binder.forField(hqVendor).bind(InvHqCeRelation::getHqVendor, InvHqCeRelation::setHqVendor);
	}

	private void setupInteractions() {
		hqCustomerName.addValueChangeListener(event -> {
			LightCustomer selectedCustomer = event.getValue();
			if (selectedCustomer != null && selectedCustomer.getId() != null) {
				hqName.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
						.fetchRoutersByCustomer(selectedCustomer.getId(), selectedVersionId));
			} else {
				hqName.clear();
				hqName.setItems(Collections.emptyList());
			}
		});

		hqName.addValueChangeListener(event -> {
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
				hqNeId.setValue(router.getObjectId() != null ? router.getObjectId() : "");
				hqVendor.setValue(router.getManufacturer() != null ? router.getManufacturer() : "");

				String loopbackIp = UcmdbServices.getInstance().getInvHqCeRelationService()
						.fetchLoopBackIP(router.getId(), selectedVersionId);
				hqLoopbackIP.setValue(loopbackIp != null ? loopbackIp : "");
			}
		} catch (Exception e) {
			logger.error("Error updating HQ router details for router ID: {}", router.getId(), e);
			clearRouterDetails();
		}
	}

	private void clearRouterDetails() {
		hqNeId.clear();
		hqVendor.clear();
		hqLoopbackIP.clear();
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private static String getTranslationWithParams(String key, Object... params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	public ComboBox<LightCustomer> getHqCustomerName() {
		return hqCustomerName;
	}

	public ComboBox<InvRouter> getHqName() {
		return hqName;
	}

	public TextField getHqLoopbackIP() {
		return hqLoopbackIP;
	}

	public TextField getHqNeId() {
		return hqNeId;
	}

	public TextField getHqVendor() {
		return hqVendor;
	}
}
