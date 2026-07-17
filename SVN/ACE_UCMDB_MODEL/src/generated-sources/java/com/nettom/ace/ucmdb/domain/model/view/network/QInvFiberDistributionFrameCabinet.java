package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvFiberDistributionFrameCabinet is a Querydsl query type for InvFiberDistributionFrameCabinet
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvFiberDistributionFrameCabinet extends EntityPathBase<InvFiberDistributionFrameCabinet> {

    private static final long serialVersionUID = -158738100L;

    public static final QInvFiberDistributionFrameCabinet invFiberDistributionFrameCabinet = new QInvFiberDistributionFrameCabinet("invFiberDistributionFrameCabinet");

    public final NumberPath<Integer> columnSize = createNumber("columnSize", Integer.class);

    public final NumberPath<Integer> columnStartingIndex = createNumber("columnStartingIndex", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules> namingRule = createEnum("namingRule", com.nettom.ace.ucmdb.model.domain.magazin.namingrules.MagazinPortNamingRulesImput.PortNamingRules.class);

    public final StringPath namingRulePattern = createString("namingRulePattern");

    public final StringPath odfId = createString("odfId");

    public final StringPath odfObjectId = createString("odfObjectId");

    public final NumberPath<Integer> rowSize = createNumber("rowSize", Integer.class);

    public final NumberPath<Integer> rowStartingIndex = createNumber("rowStartingIndex", Integer.class);

    public final StringPath versionId = createString("versionId");

    public QInvFiberDistributionFrameCabinet(String variable) {
        super(InvFiberDistributionFrameCabinet.class, forVariable(variable));
    }

    public QInvFiberDistributionFrameCabinet(Path<? extends InvFiberDistributionFrameCabinet> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvFiberDistributionFrameCabinet(PathMetadata metadata) {
        super(InvFiberDistributionFrameCabinet.class, metadata);
    }

}

