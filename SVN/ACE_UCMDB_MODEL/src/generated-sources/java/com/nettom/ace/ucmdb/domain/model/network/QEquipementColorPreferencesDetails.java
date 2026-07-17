package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QEquipementColorPreferencesDetails is a Querydsl query type for EquipementColorPreferencesDetails
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEquipementColorPreferencesDetails extends EntityPathBase<EquipementColorPreferencesDetails> {

    private static final long serialVersionUID = 1044685779L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QEquipementColorPreferencesDetails equipementColorPreferencesDetails = new QEquipementColorPreferencesDetails("equipementColorPreferencesDetails");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus> adminStatus = createEnum("adminStatus", com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus.class);

    public final StringPath color = createString("color");

    public final QEquipementColorPreferences equipementColorPreferences;

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState> interfaceState = createEnum("interfaceState", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState.class);

    public final BooleanPath isConfigured = createBoolean("isConfigured");

    public final BooleanPath isLinked = createBoolean("isLinked");

    public final com.nettom.ace.ucmdb.domain.model.QNetStatus nepStatus;

    public QEquipementColorPreferencesDetails(String variable) {
        this(EquipementColorPreferencesDetails.class, forVariable(variable), INITS);
    }

    public QEquipementColorPreferencesDetails(Path<? extends EquipementColorPreferencesDetails> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QEquipementColorPreferencesDetails(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QEquipementColorPreferencesDetails(PathMetadata metadata, PathInits inits) {
        this(EquipementColorPreferencesDetails.class, metadata, inits);
    }

    public QEquipementColorPreferencesDetails(Class<? extends EquipementColorPreferencesDetails> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.equipementColorPreferences = inits.isInitialized("equipementColorPreferences") ? new QEquipementColorPreferences(forProperty("equipementColorPreferences"), inits.get("equipementColorPreferences")) : null;
        this.nepStatus = inits.isInitialized("nepStatus") ? new com.nettom.ace.ucmdb.domain.model.QNetStatus(forProperty("nepStatus")) : null;
    }

}

