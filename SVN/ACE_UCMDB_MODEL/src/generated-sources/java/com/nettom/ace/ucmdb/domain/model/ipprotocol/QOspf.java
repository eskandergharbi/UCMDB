package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOspf is a Querydsl query type for Ospf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOspf extends EntityPathBase<Ospf> {

    private static final long serialVersionUID = -2011401886L;

    public static final QOspf ospf = new QOspf("ospf");

    public final QIpInterfaceProtocol _super = new QIpInterfaceProtocol(this);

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
    public final StringPath nepInterfaceId = _super.nepInterfaceId;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> ospfCost = createNumber("ospfCost", Integer.class);

    public final BooleanPath ospfIdpSync = createBoolean("ospfIdpSync");

    public final StringPath ospfKeychainName = createString("ospfKeychainName");

    public final NumberPath<Integer> ospfkeyId = createNumber("ospfkeyId", Integer.class);

    public final EnumPath<Ospf.OspfMode> ospfMode = createEnum("ospfMode", Ospf.OspfMode.class);

    public final StringPath ospfTextType = createString("ospfTextType");

    public final NumberPath<Integer> ospfTimerDead = createNumber("ospfTimerDead", Integer.class);

    public final NumberPath<Integer> ospfTimerHello = createNumber("ospfTimerHello", Integer.class);

    public final NumberPath<Integer> ospfTimerLdpSync = createNumber("ospfTimerLdpSync", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType> ospfType = createEnum("ospfType", com.nettom.ace.ucmdb.domain.model.UserTypes.OspfType.class);

    //inherited
    public final StringPath parentInterfaceId = _super.parentInterfaceId;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Long> vlanId = _super.vlanId;

    public QOspf(String variable) {
        super(Ospf.class, forVariable(variable));
    }

    public QOspf(Path<? extends Ospf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOspf(PathMetadata metadata) {
        super(Ospf.class, metadata);
    }

}

