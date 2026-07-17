package com.nettom.ace.ucmdb.domain.model.common.configuredring;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QConfiguredRingNeRelation is a Querydsl query type for ConfiguredRingNeRelation
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QConfiguredRingNeRelation extends EntityPathBase<ConfiguredRingNeRelation> {

    private static final long serialVersionUID = 1393340133L;

    public static final QConfiguredRingNeRelation configuredRingNeRelation = new QConfiguredRingNeRelation("configuredRingNeRelation");

    public final com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation _super = new com.nettom.ace.ucmdb.domain.model.common.customer.QNeRelation(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath configuredRing = createString("configuredRing");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> neType = _super.neType;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QConfiguredRingNeRelation(String variable) {
        super(ConfiguredRingNeRelation.class, forVariable(variable));
    }

    public QConfiguredRingNeRelation(Path<? extends ConfiguredRingNeRelation> path) {
        super(path.getType(), path.getMetadata());
    }

    public QConfiguredRingNeRelation(PathMetadata metadata) {
        super(ConfiguredRingNeRelation.class, metadata);
    }

}

