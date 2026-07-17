package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.service.network.InvMdfMagazineService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.ValidationResult;

public class MdfMagazinetEditForm extends CommonEditForm<InvMdfMagazine>{

    /**
     * 
     */
    private static final long serialVersionUID = 7227986734657473241L;
    
    private static final String NEW = getTranslation("ucmdb.views.new");
    private static final String EDIT = getTranslation("ucmdb.view.editCase");
    private static final String MDF_MDFMAGAZINE = getTranslation("ucmdb.view.mdf-magazine.configure");
    private static final String MAGAZINE_NAME = getTranslation("ucmdb.view.mdf-magazine.name");
    private static final String CABINET_NAME = getTranslation("ucmdb.view.mdf-cabinet.name");
    private static final String TYPE = getTranslation("ucmdb.view.mdf-magazine.type");
    private static final String DESCRIPTION = getTranslation("ucmdb.view.mdf-magazine.description");
    private static final String IMPEDANCE = getTranslation("ucmdb.view.mdf-magazine.impedance");
    private static final String STARTING_ROW_INDEX = getTranslation("ucmdb.view.mdf-magazine.starting-row-index");
    private static final String NUMBER_OF_ROWS = getTranslation("ucmdb.view.mdf-magazine.number-of-rows");
    private static final String NUMBER_OF_COLUMNS = getTranslation("ucmdb.view.mdf-cabinet.column-number");
    private static final String STARTING_COLUMN_INDEX = getTranslation("ucmdb.view.mdf-magazine.starting-column-index");
    private static final String ROW_GREATE_THAN = getTranslation("ucmdb.view.mdf-cabinet.row");
	private static final String COLUMN_GREATE_THAN = getTranslation("ucmdb.view.mdf-cabinet.column");
	private static final String START_COLUMN_INDEX = getTranslation("ucmdb.view.mdf-cabinet.start.column.index");
	private static final String START_ROW_INDEX = getTranslation("ucmdb.view.mdf-cabinet.start.row.index");
	
    
    
