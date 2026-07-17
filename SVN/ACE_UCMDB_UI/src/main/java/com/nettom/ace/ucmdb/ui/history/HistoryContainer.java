package com.nettom.ace.ucmdb.ui.history;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;

public abstract class HistoryContainer extends ContentContainer<InvNode> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new AceHistoryView(UcmdbServiceProvider.getInstance().getChangeLogService(), getElemenType(),
				elementObjectId, isGlobalReport()));
	}

	protected abstract List<String> getElemenType();

    protected Boolean isGlobalReport() {
        return Boolean.FALSE;
    }

}
