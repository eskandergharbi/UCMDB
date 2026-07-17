package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHuaweiPolicy is a Querydsl query type for HuaweiPolicy
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHuaweiPolicy extends EntityPathBase<HuaweiPolicy> {

    private static final long serialVersionUID = 318135519L;

    public static final QHuaweiPolicy huaweiPolicy = new QHuaweiPolicy("huaweiPolicy");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    //inherited
    public final StringPath description = _super.description;

    public final EnumPath<QosConfigurationEnums.HuaweiDirection> direction = createEnum("direction", QosConfigurationEnums.HuaweiDirection.class);

    public final StringPath huaweiBehavior = createString("huaweiBehavior");

    public final StringPath huaweiClassifier = createString("huaweiClassifier");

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

    public final NumberPath<Integer> precendence = createNumber("precendence", Integer.class);

    public final BooleanPath shareMode = createBoolean("shareMode");

    public final BooleanPath statistics = createBoolean("statistics");

    //inherited
    public final DateTimePath<java.util.Date> updateDate = _super.updateDate;

    //inherited
    public final StringPath updatedBy = _super.updatedBy;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QHuaweiPolicy(String variable) {
        super(HuaweiPolicy.class, forVariable(variable));
    }

    public QHuaweiPolicy(Path<? extends HuaweiPolicy> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHuaweiPolicy(PathMetadata metadata) {
        super(HuaweiPolicy.class, metadata);
    }

}

