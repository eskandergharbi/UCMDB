package com.nettom.ace.ucmdb.domain.model.odf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOdfMagazine is a Querydsl query type for OdfMagazine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOdfMagazine extends EntityPathBase<OdfMagazine> {

    private static final long serialVersionUID = -1050624735L;

    public static final QOdfMagazine odfMagazine = new QOdfMagazine("odfMagazine");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinet = createString("cabinet");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> columnSize = createNumber("columnSize", Integer.class);

    public final EnumPath<OdfMagazine.ConnectorType> connectorType = createEnum("connectorType", OdfMagazine.ConnectorType.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<OdfMagazine.MagazineType> magazineType = createEnum("magazineType", OdfMagazine.MagazineType.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> portType = createEnum("portType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final NumberPath<Integer> rowSize = createNumber("rowSize", Integer.class);

    public final NumberPath<Integer> startColumnIndex = createNumber("startColumnIndex", Integer.class);

    public final NumberPath<Integer> startRowIndex = createNumber("startRowIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QOdfMagazine(String variable) {
        super(OdfMagazine.class, forVariable(variable));
    }

    public QOdfMagazine(Path<? extends OdfMagazine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOdfMagazine(PathMetadata metadata) {
        super(OdfMagazine.class, metadata);
    }

}

