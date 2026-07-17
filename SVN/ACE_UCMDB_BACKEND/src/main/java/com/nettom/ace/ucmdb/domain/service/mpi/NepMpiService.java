package com.nettom.ace.ucmdb.domain.service.mpi;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpi.NepMpi;
import com.nettom.ace.ucmdb.domain.repository.mpi.NepMpiRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class NepMpiService extends UcmdbGenericEntityService<NepMpi, String, NepMpiRepository> {

}
