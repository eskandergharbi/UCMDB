package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QShelfType is a Querydsl query type for ShelfType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QShelfType extends EntityPathBase<ShelfType> {

    private static final long serialVersionUID = -909821656L;

    public static final QShelfType shelfType = new QShelfType("shelfType");

    public final StringPath cabinetTypeId = createString("cabinetTypeId");

    public final StringPath cabinetTypeShelfTypeId = createString("cabinetTypeShelfTypeId");

    public final StringPath caption = createString("caption");

    public final StringPath childType = createString("childType");

    public final NumberPath<Integer> fromRu = createNumber("fromRu", Integer.class);

    public final StringPath id = createString("id");

    public final BooleanPath isDefault = createBoolean("isDefault");

    public final BooleanPath isRemovable = createBoolean("isRemovable");

    public final NumberPath<Integer> maximumPerEquipment = createNumber("maximumPerEquipment", Integer.class);

    public final StringPath numberOfSlot = createString("numberOfSlot");

    public final StringPath shelfTypeCode = createString("shelfTypeCode");

    public final StringPath shelfTypeId = createString("shelfTypeId");

    public final StringPath shelfTypeRuId = createString("shelfTypeRuId");

    public final NumberPath<Integer> sizeInRu = createNumber("sizeInRu", Integer.class);

    public final NumberPath<Integer> slotStartingIndex = createNumber("slotStartingIndex", Integer.class);

    public final NumberPath<Integer> toRu = createNumber("toRu", Integer.class);

    public final BooleanPath vertical = createBoolean("vertical");

    public QShelfType(String variable) {
        super(ShelfType.class, forVariable(variable));
    }

    public QShelfType(Path<? extends ShelfType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QShelfType(PathMetadata metadata) {
        super(ShelfType.class, metadata);
    }

}

