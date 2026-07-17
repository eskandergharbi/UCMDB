package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvBoardType is a Querydsl query type for InvBoardType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvBoardType extends EntityPathBase<InvBoardType> {

    private static final long serialVersionUID = -1641871573L;

    public static final QInvBoardType invBoardType = new QInvBoardType("invBoardType");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath dType = createString("dType");

    public final StringPath id = createString("id");

    public QInvBoardType(String variable) {
        super(InvBoardType.class, forVariable(variable));
    }

    public QInvBoardType(Path<? extends InvBoardType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvBoardType(PathMetadata metadata) {
        super(InvBoardType.class, metadata);
    }

}

