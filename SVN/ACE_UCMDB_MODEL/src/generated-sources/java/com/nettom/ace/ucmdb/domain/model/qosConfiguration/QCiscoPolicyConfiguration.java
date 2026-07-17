package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCiscoPolicyConfiguration is a Querydsl query type for CiscoPolicyConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCiscoPolicyConfiguration extends EntityPathBase<CiscoPolicyConfiguration> {

    private static final long serialVersionUID = -1577228271L;

    public static final QCiscoPolicyConfiguration ciscoPolicyConfiguration = new QCiscoPolicyConfiguration("ciscoPolicyConfiguration");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    public final StringPath ciscoClassMap = createString("ciscoClassMap");

    public final StringPath ciscoPolicyMap = createString("ciscoPolicyMap");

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

    public QCiscoPolicyConfiguration(String variable) {
        super(CiscoPolicyConfiguration.class, forVariable(variable));
    }

    public QCiscoPolicyConfiguration(Path<? extends CiscoPolicyConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCiscoPolicyConfiguration(PathMetadata metadata) {
        super(CiscoPolicyConfiguration.class, metadata);
    }

}

