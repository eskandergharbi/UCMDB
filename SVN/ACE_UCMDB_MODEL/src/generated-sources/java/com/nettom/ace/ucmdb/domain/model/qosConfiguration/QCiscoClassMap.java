package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCiscoClassMap is a Querydsl query type for CiscoClassMap
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCiscoClassMap extends EntityPathBase<CiscoClassMap> {

    private static final long serialVersionUID = -1170521161L;

    public static final QCiscoClassMap ciscoClassMap = new QCiscoClassMap("ciscoClassMap");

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

    public final EnumPath<QosConfigurationEnums.LogicalOperator> logicalOperator = createEnum("logicalOperator", QosConfigurationEnums.LogicalOperator.class);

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

    public QCiscoClassMap(String variable) {
        super(CiscoClassMap.class, forVariable(variable));
    }

    public QCiscoClassMap(Path<? extends CiscoClassMap> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCiscoClassMap(PathMetadata metadata) {
        super(CiscoClassMap.class, metadata);
    }

}

