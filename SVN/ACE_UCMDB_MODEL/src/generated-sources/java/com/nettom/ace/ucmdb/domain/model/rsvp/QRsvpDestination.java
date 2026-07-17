package com.nettom.ace.ucmdb.domain.model.rsvp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRsvpDestination is a Querydsl query type for RsvpDestination
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRsvpDestination extends EntityPathBase<RsvpDestination> {

    private static final long serialVersionUID = 1412282887L;

    public static final QRsvpDestination rsvpDestination = new QRsvpDestination("rsvpDestination");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode> parentNode = createEnum("parentNode", com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode.class);

    public final StringPath router = createString("router");

    public final StringPath versionId = createString("versionId");

    public QRsvpDestination(String variable) {
        super(RsvpDestination.class, forVariable(variable));
    }

    public QRsvpDestination(Path<? extends RsvpDestination> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRsvpDestination(PathMetadata metadata) {
        super(RsvpDestination.class, metadata);
    }

}

