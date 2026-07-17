package com.nettom.ace.ucmdb.domain.model.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvZone is a Querydsl query type for InvZone
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvZone extends EntityPathBase<InvZone> {

    private static final long serialVersionUID = 123958491L;

    public static final QInvZone invZone = new QInvZone("invZone");

    public final NumberPath<Double> area = createNumber("area", Double.class);

    public final StringPath areaId = createString("areaId");

    public final StringPath backGrougColor = createString("backGrougColor");

    public final StringPath borderColor = createString("borderColor");

    public final StringPath boundaryType = createString("boundaryType");

    public final StringPath category = createString("category");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final BooleanPath defaultZone = createBoolean("defaultZone");

    public final StringPath displayName = createString("displayName");

    public final StringPath externalCode = createString("externalCode");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath networkId = createString("networkId");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentZone = createString("parentZone");

    public final StringPath statusName = createString("statusName");

    public final StringPath subnetStatus = createString("subnetStatus");

    public final StringPath zoneCategory = createString("zoneCategory");

    public final StringPath zoneTypeId = createString("zoneTypeId");

    public final StringPath zoneTypeName = createString("zoneTypeName");

    public QInvZone(String variable) {
        super(InvZone.class, forVariable(variable));
    }

    public QInvZone(Path<? extends InvZone> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvZone(PathMetadata metadata) {
        super(InvZone.class, metadata);
    }

}

