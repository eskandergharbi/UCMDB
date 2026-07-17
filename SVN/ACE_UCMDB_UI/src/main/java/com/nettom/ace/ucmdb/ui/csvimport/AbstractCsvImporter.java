package com.nettom.ace.ucmdb.ui.csvimport;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractCsvLayout;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;

public abstract class AbstractCsvImporter<E> extends UcmdbAbstractCsvLayout {

	private static final long serialVersionUID = -3400119871764256575L;
	private static final String INCLUDE_HEADER = UcmdbI18NProvider.getTranslation("ucmdb.importer.include.header");

	private final String newLine = System.lineSeparator();
	private final List<String> allowedMimeTypesNames = Arrays
			.asList(UcmdbI18NProvider.getTranslation("ucmdb.config.import.allowedmimetypesnames").split(";"));

	private DefaultCsvPreviewer csvPreviewer;
	private VerticalLayout contentLayout;
	private VerticalLayout propertiesMapLayout;
	private Checkbox headerIsFirstRow;
	private VerticalLayout errorLogs;
	private final List<TextField> previewFields = new ArrayList<>();
	private Map<String, String> matchedProperties;
	LinkedHashMap<String, ComboBox<String>> propertiesCombobox;
	private ComboBox<String> fromCol;
	private ComboBox<String> toCol;
	private ComboBox<String> relationType;

	private List<String> attributes;
	protected boolean falseColumnAffectation = false;
	protected String[] valueTab = null;
	public String nodeType;
	public Category category;
	private List<E> importedData;
	public String commandId;

	public AbstractCsvImporter(String nodeType) {
		this.nodeType = nodeType;
		attributes = new ArrayList<>();
		attributes = getAttributes().stream().map(el -> el.getPropertyName()).collect(Collectors.toList());
		errorLogs = new VerticalLayout();
		propertiesCombobox = new LinkedHashMap<String, ComboBox<String>>();
		init();
		setWidthFull();
		importedData = new ArrayList<>();
	}

	public AbstractCsvImporter(String nodeType,Category category) {
		this.nodeType = nodeType;
		this.category = category;
		attributes = new ArrayList<>();
		attributes = getAttributes().stream().map(el -> el.getPropertyName()).collect(Collectors.toList());
		errorLogs = new VerticalLayout();
		propertiesCombobox = new LinkedHashMap<String, ComboBox<String>>();
		init();
		setWidthFull();
		importedData = new ArrayList<>();
	}
	
	public AbstractCsvImporter(String nodeType,Category category,String commandId) {
		this.nodeType = nodeType;
		this.category = category;
		this.commandId = commandId;
		attributes = new ArrayList<>();
		attributes = getAttributes().stream().map(el -> el.getPropertyName()).collect(Collectors.toList());
		errorLogs = new VerticalLayout();
		propertiesCombobox = new LinkedHashMap<String, ComboBox<String>>();
		init();
		setWidthFull();
		importedData = new ArrayList<>();
	}


	private void init() {

		mainLayout = new VerticalLayout();
		csvPreviewer = new DefaultCsvPreviewer(getAttributes());
		csvPreviewer.setHeightFull();
		csvPreviewer.getCsvUpload().addFileRejectedListener(listener -> {
			StringBuffer alledAsString = new StringBuffer();
			for (String mimeType : allowedMimeTypesNames)
				alledAsString.append(mimeType + " - " + System.lineSeparator());
			String description = "The specified file type is not allowed!" + newLine + "Allowed File Types are: "
					+ alledAsString.toString();
			showErrorNotification("File Import", description);
		});

		csvPreviewer.getCsvUpload().addFinishedListener(e -> {

			csvPreviewer.getCsvUpload().setDropAllowed(false);
			buildUI();

		});

		buildUI();
	}

	private void showErrorNotification(String string, String description) {
		NotificationManager.showErrorNotification(string, description);

	}

