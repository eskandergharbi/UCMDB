package com.nettom.ace.ucmdb.domain.model.network.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRanVirtualInterfacePort is a Querydsl query type for RanVirtualInterfacePort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRanVirtualInterfacePort extends EntityPathBase<RanVirtualInterfacePort> {

    private static final long serialVersionUID = -831429726L;

    public static final QRanVirtualInterfacePort ranVirtualInterfacePort = new QRanVirtualInterfacePort("ranVirtualInterfacePort");

    public final QRanLogicalInterfacePort _super = new QRanLogicalInterfacePort(this);

    //inherited
    public final StringPath additionalInfo = _super.additionalInfo;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath ip = _super.ip;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath nextHopIp = _super.nextHopIp;

    //inherited
    public final StringPath participant = _super.participant;

    //inherited
    public final StringPath portKey = _super.portKey;

    //inherited
    public final NumberPath<Integer> subInterfaceIndex = _super.subInterfaceIndex;

    //inherited
    public final StringPath subnet = _super.subnet;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final NumberPath<Integer> vlan = _super.vlan;

    public QRanVirtualInterfacePort(String variable) {
        super(RanVirtualInterfacePort.class, forVariable(variable));
    }

    public QRanVirtualInterfacePort(Path<? extends RanVirtualInterfacePort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRanVirtualInterfacePort(PathMetadata metadata) {
        super(RanVirtualInterfacePort.class, metadata);
    }

}

