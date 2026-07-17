package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QFoCableToOspPathwayMapping is a Querydsl query type for FoCableToOspPathwayMapping
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QFoCableToOspPathwayMapping extends EntityPathBase<FoCableToOspPathwayMapping> {

    private static final long serialVersionUID = -122056276L;

    public static final QFoCableToOspPathwayMapping foCableToOspPathwayMapping = new QFoCableToOspPathwayMapping("foCableToOspPathwayMapping");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath foCable = createString("foCable");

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

    public QFoCableToOspPathwayMapping(String variable) {
        super(FoCableToOspPathwayMapping.class, forVariable(variable));
    }

    public QFoCableToOspPathwayMapping(Path<? extends FoCableToOspPathwayMapping> path) {
        super(path.getType(), path.getMetadata());
    }

    public QFoCableToOspPathwayMapping(PathMetadata metadata) {
        super(FoCableToOspPathwayMapping.class, metadata);
    }

}

