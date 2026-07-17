package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvELineHistory;
import com.nettom.ace.ucmdb.domain.repository.view.InvELineHistoryRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvELineHistoryService extends UcmdbGenericEntityService<InvELineHistory, String, InvELineHistoryRepository>{

}