	private void buildUI() {
		removeAll();
		mainLayout.removeAll();
		mainLayout = new VerticalLayout();
		mainLayout.setSizeFull();
		setSizeFull();
		this.contentLayout = csvPreviewer;
		VerticalLayout propertiesLayout = initPropreties();
		propertiesLayout.getElement().getStyle().set("overflow", "auto");
		contentLayout.setHeight("50%");
		contentLayout.setWidthFull();
		propertiesLayout.getStyle().set("border", "2px solid #E6EAEE");
		contentLayout.setFlexGrow(0, mainLayout);

		setContent(contentLayout, propertiesLayout);
		getSeparatorcombo().addValueChangeListener(listener -> {
			csvPreviewer.refreshPreview();
			refreshCombos();
		});

		getHeaderIsFirstRow().addValueChangeListener(listener -> {
			csvPreviewer.refreshPreview();
			refreshCombos();
		});
	}

	public Checkbox getHeaderIsFirstRow() {
		return csvPreviewer.getHeaderIsFirstRow();
	}

	public ComboBox<Character> getSeparatorcombo() {
		return csvPreviewer.getSeparatorcombo();
	}

	void refreshUI(MemoryBuffer memoryBuffer) {

	}
	
	String[] firstRowValues = null;
	private VerticalLayout initPropreties() {
	    propertiesMapLayout = new VerticalLayout();
	    propertiesMapLayout.setPadding(false);
	    propertiesMapLayout.setSpacing(true);

	    String[] comboOptions = csvPreviewer.getHeaders();
	    propertiesMapLayout.removeAll();

	    if (csvPreviewer.getGridEntries() != null && !csvPreviewer.getGridEntries().isEmpty() && 
	        csvPreviewer.getGridEntries().size() > 1) {
	        firstRowValues = csvPreviewer.getGridEntries().get(1);
	    }

	    for (final Attribute attribute : getAttributes()) {
	        Label label = new Label(attribute.getName());
	        label.setWidth("150px");

	        ComboBox<String> correspondingColumn = new ComboBox<String>();
	        correspondingColumn.setItems(comboOptions);
	        correspondingColumn.setWidth("200px"); 
	        propertiesCombobox.put(attribute.getName(), correspondingColumn);
	        
	        final TextField firstRowValueField = new TextField();
	        firstRowValueField.setReadOnly(true);
	        firstRowValueField.setWidth("250px");
	        
	        correspondingColumn.addValueChangeListener(event -> {
	            String selectedColumnName = event.getValue();
	            if (selectedColumnName != null && firstRowValues != null) {
	                for (int i = 0; i < comboOptions.length; i++) {
	                    if (comboOptions[i].equals(selectedColumnName)) {
	                        if (i < firstRowValues.length) {
	                            firstRowValueField.setValue(firstRowValues[i]);
	                            attribute.setCol(i);
	                        } else {
	                            firstRowValueField.setValue("");
	                        }
	                        break;
	                    }
	                }
	            } else {
	                firstRowValueField.setValue("");
	            }
	        });
	        
	        HorizontalLayout columnSelectionLayout = new HorizontalLayout();
	        columnSelectionLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
	        columnSelectionLayout.add(label, correspondingColumn, firstRowValueField);
	        propertiesMapLayout.add(columnSelectionLayout);
	    }

	    return propertiesMapLayout;
	}


	private List<Integer> mapAttributesToColumns(List<String> selectedValues, String[] headers) {
		List<Integer> indexes = new ArrayList<>();
		for (String selected : selectedValues) {
			int prime = 0;
			for (int i = 0; i < headers.length; i++) {
				if (headers[i].replace("\uFEFF", "").trim().toLowerCase().equalsIgnoreCase(selected.trim().toLowerCase())) {
					indexes.add(i);
					prime++;
				}
			}
			if (prime == 0)
				indexes.add(null);
		}
		return indexes;
	}

