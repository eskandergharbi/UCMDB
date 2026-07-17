package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.repository.dwdm.FoBufferTubeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class FoBufferTubeService extends UcmdbGenericEntityService<FoBufferTube, String, FoBufferTubeRepository>{

	@Autowired
	private FoStrandService foStrandService;
	
	public Collection<FoBufferTube> findFoBufferTubeByCable(String cable) {
		
		return getRepository().findFoBufferTubeByCable(cable);
	}
	
	
	public void checkFoBufferTubeConnectivity(FoBufferTube bufferTube) throws UcmdbException {
		
		Collection<FoStrand> strands = foStrandService.findFoStrandByCableTube(bufferTube.getId());
		
		if(strands != null)
		{
			for (FoStrand strand : strands)
			{
				if(strand.getBackConnection() != null || strand.getFrontConnection() != null)
					throw new UcmdbException("Strand is Connected");
			}
		}
	}
	
	@Transactional
	public void deleteFoBufferTube(String foBufferTubeId) throws UcmdbException {
		FoBufferTube aFoBufferTube = null;
		if (foBufferTubeId != null)
			aFoBufferTube = loadById(foBufferTubeId);
		
		if(aFoBufferTube != null)
		{
			/*
			 * get transmission link inside bufferTube, check if one or more of those trLink has traffic, in case one or more has traffic stop delete
			 */
			List<FoStrand> strandsToDelete = new ArrayList<FoStrand>();
			
			for (FoStrand entry : foStrandService.findFoStrandByCableTube(foBufferTubeId))
			{
				if(entry.getCableTube() != null)
				{
					if(entry.getCableTube().compareTo(aFoBufferTube.getId()) == 0)
					{
						strandsToDelete.add(entry);
					}
				}
			}
			
			for (FoStrand strand : strandsToDelete)
			{
				UcmdbServiceProvider.getInstance().getFoStrandService().deleteFoStrand(strand.getId());
			}
			delete(aFoBufferTube);
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
	}
	

}
