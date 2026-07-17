package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.view.InvOdfService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.FiberDistributionFrameCsvImportContainer;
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
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class FiberDistributionFrameView extends GenericEntityCrudView<InvFiberDistributionFrame, String> {

	private static final long serialVersionUID = 4768709426267622938L;

	protected static final String WORK_DATE = getTranslation("ucmdb.view.copper-distribution-frame.work.date.report");
	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	public static final String NEW_ODF = getTranslation("ucmdb.page.tab.create.new-odf");
	private static final String COPY_DIALOG_TITLE = "ucmdb.fiber.odf.copy.dialog.title";
    private static final String COPY_SUCCESS_MSG = "ucmdb.fiber.odf.copy.success.msg";
    private static final String COPY_ERROR_MSG ="ucmdb.fiber.odf.copy.error.msg";
    private static final String DELETE_ERROR_MSG = "ucmdb.fiber.odf.delete.error.msg";
    private static final String COPY_BTN_TOOLTIP = "ucmdb.fiber.odf.copy.tooltip";


	private InvOdfService invOdfService;

	public FiberDistributionFrameView(InvOdfService service) {
		super(QInvFiberDistributionFrame.invFiberDistributionFrame, service, PossibleNodeType.FIBER_DISTRIBUTION_FRAME,
				UcmdbServices.getInstance().getFiberDistributionFrameLayerService());
		this.invOdfService = service;

		StringPath versionId = QInvFiberDistributionFrame.invFiberDistributionFrame.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
		exportItem(UcmdbActionConst.EXPORT_FIBER_DISTRIBUTION_FRAME);
	}
	
	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/fiber-distribution-frame/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_FIBER_DISTRIBUTION_FRAME);
		}, (element) -> {
			delete(element);
		});
		super.setupGrid();

		addLocaleDateColumn(InvFiberDistributionFrame::getInsertdate, "workDate", WORK_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvFiberDistributionFrame.invFiberDistributionFrame.workDate);
		addLocaleDateColumn(InvFiberDistributionFrame::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvFiberDistributionFrame.invFiberDistributionFrame.insertdate);
		addLocaleDateColumn(InvFiberDistributionFrame::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS, QInvFiberDistributionFrame.invFiberDistributionFrame.changedate);
		addLocaleDateColumn(InvFiberDistributionFrame::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstant.MM_DD_YYYY_HH_MM_SS,
				QInvFiberDistributionFrame.invFiberDistributionFrame.provisionedDate);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_ODF);
		newBtn.setId("ADD_ODF");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_FIBER_DISTRIBUTION_FRAME))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_FIBER_DISTRIBUTION_FRAME_GENERAL, param);
		});
		
		addImportCsvButton(FiberDistributionFrameCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	private void delete(InvFiberDistributionFrame invFiberDistributionFrame) {
		try {
			this.invOdfService.delete((InvFiberDistributionFrame) invFiberDistributionFrame);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_SHOW_REPORT);
	}
	 @Override
	    protected List<Button> getAdditionalActions(InvFiberDistributionFrame entity) {

	        Button copyBtn = new Button(VaadinIcon.COPY.create());
	        copyBtn.addThemeVariants(
	            ButtonVariant.LUMO_TERTIARY,
	            ButtonVariant.LUMO_SMALL
	        );
	        copyBtn.getElement().setAttribute(
	            "title",
	            UcmdbI18nManager.getText(COPY_BTN_TOOLTIP)
	        );

	        copyBtn.setEnabled(
	            SecurityUtils.isAccessGranted(
	                UcmdbActionConst.CREATE_FIBER_DISTRIBUTION_FRAME
	            )
	        );

	        copyBtn.addClickListener(e -> {
	            if (!copyBtn.isEnabled()) {
	                return;
	            }

	            String versionId = getSelectedVersionId();
	            String sourceId = entity.getObjectId();

	            DataProvider<InvFiberDistributionFrame, String> targetDataProvider =
	                UcmdbServices.getInstance()
	                    .getUcmdbDataProvider()
	                    .fetchPossibleFiberCopyTargets(versionId, sourceId);

	            GenericCopyConfigDialog<InvFiberDistributionFrame> dialog =
	                new GenericCopyConfigDialog<>(
	                    UcmdbI18nManager.getText(
	                        COPY_DIALOG_TITLE + " "+ entity.getName()
	                    ),
	                    targetDataProvider,
	                    InvFiberDistributionFrame::getName,
	                    selectedItems -> {
	                        if (!selectedItems.isEmpty()) {
	                            try {
	                                invOdfService.copyConfiguration(entity, selectedItems);

	                                NotificationManager.autoCloseableSuccessNotification(
	                                    UcmdbI18nManager.getText(
	                                        COPY_SUCCESS_MSG
	                                    ),
	                                    3000
	                                );

	                                getDataProvider().refreshAll();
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
	}

