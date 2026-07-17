package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.Antenna;
import com.nettom.ace.ucmdb.domain.repository.AntennaRepository;

@Transactional(readOnly = true)
@Service
public class AntennaService extends UcmdbGenericEntityService<Antenna, String, AntennaRepository>{

}
