package com.nettom.ace.ucmdb.ui.views.container.staticelement.kqiticketmanagement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.common.kpi.InvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.data.binder.Binder;

public class KQITicketEditComponent extends AbstractAceElementEditComponent<InvNepKqiTroubleTicket> {

	private static final long serialVersionUID = -3310368521239893653L;

	public KQITicketEditComponent(String elementObjectId) {
		super(UcmdbServices.getInstance().getInvNepKqiTroubleTicketService(), elementObjectId, InvNepKqiTroubleTicket.class);
	}

	@Override
	protected Component getElementPropertiesLayout() {
		invElementBinder = new Binder<>(InvNepKqiTroubleTicket.class);
		invElementBinder.setBean(editedElement);
		super.getElementPropertiesLayout();

		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Customer;
	}

	@Override
	protected void saveAction() throws UcmdbException {

	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected InvNepKqiTroubleTicket loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvNepKqiTroubleTicketService().findById(elementObjectId);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvNepKqiTroubleTicket();
		}

		invElementBinder = new Binder<InvNepKqiTroubleTicket>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public Binder<InvNepKqiTroubleTicket> getBinder() {
		return invElementBinder;
	}
}
