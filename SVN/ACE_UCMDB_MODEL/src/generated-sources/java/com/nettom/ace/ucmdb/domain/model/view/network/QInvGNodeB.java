package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvGNodeB is a Querydsl query type for InvGNodeB
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvGNodeB extends EntityPathBase<InvGNodeB> {

    private static final long serialVersionUID = 1350384136L;

    public static final QInvGNodeB invGNodeB = new QInvGNodeB("invGNodeB");

    public final StringPath dtype = createString("dtype");

    public final StringPath id = createString("id");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatus = createString("netStatus");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath operatorId = createString("operatorId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvGNodeB(String variable) {
        super(InvGNodeB.class, forVariable(variable));
    }

    public QInvGNodeB(Path<? extends InvGNodeB> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvGNodeB(PathMetadata metadata) {
        super(InvGNodeB.class, metadata);
    }

}

