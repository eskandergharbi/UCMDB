package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHuaweiClassifier is a Querydsl query type for HuaweiClassifier
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHuaweiClassifier extends EntityPathBase<HuaweiClassifier> {

    private static final long serialVersionUID = 1427387214L;

    public static final QHuaweiClassifier huaweiClassifier = new QHuaweiClassifier("huaweiClassifier");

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

    public QHuaweiClassifier(String variable) {
        super(HuaweiClassifier.class, forVariable(variable));
    }

    public QHuaweiClassifier(Path<? extends HuaweiClassifier> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHuaweiClassifier(PathMetadata metadata) {
        super(HuaweiClassifier.class, metadata);
    }

}

