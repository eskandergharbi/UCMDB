package com.nettom.ace.ucmdb.domain.service;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanPath;
import com.querydsl.core.types.dsl.DateTimePath;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringPath;

public class UcmdbGenericEntityService<E, ID, R extends AbstractEntityRepository<E, ID>> extends UcmdbAbstractService<E, ID, R> {
	
	protected static final String NODE_NAME_AND_ID_SHOULD_BE_FILLED = UcmdbI18nManager.getText("exception.node.fillNameAndId");
	protected static final String NODE_NAME_ALREADY_EXIST = UcmdbI18nManager.getText("exception.name.already.exist");
	protected static final String NODE_OBJECT_ID_ALREADY_EXIST = UcmdbI18nManager.getText("exception.id.already.exist");
	protected static final String FILL_NAME = UcmdbI18nManager.getText("exception.node.fillName");
	protected static final String FILL_OBJECT_ID = UcmdbI18nManager.getText("exception.node.objectId");
	protected static final String DUPLICATE_ROUTING_TABLE =  UcmdbI18nManager.getText("ucmdb.invValidRoutingTable.exception.service.routingTable.duplicate.routingTableRecord");
	
	@Autowired
	protected VersionService versionService;
	
	@Autowired
	protected NetStatusService netStatusService;
	@Autowired
	private IdGeneratorService idGeneratorService;
	
	public static String getIdStatic() {
		return UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}
	public  String generateId(Object  o) {
		return idGeneratorService.generateId(o);
	}
	@Override
	public R getRepository() {
		return (R) super.getRepository();
	}
	
    public Collection<E> findAll(Map<String, String> filters) {
        return findAnyMatching(buildPredicateFromMap(filters));
    }

    @SuppressWarnings("unchecked")
    protected Predicate buildPredicateFromMap(Map<String, String> filters) {
        if (filters == null || filters.isEmpty()) {
            return null;
        }

        Class<E> entityClass = getEntityClass();

        // Build the Q class name (change package from model to qmodel)
        String qClassName = entityClass.getPackage().getName() +
                ".Q" + entityClass.getSimpleName();

        try {
            // Load Q class dynamically
            Class<?> qClass = Class.forName(qClassName);

            // Get the static field inside Q class (e.g., QBsc.bsc)
            String qFieldName = decapitalize(entityClass.getSimpleName());
            Field staticField = qClass.getField(qFieldName);
            EntityPathBase<?> qEntity = (EntityPathBase<?>) staticField.get(null);

            BooleanBuilder builder = new BooleanBuilder();

            for (Map.Entry<String, String> entry : filters.entrySet()) {
                String fieldName = entry.getKey();
                String value = entry.getValue();

                if (value == null || value.trim().isEmpty()) continue;

                try {
                    // Get field from Q class
                    Field qField = qEntity.getClass().getField(fieldName);
                    Object qPath = qField.get(qEntity);

                    if (qPath instanceof StringPath) {
                        builder.and(((StringPath) qPath).eq(value));

                    } else if (qPath instanceof NumberPath) {
                        NumberPath<?> numberPath = (NumberPath<?>) qPath;
                        Class<?> numberType = numberPath.getType();

                        if (numberType == Integer.class) {
                            builder.and(((NumberPath<Integer>) numberPath).eq(Integer.valueOf(value)));
                        } else if (numberType == Long.class) {
                            builder.and(((NumberPath<Long>) numberPath).eq(Long.valueOf(value)));
                        } else if (numberType == Float.class) {
                            builder.and(((NumberPath<Float>) numberPath).eq(Float.valueOf(value)));
                        } else if (numberType == Double.class) {
                            builder.and(((NumberPath<Double>) numberPath).eq(Double.valueOf(value)));
                        } else {
                            System.out.println("Unsupported number type: " + numberType);
                        }

                    } else if (qPath instanceof BooleanPath) {
                        builder.and(((BooleanPath) qPath).eq(Boolean.valueOf(value)));

                    } else if (qPath instanceof DateTimePath) {
                        DateTimePath<?> dtPath = (DateTimePath<?>) qPath;
                        Class<?> dtType = dtPath.getType();

                        if (dtType == LocalDateTime.class) {
                            LocalDateTime dateTime = LocalDateTime.parse(value, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                            builder.and(((DateTimePath<LocalDateTime>) dtPath).eq(dateTime));
                        } else {
                            System.out.println("Unsupported date type: " + dtType);
                        }

                    } else {
                        System.out.println("Unsupported field type in Q-class: " + fieldName + " → " + qPath.getClass().getSimpleName());
                    }

                } catch (NoSuchFieldException | IllegalAccessException e) {
                    System.out.println("Skipping unknown or inaccessible field in Q-class: " + fieldName);
                }
            }

            return builder;

        } catch (ClassNotFoundException | NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to resolve Q class or static instance for: " + entityClass.getName(), e);
        }
    }

 
    private String decapitalize(String name) {
        if (name == null || name.isEmpty()) return name;
        return Character.toLowerCase(name.charAt(0)) + name.substring(1);
    }
    protected String getPortFromTid(String port) {
    	String realPortKey = "";
    	if (port != null) {
    		String[] ports = port.split("/");
    		if (ports != null)
    			ports[0] = ports[0].replaceAll("[^0-9]", "");

    		realPortKey = "1/" + ports[0] + "/" + ports[1] + "/0/" + ports[2];
    	}
    	return realPortKey;
    }
    
protected String getNewName(String oldName, String oldChunk, String newChunk) {
	if (oldName.contains(oldChunk))
		return oldName.replace(oldChunk, newChunk);
	else
		return newChunk + "_" + oldName;
}

protected ServiceType getServiceTrailType(NodeInterfaceBean nodeInterfaceBean, boolean hasOnlyVoice) {
	if (nodeInterfaceBean.getInterfaceType() == null)
		return null;
	else if (nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.COMBO && hasOnlyVoice)
		return ServiceType.Voice;
	else if (nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.COMBO && !hasOnlyVoice)
		return ServiceType.CopperCombo;
	else if (nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.POTS)
		return ServiceType.Voice;
	else if (nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.VDSL
			|| nodeInterfaceBean.getInterfaceType() == NodeInterfaceType.VDSL2)
		return ServiceType.Data_IPTV;
	else if (nodeInterfaceBean.getInterfaceType().isXDSL())
		return ServiceType.Data;
	return null;
}
}
