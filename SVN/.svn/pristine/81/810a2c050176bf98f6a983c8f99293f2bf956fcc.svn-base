package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QInvMdfMagazine;
import com.nettom.ace.ucmdb.domain.service.network.InvMdfMagazineService;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.MdfMagazinetEditForm;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.CrudI18n;


public class MdfMagazineView extends GenericEntityCrudView<InvMdfMagazine, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7011595357897324504L;
	private static final String NEW_MAGAZINE = getTranslation("ucmdb.page.tab.create.mdf.magazine");
	private InvMdfMagazineService invMdfMagazineService;
	Mdf mdf;
	public MdfMagazineView(InvMdfMagazineService service ,String nodeObejectId) {
		super(QInvMdfMagazine.invMdfMagazine,service);
		this.invMdfMagazineService = service;
		 mdf = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(nodeObejectId, getSelectedVersionId());
		setFilter(QInvMdfMagazine.invMdfMagazine.nodeId.eq(mdf.getId()));
		
		CrudI18n crudI18n = CrudI18n.createDefault();
		crudI18n.setNewItem("");
		crudI18n.setEditItem("");
        setI18n(crudI18n);
        addCrudEditColumn();
        
        Button newB = new Button(NEW_MAGAZINE);
        setupNewButtonListener(newB);
        newB.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        if (!isAccessGranted(newB)) newB.setEnabled(false);
        addNewItemButton(newB);
	  
		try {
			setEditor(createMdfMagazineEditor(service));
		} catch (UcmdbException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	protected void setupGrid() {
		addDeleteColumn(element -> {
			delete(element);
		});
	
		super.setupGrid();
		
	}
	private void delete(InvMdfMagazine invMdfMagazine) {
		try {
			this.invMdfMagazineService.delete((InvMdfMagazine)invMdfMagazine);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}

	}
	
	public BinderCrudEditor<InvMdfMagazine> createMdfMagazineEditor(InvMdfMagazineService service) throws UcmdbException {

		MdfMagazinetEditForm mdfMagazinetEditForm = new MdfMagazinetEditForm(service);
		mdfMagazinetEditForm.setMdf(this.mdf);
		BinderCrudEditor<InvMdfMagazine> bce = new BinderCrudEditor<InvMdfMagazine>(
				mdfMagazinetEditForm.getBinder(), mdfMagazinetEditForm) {
			private static final long serialVersionUID = 1L;
			
			@Override
			public InvMdfMagazine getItem() {
				InvMdfMagazine invMdfMagazine = super.getItem();
				return invMdfMagazine;
			}
			
			@Override
			public void setItem(InvMdfMagazine item, boolean validate) {
				
                //item.setVersionId(getSelectedVersionId());
                //item.setElementId(elementId);
				if(item != null && item.getNodeId() == null) {
					item.setNodeId(mdf.getId());
				}
					mdfMagazinetEditForm.setItem(item);
				
				super.setItem(item, validate);
				
			};
		 
		};
		return bce;
	}
	
	@Override
	protected void onSaveFail(InvMdfMagazine entity, String message) {
		NotificationManager.autoCloseableErrorNotification(message, 5000);
	}
	 
	@Override
	protected void onSaveSuccess(InvMdfMagazine entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
		
	}
}
