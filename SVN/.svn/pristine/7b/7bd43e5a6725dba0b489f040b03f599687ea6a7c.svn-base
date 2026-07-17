package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class ServiceStepIndicator extends HorizontalLayout {

	private static final long serialVersionUID = 1L;
	public static final int STEP_ROUTES = 1;
	public static final int STEP_DETAILS = 2;

	private final Div step1Circle;
	private final Span step1Text;
	private final Div step2Circle;
	private final Span step2Text;
	private final Div connector;

	public ServiceStepIndicator() {
		setWidthFull();
		setSpacing(false);
		setAlignItems(FlexComponent.Alignment.CENTER);
		getStyle()
				.set("padding", "var(--lumo-space-m) 0")
				.set("margin-bottom", "var(--lumo-space-m)");

		step1Circle = createStepCircle("1");
		step1Text = createStepText(getTranslation("ucmdb.view.step1.select.routes"));
		connector = createConnector();
		step2Circle = createStepCircle("2");
		step2Text = createStepText(getTranslation("ucmdb.view.step2.service.details"));

		HorizontalLayout step1 = new HorizontalLayout(step1Circle, step1Text);
		step1.setAlignItems(FlexComponent.Alignment.CENTER);
		step1.setSpacing(true);

		HorizontalLayout step2 = new HorizontalLayout(step2Circle, step2Text);
		step2.setAlignItems(FlexComponent.Alignment.CENTER);
		step2.setSpacing(true);

		add(step1, connector, step2);
		setCurrentStep(STEP_ROUTES);
	}

	private Div createStepCircle(String number) {
		Div circle = new Div();
		circle.setText(number);
		circle.getStyle()
				.set("width", "32px")
				.set("height", "32px")
				.set("border-radius", "50%")
				.set("display", "flex")
				.set("align-items", "center")
				.set("justify-content", "center")
				.set("font-weight", "600")
				.set("font-size", "var(--lumo-font-size-s)")
				.set("transition", "all 0.3s ease");
		return circle;
	}

	private Span createStepText(String text) {
		Span span = new Span(text);
		span.getStyle()
				.set("font-size", "var(--lumo-font-size-s)")
				.set("transition", "all 0.3s ease");
		return span;
	}

	private Div createConnector() {
		Div div = new Div();
		div.getStyle()
				.set("flex-grow", "1")
				.set("height", "2px")
				.set("margin", "0 var(--lumo-space-m)")
				.set("background", "var(--lumo-contrast-20pct)")
				.set("transition", "all 0.3s ease");
		return div;
	}

	public void setCurrentStep(int step) {
		if (step == STEP_ROUTES) {
			setStepActive(step1Circle, step1Text);
			setStepInactive(step2Circle, step2Text);
			connector.getStyle().set("background", "var(--lumo-primary-color-50pct)");
		} else {
			setStepCompleted(step1Circle, step1Text);
			setStepActive(step2Circle, step2Text);
			connector.getStyle().set("background", "var(--lumo-primary-color)");
		}
	}

	private void setStepActive(Div circle, Span text) {
        circle.getStyle()
            .set("background", "var(--lumo-primary-color)")
            .set("color", "white")
            .set("border", "none");
        text.getStyle()
                .set("color", "var(--lumo-primary-text-color)")
                .set("font-weight", "600");
    }

	private void setStepInactive(Div circle, Span text) {
		circle.getStyle()
				.set("background", "transparent")
				.set("color", "var(--lumo-primary-color)")
				.set("border", "2px solid var(--lumo-primary-color)");
		text.getStyle()
				.set("color", "var(--lumo-primary-color)")
				.set("font-weight", "normal");
	}

	private void setStepCompleted(Div circle, Span text) {
		circle.getStyle()
				.set("background", "var(--lumo-primary-color)")
				.set("color", "white")
				.set("border", "none");
		circle.removeAll();
		Icon checkIcon = VaadinIcon.CHECK.create();
		checkIcon.setSize("16px");
		checkIcon.setColor("white");
		circle.add(checkIcon);
		text.getStyle()
				.set("color", "var(--lumo-primary-text-color)")
				.set("font-weight", "600");
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
