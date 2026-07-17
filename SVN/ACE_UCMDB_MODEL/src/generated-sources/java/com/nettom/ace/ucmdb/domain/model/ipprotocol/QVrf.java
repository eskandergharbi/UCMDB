package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVrf is a Querydsl query type for Vrf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVrf extends EntityPathBase<Vrf> {

    private static final long serialVersionUID = -1034708574L;

    public static final QVrf vrf = new QVrf("vrf");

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

    //inherited
    public final StringPath parentInterfaceId = _super.parentInterfaceId;

    public final StringPath policy = createString("policy");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    //inherited
    public final NumberPath<Long> vlanId = _super.vlanId;

    public final StringPath vpn = createString("vpn");

    public QVrf(String variable) {
        super(Vrf.class, forVariable(variable));
    }

    public QVrf(Path<? extends Vrf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVrf(PathMetadata metadata) {
        super(Vrf.class, metadata);
    }

}

