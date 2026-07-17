package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.MagazineType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.service.view.InvFiberDistributionFrameMagazineService;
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

public class InvFiberDistributionFrameMagazineEditForm extends CommonEditForm<InvFiberDistributionFrameMagazine> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 932093730994080820L;

	private Odf odf;
	private OdfType odfType;
	private OdfMagazine magazine;
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String MDF_MDFMAGAZINE = getTranslation("ucmdb.view.mdf-magazine.configure");
	private static final String MAGAZINE_NAME = getTranslation("ucmdb.view.mdf-magazine.name");
	private static final String CABINET_NAME = getTranslation("ucmdb.view.mdf-cabinet.name");
	private static final String TYPE = getTranslation("ucmdb.view.mdf-magazine.type");
	private static final String IMPEDANCE = getTranslation("ucmdb.view.mdf-magazine.impedance");
	private static final String STARTING_ROW_INDEX = getTranslation("ucmdb.view.mdf-magazine.starting-row-index");
	private static final String NUMBER_OF_ROWS = getTranslation("ucmdb.view.mdf-magazine.number-of-rows");
	private static final String NUMBER_OF_COLUMNS = getTranslation("ucmdb.view.mdf-cabinet.column-number");
	private static final String STARTING_COLUMN_INDEX = getTranslation("ucmdb.view.mdf-magazine.starting-column-index");
	private static final String ROW_GREATE_THAN = getTranslation("ucmdb.view.mdf-cabinet.row");
	private static final String COLUMN_GREATE_THAN = getTranslation("ucmdb.view.mdf-cabinet.column");
	private static final String START_COLUMN_INDEX = getTranslation("ucmdb.view.mdf-cabinet.start.column.index");
	private static final String START_ROW_INDEX = getTranslation("ucmdb.view.mdf-cabinet.start.row.index");
	private static final String CONNECTOR_TYPE = getTranslation("ucmdb.view.connector.fiber-distributionframe-magazine");

	private H3 title;
	public TextField nameTextField;
	public ComboBox<OdfCabinet> mdfCabinetCombo;
	private ComboBox<MagazineType> typeCmb;
	private ComboBox<ConnectorType> connectorTypeCmb;
	private IntegerField startRowIndexTextFied, rowSizeTextFied, columnSizeTextFied, startColumnIndexTextFied;
	public Span err;
	private TextField id;
	

	public InvFiberDistributionFrameMagazineEditForm(InvFiberDistributionFrameMagazineService magazineService)throws UcmdbException {
		title = new H3();
		err = new Span();
		err.getStyle().set("color", "red");
		nameTextField = new TextField(MAGAZINE_NAME);
		nameTextField.setWidthFull();
		mdfCabinetCombo = new ComboBox<OdfCabinet>(CABINET_NAME);
		mdfCabinetCombo.setWidthFull();
		mdfCabinetCombo.setRequired(true);
		mdfCabinetCombo.setRequiredIndicatorVisible(true);
		typeCmb = new ComboBox<MagazineType>(TYPE);
		typeCmb.setWidthFull();
		typeCmb.setItems(MagazineType.values());
		connectorTypeCmb = new ComboBox<ConnectorType>(CONNECTOR_TYPE);
		connectorTypeCmb.setWidthFull();
		connectorTypeCmb.setItems(ConnectorType.values());
		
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
		HorizontalLayout row2 = new HorizontalLayout(typeCmb,connectorTypeCmb);
		HorizontalLayout row3 = new HorizontalLayout(rowSizeTextFied,startColumnIndexTextFied);
		HorizontalLayout row4 = new HorizontalLayout(startRowIndexTextFied, columnSizeTextFied);
		row1.setWidthFull();
		row1.setSpacing(true);
		row2.setWidthFull();
		row2.setSpacing(true);
		row3.setWidthFull();
		row3.setSpacing(true);
		row4.setWidthFull();
		row4.setSpacing(true);
	
		VerticalLayout formLayout = new VerticalLayout();
		formLayout.setWidthFull();
		formLayout.add(row1, row2, row3, row4);
		formLayout.add(err);
		add(layoutTitle, formLayout);

		id = new TextField("id");
		id.setVisible(false);
		binder.forField(id).bind(InvFiberDistributionFrameMagazine::getId, (magazine, value) -> {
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
					OdfCabinet cabinet = mdfCabinetCombo.getValue();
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
			OdfCabinet cabinet = event.getValue();
			if (cabinet != null) {
				// Validate startRowIndexTextFied against cabinet.getRowStartingIndex()
				if (startRowIndexTextFied.getValue() == null
						|| startRowIndexTextFied.getValue() < cabinet.getRowStartingIndex()) {
					// Show an error message or set the minimum value
					startRowIndexTextFied.setValue(cabinet.getRowStartingIndex());
				}
				// If the type is Vertical, update startColumnIndex and columnSize
				if (typeCmb.getValue() == MagazineType.Vertical) {
					startColumnIndexTextFied.setValue(cabinet.getColumnStartingIndex());
					columnSizeTextFied.setValue(cabinet.getColumnSize());
				} else {
					// For horizontal magazines, validate startColumnIndexTextFied
					if (startColumnIndexTextFied.getValue() == null
							|| startColumnIndexTextFied.getValue() < cabinet.getColumnStartingIndex()) {
						startColumnIndexTextFied.setValue(cabinet.getColumnStartingIndex());
					}
				}
			}
		});

		// Initially, the fields are hidden for vertical magazines
		columnSizeTextFied.setVisible(false);
		startColumnIndexTextFied.setVisible(false);

		mdfCabinetCombo.setItemLabelGenerator(new ItemLabelGenerator<OdfCabinet>() {

			/**
			 * 
			 */
			private static final long serialVersionUID = -1655238570002354228L;

			@Override
			public String apply(OdfCabinet item) {
				if (item == null || item.getName() == null) {
					return "";
				}
				return item.getName();
			}
		});
		/*
		 * mdfCabinetCombo.addFocusListener(listener -> { err.setVisible(false); });
		 */

		binder.forField(mdfCabinetCombo).asRequired().bind(InvFiberDistributionFrameMagazine::getOdfCabinet,
				InvFiberDistributionFrameMagazine::setOdfCabinet);

		binder.forField(typeCmb).bind(InvFiberDistributionFrameMagazine::getMagazineType, InvFiberDistributionFrameMagazine::setMagazineType);
		binder.forField(connectorTypeCmb).bind(InvFiberDistributionFrameMagazine::getConnectorType, InvFiberDistributionFrameMagazine::setConnectorType);
		
		// Remark: Add validation for startRowIndexTextFied against
		// cabinet.getRowStartingIndex()
		binder.forField(startRowIndexTextFied).asRequired().withValidator(value -> {
			OdfCabinet cabinet = mdfCabinetCombo.getValue();
			if (cabinet != null) {
				return value != null && value >= cabinet.getRowStartingIndex();
			}
			return true;
		}, START_ROW_INDEX).bind(InvFiberDistributionFrameMagazine::getStartRowIndex, InvFiberDistributionFrameMagazine::setStartRowIndex);

		binder.forField(rowSizeTextFied).asRequired()
				.withValidator(value -> value != null && value > 0, ROW_GREATE_THAN)
				.bind(InvFiberDistributionFrameMagazine::getRowSize, InvFiberDistributionFrameMagazine::setRowSize);

		// Remark: For horizontal magazines, validate startColumnIndexTextFied and
		// columnSizeTextFied
		binder.forField(startColumnIndexTextFied).withValidator(value -> {
			if (typeCmb.getValue() == MagazineType.Horizontal) {
				OdfCabinet cabinet = mdfCabinetCombo.getValue();
				if (cabinet != null) {
					return value != null && value >= cabinet.getColumnStartingIndex();
				}
				return false;
			}
			return true;
		}, START_COLUMN_INDEX).bind(InvFiberDistributionFrameMagazine::getStartColumnIndex, InvFiberDistributionFrameMagazine::setStartColumnIndex);

		binder.forField(columnSizeTextFied).asRequired().withValidator(value -> {
			if (typeCmb.getValue() == MagazineType.Horizontal) {
				return value != null && value > 0;
			}
			return true;
		}, COLUMN_GREATE_THAN).bind(InvFiberDistributionFrameMagazine::getColumnSize, InvFiberDistributionFrameMagazine::setColumnSize);

		binder.forField(nameTextField).asRequired().withValidator((value, context) -> {
			try {

				String odfId = odf.getId();
				String odfCabinetId = null;
				OdfCabinet odfCabinet = this.mdfCabinetCombo.getValue();
				if (odfCabinet != null)
					odfCabinetId = odfCabinet.getId();
				UcmdbServices.getInstance().getInvFiberDistributionFrameMagazineService().validateMagazineName(value, this.id.getValue(),odfId, odfCabinetId);

			} catch (Exception msg) {
				return ValidationResult.error(msg.getMessage());
			}

			return ValidationResult.ok();

		})

				.bind(InvFiberDistributionFrameMagazine::getName, InvFiberDistributionFrameMagazine::setName);
	}

	public void setItem(InvFiberDistributionFrameMagazine item) {

		if (item.getId() == null) {
			title.setText(NEW + " " + MDF_MDFMAGAZINE);
			layoutTitle.add(title);

		} else {
			title.setText(EDIT + " " + MDF_MDFMAGAZINE);
			layoutTitle.add(title);
		}

		mdfCabinetCombo.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().fetchOdfCabinets(item.getOdfId()));

	}

	public void setOdf(Odf odf) {
		this.odf = odf;
	}

}
