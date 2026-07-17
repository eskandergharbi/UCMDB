package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static com.nettom.ace.ucmdb.ui.common.CommonForm.createSectionHeader;
import static com.nettom.ace.ucmdb.ui.common.CommonForm.getTranslation;
import static com.nettom.ace.ucmdb.ui.common.CommonForm.getTranslationWithParams;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import java.util.Objects;

public class LambdaPropertiesSection {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(LambdaPropertiesSection.class);

    private static final String TRANSLATION_KEY_REQUIRED = "ucmdb.validation.required";
    private static final String TRANSLATION_KEY_PROPERTIES = "ucmdb.view.lambda.properties";
    private static final String TRANSLATION_KEY_FREQUENCY = "ucmdb.view.frequency.thz";
    private static final String TRANSLATION_KEY_LAMBDA_NAME = "ucmdb.form.lambda.name";
    private static final String TRANSLATION_KEY_NAME = "ucmdb.form.lambda.name";

    private static final double FREQUENCY_STEP = 0.1;

    private final TextField nameField;
    private final NumberField frequencyThzField;
    private final ComboBox<String> lambdaNameCombo;
    private final Binder<LambdaRoute> binder;

    public LambdaPropertiesSection(Binder<LambdaRoute> binder) {
        this.binder = Objects.requireNonNull(binder, "Binder cannot be null");
        this.nameField = createNameField();
        this.frequencyThzField = createFrequencyField();
        this.lambdaNameCombo = createLambdaNameCombo();
        logger.debug("LambdaPropertiesSection initialized");
    }

    public Component build() {
        setupBindings();

        FormLayout formLayout = new FormLayout();
        formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));

        formLayout.add(createSectionHeader(getTranslation(TRANSLATION_KEY_PROPERTIES)), 2);
        formLayout.add(frequencyThzField, lambdaNameCombo);

        return formLayout;
    }

    private TextField createNameField() {
        TextField field = new TextField(getTranslation(TRANSLATION_KEY_NAME));
        field.setWidthFull();
        return field;
    }

    private NumberField createFrequencyField() {
        NumberField field = new NumberField(getTranslation(TRANSLATION_KEY_FREQUENCY));
        field.setWidthFull();
        field.setStep(FREQUENCY_STEP);
        field.setEnabled(false);
        return field;
    }

    private ComboBox<String> createLambdaNameCombo() {
        ComboBox<String> combo = new ComboBox<>(getTranslation(TRANSLATION_KEY_LAMBDA_NAME));
        combo.setWidthFull();
        combo.setEnabled(false);
        combo.setAllowCustomValue(true);
        combo.setClearButtonVisible(true);
        combo.addCustomValueSetListener(event -> {
            String customValue = event.getDetail();
            combo.setValue(customValue);
        });
        return combo;
    }

    private void setupBindings() {
        binder.forField(nameField)
            .asRequired(e -> getTranslationWithParams(TRANSLATION_KEY_REQUIRED, getTranslation(TRANSLATION_KEY_NAME)))
            .bind(LambdaRoute::getName, LambdaRoute::setName);

        binder.forField(frequencyThzField)
            .asRequired(e -> getTranslationWithParams(TRANSLATION_KEY_REQUIRED, getTranslation(TRANSLATION_KEY_FREQUENCY)))
            .bind(
                lambdaRoute -> lambdaRoute.getFrequency() != null ? lambdaRoute.getFrequency().doubleValue() : null,
                (lambdaRoute, value) -> lambdaRoute.setFrequency(value != null ? value.floatValue() : null)
            );

        binder.forField(lambdaNameCombo)
            .bind(LambdaRoute::getLambda, LambdaRoute::setLambda);
    }

    public void setFrequency(Float frequency) {
        frequencyThzField.clear();
        if (frequency != null && frequency > 0) {
            frequencyThzField.setValue(frequency.doubleValue());
            frequencyThzField.setEnabled(false);
            logger.debug("Frequency set to {} THz (field disabled)", frequency);
        } else {
            frequencyThzField.setEnabled(true);
            logger.debug("Frequency cleared (field enabled)");
        }
    }

    public void setLambdaName(String lambdaName) {
        lambdaNameCombo.clear();
        if (lambdaName != null && !lambdaName.isEmpty()) {
            lambdaNameCombo.setItems(lambdaName);
            lambdaNameCombo.setValue(lambdaName);
            lambdaNameCombo.setEnabled(false);
            logger.debug("Lambda name set to '{}' (field disabled)", lambdaName);
        } else {
            lambdaNameCombo.setItems();
            lambdaNameCombo.setEnabled(true);
            logger.debug("Lambda name cleared (field enabled)");
        }
    }

    public void resetFrequency() {
        frequencyThzField.clear();
        frequencyThzField.setEnabled(true);
        logger.debug("Frequency field reset");
    }

    public void resetLambdaName() {
        lambdaNameCombo.clear();
        lambdaNameCombo.setItems();
        lambdaNameCombo.setEnabled(true);
        logger.debug("Lambda name field reset");
    }


    public TextField getNameField() {
        return nameField;
    }
}
