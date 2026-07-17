package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandDescriptor;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.OS;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommand;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.Protocol;
import com.nettom.ace.ucmdb.domain.repository.CommandRepository;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;

@Service
public class CommandService extends UcmdbGenericEntityService<Command, String, CommandRepository> {

public	List<Command> getCommandByOS(OS os) {
		  List<Command> commandAlls =findAnyMatching();
	        return commandAlls.stream()
	                .filter(command -> command.getDescriptor() != null && !command.getDescriptor().isEmpty()
	                        && SerializationUtils.readJackson(command.getDescriptor(), CommandDescriptor.class)
	                        .getCompatibleOS().stream().anyMatch(compatibleOs -> compatibleOs.equals(os)))
	                .collect(Collectors.toList());
	}

	List<Command> findCommandAlls(){
		return findAnyMatching();
	}

	public List<Command> getByProtocol(Protocol protocol){
		if(protocol == null)
			return new ArrayList<Command>();
		return findAnyMatching(QCommand.command.protocol.eq(protocol));
	}
	
	public List<Command> findAll(String stringFilter) {
		if (stringFilter == null || stringFilter.isEmpty()) {
			return findCommandAlls();
		} else {
			return getRepository().search(stringFilter);
		}
	}
}
