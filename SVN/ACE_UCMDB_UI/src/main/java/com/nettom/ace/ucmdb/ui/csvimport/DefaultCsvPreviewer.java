package com.nettom.ace.ucmdb.ui.csvimport;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;
import org.apache.commons.io.IOUtils;
import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;

public class DefaultCsvPreviewer extends VerticalLayout implements HasLogger {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2129360182152282873L;

	private static final String[] ACCEPTED_FILE_TYPES = { "application/csv", ".csv" };
	public static final char DEFAULT_SEPERAOR = '|';
	public static final Boolean IS_FIRST_LINE_HEADER = true;
	private static final int maxFileSizeInBytes = 15 * 1024 * 1024;

	private static final String UPLOAD_CSV_FILE = UcmdbI18NProvider.getTranslation("ucmdb.importer.upload.csv.file");
	private static final String SEPERATOR = UcmdbI18NProvider.getTranslation("ucmdb.importer.seperator");
	private static final String INCLUDE_HEADER = UcmdbI18NProvider.getTranslation("ucmdb.importer.include.header");

	private static final Collection<Character> SEPERATORS = Arrays.asList(',', '|', ';');
	
	private byte[] fileContent;
	private ComboBox<Character> separatorcombo;
	private Checkbox headerIsFirstRow;
	private List<String[]> gridEntries;
	private String[] headers = {};
	private Grid<String[]> previewGrid;
	private HorizontalLayout headSection;
	private VerticalLayout contentSection;
	protected Upload csvUpload;
    private LinkedList<Attribute> attributes;
    private MemoryBuffer memoryBuffer;
	public DefaultCsvPreviewer(LinkedList<Attribute> attributes) {
		this.attributes=attributes ;

        setAlignItems(Alignment.CENTER);
        setSizeFull();
		add(headSection());
		previewGrid=initPreview(DEFAULT_SEPERAOR, memoryBuffer.getInputStream(), IS_FIRST_LINE_HEADER);
        add(previewGrid);
	}

	protected Upload initUploadComponent(MemoryBuffer memoryBuffer, Component innerComponent) {
		if(innerComponent!=null)
		csvUpload = new Upload(memoryBuffer);
		csvUpload.setAcceptedFileTypes(ACCEPTED_FILE_TYPES);
		csvUpload.setMaxFileSize(maxFileSizeInBytes);
		csvUpload.setMaxFiles(1);
		csvUpload.setUploadButton(innerComponent);
		csvUpload.setSizeUndefined();
		csvUpload.setDropAllowed(false);
		csvUpload.setAcceptedFileTypes(
				UcmdbI18NProvider.getTranslation("ucmdb.config.import.allowedmimetypes").split(";"));
		csvUpload.addFinishedListener(e -> {

			csvUpload.setDropAllowed(false);
			initPreview(DEFAULT_SEPERAOR, memoryBuffer.getInputStream(), IS_FIRST_LINE_HEADER);

		});
		return csvUpload;
	}
	protected void disabledUploadComponent() {
		csvUpload.setDropLabel(null);
		csvUpload.setDropAllowed(false);
	}

	protected Component headSection() {

		headSection = new HorizontalLayout();

		FormLayout headerLayout = new FormLayout();
		headerLayout.setResponsiveSteps(new ResponsiveStep("0", 3, LabelsPosition.ASIDE));
		memoryBuffer = new MemoryBuffer();
		csvUpload = initUploadComponent(memoryBuffer, new Button(UPLOAD_CSV_FILE));
		csvUpload.setWidthFull(); 
		
		separatorcombo = new ComboBox<>(SEPERATOR);
		separatorcombo.setItems(SEPERATORS);
		separatorcombo.setRequired(true);
		separatorcombo.setWidthFull();
		
		headerIsFirstRow = new Checkbox();
		headerIsFirstRow.setLabel(INCLUDE_HEADER);
		headerIsFirstRow.setWidthFull();

		headerLayout.add(csvUpload,separatorcombo, headerIsFirstRow);
		headSection.add();
		headSection.setJustifyContentMode(JustifyContentMode.CENTER);
		headSection.setAlignItems(Alignment.END);
		headSection.setWidthFull();

		headerIsFirstRow.setValue(true);
		separatorcombo.setValue(DEFAULT_SEPERAOR);
        
		
		return headerLayout;
	}

	protected void initLayout() {
		removeAll();
		setSizeFull();
	}

	protected VerticalLayout finishedListener(MemoryBuffer memoryBuffer) {
		Grid<String[]> grid= initPreview(DEFAULT_SEPERAOR, memoryBuffer.getInputStream(), IS_FIRST_LINE_HEADER);
		if(contentSection==null)
			contentSection=new VerticalLayout();
		else
			contentSection.removeAll(); 
		contentSection.add(grid);
		return contentSection;
	}

	private List<String[]> fillEntries(List<String[]> entries, int longest) {

		for (String[] row : entries) {
			if (row.length != longest) {
				String[] clone = new String[longest];
				for (int i = 0; i < row.length; i++) {
					if (row[i] != null && !row[i].isEmpty())
						clone[i] = row[i];
					else
						clone[i] = "";
				}
				entries.set(entries.indexOf(row), clone);
			}
		}
		return entries;
	}

