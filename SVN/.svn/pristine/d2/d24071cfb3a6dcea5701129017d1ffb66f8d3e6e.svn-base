package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;

@Service
public class QosConfigurationService {
	
	@Autowired
	private CommandService commandService;
	
	
	public Collection<Command> getAllCommands(){
		return commandService.findCommandAlls();
	}
	
	
}
