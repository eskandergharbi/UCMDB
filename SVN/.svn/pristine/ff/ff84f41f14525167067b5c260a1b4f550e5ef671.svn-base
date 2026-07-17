package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinetType;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfCabinet;
import com.nettom.ace.ucmdb.domain.repository.network.MdfCabinetRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MdfCabinetService extends UcmdbGenericEntityService<MdfCabinet, String, MdfCabinetRepository>{


	@Autowired
	private MdfMagazineService mdfMagazineService;
	
	
	public List<MdfCabinet> findByMdfId(String mdfId){
		if(mdfId==null)
			return Collections.emptyList();
		return findAnyMatching(QMdfCabinet.mdfCabinet.mdfId.eq(mdfId));
	}
	
	
	@Transactional
	public void deleteMdfCabinet(MdfCabinet cabinet) throws UcmdbException{
		
		Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(cabinet.getMdfId());
		
		if(mdf == null)
		throw new NoElementFoundException(
				UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "MdfCabinet"));
		
		List<MdfMagazine> mdfMagazines = mdfMagazineService.findByCabinetId(cabinet.getId());
		for (MdfMagazine magazine : mdfMagazines)
			UcmdbServiceProvider.getInstance().getMdfMagazineService().checkDeleteMdfMagazine(magazine, mdf.getVersionId());
		
		List<MdfMagazine> magazinesToDelete = new ArrayList<MdfMagazine>(mdfMagazines);
		for (MdfMagazine magazine : magazinesToDelete)
			mdfMagazineService.delete(magazine);

		delete(cabinet);
	
	}
	@Transactional
	@Override
	public MdfCabinet save(MdfCabinet cabinet) {
		Mdf mdfBean = null;
		if (cabinet.getMdfId() != null) {
			mdfBean = UcmdbServiceProvider.getInstance().getMdfService().loadById(cabinet.getMdfId());

			if (mdfBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mdf"));
			}
		}  
		
		MdfCabinet currentCabinet = null;
			if(cabinet.getId() != null)
			currentCabinet = loadById(cabinet.getId());
			
		// check cabinet name uniqueness within the same Mdf
		validateCabinetName(cabinet);
		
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
		
		
		if(currentCabinet == null) // new cabinet
		{
			currentCabinet = new MdfCabinet();
			currentCabinet.setId(getIdStatic());
		}
		else
			// update the existing
		{
			// check if row/column size are modified
			if(currentCabinet.getRowSize() != cabinet.getRowSize() || currentCabinet.getColumnSize() != cabinet.getColumnSize())
			{
				for (MdfMagazine magazine : mdfMagazineService.findByCabinetId(currentCabinet.getId()))
				{
					if(((magazine.getRowSize() + magazine.getStartRowIndex()) > (cabinet.getRowSize() + cabinet.getRowStartingIndex()))
					        || ((magazine.getColumnSize() + magazine.getStartColumnIndex()) > (cabinet.getColumnSize() + cabinet.getColumnStartingIndex())))
					{
						UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.new.size.cabinet"));
						e.setCat(Category.IS_NOT_SUFFISIENT);
		
					}
					
				}
			}
					
			if(currentCabinet.getRowStartingIndex() != cabinet.getRowStartingIndex() || currentCabinet.getColumnStartingIndex() != cabinet.getColumnStartingIndex())
			{
				if( mdfMagazineService.findByCabinetId(currentCabinet.getId()).size() > 0)
				{
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.not.allowed.cabinet",cabinet.getName()));
					e.setCat(Category.IS_NOT_SUFFISIENT);
				}
			}
		}
		
		currentCabinet.setName(cabinet.getName());
		
		if(cabinet.getCabinetType() != null)
		{
			MdfCabinetType cabinetType = findByCabinetType(cabinet.getCabinetType());
			currentCabinet.setCabinetType(cabinetType.getId());
		}
		else
			currentCabinet.setCabinetType(null);
		
		currentCabinet.setRowSize(cabinet.getRowSize());
		currentCabinet.setColumnSize(cabinet.getColumnSize());
		currentCabinet.setRowStartingIndex(cabinet.getRowStartingIndex());
		currentCabinet.setColumnStartingIndex(cabinet.getColumnStartingIndex());
		currentCabinet.setMdfId(cabinet.getMdfId());
		currentCabinet.setNamingRule(cabinet.getNamingRule());
		currentCabinet.setNamingRulePattern(cabinet.getNamingRulePattern());
		super.save(currentCabinet);
		
		return currentCabinet;
	}
	
	
	MdfCabinetType findByCabinetType(String cabinetType) {
		return getRepository().findByCabinetType(cabinetType);
	}
	
	public Set<String> getFreePositionsOnMdfCabinet(MdfCabinet cabinet, String magazineId) {
		
		Set<String> freePositionOnCabinet = new HashSet<String>();
		
		for (int row = cabinet.getRowStartingIndex(); row < (cabinet.getRowSize() + cabinet.getRowStartingIndex()); row++)
			for (int column = cabinet.getColumnStartingIndex(); column < (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()); column++)
				freePositionOnCabinet.add(row + "-" + column);
		List<MdfMagazine> mdfMagazines = UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(cabinet.getId());
		for (MdfMagazine m : mdfMagazines)
		{
			if(!m.getId().equals(magazineId))
				for (int row = m.getStartRowIndex(); row < m.getStartRowIndex() + m.getRowSize(); row++)
					for (int column = m.getStartColumnIndex(); column < m.getStartColumnIndex() + m.getColumnSize(); column++)
						freePositionOnCabinet.remove(row + "-" + column);
		}
		
		return freePositionOnCabinet;
	}
	

	public void validateCabinetName(MdfCabinet newMdfCabinet) throws ValidationException {
		Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(newMdfCabinet.getMdfId());
	    for (MdfCabinet c : findByMdfId(mdf.getId())) {
	        if (c.getName().equalsIgnoreCase(newMdfCabinet.getName()) && !c.getId().equals(newMdfCabinet.getId())) {
	            ValidationException e = new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.cabinet",c.getName()));
	            e.setCat(Category.SAME_DATA);
	            throw e;
	        }
	    }
	}


	public void validateCabinetName(String name, String id,String mdfId)  throws ValidationException {
		Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(mdfId);
	    for (MdfCabinet c : findByMdfId(mdf.getId())) {
	        if (c.getName().equalsIgnoreCase(name) && !c.getId().equals(id)) {
	            ValidationException e = new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.cabinet",c.getName()));
	            e.setCat(Category.SAME_DATA);
	            throw e;
	        }
	    }
	}

	public MdfCabinet findByName(String cabinetName) {
		return getRepository().findByName(cabinetName);
	}

	public MdfCabinet findByNameAndMdfId(String cabinetName, String mdfId) {
		return getRepository().findByNameAndMdfId(cabinetName, mdfId);
	}


	public List<MdfCabinet> _copyCabinets(Collection<MdfCabinet> mdfCabinets) {
		List<MdfCabinet> res = new ArrayList<MdfCabinet>();
		if(mdfCabinets != null)
		{
			for (MdfCabinet cabinet : mdfCabinets)
			{
				MdfCabinet newCabinet = new MdfCabinet();
				newCabinet.setName(cabinet.getName());
				newCabinet.setRowSize(cabinet.getRowSize());
				newCabinet.setColumnSize(cabinet.getColumnSize());
			//	newCabinet.setMagazines(this._copyMagazines(cabinet.getMagazines(), newCabinet));
				newCabinet.setRowStartingIndex(cabinet.getRowStartingIndex());
				newCabinet.setColumnStartingIndex(cabinet.getColumnStartingIndex());
				newCabinet.setNamingRule(cabinet.getNamingRule());
				newCabinet.setNamingRulePattern(cabinet.getNamingRulePattern());
				res.add(newCabinet);
			}
		}
		return res;
	}


	public void importMdfCabinet(List<MdfCabinet> mdfCabinets, String versionId) throws UcmdbException{
		 UcmdbServiceProvider.getInstance().getImportServiceImpl().importMdfCabinet(mdfCabinets,versionId);
		
		
	}


