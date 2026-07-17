package com.nettom.ace.ucmdb.ui.form;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.SerializationUtils;

import com.hazelcast.internal.json.ParseException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.ActiveNeAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.AttributeType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.BooleanAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DateAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.DecimalAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.EnumAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.IntegerAttribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementAttributeTypeValue;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.TextAttribute;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveNodeAttribute;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationException;
import com.vaadin.flow.router.QueryParameters;

public class PassiveNodeAttributeEditComponent extends AbstractAceElementEditComponent<InvPassiveElement> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private HashMap<InvPassiveNodeAttribute,Binder<InvPassiveNodeAttribute>> binderMaps;


	public PassiveNodeAttributeEditComponent(String passiveElementObjectId) {
		super(UcmdbServices.getInstance().getInvPassiveElementService(),passiveElementObjectId,PossibleNodeType.PASSIVENODE);
		List<InvPassiveNodeAttribute> attributes = fetchAttributesFromDatabase(); // Implement this method
		binderMaps=new HashMap<>();
		for (InvPassiveNodeAttribute attribute : attributes) {
			Binder<InvPassiveNodeAttribute> binder = new Binder<>();
			binderMaps.put(attribute,binder);
			createFieldForAttribute(elementPropertiesformLayout, attribute,binder);
			binderMaps.keySet().forEach(key->{
                
				binderMaps.get(key).readBean(key);


			});
		}

	}

	private void createFieldForAttribute(FormLayout formLayout, InvPassiveNodeAttribute attribute, Binder<InvPassiveNodeAttribute> binder) {
	    AttributeType attributeType = attribute.getAttributeType();

	    if (attributeType instanceof BooleanAttribute) {
	        Checkbox checkbox = new Checkbox(attribute.getAttributeName());
	        binder.forField(checkbox).bind(attr -> {
	            String val = attr.getValue();
	            return val != null && !val.isEmpty() ? Boolean.parseBoolean(val) : null;
	        }, (attr, value) -> attr.setValue(value.toString()));
	        formLayout.add(checkbox);

	    } else if (attributeType instanceof DateAttribute) {
			DatePicker datePicker = new DatePicker(attribute.getAttributeName());
			binder.forField(datePicker).bind(attr ->{
				if(attr.getValue()!=null && !"".equals(attr.getValue()))
					return LocalDate.parse(attr.getValue());
				return null;
			},
					(attr, value) -> {
						if(value!=null) attr.setValue(value.toString()) ;
					});
			formLayout.add(datePicker);

	    } else if (attributeType instanceof DecimalAttribute) {
	        NumberField decimalField = new NumberField(attribute.getAttributeName());
	        binder.forField(decimalField).bind(attr -> {
	            try {
	                String val = attr.getValue();
	                if (val != null && !val.isEmpty()) {
	                    if (isSerializedObject(val)) {
	                        Object obj = deserialize(val);
	                        if (obj instanceof Number) return ((Number) obj).doubleValue();
	                    } else {
	                        return Double.valueOf(val);
	                    }
	                }
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	            return null;
	        }, (attr, value) -> attr.setValue(value + ""));
	        formLayout.add(decimalField);

	    } else if (attributeType instanceof EnumAttribute) {
	        ComboBox<String> comboBox = new ComboBox<>(attribute.getAttributeName());
	        comboBox.setItems(((EnumAttribute) attributeType).getPossibleValues());
	        binder.forField(comboBox).bind(attr -> attr.getValue(), (attr, value) -> attr.setValue(value));
	        formLayout.add(comboBox);

	    } else if (attributeType instanceof IntegerAttribute) {
	        NumberField integerField = new NumberField(attribute.getAttributeName());
	        binder.forField(integerField).bind(attr -> {
	            try {
	                String val = attr.getValue();
	                if (val != null && !val.isEmpty()) {
	                    if (isSerializedObject(val)) {
	                        Object obj = deserialize(val);
	                        if (obj instanceof Number) return ((Number) obj).doubleValue(); // Double attendu par NumberField
	                    } else {
	                        return Double.valueOf(val);
	                    }
	                }
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	            return null;
	        }, (attr, value) -> attr.setValue(value + ""));
	        formLayout.add(integerField);

	    } else if (attributeType instanceof TextAttribute) {
	        TextField textField = new TextField(attribute.getAttributeName());
	        binder.forField(textField).bind(InvPassiveNodeAttribute::getValue, InvPassiveNodeAttribute::setValue);
	        textField.setValue(attribute.getValue());
	        formLayout.add(textField);

	    } else if (attributeType instanceof ActiveNeAttribute) {
	        ActiveNeAttribute activeNeAttribute = (ActiveNeAttribute) attributeType;
	        ComboBox<InvNetworkElement> activeNeField = new ComboBox<>(attribute.getAttributeName());
	        activeNeField.setItemLabelGenerator(item -> item != null ? item.getNodeName() : "");
	        activeNeField.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider()
	            .getDataProviderForNetworkElement(getSelectedVersionId(), PossibleNodeType.valueOf(activeNeAttribute.getNeType())));
	        binder.forField(activeNeField).bind(
	            attr -> new InvNetworkElement(attr.getValue(), PossibleNodeType.valueOf(activeNeAttribute.getNeType())),
	            (attr, value) -> attr.setValue(value.getNodeName()));
	        formLayout.add(activeNeField);

	    } else {
	        // Default case
	        TextField textField = new TextField(attribute.getAttributeName());
	        binder.forField(textField).bind(attr -> attr.getValue(), (attr, value) -> attr.setValue(value));
	        formLayout.add(textField);
	    }
	}


	private boolean validValue(String value) {
		return value!=null && !"".equals(value)  && !"null".equals(value);
	}

	private List<InvPassiveNodeAttribute> fetchAttributesFromDatabase() {
	    List<InvPassiveNodeAttribute> attributes = UcmdbServices.getInstance()
	        .getInvPassiveNodeAttributeService()
	        .findByPassiveNodeId(this.editedElement.getId());
	    
	    attributes.forEach(e -> {
	        try {
	            if (e.getValue() != null && !e.getValue().toString().isEmpty()) {
	                if (e.getAttributeType() != null && 
	                    e.getAttributeType().getEquivalentJavaClass().equals(Date.class)) {
	                    
	                    Object convertedValue = convertDateValue(e.getValue());
	                    if (convertedValue != null) {
	                        e.setValue(convertedValue.toString());
	                    }
	                }
	            }
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    });
	    return attributes;
	}

	
	private String convertDateValue(Object value) {
	    if (value == null) return null;
	    
	    String stringValue = value.toString();
	    if (stringValue.isEmpty()) return null;
	    
	    try {
	        if (isSerializedObject(stringValue)) {
	            Object deserialized = deserialize(stringValue);
	            if (deserialized instanceof Date) {
	                SimpleDateFormat sdf = new SimpleDateFormat(PassiveElementAttributeTypeValue.PARAM_DATE_FORMAT);
	                return sdf.format((Date) deserialized);
	            }
	            return deserialized.toString();
	        }
	        
	        try {
	            SimpleDateFormat sdf = new SimpleDateFormat(PassiveElementAttributeTypeValue.PARAM_DATE_FORMAT);
	            Date date = sdf.parse(stringValue);
	            return sdf.format(date); 
	        } catch (ParseException e) {
	            return stringValue;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return stringValue;
	    }
	}

	private boolean isSerializedObject(String value) {
	    return value.startsWith("rO0") && value.length() > 20;
	}

	private Object deserialize(String serialized) {
	    try {
	        byte[] data = Base64.decodeBase64(serialized);
	        ByteArrayInputStream bis = new ByteArrayInputStream(data);
	        ObjectInputStream ois = new ObjectInputStream(bis);
	        return ois.readObject();
	    } catch (Exception e) {
	        return serialized;
	    }
	}
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.PASSIVENODE;
	}
	@Override
	public CompletableFuture<Boolean> handleSaveAction() {
		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
		for(Binder<InvPassiveNodeAttribute> binder : binderMaps.values()) {
			if (!binder.isValid()) {
				resultFuture.complete(false);
				return resultFuture;
			}
		}

		DialogUtils.createConfirmDialog("", UcmdbI18NProvider.getTranslation("ace.ucmdb.save.confirm.message"), "Save",
				event -> {
					try {

						this.saveAction();

						NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
								3000);
						resultFuture.complete(true);
					} catch (Exception e) {
						getLogger().error("Error while Saving Element :", e);
						NotificationManager.autoCloseableErrorNotification(
								e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);
						resultFuture.complete(false);
					}

				}, event -> {
					resultFuture.complete(false);

				});

		return resultFuture;
	}
	@Override
	protected void saveAction() throws UcmdbException {

		binderMaps.keySet().forEach(key->{
			try {
				binderMaps.get(key).writeBean(key);
			} catch (ValidationException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		});
		try {
			List<InvPassiveNodeAttribute> list =binderMaps.keySet().stream().collect(Collectors.toList());
			list.forEach(el->{
				if(el.getValue()!=null && !"".equals(el.getValue())) {
					el.setValue(serialize(el.getValue()));
				}}
					)
			;
			UcmdbServices.getInstance().getInvPassiveNodeAttributeService()
			.updatePassiveElementAttributes(list);
			this.forcePageLeaving=true ;

//			UcmdbUIUtils.navigate("static_element/passivenode/" + editedElement.getName() + "/attributes");
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(editedElement.getName()));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_PASSIVE_NODE_ATTRIBUTES, param);
		} catch (Exception e) {
			getLogger().error("Error while Saving Element :", e);
			NotificationManager.autoCloseableErrorNotification(
					e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);

		}
	}
	@Override
	protected InvPassiveElement loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvPassiveElementService().findByNameAndVersionId(elementObjectId,getSelectedVersionId());
		else {
			this.editedElement=new InvPassiveElement();
		}
		invElementBinder = new Binder<InvPassiveElement>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		return false;
	}
	public static String serialize(Serializable o) {
		if(o == null || "null".equals(o))
			return null;
		byte[] bytes = SerializationUtils.serialize(o);
		String s = Base64.encodeBase64String(bytes);
		return s;
	}
	public static <T extends Serializable> T deSerialize(String o, Class<?> clazz) {
		if(o == null)
			return null;

		byte[] bytes = Base64.decodeBase64(o);
		return (T) SerializationUtils.deserialize(bytes);
	}

}
