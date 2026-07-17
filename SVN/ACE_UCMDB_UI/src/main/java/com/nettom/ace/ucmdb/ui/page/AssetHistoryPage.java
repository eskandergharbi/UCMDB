package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.AssetTrackingView;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class AssetHistoryPage extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	AssetTrackingView assetTrackingView;

	public AssetHistoryPage(PossibleNodeType possibleNodeType, String elementObjectId) {

		assetTrackingView = new AssetTrackingView(elementObjectId, possibleNodeType);
        
		setSizeFull();
		setSpacing(false);
		setPadding(false);

		add(assetTrackingView);
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}