package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.transaction.UnexpectedRollbackException;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class CustomizedConfigurationTemplatesView extends GenericEntityCrudView<ElementCustomizedAttribute, String> {

	private static final long serialVersionUID = 1L;

	private static final String NEW_CUSTOMIZED_CONFIGURATION_TEMPLATES = getTranslation(
			"ucmdb.page.new.customized.configuration.templates");

	private PossibleNodeType nodeType;

	public CustomizedConfigurationTemplatesView(ElementCustomizedAttributeService service, PossibleNodeType nodeType) {
		super(QElementCustomizedAttribute.elementCustomizedAttribute, service);
		this.nodeType = nodeType;

		exportItem(UcmdbActionConst.getPreferencesPermission(nodeType).get("export"));
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_CUSTOMIZED_CONFIGURATION_TEMPLATES);
		newBtn.setId("ADD_NODE");

		if (nodeType != null) {
			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.getPreferencesPermission(nodeType).get("export")))
				newBtn.setEnabled(false);
			else
				newBtn.setEnabled(true);
		}

		newBtn.addClickListener(element -> {
			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.SETTINGS_TEMPLATES_CUSTOMIZED_CONFIGURATION_GENERAL, param);
		});

//		addImportCsvButton(BtsCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsPreferencesColumn((element) -> {
//			UcmdbUIUtils.navigate(
//					"settings/templates/customized-configuration-templates/" + element.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.SETTINGS_TEMPLATES_CUSTOMIZED_CONFIGURATION);
		}, (element) -> {
			delete(element);
		}, nodeType);
		super.setupGrid();
	}

	private void delete(ElementCustomizedAttribute elementCustomizedAttribute) {
		try {
			List<ElementCustomizedAttribute> lst = Collections.singletonList(elementCustomizedAttribute);
			UcmdbServices.getInstance().getElementCustomizedAttributeService().deleteElementCustomizedAttributes(lst,
					getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (UnexpectedRollbackException ure) {
			getLogger().error("Transaction failed (rollback-only)", ure);
			NotificationManager.autoCloseableErrorNotification("Rollback error", 3000, ure);
		} catch (Exception e) {
			getLogger().error("Error while deleting bts", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT);
	}
}
