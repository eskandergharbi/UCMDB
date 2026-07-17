package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTrLinkVCStatus is a Querydsl query type for InvTrLinkVCStatus
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTrLinkVCStatus extends EntityPathBase<InvTrLinkVCStatus> {

    private static final long serialVersionUID = 742968646L;

    public static final QInvTrLinkVCStatus invTrLinkVCStatus = new QInvTrLinkVCStatus("invTrLinkVCStatus");

    public final NumberPath<Integer> conf_vc12 = createNumber("conf_vc12", Integer.class);

    public final NumberPath<Integer> conf_vc3 = createNumber("conf_vc3", Integer.class);

    public final NumberPath<Integer> conf_vc4 = createNumber("conf_vc4", Integer.class);

    public final NumberPath<Long> e1Capacity = createNumber("e1Capacity", Long.class);

    public final StringPath fromSite = createString("fromSite");

    public final StringPath fromZone = createString("fromZone");

    public final StringPath id = createString("id");

    public final NumberPath<Long> maxE1Capacity = createNumber("maxE1Capacity", Long.class);

    public final StringPath name = createString("name");

    public final StringPath node1Name = createString("node1Name");

    public final StringPath node2Name = createString("node2Name");

    public final StringPath nodeInterface1Name = createString("nodeInterface1Name");

    public final StringPath nodeInterface2Name = createString("nodeInterface2Name");

    public final StringPath objectId = createString("objectId");

    public final StringPath toSite = createString("toSite");

    public final StringPath toZone = createString("toZone");

    public final StringPath typeName = createString("typeName");

    public final NumberPath<Integer> usedVc12 = createNumber("usedVc12", Integer.class);

    public final NumberPath<Integer> usedVc3 = createNumber("usedVc3", Integer.class);

    public final NumberPath<Integer> usedVc4 = createNumber("usedVc4", Integer.class);

    public final StringPath versionId = createString("versionId");

    public QInvTrLinkVCStatus(String variable) {
        super(InvTrLinkVCStatus.class, forVariable(variable));
    }

    public QInvTrLinkVCStatus(Path<? extends InvTrLinkVCStatus> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTrLinkVCStatus(PathMetadata metadata) {
        super(InvTrLinkVCStatus.class, metadata);
    }

}

