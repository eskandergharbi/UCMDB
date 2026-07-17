package com.nettom.ace.ucmdb.domain.model.vlan;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQinQServiceOuterVlan is a Querydsl query type for QinQServiceOuterVlan
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQinQServiceOuterVlan extends EntityPathBase<QinQServiceOuterVlan> {

    private static final long serialVersionUID = -273006520L;

    public static final QQinQServiceOuterVlan qinQServiceOuterVlan = new QQinQServiceOuterVlan("qinQServiceOuterVlan");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> outerVlan = createNumber("outerVlan", Integer.class);

    public final EnumPath<OuterVlanType> serviceType = createEnum("serviceType", OuterVlanType.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QQinQServiceOuterVlan(String variable) {
        super(QinQServiceOuterVlan.class, forVariable(variable));
    }

    public QQinQServiceOuterVlan(Path<? extends QinQServiceOuterVlan> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQinQServiceOuterVlan(PathMetadata metadata) {
        super(QinQServiceOuterVlan.class, metadata);
    }

}

