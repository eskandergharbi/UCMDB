package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvRoutingAreaRepository extends UcmdbAbstractEntityRepository<InvRoutingArea, String>{

	InvRoutingArea findByObjectIdAndVersionIdAndDType(String editedelementId, String selectedVersionId, String string);
	}
