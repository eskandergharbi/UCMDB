package com.nettom.ace.ucmdb.domain.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.history.manager.ChangeLogPreparationManager;
import com.nettom.ace.history.model.ChangeType;
import com.nettom.ace.history.model.HistoryMessage;
import com.nettom.ace.history.model.HistoryTrackable;
import com.nettom.ace.history.service.HistoryDelegateService;

@Service
public class HistoryDeletedItemService implements HasLogger{

	@Autowired
	private ChangeLogPreparationManager preparationManager;
	@Autowired
	private HistoryDelegateService historyDelegateService;

	public void considerItem(HistoryTrackable entity) {

		try {
			Set<HistoryMessage> historyMessages = preparationManager
					.prepareChangeLog(ChangeType.Deletion,entity).stream()
					.collect(Collectors.toSet());

			for (HistoryMessage historyMessage : historyMessages) {
				historyDelegateService.createEvent(historyMessage);
			}
		} catch (Exception e) {
			getLogger().error("Error while sending data to HE ",e);
		}

	}
}
