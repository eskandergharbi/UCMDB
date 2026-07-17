package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInterfaceAssociation is a Querydsl query type for InterfaceAssociation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInterfaceAssociation extends EntityPathBase<InterfaceAssociation> {

    private static final long serialVersionUID = 287145619L;

    public static final QInterfaceAssociation interfaceAssociation = new QInterfaceAssociation("interfaceAssociation");

    public final BooleanPath allowTr = createBoolean("allowTr");

    public final StringPath associatedInterfaceKey = createString("associatedInterfaceKey");

    public final StringPath id = createString("id");

    public final StringPath mainInterfaceKey = createString("mainInterfaceKey");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath versionId = createString("versionId");

    public QInterfaceAssociation(String variable) {
        super(InterfaceAssociation.class, forVariable(variable));
    }

    public QInterfaceAssociation(Path<? extends InterfaceAssociation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInterfaceAssociation(PathMetadata metadata) {
        super(InterfaceAssociation.class, metadata);
    }

}

