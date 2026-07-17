package com.nettom.ace.ucmdb.domain.model.ipaddress;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAbstractIPData is a Querydsl query type for AbstractIPData
 */
@Generated("com.querydsl.codegen.DefaultSupertypeSerializer")
public class QAbstractIPData extends EntityPathBase<AbstractIPData> {

    private static final long serialVersionUID = -693846821L;

    public static final QAbstractIPData abstractIPData = new QAbstractIPData("abstractIPData");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath assignedBy = createString("assignedBy");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final DateTimePath<java.time.LocalDateTime> date = createDateTime("date", java.time.LocalDateTime.class);

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath gateway = createString("gateway");

    public final StringPath id = createString("id");

    public final StringPath index = createString("index");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath ipRange = createString("ipRange");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus> ipStatus = createEnum("ipStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkInterfaceName = createString("networkInterfaceName");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath requester = createString("requester");

    public final StringPath role = createString("role");

    public final StringPath routeDomain = createString("routeDomain");

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneId = createString("zoneId");

    public QAbstractIPData(String variable) {
        super(AbstractIPData.class, forVariable(variable));
    }

    public QAbstractIPData(Path<? extends AbstractIPData> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAbstractIPData(PathMetadata metadata) {
        super(AbstractIPData.class, metadata);
    }

}