	private void generate() {

		if (getCombosValues() == null) {
			showWarningNotification("Message", UcmdbI18NProvider.getTranslation("ucmdb.import.required.column"));
			return;
		}

		ConfirmDialog confirmation = new ConfirmDialog();
		confirmation.setCancelable(true);
		confirmation.setHeader("Confirmation");
		confirmation
				.setText(new Div(new Text(UcmdbI18NProvider.getTranslation("ucmdb.panel.import.confirmation",nodeType.toLowerCase()) + "   "),
						VaadinIcon.QUESTION_CIRCLE_O.create()));
		confirmation.addConfirmListener(listener -> {
			prepareData();
			getImportedData();
			executeImport();
			if (errorLogs.getComponentCount() > 0) {
				ConfirmDialog error = new ConfirmDialog();
				error.setSizeFull();
				error.setWidth("500px");
				error.add(new H4(UcmdbI18NProvider.getTranslation("ucmdb.panel.import.invalid.data")), errorLogs);
				error.setCancelable(false);
				error.setConfirmText("Close");
				error.open();
				showInformationNotification("Imported  Successfully, with Errors", "");
			} else {
				NotificationManager.autoCloseableSuccessNotification ("Imported Successfully.", 5000);

			}
		});
		confirmation.open();
	}

	private void showInformationNotification(String string, String string2) {
		NotificationManager.showInformationNotification(string, string2);

	}

	private void showWarningNotification(String title, String translation) {
		NotificationManager.removeAll();
		NotificationManager.showWarningNotification(title, translation);
	}

	protected abstract void executeImport();

	@Override
	public HorizontalLayout addTitleBar() {
		HorizontalLayout titleBar = super.addTitleBar();

		headerIsFirstRow = new Checkbox();
		headerIsFirstRow.setLabel(INCLUDE_HEADER);
		headerIsFirstRow.setWidthFull();

		HorizontalLayout buttonLayout = new HorizontalLayout();
		buttonLayout.setSpacing(true);
		buttonLayout.setAlignItems(Alignment.CENTER);
		buttonLayout.setJustifyContentMode(JustifyContentMode.END);
		buttonLayout.setWidthFull();

		Button importButton = new Button(UcmdbI18NProvider.getTranslation("ucmdb.menu.import.import.tonep"));
		importButton.setIcon(new Image("img/import.png", "import"));
		importButton.addClickListener(listener -> {
			generate();
		});

		Button clearButton = new Button(UcmdbI18NProvider.getTranslation("ucmdb.menu.import.clear"));
		clearButton.setIcon(new Image("img/clear.png", "clear"));
		clearButton.addClickListener(listener -> {
			initGridColumns();
			refreshCombos();
		});

		Button autoButton = new Button(UcmdbI18NProvider.getTranslation("ucmdb.menu.import.auto.detect"));
		autoButton.setIcon(new Image("img/auto_detect.png", "auto detect"));
		autoButton.addClickListener(listener -> {
			mapPropertiesValue();
		});

		buttonLayout.add(importButton, clearButton, autoButton);

		titleBar.add(buttonLayout);
		titleBar.setJustifyContentMode(JustifyContentMode.BETWEEN);
		return titleBar;
	}

	private void initGridColumns() {
		csvPreviewer.initGridColumns();
	}

