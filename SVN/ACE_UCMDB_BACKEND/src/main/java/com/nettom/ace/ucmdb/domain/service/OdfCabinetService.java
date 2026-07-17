package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.repository.version.OdfCabinetRepository;
import com.nettom.ace.ucmdb.domain.service.network.OdfMagazineService;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.CabinetsNamingRules;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OdfCabinetService extends FollowedEntityService<OdfCabinet,String,OdfCabinetRepository> {

	
	@Autowired
	private OdfMagazineService odfMagazineService;

	
	@Transactional
	public void deleteOdfCabinet(InvFiberDistributionFrameCabinet cabinet) throws UcmdbException{
		
		Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(cabinet.getOdfId());
		OdfCabinet odfCabinet = null;

		if (cabinet.getId() != null) {
			odfCabinet = loadById(cabinet.getId());
			if (odfCabinet == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "OdfCabinet"));
			}
		}
		if(odf == null)
		throw new NoElementFoundException(
				UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "OdfCabinet"));
		List<InvFiberDistributionFrameMagazine> odfMagazines = UcmdbServiceProvider.getInstance().getInvFiberDistributionFrameMagazineService().findByCabinetId(cabinet.getId());
		for (InvFiberDistributionFrameMagazine magazine : odfMagazines)
			UcmdbServiceProvider.getInstance().getOdfMagazineService().checkDeleteOdfMagazine(magazine, odf.getVersionId());
		
		List<InvFiberDistributionFrameMagazine> magazinesToDelete = new ArrayList<InvFiberDistributionFrameMagazine>(odfMagazines);
		for (InvFiberDistributionFrameMagazine magazine : magazinesToDelete)
			UcmdbServiceProvider.getInstance().getOdfMagazineService().deleteOdfMagazine(magazine);
		
		delete(odfCabinet);
	}
	public List<OdfCabinet> findByOdfId(String odfId){
		if(odfId==null)
			return Collections.emptyList();
		return findAnyMatching(QOdfCabinet.odfCabinet.odfId.eq(odfId));
	}
	
	@Transactional
	public void saveOdfCabinet(InvFiberDistributionFrameCabinet cabinet) throws UcmdbException{
		
		Odf odfBean = null;
		if (cabinet.getOdfId() != null) {
			odfBean = UcmdbServiceProvider.getInstance().getOdfService().loadById(cabinet.getOdfId());

			if (odfBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Odf"));
			}
		}  
		
		// check if the cabinet is new or need update
		OdfCabinet currentCabinet = null;
		if(cabinet.getId() != null)
			currentCabinet = loadById(cabinet.getId());
		
		// check cabinet size if positive
		if(cabinet.getRowSize() <= 0)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.row.size.cabinet"));
			e.setCat(Category.MUST_BE_POSITIVE_NB);
		}
		
		if(cabinet.getColumnSize() <= 0)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.column.size.cabinet"));
			
			e.setCat(Category.MUST_BE_POSITIVE_NB);
		}
		
		// check cabinet name uniqueness within the same ODF
		validateCabinetName(cabinet);
		
		if(currentCabinet == null) // new cabinet
		{
			currentCabinet = new OdfCabinet();
			currentCabinet.setId(getIdStatic());
		}
		else
		// update the existing
		{
			// check if row/column size are modified
			if(currentCabinet.getRowSize() != cabinet.getRowSize() || currentCabinet.getColumnSize() != cabinet.getColumnSize())
			{
				for (OdfMagazine magazine : odfMagazineService.findByCabinetId(currentCabinet.getId()))
				{
					if(((magazine.getRowSize() + magazine.getStartRowIndex() - 1) > cabinet.getRowSize())
					        || ((magazine.getColumnSize() + magazine.getStartColumnIndex() - 1) > cabinet.getColumnSize())) {
					ValidationException e = new ValidationException(UcmdbI18nManager.getTextParam("exception.new.size.cabinet"));
					e.setCat(Category.IS_NOT_SUFFISIENT);
					}

				}
			}
			
			if(currentCabinet.getRowStartingIndex() != cabinet.getRowStartingIndex() || currentCabinet.getColumnStartingIndex() != cabinet.getColumnStartingIndex())
			{
				if( odfMagazineService.findByCabinetId(currentCabinet.getId()).size() > 0)
				{
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.not.allowed.cabinet",cabinet.getName()));
					e.setCat(Category.IS_NOT_SUFFISIENT);
				}
			}
		}
		
		currentCabinet.setName(cabinet.getName());
		
		currentCabinet.setRowSize(cabinet.getRowSize());
		currentCabinet.setColumnSize(cabinet.getColumnSize());
		currentCabinet.setRowStartingIndex(cabinet.getRowStartingIndex());
		currentCabinet.setColumnStartingIndex(cabinet.getColumnStartingIndex());
		currentCabinet.setOdfId(odfBean.getID_NPT());
		currentCabinet.setNamingRule(cabinet.getNamingRule());
		currentCabinet.setNamingRulePattern(cabinet.getNamingRulePattern());
		super.save(currentCabinet);
		
	}
	
	public void validateCabinetName(InvFiberDistributionFrameCabinet newOdfCabinet) throws ValidationException {
		Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(newOdfCabinet.getOdfId());
	    for (OdfCabinet c : findByOdfId(odf.getId())) {
	        if (c.getName().equalsIgnoreCase(newOdfCabinet.getName()) && !c.getId().equals(newOdfCabinet.getId())) {
	            ValidationException e = new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.cabinet",c.getName()));
	            e.setCat(Category.SAME_DATA);
	            throw e;
	        }
	    }
	}
	
	public Set<String> getFreePositionsOnOdfCabinet(OdfCabinet cabinet, String magazineId) {
		
		Set<String> freePositionOnCabinet = new HashSet<String>();
		List<OdfMagazine> odfMagazines = new ArrayList<OdfMagazine>();
		
		for (int row = cabinet.getRowStartingIndex(); row < (cabinet.getRowSize() + cabinet.getRowStartingIndex()); row++)
			for (int column = cabinet.getColumnStartingIndex(); column < (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()); column++)
				freePositionOnCabinet.add(row + "-" + column);
		odfMagazines = UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(cabinet.getId());
		for (OdfMagazine m : odfMagazines)
		{
			if(!m.getId().equals(magazineId))
				for (int row = m.getStartRowIndex(); row < m.getStartRowIndex() + m.getRowSize(); row++)
					for (int column = m.getStartColumnIndex(); column < m.getStartColumnIndex() + m.getColumnSize(); column++)
						freePositionOnCabinet.remove(row + "-" + column);
		}
		
		return freePositionOnCabinet;
	}
	public OdfCabinet findByName(String cabinetName) {
		return getRepository().findByName(cabinetName);
	}
	
	public OdfCabinet findByNameAndOdfId(String name, String odfId) {
		return getRepository().findByNameAndOdfId(name, odfId);
	}
	public void checkAndUpdateFtpSize( String ftpId, String apId,String versionId) throws UcmdbException {
		
		
			//Odf ftp = loadById (ftpId);
			//Odf ap =loadById(apId);
			
			int maxCabinetColumnSize = 0;
			int maxCabinetRowSize = 0;
			int maxMagazineColumnSize = 0;
			int maxMagazineRowSize = 0;
			
			Collection<OdfCabinet> ftpCabinets =findByOdfId(ftpId);
			Collection<OdfCabinet> apCabinets = findByOdfId(apId);
			
			if(apCabinets != null && !apCabinets.isEmpty())
			{
				for (OdfCabinet odfCabinet : apCabinets)
				{
					if(odfCabinet.getColumnSize() > maxCabinetColumnSize)
						maxCabinetColumnSize = odfCabinet.getColumnSize();
					if(odfCabinet.getRowSize() > maxCabinetRowSize)
						maxCabinetRowSize = odfCabinet.getRowSize();
					
					List<OdfMagazine> magazines = UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(odfCabinet.getId());
					if(magazines != null && !magazines.isEmpty())
						for (OdfMagazine odfMagazine : magazines)
						{
							if(odfMagazine.getColumnSize() > maxMagazineColumnSize)
								maxMagazineColumnSize = odfMagazine.getColumnSize();
							if(odfMagazine.getRowSize() > maxMagazineRowSize)
								maxMagazineRowSize = odfMagazine.getRowSize();
						}
					
				}
				for (OdfCabinet odfCabinet : ftpCabinets)
				{
					OdfCabinet cabinet = (OdfCabinet) odfCabinet.clone();
					boolean saveCabinet = false;
					if(cabinet.getColumnSize() < maxCabinetColumnSize)
					{
						cabinet.setColumnSize(maxCabinetColumnSize);
						saveCabinet = true;
					}
					if(cabinet.getRowSize() < maxCabinetRowSize)
					{
						cabinet.setRowSize(maxCabinetRowSize);
						saveCabinet = true;
					}
					
					if(saveCabinet)
					{
						
							saveOdfCabinetCfg(cabinet, ftpId, versionId);
						
					}
					List<OdfMagazine> magazines = UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(odfCabinet.getId());
					if(magazines != null && !magazines.isEmpty())
						for (OdfMagazine odfMagazine : magazines)
						{
							OdfMagazine magazine = (OdfMagazine) odfMagazine.clone();
							boolean saveMagazine = false;
							if(magazine.getColumnSize() < maxMagazineColumnSize)
							{
								magazine.setColumnSize(maxMagazineColumnSize);
								saveMagazine = true;
							}
							if(magazine.getRowSize() < maxMagazineRowSize)
							{
								magazine.setRowSize(maxMagazineRowSize);
								saveMagazine = true;
							}
							if(saveMagazine)
							{
								
									UcmdbServiceProvider.getInstance().getOdfMagazineService().saveOdfMagazineCfg(magazine, ftpId, versionId);
								
							}
						}
					//odfCabinet.setMagazines(magazines);
				
			
				}}
		
	}
