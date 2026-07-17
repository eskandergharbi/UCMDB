package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCopperCableToOspPathwayMapping is a Querydsl query type for CopperCableToOspPathwayMapping
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCopperCableToOspPathwayMapping extends EntityPathBase<CopperCableToOspPathwayMapping> {

    private static final long serialVersionUID = -873437060L;

    public static final QCopperCableToOspPathwayMapping copperCableToOspPathwayMapping = new QCopperCableToOspPathwayMapping("copperCableToOspPathwayMapping");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath copperCable = createString("copperCable");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> index = createNumber("index", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath ospPathway = createString("ospPathway");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QCopperCableToOspPathwayMapping(String variable) {
        super(CopperCableToOspPathwayMapping.class, forVariable(variable));
    }

    public QCopperCableToOspPathwayMapping(Path<? extends CopperCableToOspPathwayMapping> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCopperCableToOspPathwayMapping(PathMetadata metadata) {
        super(CopperCableToOspPathwayMapping.class, metadata);
    }

}

