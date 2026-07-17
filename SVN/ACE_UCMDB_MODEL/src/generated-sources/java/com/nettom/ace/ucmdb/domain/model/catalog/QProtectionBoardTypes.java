package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QProtectionBoardTypes is a Querydsl query type for ProtectionBoardTypes
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProtectionBoardTypes extends EntityPathBase<ProtectionBoardTypes> {

    private static final long serialVersionUID = -1191687736L;

    public static final QProtectionBoardTypes protectionBoardTypes = new QProtectionBoardTypes("protectionBoardTypes");

    public final StringPath catalogId = createString("catalogId");

    public final StringPath id = createString("id");

    public final StringPath mainBoardTypeSlot = createString("mainBoardTypeSlot");

    public final StringPath protectionBoardtypeSlot = createString("protectionBoardtypeSlot");

    public final StringPath shelfTypeId = createString("shelfTypeId");

    public QProtectionBoardTypes(String variable) {
        super(ProtectionBoardTypes.class, forVariable(variable));
    }

    public QProtectionBoardTypes(Path<? extends ProtectionBoardTypes> path) {
        super(path.getType(), path.getMetadata());
    }

    public QProtectionBoardTypes(PathMetadata metadata) {
        super(ProtectionBoardTypes.class, metadata);
    }

}

