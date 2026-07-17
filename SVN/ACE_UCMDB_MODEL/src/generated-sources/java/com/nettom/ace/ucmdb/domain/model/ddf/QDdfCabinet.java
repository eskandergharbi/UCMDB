package com.nettom.ace.ucmdb.domain.model.ddf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QDdfCabinet is a Querydsl query type for DdfCabinet
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDdfCabinet extends EntityPathBase<DdfCabinet> {

    private static final long serialVersionUID = -1467620095L;

    public static final QDdfCabinet ddfCabinet = new QDdfCabinet("ddfCabinet");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinetType = createString("cabinetType");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath ddfId = createString("ddfId");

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

    public QDdfCabinet(String variable) {
        super(DdfCabinet.class, forVariable(variable));
    }

    public QDdfCabinet(Path<? extends DdfCabinet> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDdfCabinet(PathMetadata metadata) {
        super(DdfCabinet.class, metadata);
    }

}

