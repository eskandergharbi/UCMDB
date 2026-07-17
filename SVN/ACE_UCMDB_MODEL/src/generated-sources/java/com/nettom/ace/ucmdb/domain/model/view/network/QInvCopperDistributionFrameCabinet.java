package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCopperDistributionFrameCabinet is a Querydsl query type for InvCopperDistributionFrameCabinet
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCopperDistributionFrameCabinet extends EntityPathBase<InvCopperDistributionFrameCabinet> {

    private static final long serialVersionUID = -328264265L;

    public static final QInvCopperDistributionFrameCabinet invCopperDistributionFrameCabinet = new QInvCopperDistributionFrameCabinet("invCopperDistributionFrameCabinet");

    public final StringPath cabinetTypeId = createString("cabinetTypeId");

    public final NumberPath<Long> columnSize = createNumber("columnSize", Long.class);

    public final NumberPath<Long> columnStartingIndex = createNumber("columnStartingIndex", Long.class);

    public final StringPath id = createString("id");

    public final StringPath mdfId = createString("mdfId");

    public final StringPath mdfObjectId = createString("mdfObjectId");

    public final StringPath mdfTypeId = createString("mdfTypeId");

    public final StringPath name = createString("name");

    public final StringPath namingRule = createString("namingRule");

    public final StringPath namingRulePattern = createString("namingRulePattern");

    public final NumberPath<Long> rowSize = createNumber("rowSize", Long.class);

    public final NumberPath<Long> rowStartingIndex = createNumber("rowStartingIndex", Long.class);

    public final StringPath versionId = createString("versionId");

    public QInvCopperDistributionFrameCabinet(String variable) {
        super(InvCopperDistributionFrameCabinet.class, forVariable(variable));
    }

    public QInvCopperDistributionFrameCabinet(Path<? extends InvCopperDistributionFrameCabinet> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCopperDistributionFrameCabinet(PathMetadata metadata) {
        super(InvCopperDistributionFrameCabinet.class, metadata);
    }

}

