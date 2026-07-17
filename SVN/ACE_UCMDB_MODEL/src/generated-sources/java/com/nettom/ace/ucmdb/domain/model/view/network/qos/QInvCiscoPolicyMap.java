package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCiscoPolicyMap is a Querydsl query type for InvCiscoPolicyMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCiscoPolicyMap extends EntityPathBase<InvCiscoPolicyMap> {

    private static final long serialVersionUID = 1996004071L;

    public static final QInvCiscoPolicyMap invCiscoPolicyMap = new QInvCiscoPolicyMap("invCiscoPolicyMap");

    public final StringPath classMapName = createString("classMapName");

    public final StringPath commandName = createString("commandName");

    public final StringPath id = createString("id");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath policyMapName = createString("policyMapName");

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvCiscoPolicyMap(String variable) {
        super(InvCiscoPolicyMap.class, forVariable(variable));
    }

    public QInvCiscoPolicyMap(Path<? extends InvCiscoPolicyMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCiscoPolicyMap(PathMetadata metadata) {
        super(InvCiscoPolicyMap.class, metadata);
    }

}

