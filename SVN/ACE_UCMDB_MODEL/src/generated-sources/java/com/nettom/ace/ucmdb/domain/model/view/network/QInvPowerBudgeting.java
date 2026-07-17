package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvPowerBudgeting is a Querydsl query type for InvPowerBudgeting
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvPowerBudgeting extends EntityPathBase<InvPowerBudgeting> {

    private static final long serialVersionUID = 1778688935L;

    public static final QInvPowerBudgeting invPowerBudgeting = new QInvPowerBudgeting("invPowerBudgeting");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final NumberPath<Float> powerConsumption = createNumber("powerConsumption", Float.class);

    public final NumberPath<Float> powerThreshold = createNumber("powerThreshold", Float.class);

    public final NumberPath<Float> totalPower = createNumber("totalPower", Float.class);

    public final StringPath versionId = createString("versionId");

    public QInvPowerBudgeting(String variable) {
        super(InvPowerBudgeting.class, forVariable(variable));
    }

    public QInvPowerBudgeting(Path<? extends InvPowerBudgeting> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvPowerBudgeting(PathMetadata metadata) {
        super(InvPowerBudgeting.class, metadata);
    }

}

