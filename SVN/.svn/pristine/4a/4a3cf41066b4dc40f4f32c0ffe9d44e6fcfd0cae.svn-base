package com.nettom.ace.ucmdb.ui.views.customer;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.customfield.CustomField;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class MultiItemsComponent extends CustomField<List<String>>{

    private static final long serialVersionUID = 1066549086717700019L;
    
  
    private static final String REJECT = getTranslation("ucmdb.form.customer.phone-number.reject");
    private String pattern = null;

    private List<String> elementsList;
  
    private HorizontalLayout elementsLayout;
    private TextField inputField;

    public MultiItemsComponent(List<String> elementsList,String pattern) {
        this.elementsList = elementsList;
        this.pattern = pattern;
        initComponent();
        buildLayout();
        initListeners();
    }
    

    public MultiItemsComponent(String pattern) {
        this(new ArrayList<>(),pattern);
    }

    private void initComponent() {
  
        inputField = new TextField();
        inputField.setWidth("400px");
        
        elementsLayout = new HorizontalLayout();
        elementsLayout.setSpacing(true);
        elementsLayout.setPadding(false);
        elementsLayout.setMargin(false);
        
        elementsLayout.setWidth("400px");
        elementsLayout.getStyle().set("flex-wrap", "wrap");
    }

    private void buildLayout() {
        VerticalLayout verticalLayout = new VerticalLayout(inputField, elementsLayout);
        verticalLayout.setSpacing(false);
        verticalLayout.setPadding(false);
        verticalLayout.setMargin(false);

        this.add(verticalLayout);
    }

    private void initListeners() {
        inputField.addKeyPressListener(Key.ENTER, event -> handleAddElement());
    }

    private void handleAddElement() {
    	String newElement = null;
    	if( inputField.getValue() != null && !inputField.getValue().isEmpty())
    		newElement = inputField.getValue().trim();
        if (!isValid(newElement)) {
            return;
        }

        if (!elementsList.contains(newElement)) {
            elementsList.add(newElement);
            addElementToLayout(newElement);
            inputField.clear();
        } else {
            Notification.show(REJECT, 2000, Notification.Position.MIDDLE);
        }
    }

    public boolean isValid(String value) {
    	if(pattern == null) return true;
        return value.matches(pattern);
    }

    private void addElementToLayout(String element) {
      
        HorizontalLayout elementLayout = new HorizontalLayout();
        elementLayout.setSpacing(false);
        elementLayout.setPadding(false);
        elementLayout.setMargin(false);

        Button deleteBtn = new Button("x");
        deleteBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
        deleteBtn.getStyle().set("color", "red");
        deleteBtn.getStyle().set("background-color", "transparent");
        deleteBtn.getStyle().set("border", "none");
        deleteBtn.getStyle().set("box-shadow", "none");
        deleteBtn.getStyle().set("padding", "0.1");
        deleteBtn.getStyle().set("margin", "0.1");
        deleteBtn.getStyle().set("font-size", "16px");
        deleteBtn.getStyle().set("line-height", "1");
      
        
        deleteBtn.addClickListener(e -> removeElement(element, elementLayout));
        Label elementSpan = new Label(element);
        elementSpan.getStyle().set("margin", "0");
        elementSpan.getStyle().set("padding", "0");
        elementSpan.getStyle().set("background-color", "#f0f0f0");
        elementLayout.add(elementSpan,deleteBtn);
        elementsLayout.add(elementLayout);
    }

    private void removeElement(String element, HorizontalLayout elementLayout) {
        elementsList.remove(element);
        elementsLayout.remove(elementLayout);
        setValue(elementsList);
    }

    public List<String> getElementsList() {
        return elementsList;
    }

    public void setElementsList(List<String> elementsList) {
        if (elementsList == null) {
            elementsList = new ArrayList<>();
        }
        this.elementsList = new ArrayList<>();
        elementsLayout.removeAll();


        elementsList.stream()
            .filter(element -> element != null && !element.trim().isEmpty())
            .forEach(element -> {
                this.elementsList.add(element);
                addElementToLayout(element); 
            });
    }



    public static String getTranslation(String key) {
        return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
    }

	
	@Override
	protected void setPresentationValue(List<String> newPresentationValue) {
		setElementsList(newPresentationValue);
	}

	@Override
	protected List<String> generateModelValue() {
		return elementsList;
	}

	public TextField getInputField() {
		return inputField;
	}

	public void setInputField(TextField inputField) {
		this.inputField = inputField;
	}

}
