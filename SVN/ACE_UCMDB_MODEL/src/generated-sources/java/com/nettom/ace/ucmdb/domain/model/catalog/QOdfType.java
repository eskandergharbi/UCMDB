package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOdfType is a Querydsl query type for OdfType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOdfType extends EntityPathBase<OdfType> {

    private static final long serialVersionUID = 419661231L;

    public static final QOdfType odfType = new QOdfType("odfType");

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

    public final StringPath typeCategory = createString("typeCategory");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QOdfType(String variable) {
        super(OdfType.class, forVariable(variable));
    }

    public QOdfType(Path<? extends OdfType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOdfType(PathMetadata metadata) {
        super(OdfType.class, metadata);
    }

}

