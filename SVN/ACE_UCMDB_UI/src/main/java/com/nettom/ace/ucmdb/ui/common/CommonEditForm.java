package com.nettom.ace.ucmdb.ui.common;

import java.util.regex.Pattern;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.binder.Binder;

public class CommonEditForm<E> extends FormLayout {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected Binder<E> binder = new Binder<>();
	protected HorizontalLayout layoutTitle;

	protected final static String GREATER_OR_EQUALS_TO_ONE = getTranslation(
			"ucmdb.validate.integer.greaterOrEqualsToOne");
	protected final static String GREATER_OR_EQUALS_TO_ZERO = getTranslation(
			"ucmdb.validate.integer.greaterOrEqualsToZero");
	protected final static String GREATER_OR_EQUALS_TO = getTranslation("ucmdb.validate.integer.greaterOrEqualsTo");
	protected final static String BETWEEN = getTranslation("ucmdb.validate.integer.between");

	public Binder<E> getBinder() {
		return binder;
	}

	public void setBinder(Binder<E> binder) {
		this.binder = binder;
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public HorizontalLayout createLabeledDivider(String labelText) {
		Span label = new Span(labelText);
		label.getStyle().set("margin-right", "10px");
		label.getStyle().set("flex-grow", "0");
		label.getStyle().set("font-weight", "bold");
		Hr divider = new Hr();
		divider.getStyle().set("flex-grow", "1");
		HorizontalLayout layout = new HorizontalLayout();
		layout.setWidthFull();
		layout.setAlignItems(FlexComponent.Alignment.CENTER);
		layout.add(label, divider);
		return layout;
	}

	protected String ipWithPrefixRegex = "^(\\d{1,3}\\.){3}\\d{1,3}/\\d{1,2}$";

	protected Pattern ipPattern = Pattern.compile(
			"^((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\.){3}(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])(/(3[0-2]|[1-2]?[0-9]))?$");
}
