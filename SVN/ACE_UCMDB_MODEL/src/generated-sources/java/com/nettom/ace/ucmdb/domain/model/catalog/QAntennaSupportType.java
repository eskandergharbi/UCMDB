package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAntennaSupportType is a Querydsl query type for AntennaSupportType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAntennaSupportType extends EntityPathBase<AntennaSupportType> {

    private static final long serialVersionUID = -1117174526L;

    public static final QAntennaSupportType antennaSupportType = new QAntennaSupportType("antennaSupportType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QAntennaSupportType(String variable) {
        super(AntennaSupportType.class, forVariable(variable));
    }

    public QAntennaSupportType(Path<? extends AntennaSupportType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAntennaSupportType(PathMetadata metadata) {
        super(AntennaSupportType.class, metadata);
    }

}

