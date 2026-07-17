package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.threeg.RouterPiece;
import com.nettom.ace.ucmdb.domain.repository.version.RouterPieceRepository;

@Service
public class RouterPieceService extends UcmdbGenericEntityService<RouterPiece, String, RouterPieceRepository>{
	
	 List<RouterPiece> findByRouter(String routerId){
		 return getRepository().findByRouter(routerId);
	 }

}
