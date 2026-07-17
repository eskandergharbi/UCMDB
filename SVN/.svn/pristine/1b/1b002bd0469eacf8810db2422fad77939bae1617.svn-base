package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.service.view.InvFiberDistributionFrameMagazineService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.FiberDistributionFrameMagazineCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.InvFiberDistributionFrameMagazineEditForm;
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

@Route(value = AppRouteConstant.FIBER_DISTRIBUTION_MAGAZINE, layout = InventoryLayout.class)
public class FiberDistributionFrameMagazineView
		extends GenericEntityCrudView<InvFiberDistributionFrameMagazine, String> {

	private static final long serialVersionUID = 531299361211041209L;

	private static final String NEW_MAGAZINE = getTranslation("ucmdb.page.tab.create.mdf.magazine");

	private InvFiberDistributionFrameMagazineService fiberDistributionFrameMagazineService;
	private Odf odf;

	public FiberDistributionFrameMagazineView() {
		super(QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine,
				UcmdbServiceProvider.getInstance().getInvFiberDistributionFrameMagazineService());

		StringPath versionId = QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE);
	}

	public FiberDistributionFrameMagazineView(InvFiberDistributionFrameMagazineService service, String nodeObejectId) {
		super(QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine, service);
		this.fiberDistributionFrameMagazineService = service;
		StringPath versionId = QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		odf = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(nodeObejectId,
				getSelectedVersionId());
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		BooleanExpression filter = QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.odfId
				.eq(odf.getId()).and(p);
		dataProvider.setFilter(filter);

		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setNewItem("");
		crudI18n.setEditItem("");
		setI18n(crudI18n);
		addCrudEditColumn();

		Button newB = new Button(NEW_MAGAZINE);
		setupNewButtonListener(newB);
		newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		if (!isAccessGranted(newB))
			newB.setEnabled(false);
		addNewItemButton(newB);

		try {
			setEditor(createOdfMagazineEditor(service));
		} catch (UcmdbException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public BinderCrudEditor<InvFiberDistributionFrameMagazine> createOdfMagazineEditor(
			InvFiberDistributionFrameMagazineService service) throws UcmdbException {
		InvFiberDistributionFrameMagazineEditForm magazineEditForm = new InvFiberDistributionFrameMagazineEditForm(
				service);
		magazineEditForm.setOdf(this.odf);
		BinderCrudEditor<InvFiberDistributionFrameMagazine> bce = new BinderCrudEditor<InvFiberDistributionFrameMagazine>(
				magazineEditForm.getBinder(), magazineEditForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public InvFiberDistributionFrameMagazine getItem() {
				InvFiberDistributionFrameMagazine magazine = super.getItem();
				return magazine;
			}

			@Override
			public void setItem(InvFiberDistributionFrameMagazine item, boolean validate) {

				// item.setVersionId(getSelectedVersionId());
				// item.setElementId(elementId);
				if (item != null && item.getOdfId() == null)
					item.setOdfId(odf.getId());

				magazineEditForm.setItem(item);

				super.setItem(item, validate);
			};
		};
		return bce;
	}

	@Override
	protected void setupGrid() {
		addDeleteColumn(element -> {
			delete(element);
		});

		super.setupGrid();
	}

	private void delete(InvFiberDistributionFrameMagazine magazine) {
		try {
			this.fiberDistributionFrameMagazineService.delete((InvFiberDistributionFrameMagazine) magazine);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected void onSaveFail(InvFiberDistributionFrameMagazine entity, String message) {
		NotificationManager.autoCloseableErrorNotification(message, 5000);
	}

	@Override
	protected void onSaveSuccess(InvFiberDistributionFrameMagazine entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(FiberDistributionFrameMagazineCsvImportContainer.class);
		super.addButtons();
	}
}
