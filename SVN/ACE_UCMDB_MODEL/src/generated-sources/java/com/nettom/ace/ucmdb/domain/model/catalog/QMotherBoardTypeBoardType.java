package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMotherBoardTypeBoardType is a Querydsl query type for MotherBoardTypeBoardType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMotherBoardTypeBoardType extends EntityPathBase<MotherBoardTypeBoardType> {

    private static final long serialVersionUID = 1017600735L;

    public static final QMotherBoardTypeBoardType motherBoardTypeBoardType = new QMotherBoardTypeBoardType("motherBoardTypeBoardType");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath description = createString("description");

    public final StringPath displayDescription = createString("displayDescription");

    public final StringPath height = createString("height");

    public final StringPath id = createString("id");

    public final StringPath motherBoardTypeBoardTypeId = createString("motherBoardTypeBoardTypeId");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath startingIndex = createString("startingIndex");

    public final StringPath width = createString("width");

    public QMotherBoardTypeBoardType(String variable) {
        super(MotherBoardTypeBoardType.class, forVariable(variable));
    }

    public QMotherBoardTypeBoardType(Path<? extends MotherBoardTypeBoardType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMotherBoardTypeBoardType(PathMetadata metadata) {
        super(MotherBoardTypeBoardType.class, metadata);
    }

}

