package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.service.view.InvFiberDistributionFrameCabinetService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.FiberDistributionFrameCabinetCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.InvFiberDistributionFrameCabinetEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_CABINET, layout = InventoryLayout.class)
public class FiberDistributionFrameCabinetView extends GenericEntityCrudView<InvFiberDistributionFrameCabinet, String> {

	private static final long serialVersionUID = 4118581924490394783L;

	private static final String NEW_CABINET = getTranslation("ucmdb.page.tab.create.mdf.cabinet");

	private InvFiberDistributionFrameCabinetService fiberDistributionFrameCabinetService;
	private Odf odf;

	public FiberDistributionFrameCabinetView(InvFiberDistributionFrameCabinetService service, String nodeObejectId) {
		super(QInvFiberDistributionFrameCabinet.invFiberDistributionFrameCabinet, service);
		this.fiberDistributionFrameCabinetService = service;
		StringPath versionId = QInvFiberDistributionFrameCabinet.invFiberDistributionFrameCabinet.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		odf = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(nodeObejectId,
				getSelectedVersionId());
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvFiberDistributionFrameCabinet.invFiberDistributionFrameCabinet.odfId
				.eq(odf.getId()).and(p);
		dataProvider.setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setNewItem("");
		crudI18n.setEditItem("");
		setI18n(crudI18n);
		addCrudEditColumn();

		Button newB = new Button(NEW_CABINET);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		if (!isAccessGranted(newB))
			newB.setEnabled(false);
		addNewItemButton(newB);

		setEditor(createOdfCabinetEditor(service));

		exportItem(UcmdbActionConst.EXPORT_FIBER_DISTRIBUTION_FRAME_CABINET);
	}

	public FiberDistributionFrameCabinetView() {
		super(QInvFiberDistributionFrameCabinet.invFiberDistributionFrameCabinet,
				UcmdbServiceProvider.getInstance().getInvFiberDistributionFrameCabinetService());
		StringPath versionId = QInvFiberDistributionFrameCabinet.invFiberDistributionFrameCabinet.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);
	}

	public BinderCrudEditor<InvFiberDistributionFrameCabinet> createOdfCabinetEditor(
			InvFiberDistributionFrameCabinetService service) {

		InvFiberDistributionFrameCabinetEditForm fiberDistributionFrameCabinetEditForm = new InvFiberDistributionFrameCabinetEditForm(
				service);
		fiberDistributionFrameCabinetEditForm.setOdf(this.odf);
		BinderCrudEditor<InvFiberDistributionFrameCabinet> bce = new BinderCrudEditor<InvFiberDistributionFrameCabinet>(
				fiberDistributionFrameCabinetEditForm.getBinder(), fiberDistributionFrameCabinetEditForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public InvFiberDistributionFrameCabinet getItem() {
				InvFiberDistributionFrameCabinet cabinet = super.getItem();

				return cabinet;
			}

			@Override
			public void setItem(InvFiberDistributionFrameCabinet item, boolean validate) {
				// mdfCabinetEditForm.resetField();
				if (item != null && item.getOdfId() == null) {
					item.setOdfId(odf.getId());
				}

				super.setItem(item, validate);
				fiberDistributionFrameCabinetEditForm.updateTitle(item);
			};
		};
		return bce;
	}

	private void delete(InvFiberDistributionFrameCabinet cabinet) {
		try {
			this.fiberDistributionFrameCabinetService.delete((InvFiberDistributionFrameCabinet) cabinet);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void setupGrid() {
		addDeleteColumn(element -> {
			delete(element);
		});

		super.setupGrid();
	}

	@Override
	protected void onSaveSuccess(InvFiberDistributionFrameCabinet entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(FiberDistributionFrameCabinetCsvImportContainer.class);
		super.addButtons();
	}

}
