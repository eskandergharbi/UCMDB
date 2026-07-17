package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QRncSubrack is a Querydsl query type for RncSubrack
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRncSubrack extends EntityPathBase<RncSubrack> {

    private static final long serialVersionUID = 1619784110L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QRncSubrack rncSubrack = new QRncSubrack("rncSubrack");

    public final StringPath id = createString("id");

    public final BooleanPath locked = createBoolean("locked");

    public final NumberPath<Float> maxIubTrput = createNumber("maxIubTrput", Float.class);

    public final NumberPath<Long> maxNbCells = createNumber("maxNbCells", Long.class);

    public final NumberPath<Float> maxNbErlang = createNumber("maxNbErlang", Float.class);

    public final NumberPath<Long> maxNbNodeb = createNumber("maxNbNodeb", Long.class);

    public final StringPath name = createString("name");

    public final StringPath nameWithinParent = createString("nameWithinParent");

    public final NumberPath<Long> nbOfLicense = createNumber("nbOfLicense", Long.class);

    public final StringPath objectId = createString("objectId");

    public final QRnc rnc;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.SubrackType> subrackType = createEnum("subrackType", com.nettom.ace.ucmdb.domain.model.UserTypes.SubrackType.class);

    public QRncSubrack(String variable) {
        this(RncSubrack.class, forVariable(variable), INITS);
    }

    public QRncSubrack(Path<? extends RncSubrack> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QRncSubrack(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QRncSubrack(PathMetadata metadata, PathInits inits) {
        this(RncSubrack.class, metadata, inits);
    }

    public QRncSubrack(Class<? extends RncSubrack> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.rnc = inits.isInitialized("rnc") ? new QRnc(forProperty("rnc")) : null;
    }

}

