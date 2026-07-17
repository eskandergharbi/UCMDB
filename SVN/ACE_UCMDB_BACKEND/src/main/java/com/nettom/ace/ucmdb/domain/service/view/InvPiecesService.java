package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPieces;
import com.nettom.ace.ucmdb.domain.repository.view.InvPiecesRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvPiecesService extends UcmdbGenericEntityService<InvPieces, String, InvPiecesRepository> {
	
	public String getNodeIdFromNodePiece(String pieceId) {
		InvPieces piece = loadById(pieceId);
		
		if (piece.getPrentType().equals(PossibleNodeType.MiscTraffic)
				|| piece.getPrentType().equals(PossibleNodeType.MSC)
				|| piece.getPrentType().equals(PossibleNodeType.SGSN)
				|| piece.getPrentType().equals(PossibleNodeType.TRAU)
				|| piece.getPrentType().equals(PossibleNodeType.CircuitTraffic)
				|| piece.getPrentType().equals(PossibleNodeType.CircuitTrafficDestination)
				|| piece.getPrentType().equals(PossibleNodeType.RsvpTraffic)
				|| piece.getPrentType().equals(PossibleNodeType.RsvpTrafficDestination)
			) return piece.getId();
		
		return piece.getParentId();
	}
	
	public Node<?> getNodeFromNodePiece(String pieceId) {
		InvPieces piece = getRepository().findById(pieceId).orElse(null);
		
		if (piece == null) return null;
		
		if (piece.getPrentType().equals(PossibleNodeType.CircuitTrafficDestination)) 
			return UcmdbServiceProvider.getInstance().getCircuitTrafficDestinationService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.CircuitTraffic)) {
			CircuitTraffic c =  UcmdbServiceProvider.getInstance().getCircuitTrafficService().getRepository().findById(piece.getId()).orElse(null);
			if (c != null)
				return c;
			return UcmdbServiceProvider.getInstance().getCircuitService().getRepository().findById(piece.getId()).orElse(null);
		}
		
		if (piece.getPrentType().equals(PossibleNodeType.MiscTraffic)) 
			return UcmdbServiceProvider.getInstance().getMiscTrafficService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.MSC)) 
			return UcmdbServiceProvider.getInstance().getMscService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.SGSN)) 
			return UcmdbServiceProvider.getInstance().getSgsnService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.TRAU)) 
			return UcmdbServiceProvider.getInstance().getTrauService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.RsvpTraffic)) 
			return UcmdbServiceProvider.getInstance().getRsvpService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.RsvpTrafficDestination)) 
			return UcmdbServiceProvider.getInstance().getRsvpDestinationService().getRepository().findById(piece.getId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.BSC)) 
			return UcmdbServiceProvider.getInstance().getBscService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.BTS)) 
			return UcmdbServiceProvider.getInstance().getBtsService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.Router)) 
			return UcmdbServiceProvider.getInstance().getRouterService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.IDU)) 
			return UcmdbServiceProvider.getInstance().getIduService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.EthernetSwitch)) 
			return UcmdbServiceProvider.getInstance().getEthernetSwitchService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.WDM)) 
			return UcmdbServiceProvider.getInstance().getWdmService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.XDSL_SPLITTER)) 
			return UcmdbServiceProvider.getInstance().getXdslSplitterService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.SmartExtension)) 
			return UcmdbServiceProvider.getInstance().getSmartExtensionService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.Optical_Splitter)) 
			return UcmdbServiceProvider.getInstance().getOpticalSplitterService().getRepository().findById(piece.getParentId()).orElse(null);
		
		if (piece.getPrentType().equals(PossibleNodeType.MultiTechnologyAccess)) 
			return UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService().getRepository().findById(piece.getParentId()).orElse(null);
			
		if (piece.getPrentType().equals(PossibleNodeType.ONT))
			return UcmdbServiceProvider.getInstance().getOntService().getRepository().findById(piece.getParentId()).orElse(null);
		return null;
	}
	
}
