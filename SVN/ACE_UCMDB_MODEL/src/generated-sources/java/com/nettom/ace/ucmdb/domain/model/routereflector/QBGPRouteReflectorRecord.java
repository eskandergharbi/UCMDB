package com.nettom.ace.ucmdb.domain.model.routereflector;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBGPRouteReflectorRecord is a Querydsl query type for BGPRouteReflectorRecord
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBGPRouteReflectorRecord extends EntityPathBase<BGPRouteReflectorRecord> {

    private static final long serialVersionUID = -124906717L;

    public static final QBGPRouteReflectorRecord bGPRouteReflectorRecord = new QBGPRouteReflectorRecord("bGPRouteReflectorRecord");

    public final StringPath asNumber = createString("asNumber");

    public final StringPath clientLoopBackInterface = createString("clientLoopBackInterface");

    public final StringPath clientRouter = createString("clientRouter");

    public final StringPath connectInterface = createString("connectInterface");

    public final StringPath description = createString("description");

    public final StringPath group = createString("group");

    public final StringPath id = createString("id");

    public final StringPath reflector = createString("reflector");

    public final StringPath reflectorClusterId = createString("reflectorClusterId");

    public final StringPath reflectorLoopBackInterface = createString("reflectorLoopBackInterface");

    public final StringPath versionId = createString("versionId");

    public QBGPRouteReflectorRecord(String variable) {
        super(BGPRouteReflectorRecord.class, forVariable(variable));
    }

    public QBGPRouteReflectorRecord(Path<? extends BGPRouteReflectorRecord> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBGPRouteReflectorRecord(PathMetadata metadata) {
        super(BGPRouteReflectorRecord.class, metadata);
    }

}

