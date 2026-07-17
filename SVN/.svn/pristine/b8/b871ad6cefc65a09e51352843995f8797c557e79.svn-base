package com.nettom.ace.ucmdb.ui.page;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.predicate.BooleanFilters;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.service.view.InvAdditionalInformationService;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.ElementAdditionalInformationView;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.provider.Query;

public class CategoryGridView extends Grid<String> {

	private static final long serialVersionUID = 1L;

	private static final String ALL = getTranslation("ucmdb.views.all");
	private static final String UNCATEGORIZED = getTranslation("ucmdb.views.Uncategorized");

	ElementAdditionalInformationView additionalInformationView;

	List<InvAdditionalInformation> invAdditionalInformations = new ArrayList<>();

	public CategoryGridView(InvAdditionalInformationService service, Boolean fullReport, String elementId,
			PossibleNodeType possibleNodeType) {
		additionalInformationView = new ElementAdditionalInformationView(service, false, elementId, possibleNodeType);

		List<InvAdditionalInformation> allItemsList = additionalInformationView.getGrid().getDataProvider()
				.fetch(new Query<>()).collect(Collectors.toList());

		List<String> categories = new ArrayList<>();

		categories = allItemsList.stream().map(InvAdditionalInformation::getCategory).filter(Objects::nonNull)
				.collect(Collectors.toList());

		categories.add(0, ALL);
		categories.add(1, UNCATEGORIZED);

		List<String> categoriesList = new ArrayList<>(new LinkedHashSet<>(categories));

		ListDataProvider<String> dataProvider_ = new ListDataProvider<>(categoriesList);
		this.setDataProvider(dataProvider_);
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

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public void setUpClickListener(Consumer<String> action) {
		addItemClickListener(listener -> {
			action.accept(listener.getItem());
		});
	}

	public List<InvAdditionalInformation> getInvAdditionalInformations() {
		return invAdditionalInformations;
	}

	public void setInvAdditionalInformations(List<InvAdditionalInformation> invAdditionalInformations) {
		this.invAdditionalInformations = invAdditionalInformations;
	}

	public List<String> getListCategory() {
		List<InvAdditionalInformation> allItemsList = additionalInformationView.getGrid().getDataProvider()
				.fetch(new Query<>()).collect(Collectors.toList());

		List<String> categories = new ArrayList<>();

		categories = allItemsList.stream().map(InvAdditionalInformation::getCategory).filter(Objects::nonNull)
				.collect(Collectors.toList());

		categories.add(0, ALL);
		categories.add(1, UNCATEGORIZED);

		List<String> categoriesList = new ArrayList<>(new LinkedHashSet<>(categories));
		return categoriesList;
	}
}
