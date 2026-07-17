package com.nettom.ace.ucmdb.domain.model.ipaddress;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIPData is a Querydsl query type for IPData
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIPData extends EntityPathBase<IPData> {

    private static final long serialVersionUID = 1829980697L;

    public static final QIPData iPData = new QIPData("iPData");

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

    public final StringPath mask = createString("mask");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath networkInterfaceName = _super.networkInterfaceName;

    //inherited
    public final StringPath nodeId = _super.nodeId;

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

    public QIPData(String variable) {
        super(IPData.class, forVariable(variable));
    }

    public QIPData(Path<? extends IPData> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIPData(PathMetadata metadata) {
        super(IPData.class, metadata);
    }

}

