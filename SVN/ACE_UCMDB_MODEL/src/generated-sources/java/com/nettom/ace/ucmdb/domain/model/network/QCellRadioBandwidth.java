package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCellRadioBandwidth is a Querydsl query type for CellRadioBandwidth
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCellRadioBandwidth extends EntityPathBase<CellRadioBandwidth> {

    private static final long serialVersionUID = 122269855L;

    public static final QCellRadioBandwidth cellRadioBandwidth = new QCellRadioBandwidth("cellRadioBandwidth");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final EnumPath<CellRadioBandwidth.RadioBandType> bandType = createEnum("bandType", CellRadioBandwidth.RadioBandType.class);

    public final StringPath cell = createString("cell");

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

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath radioChannelBandwidth = createString("radioChannelBandwidth");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QCellRadioBandwidth(String variable) {
        super(CellRadioBandwidth.class, forVariable(variable));
    }

    public QCellRadioBandwidth(Path<? extends CellRadioBandwidth> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCellRadioBandwidth(PathMetadata metadata) {
        super(CellRadioBandwidth.class, metadata);
    }

}

