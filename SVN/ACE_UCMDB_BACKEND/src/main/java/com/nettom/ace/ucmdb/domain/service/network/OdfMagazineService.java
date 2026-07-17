package com.nettom.ace.ucmdb.domain.service.network;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfMagazine;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.repository.network.OdfMagazineRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.CabinetsNamingRules;
import com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OdfMagazineService extends UcmdbGenericEntityService<OdfMagazine, String, OdfMagazineRepository> {

	public List<OdfMagazine> findByCabinetId(String cabinet) {
		return findAnyMatching(QOdfMagazine.odfMagazine.cabinet.eq(cabinet));
	}

	public void checkDeleteOdfMagazine(InvFiberDistributionFrameMagazine magazine, String versionId) throws ValidationException {

		List<OdfPort> odfPorts = UcmdbServiceProvider.getInstance().getOdfPortService()
				.findByMagazine(magazine.getId());
		for (OdfPort port : odfPorts) {
			List<OspConnection> ospconnections = UcmdbServiceProvider.getInstance().getOspConnectionService()
					.getOspConnectionByElementId(versionId, port.getId());
			if (ospconnections != null && !ospconnections.isEmpty())
				throw new ValidationException(UcmdbI18nManager.getTextParam("exception.could.not.delete.magazine",
						magazine.getName(), NeTypes.MDF, Category.ALREADY_CONNECTED));
		}
	}

	@Transactional
	public void deleteOdfMagazine(InvFiberDistributionFrameMagazine magazine) throws ValidationException, UcmdbException {

		OdfMagazine odfMagazine = null;

		if (magazine.getId() != null) {
			odfMagazine = loadById(magazine.getId());
			if (odfMagazine == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "OdfMagazine"));
			}
		}
		Odf odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(magazine.getOdfId());
		String versionId = odf.getVersionId();

		checkDeleteOdfMagazine(magazine, versionId);

		Set<String> wdmLinksToDelete = new LinkedHashSet<String>();

		List<OdfPort> odfPorts = UcmdbServiceProvider.getInstance().getOdfPortService()
				.findByMagazine(magazine.getId());
		if (odfPorts != null) {
			for (OdfPort port : odfPorts) {
				List<OspConnection> ospconnections = UcmdbServiceProvider.getInstance().getOspConnectionService()
						.getOspConnectionByElementId(odf.getVersionId(), odf.getId());
				if (ospconnections != null && !ospconnections.isEmpty()) {
					UcmdbServiceProvider.getInstance().getOspConnectionService().deleteOspConnections(ospconnections.stream().map(OspConnection::getId).collect(Collectors.toSet()),false,odf.getVersionId());
				}

				UcmdbServiceProvider.getInstance().getOdfPortService().delete(port);
			}

			/*List<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService()
					.findByOdfId(odf.getId());
			for (OdfCabinet cabinet : odfCabinets)
				UcmdbServiceProvider.getInstance().getOdfCabinetService().delete(cabinet);*/

			
			if (wdmLinksToDelete.size() > 0) {
				for (String linkId : wdmLinksToDelete) {
					UcmdbServiceProvider.getInstance().getTransmissionLinkService().deleteTrLink(linkId, false, versionId);
				}
				UcmdbServiceProvider.getInstance().getTransmissionLinkService().updateStrandsOnTrLinkDeletion(wdmLinksToDelete, versionId);
			}
			 
		}
		
		delete(odfMagazine);
		
	}
	@Transactional
	public void saveOdfMagazine(InvFiberDistributionFrameMagazine magazine) throws ValidationException{
		
		Odf odf = null;
		if (magazine.getOdfId() != null) {
			odf = UcmdbServiceProvider.getInstance().getOdfService().loadById(magazine.getOdfId());

			if (odf == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Odf"));
			}
		}  
		
		String cabinetId = magazine.getCabinetId();
		OdfCabinet cabinet = null;
		  if(cabinetId != null) { 
			  cabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService().loadById(cabinetId);
		  } 
	
		
		OdfCabinet newCabinet = null;
		  newCabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService().loadById(cabinet.getId());
		  if(newCabinet == null)
			  
		  throw new ValidationException(UcmdbI18nManager.getTextParam("exception.not.exist.cabinet", cabinet.getName()));
		  
		// check magazine name uniqueness within the same DDF
		List<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(odf.getId());
		List<OdfMagazine> odfMagazines = new ArrayList<OdfMagazine>();
		for (OdfCabinet c : odfCabinets)
		{
			odfMagazines = findByCabinetId(c.getId());
			for (OdfMagazine m : odfMagazines)
				if(m.getName().equals(magazine.getName()) && !m.getId().equals(magazine.getId()))
					throw new ValidationException(UcmdbI18nManager.getTextParam("exception.same.name.magazine",m.getName()));
		}
		
		if(magazine.getStartRowIndex() < newCabinet.getRowStartingIndex())
		throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.row.index.magazine", magazine.getStartRowIndex(),newCabinet.getRowStartingIndex()));
		
		if(magazine.getStartColumnIndex() <  newCabinet.getColumnStartingIndex())
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.column.index.magazine",magazine.getStartColumnIndex(),newCabinet.getColumnStartingIndex()));
			
		if(magazine.getRowSize() <= 0)
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.row.size.magazine",magazine.getRowSize()));
		
		if(magazine.getColumnSize() <= 0)
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.column.size.magazine",magazine.getColumnSize()));
		
		
		OdfMagazine currentMagazine = null ;
		  if(magazine.getId() !=null) {
			  currentMagazine = loadById(magazine.getId()); 
			 
		  }
		
		checkOdfMagazineSizeAndPosition(magazine, newCabinet,odf);
		
		if(currentMagazine == null) // new magazine
		{
			currentMagazine = new OdfMagazine();
			currentMagazine.setId(getIdStatic());
			currentMagazine.setName(magazine.getName());
			currentMagazine.setCabinet(newCabinet.getId());
			currentMagazine.setColumnSize(magazine.getColumnSize());
			currentMagazine.setRowSize(magazine.getRowSize());
			currentMagazine.setStartColumnIndex(magazine.getStartColumnIndex());
			currentMagazine.setStartRowIndex(magazine.getStartRowIndex());
			currentMagazine.setMagazineType(magazine.getMagazineType());
			currentMagazine.setPortType(magazine.getPortType());
			currentMagazine.setConnectorType(magazine.getConnectorType());
			super.save(currentMagazine);
			
			List<OdfPort> ports = new ArrayList<OdfPort>();
			for (int row = currentMagazine.getStartRowIndex(); row < currentMagazine.getStartRowIndex() + currentMagazine.getRowSize(); row++)
			{
				for (int column = currentMagazine.getStartColumnIndex(); column < currentMagazine.getStartColumnIndex() + currentMagazine.getColumnSize(); column++)
				{
					OdfPort port = new OdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(row);
					port.setColumnIndex(column);
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					/*getAddPersister().addOdfPort(port);
					VersionUpdateManager.getInstance().addOdfPort(versionId, port);*/
					ports.add(port);
				}
			}
			UcmdbServiceProvider.getInstance().getOdfPortService().saveAll(ports);
		}
		else
		// update the existing
		{
			Map<String, OdfPort> currentUsedPorts = new HashMap<String, OdfPort>();
			List<OdfPort> mdfPorts = UcmdbServiceProvider.getInstance().getOdfPortService().findByMagazine(currentMagazine.getName());
			for (OdfPort port : mdfPorts)
				currentUsedPorts.put(port.getRowIndex() + "-" + port.getColumnIndex(), port);
			
			int newPortSize = magazine.getRowSize() * magazine.getColumnSize();
			
			if(currentUsedPorts.size() > newPortSize)
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.new.size.magazine"));
			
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
			currentMagazine.setConnectorType(magazine.getConnectorType());
			
			super.save(currentMagazine);
			
			ArrayList<String> newPorts = new ArrayList<String>();
			for (int row = magazine.getStartRowIndex(); row < magazine.getStartRowIndex() + magazine.getRowSize(); row++)
				for (int column = magazine.getStartColumnIndex(); column < magazine.getStartColumnIndex() + magazine.getColumnSize(); column++)
					newPorts.add(row + "-" + column);
			
			List<OdfPort> remainingPorts = new ArrayList<OdfPort>();
			
			for (Entry<String,OdfPort> e : currentUsedPorts.entrySet())
			{
				String portKey = e.getKey();
				OdfPort port = e.getValue();
				
				if(newPorts.contains(portKey))
					newPorts.remove(portKey);
				else
					remainingPorts.add(port);
			}
			
			for (OdfPort port : remainingPorts)
			{
				String newPort = newPorts.get(0);
				newPorts.remove(0);
				
				String[] portIndexes = newPort.split("-");
				port.setRowIndex(Integer.valueOf(portIndexes[0]));
				port.setColumnIndex(Integer.valueOf(portIndexes[1]));
				
				//getAddPersister().addOdfPort(port);
				//VersionUpdateManager.getInstance().addOdfPort(versionId, port);
			}
			
			if(newPorts.size() > 0)
			{
				List<OdfPort> ports = new ArrayList<OdfPort>(UcmdbServiceProvider.getInstance().getOdfPortService().findByMagazine(magazine.getName()));
				for (String newPort : newPorts)
				{
					String[] portIndexes = newPort.split("-");
					OdfPort port = new OdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(Integer.valueOf(portIndexes[0]));
					port.setColumnIndex(Integer.valueOf(portIndexes[1]));
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					//getAddPersister().addOdfPort(port);
					//VersionUpdateManager.getInstance().addOdfPort(versionId, port);
					ports.add(port);
				}
				UcmdbServiceProvider.getInstance().getOdfPortService().saveAll(ports);
			}
		}
		
		//newCabinet.getMagazines().remove(currentMagazine);
		//newCabinet.getMagazines().add(currentMagazine);
		
		//getAddPersister().addOdfMagazine(currentMagazine);
		UcmdbServiceProvider.getInstance().getOdfService().updateOdfPortCount(odf);

		
	}
	
	private void checkOdfMagazineSizeAndPosition(InvFiberDistributionFrameMagazine magazine, OdfCabinet cabinet,Odf odf) throws ValidationException {
		
		String prefix = "ODF " + odf.getName() + " Cabinet " + cabinet.getName() + " Magazine " + magazine.getName() + " : ";

		if((magazine.getStartColumnIndex() + magazine.getColumnSize()) > (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()))
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.column.index.size.magazine",prefix));
		
		if((magazine.getStartRowIndex() + magazine.getRowSize()) > (cabinet.getRowSize() + cabinet.getRowStartingIndex()))
			throw new ValidationException(UcmdbI18nManager.getTextParam("exception.start.row.index.size.magazine",prefix));
		
		Set<String> freePositionOnCabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService().getFreePositionsOnOdfCabinet(cabinet, magazine.getId());
		
		Set<String> neededPorts = getNeededPositions(magazine.getStartRowIndex(), magazine.getStartColumnIndex(), magazine.getRowSize(), magazine.getColumnSize());
		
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

	public OdfMagazine findByName(String magazineName) {
		return getRepository().findByName(magazineName);
	}
	public OdfMagazine saveOdfMagazineCfg(OdfMagazine magazine, String odfId, String versionId) throws UcmdbException {
		
		//VersionService versionService = NepServices.getVersionService();
		//
		Odf odf = versionService.getOdf(versionId,odfId);
		
		if(odf == null)
			throw new UcmdbException("ODF not found!");
		
		if(magazine == null)
			throw new UcmdbException("magazine should be not null!");
		
		OdfCabinet cabinet =UcmdbServiceProvider.getInstance().getOdfCabinetService(). loadById(magazine.getCabinet());
		if(cabinet == null)
			throw new UcmdbException("cabinet should be not null!");
		
		OdfCabinet newCabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService(). loadById(cabinet.getId());
		
		if(newCabinet == null)
			throw new UcmdbException("the cabinet " + cabinet.getName() + " doesn't exsit!");
		List<OdfCabinet> odfCabinets=	UcmdbServiceProvider.getInstance().getOdfCabinetService(). findByOdfId(odf.getId());
		// check magazine name uniqueness within the same DDF
		for (OdfCabinet c : odfCabinets)
		{
			List<OdfMagazine> magazines =UcmdbServiceProvider.getInstance().getOdfMagazineService().findByCabinetId(c.getId());
			for (OdfMagazine m : magazines)
				if(m.getName().equals(magazine.getName()) && !m.getId().equals(magazine.getId()))
					throw new UcmdbException("A magazine with the same name already exist in the DDF: " + odf.getName());
		}
		
		if(magazine.getStartRowIndex() < newCabinet.getRowStartingIndex())
			throw new UcmdbException("Start row index shall be greater than or equal to " + newCabinet.getRowStartingIndex());
		
		if(magazine.getStartColumnIndex() <  newCabinet.getColumnStartingIndex())
			throw new UcmdbException("Start column index shall be greater than or equal to " + newCabinet.getColumnStartingIndex());
			
		if(magazine.getRowSize() <= 0)
			throw new UcmdbException("Row size shall be positive number!");
		
		if(magazine.getColumnSize() <= 0)
			throw new UcmdbException("Column size shall be positive number!");
		
		OdfMagazine currentMagazine = UcmdbServiceProvider.getInstance().getOdfMagazineService().loadById(magazine.getId());
		
		checkOdfMagazineSizeAndPosition(magazine, newCabinet,odf);
		
		if(currentMagazine == null) // new magazine
		{
			currentMagazine = new OdfMagazine();
			currentMagazine.setId(getIdStatic());
			currentMagazine.setName(magazine.getName());
			currentMagazine.setCabinet(newCabinet.getId());
			currentMagazine.setColumnSize(magazine.getColumnSize());
			currentMagazine.setRowSize(magazine.getRowSize());
			currentMagazine.setStartColumnIndex(magazine.getStartColumnIndex());
			currentMagazine.setStartRowIndex(magazine.getStartRowIndex());
			currentMagazine.setMagazineType(magazine.getMagazineType());
			currentMagazine.setPortType(magazine.getPortType());
			currentMagazine.setConnectorType(magazine.getConnectorType());
			
			List<OdfPort> ports = new ArrayList<OdfPort>();
			for (int row = currentMagazine.getStartRowIndex(); row < currentMagazine.getStartRowIndex() + currentMagazine.getRowSize(); row++)
			{
				for (int column = currentMagazine.getStartColumnIndex(); column < currentMagazine.getStartColumnIndex() + currentMagazine.getColumnSize(); column++)
				{
					OdfPort port = new OdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(row);
					port.setColumnIndex(column);
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					//getAddPersister().addOdfPort(port);
					
					UcmdbServiceProvider.getInstance().getOdfPortService().save(port);
					ports.add(port);
				}
			}
			//currentMagazine.setPorts(ports);
		}
		else
		// update the existing
		{
			Map<String, OdfPort> currentUsedPorts = new HashMap<String, OdfPort>();
			List<OdfPort> port_s = UcmdbServiceProvider.getInstance().getOdfPortService().findByMagazine(currentMagazine.getId());
			for (OdfPort port : port_s)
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
			currentMagazine.setConnectorType(magazine.getConnectorType());
			
			ArrayList<String> newPorts = new ArrayList<String>();
			for (int row = magazine.getStartRowIndex(); row < magazine.getStartRowIndex() + magazine.getRowSize(); row++)
				for (int column = magazine.getStartColumnIndex(); column < magazine.getStartColumnIndex() + magazine.getColumnSize(); column++)
					newPorts.add(row + "-" + column);
			
			List<OdfPort> remainingPorts = new ArrayList<OdfPort>();
			
			for (Entry<String, OdfPort> e : currentUsedPorts.entrySet())
			{
				String portKey = e.getKey();
				OdfPort port = e.getValue();
				
				if(newPorts.contains(portKey))
					newPorts.remove(portKey);
				else
					remainingPorts.add(port);
			}
			
			for (OdfPort port : remainingPorts)
			{
				String newPort = newPorts.get(0);
				newPorts.remove(0);
				
				String[] portIndexes = newPort.split("-");
				port.setRowIndex(Integer.valueOf(portIndexes[0]));
				port.setColumnIndex(Integer.valueOf(portIndexes[1]));
				
				//getAddPersister().addOdfPort(port);
				UcmdbServiceProvider.getInstance().getOdfPortService().save(port);
			}
			
			if(newPorts.size() > 0)
			{
				List<OdfPort> ports = new ArrayList<OdfPort>(port_s);
				for (String newPort : newPorts)
				{
					String[] portIndexes = newPort.split("-");
					OdfPort port = new OdfPort();
					port.setId(getIdStatic());
					port.setRowIndex(Integer.valueOf(portIndexes[0]));
					port.setColumnIndex(Integer.valueOf(portIndexes[1]));
					port.setMagazine(currentMagazine.getId());
					port.setPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,"")));
					port.setFrontEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.frontEndPrefix)));
					port.setBackEndPortName(CabinetsNamingRules.getGeneratedPortName(MagazinPortNamingRulesImput.getMagazinPortNamingRulesImput(odf, newCabinet, port, currentMagazine,MagazinPortNamingRulesImput.backEndPrefix)));
					//getAddPersister().addOdfPort(port);
					UcmdbServiceProvider.getInstance().getOdfPortService().save( port);
					ports.add(port);
				}
				//currentMagazine.setPorts(ports);
			}
		}
		
	//	newCabinet.getMagazines().remove(currentMagazine);
	//	newCabinet.getMagazines().add(currentMagazine);
		
		save(currentMagazine);
		
		UcmdbServiceProvider.getInstance().getOdfService().updateOdfPortCount(odf);
		
		return currentMagazine;
	}
	private void checkOdfMagazineSizeAndPosition(OdfMagazine magazine, OdfCabinet cabinet,Odf odf) throws UcmdbException {
		
		String prefix = "ODF " + odf.getName() + " Cabinet " + cabinet.getName() + " Magazine " + magazine.getName() + " : ";

		if((magazine.getStartColumnIndex() + magazine.getColumnSize()) > (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()))
			throw new UcmdbException(prefix+"(magazine start column index + magazine column size) must be smaller than or equal to cabinet column size!");
		
		if((magazine.getStartRowIndex() + magazine.getRowSize()) > (cabinet.getRowSize() + cabinet.getRowStartingIndex()))
			throw new UcmdbException(prefix+"(magazine start row index + magazine row size) must be smaller than or equal to cabinet row size!");
		
		Set<String> freePositionOnCabinet = getFreePositionsOnOdfCabinet(cabinet, magazine.getId());
		
		Set<String> neededPorts = getNeededPositions(magazine.getStartRowIndex(), magazine.getStartColumnIndex(), magazine.getRowSize(), magazine.getColumnSize());
		
		if(!freePositionOnCabinet.containsAll(neededPorts))
			throw new UcmdbException(prefix+"wrong position size/index: no free space!");
	}
private Set<String> getFreePositionsOnOdfCabinet(OdfCabinet cabinet, String magazineId) {
		
		Set<String> freePositionOnCabinet = new HashSet<String>();
		
		for (int row = cabinet.getRowStartingIndex(); row < (cabinet.getRowSize() + cabinet.getRowStartingIndex()); row++)
			for (int column = cabinet.getColumnStartingIndex(); column < (cabinet.getColumnSize() + cabinet.getColumnStartingIndex()); column++)
				freePositionOnCabinet.add(row + "-" + column);
		List<OdfMagazine> magazines=findByCabinetId(cabinet.getId());
		for (OdfMagazine m : magazines)
		{
			if(!m.getId().equals(magazineId))
				for (int row = m.getStartRowIndex(); row < m.getStartRowIndex() + m.getRowSize(); row++)
					for (int column = m.getStartColumnIndex(); column < m.getStartColumnIndex() + m.getColumnSize(); column++)
						freePositionOnCabinet.remove(row + "-" + column);
		}
		
		return freePositionOnCabinet;
	}
}
