package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QVlanRange is a Querydsl query type for VlanRange
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QVlanRange extends EntityPathBase<VlanRange> {

    private static final long serialVersionUID = -1368861450L;

    public static final QVlanRange vlanRange = new QVlanRange("vlanRange");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath description = createString("description");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final NumberPath<Integer> fromVlanTag = createNumber("fromVlanTag", Integer.class);

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final NumberPath<Integer> toVlanTag = createNumber("toVlanTag", Integer.class);

    public final StringPath versionId = createString("versionId");

    public QVlanRange(String variable) {
        super(VlanRange.class, forVariable(variable));
    }

    public QVlanRange(Path<? extends VlanRange> path) {
        super(path.getType(), path.getMetadata());
    }

    public QVlanRange(PathMetadata metadata) {
        super(VlanRange.class, metadata);
    }

}

