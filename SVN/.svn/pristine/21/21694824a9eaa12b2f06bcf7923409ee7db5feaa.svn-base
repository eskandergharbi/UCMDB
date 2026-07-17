package com.nettom.ace.ucmdb.ui.page.ne;

import org.springframework.beans.factory.annotation.Qualifier;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;

public class NetworkElementPage<E extends PersistentEntity<ID>, ID> extends UcmdbAbstractPage<E, ID> {

	private static final long serialVersionUID = 1L;

	public NetworkElementPage(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(entityService, googleMapOverlay);
	}
}