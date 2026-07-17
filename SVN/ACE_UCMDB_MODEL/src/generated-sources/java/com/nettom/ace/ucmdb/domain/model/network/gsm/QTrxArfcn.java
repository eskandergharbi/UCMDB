package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrxArfcn is a Querydsl query type for TrxArfcn
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrxArfcn extends EntityPathBase<TrxArfcn> {

    private static final long serialVersionUID = 727415578L;

    public static final QTrxArfcn trxArfcn = new QTrxArfcn("trxArfcn");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Integer> arfcn = createNumber("arfcn", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath trx = createString("trx");

    public QTrxArfcn(String variable) {
        super(TrxArfcn.class, forVariable(variable));
    }

    public QTrxArfcn(Path<? extends TrxArfcn> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrxArfcn(PathMetadata metadata) {
        super(TrxArfcn.class, metadata);
    }

}

