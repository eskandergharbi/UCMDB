package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMotherBoardTypeSlot is a Querydsl query type for MotherBoardTypeSlot
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMotherBoardTypeSlot extends EntityPathBase<MotherBoardTypeSlot> {

    private static final long serialVersionUID = 476747519L;

    public static final QMotherBoardTypeSlot motherBoardTypeSlot = new QMotherBoardTypeSlot("motherBoardTypeSlot");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final NumberPath<Float> heightPercentage = createNumber("heightPercentage", Float.class);

    public final StringPath id = createString("id");

    public final NumberPath<Integer> indexOnSlot = createNumber("indexOnSlot", Integer.class);

    public final NumberPath<Float> widthPercentage = createNumber("widthPercentage", Float.class);

    public final NumberPath<Float> XPercentage = createNumber("XPercentage", Float.class);

    public final NumberPath<Float> YPercentage = createNumber("YPercentage", Float.class);

    public QMotherBoardTypeSlot(String variable) {
        super(MotherBoardTypeSlot.class, forVariable(variable));
    }

    public QMotherBoardTypeSlot(Path<? extends MotherBoardTypeSlot> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMotherBoardTypeSlot(PathMetadata metadata) {
        super(MotherBoardTypeSlot.class, metadata);
    }

}

