package com.nettom.ace.ucmdb.domain.model.network.zone;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAreaLevel is a Querydsl query type for AreaLevel
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAreaLevel extends EntityPathBase<AreaLevel> {

    private static final long serialVersionUID = 256938524L;

    public static final QAreaLevel areaLevel = new QAreaLevel("areaLevel");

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

    public final NumberPath<Integer> levelNumber = createNumber("levelNumber", Integer.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QAreaLevel(String variable) {
        super(AreaLevel.class, forVariable(variable));
    }

    public QAreaLevel(Path<? extends AreaLevel> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAreaLevel(PathMetadata metadata) {
        super(AreaLevel.class, metadata);
    }

}

