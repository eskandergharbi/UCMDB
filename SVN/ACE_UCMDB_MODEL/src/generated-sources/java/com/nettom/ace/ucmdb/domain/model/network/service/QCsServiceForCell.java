package com.nettom.ace.ucmdb.domain.model.network.service;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCsServiceForCell is a Querydsl query type for CsServiceForCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCsServiceForCell extends EntityPathBase<CsServiceForCell> {

    private static final long serialVersionUID = -390088090L;

    public static final QCsServiceForCell csServiceForCell = new QCsServiceForCell("csServiceForCell");

    public final StringPath gsmCell = createString("gsmCell");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public final NumberPath<Float> nbErlangAverage = createNumber("nbErlangAverage", Float.class);

    public final StringPath service4Version = createString("service4Version");

    public final NumberPath<Float> targetQoSValueBlocking = createNumber("targetQoSValueBlocking", Float.class);

    public final StringPath threeGCell = createString("threeGCell");

    public final NumberPath<Float> unscaledNbErlangs = createNumber("unscaledNbErlangs", Float.class);

    public QCsServiceForCell(String variable) {
        super(CsServiceForCell.class, forVariable(variable));
    }

    public QCsServiceForCell(Path<? extends CsServiceForCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCsServiceForCell(PathMetadata metadata) {
        super(CsServiceForCell.class, metadata);
    }

}

