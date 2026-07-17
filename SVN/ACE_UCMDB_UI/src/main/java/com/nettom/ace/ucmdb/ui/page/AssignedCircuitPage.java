package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.views.networkelement.ShowAssignedCircuitView;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class AssignedCircuitPage extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	ShowAssignedCircuitView showAssignedCircuitView;

	public AssignedCircuitPage(String elementObjectId, PossibleNodeType possibleNodeType) {

		showAssignedCircuitView = new ShowAssignedCircuitView(elementObjectId, possibleNodeType);

		setSizeFull();
		setSpacing(false);
		setPadding(false);

		add(showAssignedCircuitView);
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}