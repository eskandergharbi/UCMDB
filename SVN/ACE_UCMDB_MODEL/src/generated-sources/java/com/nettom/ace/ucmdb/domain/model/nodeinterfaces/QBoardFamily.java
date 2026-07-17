package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardFamily is a Querydsl query type for BoardFamily
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardFamily extends EntityPathBase<BoardFamily> {

    private static final long serialVersionUID = -1861659521L;

    public static final QBoardFamily boardFamily = new QBoardFamily("boardFamily");

    public final StringPath id = createString("id");

    public final StringPath name = createString("name");

    public QBoardFamily(String variable) {
        super(BoardFamily.class, forVariable(variable));
    }

    public QBoardFamily(Path<? extends BoardFamily> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardFamily(PathMetadata metadata) {
        super(BoardFamily.class, metadata);
    }

}

