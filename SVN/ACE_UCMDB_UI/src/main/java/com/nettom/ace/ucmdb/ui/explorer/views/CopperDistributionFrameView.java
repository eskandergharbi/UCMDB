package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.data.provider.DataProvider;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CopperDistributionFrameCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.router.QueryParameters;

public class CopperDistributionFrameView extends GenericEntityCrudView<InvCopperDistributionFrame, String> {

	private static final long serialVersionUID = -1840304478725792920L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	protected static final String WORK_DATE = getTranslation("ucmdb.view.copper-distribution-frame.work.date.report");
	public static final String NEW_COPPER_DISTRIBUTION = getTranslation("ucmdb.view.new-copper-distribution-frame");
    private static final String COPY_DIALOG_TITLE = "ucmdb.copper.df.copy.dialog.title";
    private static final String COPY_SUCCESS_MSG = "ucmdb.copper.df.copy.success.msg";
    private static final String COPY_ERROR_MSG ="ucmdb.copper.df.copy.error.msg";
    private static final String COPY_BTN_TOOLTIP ="ucmdb.copper.df.copy.tooltip";
    private static final String DELETE_ERROR_MSG ="ucmdb.copper.df.delete.error.msg";

	private InvCopperDistributionFrameService invCopperDistributionFrameService;
	

	public CopperDistributionFrameView(InvCopperDistributionFrameService service) {
		super(QInvCopperDistributionFrame.invCopperDistributionFrame, service,
				PossibleNodeType.COPPER_DISTRIBUTION_FRAME,UcmdbServices.getInstance().getCopperDistributionFrameLayerService());
		this.invCopperDistributionFrameService = service;

		StringPath versionId = QInvCopperDistributionFrame.invCopperDistributionFrame.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_COPPER_DISTRIBUTION_FRAME);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/copper-distribution/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_COPPER_DISTRIBUTION);
		}, (element) -> {
			delete(element);
		});
		super.setupGrid();

		addLocaleDateColumn(InvCopperDistributionFrame::getWorkDate, "workDate", WORK_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvCopperDistributionFrame.invCopperDistributionFrame.workDate);
		addLocaleDateColumn(InvCopperDistributionFrame::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvCopperDistributionFrame.invCopperDistributionFrame.insertdate);
		addLocaleDateColumn(InvCopperDistributionFrame::getChangedate, "CHANGE_DATEchangedate_KEY", CHANGE_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvCopperDistributionFrame.invCopperDistributionFrame.changedate);
		addLocaleDateColumn(InvCopperDistributionFrame::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS,
				QInvCopperDistributionFrame.invCopperDistributionFrame.provisionedDate);
	}
	@Override
    protected List<Button> getAdditionalActions(InvCopperDistributionFrame entity) {

        Button copyBtn = new Button(VaadinIcon.COPY.create());
        copyBtn.addThemeVariants(
            ButtonVariant.LUMO_TERTIARY,
            ButtonVariant.LUMO_SMALL
        );
        copyBtn.getElement().setAttribute(
            "title",
            UcmdbI18nManager.getText(COPY_BTN_TOOLTIP)
        );

        boolean enabled =
            (physicalConfigurationPermission == null)
            || SecurityUtils.isAccessGranted(physicalConfigurationPermission);

        copyBtn.setEnabled(enabled);

        copyBtn.addClickListener(e -> {
            if (!copyBtn.isEnabled()) {
                return;
            }

            String versionId = getSelectedVersionId();
            String sourceId = entity.getObjectId();

            DataProvider<InvCopperDistributionFrame, String> targetDataProvider =
                UcmdbServices.getInstance()
                    .getUcmdbDataProvider()
                    .fetchPossibleCopperCopyTargets(versionId, sourceId);

            GenericCopyConfigDialog<InvCopperDistributionFrame> dialog =
                new GenericCopyConfigDialog<>(
                    UcmdbI18nManager.getText(
                    	    UcmdbI18nManager.getText(COPY_DIALOG_TITLE) + " " + entity.getName()
                    ),
                    targetDataProvider,
                    InvCopperDistributionFrame::getName,
                    selectedItems -> {
                        if (!selectedItems.isEmpty()) {
                            try {
                                invCopperDistributionFrameService.copyConfiguration(
                                    entity,
                                    selectedItems
                                );

                                NotificationManager.autoCloseableSuccessNotification(
                                    UcmdbI18nManager.getText( COPY_SUCCESS_MSG ),
                                    3000
                                );
                            } catch (Exception ex) {
                                NotificationManager.showErrorNotification(
                                    UcmdbI18nManager.getText(COPY_ERROR_MSG),
                                    ex
                                );
                            }
                        }
                    }
                );

            dialog.open();
        });

        return Arrays.asList(copyBtn);
    }
	
private void delete(InvCopperDistributionFrame invCopperDistributionFrame) {
		try {
			this.invCopperDistributionFrameService.delete((InvCopperDistributionFrame) invCopperDistributionFrame);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_COPPER_DISTRIBUTION);
		newBtn.setId("ADD_COPPER_DISTRIBUTION");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_COPPER_DISTRIBUTION_FRAME))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_COPPER_DISTRIBUTION_GENERAL, param);
		});

		addImportCsvButton(CopperDistributionFrameCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_SHOW_REPORT);
	}
}
