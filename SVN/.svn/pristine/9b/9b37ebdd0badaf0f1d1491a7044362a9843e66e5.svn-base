package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;


public class LambdaRouteMainInfoComponent extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private final InvLambdaRoute lambdaRoute;

	public LambdaRouteMainInfoComponent(InvLambdaRoute lambdaRoute) {
		this.lambdaRoute = lambdaRoute;
		buildPanel();
	}

	private void buildPanel() {
		setPadding(true);
		setSpacing(true);
		setWidthFull();

		H3 title = new H3(getTranslation("lambda.route.metadata") + " - " + lambdaRoute.getName());
		title.getStyle()
			.set("margin-top", "0")
			.set("margin-bottom", "1rem")
			.set("color", "var(--lumo-primary-text-color)");
		add(title);

		Div infoSection = new Div();
		infoSection.getStyle()
			.set("padding", "1rem")
			.set("background-color", "var(--lumo-contrast-5pct)")
			.set("border-radius", "var(--lumo-border-radius-m)");

		FormLayout formLayout = new FormLayout();
		formLayout.setResponsiveSteps(
			new FormLayout.ResponsiveStep("0", 1),
			new FormLayout.ResponsiveStep("500px", 2)
		);

		if (lambdaRoute.getStartNodeName() != null) {
			formLayout.addFormItem(createReadOnlyField(lambdaRoute.getStartNodeName()),
				getTranslation("lambda.route.source.node"));
		}

		if (lambdaRoute.getEndNodeName() != null) {
			formLayout.addFormItem(createReadOnlyField(lambdaRoute.getEndNodeName()),
				getTranslation("lambda.route.dest.node"));
		}

		if (lambdaRoute.getLambdaMode() != null) {
			formLayout.addFormItem(createReadOnlyField(lambdaRoute.getLambdaMode().toString()),
				getTranslation("lambda.route.mode"));
		}

		if (lambdaRoute.getFrequency() != null) {
			formLayout.addFormItem(createReadOnlyField(lambdaRoute.getFrequency().toString()),
				getTranslation("lambda.route.frequency"));
		}

		if (lambdaRoute.getCongestionThreshold() != null) {
			formLayout.addFormItem(createReadOnlyField(lambdaRoute.getCongestionThreshold().toString()),
				getTranslation("lambda.route.congestion.threshold"));
		}

		infoSection.add(formLayout);
		add(infoSection);
	}

	private TextField createReadOnlyField(String value) {
		TextField field = new TextField();
		field.setValue(value != null ? value : "");
		field.setReadOnly(true);
		field.getStyle()
			.set("--vaadin-input-field-readonly-border", "1px solid transparent");
		return field;
	}

	private String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation("ucmdb.view." + key, UI.getCurrent().getLocale());
	}
}