    private H3 title;
    //private MagazineType[] magazineTypes = { MagazineType.Vertical, MagazineType.Horizontal };
    public TextField nameTextField, subscriberField, impedanceField;
    public ComboBox<MdfCabinet> mdfCabinetCombo;
    private ComboBox<MagazineType> typeCmb;
    private InvMdfMagazineService invMdfMagazineService;
    private IntegerField startRowIndexTextFied, rowSizeTextFied, columnSizeTextFied, startColumnIndexTextFied;
    public Span err;
    private TextField id;
    private Mdf mdf;
    public MdfMagazinetEditForm(InvMdfMagazineService invMdfMagazineService) throws UcmdbException {
        this.invMdfMagazineService = invMdfMagazineService;
        title  = new H3();
        err = new Span();
        err.getStyle().set("color", "red");
        nameTextField = new TextField(MAGAZINE_NAME);
        nameTextField.setWidthFull();
        mdfCabinetCombo = new ComboBox<MdfCabinet>(CABINET_NAME);
        mdfCabinetCombo.setWidthFull();
        mdfCabinetCombo.setRequired(true);
        mdfCabinetCombo.setRequiredIndicatorVisible(true);
        typeCmb = new ComboBox<MagazineType>(TYPE);
        typeCmb.setWidthFull();
        typeCmb.setItems(MagazineType.values());
        subscriberField = new TextField(DESCRIPTION);
        subscriberField.setWidthFull();
        impedanceField = new TextField(IMPEDANCE);
        impedanceField.setWidthFull();
        startRowIndexTextFied = new IntegerField(STARTING_ROW_INDEX);
        startRowIndexTextFied.setWidthFull();
        rowSizeTextFied = new IntegerField(NUMBER_OF_ROWS);
        rowSizeTextFied.setWidthFull();
        columnSizeTextFied = new IntegerField(NUMBER_OF_COLUMNS);
        columnSizeTextFied.setWidthFull();
        startColumnIndexTextFied = new IntegerField(STARTING_COLUMN_INDEX);
        startColumnIndexTextFied.setWidthFull();
        
       
        layoutTitle = new HorizontalLayout();
        layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
        HorizontalLayout row1 = new HorizontalLayout(nameTextField, mdfCabinetCombo);
        HorizontalLayout row2 = new HorizontalLayout(typeCmb, subscriberField);
        HorizontalLayout row3 = new HorizontalLayout(impedanceField, startRowIndexTextFied);
        HorizontalLayout row5 = new HorizontalLayout(rowSizeTextFied);
        HorizontalLayout row4 = new HorizontalLayout(startColumnIndexTextFied, columnSizeTextFied);
        row1.setWidthFull();
        row1.setSpacing(true);
        row2.setWidthFull();
        row2.setSpacing(true);
        row3.setWidthFull();
        row3.setSpacing(true);
        row4.setWidthFull();
        row4.setSpacing(true);
        row5.setWidthFull();
        row5.setSpacing(true);
        VerticalLayout formLayout = new VerticalLayout();
        formLayout.setWidthFull();
        formLayout.add(row1, row2, row3, row4, row5);
        formLayout.add(err);
        add(layoutTitle, formLayout);
        
        id = new TextField("id");
		id.setVisible(false);
		 binder.forField(id).bind(InvMdfMagazine::getId, (magazine, value) -> {
			    if (!"".equals(value.trim()))
			        magazine.setId(value.trim());
			});
		 
        typeCmb.addValueChangeListener(event -> {
            boolean isHorizontal = event.getValue() == MagazineType.Horizontal;
            columnSizeTextFied.setVisible(isHorizontal);
            startColumnIndexTextFied.setVisible(isHorizontal);
            
            // Remark: For vertical magazines, we need to automatically set
            // startColumnIndex and columnSize based on the selected cabinet.
            if (!isHorizontal) {
                if (mdfCabinetCombo.getValue() != null) {
                    MdfCabinet cabinet = mdfCabinetCombo.getValue();
                    // Set startColumnIndex and columnSize based on the cabinet
                    startColumnIndexTextFied.setValue(cabinet.getColumnStartingIndex());
                    columnSizeTextFied.setValue(cabinet.getColumnSize());
                    // Hide the fields as they are not editable for vertical magazines
                    columnSizeTextFied.setVisible(false);
                    startColumnIndexTextFied.setVisible(false);
                }
            }
        });

        // Remark: Add a listener to mdfCabinetCombo to update starting indices
        mdfCabinetCombo.addValueChangeListener(event -> {
            MdfCabinet cabinet = event.getValue();
            if (cabinet != null) {
                // Validate startRowIndexTextFied against cabinet.getRowStartingIndex()
                if (startRowIndexTextFied.getValue() == null || startRowIndexTextFied.getValue() < cabinet.getRowStartingIndex()) {
                    // Show an error message or set the minimum value
                    startRowIndexTextFied.setValue(cabinet.getRowStartingIndex());
                }
                // If the type is Vertical, update startColumnIndex and columnSize
                if (typeCmb.getValue() == MagazineType.Vertical) {
                    startColumnIndexTextFied.setValue(cabinet.getColumnStartingIndex());
                    columnSizeTextFied.setValue(cabinet.getColumnSize());
                } else {
                    // For horizontal magazines, validate startColumnIndexTextFied
                    if (startColumnIndexTextFied.getValue() == null || startColumnIndexTextFied.getValue() < cabinet.getColumnStartingIndex()) {
                        startColumnIndexTextFied.setValue(cabinet.getColumnStartingIndex());
                    }
                }
            }
        });

        // Initially, the fields are hidden for vertical magazines
        columnSizeTextFied.setVisible(false);
        startColumnIndexTextFied.setVisible(false);

        mdfCabinetCombo.setItemLabelGenerator(new ItemLabelGenerator<MdfCabinet>() {
            
            /**
             * 
             */
            private static final long serialVersionUID = -1655238570002354228L;

            @Override
            public String apply(MdfCabinet item) {
                if(item == null || item.getName() == null) {
                    return "";
                }
                return item.getName();
            }
        });
       /*mdfCabinetCombo.addFocusListener(listener -> {
        	err.setVisible(false);
        });*/

        binder.forField(mdfCabinetCombo).asRequired()
        .bind(InvMdfMagazine::getMdfCabinet, InvMdfMagazine::setMdfCabinet);
        
        binder.forField(typeCmb).asRequired().bind(InvMdfMagazine::getMagazineType, InvMdfMagazine::setMagazineType);
    
        
        binder.forField(subscriberField).bind(InvMdfMagazine::getSubscriber, (mdfMagazine, value) -> {
            if (!"".equals(value.trim()))
                mdfMagazine.setSubscriber(value.trim());
        });
        binder.forField(impedanceField).bind(InvMdfMagazine::getImpedance, (mdfMagazine, value) -> {
            if (!"".equals(value.trim()))
                mdfMagazine.setImpedance(value.trim());
        });
        
        // Remark: Add validation for startRowIndexTextFied against cabinet.getRowStartingIndex()
        binder.forField(startRowIndexTextFied)
            .withValidator(value -> {
                MdfCabinet cabinet = mdfCabinetCombo.getValue();
                if (cabinet != null) {
                    return value != null && value >= cabinet.getRowStartingIndex();
                }
                return true;
            }, START_ROW_INDEX)
            .bind(InvMdfMagazine::getStartRowIndex, InvMdfMagazine::setStartRowIndex);
        
        binder.forField(rowSizeTextFied)
            .asRequired()
            .withValidator(value -> value != null && value > 0, ROW_GREATE_THAN)
            .bind(InvMdfMagazine::getRowSize, InvMdfMagazine::setRowSize);

        // Remark: For horizontal magazines, validate startColumnIndexTextFied and columnSizeTextFied
        binder.forField(startColumnIndexTextFied)
            .withValidator(value -> {
                if (typeCmb.getValue() == MagazineType.Horizontal) {
                    MdfCabinet cabinet = mdfCabinetCombo.getValue();
                    if (cabinet != null) {
                        return value != null && value >= cabinet.getColumnStartingIndex();
                    }
                    return false;
                }
                return true;
            }, START_COLUMN_INDEX)
            .bind(InvMdfMagazine::getStartColumnIndex, InvMdfMagazine::setStartColumnIndex);

        binder.forField(columnSizeTextFied)
        .asRequired().withValidator(value -> {
                if (typeCmb.getValue() == MagazineType.Horizontal) {
                    return value != null && value > 0;
                }
                return true;
            }, COLUMN_GREATE_THAN)
            .bind(InvMdfMagazine::getColumnSize, InvMdfMagazine::setColumnSize);
        
        
        binder.forField(nameTextField)
		.asRequired().withValidator((value, context) -> {
			try {
				
				String mdfId = mdf.getId();
				String mdfCabinetId = null ;
				MdfCabinet mdfCabinet=this.mdfCabinetCombo.getValue() ;
				if(mdfCabinet !=null)
					mdfCabinetId=mdfCabinet.getId(); 
				UcmdbServices.getInstance().getInvMdfMagazineService().validateMagazineName(value,this.id.getValue(),mdfId,mdfCabinetId);

			} catch (Exception msg) {
				return ValidationResult.error(msg.getMessage());
			}

			return ValidationResult.ok();

		})
						 
		.bind(InvMdfMagazine::getName, InvMdfMagazine::setName);
    }


    public void setItem(InvMdfMagazine item) {
        
        if (item.getId() == null) {
            title.setText(NEW + " " + MDF_MDFMAGAZINE);
            layoutTitle.add(title);
            
        } else {
            title.setText(EDIT + " " + MDF_MDFMAGAZINE);
            layoutTitle.add(title);
        }
       
        mdfCabinetCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchMdfCabinets(item.getNodeId()));
        
        
    }

    public void setMdf(Mdf mdf) {
		this.mdf=mdf ;		
	}

    
}
