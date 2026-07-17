package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.repository.view.InvOdfRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvOdfService extends NetworkElementService<InvFiberDistributionFrame, String, InvOdfRepository> {
	

	@Override
	public void delete(InvFiberDistributionFrame invFiberDistributionFrame) {
		try {
			UcmdbServiceProvider.getInstance().getOdfService().deleteOdf(invFiberDistributionFrame);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	@Transactional
	public void copyConfiguration(InvFiberDistributionFrame src, Set<InvFiberDistributionFrame> targets) throws UcmdbException {
	    System.out.println(">>> [SERVICE ODF] Début copyConfiguration");

	    // 1. Récupérer l'Odf source (entité) via OdfService
	    Odf sourceOdf = UcmdbServiceProvider.getInstance().getOdfService().loadById(src.getId());
	    if (sourceOdf == null) {
	        throw new UcmdbException("Source ODF not found with ID: " + src.getId());
	    }

	    // 2. Transformer les cibles (vues) en entités Odf
	    List<Odf> targetOdfs = targets.stream()
	        .map(target -> UcmdbServiceProvider.getInstance().getOdfService().loadById(target.getId()))
	        .filter(odf -> odf != null) // Filtrer les Odf non trouvés
	        .collect(Collectors.toList());

	    System.out.println(">>> [SERVICE ODF] Appel de la logique de copie pour " + targetOdfs.size() + " cibles");
	    
	    // 3. Appeler la méthode de copie dans OdfService
	    UcmdbServiceProvider.getInstance().getOdfService().copyOdfCabinetAndMagazineCfg(
	        sourceOdf.getId(), 
	        targetOdfs, 
	        src.getVersionId()
	    );
	}
}
