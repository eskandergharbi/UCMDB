package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHuaweiBehavior is a Querydsl query type for HuaweiBehavior
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHuaweiBehavior extends EntityPathBase<HuaweiBehavior> {

    private static final long serialVersionUID = 1749562047L;

    public static final QHuaweiBehavior huaweiBehavior = new QHuaweiBehavior("huaweiBehavior");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    //inherited
    public final StringPath description = _super.description;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final DateTimePath<java.util.Date> insertDate = _super.insertDate;

    //inherited
    public final StringPath insertedBy = _super.insertedBy;

    //inherited
    public final StringPath interfaceId = _super.interfaceId;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath nepType = _super.nepType;

    //inherited
    public final DateTimePath<java.util.Date> updateDate = _super.updateDate;

    //inherited
    public final StringPath updatedBy = _super.updatedBy;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QHuaweiBehavior(String variable) {
        super(HuaweiBehavior.class, forVariable(variable));
    }

    public QHuaweiBehavior(Path<? extends HuaweiBehavior> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHuaweiBehavior(PathMetadata metadata) {
        super(HuaweiBehavior.class, metadata);
    }

}

