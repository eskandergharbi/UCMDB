package com.nettom.ace.ucmdb.ui.common;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.vaadin.custom.ui.common.views.HasNotifications;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterListener;
import com.vaadin.flow.router.BeforeEnterObserver;

public abstract class AbstractDetailsComponent extends VerticalLayout
		implements IsDirty, HasLogger, BeforeEnterListener,BeforeEnterObserver, HasNotifications {

	private static final long serialVersionUID = 1L;

	protected static final String CONFIRM_BUTTON = getTranslation("ace.ucmdb.form.button.save");
	protected static final String BUTTON_CANCEL = getTranslation("ace.ucmdb.form.button.cancel");
	protected UcmdbGenericEntityService<?, String, ? extends AbstractEntityRepository<?, String>> entityService;
	protected HorizontalLayout actionsLayout;

	public AbstractDetailsComponent() {
		setId("ucmdb-details-component");
		 
	}

	protected HorizontalLayout toolBarLayout() {
		actionsLayout = new HorizontalLayout();
		actionsLayout.setWidthFull();
		actionsLayout.setId("ucmdb-form-header-layout");
		return actionsLayout;
	};

	protected Component getContent() {
		return null;
	};

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	public UcmdbGenericEntityService<?, String, ? extends AbstractEntityRepository<?, String>> getEntityService() {
		return entityService;
	}

	@Override
	public boolean isDirty() {
		return false;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {

	}
}
