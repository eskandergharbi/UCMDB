package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvQosConfiguration is a Querydsl query type for InvQosConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvQosConfiguration extends EntityPathBase<InvQosConfiguration> {

    private static final long serialVersionUID = 956582263L;

    public static final QInvQosConfiguration invQosConfiguration = new QInvQosConfiguration("invQosConfiguration");

    public final StringPath behaviorId = createString("behaviorId");

    public final DateTimePath<java.time.LocalDateTime> changeDate = createDateTime("changeDate", java.time.LocalDateTime.class);

    public final StringPath changedBy = createString("changedBy");

    public final StringPath ciscoDirection = createString("ciscoDirection");

    public final StringPath classifierId = createString("classifierId");

    public final StringPath classMapId = createString("classMapId");

    public final StringPath classMapName = createString("classMapName");

    public final StringPath commandLine = createString("commandLine");

    public final StringPath commandName = createString("commandName");

    public final StringPath configurationKind = createString("configurationKind");

    public final StringPath description = createString("description");

    public final StringPath dumpsScript = createString("dumpsScript");

    public final NumberPath<Integer> fromVlanIndex = createNumber("fromVlanIndex", Integer.class);

    public final StringPath huaweiBehavior = createString("huaweiBehavior");

    public final StringPath huaweiClassifier = createString("huaweiClassifier");

    public final StringPath huaweiDirection = createString("huaweiDirection");

    public final StringPath id = createString("id");

    public final DateTimePath<java.time.LocalDateTime> insertDate = createDateTime("insertDate", java.time.LocalDateTime.class);

    public final StringPath insertedBy = createString("insertedBy");

    public final StringPath interfaceId = createString("interfaceId");

    public final StringPath layer = createString("layer");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator> logicalOperator = createEnum("logicalOperator", com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator.class);

    public final StringPath name = createString("name");

    public final StringPath nepType = createString("nepType");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath policyMapId = createString("policyMapId");

    public final StringPath policyMapName = createString("policyMapName");

    public final NumberPath<Integer> precendence = createNumber("precendence", Integer.class);

    public final BooleanPath range = createBoolean("range");

    public final BooleanPath shareMode = createBoolean("shareMode");

    public final BooleanPath statistics = createBoolean("statistics");

    public final NumberPath<Integer> toVlanIndex = createNumber("toVlanIndex", Integer.class);

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvQosConfiguration(String variable) {
        super(InvQosConfiguration.class, forVariable(variable));
    }

    public QInvQosConfiguration(Path<? extends InvQosConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvQosConfiguration(PathMetadata metadata) {
        super(InvQosConfiguration.class, metadata);
    }

}

