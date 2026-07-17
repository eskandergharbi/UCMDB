package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvOpticalSplitter is a Querydsl query type for InvOpticalSplitter
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvOpticalSplitter extends EntityPathBase<InvOpticalSplitter> {

    private static final long serialVersionUID = 1483087888L;

    public static final QInvOpticalSplitter invOpticalSplitter = new QInvOpticalSplitter("invOpticalSplitter");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath code = createString("code");

    public final StringPath code2 = createString("code2");

    public final StringPath excCode = createString("excCode");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath newOpticalSplitter = createString("newOpticalSplitter");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentId = createString("parentId");

    public final StringPath parentName = createString("parentName");

    public final StringPath parentType = createString("parentType");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public final StringPath zoneId = createString("zoneId");

    public QInvOpticalSplitter(String variable) {
        super(InvOpticalSplitter.class, forVariable(variable));
    }

    public QInvOpticalSplitter(Path<? extends InvOpticalSplitter> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvOpticalSplitter(PathMetadata metadata) {
        super(InvOpticalSplitter.class, metadata);
    }

}

