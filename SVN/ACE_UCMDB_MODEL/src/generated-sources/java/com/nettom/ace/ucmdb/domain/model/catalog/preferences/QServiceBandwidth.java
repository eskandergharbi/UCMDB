package com.nettom.ace.ucmdb.domain.model.catalog.preferences;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QServiceBandwidth is a Querydsl query type for ServiceBandwidth
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QServiceBandwidth extends EntityPathBase<ServiceBandwidth> {

    private static final long serialVersionUID = -1449741682L;

    public static final QServiceBandwidth serviceBandwidth = new QServiceBandwidth("serviceBandwidth");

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

    public final EnumPath<BandwitdthTechnology> techno = createEnum("techno", BandwitdthTechnology.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit> unit = createEnum("unit", com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit.class);

    public QServiceBandwidth(String variable) {
        super(ServiceBandwidth.class, forVariable(variable));
    }

    public QServiceBandwidth(Path<? extends ServiceBandwidth> path) {
        super(path.getType(), path.getMetadata());
    }

    public QServiceBandwidth(PathMetadata metadata) {
        super(ServiceBandwidth.class, metadata);
    }

}

