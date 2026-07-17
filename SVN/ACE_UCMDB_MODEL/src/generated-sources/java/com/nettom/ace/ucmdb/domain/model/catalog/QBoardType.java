package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardType is a Querydsl query type for BoardType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardType extends EntityPathBase<BoardType> {

    private static final long serialVersionUID = -18215964L;

    public static final QBoardType boardType = new QBoardType("boardType");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath description = createString("description");

    public final StringPath displayDescription = createString("displayDescription");

    public final EnumPath<DTypeBoardType> dtype = createEnum("dtype", DTypeBoardType.class);

    public final StringPath height = createString("height");

    public final StringPath id = createString("id");

    public final BooleanPath isDataCapable = createBoolean("isDataCapable");

    public final BooleanPath isIPTVCapable = createBoolean("isIPTVCapable");

    public final BooleanPath isMplsCapable = createBoolean("isMplsCapable");

    public final BooleanPath isVoiceCapable = createBoolean("isVoiceCapable");

    public final StringPath nodeType = createString("nodeType");

    public final NumberPath<Float> power = createNumber("power", Float.class);

    public final StringPath shelfTypeId = createString("shelfTypeId");

    public final StringPath startingIndex = createString("startingIndex");

    public final BooleanPath supportPmp = createBoolean("supportPmp");

    public final StringPath width = createString("width");

    public final BooleanPath xpicSupport = createBoolean("xpicSupport");

    public QBoardType(String variable) {
        super(BoardType.class, forVariable(variable));
    }

    public QBoardType(Path<? extends BoardType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardType(PathMetadata metadata) {
        super(BoardType.class, metadata);
    }

}

