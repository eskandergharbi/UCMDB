package com.nettom.ace.ucmdb.domain.model.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvUsedVlan is a Querydsl query type for InvUsedVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvUsedVlan extends EntityPathBase<InvUsedVlan> {

    private static final long serialVersionUID = -913727377L;

    public static final QInvUsedVlan invUsedVlan = new QInvUsedVlan("invUsedVlan");

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath usedStatus = createString("usedStatus");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanId = createString("vlanId");

    public QInvUsedVlan(String variable) {
        super(InvUsedVlan.class, forVariable(variable));
    }

    public QInvUsedVlan(Path<? extends InvUsedVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvUsedVlan(PathMetadata metadata) {
        super(InvUsedVlan.class, metadata);
    }

}

