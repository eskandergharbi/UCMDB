package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrx is a Querydsl query type for Trx
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrx extends EntityPathBase<Trx> {

    private static final long serialVersionUID = 575122950L;

    public static final QTrx trx = new QTrx("trx");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath chanType1 = createString("chanType1");

    public final StringPath chanType2 = createString("chanType2");

    public final StringPath chanType3 = createString("chanType3");

    public final StringPath chanType4 = createString("chanType4");

    public final StringPath chanType5 = createString("chanType5");

    public final StringPath chanType6 = createString("chanType6");

    public final StringPath chanType7 = createString("chanType7");

    public final StringPath chanType8 = createString("chanType8");

    public final StringPath elementNodeId = createString("elementNodeId");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath gsmcell = createString("gsmcell");

    public final BooleanPath halfRateSupported = createBoolean("halfRateSupported");

    public final BooleanPath hopping = createBoolean("hopping");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Integer> maio = createNumber("maio", Integer.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath trxType = createString("trxType");

    public QTrx(String variable) {
        super(Trx.class, forVariable(variable));
    }

    public QTrx(Path<? extends Trx> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrx(PathMetadata metadata) {
        super(Trx.class, metadata);
    }

}

