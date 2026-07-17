package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.view.hq.ce.InvHqCeRelation;
import com.nettom.ace.ucmdb.domain.model.view.hq.ce.QInvHqCeRelation;
import com.nettom.ace.ucmdb.domain.service.view.InvHqCeRelationService;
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

public class HqCeRelationView extends GenericEntityCrudView<InvHqCeRelation, String> {

	private static final long serialVersionUID = 1L;

	public static final String NEW_HQ_CE_RELATION = getTranslation("ucmdb.view.hqcerelation.add-button");

	public HqCeRelationView() {
		super(QInvHqCeRelation.invHqCeRelation, UcmdbServiceProvider.getInstance().getInvHqCeRelationService());
		addVersionFilter(QInvHqCeRelation.invHqCeRelation.versionId);
	}

	public HqCeRelationView(InvHqCeRelationService service) {
		super(QInvHqCeRelation.invHqCeRelation, UcmdbServiceProvider.getInstance().getInvHqCeRelationService());
		addVersionFilter(QInvHqCeRelation.invHqCeRelation.versionId);

	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_HQ_CE_RELATION);
		newBtn.setId("ADD_HQ_CE_RELATION");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_HQ_CE_RELATION))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_HQCERELATION_EDIT, param);
		});
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {	
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("static_element/hqcerelation/" + element.getRequestId() + "/edit");
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(element.getRequestId()));
			QueryParameters queryParams = new QueryParameters(parameters);

			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_HQCERELATION_EDIT, queryParams);
		}, null);
		
		super.setupGrid();

		
		addLocaleDateColumn(InvHqCeRelation::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvHqCeRelation.invHqCeRelation.insertdate);
		addLocaleDateColumn(InvHqCeRelation::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvHqCeRelation.invHqCeRelation.changedate);
		

	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.HQ_CE_RELATION_SHOW_REPORT);
	}
}
