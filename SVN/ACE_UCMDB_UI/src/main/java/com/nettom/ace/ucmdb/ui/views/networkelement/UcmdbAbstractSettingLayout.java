package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class UcmdbAbstractSettingLayout extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	protected abstract void saveAction() throws UcmdbException, UcmdbWarning;
	
	public UcmdbAbstractSettingLayout() {
		this.getStyle().set("flex-wrap", "wrap");
		this.setJustifyContentMode(JustifyContentMode.END);
	}

//	public CompletableFuture<Boolean> handleSaveAction() {
//		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
//
//		DialogUtils.createConfirmDialog("", UcmdbI18NProvider.getTranslation("ace.ucmdb.save.confirm.message"), "Save",
//				event -> {
//					try {
//						this.saveAction();
//						storeOriginalValues(elementPropertiesformLayout.getChildren());
//						if (netStatusComponent != null && netStatusComponent.getFollowedAttLayout() != null)
//							storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
//
//						NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
//								3000);
//						resultFuture.complete(true);
//					} catch (Exception e) {
//						getLogger().error("Error while Saving Element :", e);
//						NotificationManager.autoCloseableErrorNotification(
//								e.getMessage() != null ? e.getMessage() : "Error while saving", 5000);
//						resultFuture.complete(false);
//					}
//
//				}, event -> {
//					resultFuture.complete(false);
//
//				});
//
//		return resultFuture;
//	}
	
	public String getTranslation(String key,Object ... params) {
		try {
			return UcmdbI18NProvider.getTranslation(key, params);
		} catch (Exception e) {
			return key ;
		}
	}
}