public MdfCabinet saveMdfCabinetCfg(MdfCabinet cabinet, String mdfId, String versionId) throws UcmdbException {
		
		
		Mdf mdf = versionService.getMdf(versionId,mdfId);
		
		if(mdf == null)
		{
			UcmdbException e = new UcmdbException("Mdf not found!");
			e.setCat(Category.MISSING_NETWORK_ELEMENT);
			throw e;
		}
		
		if(cabinet == null)
		{
			UcmdbException e = new UcmdbException("cabinet should be not null!");
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}
		
		// check if the cabinet is new or need update
		MdfCabinet currentCabinet = loadById(cabinet.getId());
		
		// check cabinet size if positive
		if(cabinet.getRowSize() <= 0)
		{
			UcmdbException e = new UcmdbException("Row size should be a positive number");
			e.setCat(Category.MUST_BE_POSITIVE_NB);
			throw e;
		}
		
		if(cabinet.getColumnSize() <= 0)
		{
			UcmdbException e = new UcmdbException("Column size should be a positive number");
			e.setCat(Category.MUST_BE_POSITIVE_NB);
			throw e;
		}
		List<MdfCabinet> mdfCabinets = findByMdfId(mdf.getId());
		
		// check cabinet name uniqueness within the same Mdf
		for (MdfCabinet c : mdfCabinets)
		{
			if(c.getName().equalsIgnoreCase(cabinet.getName()) && !c.getId().equals(cabinet.getId()))
			{
				UcmdbException e = new UcmdbException("A cabinet with the same name already exist in the Mdf: " + mdf.getName());
				e.setCat(Category.SAME_DATA);
				throw e;
			}
			
		}
		
		if(currentCabinet == null) // new cabinet
		{
			currentCabinet = new MdfCabinet();
			currentCabinet.setId(getIdStatic());
		}
		else
		// update the existing
		{
			List<MdfMagazine> magazines = UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(currentCabinet.getId());
			
			// check if row/column size are modified
			if(currentCabinet.getRowSize() != cabinet.getRowSize() || currentCabinet.getColumnSize() != cabinet.getColumnSize())
			{
				for (MdfMagazine magazine : magazines)
				{
					if(((magazine.getRowSize() + magazine.getStartRowIndex()) > (cabinet.getRowSize() + cabinet.getRowStartingIndex()))
					        || ((magazine.getColumnSize() + magazine.getStartColumnIndex()) > (cabinet.getColumnSize() + cabinet.getColumnStartingIndex())))
					{
						UcmdbException e = new UcmdbException("new size is not sufficient to hold current magazines!");
						e.setCat(Category.IS_NOT_SUFFISIENT);
						throw e;
					}
					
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
		
		if(cabinet.getCabinetType() != null)
		{
			//MdfCabinetType cabinetType = catalogViewService.getMdfCabinetType(cabinet.getCabinetType().getId());
			currentCabinet.setCabinetType(cabinet.getCabinetType());
		}
		else
			currentCabinet.setCabinetType(null);
		
		currentCabinet.setRowSize(cabinet.getRowSize());
		currentCabinet.setColumnSize(cabinet.getColumnSize());
		currentCabinet.setRowStartingIndex(cabinet.getRowStartingIndex());
		currentCabinet.setColumnStartingIndex(cabinet.getColumnStartingIndex());
		currentCabinet.setMdfId(mdf.getID_NPT());
		currentCabinet.setNamingRule(cabinet.getNamingRule());
		currentCabinet.setNamingRulePattern(cabinet.getNamingRulePattern());
		
		save(currentCabinet);
		
		return currentCabinet;
	}

	
}
