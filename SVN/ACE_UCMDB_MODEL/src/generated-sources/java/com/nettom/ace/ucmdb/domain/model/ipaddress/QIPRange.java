package com.nettom.ace.ucmdb.domain.model.ipaddress;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIPRange is a Querydsl query type for IPRange
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIPRange extends EntityPathBase<IPRange> {

    private static final long serialVersionUID = 907750574L;

    public static final QIPRange iPRange = new QIPRange("iPRange");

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

    public final StringPath fromIP = createString("fromIP");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath IPRangeId = createString("IPRangeId");

    public final StringPath mask = createString("mask");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus> rangeStatus = createEnum("rangeStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus.class);

    public final StringPath requester = createString("requester");

    public final StringPath role = createString("role");

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath toIP = createString("toIP");

    public final StringPath versionId = createString("versionId");

    public final StringPath zone = createString("zone");

    public QIPRange(String variable) {
        super(IPRange.class, forVariable(variable));
    }

    public QIPRange(Path<? extends IPRange> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIPRange(PathMetadata metadata) {
        super(IPRange.class, metadata);
    }

}

