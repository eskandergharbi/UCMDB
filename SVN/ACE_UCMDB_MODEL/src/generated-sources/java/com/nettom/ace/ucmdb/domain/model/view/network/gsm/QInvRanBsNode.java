package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvRanBsNode is a Querydsl query type for InvRanBsNode
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvRanBsNode extends EntityPathBase<InvRanBsNode> {

    private static final long serialVersionUID = 132415408L;

    public static final QInvRanBsNode invRanBsNode = new QInvRanBsNode("invRanBsNode");

    public final StringPath additionalInformation = createString("additionalInformation");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final StringPath technologySupported = createString("technologySupported");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvRanBsNode(String variable) {
        super(InvRanBsNode.class, forVariable(variable));
    }

    public QInvRanBsNode(Path<? extends InvRanBsNode> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvRanBsNode(PathMetadata metadata) {
        super(InvRanBsNode.class, metadata);
    }

}

