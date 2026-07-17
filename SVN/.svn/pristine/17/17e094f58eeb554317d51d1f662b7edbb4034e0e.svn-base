package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.domain.model.view.QInvZone;
import com.nettom.ace.ucmdb.domain.service.view.InvZoneService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ZoneCsvImportContainer;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ZoneListCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.router.QueryParameters;

public class ZoneView extends GenericEntityCrudView<InvZone, String> {

	private static final long serialVersionUID = 6068382525919951238L;

	private static final String NEW_ZONE = getTranslation("ucmdb.view.zone.add-buttom");

	public ZoneView(InvZoneService service) {
		super(QInvZone.invZone, service, PossibleNodeType.Zone,UcmdbServices.getInstance().getZoneLayerService());
		exportItem(UcmdbActionConst.EXPORT_ZONE);
	}

	@Override
	protected void addButtons() {
		
		Button newBtn = new Button(NEW_ZONE);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_ZONE))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_ZONE_GENERAL, param);
		});

		addImportCsvButton();
		addToolbarButton(newBtn);
		super.addButtons();
	}


	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_ZONE);
		}, (element) -> {
			delete(element);
		});

		super.setupGrid();
	}

	private void delete(InvZone node) {
		try {
			UcmdbServices.getInstance().getNpsZoneService().delete(node.getId(), getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ZONE_SHOW_REPORT);
	}

	private Component addImportCsvButton() {
		ComboBox<String> comboBox = new ComboBox<>();
		comboBox.setItems("Import Zone List", "Import Zone Geographical Coordinates");
		comboBox.setValue("Import");
		comboBox.setWidth("150px");

		comboBox.addValueChangeListener(event -> {
			String selectedValue = event.getValue();
			if (selectedValue != null) {
				if ("Import Zone List".equals(selectedValue))
					UcmdbUIUtils.navigate(ZoneListCsvImportContainer.class);
				else if ("Import Zone Geographical Coordinates".equals(selectedValue))
					UcmdbUIUtils.navigate(ZoneCsvImportContainer.class);
				
			}
		});

		addToolbarComponent(comboBox);
		return comboBox;
	}
}
