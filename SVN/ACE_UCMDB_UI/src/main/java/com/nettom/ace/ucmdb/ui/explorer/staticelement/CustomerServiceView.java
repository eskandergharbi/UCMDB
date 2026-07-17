package com.nettom.ace.ucmdb.ui.explorer.staticelement;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.view.subscriber.InvSubscriber;
import com.nettom.ace.ucmdb.domain.model.view.subscriber.QInvSubscriber;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class CustomerServiceView extends GenericEntityCrudView<InvSubscriber, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_CUSTOMER_SERVICE = getTranslation("ucmdb.view.add.customer.service");

	public CustomerServiceView() {
		super(QInvSubscriber.invSubscriber, UcmdbServiceProvider.getInstance().getInvSubscriberService());

//		StringPath versionId = QInvIpclk.invIpclk.versionId;
//		Version selectedVersion=(Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION) ;
//		Predicate p=filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
//		dataProvider.setFilter(p);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_CUSTOMER_SERVICE);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_CUSTOMER_SERVICE_GENERAL, param);
		});
//		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
//		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("static_element/customerservice/" + element.getSubscribreNumber() + "/general");
//		}, (element) -> deleteCustomerService(element), true);
		super.setupGrid();

		addColumn(InvSubscriber::getChangedby, "CHANGED_BY_KEY", "Last Changed By",
				QInvSubscriber.invSubscriber.changedby);
		addColumn(InvSubscriber::getInsertBy, "INSERT_BY_KEY", "Insert By", QInvSubscriber.invSubscriber.insertBy);
		addLocaleDateColumn(InvSubscriber::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSubscriber.invSubscriber.insertdate);
		addLocaleDateColumn(InvSubscriber::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvSubscriber.invSubscriber.changedate);
	}

	private void deleteCustomerService(InvSubscriber invSubscriber) {
		try {
//			UcmdbServices.getInstance().getSubscriberService().deleteIpclk(invSubscriber);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMER_SERVICE_SHOW_REPORT);
	}
}
