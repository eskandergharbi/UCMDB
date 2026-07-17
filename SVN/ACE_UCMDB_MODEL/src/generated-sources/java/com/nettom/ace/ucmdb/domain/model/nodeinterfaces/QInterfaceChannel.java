package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInterfaceChannel is a Querydsl query type for InterfaceChannel
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInterfaceChannel extends EntityPathBase<InterfaceChannel> {

    private static final long serialVersionUID = 1645738005L;

    public static final QInterfaceChannel interfaceChannel = new QInterfaceChannel("interfaceChannel");

    public final QInterfaceAssociation _super = new QInterfaceAssociation(this);

    //inherited
    public final BooleanPath allowTr = _super.allowTr;

    //inherited
    public final StringPath associatedInterfaceKey = _super.associatedInterfaceKey;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath mainInterfaceKey = _super.mainInterfaceKey;

    //inherited
    public final StringPath nodeId = _super.nodeId;

    //inherited
    public final StringPath nodeType = _super.nodeType;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QInterfaceChannel(String variable) {
        super(InterfaceChannel.class, forVariable(variable));
    }

    public QInterfaceChannel(Path<? extends InterfaceChannel> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInterfaceChannel(PathMetadata metadata) {
        super(InterfaceChannel.class, metadata);
    }

}

