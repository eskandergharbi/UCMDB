package com.nettom.ace.ucmdb.domain.model.network.mdf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMdfCabinetType is a Querydsl query type for MdfCabinetType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMdfCabinetType extends EntityPathBase<MdfCabinetType> {

    private static final long serialVersionUID = -1363587511L;

    public static final QMdfCabinetType mdfCabinetType = new QMdfCabinetType("mdfCabinetType");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QMdfCabinetType(String variable) {
        super(MdfCabinetType.class, forVariable(variable));
    }

    public QMdfCabinetType(Path<? extends MdfCabinetType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMdfCabinetType(PathMetadata metadata) {
        super(MdfCabinetType.class, metadata);
    }

}

