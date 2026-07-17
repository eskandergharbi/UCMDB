package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.ddf.Magazine;
import com.nettom.ace.ucmdb.domain.repository.MagazineRepository;

@Service
public class MagazineService extends FollowedEntityService<Magazine,String,MagazineRepository>{

	public void deleteDdfMagazine(String id, String id_NPT, String id2) {
		// TODO Auto-generated method stub

	}

}
