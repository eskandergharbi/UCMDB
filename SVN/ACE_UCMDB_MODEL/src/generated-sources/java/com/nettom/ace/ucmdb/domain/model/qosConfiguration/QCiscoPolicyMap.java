package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCiscoPolicyMap is a Querydsl query type for CiscoPolicyMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCiscoPolicyMap extends EntityPathBase<CiscoPolicyMap> {

    private static final long serialVersionUID = -2142196169L;

    public static final QCiscoPolicyMap ciscoPolicyMap = new QCiscoPolicyMap("ciscoPolicyMap");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    public final StringPath classMap = createString("classMap");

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

    public QCiscoPolicyMap(String variable) {
        super(CiscoPolicyMap.class, forVariable(variable));
    }

    public QCiscoPolicyMap(Path<? extends CiscoPolicyMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCiscoPolicyMap(PathMetadata metadata) {
        super(CiscoPolicyMap.class, metadata);
    }

}

