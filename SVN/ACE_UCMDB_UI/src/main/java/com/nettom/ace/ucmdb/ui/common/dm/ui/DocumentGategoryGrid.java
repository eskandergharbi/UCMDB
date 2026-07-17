package com.nettom.ace.ucmdb.ui.common.dm.ui;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.predicate.BooleanFilters;
import com.nettom.ace.ucmdb.ui.common.dm.service.DocumentManagementRestApi;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.data.provider.ListDataProvider;

public class DocumentGategoryGrid extends Grid<String> {
	private static final long serialVersionUID = 1L;

	private DocumentManagementRestApi documentManagementRestApi;
	private String elementObjectId;
	private String nodeType; 
	private String nodeName;
	  

	public DocumentGategoryGrid(DocumentManagementRestApi documentManagementRestApi,String elementObjectId, String nodeType,String nodeName) {
		this.documentManagementRestApi=documentManagementRestApi;
		this.elementObjectId=elementObjectId;
		this.nodeType=nodeType;
		this.nodeName=nodeName;
		ListDataProvider<String> dataProvider_ = fillGridData();
		this.addColumn(category -> category).setHeader("Category").setKey("category").setSortable(true);

		this.getColumns().forEach(column -> column.setAutoWidth(true));
		this.setMultiSort(true);

		HeaderRow headerRow = this.getHeaderRows().size() > 1 ? this.getHeaderRows().get(1) : null;
		if (headerRow == null)
			headerRow = this.appendHeaderRow();

		BooleanFilters<String> boardGridFilters = new BooleanFilters<>();
		FilterInput<?> mainContactFilter = boardGridFilters.newPropFilter(String.class, category -> category,
				filter -> dataProvider_.setFilter(filter));

		headerRow.getCell(this.getColumnByKey("category")).setComponent(mainContactFilter);
	}



	public ListDataProvider<String> fillGridData() {
		
		

		List<String> categories = documentManagementRestApi.getCategories(nodeType,elementObjectId,nodeName).stream().collect(Collectors.toList());
		if(categories==null || categories.isEmpty()) {
			categories=new ArrayList<String>();
			categories.add(DMConstants.ALL);
		}else {
			categories.add(0, DMConstants.ALL);
		}
	List<String>	categoriesList = new ArrayList<>(new LinkedHashSet<>(categories));

	
		ListDataProvider<String> dataProvider_ = new ListDataProvider<>(categoriesList);
		this.setDataProvider(dataProvider_);
		return dataProvider_;
	}



	public void setUpClickListener(Consumer<String> action) {
		addItemClickListener(listener -> {
			action.accept(listener.getItem());
		});
	}

	/*public List<FileInformation> getFileInformations() {
		return manageDocumentComponent.getFileIn;
	}

	public void setFileInformations(List<FileInformation> fileInformations) {
		this.fileInformations = fileInformations;
	}*/

	/*public List<String> getListCategory() {
		List<FileInformation> allItemsList = manageDocumentComponent.getTreeGrid().getDataProvider()
				.fetch(new Query<>()).collect(Collectors.toList());

		List<String> categories = new ArrayList<>();

		categories = allItemsList.stream().map(FileInformation::getCategory).filter(Objects::nonNull)
				.collect(Collectors.toList());

		categories.add(0, ALL); 

		List<String> categoriesList = new ArrayList<>(new LinkedHashSet<>(categories));
		return categoriesList;
	}*/
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}



	
}

