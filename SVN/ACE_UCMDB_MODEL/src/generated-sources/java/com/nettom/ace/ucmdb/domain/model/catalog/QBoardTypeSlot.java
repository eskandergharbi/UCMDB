package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardTypeSlot is a Querydsl query type for BoardTypeSlot
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardTypeSlot extends EntityPathBase<BoardTypeSlot> {

    private static final long serialVersionUID = 564189186L;

    public static final QBoardTypeSlot boardTypeSlot = new QBoardTypeSlot("boardTypeSlot");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath id = createString("id");

    public final StringPath indexonslot = createString("indexonslot");

    public final StringPath isDefault = createString("isDefault");

    public final StringPath isRemovable = createString("isRemovable");

    public final StringPath shelfTypeBoardTypeId = createString("shelfTypeBoardTypeId");

    public final StringPath shelfTypeId = createString("shelfTypeId");

    public final StringPath slot = createString("slot");

    public final StringPath startingBehind = createString("startingBehind");

    public QBoardTypeSlot(String variable) {
        super(BoardTypeSlot.class, forVariable(variable));
    }

    public QBoardTypeSlot(Path<? extends BoardTypeSlot> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardTypeSlot(PathMetadata metadata) {
        super(BoardTypeSlot.class, metadata);
    }

}

