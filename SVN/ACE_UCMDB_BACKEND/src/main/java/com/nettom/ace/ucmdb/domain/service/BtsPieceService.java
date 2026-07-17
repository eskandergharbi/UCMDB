package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBtsPiece;
import com.nettom.ace.ucmdb.domain.repository.version.BtsPieceRepository;

@Service
public class BtsPieceService extends UcmdbGenericEntityService<BtsPiece, String, BtsPieceRepository>{
	
	public List<BtsPiece> findByBts(String btsId) {
		return getJPAQueryFactory().selectFrom(QBtsPiece.btsPiece)
				.where(QBtsPiece.btsPiece.bts.eq(btsId))
				.fetch();
	}
	
	
	public BtsPiece findProtectedPiece(BtsPiece piece) {
		String protected_id = piece.getProtectedPieceId();
		
		if (protected_id != null) {
			return getRepository().findById(protected_id).orElse(null);
		}
		
		return null;
	}
	
	
	public Boolean isProtectedPiece(BtsPiece piece) {
		return findProtectedPiece(piece) != null;
	}
	
	public List<BtsPiece> findByRouteContainingLevel1Link(String l1linkid) {
		return getJPAQueryFactory().selectFrom(QBtsPiece.btsPiece)
				.where(QBtsPiece.btsPiece.route.contains(l1linkid)).fetch();
	}
}
