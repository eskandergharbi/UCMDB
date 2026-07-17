package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCabinetType is a Querydsl query type for CabinetType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCabinetType extends EntityPathBase<CabinetType> {

    private static final long serialVersionUID = 1082056022L;

    public static final QCabinetType cabinetType = new QCabinetType("cabinetType");

    public final StringPath cabinetTypeCode = createString("cabinetTypeCode");

    public final StringPath caption = createString("caption");

    public final StringPath id = createString("id");

    public final StringPath manufacturer = createString("manufacturer");

    public QCabinetType(String variable) {
        super(CabinetType.class, forVariable(variable));
    }

    public QCabinetType(Path<? extends CabinetType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCabinetType(PathMetadata metadata) {
        super(CabinetType.class, metadata);
    }

}

