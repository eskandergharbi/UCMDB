package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRanBsNode is a Querydsl query type for RanBsNode
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRanBsNode extends EntityPathBase<RanBsNode> {

    private static final long serialVersionUID = -1873965205L;

    public static final QRanBsNode ranBsNode = new QRanBsNode("ranBsNode");

    public final StringPath additionalInformation = createString("additionalInformation");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath site = createString("site");

    public final StringPath softwareVersion = createString("softwareVersion");

    public final StringPath technologySupported = createString("technologySupported");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public QRanBsNode(String variable) {
        super(RanBsNode.class, forVariable(variable));
    }

    public QRanBsNode(Path<? extends RanBsNode> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRanBsNode(PathMetadata metadata) {
        super(RanBsNode.class, metadata);
    }

}

