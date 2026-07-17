package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;

public class LambdaRouteHopEditComponent extends AbstractAceElementEditComponent<InvLambdaRouteHop> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1240631385794896081L;

	public LambdaRouteHopEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvLambdaRouteHopService(), elementId, PossibleNodeType.WDM, gmapBuilder,
				InvLambdaRouteHop.class);
	}

	@Override
	protected void saveAction() throws UcmdbException {
//		UcmdbServices.getInstance().getThreeGLocationAreaService().saveThreeGLocationArea(this.editedElement.toThreeGLocationArea(), getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UI.getCurrent().navigate("inv/lambda-route/" + this.editedElement.getName() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getName(), AppRouteConstant.INV_LAMBDA_ROUTE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return null;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();

		elementDetailsLayout.add(new VerticalLayout(elementPropertiesformLayout));
		elementDetailsLayout.addClassName("verticalLayout-resize");
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
	}

	@Override
	public boolean includeMap() {
 		return false;
	}

	@Override
	protected InvLambdaRouteHop loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvLambdaRouteHopService()
					.findByNameAndVersionId(elementObjectId, getSelectedVersionId());
		else
			this.editedElement = new InvLambdaRouteHop();
		invElementBinder = new Binder<InvLambdaRouteHop>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

}