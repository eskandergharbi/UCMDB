package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvInterfaceAssociation is a Querydsl query type for InvInterfaceAssociation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvInterfaceAssociation extends EntityPathBase<InvInterfaceAssociation> {

    private static final long serialVersionUID = -1708875064L;

    public static final QInvInterfaceAssociation invInterfaceAssociation = new QInvInterfaceAssociation("invInterfaceAssociation");

    public final BooleanPath allowTr = createBoolean("allowTr");

    public final StringPath associatedInterfaceKey = createString("associatedInterfaceKey");

    public final StringPath dtype = createString("dtype");

    public final StringPath id = createString("id");

    public final StringPath mainInterfaceKey = createString("mainInterfaceKey");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath versionId = createString("versionId");

    public QInvInterfaceAssociation(String variable) {
        super(InvInterfaceAssociation.class, forVariable(variable));
    }

    public QInvInterfaceAssociation(Path<? extends InvInterfaceAssociation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvInterfaceAssociation(PathMetadata metadata) {
        super(InvInterfaceAssociation.class, metadata);
    }

}

