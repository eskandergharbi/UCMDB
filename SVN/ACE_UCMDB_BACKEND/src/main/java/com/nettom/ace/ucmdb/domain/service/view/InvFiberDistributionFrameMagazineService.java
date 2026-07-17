package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.repository.view.InvFiberDistributionFrameMagazineRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.OdfMagazineService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvFiberDistributionFrameMagazineService extends UcmdbGenericEntityService<InvFiberDistributionFrameMagazine, String, InvFiberDistributionFrameMagazineRepository> {
	
	@Autowired
	private OdfMagazineService odfMagazineService;
	
	public List<InvFiberDistributionFrameMagazine> findByCabinetId(String cabinet) {
		return findAnyMatching(QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.cabinetId.eq(cabinet));
	}
	
	@Transactional
	@Override
	public InvFiberDistributionFrameMagazine save(InvFiberDistributionFrameMagazine magazine) {
		odfMagazineService.saveOdfMagazine(magazine);
		return magazine;
	}
	
	@Transactional
	@Override
	public void delete(InvFiberDistributionFrameMagazine magazine) {
		try {
			odfMagazineService.deleteOdfMagazine(magazine);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	
	public void validateMagazineName(String name, String id, String odfId, String odfCabinetId) throws ValidationException {
	    if (name == null || id == null || odfId == null) {
	        throw new ValidationException(UcmdbI18nManager.getTextParam("exception.invalid.parameters.magazine"));
	    }
	    
	    List<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance()
	            .getOdfCabinetService().findByOdfId(odfId);
	    for (OdfCabinet c : odfCabinets) {
	        List<OdfMagazine> odfMagazines = UcmdbServiceProvider.getInstance()
		            .getOdfMagazineService().findByCabinetId(c.getId());
	        
	        for (OdfMagazine m : odfMagazines) {
	            if (m.getName().equals(name) && !m.getId().equals(id)) {
	                throw new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.magazine", m.getName()));
	            }
	        }
	    }
	}

	List<InvFiberDistributionFrameMagazine> findByCabinetAndCabinetName(String cabinetId, String cabinetName){
		return findAnyMatching(QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.cabinetId.eq(cabinetId).and(QInvFiberDistributionFrameMagazine.invFiberDistributionFrameMagazine.odfCabinetName.eq(cabinetName)));
	}
}
