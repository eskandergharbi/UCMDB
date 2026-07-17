package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;
import com.nettom.ace.ucmdb.domain.repository.version.InvVpnCommandRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvVpnCommandService extends UcmdbGenericEntityService<InvVpnCommand, String, InvVpnCommandRepository> {

}
