package com.nettom.ace.ucmdb.domain.model.view.network.qos;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvHuaweiPolicy is a Querydsl query type for InvHuaweiPolicy
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvHuaweiPolicy extends EntityPathBase<InvHuaweiPolicy> {

    private static final long serialVersionUID = -1559120497L;

    public static final QInvHuaweiPolicy invHuaweiPolicy = new QInvHuaweiPolicy("invHuaweiPolicy");

    public final StringPath configurationKind = createString("configurationKind");

    public final StringPath description = createString("description");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.HuaweiDirection> direction = createEnum("direction", com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums.HuaweiDirection.class);

    public final StringPath huaweiBehavior = createString("huaweiBehavior");

    public final StringPath huaweiClassifier = createString("huaweiClassifier");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final StringPath nodeId = createString("nodeId");

    public final NumberPath<Integer> precendence = createNumber("precendence", Integer.class);

    public final BooleanPath shareMode = createBoolean("shareMode");

    public final BooleanPath statistics = createBoolean("statistics");

    public final StringPath versionId = createString("versionId");

    public QInvHuaweiPolicy(String variable) {
        super(InvHuaweiPolicy.class, forVariable(variable));
    }

    public QInvHuaweiPolicy(Path<? extends InvHuaweiPolicy> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvHuaweiPolicy(PathMetadata metadata) {
        super(InvHuaweiPolicy.class, metadata);
    }

}

