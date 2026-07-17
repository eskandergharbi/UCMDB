package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvNetworkElement is a Querydsl query type for InvNetworkElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvNetworkElement extends EntityPathBase<InvNetworkElement> {

    private static final long serialVersionUID = 939195805L;

    public static final QInvNetworkElement invNetworkElement = new QInvNetworkElement("invNetworkElement");

    public final StringPath defaultBoardType = createString("defaultBoardType");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final NumberPath<Double> longitude = createNumber("longitude", Double.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath model = createString("model");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath nodeName = createString("nodeName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath parentnode = createString("parentnode");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneName = createString("zoneName");

    public QInvNetworkElement(String variable) {
        super(InvNetworkElement.class, forVariable(variable));
    }

    public QInvNetworkElement(Path<? extends InvNetworkElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvNetworkElement(PathMetadata metadata) {
        super(InvNetworkElement.class, metadata);
    }

}