	protected void mapPropertiesValue() {
	    String[] head = csvPreviewer.getHeaders();
	    List<Integer> indexes = mapAttributesToColumns(
	            getAttributes().stream().map(el -> el.getName()).collect(Collectors.toList()), head);
	    autoMapAttrToCol(indexes);

	    propertiesMapLayout.removeAll();

	    if (csvPreviewer.getGridEntries() != null && !csvPreviewer.getGridEntries().isEmpty() && 
	        csvPreviewer.getGridEntries().size() > 1) {
	        firstRowValues = csvPreviewer.getGridEntries().get(1);
	    }

	    for (Attribute attribute : getAttributes()) {
	        Label label = new Label(attribute.getName());
	        label.setWidth("150px"); // Fixed width for labels
	        
	        ComboBox<String> correspondingColumn = propertiesCombobox.get(attribute.getName());
	        if (correspondingColumn == null) {
	            correspondingColumn = new ComboBox<String>();
	            correspondingColumn.setItems(head);
	            propertiesCombobox.put(attribute.getName(), correspondingColumn);
	        }
	        
	        final TextField firstRowValueField = new TextField();
	        firstRowValueField.setReadOnly(true);
	        firstRowValueField.setWidth("250px");
	        
	        String selectedColumnName = correspondingColumn.getValue();
	        if (selectedColumnName != null && firstRowValues != null) {
	            for (int i = 0; i < head.length; i++) {
	                if (head[i].equals(selectedColumnName)) {
	                    if (i < firstRowValues.length) {
	                        firstRowValueField.setValue(firstRowValues[i]);
	                    }
	                    break;
	                }
	            }
	        }
	        
	        correspondingColumn.addValueChangeListener(event -> {
	            String selected = event.getValue();
	            if (selected != null && firstRowValues != null) {
	                for (int i = 0; i < head.length; i++) {
	                    if (head[i].equals(selected)) {
	                        if (i < firstRowValues.length) {
	                            firstRowValueField.setValue(firstRowValues[i]);
	                            attribute.setCol(i);
	                        } else {
	                            firstRowValueField.setValue("");
	                        }
	                        break;
	                    }
	                }
	            } else {
	                firstRowValueField.setValue("");
	            }
	        });
	        
	        HorizontalLayout columnSelectionLayout = new HorizontalLayout();
	        columnSelectionLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
	        columnSelectionLayout.add(label, correspondingColumn, firstRowValueField);
	        propertiesMapLayout.add(columnSelectionLayout);
	    }
	}

	public void autoMapAttrToCol(List<Integer> indexes) {
	    String[] head = csvPreviewer.getHeaders();
	    if (getHeaderIsFirstRow().getValue() == true) {
	        List<String> attributeNames = getAttributes().stream()
	            .map(attr -> attr.getName())
	            .collect(Collectors.toList());
	            
	        for (int i = 0; i < attributeNames.size() && i < indexes.size(); i++) {
	            String attributeName = attributeNames.get(i);
	            Integer columnIndex = indexes.get(i);
	            
	            if (columnIndex != null && columnIndex < head.length) {
	                ComboBox<String> combo = propertiesCombobox.get(attributeName);
	                if (combo != null) {
	                    combo.setItems(head);
	                    combo.setValue(head[columnIndex]);
	                    combo.getDataProvider().refreshAll();
	                    
	                    getAttributes().get(i).setCol(columnIndex);
	                }
	            }
	        }
		} else if (getHeaderIsFirstRow().getValue() == false) {
			// String[] head = getHeaders(); // represents : A - B - C - D - E etc....
			String[] subHead = csvPreviewer.getGridEntries().get(0); // represents : From Col - name - email etc....
			Map<String, String> data = new HashMap<String, String>();
			for (int i = 0; i < subHead.length; i++) {
				data.put(subHead[i], head[i]);
			}
			List<Integer> indexes2 = mapAttributesToColumns(attributes, subHead);
			fromCol.setValue((indexes2.get(0) != null) ? data.get(subHead[indexes2.get(0)]) : "");
			fromCol.getDataProvider().refreshAll();
			toCol.setValue((indexes2.get(1) != null) ? data.get(subHead[indexes2.get(1)]) : "");
			toCol.getDataProvider().refreshAll();
			relationType.setValue((indexes2.get(2) != null) ? data.get(subHead[indexes2.get(2)]) : "");
			relationType.getDataProvider().refreshAll();
		}
	}

