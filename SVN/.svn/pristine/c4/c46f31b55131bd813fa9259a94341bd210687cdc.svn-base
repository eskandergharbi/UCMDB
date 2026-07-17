package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mobinets.nep.model.qosConfiguration.Pointer;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Parameter;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterDescriptor;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameter;
import com.nettom.ace.ucmdb.domain.repository.ParameterRepository;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;

@Service
public class ParameterService extends UcmdbGenericEntityService<Parameter, String, ParameterRepository>{

	public List<Parameter> findParameterByCommand(String command){
		return getRepository().findParameterByCommand(command);
	}
	
	public Collection<String> getParentCommandIds(Command command) {
        Set<String> pointersList = new HashSet<>();
        List<Parameter> parameters =findAnyMatching(QParameter.parameter.command.eq(command.getId()));
        for (Parameter parameter : parameters) {
            try {
                ParameterDescriptor descriptor = SerializationUtils.readJackson(parameter.getDescriptor(), ParameterDescriptor.class);
                List<Pointer> pointers = descriptor.getValueValidators().stream()
                        .filter(validator -> validator instanceof Pointer)
                        .map(validator -> (Pointer) validator)
                        .collect(Collectors.toList());
                if (pointers != null)
                    pointersList.addAll(pointers.stream().map(Pointer::getCommandName).collect(Collectors.toSet()));
            } catch (Exception e) {
                // Log the error and continue
                continue;
            }
        }
        if (pointersList.size() > 0)
            return pointersList;
        return null;
    }
}
