package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QSpliceModuleType is a Querydsl query type for SpliceModuleType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSpliceModuleType extends EntityPathBase<SpliceModuleType> {

    private static final long serialVersionUID = -1222997744L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QSpliceModuleType spliceModuleType = new QSpliceModuleType("spliceModuleType");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleCableType> cableType = createEnum("cableType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleCableType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.ClosureType> closureType = createEnum("closureType", com.nettom.ace.ucmdb.domain.model.UserTypes.ClosureType.class);

    public final NumberPath<Float> fusionSpliceLossMultiMode = createNumber("fusionSpliceLossMultiMode", Float.class);

    public final NumberPath<Float> fusionSpliceLossSingleMode = createNumber("fusionSpliceLossSingleMode", Float.class);

    public final StringPath id = createString("id");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QManufacturer manufacturer;

    public final StringPath name = createString("name");

    public final NumberPath<Float> patchPanelLoss = createNumber("patchPanelLoss", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.SpliceType> spliceType = createEnum("spliceType", com.nettom.ace.ucmdb.domain.model.UserTypes.SpliceType.class);

    public QSpliceModuleType(String variable) {
        this(SpliceModuleType.class, forVariable(variable), INITS);
    }

    public QSpliceModuleType(Path<? extends SpliceModuleType> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QSpliceModuleType(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QSpliceModuleType(PathMetadata metadata, PathInits inits) {
        this(SpliceModuleType.class, metadata, inits);
    }

    public QSpliceModuleType(Class<? extends SpliceModuleType> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.manufacturer = inits.isInitialized("manufacturer") ? new com.nettom.ace.ucmdb.domain.model.catalog.QManufacturer(forProperty("manufacturer")) : null;
    }

}

