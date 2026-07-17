package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInterfaceXpic is a Querydsl query type for InterfaceXpic
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInterfaceXpic extends EntityPathBase<InterfaceXpic> {

    private static final long serialVersionUID = -1648759744L;

    public static final QInterfaceXpic interfaceXpic = new QInterfaceXpic("interfaceXpic");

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

    public QInterfaceXpic(String variable) {
        super(InterfaceXpic.class, forVariable(variable));
    }

    public QInterfaceXpic(Path<? extends InterfaceXpic> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInterfaceXpic(PathMetadata metadata) {
        super(InterfaceXpic.class, metadata);
    }

}

