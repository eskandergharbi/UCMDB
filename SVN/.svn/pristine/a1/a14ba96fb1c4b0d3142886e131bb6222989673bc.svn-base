package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TreeSet;

import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.mpls.VLANIdInformation.VlanMode;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VlanInterface;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.vlan.Vlan;
import com.nettom.ace.ucmdb.domain.repository.version.VlanRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class VlanService extends FollowedEntityService<Vlan, String, VlanRepository> {

	public Vlan findByVersionIdAndVlanTag(String versionId, Integer vlanTag) {
		return getRepository().findByVersionIdAndVlanTag(versionId, vlanTag).orElse(null);
	}

	public void saveVlanForNepObject(String oldVlanId, String newVlanId, String nepId, String versionId)
			throws UcmdbException {
		boolean hasVlan = false, willHaveVlan = false;

		if (oldVlanId != null && !oldVlanId.isEmpty())
			hasVlan = true;
		if (newVlanId != null && !newVlanId.isEmpty())
			willHaveVlan = true;
		if (!hasVlan && !willHaveVlan)
			return;

		int oldVlanTag = 0, newVlanTag = 0;

		if (hasVlan) {
			try {
				oldVlanTag = Integer.valueOf(oldVlanId);
			} catch (NumberFormatException e) {
			}
		}
		if (willHaveVlan) {
			try {
				newVlanTag = Integer.valueOf(newVlanId);
			} catch (NumberFormatException e) {
				throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.vlanTag.should.be.number", newVlanId));
			}
			if (newVlanTag < NptConstants.minVlanIdValue || newVlanTag > NptConstants.maxVlanIdValue)
				throw new UcmdbException(I18nManager.getTextParam("ucmdb.exception.vlanTag.outside.limit", newVlanTag),
						NeTypes.IPDATA, Category.VLAN_CONSTRAINT);
		}

		if (hasVlan && willHaveVlan && oldVlanTag == newVlanTag)
			return;

		Vlan oldVlan = null, newVlan = null;

		if (hasVlan)
			oldVlan = findByVersionIdAndVlanTag(versionId, oldVlanTag);
		if (willHaveVlan) {
			newVlan = findByVersionIdAndVlanTag(versionId, newVlanTag);

			if (newVlan == null)
				newVlan = new Vlan(getIdStatic());

			newVlan.setVlanTag(newVlanTag);
			newVlan.setVersionId(versionId);

			save(newVlan);
		}
	}

	public void assignVLanId(String objectId, String objectType, String vlanLevel, Integer subInterfaceIndex,
			long vlanId, String vlanType, String mode, String versionId) throws UcmdbException {
		TelecomNodeBean<?> node = versionService.getTelecomNodeByNodeTypeAndObjectId(objectType, objectId, versionId);
		if (node == null) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("exception.object.notFound") + " " + objectType + ":" + objectId);
			e.setCat(Category.MISSING_OBJECT);
			throw e;
		}

//		if (vlanType.equals(NptConstants.C_VLAN))
			updateCVLanId(vlanLevel, subInterfaceIndex, vlanId, node, mode, versionId);
