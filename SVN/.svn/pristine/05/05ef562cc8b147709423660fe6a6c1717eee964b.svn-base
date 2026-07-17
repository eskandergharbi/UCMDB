package com.nettom.ace.ucmdb.ui.common;

import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.component.button.Button;
 import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import java.util.LinkedHashSet;
import java.util.Set;

@Route(AppRouteConstant.MULTI_VALUE_FIELD)
public class MultiValueFieldView extends Div {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public MultiValueFieldView() {
        // A set to store the values
        Set<String> values = new LinkedHashSet<>();

        // TextField for user input
        TextField inputField = new TextField();
        inputField.setPlaceholder("Enter value and press Add");

        // Div to display the values as chips or tags
        Div chipsContainer = new Div();
        chipsContainer.getStyle().set("display", "flex").set("flex-wrap", "wrap");

        // Button to add value
        Button addButton = new Button("Add", e -> {
            String value = inputField.getValue();
            if (value != null && !value.trim().isEmpty() && !values.contains(value)) {
                values.add(value);
                addChip(value, values, chipsContainer);
                inputField.clear();
            }
        });

        // Layout for input and button
        HorizontalLayout inputLayout = new HorizontalLayout(inputField, addButton);
        add(inputLayout, chipsContainer);
    }

    private void addChip(String value, Set<String> values, Div chipsContainer) {
        // Create a new chip for the value
        Div chip = new Div();
        chip.setText(value);
        chip.getStyle()
                .set("padding", "5px 10px")
                .set("margin", "5px")
                .set("background", "#e0e0e0")
                .set("border-radius", "15px")
                .set("display", "inline-flex")
                .set("align-items", "center");

        // Button to remove the chip
        Button removeButton = new Button("x", e -> {
            values.remove(value);
            chipsContainer.remove(chip);
        });
        removeButton.getStyle()
                .set("color", "#fff")
                .set("background", "#ff0000")
                .set("border", "none")
                .set("margin-left", "10px");

        chip.add(removeButton);
        chipsContainer.add(chip);
    }
}

