package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDdfConnectivity is a Querydsl query type for InvDdfConnectivity
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDdfConnectivity extends EntityPathBase<InvDdfConnectivity> {

    private static final long serialVersionUID = -321790482L;

    public static final QInvDdfConnectivity invDdfConnectivity = new QInvDdfConnectivity("invDdfConnectivity");

    public final StringPath cabinetName = createString("cabinetName");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath ddrPort2 = createString("ddrPort2");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath magazineName = createString("magazineName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath portName = createString("portName");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvDdfConnectivity(String variable) {
        super(InvDdfConnectivity.class, forVariable(variable));
    }

    public QInvDdfConnectivity(Path<? extends InvDdfConnectivity> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDdfConnectivity(PathMetadata metadata) {
        super(InvDdfConnectivity.class, metadata);
    }

}

