package com.nettom.ace.ucmdb.ui.explorer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

import com.mobinets.nep.client.backend.service.EntityService;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.gis.spi.service.AbstractEntityFeatureService;
import com.nettom.ace.gis.spi.service.EmbededLatLngGeometryFeatureService;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.ui.physicalConfiguration.PhysicalConfigurationLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.EntityPath;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

/**
 * 
 * @author Manita
 *
 * @param <E>  instance of network element
 * @param <ID>
 */
public class NetworkElementEntityCrudView<E extends PersistentEntity<ID>, ID> extends GenericEntityCrudView<E, ID> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	public NetworkElementEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service,
			PossibleNodeType nodeType) {
		super(entityPath, service, nodeType);
	
	}
	public NetworkElementEntityCrudView(EntityPath<E> entityPath, EntityService<E, ID> service,
			PossibleNodeType nodeType,  AbstractEntityFeatureService<?> embededLatLngGeometryFeatureService) {
		super(entityPath, service, nodeType,embededLatLngGeometryFeatureService);
	
	}
	@Override
	protected List<Button> getAdditionalActions(E entity) {
         		if (entity instanceof InvNode) {
			return Arrays.asList(showPhysicalConfigurationAction(entity));
		}
		return Arrays.asList();
	}

	protected Button showPhysicalConfigurationAction(E entity) {

		Button showButton = GridUtils.createShowButton("Show physical configuration", invNode -> {
			if (entity instanceof InvNode) {
				//new ShowPhysicalConfigurationAction((InvNode) entity);
				new PhysicalConfigurationLayout((InvNode) entity);
			}
		}, entity);
		if (!SecurityUtils.isAccessGranted(physicalConfigurationPermission))
			showButton.setEnabled(false);
		else
			showButton.setEnabled(true);

		return showButton;
	}

	public void addActionsColumn(Consumer<E> editAction, Consumer<E> deleteAction, boolean showPhysicalConfig) {
		this.getGrid().addComponentColumn(entity -> {
			HorizontalLayout actions = new HorizontalLayout();

			Button editButton = GridUtils.createEditButton(editAction, entity);
			actions.add(editButton);

			if (!SecurityUtils.isAccessGranted(editPermission))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			Button deleteButton = GridUtils.createDeleteButton(deleteAction, entity);
			actions.add(deleteButton);

			if (!SecurityUtils.isAccessGranted(deletePermission))
				deleteButton.setEnabled(false);
			else
				deleteButton.setEnabled(true);

			List<Button> additionalActions = getAdditionalActions(entity);
			for (Button button : additionalActions) {
				actions.add(button);
			}
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	
}