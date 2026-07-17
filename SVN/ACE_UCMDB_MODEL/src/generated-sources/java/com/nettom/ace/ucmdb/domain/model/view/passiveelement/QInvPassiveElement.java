package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPassiveElement is a Querydsl query type for InvPassiveElement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPassiveElement extends EntityPathBase<InvPassiveElement> {

    private static final long serialVersionUID = 442794063L;

    public static final QInvPassiveElement invPassiveElement = new QInvPassiveElement("invPassiveElement");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath categoryId = createString("categoryId");

    public final StringPath categoryName = createString("categoryName");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath dtype = createString("dtype");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath manufacturerId = createString("manufacturerId");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath parentName = createString("parentName");

    public final StringPath passiveElementStatus = createString("passiveElementStatus");

    public final StringPath passiveElementStatusName = createString("passiveElementStatusName");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final StringPath vertexParent = createString("vertexParent");

    public QInvPassiveElement(String variable) {
        super(InvPassiveElement.class, forVariable(variable));
    }

    public QInvPassiveElement(Path<? extends InvPassiveElement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPassiveElement(PathMetadata metadata) {
        super(InvPassiveElement.class, metadata);
    }

}

