package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.ParameterInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QParameterInstance;
import com.nettom.ace.ucmdb.domain.repository.ParameterInstanceRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class ParameterInstanceService
		extends UcmdbGenericEntityService<ParameterInstance, String, ParameterInstanceRepository> {
	private QParameterInstance qParamInstance = QParameterInstance.parameterInstance;

	public List<ParameterInstance> findByCommandInstanceId(String cmdInstanceId) {
		if(cmdInstanceId == null)
			return new ArrayList<ParameterInstance>();
		
		return getJPAQueryFactory().select(qParamInstance).from(qParamInstance)
				.where(qParamInstance.commandInstance.eq(cmdInstanceId)).fetch();
	}
	
	@Transactional
	public List<ParameterInstance> saveInstances(List<ParameterInstance> instances) {
		for(ParameterInstance instance: instances) {
			if(instance.getId() == null) {
				instance.setId(generateId(instance));
				instance.setInsertDate(LocalDateTime.now());
				instance.setInsertedBy(AuthenticationUtils.getUserName());
			}else {
				instance.setUpdateDate(LocalDateTime.now());
				instance.setUpdatedBy(AuthenticationUtils.getUserName());
			}
		}
		return saveAll(instances);
	}
	public Map<String, String> getGroupedParameterInstanceValueByParameterId(CommandInstance command){
		HashMap<String, String> groupedParameterInstanceValueByName = new HashMap<String, String>();
		List<ParameterInstance> parameterInstances= findByCommandInstanceId(command.getId());
		if(parameterInstances!=null){
			for (ParameterInstance parameterInstance : parameterInstances) {
				groupedParameterInstanceValueByName.put(parameterInstance.getParameter(), parameterInstance.getParameterValue());
			}
		}
		return groupedParameterInstanceValueByName;
	}
}
