package com.nettom.ace.ucmdb.domain.model.view;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAssetTrackingVw is a Querydsl query type for AssetTrackingVw
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAssetTrackingVw extends EntityPathBase<AssetTrackingVw> {

    private static final long serialVersionUID = 523590278L;

    public static final QAssetTrackingVw assetTrackingVw = new QAssetTrackingVw("assetTrackingVw");

    public final StringPath actionType = createString("actionType");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath elementId = createString("elementId");

    public final StringPath elementName = createString("elementName");

    public final StringPath elementType = createString("elementType");

    public final StringPath id = createString("id");

    public final StringPath rfid = createString("rfid");

    public final StringPath serialNumber = createString("serialNumber");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath tag = createString("tag");

    public final StringPath username = createString("username");

    public final StringPath versionId = createString("versionId");

    public QAssetTrackingVw(String variable) {
        super(AssetTrackingVw.class, forVariable(variable));
    }

    public QAssetTrackingVw(Path<? extends AssetTrackingVw> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAssetTrackingVw(PathMetadata metadata) {
        super(AssetTrackingVw.class, metadata);
    }

}

