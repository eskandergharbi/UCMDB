package com.nettom.ace.ucmdb.domain.service.ucmdberrorimport;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImportLine;
import com.nettom.ace.ucmdb.domain.repository.ucmdberrorimport.UcmdbErrorImportLineRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class UcmdbErrorImportLineService
		extends UcmdbGenericEntityService<UcmdbErrorImportLine, String, UcmdbErrorImportLineRepository> {

}
