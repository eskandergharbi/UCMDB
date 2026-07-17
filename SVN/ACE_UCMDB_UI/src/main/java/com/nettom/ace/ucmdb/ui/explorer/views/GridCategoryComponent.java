package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.Grid;

public class GridCategoryComponent extends Component{
	private static final long serialVersionUID = 1L;
	
	private static final String ALL = getTranslation("ucmdb.views.all");
	private static final String UNCATEGORIZED = getTranslation("ucmdb.views.Uncategorized");
	
	List<ElementAdditionalInfo> result = new ArrayList<>();
	Grid<ElementAdditionalInfo> grid = new Grid<ElementAdditionalInfo>();
	
	
	public GridCategoryComponent() {
		initComponent();
	}

	private void initComponent() {
		
	}

	public Set<String> getAllCategory(String id, NODES node) {
		List<ElementAdditionalInfo> listInfo = result;
		List<String> ls = new ArrayList<>();
		ls.add(ALL);
		ls.add(UNCATEGORIZED);
		for (int i = 0; i < listInfo.size(); i++) {
			if (listInfo.get(i).getCategory() == null)
				ls.add(UNCATEGORIZED);
			else
				ls.add(listInfo.get(i).getCategory());
		}
		Set<String> setAllCategory = new HashSet<>(ls);
		return setAllCategory;
	}
	
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
