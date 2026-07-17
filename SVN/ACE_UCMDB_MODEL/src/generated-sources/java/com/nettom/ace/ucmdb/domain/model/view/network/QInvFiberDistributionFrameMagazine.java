package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvFiberDistributionFrameMagazine is a Querydsl query type for InvFiberDistributionFrameMagazine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvFiberDistributionFrameMagazine extends EntityPathBase<InvFiberDistributionFrameMagazine> {

    private static final long serialVersionUID = -241560800L;

    public static final QInvFiberDistributionFrameMagazine invFiberDistributionFrameMagazine = new QInvFiberDistributionFrameMagazine("invFiberDistributionFrameMagazine");

    public final StringPath cabinetId = createString("cabinetId");

    public final NumberPath<Integer> columnSize = createNumber("columnSize", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType> connectorType = createEnum("connectorType", com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType.class);

    public final StringPath id = createString("id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.MagazineType> magazineType = createEnum("magazineType", com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.MagazineType.class);

    public final StringPath name = createString("name");

    public final StringPath odfCabinetName = createString("odfCabinetName");

    public final StringPath odfId = createString("odfId");

    public final StringPath odfObjectId = createString("odfObjectId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> portType = createEnum("portType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final NumberPath<Integer> rowSize = createNumber("rowSize", Integer.class);

    public final NumberPath<Integer> startColumnIndex = createNumber("startColumnIndex", Integer.class);

    public final NumberPath<Integer> startRowIndex = createNumber("startRowIndex", Integer.class);

    public final StringPath versionId = createString("versionId");

    public QInvFiberDistributionFrameMagazine(String variable) {
        super(InvFiberDistributionFrameMagazine.class, forVariable(variable));
    }

    public QInvFiberDistributionFrameMagazine(Path<? extends InvFiberDistributionFrameMagazine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvFiberDistributionFrameMagazine(PathMetadata metadata) {
        super(InvFiberDistributionFrameMagazine.class, metadata);
    }

}

