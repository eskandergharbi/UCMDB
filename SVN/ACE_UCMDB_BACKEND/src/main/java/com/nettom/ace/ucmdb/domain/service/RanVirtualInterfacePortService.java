package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.logical.RanVirtualInterfacePort;
import com.nettom.ace.ucmdb.domain.repository.version.RanVirtualInterfacePortRepository;

@Service
public class RanVirtualInterfacePortService extends UcmdbGenericEntityService<RanVirtualInterfacePort, String, RanVirtualInterfacePortRepository> {
}