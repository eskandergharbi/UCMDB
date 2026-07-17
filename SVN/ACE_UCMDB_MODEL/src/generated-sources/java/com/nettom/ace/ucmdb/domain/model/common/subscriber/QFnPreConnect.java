package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFnPreConnect is a Querydsl query type for FnPreConnect
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFnPreConnect extends EntityPathBase<FnPreConnect> {

    private static final long serialVersionUID = 2144978137L;

    public static final QFnPreConnect fnPreConnect = new QFnPreConnect("fnPreConnect");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath ap = createString("ap");

    public final StringPath apSplitterInfo = createString("apSplitterInfo");

    public final StringPath atb = createString("atb");

    public final StringPath buildingName = createString("buildingName");

    public final StringPath buildingNo = createString("buildingNo");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath deviceId = createString("deviceId");

    public final StringPath dType = createString("dType");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fdh = createString("fdh");

    public final StringPath flatNo = createString("flatNo");

    public final StringPath floorNo = createString("floorNo");

    public final StringPath ftp = createString("ftp");

    public final StringPath handsetMake = createString("handsetMake");

    public final StringPath handsetSerialNo = createString("handsetSerialNo");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath olt = createString("olt");

    public final StringPath ontId = createString("ontId");

    public final StringPath ontMake = createString("ontMake");

    public final StringPath ontSerialNo = createString("ontSerialNo");

    public final StringPath packages = createString("packages");

    public final StringPath portVal = createString("portVal");

    public final StringPath preconnectNo = createString("preconnectNo");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final BooleanPath validatedWithIlink = createBoolean("validatedWithIlink");

    public final StringPath wifiPassword = createString("wifiPassword");

    public QFnPreConnect(String variable) {
        super(FnPreConnect.class, forVariable(variable));
    }

    public QFnPreConnect(Path<? extends FnPreConnect> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFnPreConnect(PathMetadata metadata) {
        super(FnPreConnect.class, metadata);
    }

}

