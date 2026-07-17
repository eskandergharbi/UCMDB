package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.service.NodeBoardService;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;

public class EricssonIduTerminalAndFarEndIdServerCsvHandler extends ServerCsvHandler {

//	private static final Log log = LogFactory.getLog(EricssonIduTerminalAndFarEndIdServerCsvHandler.class);

	// Map<IDU Object Id, Map<slot index, IduEricssonInfo>>
	private Map<String, Map<Integer, IduEricssonInfo>> map = new HashMap<String, Map<Integer, IduEricssonInfo>>();
	private Map<String, Idu> iduObjectIdMap = new HashMap<String, Idu>();

	private IduTypeService iduTypeService;
	private NodeBoardService nodeBoardService;

	public EricssonIduTerminalAndFarEndIdServerCsvHandler(Attribute[] attributes, String versionId,
			NodeBoardService nodeBoardService, IduTypeService iduTypeService) {
		super(attributes, versionId);

		this.nodeBoardService = nodeBoardService;
		this.iduTypeService = iduTypeService;

		initIduObjectIdMap();
	}

	private void initIduObjectIdMap() {
		IduType iduType = null;
		for (Idu idu : versionService.getIdus(versionId))
			if (idu.getType() != null) {
				iduType = iduTypeService.loadById(idu.getType());
				if (iduType.getManufacturerName() != null)
					if (iduType.getManufacturerName().equalsIgnoreCase("Ericsson"))
						iduObjectIdMap.put(idu.getObjectId(), idu);
			}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String iduId = valueTab[0];

				if (iduId != null && iduObjectIdMap.containsKey(iduId)) {
					int slotIndex;

					try {
						slotIndex = Integer.parseInt(valueTab[1]);
					} catch (NumberFormatException e) {
						throw new UcmdbException("Slot index shall be number " + iduId);
					}

					String terminalId = valueTab[2];
					String farEndId = valueTab[3];

					Map<Integer, IduEricssonInfo> terminalIds = map.get(iduId);

					if (terminalIds == null) {
						terminalIds = new HashMap<Integer, IduEricssonInfo>();
						map.put(iduId, terminalIds);
					}

					terminalIds.put(slotIndex, new IduEricssonInfo(terminalId, farEndId));
				} else
					throw new UcmdbException("No Ericsson IDU with ID " + iduId);
			} catch (Exception e) {
//				buffer.append("line " + _lineNumber + ": " + e.getMessage());
//				buffer.append("\n");
				getLogger().error(e.getMessage(), e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (map.size() != 0) {
			try {
				for (Entry<String, Map<Integer, IduEricssonInfo>> e1 : map.entrySet()) {
					Idu idu = iduObjectIdMap.get(e1.getKey());

					for (Entry<Integer, IduEricssonInfo> e2 : e1.getValue().entrySet()) {
						try {
//							BoardBean board = PIUtil.getBoard(0, e2.getKey(), 1, 1, new HashMap<String, BoardBean>());
							NodeBoard nodeBoard = nodeBoardService.findBoardByNodeAndCabinetAndSlot(versionId,
									idu.getId(), PossibleNodeType.IDU.toString(), 1, 1, e2.getKey(), 0);

							if (nodeBoard != null) {
								nodeBoard.setTerminalId(e2.getValue().terminalId);
								nodeBoard.setFarEndId(e2.getValue().farEndId);

								nodeBoardService.save(nodeBoard);
//								addPersister.addNodeBoard(board.getBoardView());
							} else
								throw new UcmdbException(
										"No board found on slot " + e2.getKey() + " for IDU " + idu.getName());
						} catch (Exception ex) {
							getLogger().error(ex.getMessage(), ex);
//							buffer.append(ex.getMessage());
//							buffer.append("\n");
						}
					}
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private class IduEricssonInfo {
		String terminalId, farEndId;

		IduEricssonInfo(String terminalId, String farEndId) {
			this.terminalId = terminalId;
			this.farEndId = farEndId;
		}
	}
}