package com.nettom.ace.ucmdb.domain.model.ddf;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMagazine is a Querydsl query type for Magazine
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMagazine extends EntityPathBase<Magazine> {

    private static final long serialVersionUID = -1107117885L;

    public static final QMagazine magazine = new QMagazine("magazine");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cabinet = createString("cabinet");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final NumberPath<Integer> columnSize = createNumber("columnSize", Integer.class);

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final EnumPath<Magazine.MagazineType> magazineType = createEnum("magazineType", Magazine.MagazineType.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final NumberPath<Integer> rowSize = createNumber("rowSize", Integer.class);

    public final NumberPath<Integer> startColumnIndex = createNumber("startColumnIndex", Integer.class);

    public final NumberPath<Integer> startRowIndex = createNumber("startRowIndex", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QMagazine(String variable) {
        super(Magazine.class, forVariable(variable));
    }

    public QMagazine(Path<? extends Magazine> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMagazine(PathMetadata metadata) {
        super(Magazine.class, metadata);
    }

}

