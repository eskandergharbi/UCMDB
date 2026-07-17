package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QEquipmentModelCabinetType is a Querydsl query type for EquipmentModelCabinetType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEquipmentModelCabinetType extends EntityPathBase<EquipmentModelCabinetType> {

    private static final long serialVersionUID = -1353759461L;

    public static final QEquipmentModelCabinetType equipmentModelCabinetType = new QEquipmentModelCabinetType("equipmentModelCabinetType");

    public final NumberPath<Integer> cabinetStartingIndex = createNumber("cabinetStartingIndex", Integer.class);

    public final StringPath cabinetTypeCode = createString("cabinetTypeCode");

    public final StringPath cabinetTypeId = createString("cabinetTypeId");

    public final NumberPath<Integer> cabinetVerticalOrientation = createNumber("cabinetVerticalOrientation", Integer.class);

    public final StringPath caption = createString("caption");

    public final StringPath catalogId = createString("catalogId");

    public final NumberPath<Integer> depth = createNumber("depth", Integer.class);

    public final StringPath displayName = createString("displayName");

    public final StringPath equipmentModelId = createString("equipmentModelId");

    public final NumberPath<Integer> height = createNumber("height", Integer.class);

    public final StringPath id = createString("id");

    public final BooleanPath isEnabled = createBoolean("isEnabled");

    public final StringPath manufacturer = createString("manufacturer");

    public final NumberPath<Integer> nbCabinet = createNumber("nbCabinet", Integer.class);

    public final StringPath nodeType = createString("nodeType");

    public final StringPath norm = createString("norm");

    public final NumberPath<Integer> numberRU = createNumber("numberRU", Integer.class);

    public final StringPath partNumber = createString("partNumber");

    public final NumberPath<Integer> realHeight = createNumber("realHeight", Integer.class);

    public final NumberPath<Integer> realWidth = createNumber("realWidth", Integer.class);

    public final NumberPath<Integer> space = createNumber("space", Integer.class);

    public final NumberPath<Integer> spaceAbove = createNumber("spaceAbove", Integer.class);

    public final NumberPath<Integer> startRuIndex = createNumber("startRuIndex", Integer.class);

    public final StringPath status = createString("status");

    public final NumberPath<Integer> width = createNumber("width", Integer.class);

    public QEquipmentModelCabinetType(String variable) {
        super(EquipmentModelCabinetType.class, forVariable(variable));
    }

    public QEquipmentModelCabinetType(Path<? extends EquipmentModelCabinetType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEquipmentModelCabinetType(PathMetadata metadata) {
        super(EquipmentModelCabinetType.class, metadata);
    }

}

