package com.nettom.ace.ucmdb.ui.form;

import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.customfield.CustomField;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.IntegerField;

@JsModule("./styles/shared-styles.js")
public class IpAddressField extends CustomField<String> {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final IntegerField prefixField;
    private final IntegerField[] fields = new IntegerField[4];
    private static final int MAX_OCTET_VALUE = 255;
    private boolean showPrefix = true;
    private HorizontalLayout layout;

    public IpAddressField() {
        prefixField = new IntegerField();
        configureField(prefixField, "Prefix");

        layout = new HorizontalLayout();
        layout.setSpacing(false);
        layout.setAlignItems(Alignment.CENTER);
        layout.setPadding(false);
        layout.setWidthFull();
        layout.getStyle().set("display", "flex");
        layout.getStyle().set("flex-wrap", "nowrap");
        layout.getStyle().set("justify-content", "space-between");

        for (int i = 0; i < 4; i++) {
            fields[i] = new IntegerField();
            configureField(fields[i], "0");
            fields[i].getStyle().set("flex-grow", "1");

            final int index = i;
            fields[index].addKeyDownListener(event -> {
                if (event.getKey().equals(Key.BACKSPACE)) {
                    if (fields[index].getValue() == null && index > 0) {
                        fields[index - 1].focus();
                        setCursorPosition(fields[index - 1],
                                fields[index - 1].getValue() != null ? fields[index - 1].getValue().toString().length()
                                        : 0);
                    }
                }
            });

            layout.add(fields[i]);

            if (i < 3) {
                layout.add(createDotLabel());
            }
        }

        updateLayout();
        add(layout);
    }

    private void configureField(IntegerField field, String placeholder) {
        field.setWidth("100%");
        field.setMin(0);
        field.setMax(MAX_OCTET_VALUE);
        field.getStyle().set("text-align", "center");
        field.getStyle().set("padding", "0");
        field.getStyle().set("margin", "0");
        field.setPlaceholder(placeholder);
        field.addValueChangeListener(e -> initializeFields());
    }

    private void updateLayout() {
        layout.removeAll();

        for (int i = 0; i < 4; i++) {
            fields[i].setWidth("20%");
            fields[i].setMin(0);
            fields[i].setMax(MAX_OCTET_VALUE);
            fields[i].getStyle().set("text-align", "center");
            fields[i].getStyle().set("padding", "0");
            fields[i].getStyle().set("margin", "0");
            fields[i].getStyle().set("flex-grow", "1");

            final int index = i;
            fields[index].addKeyDownListener(event -> {
                if (event.getKey().equals(Key.BACKSPACE)) {
                    if (fields[index].getValue() == null && index > 0) {
                        fields[index - 1].focus();
                        setCursorPosition(fields[index - 1],
                                fields[index - 1].getValue() != null ? fields[index - 1].getValue().toString().length()
                                        : 0);
                    }
                }
            });

            layout.add(fields[i]);

            if (i < 3) {
                layout.add(createDotLabel());
            }
        }

        if (showPrefix) {
            layout.add(createSlashLabel());
            layout.add(prefixField);
        }
    }

    public void setShowPrefix(boolean showPrefix) {
        this.showPrefix = showPrefix;
        updateLayout();
    }

    private void setCursorPosition(IntegerField field, int position) {
        field.getElement().executeJs("this.shadowRoot.querySelector('input').setSelectionRange($0, $0);", position);
    }

    @Override
    protected String generateModelValue() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            if (i > 0) {
                sb.append(".");
            }
            sb.append(fields[i].getValue() != null ? fields[i].getValue() : "0");
        }
        if (showPrefix) {
            sb.append("/").append(prefixField.getValue() != null ? prefixField.getValue() : "0");
        }
        return sb.toString();
    }

    @Override
    protected void setPresentationValue(String newValue) {
        if (newValue != null) {
            String[] parts = newValue.split("/");
            if (parts.length > 1) {
                prefixField.setValue(Integer.parseInt(parts[1]));
                prefixField.setWidth("15%");
                String[] ipParts = parts[0].split("\\.");
                for (int i = 0; i < 4; i++) {
                    if (i < ipParts.length) {
                        fields[i].setValue(Integer.parseInt(ipParts[i]));
                    } else {
                        fields[i].clear();
                    }
                }
            } else {
                prefixField.clear();
                String[] ipParts = parts[0].split("\\.");
                for (int i = 0; i < 4; i++) {
                    if (i < ipParts.length) {
                        fields[i].setValue(Integer.parseInt(ipParts[i]));
                    } else {
                        fields[i].clear();
                    }
                }
            }
        } else {
            prefixField.clear();
            for (IntegerField field : fields) {
                field.clear();
            }
        }
    }

    private void initializeFields() {
        for (IntegerField field : fields) {
            field.addValueChangeListener(event -> {
                Integer value = event.getValue();
                if (value == null || value < 0) {
                    field.setValue(0);
                } else if (value > 255) {
                    field.setValue(255);
                }
            });
        }

        prefixField.addValueChangeListener(event -> {
            Integer value = event.getValue();
            if (value == null || value < 0) {
                prefixField.setValue(0);
            } else if (value > 255) {
                prefixField.setValue(255);
            }
        });
    }

    private Label createDotLabel() {
        Label dot = new Label(".");
        dot.getStyle().set("text-align", "center");
        dot.getStyle().set("padding", "0");
        dot.getStyle().set("margin", "0");
//        dot.getStyle().set("background-color", "#37485f");
        return dot;
    }

    private Label createSlashLabel() {
        Label slash = new Label("/");
        slash.getStyle().set("text-align", "center");
        slash.getStyle().set("padding", "0");
        slash.getStyle().set("margin", "0");
//        slash.getStyle().set("background-color", "#37485f");
        return slash;
    }

    public IpAddressField(String label) {
        this();
        setLabel(label);
    }
    
    public HorizontalLayout getLayout() {
		return layout;
	}

	public void setLayout(HorizontalLayout layout) {
		this.layout = layout;
	}
}
