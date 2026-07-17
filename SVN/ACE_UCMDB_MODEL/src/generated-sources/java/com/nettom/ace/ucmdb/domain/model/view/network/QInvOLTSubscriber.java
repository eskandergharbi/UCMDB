package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOLTSubscriber is a Querydsl query type for InvOLTSubscriber
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOLTSubscriber extends EntityPathBase<InvOLTSubscriber> {

    private static final long serialVersionUID = 118298480L;

    public static final QInvOLTSubscriber invOLTSubscriber = new QInvOLTSubscriber("invOLTSubscriber");

    public final StringPath id = createString("id");

    public final StringPath interfaceType = createString("interfaceType");

    public final StringPath multitechnologyAccessTypeId = createString("multitechnologyAccessTypeId");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath realPortName = createString("realPortName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath versionId = createString("versionId");

    public QInvOLTSubscriber(String variable) {
        super(InvOLTSubscriber.class, forVariable(variable));
    }

    public QInvOLTSubscriber(Path<? extends InvOLTSubscriber> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOLTSubscriber(PathMetadata metadata) {
        super(InvOLTSubscriber.class, metadata);
    }

}