public OdfCabinet saveOdfCabinetCfg(OdfCabinet cabinet, String odfId, String versionId) throws UcmdbException {
		
		
		Odf odf = versionService.getOdf(versionId,odfId);
		
		if(odf == null)
			throw new UcmdbException("ODF not found!");
		
		if(cabinet == null)
			throw new UcmdbException("cabinet should be not null!");
		
		// check if the cabinet is new or need update
		OdfCabinet currentCabinet = loadById(cabinet.getId());
		
		// check cabinet size if positive
		if(cabinet.getRowSize() <= 0)
			throw new UcmdbException("Row size should be a positive number");
		
		if(cabinet.getColumnSize() <= 0)
			throw new UcmdbException("Column size should be a positive number");
		List<OdfCabinet> odfCabinets=	findByOdfId(odfId);
		
		// check cabinet name uniqueness within the same ODF
		for (OdfCabinet c : odfCabinets)
		{
			if(c.getName().equalsIgnoreCase(cabinet.getName()) && !c.getId().equals(cabinet.getId()))
				throw new UcmdbException("A cabinet with the same name already exist in the ODF: " + odf.getName());
		}
		
		if(currentCabinet == null) // new cabinet
		{
			currentCabinet = new OdfCabinet();
			currentCabinet.setId(getIdStatic());
		}
		else
		// update the existing
		{
			List<OdfMagazine> magazines = UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(currentCabinet.getId());
			
			// check if row/column size are modified
			if(currentCabinet.getRowSize() != cabinet.getRowSize() || currentCabinet.getColumnSize() != cabinet.getColumnSize())
			{
				
				for (OdfMagazine magazine : magazines)
				{
					if(((magazine.getRowSize() + magazine.getStartRowIndex() - 1) > cabinet.getRowSize())
					        || ((magazine.getColumnSize() + magazine.getStartColumnIndex() - 1) > cabinet.getColumnSize()))
						throw new UcmdbException("new size is not sufficient to hold current magazines!");
				}
			}
			
			if(currentCabinet.getRowStartingIndex() != cabinet.getRowStartingIndex() || currentCabinet.getColumnStartingIndex() != cabinet.getColumnStartingIndex())
			{
				if( magazines.size() > 0)
				{
					UcmdbException e = new UcmdbException("not allowed to change cabinet " + cabinet.getName() + " row/column starting index as it contains magazines!");
					e.setCat(Category.IS_NOT_SUFFISIENT);
					throw e;
				}
			}
		}
		
		currentCabinet.setName(cabinet.getName());
		
		currentCabinet.setRowSize(cabinet.getRowSize());
		currentCabinet.setColumnSize(cabinet.getColumnSize());
		currentCabinet.setRowStartingIndex(cabinet.getRowStartingIndex());
		currentCabinet.setColumnStartingIndex(cabinet.getColumnStartingIndex());
		currentCabinet.setOdfId(odf.getID_NPT());
		currentCabinet.setNamingRule(cabinet.getNamingRule());
		currentCabinet.setNamingRulePattern(cabinet.getNamingRulePattern());
		save(currentCabinet);
		//getAddPersister().addOdfCabinet(currentCabinet);
		
		return currentCabinet;
	}
