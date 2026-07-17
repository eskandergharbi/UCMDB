package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNodeShelf is a Querydsl query type for InvNodeShelf
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNodeShelf extends EntityPathBase<InvNodeShelf> {

    private static final long serialVersionUID = 594583560L;

    public static final QInvNodeShelf invNodeShelf = new QInvNodeShelf("invNodeShelf");

    public final StringPath assetType = createString("assetType");

    public final NumberPath<Integer> cabinetIndex = createNumber("cabinetIndex", Integer.class);

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final NumberPath<Long> issueNumber = createNumber("issueNumber", Long.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath manufacturerDate = createString("manufacturerDate");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath serialNumber = createString("serialNumber");

    public final NumberPath<Integer> shelfIndex = createNumber("shelfIndex", Integer.class);

    public final StringPath shelfTypeCode = createString("shelfTypeCode");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final NumberPath<Integer> startRu = createNumber("startRu", Integer.class);

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath versionId = createString("versionId");

    public QInvNodeShelf(String variable) {
        super(InvNodeShelf.class, forVariable(variable));
    }

    public QInvNodeShelf(Path<? extends InvNodeShelf> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNodeShelf(PathMetadata metadata) {
        super(InvNodeShelf.class, metadata);
    }

}

