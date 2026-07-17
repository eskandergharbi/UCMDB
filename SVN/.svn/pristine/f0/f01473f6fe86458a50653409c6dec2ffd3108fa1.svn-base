package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.view.common.kpi.InvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.domain.model.view.common.kpi.QInvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class KQITicketManagementView extends GenericEntityCrudView<InvNepKqiTroubleTicket, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_NETWORK_SERVICE_PROVISIONING = getTranslation(
			"ucmdb.view.new.network.service.provisioning");

	public KQITicketManagementView() {
		super(QInvNepKqiTroubleTicket.invNepKqiTroubleTicket,
				UcmdbServiceProvider.getInstance().getInvNepKqiTroubleTicketService());
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_NETWORK_SERVICE_PROVISIONING);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_KQI_TICKET_MANAGEMENT_GENERAL, param);
		});
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

//		addLocaleDateColumn(InvNepKqiTroubleTicket::getNepKQIChangedate, "changedate", "KQI Last Change Date",
//				UcmdbConstantUtils.getChoiceOfDateFormat(),
//				QInvNepKqiTroubleTicket.invNepKqiTroubleTicket.nepKQIInsertdate);
		addLocaleDateColumn(InvNepKqiTroubleTicket::getNepKQIInsertdate, "insertdateKQI", "KQI Creation Date",
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvNepKqiTroubleTicket.invNepKqiTroubleTicket.nepKQIInsertdate);
		addColumn(InvNepKqiTroubleTicket::getChangedby, "changedby", "Last Changed By",
				QInvNepKqiTroubleTicket.invNepKqiTroubleTicket.changedby);
		addColumn(InvNepKqiTroubleTicket::getInsertBy, "insertBy", "Insert By",
				QInvNepKqiTroubleTicket.invNepKqiTroubleTicket.insertBy);
		addLocaleDateColumn(InvNepKqiTroubleTicket::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvNepKqiTroubleTicket.invNepKqiTroubleTicket.insertdate);
		addLocaleDateColumn(InvNepKqiTroubleTicket::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvNepKqiTroubleTicket.invNepKqiTroubleTicket.changedate);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.KQI_TICKET_MANAGEMENT_SHOW_REPORT);
	}
}