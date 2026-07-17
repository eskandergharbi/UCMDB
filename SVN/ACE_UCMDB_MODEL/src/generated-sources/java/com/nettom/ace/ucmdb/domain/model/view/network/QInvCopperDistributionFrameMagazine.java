package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvCopperDistributionFrameMagazine is a Querydsl query type for InvCopperDistributionFrameMagazine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvCopperDistributionFrameMagazine extends EntityPathBase<InvCopperDistributionFrameMagazine> {

    private static final long serialVersionUID = -1201904619L;

    public static final QInvCopperDistributionFrameMagazine invCopperDistributionFrameMagazine = new QInvCopperDistributionFrameMagazine("invCopperDistributionFrameMagazine");

    public final StringPath cabinetId = createString("cabinetId");

    public final NumberPath<Long> columnSize = createNumber("columnSize", Long.class);

    public final StringPath id = createString("id");

    public final StringPath impedance = createString("impedance");

    public final StringPath magazineType = createString("magazineType");

    public final StringPath mdfCabinetName = createString("mdfCabinetName");

    public final StringPath mdfObjectId = createString("mdfObjectId");

    public final StringPath name = createString("name");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath portType = createString("portType");

    public final NumberPath<Long> rowSize = createNumber("rowSize", Long.class);

    public final NumberPath<Long> startColumnIndex = createNumber("startColumnIndex", Long.class);

    public final NumberPath<Long> startRowIndex = createNumber("startRowIndex", Long.class);

    public final StringPath subscriber = createString("subscriber");

    public final StringPath versionId = createString("versionId");

    public QInvCopperDistributionFrameMagazine(String variable) {
        super(InvCopperDistributionFrameMagazine.class, forVariable(variable));
    }

    public QInvCopperDistributionFrameMagazine(Path<? extends InvCopperDistributionFrameMagazine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvCopperDistributionFrameMagazine(PathMetadata metadata) {
        super(InvCopperDistributionFrameMagazine.class, metadata);
    }

}

