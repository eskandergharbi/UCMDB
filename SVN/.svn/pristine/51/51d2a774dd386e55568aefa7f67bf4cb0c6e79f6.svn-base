package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.repository.view.InvOntRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.network.OntService;

@Service
public class InvOntService extends NetworkElementService<InvOnt, String, InvOntRepository> {
	@Autowired
	private OntService ontService;

	@Override
	public InvOnt save(InvOnt invNode) {
		  try {
			  ontService.saveOnt(invNode, invNode.getVersionId(), false);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		  return loadById(invNode.getId());
	}
}
