package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVlan is a Querydsl query type for Vlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVlan extends EntityPathBase<Vlan> {

    private static final long serialVersionUID = 1041543303L;

    public static final QVlan vlan = new QVlan("vlan");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath circuitType = createString("circuitType");

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath versionId = createString("versionId");

    public final StringPath vlanRange = createString("vlanRange");

    public final NumberPath<Integer> vlanTag = createNumber("vlanTag", Integer.class);

    public QVlan(String variable) {
        super(Vlan.class, forVariable(variable));
    }

    public QVlan(Path<? extends Vlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVlan(PathMetadata metadata) {
        super(Vlan.class, metadata);
    }

}

