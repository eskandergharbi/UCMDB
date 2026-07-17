package com.nettom.ace.ucmdb.domain.model.network.mdf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvMdfMagazine is a Querydsl query type for InvMdfMagazine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvMdfMagazine extends EntityPathBase<InvMdfMagazine> {

    private static final long serialVersionUID = -394994824L;

    public static final QInvMdfMagazine invMdfMagazine = new QInvMdfMagazine("invMdfMagazine");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinet = createString("cabinet");

    public final StringPath cabinetName = createString("cabinetName");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> columnSize = createNumber("columnSize", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath impedance = createString("impedance");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType> magazineType = createEnum("magazineType", com.nettom.ace.ucmdb.domain.model.ddf.Magazine.MagazineType.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeId = createString("nodeId");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> portType = createEnum("portType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final NumberPath<Integer> rowSize = createNumber("rowSize", Integer.class);

    public final NumberPath<Integer> startColumnIndex = createNumber("startColumnIndex", Integer.class);

    public final NumberPath<Integer> startRowIndex = createNumber("startRowIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath subscriber = createString("subscriber");

    public QInvMdfMagazine(String variable) {
        super(InvMdfMagazine.class, forVariable(variable));
    }

    public QInvMdfMagazine(Path<? extends InvMdfMagazine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvMdfMagazine(PathMetadata metadata) {
        super(InvMdfMagazine.class, metadata);
    }

}

