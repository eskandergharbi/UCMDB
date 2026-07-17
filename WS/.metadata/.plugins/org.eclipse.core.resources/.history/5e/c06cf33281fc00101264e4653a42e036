package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mdf.QMdfMagazine;
import com.nettom.ace.ucmdb.domain.repository.network.MdfMagazineRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.CabinetsNamingRules;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MdfMagazineService extends UcmdbGenericEntityService<MdfMagazine, String, MdfMagazineRepository>{

	@Transactional
	public void deleteMdfMagazine(InvMdfMagazine invMdfMagazine) throws UcmdbException{
	
		MdfMagazine mdfMagazine = null;

		if (invMdfMagazine.getId() != null) {
			mdfMagazine = loadById(invMdfMagazine.getId());
			if (mdfMagazine == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "MdfMagazine"));
			}
		}
		Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(invMdfMagazine.getNodeId());
		checkDeleteMdfMagazine(mdfMagazine, mdf.getVersionId());
		
		List<MdfPort> mdfPorts = UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(invMdfMagazine.getId());
		
		if(invMdfMagazine.getId() != null)
		{
			for (MdfPort mdfPort : mdfPorts)
			{
				List<OspConnection>  ospconnections = UcmdbServiceProvider.getInstance().getOspConnectionService().getOspConnectionByElementId(mdf.getVersionId(),mdf.getId());
				if(ospconnections != null && !ospconnections.isEmpty())
				{
					UcmdbServiceProvider.getInstance().getOspConnectionService().deleteOspConnections(ospconnections.stream().map(OspConnection::getId).collect(Collectors.toSet()),false, mdf.getVersionId());
				}
				
				UcmdbServiceProvider.getInstance().getMdfPortService().delete(mdfPort);
			}
		}
		
		
		
		//List<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService().findByMdfId(mdf.getId());
		delete(mdfMagazine);
		/*for (MdfCabinet cabinet : mdfCabinets)
			UcmdbServiceProvider.getInstance().getMdfCabinetService().delete(cabinet);*/
	}
	
	public void checkDeleteMdfMagazine(MdfMagazine magazine, String versionId) throws ValidationException {
		
		List<MdfPort> mdfPorts = UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(magazine.getId());
		for (MdfPort port : mdfPorts)
		{
			List<OspConnection>  ospconnections = UcmdbServiceProvider.getInstance().getOspConnectionService().getOspConnectionByElementId(versionId, port.getId());
			if(ospconnections != null && !ospconnections.isEmpty())
				throw new ValidationException(UcmdbI18nManager.getTextParam("exception.could.not.delete.magazine", magazine.getName(),NeTypes.MDF,Category.ALREADY_CONNECTED));
		}
	}

	
	@Transactional
	 public void saveMdfMagazine(InvMdfMagazine invMdfMagazine) throws UcmdbException {
		
		Mdf mdf = UcmdbServiceProvider.getInstance().getMdfService().loadById(invMdfMagazine.getNodeId());
		  
		  if(mdf == null) { 
			  throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mdf"));
		 }
		  MdfMagazine currentMagazine = null ;
		  if(invMdfMagazine.getId() !=null) {
			  currentMagazine = loadById(invMdfMagazine.getId()); 
			 
		  }
		  String cabinetId = invMdfMagazine.getCabinet();
		  MdfCabinet cabinet = null;
		  if(cabinetId != null) { 
			  cabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(cabinetId);
		  } 
		  if(cabinet == null) {
			  throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "cabinet"));
		  }
		
	  
	  MdfCabinet newCabinet = null;
	  
	  newCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(cabinet.getId());
	  if(newCabinet == null)
		  
	  throw new ValidationException(UcmdbI18nManager.getTextParam("exception.not.exist.cabinet", cabinet.getName()));
	// check magazine name uniqueness within the same Mdf
	  validateMagazineName(invMdfMagazine);
	 
		if(invMdfMagazine.getStartRowIndex() < newCabinet.getRowStartingIndex())
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.row.index.magazine", invMdfMagazine.getStartRowIndex(),newCabinet.getRowStartingIndex()));
		if(invMdfMagazine.getStartColumnIndex() <  newCabinet.getColumnStartingIndex())
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.column.index.magazine",invMdfMagazine.getStartColumnIndex(),newCabinet.getColumnStartingIndex()));
			
		if(invMdfMagazine.getRowSize() <= 0)
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.row.size.magazine",invMdfMagazine.getRowSize()));
		if(invMdfMagazine.getColumnSize() <= 0)
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.column.size.magazine",invMdfMagazine.getColumnSize()));
		
		checkMdfMagazineSizeAndPosition(invMdfMagazine, newCabinet,mdf);
		
		
		if(currentMagazine == null) // new magazine
		{
			currentMagazine = new MdfMagazine();
			currentMagazine.setId(getIdStatic());
			currentMagazine.setName(invMdfMagazine.getName());
			currentMagazine.setCabinet(newCabinet.getId());
			currentMagazine.setColumnSize(invMdfMagazine.getColumnSize());
			currentMagazine.setRowSize(invMdfMagazine.getRowSize());
			currentMagazine.setStartColumnIndex(invMdfMagazine.getStartColumnIndex());
			currentMagazine.setStartRowIndex(invMdfMagazine.getStartRowIndex());
			currentMagazine.setMagazineType(invMdfMagazine.getMagazineType());
			currentMagazine.setPortType(invMdfMagazine.getPortType());
			currentMagazine.setImpedance(invMdfMagazine.getImpedance());
			currentMagazine.setSubscriber(invMdfMagazine.getSubscriber());
			
			super.save(currentMagazine);
			
			List<MdfPort> ports = new ArrayList<MdfPort>();
			for (int row = currentMagazine.getStartRowIndex(); row < currentMagazine.getStartRowIndex() + currentMagazine.getRowSize(); row++)
			{
				for (int column = currentMagazine.getStartColumnIndex(); column < currentMagazine.getStartColumnIndex() + currentMagazine.getColumnSize(); column++)
				{
					MdfPort port = new MdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(row);
					port.setColumnIndex(column);
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					ports.add(port);
				}
			}
			UcmdbServiceProvider.getInstance().getMdfPortService().saveAll(ports);
		}
		else
		// update the existing
		{
			Map<String, MdfPort> currentUsedPorts = new HashMap<String, MdfPort>();
			List<MdfPort> mdfPorts = UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(invMdfMagazine.getName());
			for (MdfPort port : mdfPorts)
				currentUsedPorts.put(port.getRowIndex() + "-" + port.getColumnIndex(), port);
			
			int newPortSize = invMdfMagazine.getRowSize() * invMdfMagazine.getColumnSize();
			
			if(currentUsedPorts.size() > newPortSize)
				throw new ValidationException(UcmdbI18nManager.getTextParam("exception.new.size.magazine"));
				
			
			// remove the magazine from old old cabinet before change to new cabinet (in case of modifying cabinet)
			//currentMagazine.getCabinet().getMagazines().remove(currentMagazine);
			currentMagazine.setName(invMdfMagazine.getName());
			currentMagazine.setCabinet(invMdfMagazine.getCabinet());
			currentMagazine.setColumnSize(invMdfMagazine.getColumnSize());
			currentMagazine.setRowSize(invMdfMagazine.getRowSize());
			currentMagazine.setStartColumnIndex(invMdfMagazine.getStartColumnIndex());
			currentMagazine.setStartRowIndex(invMdfMagazine.getStartRowIndex());
			currentMagazine.setMagazineType(invMdfMagazine.getMagazineType());
			currentMagazine.setPortType(invMdfMagazine.getPortType());
			currentMagazine.setImpedance(invMdfMagazine.getImpedance());
			currentMagazine.setSubscriber(invMdfMagazine.getSubscriber());
			
			super.save(currentMagazine);
			
			ArrayList<String> newPorts = new ArrayList<String>();
			for (int row = invMdfMagazine.getStartRowIndex(); row < invMdfMagazine.getStartRowIndex() + invMdfMagazine.getRowSize(); row++)
				for (int column = invMdfMagazine.getStartColumnIndex(); column < invMdfMagazine.getStartColumnIndex() + invMdfMagazine.getColumnSize(); column++)
					newPorts.add(row + "-" + column);
			
			List<MdfPort> remainingPorts = new ArrayList<MdfPort>();
			
			for (Entry<String, MdfPort> e : currentUsedPorts.entrySet())
			{
				String portKey = e.getKey();
				MdfPort port = e.getValue();
				
				if(newPorts.contains(portKey))
					newPorts.remove(portKey);
				else
					remainingPorts.add(port);
			}
			
			for (MdfPort port : remainingPorts)
			{
				String newPort = newPorts.get(0);
				newPorts.remove(0);
				
				String[] portIndexes = newPort.split("-");
				port.setRowIndex(Integer.valueOf(portIndexes[0]));
				port.setColumnIndex(Integer.valueOf(portIndexes[1]));
				
				//getAddPersister().addMdfPort(port);
				//VersionUpdateManager.getInstance().addMdfPort(versionId, port);
			}
			
			if(newPorts.size() > 0)
			{
				List<MdfPort> ports = new ArrayList<MdfPort>(UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(invMdfMagazine.getName()));
				for (String newPort : newPorts)
				{
					String[] portIndexes = newPort.split("-");
					MdfPort port = new MdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(Integer.valueOf(portIndexes[0]));
					port.setColumnIndex(Integer.valueOf(portIndexes[1]));
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf,newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					//getAddPersister().addMdfPort(port);
					//VersionUpdateManager.getInstance().addMdfPort(versionId, port);
					ports.add(port);
				}
				UcmdbServiceProvider.getInstance().getMdfPortService().saveAll(ports);
			}
		}
		
		UcmdbServiceProvider.getInstance().getMdfService().updateMdfPortCount(mdf);
		
  
	  }
	 
	public List<MdfMagazine> findByCabinetId(String cabinet) {
		return findAnyMatching(QMdfMagazine.mdfMagazine.cabinet.eq(cabinet));
	}
	
	
	public void checkMdfMagazineSizeAndPosition(InvMdfMagazine invMdfMagazine, MdfCabinet cabinet, Mdf mdf) throws ValidationException {
		
		String prefix = "MDF " + mdf.getName() + " Cabinet " + cabinet.getName() + " Magazine " + invMdfMagazine.getName() + " : ";
		
		if((invMdfMagazine.getStartColumnIndex() + invMdfMagazine.getColumnSize()) > (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()))
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.column.index.size.magazine",prefix));
		if((invMdfMagazine.getStartRowIndex() + invMdfMagazine.getRowSize()) > (cabinet.getRowSize() + cabinet.getRowStartingIndex()))
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.row.index.size.magazine",prefix));
		Set<String> freePositionOnCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().getFreePositionsOnMdfCabinet(cabinet, invMdfMagazine.getId());
		
		Set<String> neededPorts = getNeededPositions(invMdfMagazine.getStartRowIndex(), invMdfMagazine.getStartColumnIndex(), invMdfMagazine.getRowSize(), invMdfMagazine.getColumnSize());
		
		if(!freePositionOnCabinet.containsAll(neededPorts))
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.wrong.position.size.index.magazine",prefix));
	}
	
	
	private Set<String> getNeededPositions(int startRowIndex, int startColumnIndex, int rowSize, int columnSize) {
		
		Set<String> neededPorts = new LinkedHashSet<String>();
		
		for (int row = startRowIndex; row < startRowIndex + rowSize; row++)
			for (int column = startColumnIndex; column < startColumnIndex + columnSize; column++)
				neededPorts.add(row + "-" + column);
		
		return neededPorts;
	}
	

	
	public void validateMagazineName(InvMdfMagazine invMdfMagazine) throws ValidationException {
	    if (invMdfMagazine != null) {
	        boolean exist = false;
	        List<MdfCabinet> cabinets = UcmdbServiceProvider.getInstance()
	            .getMdfCabinetService().findByMdfId(invMdfMagazine.getNodeId());

	        for (MdfCabinet c : cabinets) {
	            List<InvMdfMagazine> magazines = UcmdbServiceProvider.getInstance()
	                .getInvMdfMagazineService().findByCabinetAndCabinetName(c.getId(), c.getName());

	            for (InvMdfMagazine m : magazines) {
	                if (m.getName().equals(invMdfMagazine.getName())
	                    && !m.getId().equals(invMdfMagazine.getId())
	                    && invMdfMagazine.getCabinet().equals(m.getCabinet())) {
	                    exist = true;
	                    break;
	                }
	            }
	            if (exist) break; 
	        }

	        if (exist) {
	            throw new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.magazine"));
	        }
	    }
	}

	public void importMdfMagazine(List<MdfMagazine> mdfMagazines, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getImportServiceImpl().importMdfMagazine(mdfMagazines,versionId);
		
	}

	public MdfMagazine findByName(String magazineName) {
		return getRepository().findByName(magazineName);
	}

	public MdfMagazine saveMdfMagazineCfg(MdfMagazine magazine, String mdfId, String versionId) throws UcmdbException {
		
		
		Mdf mdf = versionService.getMdf(versionId,mdfId);
		
		if(mdf == null)
			throw new UcmdbException("MDF not found!");
		
		if(magazine == null)
			throw new UcmdbException("magazine should be not null!");
		
		MdfCabinet cabinet =UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(magazine.getCabinet());
		if(cabinet == null)
			throw new UcmdbException("cabinet should be not null!");
		
		MdfCabinet newCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(cabinet.getId());
		
		if(newCabinet == null)
			throw new UcmdbException("the cabinet " + cabinet.getName() + " doesn't exsit!");
		List<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService().findByMdfId(mdf.getId());
		// check magazine name uniqueness within the same Mdf
		for (MdfCabinet c : mdfCabinets)
		{
			List<MdfMagazine> mdfMagazines = findByCabinetId(c.getId());
			for (MdfMagazine m : mdfMagazines)
				if(m.getName().equals(magazine.getName()) && !m.getId().equals(magazine.getId()) && magazine.getCabinet().equals(m.getCabinet()))
					throw new UcmdbException("A magazine with the same name already exist in the MDF: " + mdf.getName());
		}
		
		if(magazine.getStartRowIndex() < newCabinet.getRowStartingIndex())
			throw new UcmdbException("Start row index " + magazine.getStartRowIndex() + " shall be greater than or equal to " + newCabinet.getRowStartingIndex());
		
		if(magazine.getStartColumnIndex() <  newCabinet.getColumnStartingIndex())
			throw new UcmdbException("Start column index " + magazine.getStartColumnIndex() + " shall be greater than or equal to " + newCabinet.getColumnStartingIndex());
		
		if(magazine.getRowSize() <= 0)
			throw new UcmdbException("Row size " + magazine.getRowSize() + " shall be positive number!");
		
		if(magazine.getColumnSize() <= 0)
			throw new UcmdbException("Column size " + magazine.getColumnSize() + " shall be positive number!");
		
		MdfMagazine currentMagazine = loadById(magazine.getId());
		
		checkMdfMagazineSizeAndPosition(magazine, newCabinet,mdf);
		
		if(currentMagazine == null) // new magazine
		{
			currentMagazine = new MdfMagazine();
			currentMagazine.setId(getIdStatic());
			currentMagazine.setName(magazine.getName());
			currentMagazine.setCabinet(newCabinet.getId());
			currentMagazine.setColumnSize(magazine.getColumnSize());
			currentMagazine.setRowSize(magazine.getRowSize());
			currentMagazine.setStartColumnIndex(magazine.getStartColumnIndex());
			currentMagazine.setStartRowIndex(magazine.getStartRowIndex());
			currentMagazine.setMagazineType(magazine.getMagazineType());
			currentMagazine.setPortType(magazine.getPortType());
			currentMagazine.setImpedance(magazine.getImpedance());
			currentMagazine.setSubscriber(magazine.getSubscriber());
			
			List<MdfPort> ports = new ArrayList<MdfPort>();
			for (int row = currentMagazine.getStartRowIndex(); row < currentMagazine.getStartRowIndex() + currentMagazine.getRowSize(); row++)
			{
				for (int column = currentMagazine.getStartColumnIndex(); column < currentMagazine.getStartColumnIndex() + currentMagazine.getColumnSize(); column++)
				{
					MdfPort port = new MdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(row);
					port.setColumnIndex(column);
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					UcmdbServiceProvider.getInstance().getMdfPortService().save(port);
					
				}
			}
			//currentMagazine.setPorts(ports);
		}
		else
		// update the existing
		{
			Map<String, MdfPort> currentUsedPorts = new HashMap<String, MdfPort>();
			List<MdfPort> mdfPorts=UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(currentMagazine.getId());
			for (MdfPort port : mdfPorts)
				currentUsedPorts.put(port.getRowIndex() + "-" + port.getColumnIndex(), port);
			
			int newPortSize = magazine.getRowSize() * magazine.getColumnSize();
			
			if(currentUsedPorts.size() > newPortSize)
				throw new UcmdbException("new size is not sufficient to hold current connected ports!");
			
			// remove the magazine from old old cabinet before change to new cabinet (in case of modifying cabinet)
			//currentMagazine.getCabinet().getMagazines().remove(currentMagazine);
			
			currentMagazine.setName(magazine.getName());
			currentMagazine.setCabinet(newCabinet.getId());
			currentMagazine.setColumnSize(magazine.getColumnSize());
			currentMagazine.setRowSize(magazine.getRowSize());
			currentMagazine.setStartColumnIndex(magazine.getStartColumnIndex());
			currentMagazine.setStartRowIndex(magazine.getStartRowIndex());
			currentMagazine.setMagazineType(magazine.getMagazineType());
			currentMagazine.setPortType(magazine.getPortType());
			currentMagazine.setImpedance(magazine.getImpedance());
			currentMagazine.setSubscriber(magazine.getSubscriber());
			
			ArrayList<String> newPorts = new ArrayList<String>();
			for (int row = magazine.getStartRowIndex(); row < magazine.getStartRowIndex() + magazine.getRowSize(); row++)
				for (int column = magazine.getStartColumnIndex(); column < magazine.getStartColumnIndex() + magazine.getColumnSize(); column++)
					newPorts.add(row + "-" + column);
			
			List<MdfPort> remainingPorts = new ArrayList<MdfPort>();
			
			for (Entry<String, MdfPort> e : currentUsedPorts.entrySet())
			{
				String portKey = e.getKey();
				MdfPort port = e.getValue();
				
				if(newPorts.contains(portKey))
					newPorts.remove(portKey);
				else
					remainingPorts.add(port);
			}
			
			for (MdfPort port : remainingPorts)
			{
				String newPort = newPorts.get(0);
				newPorts.remove(0);
				
				String[] portIndexes = newPort.split("-");
				port.setRowIndex(Integer.valueOf(portIndexes[0]));
				port.setColumnIndex(Integer.valueOf(portIndexes[1]));
				
				UcmdbServiceProvider.getInstance().getMdfPortService().save(port);
			//	VersionUpdateManager.getInstance().addMdfPort(versionId, port);
			}
			
			if(newPorts.size() > 0)
			{
				List<MdfPort> ports = UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(currentMagazine.getId());
				for (String newPort : newPorts)
				{
					String[] portIndexes = newPort.split("-");
					MdfPort port = new MdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(Integer.valueOf(portIndexes[0]));
					port.setColumnIndex(Integer.valueOf(portIndexes[1]));
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(mdf,newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					UcmdbServiceProvider.getInstance().getMdfPortService().save(port);
					ports.add(port);
				}
				//currentMagazine.setPorts(ports);
			}
		}
		
	//.getMagazines().remove(currentMagazine);
	//	newCabinet.getMagazines().add(currentMagazine);
		
		save(currentMagazine);
		
		UcmdbServiceProvider.getInstance().getMdfService().updateMdfPortCount(mdf);
		
		return currentMagazine;
	}
	private void checkMdfMagazineSizeAndPosition(MdfMagazine magazine, MdfCabinet cabinet, Mdf mdf) throws UcmdbException {
		
		String prefix = "MDF " + mdf.getName() + " Cabinet " + cabinet.getName() + " Magazine " + magazine.getName() + " : ";
		
		if((magazine.getStartColumnIndex() + magazine.getColumnSize()) > (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()))
			throw new UcmdbException(prefix + "(magazine start column index + magazine column size) must be smaller than or equal to cabinet column size!");
		
		if((magazine.getStartRowIndex() + magazine.getRowSize()) > (cabinet.getRowSize() + cabinet.getRowStartingIndex()))
			throw new UcmdbException(prefix + "(magazine start row index + magazine row size) must be smaller than or equal to cabinet row size!");
		
		Set<String> freePositionOnCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().getFreePositionsOnMdfCabinet(cabinet, magazine.getId());
		
		Set<String> neededPorts = getNeededPositions(magazine.getStartRowIndex(), magazine.getStartColumnIndex(), magazine.getRowSize(), magazine.getColumnSize());
		
		if(!freePositionOnCabinet.containsAll(neededPorts))
			throw new UcmdbException(prefix + "wrong position size/index: no free space!");
	}
}
