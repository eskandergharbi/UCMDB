package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvFiberDistributionFrame is a Querydsl query type for InvFiberDistributionFrame
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvFiberDistributionFrame extends EntityPathBase<InvFiberDistributionFrame> {

    private static final long serialVersionUID = -451924116L;

    public static final QInvFiberDistributionFrame invFiberDistributionFrame = new QInvFiberDistributionFrame("invFiberDistributionFrame");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath code = createString("code");

    public final StringPath code2 = createString("code2");

    public final StringPath exchangeCode = createString("exchangeCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final NumberPath<Long> maxPortCount = createNumber("maxPortCount", Long.class);

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath newOdf = createString("newOdf");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath parentName = createString("parentName");

    public final StringPath parentNodeObjectId = createString("parentNodeObjectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType> parentType = createEnum("parentType", com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath rxStrand = createString("rxStrand");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath txStrand = createString("txStrand");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public final StringPath workArea = createString("workArea");

    public final StringPath workBy = createString("workBy");

    public final DateTimePath<java.time.LocalDateTime> workDate = createDateTime("workDate", java.time.LocalDateTime.class);

    public final StringPath zoneId = createString("zoneId");

    public QInvFiberDistributionFrame(String variable) {
        super(InvFiberDistributionFrame.class, forVariable(variable));
    }

    public QInvFiberDistributionFrame(Path<? extends InvFiberDistributionFrame> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvFiberDistributionFrame(PathMetadata metadata) {
        super(InvFiberDistributionFrame.class, metadata);
    }

}

