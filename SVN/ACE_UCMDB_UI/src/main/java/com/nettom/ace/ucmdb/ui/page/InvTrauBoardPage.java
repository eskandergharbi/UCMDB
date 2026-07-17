package com.nettom.ace.ucmdb.ui.page;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.service.view.InvTrauBoardService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.TrauBoardCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.trauboard.InvTrauBoardEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.trauboard.InvTrauBoardViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class InvTrauBoardPage extends UcmdbAbstractPage<InvTrauBoard, String> {

	private static final long serialVersionUID = 7051412265673758561L;

	private static final String TRAU_BOARD = getTranslation("ucmdb.view.trau-board.report");
	private static final String EDIT_TRAU_BOARD = getTranslation("ucmdb.page.tab.edit.trau-board");

	public InvTrauBoardPage(InvTrauBoardService invTrauBoardService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invTrauBoardService, googleMapOverlay);
		reportTab = openTab(TRAU_BOARD, InvTrauBoardViewContainer.class, false, null,
				UcmdbActionConst.TRAU_BOARD_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvTrauBoard selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected InvTrauBoard loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvTrauBoardService().findByObjectIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return TRAU_BOARD;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		Map<String, List<String>> queryParameters = event.getLocation().getQueryParameters().getParameters();
		Optional<String> elementId = queryParameters
                .getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                .stream()
                .findFirst();
		if (elementId.isPresent()) {
			String decodedElementId = UcmdbUIUtils.urlDecode(elementId.get());
			if (editTab == null || !mapTabToLink.containsKey(tabs.indexOf(editTab)))
				editTab = openTab(EDIT_TRAU_BOARD + " :" + decodedElementId, InvTrauBoardEditContainer.class, true,
						decodedElementId, UcmdbActionConst.EDIT_TRAU_BOARD);
			buidTabBeforeEnter("New Trau Board", EDIT_TRAU_BOARD, InvTrauBoardEditContainer.class, InvTrauBoardEditContainer.class,TrauBoardCsvImportContainer.class,event);

		} else {
			Object createParam = event.getLocation().getQueryParameters().getParameters().get(AppConst.CREATE);
			if (createParam != null && createParam instanceof Boolean) {
				if (((Boolean) createParam).booleanValue() == true) {
					editTab = openTab("New Trau Board", InvTrauBoardEditContainer.class, true, null,
							UcmdbActionConst.CREATE_TRAU_BOARD);
				}
			}
			buidTabBeforeEnter("New Trau Board", EDIT_TRAU_BOARD, InvTrauBoardEditContainer.class, InvTrauBoardEditContainer.class,TrauBoardCsvImportContainer.class,event);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.TRAU_BOARD_SHOW_REPORT);
	}
}
