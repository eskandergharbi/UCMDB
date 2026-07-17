package com.nettom.ace.ucmdb.ui.common;


import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class DescriptionPage extends Div {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1165984832784312969L;
	private String title;
    private String description;
    private Label titleLabel;
    private Label descriptionLabel;

    public DescriptionPage(String title, String description) {
        this.title = title;
        this.description = description;

       
        setWidthFull();
        setHeightFull();
        addClassName("description-page");

       
        titleLabel = new Label(title);
        titleLabel.addClassName("description-title");

        descriptionLabel = new Label(description);
        descriptionLabel.addClassName("description-text");

        VerticalLayout layout = new VerticalLayout(titleLabel, descriptionLabel);
        layout.setSpacing(true);
        layout.setPadding(true);
        
        add(layout);
    }

    public String getPageTitle() {
        return title;
    }
}