public void copyOdfCabinetAndMagazineCfg(String srcOdfId, Set<String> destOdfIds, String versionId) throws UcmdbException {
	List<Odf> destOdfs=UcmdbServiceProvider.getInstance().getOdfService().findAnyMatching(QOdf.odf.id.in(destOdfIds));
	if(srcOdfId != null && destOdfs != null && versionId != null)
	{
		StringBuffer operationBuffer = new StringBuffer();
		Odf srcOdfBean = versionService.getOdf(versionId,srcOdfId);
		if(srcOdfBean == null)
			throw new UcmdbException("Selected Odf does not exist any more");
		List<OdfCabinet> odfCabinets=UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(srcOdfBean.getId());
		if(odfCabinets == null || odfCabinets.size()== 0)
			throw new UcmdbException("Selected Odf does not have any defined cabinets");
		
		for (Odf odfBean : destOdfs)
		{
			Odf existingOdfBean = versionService.getOdf(versionId,odfBean.getID_NPT());
			if(existingOdfBean == null)
			{
				operationBuffer.append("Error : Odf " + odfBean.getName() + "does not exist any more.");
				continue;
			}
			List<OdfCabinet> odfCabinets_=UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(existingOdfBean.getId());
			if(odfCabinets_ != null && odfCabinets_.size() > 0)
			{
				operationBuffer.append("Error : Odf " + odfBean.getName() + "already have cabinets.");
				continue;
			}
			
			List<OdfCabinet> newCabinets = _copyOdfCabinets(odfCabinets);
			List<OdfMagazine> allNewMagazines = new ArrayList<OdfMagazine>();
			if(newCabinets != null)
			{
				for (OdfCabinet odfCabinet : newCabinets)
				{
					List<OdfMagazine> magazines = odfCabinet.getOdfMagazines();
				//	odfCabinet.setMagazines(null);
					OdfCabinet cabinet = saveOdfCabinetCfg(odfCabinet, existingOdfBean.getID_NPT(), versionId);
					if(cabinet != null)
					{
						for (OdfMagazine odfMagazine : magazines)
						{
							odfMagazine.setCabinet(cabinet.getId());
							allNewMagazines.add(odfMagazine);
						}
					}
				}
				
				for (OdfMagazine odfMagazine : allNewMagazines)
				{
				UcmdbServiceProvider.getInstance().getOdfMagazineService().	saveOdfMagazineCfg(odfMagazine, existingOdfBean.getID_NPT(), versionId);
				}
			}
		}
	}
}

