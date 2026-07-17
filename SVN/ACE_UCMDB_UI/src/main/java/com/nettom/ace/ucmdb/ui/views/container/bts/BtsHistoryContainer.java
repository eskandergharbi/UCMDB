package com.nettom.ace.ucmdb.ui.views.container.bts;

import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.vaadin.flow.router.Route;

@Route(value = "bts_page/history", layout = BtsDetailsView.class)
public class BtsHistoryContainer extends HistoryContainer {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
	    return Collections.singletonList(PossibleNodeType.BTS.name());
	}

}
