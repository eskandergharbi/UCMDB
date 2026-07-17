package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNodeCabinet is a Querydsl query type for InvNodeCabinet
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNodeCabinet extends EntityPathBase<InvNodeCabinet> {

    private static final long serialVersionUID = -1354259274L;

    public static final QInvNodeCabinet invNodeCabinet = new QInvNodeCabinet("invNodeCabinet");

    public final StringPath assetType = createString("assetType");

    public final StringPath cabinetTypeCode = createString("cabinetTypeCode");

    public final StringPath cabinetTypeId = createString("cabinetTypeId");

    public final StringPath description = createString("description");

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    public final StringPath id = createString("id");

    public final NumberPath<Long> issueNumber = createNumber("issueNumber", Long.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath manufacturerDate = createString("manufacturerDate");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final NumberPath<Integer> numberRu = createNumber("numberRu", Integer.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QInvNodeCabinet(String variable) {
        super(InvNodeCabinet.class, forVariable(variable));
    }

    public QInvNodeCabinet(Path<? extends InvNodeCabinet> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNodeCabinet(PathMetadata metadata) {
        super(InvNodeCabinet.class, metadata);
    }

}

