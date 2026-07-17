package com.nettom.ace.ucmdb.domain.model.npt;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ReportTableModel implements Serializable,Iterable<Object[]> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private ReportColumn[] reportColumns;
	private Map<String, ReportColumn> columnHash;
	protected Object[][] values;
	private boolean empty;
	private boolean sorted;
	private String key;
	private String reportName;	
	private ReportType reportType;
	private String description;
	private boolean filterBarVisible;
	private boolean tableEditable;
	private boolean showButtonsBar = false;
	private boolean multiSelect = false;
	private boolean sortable = false;
	private boolean importable = false;	
	private int countOfHiddenColumns = 0;
	
	public ReportTableModel(ReportColumn[] columns, Object[][] values, boolean empty) {
		super();
		this.reportColumns = columns;
		this.values = values;
		this.empty = empty;
		this.sorted = true;
		doIndexColumns();
	}
	
	/**
	 * Using this Constructor you have to guarantee that the hidden columns are the last countOfHiddenColumns columns in data.
	 * @param columns
	 * @param values
	 * @param empty
	 * @param countOfHiddenColumns
	 */
	public ReportTableModel(ReportColumn[] columns, Object[][] values, boolean empty, int countOfHiddenColumns) {
		this(columns, values, empty);
		this.countOfHiddenColumns = countOfHiddenColumns;
		doIndexColumns();
	}
	
	/**
	 * @param columns
	 * @param values
	 * @param empty
	 */
	@Deprecated
	public ReportTableModel(Object[] columnsValues, Object[][] values, boolean empty) {
		
		super();
		
		this.reportColumns = new ReportColumn[columnsValues.length-countOfHiddenColumns];
		
		for (int i = 0; i < columnsValues.length-countOfHiddenColumns; i++)
			reportColumns[i] = new ReportColumn(columnsValues[i]);
		
		this.values = values;
		this.empty = empty;
		this.sorted = true;
		doIndexColumns();
	}
	
	public ReportTableModel(Object[] columnsValues, @SuppressWarnings("rawtypes") Class[] columnsTypes, Object[][] values, boolean empty) {
		
		this(columnsValues, values, empty);
		
		for (int i = 0; i < columnsTypes.length-countOfHiddenColumns; i++)
		{
			if(i < reportColumns.length-countOfHiddenColumns)
			{
				ReportColumn reportColumn = reportColumns[i];
				if(reportColumn != null)
					reportColumn.setColumnType(columnsTypes[i]);
			}
		}
		doIndexColumns();
	}
	
	/**
	 * The copy constructor, it refers to same values and columns and doesn't
	 * clone the arrays or allocate new memory, to be used just for inheritance
	 * @param reportTableModel the reportTableModel object to copy
	 */
	
	protected ReportTableModel(ReportTableModel reportTableModel) {
		reportColumns = reportTableModel.reportColumns;
		values = reportTableModel.values;
		empty = reportTableModel.empty;
		sorted = reportTableModel.sorted;
		key = reportTableModel.key;
		reportName = reportTableModel.reportName;	
		reportType = reportTableModel.reportType;
		description = reportTableModel.description;
		filterBarVisible = reportTableModel.filterBarVisible;
		tableEditable = reportTableModel.tableEditable;
		showButtonsBar = reportTableModel.showButtonsBar;
		multiSelect = reportTableModel.multiSelect;
		sortable = reportTableModel.sortable;
		importable = reportTableModel.importable;	
		isIndexed = reportTableModel.isIndexed;
		intValues = reportTableModel.intValues;
		intToObject = reportTableModel.intToObject;	
		countOfHiddenColumns = reportTableModel.countOfHiddenColumns;
		doIndexColumns();
	}
	
	private void doIndexColumns() {
		if(reportColumns != null) {
			columnHash = ReportColumn.doIndexColumnsByKey(reportColumns);
		}
	}
	public Object[] getColumns() {
		
		Object[] columns = new Object[reportColumns.length-countOfHiddenColumns];
		
		for (int i = 0; i < reportColumns.length-countOfHiddenColumns; i++)
			columns[i] = reportColumns[i].getColumn();
		
		return columns;
	}
	
	public int getVisibleColumnCount(){
		return reportColumns.length -countOfHiddenColumns;
	}
	
	public ReportColumn[] getReportColumns() {
		return reportColumns;
	}
	
	public Object[][] getValues() {
		if(isIndexed)
			throw new RuntimeException("Should not access the overall values (getter) for an indexed ReportTableModel.");
		return values;
	}
	
	public Class<?> getColumnType(int columnIndex) {
		
		if(reportColumns != null && reportColumns.length-countOfHiddenColumns > columnIndex)
		{
			ReportColumn reportColumn = reportColumns[columnIndex];
			if(reportColumn != null && reportColumn.getColumnType() != null)
				return reportColumn.getColumnType();
		}
		
		return String.class;
	}
	
	public ReportColumn getColumn(String key) {
		return columnHash.get(key);
	}
	
	public Class<?>[] getColumnsTypes() {
		
		Class<?>[] types = new Class<?>[getReportColumns().length];
		
		for(int i=0; i< types.length; i++){
			types[i] = getReportColumns()[i].getColumnType();
		}
		
		return types;
	}
	
	public boolean isEmpty() {
		return empty;
	}
	
	public void setEmpty(boolean empty) {
		this.empty = empty;
	}
	
	public boolean isSorted() {
		return sorted;
	}
	
	public void setSorted(boolean sorted) {
		this.sorted = sorted;
	}
	
	public boolean isFilterBarVisible() {
		return filterBarVisible;
	}

	public void setFilterBarVisible(boolean filterBarVisible) {
		this.filterBarVisible = filterBarVisible;
	}
	
	public boolean isTableEditable() {
		return tableEditable;
	}

	public void setTableEditable(boolean tableEditable) {
		this.tableEditable = tableEditable;
	}

	public boolean isShowButtonsBar() {
		return showButtonsBar;
	}

	public void setShowButtonsBar(boolean showButtonsBar) {
		this.showButtonsBar = showButtonsBar;
	}
	
	public boolean isMultiSelect() {
		return multiSelect;
	}

	public void setMultiSelect(boolean multiSelect) {
		this.multiSelect = multiSelect;
	}
	
	public boolean isImportable() {
		return importable;
	}
	public void setImportable(boolean importable) {
		this.importable = importable;
	}
	public boolean isSortable() {
		return sortable;
	}

	public void setSortable(boolean sortable) {
		this.sortable = sortable;
	}

	public int size() {
		if(isIndexed)
			return intValues.length;
		if(values == null)
			return 0;
		return values.length;
	}
	
	class InternalIterator implements Iterator<Object[]> {
		
		int index = 0;
		
		@Override
		public boolean hasNext() {
			return values != null && index < values.length;
		}
		
		@Override
		public Object[] next() {
			return values[index++];
		}
		
		@Override
		public void remove() {
			
		}
		
	}
	
	@Override
	public Iterator<Object[]> iterator() {
		if(isIndexed)
			throw new RuntimeException("Should not use the iterator for an indexed ReportTableModel.");		
		return new InternalIterator();
	}
	
	public void append(ReportTableModel reportTableModel) {
		if(reportTableModel == null || reportTableModel.size() == 0)
			return;
		if(isIndexed)
			throw new RuntimeException("Should not use the append method for an indexed ReportTableModel.");
		Object[][] newValues = new Object[size() + reportTableModel.size()][];
		int k = 0;
		for(Object[] val : this) {
			newValues[k++] = val;
		}
		for(Object[] val : reportTableModel) {
			newValues[k++] = val;
		}
		values = newValues;
	}
	
	public void clear() {
		values = null;
		intValues = null;
		intToObject = null;
	}
	
	// !================================================= ! //
	// ! Section for optimization of the ReportTableModel ! //
	// ! The idea is about an indexing of the data values ! //
	// !================================================= ! //
	
	private boolean isIndexed = false;
	private int[][] intValues;
	private HashMap<Integer, Object> intToObject;
	
	public boolean isIndexed() {
		return isIndexed;
	}
	
	public void performIndexing() {
		if(isIndexed) {
			throw new RuntimeException("ReportTableModel already indexed.");
		}

		HashMap<Object, Integer> objectToInt = new HashMap<Object, Integer>();
		intToObject = new HashMap<Integer, Object>();
		
		int k = 1;
		int rowNb = 0;
		int colNb = 0;
		
		intValues = new int[values.length][];
		
		for(Object[] row : values) {
			intValues[rowNb] = new int[row.length];
			for(Object value : row) {
				doElementIndexing(objectToInt, value, k++, rowNb, colNb);
				colNb++;
			}
			rowNb++;
			colNb = 0;
		}
		values = null;
		isIndexed = true;
	}

	private void doElementIndexing(HashMap<Object, Integer> objectToInt, Object value, int k, int rowNb, int colNb) {
		if(!objectToInt.containsKey(value)) {
			objectToInt.put(value, k);
			intToObject.put(k, value);
		}
		intValues[rowNb][colNb] = getObjectIndex(objectToInt, value);
	}

	private int getObjectIndex(HashMap<Object, Integer> objectToInt, Object value) {
		if(value != null)
			return objectToInt.get(value);
		return 0;
	}
	
	public Object getValueAt(int row, int col) {
		if(isIndexed) {
			int intValue = intValues[row][col];
			if(intValue == 0)
				return null;
			Object res = intToObject.get(intValue);
			return res;
		}
		return values[row][col];
	}
	public Object[] getRowAt(int rowIndex) {
		Object[] row = new Object[reportColumns.length];
		for (int i=0; i<reportColumns.length ; i++){
			row[i]= getValueAt(rowIndex, i); 
		}
		return row;
	}
	
	public ReportTableModel getOneRowModel(int rowIndex){
		Object[][] rows = new Object[1][this.getReportColumns().length];
		rows[0]=this.getRowAt(rowIndex);
		return  new ReportTableModel(this.getReportColumns(), rows,false);
	}
	
	public ReportTableModel copyAndAppendColumn(ReportColumn column) {
		int colSize = reportColumns.length;
		int newColIndex = colSize;
		int newColSize = colSize + 1;
		ReportColumn[] columns = new ReportColumn[newColSize];
		for (int i=0;i<reportColumns.length;i++) {
			columns[i]=reportColumns[i];
		}
		columns[newColIndex] = column;
		Object[][] newValues = null;
		if(values != null) {
			newValues = new Object[values.length][newColSize];
			for(int row = 0; row < values.length; row++) {
				for(int col = 0; col < colSize; col++) {
					newValues[row][col] = values[row][col];
				}
				newValues[row][newColIndex] = "";
			}
		}
		ReportTableModel res = new ReportTableModel(columns, newValues, empty);
		return res;
	}

	public boolean isEmptyValues() {
		if(values == null || values.length == 0)
			return true;
		return false;
	}
	
	public byte[] toCsvByteArray(List<String> attributeKeys, String separator,boolean includeHeader) {
		
		List<ReportColumn> reportColumns = new ArrayList<ReportColumn>();
		
		int columnCount = 0;
		
		for(String attributeKey : attributeKeys) {
			ReportColumn reportColumn = getColumn(attributeKey);
			reportColumns.add(reportColumn);
			columnCount++;
		}
		
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		PrintStream ps= new PrintStream(bos);
		
		if(includeHeader){
			int k = columnCount;
			for(ReportColumn reportColumn : reportColumns) {
				ps.print(reportColumn.getColumn()==null?"":reportColumn.getColumn().toString());
				k--;
				if(k != 0)
					ps.print(separator);
			}
			ps.println();
		}
		
		for(int row = 0; row < values.length; row++) {
			int k = columnCount;
			for(ReportColumn reportColumn : reportColumns) {
				Object value =getValueAt(row, reportColumn.getIndex()); 
				ps.print(value==null?"":value);
				k--;
				if(k != 0)
					ps.print(separator);
			}
			if(row != values.length - 1)
				ps.println();
		}
		ps.flush();
		return bos.toByteArray();
	}

	
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	
	public String getReportName() {
		return reportName;
	}
	public void setReportName(String reportName) {
		this.reportName = reportName;
	}
	
	public ReportType getReportType() {
		return reportType;
	}
	public void setReportType(ReportType reportType) {
		this.reportType = reportType;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	@SuppressWarnings("rawtypes")
    public static ReportTableModel createReportTableModel(String [] cols,List<List> rows)
	{
		if(cols == null || rows == null)
			return new ReportTableModel(new String[] {}, new Object[][] {}, true);
		
		int ctr = 0;
		Object[][] values = new Object[rows.size()][cols.length];
		for (List row : rows)
			values[ctr++] = row.toArray();
		
		return new ReportTableModel(cols, values, rows.isEmpty());
	}
	
	@SuppressWarnings("rawtypes")
    public static ReportTableModel createReportTableModel(ReportColumn [] cols,List<List> rows)
	{
		if(cols == null || rows == null)
			return new ReportTableModel(new String[] {}, new Object[][] {}, true);
		
		int ctr = 0;
		Object[][] values = new Object[rows.size()][cols.length];
		for (List row : rows)
			values[ctr++] = row.toArray();
		
		return new ReportTableModel(cols, values, rows.isEmpty());
	}
	
	// !================================================= ! //
	// !     End the Section of the optimization          ! //
	// !         of the ReportTableModel                  ! //
	// !================================================= ! //
	
	/**
	 * 
	 * @return
	 *         true 
	 *             if the {@link ReportTableModel#values} data is null or 
	 *             has a length of zero
	 *             
	 *        false
	 *             if the {@link ReportTableModel#values} has at least one cell not empty
	 *             with the help of {@link ReportTableModel#atLeastOneCellIsNotEmpty()} method
	 */
    public final boolean isModelEmpty()
    {
        if (null == values || 0 == values.length)
        {
            /**LOG -> 'values in report table model' empty**/
            return true;
        }
        else if (atLeastOneCellIsNotEmpty())
        {
            return false;
        }
        return true;
    }

    /**
     * 
     * @return
     *        true 
     *              if at least one cell in {@link ReportTableModel#values} data is not null
     *        false
     *              otherwise
     * 
     *    Cost of this method is Worst-case scenario O(n^2)
     *    while Best-case scenario is O(1)
     *    The double-loop logic does not need to iterate all the matrix,
     *    Usually, there won't be null-value cells and then a non-value cell.
     */
    protected final boolean atLeastOneCellIsNotEmpty()
    {
        if (null != values && 0 < values.length)
        {
            final int upperBoundV = values.length;
            for (int i = 0; i < upperBoundV; ++i)
            {
                if (null != values[i])
                {
                    final int upperBoundRow = values[i].length;
                    if (1 <= upperBoundRow)
                    {
                        for (int j = 0; j < upperBoundRow; ++j)
                        {
                            if (null != values[i][j])
                            {
                                return true;
                            }
                        }
                    }
                }
            }
            /**Null values */
            return false;
        }
        /**'values' field is null **/
        return false;
    }
    
    public void setValueAt(Object[][] values) {
		this.values = values;
	}

    public void swap(int row,int col1,int col2){
		Object val1 = getValueAt(row, col1);
		Object val2 = getValueAt(row, col2);
		getValues()[row][col1]=val2;
		getValues()[row][col2]=val1;
	}
    
}