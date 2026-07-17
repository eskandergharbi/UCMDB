package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QPgwType is a Querydsl query type for PgwType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QPgwType extends EntityPathBase<PgwType> {

    private static final long serialVersionUID = 1408752222L;

    public static final QPgwType pgwType = new QPgwType("pgwType");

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

    public final NumberPath<Integer> maxNbThroughput = createNumber("maxNbThroughput", Integer.class);

    public final StringPath name = createString("name");

    public final StringPath transmissionStandard = createString("transmissionStandard");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QPgwType(String variable) {
        super(PgwType.class, forVariable(variable));
    }

    public QPgwType(Path<? extends PgwType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QPgwType(PathMetadata metadata) {
        super(PgwType.class, metadata);
    }

}

