package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCiscoClassMap is a Querydsl query type for InvCiscoClassMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCiscoClassMap extends EntityPathBase<InvCiscoClassMap> {

    private static final long serialVersionUID = 764084487L;

    public static final QInvCiscoClassMap invCiscoClassMap = new QInvCiscoClassMap("invCiscoClassMap");

    public final StringPath classMapName = createString("classMapName");

    public final StringPath commandName = createString("commandName");

    public final StringPath configurationKind = createString("configurationKind");

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator> logicalOperator = createEnum("logicalOperator", com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator.class);

    public final StringPath nodeId = createString("nodeId");

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvCiscoClassMap(String variable) {
        super(InvCiscoClassMap.class, forVariable(variable));
    }

    public QInvCiscoClassMap(Path<? extends InvCiscoClassMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCiscoClassMap(PathMetadata metadata) {
        super(InvCiscoClassMap.class, metadata);
    }

}

