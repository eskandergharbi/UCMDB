package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QProcessingBoardMapping is a Querydsl query type for ProcessingBoardMapping
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QProcessingBoardMapping extends EntityPathBase<ProcessingBoardMapping> {

    private static final long serialVersionUID = -1457360890L;

    public static final QProcessingBoardMapping processingBoardMapping = new QProcessingBoardMapping("processingBoardMapping");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath connectionBoardTypeCode = createString("connectionBoardTypeCode");

    public final NumberPath<Integer> connectionFirstInterface = createNumber("connectionFirstInterface", Integer.class);

    public final NumberPath<Integer> connectionLastInterface = createNumber("connectionLastInterface", Integer.class);

    public final NumberPath<Integer> connectionSlot = createNumber("connectionSlot", Integer.class);

    public final StringPath id = createString("id");

    public final StringPath modelName = createString("modelName");

    public final NumberPath<Integer> slot = createNumber("slot", Integer.class);

    public QProcessingBoardMapping(String variable) {
        super(ProcessingBoardMapping.class, forVariable(variable));
    }

    public QProcessingBoardMapping(Path<? extends ProcessingBoardMapping> path) {
        super(path.getType(), path.getMetadata());
    }

    public QProcessingBoardMapping(PathMetadata metadata) {
        super(ProcessingBoardMapping.class, metadata);
    }

}

