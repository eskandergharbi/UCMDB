package com.nettom.ace.ucmdb.domain.model.ddf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QDdfMagazine is a Querydsl query type for DdfMagazine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QDdfMagazine extends EntityPathBase<DdfMagazine> {

    private static final long serialVersionUID = 2132770315L;

    public static final QDdfMagazine ddfMagazine = new QDdfMagazine("ddfMagazine");

    public final QMagazine _super = new QMagazine(this);

    //inherited
    public final StringPath cabinet = _super.cabinet;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final NumberPath<Integer> columnSize = _super.columnSize;

    public final EnumPath<DdfMagazine.E1ConnectorType> connectorType = createEnum("connectorType", DdfMagazine.E1ConnectorType.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final EnumPath<Magazine.MagazineType> magazineType = _super.magazineType;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final ListPath<DdfPort, QDdfPort> ports = this.<DdfPort, QDdfPort>createList("ports", DdfPort.class, QDdfPort.class, PathInits.DIRECT2);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> portType = createEnum("portType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    //inherited
    public final NumberPath<Integer> rowSize = _super.rowSize;

    //inherited
    public final NumberPath<Integer> startColumnIndex = _super.startColumnIndex;

    //inherited
    public final NumberPath<Integer> startRowIndex = _super.startRowIndex;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QDdfMagazine(String variable) {
        super(DdfMagazine.class, forVariable(variable));
    }

    public QDdfMagazine(Path<? extends DdfMagazine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QDdfMagazine(PathMetadata metadata) {
        super(DdfMagazine.class, metadata);
    }

}