	private void refreshCombos() {
	    String[] headers = csvPreviewer.getHeaders();
	    
	    if (csvPreviewer.getGridEntries() != null && !csvPreviewer.getGridEntries().isEmpty() && 
	        csvPreviewer.getGridEntries().size() > 1) {
	        firstRowValues = csvPreviewer.getGridEntries().get(1);
	    }
	    
	    for (Map.Entry<String, ComboBox<String>> entry : propertiesCombobox.entrySet()) {
	        ComboBox<String> attributeCombo = entry.getValue();
	        String currentValue = attributeCombo.getValue();
	        
	        attributeCombo.clear();
	        attributeCombo.setItems(headers);
	        
	        if (currentValue != null) {
	            attributeCombo.setValue(currentValue);
	            
	            if (attributeCombo.getParent().isPresent()) {
	                HorizontalLayout parent = (HorizontalLayout) attributeCombo.getParent().get();
	                
	                for (int i = 0; i < parent.getComponentCount(); i++) {
	                    Component component = parent.getComponentAt(i);
	                    if (component instanceof TextField) {
	                        TextField textField = (TextField) component;
	                        
	                        for (int j = 0; j < headers.length; j++) {
	                            if (headers[j].equals(currentValue) && firstRowValues != null && j < firstRowValues.length) {
	                                textField.setValue(firstRowValues[j]);
	                                break;
	                            }
	                        }
	                        break;
	                    }
	                }
	            }
	        }
	        
	        attributeCombo.getDataProvider().refreshAll();
	    }
	}

	private List<String> getCombosValues() {

		List<String> values = new ArrayList<>();

		for (ComboBox<String> attribute : propertiesCombobox.values()) {
			if (attribute.getValue() == null)
				return null;
			values.add(attribute.getValue());
		}

		return values;
	}

	public abstract String getTitle();

	protected void prepareData() {
		List<String[]> gridData = csvPreviewer.getGridEntries();

		if (getHeaderIsFirstRow().getValue()) {
			gridData.remove(0);
		}
		for (int i = 0; i < gridData.size(); i++) {
			line(gridData.get(i), i);
		}
	}

	protected abstract Class getEntityClass();

	public List<E> getImportedData() {
		return importedData;
	}

	protected void setImportedData(List<E> importedData) {
		this.importedData = importedData;
	}

	protected void addToImportedData(E item) {
		if (this.importedData == null)
			this.importedData = new ArrayList<E>();
		this.importedData.add(item);
	}

	public void line(String[] _cols, int _lineNumber) {

		if (_lineNumber == 1)
			checkColumnForAttribute();

		if (falseColumnAffectation)
			return;

		if (_lineNumber == 1 && !getHeaderIsFirstRow().getValue())
			return;

		valueTab = new String[getAttributes().size()];
		for (int i = 0; i < getAttributes().size(); i++) {
			Attribute attrib = getAttributes().get(i);
			try {
				valueTab[i] = _cols[attrib.getCol()];
			} catch (Exception e) {
				errorLogs.add(UcmdbI18NProvider.getTranslation("ucmdb.exception.missingdata.line.noColumn.affected",
						_lineNumber, attrib.getName()));
				valueTab[i] = "";
			}

		}
	}

	public void checkColumnForAttribute() {

		falseColumnAffectation = false;
		if (getAttributes() == null) // attribute might come null from authoimport
			return;
		for (Attribute attrib : getAttributes()) {
			boolean ok = true;
			try {
				int value = attrib.getCol();
				if (value == -1)
					ok = false;
			} catch (Exception e) {
				ok = false;
				getLogger().error("Error while checkColumnForAttribute : ", e);
			}
			if (!ok) {
				falseColumnAffectation = true;
				errorLogs.add(UcmdbI18NProvider
						.getTranslation("ucmdb.exception.missingdata.noColumn.affected.parameter", attrib.getName()));
			}

		}
	}

	public abstract LinkedList<Attribute> getAttributes();

	public byte[] getFileContent() {
		return csvPreviewer.getFileContent();
	}

	public String getSelectedVersionId() {
		return UcmdbConstantUtils.getSelectedVersionId();
	}

}