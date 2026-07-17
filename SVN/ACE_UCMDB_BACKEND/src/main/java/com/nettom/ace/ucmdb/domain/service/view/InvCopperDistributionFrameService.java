package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.repository.network.MdfRepository;
import com.nettom.ace.ucmdb.domain.repository.view.InvCopperDistributionFrameRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;

@Service
public class InvCopperDistributionFrameService
		extends NetworkElementService<InvCopperDistributionFrame, String, InvCopperDistributionFrameRepository> {
	
	@Autowired
	private MdfService mdfService;
	@Autowired
    private MdfRepository mdfRepository; 
	@Override
	public void delete(InvCopperDistributionFrame invCopperDistributionFrame) {
		try {
			mdfService.deleteMdf(invCopperDistributionFrame);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	// Méthode ajoutée
    public List<InvCopperDistributionFrame> findAllByVersion(String versionId) {
        if (versionId == null || versionId.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return getRepository().findAllByVersionId(versionId);
    }
    @Transactional 
    public void copyConfiguration(InvCopperDistributionFrame src, Set<InvCopperDistributionFrame> targets) throws UcmdbException {
        List<Mdf> targetMdfs = targets.stream()
                .map((InvCopperDistributionFrame target) -> { 
                    return mdfRepository.findById(target.getId())
                            .orElseThrow(() -> new RuntimeException("Target MDF not found for ID: " + target.getId()));
                })
                .collect(Collectors.toList());
        
        mdfService.copyMdfCabinetAndMagazineCfg(
                src.getId(), 
                targetMdfs, 
                src.getVersionId()
        );
    }
}