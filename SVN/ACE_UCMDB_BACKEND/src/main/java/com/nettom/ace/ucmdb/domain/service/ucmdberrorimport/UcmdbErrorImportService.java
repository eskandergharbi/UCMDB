package com.nettom.ace.ucmdb.domain.service.ucmdberrorimport;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.repository.ucmdberrorimport.UcmdbErrorImportRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class UcmdbErrorImportService
		extends UcmdbGenericEntityService<UcmdbErrorImport, String, UcmdbErrorImportRepository> {

}
