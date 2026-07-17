package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.gsm.MfsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QMfsPiece;
import com.nettom.ace.ucmdb.domain.repository.version.MfsPieceRepository;

@Service
public class MfsPieceService  extends UcmdbGenericEntityService<MfsPiece, String, MfsPieceRepository> {
	
	public MfsPiece getMfsMainProtectedPiece(MfsPiece mfsPiece) {
		
		if(mfsPiece.getProtectedPieceId() != null)
		{
			return getRepository().findById(mfsPiece.getProtectedPieceId()).orElse(null);
		}
		return null;
	}
	
	public List<MfsPiece> findByRouteContainingLevel1Link(String l1linkid) {
		return getJPAQueryFactory().selectFrom(QMfsPiece.mfsPiece)
				.where(QMfsPiece.mfsPiece.route.contains(l1linkid)).fetch();
	}
}
