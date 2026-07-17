package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.subscriber.InvSubscriber;
import com.nettom.ace.ucmdb.domain.repository.view.InvSubscriberRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvSubscriberService extends UcmdbGenericEntityService<InvSubscriber, String, InvSubscriberRepository> {

	public InvSubscriber findBySubscribreNumber(String number) {
		return getRepository().findBySubscribreNumber(number).orElse(null);
	}
}
