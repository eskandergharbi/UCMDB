package com.nettom.ace.ucmdb.api.controller;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.convert.ConversionService;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.data.querydsl.binding.QuerydslBindingsFactory;
import org.springframework.data.querydsl.binding.QuerydslPredicateBuilder;
import org.springframework.data.util.ClassTypeInformation;
import org.springframework.data.util.TypeInformation;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


import com.mobinets.nep.client.backend.service.GenericEntityService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

public class GenericEntityController<T, ID> implements InitializingBean{
	
	@Autowired protected GenericEntityService<T, ID> service;
	@Autowired private QuerydslBindingsFactory bindingsFactory;
	@Autowired private ConversionService conversionService;
	
	private QuerydslPredicateBuilder predicateBuilder;
	private Class<T> domainType;
	
	@Override
	public void afterPropertiesSet() throws Exception {
		this.predicateBuilder = new QuerydslPredicateBuilder(
				Optional.of(conversionService).orElseGet(DefaultConversionService::new),
				bindingsFactory.getEntityPathResolver());
	
		this.domainType = service.getDomainType();
	}
	
	private Optional<Predicate> checkPredicate(Predicate predicate) {
		if(predicate == null || 
				((predicate instanceof BooleanBuilder) && ((BooleanBuilder)predicate).getValue() == null))
			return Optional.ofNullable(null);
		
		return Optional.of(predicate);
	    
	}
	
	private Optional<Predicate> resolvePredicate(MultiValueMap<String, String> parameters){
		ClassTypeInformation<T> cti = ClassTypeInformation.from(domainType);
		TypeInformation<?> domainType = cti.getRequiredActualType();
		Predicate predicate = predicateBuilder.getPredicate(domainType, parameters, bindingsFactory.createBindingsFor(domainType));
		return checkPredicate(predicate);
		//-- TODO:
		// write a custom PredicateBuilder since the spring provided one do not take into account case where column do not exist in the model
		// e.g: http://localhost:8080/ai-job/find?jobId=1631566321630&id=4&id=5
		// return results while "id" column do not exist in the AiJob model
		// reason in the function org.springframework.data.querydsl.binding.QuerydslPredicateBuilder.getPredicate(TypeInformation<?>, MultiValueMap<String, String>, QuerydslBindings)
	}
	
	@GetMapping(value = "/count")
	public int countAnyMatching(@RequestParam MultiValueMap<String, String> parameters) {
		return resolvePredicate(parameters)
				.map(p -> Long.valueOf(service.countAnyMatching(p)).intValue())
				.orElse(0);
	}

	@GetMapping(value = "/find")
	public List<T> findAnyMatching(@RequestParam MultiValueMap<String, String> parameters) {
		return resolvePredicate(parameters)
				.map(p -> service.findAnyMatching(p))
				.orElse(Collections.emptyList());
	}
	
	@RequestMapping(method = RequestMethod.GET)
	public List<T> list() {
		return service.findAll();
	}
	
	@RequestMapping(method = RequestMethod.POST)
	public T create(@RequestBody T entity) {
		return service.save(entity);
	}
	
	@RequestMapping(value = "{id}", method = RequestMethod.PUT)
	public T update(@PathVariable(value = "id") ID id, @RequestBody T entity) {
		return service.save(entity);
	}
	
	@RequestMapping(value = "{id}", method = RequestMethod.DELETE)
	public void delete(@PathVariable(value = "id") ID id) {
		service.deleteById(id);
	}
	
	@RequestMapping(value = "{id}", method = RequestMethod.GET)
	public T get(@PathVariable(value = "id") ID id) {
		return service.loadById(id);
	}
}
