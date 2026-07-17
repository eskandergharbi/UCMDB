package com.nettom.ace.ucmdb.ui.views.container.trauboard;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.ui.explorer.views.InvTransmissionLinkView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TRAU_BOARD_PAGE_TRLINK, layout = TrauBoardDetailsView.class)
public class InvTrLinkTrauBoardContainer extends ContentContainer<InvTrauBoard> {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override

	public void beforeEnter(BeforeEnterEvent event) {

		super.beforeEnter(event);
		setContent(new InvTransmissionLinkView(UcmdbServices.getInstance().getInvTransmissionLinkService(),
				PossibleNodeType.Trau_Board, elementObjectId));

	}

}
