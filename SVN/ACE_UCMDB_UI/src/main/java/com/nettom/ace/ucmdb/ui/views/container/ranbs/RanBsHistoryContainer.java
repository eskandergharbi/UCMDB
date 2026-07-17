package com.nettom.ace.ucmdb.ui.views.container.ranbs;

import java.util.Arrays;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.views.container.bts.BtsDetailsView;
import com.vaadin.flow.router.Route;

@Route(value = "ranbs_page/history", layout = BtsDetailsView.class)
public class RanBsHistoryContainer extends HistoryContainer {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected List<String> getElemenType() {
		return Arrays.asList(PossibleNodeType.RanBs.toString());
	}
}
