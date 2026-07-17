package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QGisConversionSettings is a Querydsl query type for GisConversionSettings
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QGisConversionSettings extends EntityPathBase<GisConversionSettings> {

    private static final long serialVersionUID = -593863753L;

    public static final QGisConversionSettings gisConversionSettings = new QGisConversionSettings("gisConversionSettings");

    public final ArrayPath<byte[], Byte> conversionSettingsData = createArray("conversionSettingsData", byte[].class);

    public final SimplePath<GisConversionSettingsPK> id = createSimple("id", GisConversionSettingsPK.class);

    public QGisConversionSettings(String variable) {
        super(GisConversionSettings.class, forVariable(variable));
    }

    public QGisConversionSettings(Path<? extends GisConversionSettings> path) {
        super(path.getType(), path.getMetadata());
    }

    public QGisConversionSettings(PathMetadata metadata) {
        super(GisConversionSettings.class, metadata);
    }

}

