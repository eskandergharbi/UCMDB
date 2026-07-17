package com.nettom.ace.ucmdb.ui.explorer;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;

import org.slf4j.LoggerFactory;

import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.vaadin.flow.component.grid.Grid;



public class UcmdbCSVFileBuilder <T> extends UcmdbFileBuilder<T> {

	private FileWriter writer;
	private int rowNr;
	private int colNr;
	private Supplier<String> separatorValue;
	
	public UcmdbCSVFileBuilder(Grid<T> grid) {
		this(grid, () -> ",");
	}
	
	public UcmdbCSVFileBuilder(Grid<T> grid, Supplier<String> separatorValue) {
		super(grid);
		this.separatorValue = separatorValue;
	}
	
	public UcmdbCSVFileBuilder(Supplier<Grid<T>> grid) {
		this(grid, () -> ",");
	}
	
	public UcmdbCSVFileBuilder(Supplier<Grid<T>> grid, Supplier<String> separatorValue) {
		super(grid);
		this.separatorValue = separatorValue;
	}
	
	@Override
	protected void resetContent() {
		super.resetContent();
		try
		{
			colNr = 0;
			rowNr = 0;
			writer = new FileWriter(file);
		}
		catch(IOException e)
		{
			throw new UcmdbExporterException("Unable to reset content", e);
		}
	}
	
	@Override
	protected void buildCell(Object value) {
		try
		{
			writer.append(formatValue(value));
		}
		catch(IOException e)
		{
			LoggerFactory.getLogger(this.getClass()).error("Error building cell " + value, e);
		}
	}
	
	
	private String formatValue(Object value) {
		if(value == null || value.toString().isEmpty())
			return "";
		
		String v = value.toString();
		String sep = separatorValue.get();
			
		//Fields that contain line breaks must begin and end with double quotes 
		// will replace line breaks by space.
		v = v.replaceAll("\\R", " ");
		
		//Double quotes within values are represented by two contiguous double quotes
		//fields that contain separator must begin and end with double quotes.
		if (v.contains(sep) || v.contains("\"") || v.contains("'")) {
			v = v.replaceAll("[\\\"]", "\"\"");
	        v = "\"" + v + "\"";
	    }		
		
		if(value instanceof LocalDateTime) {
			LocalDateTime dateTime = (LocalDateTime) value;
			DateTimeFormatter formatter = 
		                DateTimeFormatter.ofPattern(UcmdbConstantUtils.getChoiceOfDateFormat());
			String formatted = dateTime.format(formatter);
			
			return formatted;
		}
		
		if(value instanceof LocalDate) {
			LocalDate dateTime = (LocalDate) value;
			DateTimeFormatter formatter = 
		                DateTimeFormatter.ofPattern(UcmdbConstantUtils.getChoiceOfDateFormat());
			String formatted = dateTime.format(formatter);
			
			return formatted;
		}
		return v;
	}
	
	@Override
	protected String getFileExtension() {
		return ".csv";
	}
	
	@Override
	protected void writeToFile() {
		try
		{
			writer.flush();
		}
		catch(IOException e)
		{
			throw new UcmdbExporterException("Failed to write to file", e);
		}
		finally
		{
			cleanupResource();
		}
	}
	
	private void cleanupResource() {
		try
		{
			if(writer != null)
			{
				writer.close();
			}
		}
		catch(IOException e)
		{
			LoggerFactory.getLogger(this.getClass()).error("Unable to close the writer for CSV file", e);
		}
	}
	
	@Override
	protected void onNewRow() {
		if(rowNr > 0)
		{
			try
			{
				writer.append("\n");
			}
			catch(IOException e)
			{
				throw new UcmdbExporterException("Unable to create a new line", e);
			}
		}
		rowNr++;
		colNr = 0;
	}
	
	@Override
	protected void onNewCell() {
		if(colNr > 0 && colNr < getNumberOfColumns())
		{
			try
			{
				writer.append(separatorValue.get());
			}
			catch(IOException e)
			{
				throw new UcmdbExporterException("Unable to create a new cell", e);
			}
		}
		colNr++;
	}
	
	@Override
	protected void buildColumnHeaderCell(String header) {
		try
		{
			writer.append(header);
		}
		catch(IOException e)
		{
			throw new UcmdbExporterException("Unable to build a header cell", e);
		}
	}

}