	protected Grid<String[]>  initPreview(char separator, InputStream content, Boolean headerPresence) {
		if(previewGrid==null)
			previewGrid=new Grid<String[]>();
			
		try {
			this.fileContent = IOUtils.toByteArray(content);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		
		InputStream clone1 = new ByteArrayInputStream(this.fileContent);         
			
		Reader inputStreamReader = new InputStreamReader(clone1);
		CSVParser parser = new CSVParserBuilder().withSeparator(separator).build();
		CSVReader reader = new CSVReaderBuilder(inputStreamReader).withCSVParser(parser).build();
		


		try {
			previewGrid.removeAllColumns();
			previewGrid.setItems(Arrays.asList());
			List<String[]> entries = reader.readAll();
			if (entries.size() > 0) {
				headers = entries.get(0);

				// get the longest header length :
				int longest = headers.length;
				for (String[] row : entries) {
					if (row.length > longest)
						longest = row.length;
				}

				if (headerPresence == false) {
					entries = fillEntries(entries, longest);
					headers = new String[longest];
					for (int i = 0; i < longest; i++) {
						final int columnIndex = i;
						headers[i] = getColumnName(i + 1);
						previewGrid.addColumn(str -> str[columnIndex]).setHeader(headers[i]).setKey(headers[i]);
					}
					previewGrid.setItems(entries);
				}

				else if (headerPresence == true) {
					entries = fillEntries(entries, longest);
					headers = entries.get(0);
					for (int j = 0; j < headers.length; j++) {
						final int columnIndex = j;
						headers[j] = (headers[j] != null) ? headers[j] : getColumnName(j + 1);
						previewGrid.addColumn(str -> str[columnIndex]).setHeader((headers[j])).setKey(headers[j]);
					}
					previewGrid.setItems(entries.subList(1, entries.size()));
				}

				setGridEntries(entries);
				setHeaders(headers);
				NotificationManager.showNotification (entries.size() + " Rows Successfuly parsed ", NotificationVariant.LUMO_SUCCESS);

				previewGrid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.MATERIAL_COLUMN_DIVIDERS,
						GridVariant.LUMO_WRAP_CELL_CONTENT);
				previewGrid.getColumns().forEach(column -> column.setAutoWidth(true));
				previewGrid.scrollToStart();

				
			}
			else
			{
				 

					for (Attribute attribute : attributes) {
						if (attribute.getKey() != null)
							previewGrid.addColumn(str -> str[attribute.getCol()]).setHeader(attribute.getName())
									.setKey(attribute.getKey());
						else {
						}
					}
 				
			}

		} catch (IOException | CsvException e) {
			previewGrid.addColumn(nop -> "Unable to load CSV").setHeader("Failed to import CSV file");
		} finally {
			try {
				inputStreamReader.close();
				reader.close();
			} catch (IOException e) {
				getLogger().error("Error while closing reader ", e);
			}

		}
		previewGrid.getDataProvider().refreshAll();
		return previewGrid;
	}
	private String getColumnName(int n) {
		StringBuilder result = new StringBuilder();

		while (n > 0) {
			// find the index of the next letter and concatenate the letter
			// to the solution

			// here index 0 corresponds to `A`, and 25 corresponds to `Z`
			int index = (n - 1) % 26;
			result.append((char) (index + 'A'));
			n = (n - 1) / 26;
		}

		return result.reverse().toString();
	}

	/**
	 * Revert the column header to number
	 * 
	 * @param column The column header value(A,B,C...), i.e. start from the first
	 *               column from the CSV file
	 */
	protected static int numberFromExcelColumn(String column) {
		int retVal = 0;
		String col = column.toUpperCase();
		for (int iChar = col.length() - 1; iChar >= 0; iChar--) {
			char colPiece = col.charAt(iChar);
			int colNum = colPiece - 64;
			retVal = retVal + colNum * (int) Math.pow(26, col.length() - (iChar + 1));
		}
		return retVal > 0 ? (retVal - 1) : retVal;
	}

	// Getters & Setters :

	public ComboBox<Character> getSeparatorcombo() {
		return separatorcombo;
	}

	public Checkbox getHeaderIsFirstRow() {
		return headerIsFirstRow;
	}

	public List<String[]> getGridEntries() {
		return gridEntries;
	}

	protected void setGridEntries(List<String[]> gridEntries) {
		this.gridEntries = gridEntries;
	}

	public String[] getHeaders() {
		return headers;
	}

	protected void setHeaders(String[] headers) {
		this.headers = headers;
	}

	protected VerticalLayout getAll() {
		return this;
	}

	protected HorizontalLayout getHeadSection() {
		return headSection;
	}

	protected VerticalLayout getContentSection() {
		return contentSection;
	}

	protected void setContentSection(VerticalLayout contentSection) {
		this.contentSection = contentSection;
	}

	protected Grid<String[]> getPreviewGrid() {
		return previewGrid;
	}
	
	public Upload getCsvUpload() {
		return csvUpload;
	}
	
	public byte[] getFileContent() {
		return fileContent;
	}

	public void refreshPreview() {
		initPreview(getSeparatorcombo().getValue(), memoryBuffer.getInputStream(),
				getHeaderIsFirstRow().getValue());
		
	}

	public void initGridColumns() {
		
		getPreviewGrid().removeAllColumns();
		getPreviewGrid().setItems(Stream.empty());
		getPreviewGrid().getDataProvider().refreshAll();
		for (Attribute attribute : attributes) {
			if (attribute.getKey() != null)
				getPreviewGrid().addColumn(str -> str[attribute.getCol()]).setHeader(attribute.getName())
						.setKey(attribute.getKey());
			else {
			}
		}
	}
}
