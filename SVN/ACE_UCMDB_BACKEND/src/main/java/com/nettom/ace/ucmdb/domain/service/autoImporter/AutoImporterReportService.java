package com.nettom.ace.ucmdb.domain.service.autoImporter;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImporterReport;
import com.nettom.ace.ucmdb.domain.repository.autoImporter.AutoImporterReportRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AutoImporterReportService extends UcmdbGenericEntityService<AutoImporterReport, String, AutoImporterReportRepository>{

}
