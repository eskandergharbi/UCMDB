package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvVlan is a Querydsl query type for InvVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvVlan extends EntityPathBase<InvVlan> {

    private static final long serialVersionUID = -2022180743L;

    public static final QInvVlan invVlan = new QInvVlan("invVlan");

    public final StringPath cvLan = createString("cvLan");

    public final StringPath description = createString("description");

    public final StringPath encapsulationType = createString("encapsulationType");

    public final StringPath id = createString("id");

    public final StringPath ipAddress = createString("ipAddress");

    public final StringPath mask = createString("mask");

    public final StringPath name = createString("name");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final NumberPath<Integer> subinterfaceIndex = createNumber("subinterfaceIndex", Integer.class);

    public final StringPath sVlan = createString("sVlan");

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanLevel = createString("vlanLevel");

    public QInvVlan(String variable) {
        super(InvVlan.class, forVariable(variable));
    }

    public QInvVlan(Path<? extends InvVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvVlan(PathMetadata metadata) {
        super(InvVlan.class, metadata);
    }

}

