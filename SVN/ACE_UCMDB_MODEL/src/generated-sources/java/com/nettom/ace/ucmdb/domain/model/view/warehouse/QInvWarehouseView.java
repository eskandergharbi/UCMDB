package com.nettom.ace.ucmdb.domain.model.view.warehouse;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvWarehouseView is a Querydsl query type for InvWarehouseView
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvWarehouseView extends EntityPathBase<InvWarehouseView> {

    private static final long serialVersionUID = 336851204L;

    public static final QInvWarehouseView invWarehouseView = new QInvWarehouseView("invWarehouseView");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath address = createString("address");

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

    public final NumberPath<Double> latitude = createNumber("latitude", Double.class);

    public final NumberPath<Double> longitute = createNumber("longitute", Double.class);

    public final StringPath mainContact = createString("mainContact");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath phoneNumber = createString("phoneNumber");

    public final StringPath status = createString("status");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath warehouseId = createString("warehouseId");

    public final StringPath warehouseName = createString("warehouseName");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.warehouse.WarehouseType> warehouseType = createEnum("warehouseType", com.nettom.ace.ucmdb.domain.model.warehouse.WarehouseType.class);

    public final StringPath zoneId = createString("zoneId");

    public QInvWarehouseView(String variable) {
        super(InvWarehouseView.class, forVariable(variable));
    }

    public QInvWarehouseView(Path<? extends InvWarehouseView> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvWarehouseView(PathMetadata metadata) {
        super(InvWarehouseView.class, metadata);
    }

}

