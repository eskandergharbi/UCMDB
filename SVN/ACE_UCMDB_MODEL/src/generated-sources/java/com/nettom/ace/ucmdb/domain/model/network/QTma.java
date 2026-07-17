package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTma is a Querydsl query type for Tma
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTma extends EntityPathBase<Tma> {

    private static final long serialVersionUID = -57085887L;

    public static final QTma tma = new QTma("tma");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final BooleanPath bypassmode = createBoolean("bypassmode");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath elementNodeId = createString("elementNodeId");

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

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QTma(String variable) {
        super(Tma.class, forVariable(variable));
    }

    public QTma(Path<? extends Tma> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTma(PathMetadata metadata) {
        super(Tma.class, metadata);
    }

}

