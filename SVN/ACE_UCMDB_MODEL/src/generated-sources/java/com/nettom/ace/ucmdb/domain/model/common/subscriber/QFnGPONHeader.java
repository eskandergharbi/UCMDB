package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFnGPONHeader is a Querydsl query type for FnGPONHeader
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFnGPONHeader extends EntityPathBase<FnGPONHeader> {

    private static final long serialVersionUID = 1302789415L;

    public static final QFnGPONHeader fnGPONHeader = new QFnGPONHeader("fnGPONHeader");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath accessPointNO = createString("accessPointNO");

    public final StringPath atbNum = createString("atbNum");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath connectivityOdfTerminalOdfFiber = createString("connectivityOdfTerminalOdfFiber");

    public final StringPath connectivityOdfTerminalOdfSpliterConnected = createString("connectivityOdfTerminalOdfSpliterConnected");

    public final StringPath cvlanIp = createString("cvlanIp");

    public final StringPath cvlanIptv = createString("cvlanIptv");

    public final StringPath cvlanSip = createString("cvlanSip");

    public final StringPath deviceName = createString("deviceName");

    public final StringPath exchange = createString("exchange");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath fdhCabinetType = createString("fdhCabinetType");

    public final StringPath fdhId = createString("fdhId");

    public final StringPath fdhSpliterDetailInfo = createString("fdhSpliterDetailInfo");

    public final StringPath ftpNum = createString("ftpNum");

    public final StringPath gponWire = createString("gponWire");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath mduEid = createString("mduEid");

    public final StringPath mduEqn = createString("mduEqn");

    public final StringPath mduIdInfo = createString("mduIdInfo");

    public final StringPath mduLocationName = createString("mduLocationName");

    public final StringPath mduMdfh = createString("mduMdfh");

    public final StringPath mduTid = createString("mduTid");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath odfFiberRackDetails = createString("odfFiberRackDetails");

    public final StringPath odfFiberRackDetailstatus = createString("odfFiberRackDetailstatus");

    public final StringPath odfFiberType = createString("odfFiberType");

    public final StringPath odfSpliterRACKNo = createString("odfSpliterRACKNo");

    public final StringPath odfTerminalDetailInfo = createString("odfTerminalDetailInfo");

    public final StringPath oltCardType = createString("oltCardType");

    public final StringPath oltEquipmentDetails = createString("oltEquipmentDetails");

    public final StringPath ontConnStatus = createString("ontConnStatus");

    public final StringPath ontMduSlnoEnd = createString("ontMduSlnoEnd");

    public final StringPath ontMduSlnoStart = createString("ontMduSlnoStart");

    public final StringPath sipIp = createString("sipIp");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subNo = createString("subNo");

    public final StringPath subscriberInfo = createString("subscriberInfo");

    public final StringPath svlanIp = createString("svlanIp");

    public final StringPath svlanIptv = createString("svlanIptv");

    public final StringPath svlanSip = createString("svlanSip");

    public final StringPath zonePhase = createString("zonePhase");

    public QFnGPONHeader(String variable) {
        super(FnGPONHeader.class, forVariable(variable));
    }

    public QFnGPONHeader(Path<? extends FnGPONHeader> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFnGPONHeader(PathMetadata metadata) {
        super(FnGPONHeader.class, metadata);
    }

}

