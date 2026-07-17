package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QEquipmentModel is a Querydsl query type for EquipmentModel
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QEquipmentModel extends EntityPathBase<EquipmentModel> {

    private static final long serialVersionUID = 1928443927L;

    public static final QEquipmentModel equipmentModel = new QEquipmentModel("equipmentModel");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final BooleanPath autoXpicInConectiveSlot = createBoolean("autoXpicInConectiveSlot");

    public final NumberPath<Integer> cabinetStartingIndex = createNumber("cabinetStartingIndex", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath displayName = createString("displayName");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final BooleanPath isEnabled = createBoolean("isEnabled");

    public final StringPath manufacturerName = createString("manufacturerName");

    public final NumberPath<Integer> nbCabinet = createNumber("nbCabinet", Integer.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeType = createString("nodeType");

    public final NumberPath<Integer> status = createNumber("status", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QEquipmentModel(String variable) {
        super(EquipmentModel.class, forVariable(variable));
    }

    public QEquipmentModel(Path<? extends EquipmentModel> path) {
        super(path.getType(), path.getMetadata());
    }

    public QEquipmentModel(PathMetadata metadata) {
        super(EquipmentModel.class, metadata);
    }

}

