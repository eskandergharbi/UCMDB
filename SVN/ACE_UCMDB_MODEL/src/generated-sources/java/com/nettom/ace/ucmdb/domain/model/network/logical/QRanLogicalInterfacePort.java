package com.nettom.ace.ucmdb.domain.model.network.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRanLogicalInterfacePort is a Querydsl query type for RanLogicalInterfacePort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRanLogicalInterfacePort extends EntityPathBase<RanLogicalInterfacePort> {

    private static final long serialVersionUID = -833981596L;

    public static final QRanLogicalInterfacePort ranLogicalInterfacePort = new QRanLogicalInterfacePort("ranLogicalInterfacePort");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath additionalInfo = createString("additionalInfo");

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

    public final StringPath ip = createString("ip");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nextHopIp = createString("nextHopIp");

    public final StringPath participant = createString("participant");

    public final StringPath portKey = createString("portKey");

    public final NumberPath<Integer> subInterfaceIndex = createNumber("subInterfaceIndex", Integer.class);

    public final StringPath subnet = createString("subnet");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Integer> vlan = createNumber("vlan", Integer.class);

    public QRanLogicalInterfacePort(String variable) {
        super(RanLogicalInterfacePort.class, forVariable(variable));
    }

    public QRanLogicalInterfacePort(Path<? extends RanLogicalInterfacePort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRanLogicalInterfacePort(PathMetadata metadata) {
        super(RanLogicalInterfacePort.class, metadata);
    }

}

