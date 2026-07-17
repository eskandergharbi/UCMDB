package com.nettom.ace.ucmdb.domain.service.network;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QInvMdfMagazine;
import com.nettom.ace.ucmdb.domain.repository.network.InvMdfMagazineRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvMdfMagazineService extends UcmdbGenericEntityService<InvMdfMagazine, String, InvMdfMagazineRepository>{

	@Autowired
	private MdfMagazineService mdfMagazineService;
	
	@Transactional
	@Override
	public void delete(InvMdfMagazine invMdfMagazine) {
		try {
			mdfMagazineService.deleteMdfMagazine(invMdfMagazine);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}

	@Transactional
	@Override
	public InvMdfMagazine save(InvMdfMagazine invMdfMagazine) {
		 try {
			mdfMagazineService.saveMdfMagazine(invMdfMagazine);
		} catch (UcmdbException msg) {
			msg.printStackTrace();
		}
		 
		return invMdfMagazine;
	}
	List<InvMdfMagazine> findByNodeIdAndName(String nodeId, String magazineName){
		return findAnyMatching(QInvMdfMagazine.invMdfMagazine.nodeId.eq(nodeId).and(QInvMdfMagazine.invMdfMagazine.name.eq(magazineName)));
	}

	List<InvMdfMagazine> findByCabinetAndCabinetName(String cabinetId, String cabinetName){
		return findAnyMatching(QInvMdfMagazine.invMdfMagazine.cabinet.eq(cabinetId).and(QInvMdfMagazine.invMdfMagazine.cabinetName.eq(cabinetName)));
	}

	public boolean vali(InvMdfMagazine item, MdfCabinet value, Mdf mdf) {
		return false;
		
	}
	
	
	
	public void validateMagazineName(String name, String id, String mdfId,String mdfCabinetId) throws ValidationException {
 	    if (name == null || id == null || mdfId == null ) {
	        throw new ValidationException(UcmdbI18nManager.getTextParam("exception.invalid.parameters.magazine"));
	    }
	    List<MdfCabinet> cabinets = UcmdbServiceProvider.getInstance()
	            .getMdfCabinetService().findByMdfId(mdfId);

	    for (MdfCabinet c : cabinets) {
	        List<InvMdfMagazine> magazines = findByCabinetAndCabinetName(c.getId(), c.getName());

	        for (InvMdfMagazine m : magazines) {
	        	if (m.getName().equalsIgnoreCase(name)
	                    && !m.getId().equals(id)
				 && m.getCabinet().equals(mdfCabinetId) ) {
	                throw new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.magazine",name));
	            }
	        }
	    }
	}

}
