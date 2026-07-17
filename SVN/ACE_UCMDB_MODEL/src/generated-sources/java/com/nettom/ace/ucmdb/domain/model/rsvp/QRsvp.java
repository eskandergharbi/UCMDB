package com.nettom.ace.ucmdb.domain.model.rsvp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRsvp is a Querydsl query type for Rsvp
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRsvp extends EntityPathBase<Rsvp> {

    private static final long serialVersionUID = 511051655L;

    public static final QRsvp rsvp = new QRsvp("rsvp");

    public final StringPath destination = createString("destination");

    public final NumberPath<Float> flowLoad = createNumber("flowLoad", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes> flowType = createEnum("flowType", com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes.class);

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final StringPath route = createString("route");

    public final StringPath router = createString("router");

    public final StringPath versionId = createString("versionId");

    public final StringPath vpnId = createString("vpnId");

    public QRsvp(String variable) {
        super(Rsvp.class, forVariable(variable));
    }

    public QRsvp(Path<? extends Rsvp> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRsvp(PathMetadata metadata) {
        super(Rsvp.class, metadata);
    }

}

