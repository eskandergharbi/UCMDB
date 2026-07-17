package com.nettom.ace.ucmdb.ui.form;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;

public class MdfCabinetEditForm extends CommonEditForm<MdfCabinet>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1072359950780710769L;
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String MDF_CABINET = getTranslation("ucmdb.view.mdf-cabinet.configure");
	private static final String CABINET_NAME = getTranslation("ucmdb.view.mdf-cabinet.name");
	private static final String ROWS = getTranslation("ucmdb.view.mdf-cabinet.rows");
	private static final String COLUMNS = getTranslation("ucmdb.view.mdf-cabinet.column-number");
	private static final String STARTING_INDEX = getTranslation("ucmdb.view.mdf-cabinet.row-starting-index");
	private static final String COLUMN_STARTING_INDEX = getTranslation("ucmdb.view.mdf-cabinet.column-starting-index");
	private static final String NAMING_RULE = getTranslation("ucmdb.view.mdf-cabinet.naming-rule");
	private static final String PATTERN = getTranslation("ucmdb.view.mdf-cabinet.pattern");
	private static final String ROW_GREATE_THAN = getTranslation("ucmdb.view.mdf-cabinet.row");
	private static final String COLUMN_GREATE_THAN = getTranslation("ucmdb.view.mdf-cabinet.column");
	
	private H3 title;
	public TextField cabinetNameField,namePattern;
	private IntegerField rowsField,columnNumberField;
	private ComboBox<Integer> rowStartingIndex,columnStartingIndex;
	private ComboBox<PortNamingRules> namingRulesCbx;
	private VerticalLayout formLayout;
	private Mdf mdf;
	private TextField id;
	public MdfCabinetEditForm(MdfCabinetService mdfCabinetService) {
		title  = new H3();
		cabinetNameField = new TextField(CABINET_NAME);
		rowsField = new IntegerField(ROWS);
		cabinetNameField.setWidthFull();
		rowsField.setWidthFull();
		columnNumberField = new IntegerField(COLUMNS);
		columnNumberField.setWidthFull();
		rowStartingIndex = new ComboBox<Integer>(STARTING_INDEX);
		rowStartingIndex.setWidthFull();
		Integer[] index = new Integer[] {0, 1};
		columnStartingIndex = new ComboBox<Integer>(COLUMN_STARTING_INDEX);
		columnStartingIndex.setWidthFull();
		columnStartingIndex.setItems(index);
		rowStartingIndex.setItems(index);
		
		namePattern = new TextField(PATTERN);
		namePattern.setWidthFull();
		namingRulesCbx = new ComboBox<PortNamingRules>(NAMING_RULE);
		namingRulesCbx.setItems(PortNamingRules.values());
		namingRulesCbx.setWidthFull();
		
	    layoutTitle = new HorizontalLayout();
		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		
		
		//layoutTitle.add(title);
		HorizontalLayout row1 = new HorizontalLayout(cabinetNameField, rowsField);
        HorizontalLayout row2 = new HorizontalLayout(columnNumberField, rowStartingIndex);
        HorizontalLayout row3 = new HorizontalLayout(columnStartingIndex, namingRulesCbx);
        HorizontalLayout row4 = new HorizontalLayout(namePattern);
        
        row1.setWidthFull();
        row2.setWidthFull();
        row3.setWidthFull();
        row4.setWidthFull();
        
        row1.setSpacing(true);
        row2.setSpacing(true);
        row3.setSpacing(true);
        row4.setSpacing(true);
        
        formLayout = new VerticalLayout();
        formLayout.setWidthFull();
        formLayout.add(row1, row2, row3, row4);
        
        add(layoutTitle, formLayout);
		
		 id = new TextField("id");
		 id.setVisible(false);
		 binder.forField(id).bind(MdfCabinet::getId, (cabinet, value) -> {
			    if (!"".equals(value.trim()))
			        cabinet.setId(value.trim());
			});

		
	    namingRulesCbx.addValueChangeListener(event -> {
	        PortNamingRules selectedRule = event.getValue();
	        namePattern.setEnabled(selectedRule != null && selectedRule == PortNamingRules.PatternBased);
	    });

	    namePattern.setEnabled(namingRulesCbx.getValue() != null && namingRulesCbx.getValue() == PortNamingRules.PatternBased);
	    
		binder.forField(cabinetNameField).asRequired()
				
				.withValidator((value, context) -> {
				 
					try {
						 
							UcmdbServices.getInstance().getMdfCabinetService().validateCabinetName(value,this.id.getValue(),mdf.getId());
					 
					} catch (Exception msg) {
						return ValidationResult.error(msg.getMessage());
					}

					return ValidationResult.ok();

				})
				 .bind(MdfCabinet::getName, MdfCabinet::setName);

		binder.forField(rowsField)
	    .asRequired()
	    .withValidator(value -> value != null && value > 0, ROW_GREATE_THAN)
	    .bind(MdfCabinet::getRowSize, MdfCabinet::setRowSize);

		 binder.forField(columnNumberField) 
	    .asRequired()
	    .withValidator(value -> value != null && value > 0, COLUMN_GREATE_THAN)
	    .bind(MdfCabinet::getColumnSize, MdfCabinet::setColumnSize);

	    
	        binder.forField(rowStartingIndex).bind(MdfCabinet::getRowStartingIndex, (cabinet, value) -> {
				cabinet.setRowStartingIndex(value);
	        });
	        
	        binder.forField(columnStartingIndex).bind(MdfCabinet::getColumnStartingIndex, (cabinet, value) -> {
				cabinet.setColumnStartingIndex(value);
	        });
	        
	        
	        binder.forField(namingRulesCbx).bind(MdfCabinet::getNamingRule, (cabinet, value) -> {
				cabinet.setNamingRule(value);
	        });
	        
	        binder.forField(namePattern).bind(MdfCabinet::getNamingRulePattern, (cabinet, value) -> {
				if (!"".equals(value.trim()))
					cabinet.setNamingRulePattern(value.trim());
			});
		
	   

        
	}
	
	
	public void updateTitle(MdfCabinet item) {
	   
	    String newTitle = (item != null && item.getId() == null) 
	        ? NEW + " " + MDF_CABINET 
	        : EDIT + " " + MDF_CABINET;
	    
	    if (!newTitle.equals(title.getText())) {
	        title.setText(newTitle);
	    }
	    layoutTitle.add(title);
	}


	public void setMdf(Mdf mdf) {
		this.mdf=mdf ;		
	}
	
}
