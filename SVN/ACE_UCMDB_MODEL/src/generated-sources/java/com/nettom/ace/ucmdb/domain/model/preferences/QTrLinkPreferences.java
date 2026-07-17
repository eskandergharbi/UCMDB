package com.nettom.ace.ucmdb.domain.model.preferences;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrLinkPreferences is a Querydsl query type for TrLinkPreferences
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrLinkPreferences extends EntityPathBase<TrLinkPreferences> {

    private static final long serialVersionUID = -664273533L;

    public static final QTrLinkPreferences trLinkPreferences = new QTrLinkPreferences("trLinkPreferences");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> nodeInterfaceType = createEnum("nodeInterfaceType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath preferredInternalLinkType = createString("preferredInternalLinkType");

    public final StringPath preferredLinkType = createString("preferredLinkType");

    public QTrLinkPreferences(String variable) {
        super(TrLinkPreferences.class, forVariable(variable));
    }

    public QTrLinkPreferences(Path<? extends TrLinkPreferences> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrLinkPreferences(PathMetadata metadata) {
        super(TrLinkPreferences.class, metadata);
    }

}

