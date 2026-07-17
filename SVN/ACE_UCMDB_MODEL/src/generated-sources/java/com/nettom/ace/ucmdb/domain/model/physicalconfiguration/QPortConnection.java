package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPortConnection is a Querydsl query type for PortConnection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPortConnection extends EntityPathBase<PortConnection> {

    private static final long serialVersionUID = 1781417397L;

    public static final QPortConnection portConnection = new QPortConnection("portConnection");

    public final StringPath farNeId = createString("farNeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> farNeType = createEnum("farNeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath farPortKey = createString("farPortKey");

    public final StringPath id = createString("id");

    public final EnumPath<PortConnection.PortConnectionType> portConnectionType = createEnum("portConnectionType", PortConnection.PortConnectionType.class);

    public final StringPath srcNeId = createString("srcNeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> srcNeType = createEnum("srcNeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath srcPortKey = createString("srcPortKey");

    public QPortConnection(String variable) {
        super(PortConnection.class, forVariable(variable));
    }

    public QPortConnection(Path<? extends PortConnection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPortConnection(PathMetadata metadata) {
        super(PortConnection.class, metadata);
    }

}

