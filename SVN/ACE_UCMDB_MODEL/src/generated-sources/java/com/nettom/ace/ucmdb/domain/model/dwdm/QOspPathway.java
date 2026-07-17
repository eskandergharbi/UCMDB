package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspPathway is a Querydsl query type for OspPathway
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspPathway extends EntityPathBase<OspPathway> {

    private static final long serialVersionUID = -1554449527L;

    public static final QOspPathway ospPathway = new QOspPathway("ospPathway");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    // custom
    public final com.querydsl.spatial.locationtech.jts.JTSLineStringPath geometry = new com.querydsl.spatial.locationtech.jts.JTSLineStringPath(forProperty("geometry"));

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final DateTimePath<java.time.LocalDateTime> installDate = createDateTime("installDate", java.time.LocalDateTime.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath operator = createString("operator");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site1Id = createString("site1Id");

    public final StringPath site2Id = createString("site2Id");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath workOrder = createString("workOrder");

    public QOspPathway(String variable) {
        super(OspPathway.class, forVariable(variable));
    }

    public QOspPathway(Path<? extends OspPathway> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspPathway(PathMetadata metadata) {
        super(OspPathway.class, metadata);
    }

}