//		else {
//			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.updateVLanId.vlanType.notFound",
//					subInterfaceIndex, vlanLevel, node.toString()));
//			e.setCat(Category.MISSING_TYPE);
//			throw e;
//		}
	}

	private void updateCVLanId(String vlanLevel, Integer subInterfaceIndex, long vlanId, TelecomNodeBean<?> telecomNode,
			String mode, String versionId) throws UcmdbException {

		if (telecomNode instanceof NodeB) {
			NodeB nodeB = (NodeB) telecomNode;
			// if vlan defined at nodeB level
			if (vlanLevel.equals(telecomNode.getNptName())) {
				nodeB.setVlanId(vlanId);
				// update NodeB
//				VersionUpdateManager.getInstance().addNodeB(versionId, nodeB);
//				getAddPersister().addNodeB(nodeB);
				UcmdbServiceProvider.getInstance().getNodeBService().save(nodeB);
			}
		} else if (vlanLevel != null) {
			if (vlanLevel.toLowerCase().contains("vlan")) {
				LogicalInterface vlanInterface = null;
				for (LogicalInterface logicalInterface : versionService.getLogicalInterfacesByNodeId(versionId,
						telecomNode.getID_NPT())) {
					if (logicalInterface.getInterfaceName().equalsIgnoreCase(vlanLevel)) {
						vlanInterface = logicalInterface;
						break;
					}
				}
				if (vlanInterface == null) {
//					try {
						LogicalInterface logicalInterface = new VlanInterface();
						logicalInterface.setNodeType(telecomNode.getNeType());
						logicalInterface.setNodeId(telecomNode.getID_NPT());
						logicalInterface.setInterfaceName(vlanLevel);
						logicalInterface.setNodeState(InterfaceState.UP);
//						logicalInterface.setAdminStatus(AdminStatus.NOSHUTDOWN);
						logicalInterface.setOspfType(OspfType.NONE);
						logicalInterface.setLogicalInterfaceType(LogicalInterfaceType.L2_VLAN);
						try {
							UcmdbServiceProvider.getInstance().getLogicalInterfaceService()
									.saveLogicalInterface(logicalInterface.toInvLogicalInterface(), null, null, versionId, true, false, false);
						} catch (UcmdbException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						} catch (UcmdbWarning e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
//					} catch (UcmdbException e1) {
//						UcmdbException e = new UcmdbException(e1.getMessage());
//						e.setCat(Category.UNKNOWN_CATEGORY);
//						throw e;
//					}
				} else {
					saveVlanForNepObject(vlanInterface.getVlanId(), vlanId + "", vlanInterface.getId(), versionId);
					vlanInterface.setVlanId(vlanId + "");
//					getAddPersister().addNodeInterface(vlanInterface);
//					VersionUpdateManager.getInstance().addLogicalInterface(versionId, vlanInterface);
					UcmdbServiceProvider.getInstance().getLogicalInterfaceService().save(vlanInterface);
				}
			} else {
				NodeInterface nodeInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
						.getNodeInterface(telecomNode.getID_NPT(), telecomNode.getNeType(), vlanLevel, versionId);
				boolean isSubInterfaceLevel = false;

				if (subInterfaceIndex != null)
					isSubInterfaceLevel = true;

				if (nodeInterface == null) {
					UcmdbException e = new UcmdbException(UcmdbI18nManager
							.getTextParam("exception.interface.notFoundforNode", vlanLevel, telecomNode.toString()));
					e.setCat(Category.MISSING_INTERFACE);
					throw e;
				}

				// Update the subInterface vlanId
				if (isSubInterfaceLevel) {
					SubInterface subInterface = null;
					Collection<SubInterface> subInterfaces = nodeInterface.getSubInterfaces();
					for (SubInterface subI : subInterfaces) {
//						try {
							checkVlanId(telecomNode, vlanId + "", versionId);
//						} catch (UcmdbException e) {
//							UcmdbException e1 = new UcmdbException(e.getMessage());
//							e1.setCat(Category.MISSING_INTERFACE);
//							throw e1;
//						}
						if (subI.getIndex() != null && subI.getIndex().equals(subInterfaceIndex)) {
							subI.setVlanId(vlanId + "");
							saveVlanForNepObject(subI.getVlanId(), vlanId + "", subI.getId(), versionId);
//							getAddPersister().addSubInterface(subI);
//							VersionUpdateManager.getInstance().addSubInterface(versionId, subI);
							subInterface = subI;
							break;
						}
					}

					if (subInterface == null) {
						UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.subInterfaceNotFound",
								subInterfaceIndex, vlanLevel, telecomNode.toString()));
						e.setCat(Category.MISSING_INTERFACE);
						throw e;
					}

				} else {
					if (mode == null || mode.isEmpty()) {
						UcmdbException e = new UcmdbException(I18nManager.getText("exception.vlan.unknown.mode"));
						e.setCat(Category.WRONG_FORMAT);
						throw e;
					}

					VlanMode vlanMode = VlanMode.fromString(mode);
					if (vlanMode.equals(VlanMode.TRUNK)) {
						TreeSet<Integer> vlans = VlanUtils.getInterfacesVlans(nodeInterface.getVlanId(),
								nodeInterface.getVlanSetTrunk());
						vlans.add((int) vlanId);
						nodeInterface.setVlanSetTrunk(VlanUtils.convertVlansToTrunkFormat(vlans));
						nodeInterface.setVlanId(null);
					} else {
						saveVlanForNepObject(nodeInterface.getVlanId(), vlanId + "", nodeInterface.getId(), versionId);
						nodeInterface.setVlanId(vlanId + "");
					}
				}
				// update nodeInterface
				if (nodeInterface.getId() == null) {
					nodeInterface.setId(getIdStatic());
//					quickRemoveInterface(telecomNode, nodeInterface);
//					quickAddInterface(telecomNode, nodeInterface);
				}
//				NepRegistry.getVersion().getNodeInterfaceRepository().put(versionId, nodeInterface.getId(),
//						nodeInterface);
//				getAddPersister().addNodeInterface(nodeInterface.getNodeInterface());
			}
		}
	}

	public void checkVlanId(TelecomNodeBean<?> nodeBean, String vlanId, String versionId) throws UcmdbException {
		if (vlanId == null || vlanId.isEmpty())
			return;

//		VersionService versionService = NepServices.getVersionService();
		List<LogicalInterface> logicalInterfaces = versionService.getLogicalInterfacesByNodeId(versionId,
				nodeBean.getID_NPT());
		List<String> vlans = new ArrayList<String>();
		for (LogicalInterface logicalInterface : logicalInterfaces) {
			if (logicalInterface.getInterfaceName() != null
					&& logicalInterface.getInterfaceName().toLowerCase().contains("vlan")) {
				StringBuffer digit = new StringBuffer();
				for (Character c : logicalInterface.getInterfaceName().toCharArray()) {
					if (Character.isDigit(c))
						digit.append(c);
				}
				if (digit.length() > 0)
					vlans.add(digit.toString());
			}
		}
	
		if (vlans.contains(vlanId) && ManufacturerValue.Cisco.equals(nodeBean.getManufacturer()))
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ipAddressing.vlanId.not.valid", vlanId,
					nodeBean.getNptName()), null);
	}
	  public void checkVlanId(InvNode nodeBean, String vlanId, String versionId) throws UcmdbException {
			if (vlanId == null || vlanId.isEmpty())
				return;

			List<LogicalInterface> logicalInterfaces = versionService.getLogicalInterfacesByNodeId(versionId,
					nodeBean.getId());
			List<String> vlans = new ArrayList<String>();
			for (LogicalInterface logicalInterface : logicalInterfaces) {
				if (logicalInterface.getInterfaceName() != null
						&& logicalInterface.getInterfaceName().toLowerCase().contains("vlan")) {
					StringBuffer digit = new StringBuffer();
					for (Character c : logicalInterface.getInterfaceName().toCharArray()) {
						if (Character.isDigit(c))
							digit.append(c);
					}
					if (digit.length() > 0)
						vlans.add(digit.toString());
				}
			}
			if (vlans.contains(vlanId) && ManufacturerValue.Cisco
					.equals(ManufacturerValue.valueOfManufacturer(nodeBean.getManufacturerName())))
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ipAddressing.vlanId.not.valid", vlanId,
						nodeBean.getName()), null);
		}
//	public void quickRemoveInterface(NodeInterface nodeInterface) {
//		getNodeInterfacesList().remove((NodeInterface) nodeInterface);
//		if(getInterfacesCache() != null)
//			getInterfacesCache().remove(nodeInterface.getKey());
//	}
//	
//	public void quickAddInterface(NodeInterface nodeInterface) {
//		getNodeInterfacesList().add(nodeInterface);
//		if(getInterfacesCache() != null)
//			getInterfacesCache().put(nodeInterface.getKey(), (NodeInterface) nodeInterface);
//	}
}
