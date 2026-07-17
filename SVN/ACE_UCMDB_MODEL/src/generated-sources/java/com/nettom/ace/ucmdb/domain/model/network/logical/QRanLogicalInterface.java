package com.nettom.ace.ucmdb.domain.model.network.logical;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRanLogicalInterface is a Querydsl query type for RanLogicalInterface
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRanLogicalInterface extends EntityPathBase<RanLogicalInterface> {

    private static final long serialVersionUID = -1366015933L;

    public static final QRanLogicalInterface ranLogicalInterface = new QRanLogicalInterface("ranLogicalInterface");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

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

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> rxbw = createNumber("rxbw", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology> technology = createEnum("technology", com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology.class);

    public final NumberPath<Integer> txbw = createNumber("txbw", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.InterfacesTypes> type = createEnum("type", com.nettom.ace.ucmdb.domain.model.InterfacesTypes.class);

    public final StringPath versionId = createString("versionId");

    public QRanLogicalInterface(String variable) {
        super(RanLogicalInterface.class, forVariable(variable));
    }

    public QRanLogicalInterface(Path<? extends RanLogicalInterface> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRanLogicalInterface(PathMetadata metadata) {
        super(RanLogicalInterface.class, metadata);
    }

}

