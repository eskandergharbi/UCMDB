package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInterfaceProtection is a Querydsl query type for InterfaceProtection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInterfaceProtection extends EntityPathBase<InterfaceProtection> {

    private static final long serialVersionUID = 1375268487L;

    public static final QInterfaceProtection interfaceProtection = new QInterfaceProtection("interfaceProtection");

    public final QInterfaceAssociation _super = new QInterfaceAssociation(this);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.AllowProtectPortConnection> allowProtectPortConnection = createEnum("allowProtectPortConnection", com.nettom.ace.ucmdb.domain.model.UserTypes.AllowProtectPortConnection.class);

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

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PortectionType> portectionType = createEnum("portectionType", com.nettom.ace.ucmdb.domain.model.UserTypes.PortectionType.class);

    //inherited
    public final StringPath versionId = _super.versionId;

    public QInterfaceProtection(String variable) {
        super(InterfaceProtection.class, forVariable(variable));
    }

    public QInterfaceProtection(Path<? extends InterfaceProtection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInterfaceProtection(PathMetadata metadata) {
        super(InterfaceProtection.class, metadata);
    }

}

