package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceArea is a Querydsl query type for ServiceArea
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceArea extends EntityPathBase<ServiceArea> {

    private static final long serialVersionUID = 422718564L;

    public static final QServiceArea serviceArea = new QServiceArea("serviceArea");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath lac = createString("lac");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath objectId = createString("objectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QServiceArea(String variable) {
        super(ServiceArea.class, forVariable(variable));
    }

    public QServiceArea(Path<? extends ServiceArea> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceArea(PathMetadata metadata) {
        super(ServiceArea.class, metadata);
    }

}

