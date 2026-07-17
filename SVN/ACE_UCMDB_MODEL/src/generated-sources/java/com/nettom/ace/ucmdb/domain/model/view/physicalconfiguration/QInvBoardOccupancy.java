package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvBoardOccupancy is a Querydsl query type for InvBoardOccupancy
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvBoardOccupancy extends EntityPathBase<InvBoardOccupancy> {

    private static final long serialVersionUID = -1408971449L;

    public static final QInvBoardOccupancy invBoardOccupancy = new QInvBoardOccupancy("invBoardOccupancy");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final NumberPath<Integer> e1FreePorts = createNumber("e1FreePorts", Integer.class);

    public final NumberPath<Integer> e1TotalCount = createNumber("e1TotalCount", Integer.class);

    public final NumberPath<Integer> e1UsagePercentage = createNumber("e1UsagePercentage", Integer.class);

    public final NumberPath<Integer> e1UsedPorts = createNumber("e1UsedPorts", Integer.class);

    public final NumberPath<Integer> fethFreePorts = createNumber("fethFreePorts", Integer.class);

    public final NumberPath<Integer> fethTotalCount = createNumber("fethTotalCount", Integer.class);

    public final NumberPath<Integer> fethUsagePercentage = createNumber("fethUsagePercentage", Integer.class);

    public final NumberPath<Integer> fethUsedPorts = createNumber("fethUsedPorts", Integer.class);

    public final NumberPath<Integer> gethFreePorts = createNumber("gethFreePorts", Integer.class);

    public final NumberPath<Integer> gethTotalCount = createNumber("gethTotalCount", Integer.class);

    public final NumberPath<Integer> gethUsagePercentage = createNumber("gethUsagePercentage", Integer.class);

    public final NumberPath<Integer> gethUsedPorts = createNumber("gethUsedPorts", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath interfaceName = createString("interfaceName");

    public final NumberPath<Integer> lambdaWdmOscFreePorts = createNumber("lambdaWdmOscFreePorts", Integer.class);

    public final NumberPath<Integer> lambdaWdmOscTotalCount = createNumber("lambdaWdmOscTotalCount", Integer.class);

    public final NumberPath<Integer> lambdaWdmOscUsedPorts = createNumber("lambdaWdmOscUsedPorts", Integer.class);

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    public final StringPath nodeBoardLocation = createString("nodeBoardLocation");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final StringPath parentSite = createString("parentSite");

    public final NumberPath<Integer> shdslFreePorts = createNumber("shdslFreePorts", Integer.class);

    public final NumberPath<Integer> shdslTotalCount = createNumber("shdslTotalCount", Integer.class);

    public final NumberPath<Integer> shdslUsagePercentage = createNumber("shdslUsagePercentage", Integer.class);

    public final NumberPath<Integer> shdslUsedPorts = createNumber("shdslUsedPorts", Integer.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath versionId = createString("versionId");

    public final NumberPath<Integer> xdslTotalCount = createNumber("xdslTotalCount", Integer.class);

    public final NumberPath<Integer> xdslUsagePercentage = createNumber("xdslUsagePercentage", Integer.class);

    public final StringPath zone = createString("zone");

    public QInvBoardOccupancy(String variable) {
        super(InvBoardOccupancy.class, forVariable(variable));
    }

    public QInvBoardOccupancy(Path<? extends InvBoardOccupancy> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvBoardOccupancy(PathMetadata metadata) {
        super(InvBoardOccupancy.class, metadata);
    }

}

