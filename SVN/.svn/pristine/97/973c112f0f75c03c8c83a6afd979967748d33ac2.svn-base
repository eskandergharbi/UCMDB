package com.nettom.ace.ucmdb.domain.service.common.kpi;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.common.kpi.InvNepKqiTroubleTicket;
import com.nettom.ace.ucmdb.domain.repository.common.kpi.InvNepKqiTroubleTicketRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvNepKqiTroubleTicketService extends UcmdbGenericEntityService<InvNepKqiTroubleTicket, String, InvNepKqiTroubleTicketRepository> {

	public InvNepKqiTroubleTicket findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
	// return all trouble tickets
	public List<InvNepKqiTroubleTicket> findAllById(Set<String> ids) {
		return getRepository().findAllById(ids);
	}
}
