package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinet;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.MdfCabinetEditForm;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;

public class MdfCabinetView extends GenericEntityCrudView<MdfCabinet, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2080098665640732792L;
	private static final String NEW_CABINET = getTranslation("ucmdb.page.tab.create.mdf.cabinet");
	private MdfCabinetService mdfCabinetService;
	Mdf mdf;
	public MdfCabinetView(MdfCabinetService service,String nodeObejectId) {
		super(QMdfCabinet.mdfCabinet, service);
		this.mdfCabinetService = service;
		 mdf = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(nodeObejectId, getSelectedVersionId());
		 setFilter(QMdfCabinet.mdfCabinet.mdfId.eq(mdf.getId()));
		
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setNewItem("");
		crudI18n.setEditItem("");
        setI18n(crudI18n);
        addCrudEditColumn();

        Button newB = new Button(NEW_CABINET);
        setupNewButtonListener(newB);
        newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        if (!isAccessGranted(newB)) newB.setEnabled(false);
        addNewItemButton(newB);
	  
		setEditor(createMdfCabinetEditor(service));
	}
	private void delete(MdfCabinet mdfCabinet) {
		try {
			this.mdfCabinetService.deleteMdfCabinet((MdfCabinet)mdfCabinet);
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
	
	public BinderCrudEditor<MdfCabinet> createMdfCabinetEditor(MdfCabinetService service) {

		MdfCabinetEditForm mdfCabinetEditForm = new MdfCabinetEditForm(service);
        mdfCabinetEditForm.setMdf(this.mdf);
		BinderCrudEditor<MdfCabinet> bce = new BinderCrudEditor<MdfCabinet>(mdfCabinetEditForm.getBinder(), mdfCabinetEditForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public MdfCabinet getItem() {
				MdfCabinet cabinet = super.getItem();

				return cabinet;
			}

			@Override
			public void setItem(MdfCabinet item, boolean validate) {
				//mdfCabinetEditForm.resetField();
				if(item != null && item.getMdfId() == null) {
					item.setMdfId(mdf.getId());
				}
				
				super.setItem(item, validate);
				mdfCabinetEditForm.updateTitle(item);
			};
			
			
		};
		return bce;
	}
	@Override
	protected void onSaveSuccess(MdfCabinet entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
		
	}

}
