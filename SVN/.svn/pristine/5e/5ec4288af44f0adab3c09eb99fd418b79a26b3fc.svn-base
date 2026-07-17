package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.network.GsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.QGsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.repository.network.RadioFreqChannelNumRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
@Transactional(readOnly = true)
public class RadioFreqChannelNumService extends UcmdbGenericEntityService<RadioFreqChannelNum, String, RadioFreqChannelNumRepository> {

	public RadioFreqChannelNum findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
	
	public RadioFreqChannelNum getFrequencyBand1(GsmCell cell, Bts bst) {
		try {
			String radioFreqChannelNumId = null;
			RadioFreqChannelNum radioFreqChannelNum = null;
			
			GsmCellBand gsmCellBand = null;
			try {
				gsmCellBand = UcmdbServiceProvider.getInstance().getGsmCellBandService()
						.findAnyMatching(QGsmCellBand.gsmCellBand.gsmCell.eq(cell.getId())).stream().findFirst().orElse(null);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			if(gsmCellBand != null ) {
				if(gsmCellBand.getOrder() == 0) {
						radioFreqChannelNumId = gsmCellBand.getFrequencyBand();
					}
					if(radioFreqChannelNumId != null) radioFreqChannelNum = UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService().loadById(radioFreqChannelNumId);
						
			}
			if(gsmCellBand != null && radioFreqChannelNumId != null) return radioFreqChannelNum;
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
}
