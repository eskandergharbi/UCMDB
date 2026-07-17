package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathInits;


/**
 * QAntennaArmType is a Querydsl query type for AntennaArmType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennaArmType extends EntityPathBase<AntennaArmType> {

    private static final long serialVersionUID = 1118948577L;

    private static final PathInits INITS = PathInits.DIRECT2;

    public static final QAntennaArmType antennaArmType = new QAntennaArmType("antennaArmType");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QNodeType _super = new com.nettom.ace.ucmdb.domain.model.catalog.QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    public final com.nettom.ace.ucmdb.domain.model.catalog.QManufacturer manufacturer;

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QAntennaArmType(String variable) {
        this(AntennaArmType.class, forVariable(variable), INITS);
    }

    public QAntennaArmType(Path<? extends AntennaArmType> path) {
        this(path.getType(), path.getMetadata(), PathInits.getFor(path.getMetadata(), INITS));
    }

    public QAntennaArmType(PathMetadata metadata) {
        this(metadata, PathInits.getFor(metadata, INITS));
    }

    public QAntennaArmType(PathMetadata metadata, PathInits inits) {
        this(AntennaArmType.class, metadata, inits);
    }

    public QAntennaArmType(Class<? extends AntennaArmType> type, PathMetadata metadata, PathInits inits) {
        super(type, metadata, inits);
        this.manufacturer = inits.isInitialized("manufacturer") ? new com.nettom.ace.ucmdb.domain.model.catalog.QManufacturer(forProperty("manufacturer")) : null;
    }

}

