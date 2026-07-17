package com.nettom.ace.ucmdb.ui.views.container;

import org.springframework.beans.factory.annotation.Qualifier;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.common.AbstractSubPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.RouterLayout;

/**
 *
 * @author Manita
 *
 * @param <E>
 * @param <ID>
 */

public abstract class RanInterfaceAbstractPage<E extends PersistentEntity<ID>, ID> extends AbstractSubPage<E, ID>
implements BeforeEnterObserver, RouterLayout
{

	private static final long serialVersionUID = 1L;
	
	protected static final String RAN_INTERFACES = getTranslation("ucmdb.page.tab.ranInterfaces");
	protected String NEW_RAN_INTERFACE= getTranslation("ucmdb.new.ran.interface");
	protected String EDIT=getTranslation("ucmdb.edit.ran.interface");

	public RanInterfaceAbstractPage(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);

	}

	public RanInterfaceAbstractPage(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService) {
		super(entityService);
	}

	@Override
	protected String getSubParamName() {
		return UcmdbConstant.RAN_INTERFACE_NAME;
	}

}
