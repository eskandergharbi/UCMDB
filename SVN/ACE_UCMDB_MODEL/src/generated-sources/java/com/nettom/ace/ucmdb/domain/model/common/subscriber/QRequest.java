package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRequest is a Querydsl query type for Request
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRequest extends EntityPathBase<Request> {

    private static final long serialVersionUID = 1183472421L;

    public static final QRequest request = new QRequest("request");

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

    public final StringPath customerType = createString("customerType");

    public final StringPath deviceId = createString("deviceId");

    public final StringPath dType = createString("dType");

    public final StringPath errorCode = createString("errorCode");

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

    public final StringPath iptv = createString("iptv");

    public final BooleanPath migratedRequest = createBoolean("migratedRequest");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkType = createString("networkType");

    public final NumberPath<Integer> numCount = createNumber("numCount", Integer.class);

    public final StringPath obcTag = createString("obcTag");

    public final StringPath olt = createString("olt");

    public final StringPath ontId = createString("ontId");

    public final StringPath ontMake = createString("ontMake");

    public final StringPath ontSerialNo = createString("ontSerialNo");

    public final StringPath packages = createString("packages");

    public final StringPath pendAreaClass = createString("pendAreaClass");

    public final StringPath ports = createString("ports");

    public final StringPath portVal = createString("portVal");

    public final StringPath preconnectNo = createString("preconnectNo");

    public final StringPath relsBy = createString("relsBy");

    public final DateTimePath<java.util.Date> relsDate = createDateTime("relsDate", java.util.Date.class);

    public final StringPath relsRemarks = createString("relsRemarks");

    public final StringPath remarks = createString("remarks");

    public final StringPath requestNo = createString("requestNo");

    public final StringPath requestType = createString("requestType");

    public final NumberPath<Integer> scn = createNumber("scn", Integer.class);

    public final StringPath serviceType = createString("serviceType");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath swatSoNo = createString("swatSoNo");

    public final StringPath swatSoStatus = createString("swatSoStatus");

    public final StringPath swatWoNo = createString("swatWoNo");

    public final StringPath tag = createString("tag");

    public final BooleanPath validatedWithIlink = createBoolean("validatedWithIlink");

    public final StringPath wifiPassword = createString("wifiPassword");

    public QRequest(String variable) {
        super(Request.class, forVariable(variable));
    }

    public QRequest(Path<? extends Request> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRequest(PathMetadata metadata) {
        super(Request.class, metadata);
    }

}

