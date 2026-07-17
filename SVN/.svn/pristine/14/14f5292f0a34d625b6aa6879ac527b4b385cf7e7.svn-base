package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.vaadin.gatanaso.MultiselectComboBox;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class CoreelementEditComponent extends NetworkElementEditComponent<InvCoreElement, CoreelementType>{

	/**
	 *
	 */
	private static final long serialVersionUID = 8991476847353372978L;
	private MultiselectComboBox<FunctionalRole> functionalRoleField;
	private Set<String> functionalRoles;


	public CoreelementEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvCoreElementService(), elementId, PossibleNodeType.COREELEMENT, mapBuilder,InvCoreElement.class, queryParameters.getParameters());
	}
	@Override
	protected DataProvider<CoreelementType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchCoreelementTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {

		//updateFunctionalRolesFromField();

		UcmdbServices.getInstance()
			.getCoreElementService()
			.saveCoreElement(
				this.getInvNode(),
				getSelectedVersionId(),
				false
			);

		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToEditForm(
			this.editedElement.getObjectId(),
			AppRouteConstant.INV_CORE_ELEMENT
		);
	}


	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.COREELEMENT;
	}

	@Override
	protected VerticalLayout getElementPropertiesLayout() {
		VerticalLayout layout = super.getElementPropertiesLayout();
		functionalRoleField = new MultiselectComboBox<FunctionalRole>(UcmdbConstant.FUNCTIONALROLES);
		functionalRoleField.setItemLabelGenerator(new ItemLabelGenerator<FunctionalRole>() {

			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(FunctionalRole item) {
				if(item == null) {
					return "";
				}
				return item.getName();
			}
		});
		List<FunctionalRole> functionalRoles = UcmdbServices.getInstance().getFunctionalRoleService().findAll();
		functionalRoleField.setItems(functionalRoles);
		getInvElementBinder().forField(functionalRoleField).bind(InvCoreElement::getFunctionalRoles,InvCoreElement::setFunctionalRoles);
		Set<FunctionalRole> selectedFunctionalRoles = new HashSet<FunctionalRole>();
		try {
			selectedFunctionalRoles.addAll(UcmdbServices.getInstance().getInvCoreElementService().findSelectedFunctionalRoles(this.editedElement));
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}

		functionalRoleField.setValue(selectedFunctionalRoles);
		functionalRoleField.setWidthFull();
		functionalRoleField.setEnabled(false);
		modelField.addValueChangeListener(listener->{
			selectedFunctionalRoles.clear();
			selectedFunctionalRoles.addAll(UcmdbServices.getInstance().getFunctionalRoleService().findByCoreElementType(this.editedElement.getTypeId()));
			functionalRoleField.setValue(selectedFunctionalRoles);

		});
		addFieldToPropertiesLayout(functionalRoleField);
		return layout;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getCoreElementLayerService().getLayerId();
	}

	private void updateFunctionalRolesFromField() {
		if (functionalRoleField.getValue() != null) {
			functionalRoles = functionalRoleField.getValue()
				.stream()
				.map(FunctionalRole::getId) 
				.collect(Collectors.toSet());
		} else {
			functionalRoles = new HashSet<>();
		}
	}

}
