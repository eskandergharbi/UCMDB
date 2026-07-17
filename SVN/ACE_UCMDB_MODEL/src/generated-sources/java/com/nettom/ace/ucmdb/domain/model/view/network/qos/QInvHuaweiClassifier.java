package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHuaweiClassifier is a Querydsl query type for InvHuaweiClassifier
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHuaweiClassifier extends EntityPathBase<InvHuaweiClassifier> {

    private static final long serialVersionUID = 1098101758L;

    public static final QInvHuaweiClassifier invHuaweiClassifier = new QInvHuaweiClassifier("invHuaweiClassifier");

    public final StringPath commandName = createString("commandName");

    public final StringPath configurationKind = createString("configurationKind");

    public final StringPath description = createString("description");

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator> logicalOperator = createEnum("logicalOperator", com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.LogicalOperator.class);

    public final StringPath name = createString("name");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath value = createString("value");

    public final StringPath versionId = createString("versionId");

    public QInvHuaweiClassifier(String variable) {
        super(InvHuaweiClassifier.class, forVariable(variable));
    }

    public QInvHuaweiClassifier(Path<? extends InvHuaweiClassifier> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHuaweiClassifier(PathMetadata metadata) {
        super(InvHuaweiClassifier.class, metadata);
    }

}

