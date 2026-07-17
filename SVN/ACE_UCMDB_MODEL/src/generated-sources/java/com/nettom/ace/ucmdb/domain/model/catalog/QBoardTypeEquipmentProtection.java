package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardTypeEquipmentProtection is a Querydsl query type for BoardTypeEquipmentProtection
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardTypeEquipmentProtection extends EntityPathBase<BoardTypeEquipmentProtection> {

    private static final long serialVersionUID = 2020641923L;

    public static final QBoardTypeEquipmentProtection boardTypeEquipmentProtection = new QBoardTypeEquipmentProtection("boardTypeEquipmentProtection");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath catalogId = createString("catalogId");

    public final StringPath equipmentModel = createString("equipmentModel");

    public final StringPath id = createString("id");

    public QBoardTypeEquipmentProtection(String variable) {
        super(BoardTypeEquipmentProtection.class, forVariable(variable));
    }

    public QBoardTypeEquipmentProtection(Path<? extends BoardTypeEquipmentProtection> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardTypeEquipmentProtection(PathMetadata metadata) {
        super(BoardTypeEquipmentProtection.class, metadata);
    }

}

