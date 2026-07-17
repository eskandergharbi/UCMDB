package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCapacityPlanningInfo is a Querydsl query type for InvCapacityPlanningInfo
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCapacityPlanningInfo extends EntityPathBase<InvCapacityPlanningInfo> {

    private static final long serialVersionUID = -1006519052L;

    public static final QInvCapacityPlanningInfo invCapacityPlanningInfo = new QInvCapacityPlanningInfo("invCapacityPlanningInfo");

    public final StringPath id = createString("id");

    public final NumberPath<Long> maxe1Vc12CrossConnection = createNumber("maxe1Vc12CrossConnection", Long.class);

    public final NumberPath<Long> maxMbpsSwitching = createNumber("maxMbpsSwitching", Long.class);

    public final NumberPath<Long> maxVc3CrossConnection = createNumber("maxVc3CrossConnection", Long.class);

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath versionId = createString("versionId");

    public QInvCapacityPlanningInfo(String variable) {
        super(InvCapacityPlanningInfo.class, forVariable(variable));
    }

    public QInvCapacityPlanningInfo(Path<? extends InvCapacityPlanningInfo> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCapacityPlanningInfo(PathMetadata metadata) {
        super(InvCapacityPlanningInfo.class, metadata);
    }

}

