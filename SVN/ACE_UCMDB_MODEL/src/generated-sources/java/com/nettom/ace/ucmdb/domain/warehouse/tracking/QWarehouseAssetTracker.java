package com.nettom.ace.ucmdb.domain.warehouse.tracking;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QWarehouseAssetTracker is a Querydsl query type for WarehouseAssetTracker
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QWarehouseAssetTracker extends EntityPathBase<WarehouseAssetTracker> {

    private static final long serialVersionUID = -2134651679L;

    public static final QWarehouseAssetTracker warehouseAssetTracker = new QWarehouseAssetTracker("warehouseAssetTracker");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath assetType = createString("assetType");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final BooleanPath isBulkType = createBoolean("isBulkType");

    public final StringPath modelNumber = createString("modelNumber");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> quantity = createNumber("quantity", Integer.class);

    public final StringPath rfid = createString("rfid");

    public final StringPath serialNumber = createString("serialNumber");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath tag = createString("tag");

    public final DateTimePath<java.time.LocalDateTime> trackerDate = createDateTime("trackerDate", java.time.LocalDateTime.class);

    public final EnumPath<WareHouseAssetTrackerStatus> wareHouseAssetTrackerStatus = createEnum("wareHouseAssetTrackerStatus", WareHouseAssetTrackerStatus.class);

    public final StringPath warehouseDestinationId = createString("warehouseDestinationId");

    public final StringPath warehouseDestinationName = createString("warehouseDestinationName");

    public final StringPath warehouseSourceId = createString("warehouseSourceId");

    public final StringPath warehouseSourceName = createString("warehouseSourceName");

    public QWarehouseAssetTracker(String variable) {
        super(WarehouseAssetTracker.class, forVariable(variable));
    }

    public QWarehouseAssetTracker(Path<? extends WarehouseAssetTracker> path) {
        super(path.getType(), path.getMetadata());
    }

    public QWarehouseAssetTracker(PathMetadata metadata) {
        super(WarehouseAssetTracker.class, metadata);
    }

}

