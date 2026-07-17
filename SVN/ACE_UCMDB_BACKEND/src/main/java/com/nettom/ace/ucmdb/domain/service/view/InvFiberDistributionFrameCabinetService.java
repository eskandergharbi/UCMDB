package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.repository.view.InvFiberDistributionFrameCabinetRepository;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvFiberDistributionFrameCabinetService extends UcmdbGenericEntityService<InvFiberDistributionFrameCabinet, String, InvFiberDistributionFrameCabinetRepository> {
	
	@Autowired
	private OdfCabinetService odfCabinetService;
	@Transactional
	@Override
	public InvFiberDistributionFrameCabinet save(InvFiberDistributionFrameCabinet fiberDistributionFrameCabinet) {
		try {
			odfCabinetService.saveOdfCabinet(fiberDistributionFrameCabinet);
		} catch (UcmdbException msg) {
			msg.printStackTrace();
		}

		return fiberDistributionFrameCabinet;
	}
	
	public void validateCabinetName(String name, String id, String odfId) throws ValidationException {
		Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(odfId);
		List<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(odf.getId());
	    for (OdfCabinet c : odfCabinets) {
	        if (c.getName().equalsIgnoreCase(name) && !c.getId().equals(id)) {
	            ValidationException e = new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.cabinet",c.getName()));
	            e.setCat(Category.SAME_DATA);
	            throw e;
	        }
	    }
	}
	
	@Override
	public void delete(InvFiberDistributionFrameCabinet cabinet) {
		try {
			odfCabinetService.deleteOdfCabinet(cabinet);
		} catch (UcmdbException msg) {
			msg.printStackTrace();
		}
	}

}
