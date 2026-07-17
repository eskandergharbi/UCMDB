package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrafficUnit is a Querydsl query type for TrafficUnit
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrafficUnit extends EntityPathBase<TrafficUnit> {

    private static final long serialVersionUID = -1481371814L;

    public static final QTrafficUnit trafficUnit = new QTrafficUnit("trafficUnit");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Float> capacity = createNumber("capacity", Float.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Long> duplicate = createNumber("duplicate", Long.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath group = createString("group");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath insideMainPort = createBoolean("insideMainPort");

    public final StringPath inverseNodeId = createString("inverseNodeId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> operationalStatus = createNumber("operationalStatus", Integer.class);

    public final StringPath sharedL1LinkId = createString("sharedL1LinkId");

    public final StringPath sharedNodeId = createString("sharedNodeId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath trafficName = createString("trafficName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode> trafficNode = createEnum("trafficNode", com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType> trafficType = createEnum("trafficType", com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType.class);

    public final StringPath transmissionLinkId = createString("transmissionLinkId");

    public final StringPath tributaryDetails = createString("tributaryDetails");

    public final NumberPath<Long> tributaryNumber = createNumber("tributaryNumber", Long.class);

    public final StringPath TS0 = createString("TS0");

    public final StringPath TS1 = createString("TS1");

    public final StringPath TS10 = createString("TS10");

    public final StringPath TS11 = createString("TS11");

    public final StringPath TS12 = createString("TS12");

    public final StringPath TS13 = createString("TS13");

    public final StringPath TS14 = createString("TS14");

    public final StringPath TS15 = createString("TS15");

    public final StringPath TS16 = createString("TS16");

    public final StringPath TS17 = createString("TS17");

    public final StringPath TS18 = createString("TS18");

    public final StringPath TS19 = createString("TS19");

    public final StringPath TS2 = createString("TS2");

    public final StringPath TS20 = createString("TS20");

    public final StringPath TS21 = createString("TS21");

    public final StringPath TS22 = createString("TS22");

    public final StringPath TS23 = createString("TS23");

    public final StringPath TS24 = createString("TS24");

    public final StringPath TS25 = createString("TS25");

    public final StringPath TS26 = createString("TS26");

    public final StringPath TS27 = createString("TS27");

    public final StringPath TS28 = createString("TS28");

    public final StringPath TS29 = createString("TS29");

    public final StringPath TS3 = createString("TS3");

    public final StringPath TS30 = createString("TS30");

    public final StringPath TS31 = createString("TS31");

    public final StringPath TS4 = createString("TS4");

    public final StringPath TS5 = createString("TS5");

    public final StringPath TS6 = createString("TS6");

    public final StringPath TS7 = createString("TS7");

    public final StringPath TS8 = createString("TS8");

    public final StringPath TS9 = createString("TS9");

    public final StringPath versionId = createString("versionId");

    public QTrafficUnit(String variable) {
        super(TrafficUnit.class, forVariable(variable));
    }

    public QTrafficUnit(Path<? extends TrafficUnit> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrafficUnit(PathMetadata metadata) {
        super(TrafficUnit.class, metadata);
    }

}

