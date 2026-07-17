package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QEquipementColorPreferences is a Querydsl query type for EquipementColorPreferences
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEquipementColorPreferences extends EntityPathBase<EquipementColorPreferences> {

    private static final long serialVersionUID = 1940847471L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QEquipementColorPreferences equipementColorPreferences = new QEquipementColorPreferences("equipementColorPreferences");

    public final StringPath defaultColor = createString("defaultColor");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel equipmentModel;

    public final StringPath id = createString("id");

    public final ArrayPath<byte[], Byte> image = createArray("image", byte[].class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath nepStatus = createString("nepStatus");

    public final StringPath nodeType = createString("nodeType");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType> templateType = createEnum("templateType", com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType.class);

    public final BooleanPath useAdminState = createBoolean("useAdminState");

    public final BooleanPath useConfigured = createBoolean("useConfigured");

    public final BooleanPath useInterfaceState = createBoolean("useInterfaceState");

    public final BooleanPath useLinked = createBoolean("useLinked");

    public QEquipementColorPreferences(String variable) {
        this(EquipementColorPreferences.class, forVariable(variable), INITS);
    }

    public QEquipementColorPreferences(Path<? extends EquipementColorPreferences> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QEquipementColorPreferences(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QEquipementColorPreferences(PathMetadata metadata, PathInits inits) {
        this(EquipementColorPreferences.class, metadata, inits);
    }

    public QEquipementColorPreferences(Class<? extends EquipementColorPreferences> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.equipmentModel = inits.isInitialized("equipmentModel") ? new com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel(forProperty("equipmentModel")) : null;
    }

}

