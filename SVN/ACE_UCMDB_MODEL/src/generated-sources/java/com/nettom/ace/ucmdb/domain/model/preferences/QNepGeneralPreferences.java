package com.nettom.ace.ucmdb.domain.model.preferences;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNepGeneralPreferences is a Querydsl query type for NepGeneralPreferences
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNepGeneralPreferences extends EntityPathBase<NepGeneralPreferences> {

    private static final long serialVersionUID = -1365803476L;

    public static final QNepGeneralPreferences nepGeneralPreferences = new QNepGeneralPreferences("nepGeneralPreferences");

    public final StringPath attribute = createString("attribute");

    public final EnumPath<NepGeneralPreferences.PreferencesType> preferencesType = createEnum("preferencesType", NepGeneralPreferences.PreferencesType.class);

    public final StringPath preferencesValue = createString("preferencesValue");

    public QNepGeneralPreferences(String variable) {
        super(NepGeneralPreferences.class, forVariable(variable));
    }

    public QNepGeneralPreferences(Path<? extends NepGeneralPreferences> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNepGeneralPreferences(PathMetadata metadata) {
        super(NepGeneralPreferences.class, metadata);
    }

}

