package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRingNE is a Querydsl query type for RingNE
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRingNE extends EntityPathBase<RingNE> {

    private static final long serialVersionUID = 100925966L;

    public static final QRingNE ringNE = new QRingNE("ringNE");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isReference = createBoolean("isReference");

    public final StringPath neId = createString("neId");

    public final EnumPath<RingNE.RingNeRole> neRole = createEnum("neRole", RingNE.RingNeRole.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = createEnum("neType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath ringId = createString("ringId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public QRingNE(String variable) {
        super(RingNE.class, forVariable(variable));
    }

    public QRingNE(Path<? extends RingNE> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRingNE(PathMetadata metadata) {
        super(RingNE.class, metadata);
    }

}

