package com.nettom.ace.ucmdb.domain.model.ipaddress;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIPDataV6 is a Querydsl query type for IPDataV6
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIPDataV6 extends EntityPathBase<IPDataV6> {

    private static final long serialVersionUID = 1969828473L;

    public static final QIPDataV6 iPDataV6 = new QIPDataV6("iPDataV6");

    public final QAbstractIPData _super = new QAbstractIPData(this);

    //inherited
    public final StringPath assignedBy = _super.assignedBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> date = _super.date;

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath gateway = _super.gateway;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath index = _super.index;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath ipAddress = _super.ipAddress;

    //inherited
    public final StringPath ipRange = _super.ipRange;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus> ipStatus = _super.ipStatus;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkInterfaceName = createString("networkInterfaceName");

    //inherited
    public final StringPath nodeId = _super.nodeId;

    public final NumberPath<Integer> prefix = createNumber("prefix", Integer.class);

    //inherited
    public final StringPath requester = _super.requester;

    //inherited
    public final StringPath role = _super.role;

    //inherited
    public final StringPath routeDomain = _super.routeDomain;

    //inherited
    public final StringPath site = _super.site;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final StringPath zoneId = _super.zoneId;

    public QIPDataV6(String variable) {
        super(IPDataV6.class, forVariable(variable));
    }

    public QIPDataV6(Path<? extends IPDataV6> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIPDataV6(PathMetadata metadata) {
        super(IPDataV6.class, metadata);
    }

}

