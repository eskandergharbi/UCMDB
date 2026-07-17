package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimRouteLink;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.repository.version.Level1LinkRepository;

@Service
public class Level1LinkService extends UcmdbGenericEntityService<Level1Link, String,Level1LinkRepository>{
	
	public List<Level1Link> findByNode1idAndNode2idAndVersionId(String node1id, String node2id,String versionId){
		return getRepository().findByNode1idAndNode2idAndVersionId(node1id,node2id,versionId);
	}
	public List<Level1Link> getL1Link(String nodeid, String versionId) {
		
		List<Level1Link> l1link = getNodeLevel1Links(nodeid);
		if(l1link == null)
			return new ArrayList<Level1Link>();
		return l1link;
	}
	
	public List<Level1Link> getNodeLevel1Links(String node) {
		
		List<Level1Link> links = new ArrayList<Level1Link>();
		Map<String, Set<DimRouteLink>> nodeLevel1Links = new HashMap<String, Set<DimRouteLink>>();
		
		Set<DimRouteLink> linksOnNode = nodeLevel1Links.get(node);
		if(linksOnNode != null)
			for (DimRouteLink link : linksOnNode)
			{
				links.add((Level1Link) link);
			}
		return links;
	}
	
	public void deleteL1Link(Level1Link l1link, String versionId) {
		
		deletePieceforLevel1Link(l1link, versionId);// to be complete later
	}
	
	public void deletePieceforLevel1Link(Level1Link link, String versionId) {
		
		if(link != null)
		{
			String node1id = link.getNode1id();
			if(node1id != null)
			{
				List<Level1Link> links = getL1Link(node1id, versionId);
				if(links.size() == 1 && links.contains(link))
				{
					Node node1 = (Node) searchNode(node1id);

					if(node1 != null)
					{
						/*if(node1 instanceof GsmDfdPiece || node1 instanceof AdmPiece || node1 instanceof DxxPiece || node1 instanceof AtmSwitchPiece || node1 instanceof CloudPiece || node1 instanceof XDSLSplitterPiece						
						|| node1 instanceof SmartExtensionPiece || node1 instanceof OdfPiece || node1 instanceof IduPiece || node1 instanceof RouterPiece || node1 instanceof EthernetSwitchPiece)
						{
							TelecomNodeBean parent = getNodeFromNodePiece(node1id, versionId);
							if(parent != null)
								deletePieceForNode(parent, node1, versionId, versionService);
							
						}*/
					}
				}
			}
			String node2id = link.getNode2id();
			if(node2id != null)
			{
				List<Level1Link> links = getL1Link(node2id, versionId);
				if(links.size() == 1 && links.contains(link))
				{
					Node node2 = (Node) searchNode(node2id);
					if(node2 != null)
					{
						
						/*if(node2 instanceof GsmDfdPiece || node2 instanceof AdmPiece || node2 instanceof DxxPiece || node2 instanceof AtmSwitchPiece  || node2 instanceof CloudPiece || node2 instanceof SmartExtensionPiece
						        || node2 instanceof OdfPiece || node2 instanceof IduPiece || node2 instanceof RouterPiece || node2 instanceof EthernetSwitchPiece || node2 instanceof XDSLSplitterPiece)
						{
							TelecomNodeBean parent = getNodeFromNodePiece(node2id, versionId);
							if(parent != null)
								deletePieceForNode(parent, node2, versionId, versionService);
							
						}*/
					}
				}
			}
		}
	}
	
	public DimNode searchNode(String itemId) {
		Map<String, DimNode> nodesMap = new HashMap<String, DimNode>();
		return nodesMap.get(itemId);
	}
	

}
