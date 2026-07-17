package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QZoneType is a Querydsl query type for ZoneType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QZoneType extends EntityPathBase<ZoneType> {

    private static final long serialVersionUID = -763080734L;

    public static final QZoneType zoneType = new QZoneType("zoneType");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QZoneType(String variable) {
        super(ZoneType.class, forVariable(variable));
    }

    public QZoneType(Path<? extends ZoneType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QZoneType(PathMetadata metadata) {
        super(ZoneType.class, metadata);
    }

}

