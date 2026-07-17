package com.nettom.ace.ucmdb.domain.model.catalog.preferences;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSatelliteCategory is a Querydsl query type for SatelliteCategory
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSatelliteCategory extends EntityPathBase<SatelliteCategory> {

    private static final long serialVersionUID = 199115911L;

    public static final QSatelliteCategory satelliteCategory = new QSatelliteCategory("satelliteCategory");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QSatelliteCategory(String variable) {
        super(SatelliteCategory.class, forVariable(variable));
    }

    public QSatelliteCategory(Path<? extends SatelliteCategory> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSatelliteCategory(PathMetadata metadata) {
        super(SatelliteCategory.class, metadata);
    }

}

