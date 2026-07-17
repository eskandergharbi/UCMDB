package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QReservedVlan is a Querydsl query type for ReservedVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QReservedVlan extends EntityPathBase<ReservedVlan> {

    private static final long serialVersionUID = 1117681615L;

    public static final QReservedVlan reservedVlan = new QReservedVlan("reservedVlan");

    public final StringPath assingnedBy = createString("assingnedBy");

    public final DateTimePath<java.time.LocalDateTime> date = createDateTime("date", java.time.LocalDateTime.class);

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath requester = createString("requester");

    public final StringPath site = createString("site");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlan = createString("vlan");

    public final StringPath zone = createString("zone");

    public QReservedVlan(String variable) {
        super(ReservedVlan.class, forVariable(variable));
    }

    public QReservedVlan(Path<? extends ReservedVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QReservedVlan(PathMetadata metadata) {
        super(ReservedVlan.class, metadata);
    }

}

