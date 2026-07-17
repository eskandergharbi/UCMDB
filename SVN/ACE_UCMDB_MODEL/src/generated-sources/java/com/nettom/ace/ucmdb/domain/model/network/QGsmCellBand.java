package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGsmCellBand is a Querydsl query type for GsmCellBand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGsmCellBand extends EntityPathBase<GsmCellBand> {

    private static final long serialVersionUID = -1669673711L;

    public static final QGsmCellBand gsmCellBand = new QGsmCellBand("gsmCellBand");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath frequencyBand = createString("frequencyBand");

    public final StringPath gsmCell = createString("gsmCell");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> order = createNumber("order", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QGsmCellBand(String variable) {
        super(GsmCellBand.class, forVariable(variable));
    }

    public QGsmCellBand(Path<? extends GsmCellBand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGsmCellBand(PathMetadata metadata) {
        super(GsmCellBand.class, metadata);
    }

}

