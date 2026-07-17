package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTrau is a Querydsl query type for InvTrau
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTrau extends EntityPathBase<InvTrau> {

    private static final long serialVersionUID = -1468562783L;

    public static final QInvTrau invTrau = new QInvTrau("invTrau");

    public final NumberPath<Float> amarginThreShold = createNumber("amarginThreShold", Float.class);

    public final NumberPath<Float> aterCsMarginThreShold = createNumber("aterCsMarginThreShold", Float.class);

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

    public final StringPath reqNb16Kbps = createString("reqNb16Kbps");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath typeId = createString("typeId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvTrau(String variable) {
        super(InvTrau.class, forVariable(variable));
    }

    public QInvTrau(Path<? extends InvTrau> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTrau(PathMetadata metadata) {
        super(InvTrau.class, metadata);
    }

}

