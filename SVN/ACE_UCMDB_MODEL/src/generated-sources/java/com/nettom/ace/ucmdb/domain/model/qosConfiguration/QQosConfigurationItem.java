package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQosConfigurationItem is a Querydsl query type for QosConfigurationItem
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQosConfigurationItem extends EntityPathBase<QosConfigurationItem> {

    private static final long serialVersionUID = 1746402426L;

    public static final QQosConfigurationItem qosConfigurationItem = new QQosConfigurationItem("qosConfigurationItem");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> insertDate = createDateTime("insertDate", java.util.Date.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath interfaceId = createString("interfaceId");

    public final StringPath name = createString("name");

    public final StringPath neId = createString("neId");

    public final StringPath nepType = createString("nepType");

    public final DateTimePath<java.util.Date> updateDate = createDateTime("updateDate", java.util.Date.class);

    public final StringPath updatedBy = createString("updatedBy");

    public final StringPath versionId = createString("versionId");

    public QQosConfigurationItem(String variable) {
        super(QosConfigurationItem.class, forVariable(variable));
    }

    public QQosConfigurationItem(Path<? extends QosConfigurationItem> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQosConfigurationItem(PathMetadata metadata) {
        super(QosConfigurationItem.class, metadata);
    }

}

