package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRadioAntennaBand is a Querydsl query type for RadioAntennaBand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRadioAntennaBand extends EntityPathBase<RadioAntennaBand> {

    private static final long serialVersionUID = -1019203132L;

    public static final QRadioAntennaBand radioAntennaBand = new QRadioAntennaBand("radioAntennaBand");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Float> electricalDownTilt = createNumber("electricalDownTilt", Float.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath radioAntenna = createString("radioAntenna");

    public final StringPath radioBand = createString("radioBand");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QRadioAntennaBand(String variable) {
        super(RadioAntennaBand.class, forVariable(variable));
    }

    public QRadioAntennaBand(Path<? extends RadioAntennaBand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRadioAntennaBand(PathMetadata metadata) {
        super(RadioAntennaBand.class, metadata);
    }

}

