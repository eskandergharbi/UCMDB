package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvServiceBandwidth is a Querydsl query type for InvServiceBandwidth
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvServiceBandwidth extends EntityPathBase<InvServiceBandwidth> {

    private static final long serialVersionUID = -2079379663L;

    public static final QInvServiceBandwidth invServiceBandwidth = new QInvServiceBandwidth("invServiceBandwidth");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath bwName = createString("bwName");

    public final NumberPath<Double> capacity = createNumber("capacity", Double.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.catalog.preferences.BandwitdthTechnology> techno = createEnum("techno", com.nettom.ace.ucmdb.domain.model.catalog.preferences.BandwitdthTechnology.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit> unit = createEnum("unit", com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit.class);

    public QInvServiceBandwidth(String variable) {
        super(InvServiceBandwidth.class, forVariable(variable));
    }

    public QInvServiceBandwidth(Path<? extends InvServiceBandwidth> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvServiceBandwidth(PathMetadata metadata) {
        super(InvServiceBandwidth.class, metadata);
    }

}

