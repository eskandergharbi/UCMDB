package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOntType is a Querydsl query type for OntType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOntType extends EntityPathBase<OntType> {

    private static final long serialVersionUID = 718882035L;

    public static final QOntType ontType = new QOntType("ontType");

    public final QNodeType _super = new QNodeType(this);

    public final StringPath category = createString("category");

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QOntType(String variable) {
        super(OntType.class, forVariable(variable));
    }

    public QOntType(Path<? extends OntType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOntType(PathMetadata metadata) {
        super(OntType.class, metadata);
    }

}

