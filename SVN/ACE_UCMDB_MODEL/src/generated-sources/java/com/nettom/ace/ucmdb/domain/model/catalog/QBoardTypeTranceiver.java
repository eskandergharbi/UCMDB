package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardTypeTranceiver is a Querydsl query type for BoardTypeTranceiver
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardTypeTranceiver extends EntityPathBase<BoardTypeTranceiver> {

    private static final long serialVersionUID = 1179258859L;

    public static final QBoardTypeTranceiver boardTypeTranceiver = new QBoardTypeTranceiver("boardTypeTranceiver");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath tranceiverId = createString("tranceiverId");

    public QBoardTypeTranceiver(String variable) {
        super(BoardTypeTranceiver.class, forVariable(variable));
    }

    public QBoardTypeTranceiver(Path<? extends BoardTypeTranceiver> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardTypeTranceiver(PathMetadata metadata) {
        super(BoardTypeTranceiver.class, metadata);
    }

}