private List<OdfCabinet> _copyOdfCabinets(Collection<OdfCabinet> odfCabinets) {
	List<OdfCabinet> res = new ArrayList<OdfCabinet>();
	if(odfCabinets != null)
	{
		for (OdfCabinet cabinet : odfCabinets)
		{
			OdfCabinet newCabinet = new OdfCabinet();
			newCabinet.setName(cabinet.getName());
			newCabinet.setRowSize(cabinet.getRowSize());
			newCabinet.setColumnSize(cabinet.getColumnSize());
			List<OdfMagazine> magazines = UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(cabinet.getId());
			newCabinet.setOdfMagazines(_copyMagazines(magazines, newCabinet));
			
			newCabinet.setRowStartingIndex(cabinet.getRowStartingIndex());
			newCabinet.setColumnStartingIndex(cabinet.getColumnStartingIndex());
			newCabinet.setNamingRule(cabinet.getNamingRule());
			newCabinet.setNamingRulePattern(cabinet.getNamingRulePattern());
			res.add(newCabinet);
		}
	}
	return res;
}

private List<OdfMagazine> _copyMagazines(List<OdfMagazine> odfMagazines, OdfCabinet newCabinet) {
	List<OdfMagazine> res = new ArrayList<OdfMagazine>();
	if(odfMagazines != null)
	{
		for (OdfMagazine magazine : odfMagazines)
		{
			OdfMagazine newMagazine = new OdfMagazine();
			newMagazine.setName(magazine.getName());
			newMagazine.setCabinet(newCabinet.getId());
			newMagazine.setColumnSize(magazine.getColumnSize());
			newMagazine.setRowSize(magazine.getRowSize());
			newMagazine.setStartColumnIndex(magazine.getStartColumnIndex());
			newMagazine.setStartRowIndex(magazine.getStartRowIndex());
			newMagazine.setMagazineType(magazine.getMagazineType());
			newMagazine.setPortType(magazine.getPortType());
			newMagazine.setConnectorType(magazine.getConnectorType());
			res.add(newMagazine);
		}
	}
	return res;
}


}
