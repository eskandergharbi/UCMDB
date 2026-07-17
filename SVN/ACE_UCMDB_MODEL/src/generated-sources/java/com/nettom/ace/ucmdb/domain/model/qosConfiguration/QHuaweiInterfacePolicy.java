package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QHuaweiInterfacePolicy is a Querydsl query type for HuaweiInterfacePolicy
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QHuaweiInterfacePolicy extends EntityPathBase<HuaweiInterfacePolicy> {

    private static final long serialVersionUID = 1887177406L;

    public static final QHuaweiInterfacePolicy huaweiInterfacePolicy = new QHuaweiInterfacePolicy("huaweiInterfacePolicy");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    //inherited
    public final StringPath description = _super.description;

    public final EnumPath<QosConfigurationEnums.HuaweiDirection> direction = createEnum("direction", QosConfigurationEnums.HuaweiDirection.class);

    public final NumberPath<Integer> fromVlanIndex = createNumber("fromVlanIndex", Integer.class);

    public final StringPath huaweiPolicy = createString("huaweiPolicy");

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final DateTimePath<java.util.Date> insertDate = _super.insertDate;

    //inherited
    public final StringPath insertedBy = _super.insertedBy;

    //inherited
    public final StringPath interfaceId = _super.interfaceId;

    public final EnumPath<QosConfigurationEnums.Layer> layer = createEnum("layer", QosConfigurationEnums.Layer.class);

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath nepType = _super.nepType;

    public final BooleanPath range = createBoolean("range");

    public final BooleanPath shareMode = createBoolean("shareMode");

    public final BooleanPath statistics = createBoolean("statistics");

    public final NumberPath<Integer> toVlanIndex = createNumber("toVlanIndex", Integer.class);

    //inherited
    public final DateTimePath<java.util.Date> updateDate = _super.updateDate;

    //inherited
    public final StringPath updatedBy = _super.updatedBy;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QHuaweiInterfacePolicy(String variable) {
        super(HuaweiInterfacePolicy.class, forVariable(variable));
    }

    public QHuaweiInterfacePolicy(Path<? extends HuaweiInterfacePolicy> path) {
        super(path.getType(), path.getMetadata());
    }

    public QHuaweiInterfacePolicy(PathMetadata metadata) {
        super(HuaweiInterfacePolicy.class, metadata);
    }

}

