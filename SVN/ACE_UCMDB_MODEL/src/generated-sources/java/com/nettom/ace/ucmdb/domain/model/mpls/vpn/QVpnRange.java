package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVpnRange is a Querydsl query type for VpnRange
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVpnRange extends EntityPathBase<VpnRange> {

    private static final long serialVersionUID = -2017970720L;

    public static final QVpnRange vpnRange = new QVpnRange("vpnRange");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath assignedBy = createString("assignedBy");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Long> fromRd = createNumber("fromRd", Long.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath owner = createString("owner");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Long> toRd = createNumber("toRd", Long.class);

    public final StringPath versionId = createString("versionId");

    public final EnumPath<Vpn.VrfStatus> vrfStatus = createEnum("vrfStatus", Vpn.VrfStatus.class);

    public final StringPath zone = createString("zone");

    public QVpnRange(String variable) {
        super(VpnRange.class, forVariable(variable));
    }

    public QVpnRange(Path<? extends VpnRange> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVpnRange(PathMetadata metadata) {
        super(VpnRange.class, metadata);
    }

}

