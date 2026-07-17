package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QCopperCableType is a Querydsl query type for CopperCableType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCopperCableType extends EntityPathBase<CopperCableType> {

    private static final long serialVersionUID = 1517871955L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QCopperCableType copperCableType = new QCopperCableType("copperCableType");

    public final NumberPath<Float> cableLength = createNumber("cableLength", Float.class);

    public final NumberPath<Float> cableWeight = createNumber("cableWeight", Float.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.Cabling> cablingElement = createEnum("cablingElement", com.nettom.ace.ucmdb.domain.model.UserTypes.Cabling.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.Conductors> conductor = createEnum("conductor", com.nettom.ace.ucmdb.domain.model.UserTypes.Conductors.class);

    public final NumberPath<Float> conductorDiameter = createNumber("conductorDiameter", Float.class);

    public final StringPath elementDescription = createString("elementDescription");

    public final StringPath id = createString("id");

    public final NumberPath<Float> impedance = createNumber("impedance", Float.class);

    public final StringPath internalPartNumber = createString("internalPartNumber");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QManufacturer manufacturer;

    public final NumberPath<Float> maxTemperature = createNumber("maxTemperature", Float.class);

    public final NumberPath<Float> minTemperature = createNumber("minTemperature", Float.class);

    public final StringPath name = createString("name");

    public final NumberPath<Float> outerDiameter = createNumber("outerDiameter", Float.class);

    public final NumberPath<Integer> pairsNumber = createNumber("pairsNumber", Integer.class);

    public final NumberPath<Integer> pairsNumberPerUnit = createNumber("pairsNumberPerUnit", Integer.class);

    public final StringPath partNumber = createString("partNumber");

    public final NumberPath<Integer> subUnitNumber = createNumber("subUnitNumber", Integer.class);

    public QCopperCableType(String variable) {
        this(CopperCableType.class, forVariable(variable), INITS);
    }

    public QCopperCableType(Path<? extends CopperCableType> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QCopperCableType(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QCopperCableType(PathMetadata metadata, PathInits inits) {
        this(CopperCableType.class, metadata, inits);
    }

    public QCopperCableType(Class<? extends CopperCableType> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.manufacturer = inits.isInitialized("manufacturer") ? new com.nettom.ace.ucmdb.domain.model.catalog.QManufacturer(forProperty("manufacturer")) : null;
    }

}

