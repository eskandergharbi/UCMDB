package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology;
import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.GsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.QGsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.QRadioAntennaBand;
import com.nettom.ace.ucmdb.domain.model.network.QThreeWayNetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntennaBand;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.ThreeWayNetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.RadioAntennaBandService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class DeleteService {

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private VersionService versionService;
	@Autowired
	private RadioAntennaBandService radioAntennaBandService;

	public void deleteCellConnections(Cell cellBean, Set<RadioFreqChannelNum> oldBands, String versionId) {
		// delete antennas and accessories

		for (String key : cellBean.getNeConnections().keySet()) {
			for (String id : cellBean.getNeConnections().get(key)) {

				List<ThreeWayNetworkElementConnection> connection = UcmdbServiceProvider.getInstance()
						.getThreeWayNetworkElementConnectionService()
						.findAnyMatching(QThreeWayNetworkElementConnection.threeWayNetworkElementConnection.versionId
								.eq(versionId)
								.and(QThreeWayNetworkElementConnection.threeWayNetworkElementConnection.destinationType2
										.isNotNull())
								.and(QThreeWayNetworkElementConnection.threeWayNetworkElementConnection.destinationType2
										.eq(NptConstants.RADIO_ANTENNA)));
				if (connection.size() > 0) {
					RadioAntenna antenna = UcmdbServiceProvider.getInstance().getRadioAntennaService()
							.findByVersionIdAndId(versionId, connection.get(0).getDestinationElement2());
					if (antenna != null) {
//						antenna.removeCell((Cell) cellBean);
						deleteRadioAntennaBands(cellBean.getID_NPT(), antenna.getID_NPT(), oldBands, versionId);
					}
				}
			}
		}
	}

	private void deleteRadioAntennaBands(String cellid, String antennaId, Set<RadioFreqChannelNum> bands, String versionId) {
		RadioAntenna antenna = UcmdbServiceProvider.getInstance().getRadioAntennaService()
				.findByVersionIdAndId(versionId, antennaId);
		if (antenna != null) {
			Map<String, RadioAntennaBand> antennaBands = new HashMap<String, RadioAntennaBand>();
			for (RadioAntennaBand antennaBand : radioAntennaBandService
					.findAnyMatching(QRadioAntennaBand.radioAntennaBand.radioAntenna.eq(antenna.getId())))
				antennaBands.put(antennaBand.getRadioBand(), antennaBand);
			for (RadioFreqChannelNum band : bands) {
				boolean found = false;
				
				//TODO
				
//				for (LightNptObject light : antenna.getCells()) {
//					if (!light.getID_NPT().equals(cellid)) {
//						Set<String> cellbands = getCellBands(light.getID_NPT(), light.getNodeType(),
//								versionId);
//						if (cellbands.contains(band.getId())) {
//							found = true;
//							break;
//						}
//					}
//				}
				if (!found) {
					if (antennaBands.get(band) != null) {

//						antenna.getRadioBands().remove(antennaBands.get(band));
//						antenna.getBands().remove(antennaBands.get(band).getId());
//						getDeletePersister().addRadioAntennaBand(antennaBands.get(band));
//						VersionUpdateManager.getInstance().deleteRadioAntennaBand(versionId,
//								antennaBands.get(band).getId());

					}
				}
			}
			elementAdditionalInfoService.deleteElementAdditionalInfo(antenna, antenna.getVersionId());
			siteComponentService.saveSiteComponent(antenna, antenna.getVersionId());
		}

	}

	public Set<String> getCellBands(String cellid, PossibleNodeType type, String versionId) {
		Set<String> bands = new HashSet<String>();
		switch (type) {
		case GSM_CELL: {
			GsmCell cell = versionService.getGsmCell(versionId, cellid);
			for (GsmCellBand band : UcmdbServiceProvider.getInstance().getGsmCellBandService()
					.findAnyMatching(QGsmCellBand.gsmCellBand.gsmCell.eq(cell.getId())))
				bands.add(band.getFrequencyBand());
			break;
		}
		case ThreeGCell: {
			ThreeGCell cell = versionService.getThreeGCell(versionId, cellid);
			if (cell != null && cell.getFrequencyBand() != null) {
				bands.add(cell.getFrequencyBand());
			}
			break;
		}
		case LTE_CELL: {
			RadioFreqChannelNum band = getLteCellFrequencyBand(cellid, versionId);
			if (band != null)
				bands.add(band.getId());
			break;
		}
		default:
			break;
		}
		return bands;
	}

	public RadioFreqChannelNum getLteCellFrequencyBand(String cellid, String versionId) {
		LteCell cell = versionService.getLteCell(versionId, cellid);
		if (cell != null) {
			HashMap<String, Set<Float>> fddsOrTdds = new HashMap<>();
			
			//TODO
			
//			if (cell.getCellDuplexingMode() == DuplexMode.FDD) {
//				fddsOrTdds = cell.getEnodeb().getFddBandList();
//			} else {
//				fddsOrTdds = cell.getEnodeb().getTddBandList();
//			}
			if (fddsOrTdds != null) {
				for (String fdd : fddsOrTdds.keySet()) {

					RadioFreqChannelNum earfcnData = UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService()
							.findById(fdd + "_" + BandTechnology.FourGBand);
					if (earfcnData != null && cell.getDownlinkEarfcn() != null
							&& earfcnData.getMinDownlinkEarfcn() != null
							&& cell.getDownlinkEarfcn() >= earfcnData.getMinDownlinkEarfcn()
							&& (earfcnData.getMaxDownlinkEarfcn() == null
									|| cell.getDownlinkEarfcn() <= earfcnData.getMaxDownlinkEarfcn())) {
						return earfcnData;
					}
				}
			}
		}
		return null;
	}
}
