package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QMultiTechnologyAccessType is a Querydsl query type for MultiTechnologyAccessType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QMultiTechnologyAccessType extends EntityPathBase<MultiTechnologyAccessType> {

    private static final long serialVersionUID = 1221415015L;

    public static final QMultiTechnologyAccessType multiTechnologyAccessType = new QMultiTechnologyAccessType("multiTechnologyAccessType");

    public final QNodeType _super = new QNodeType(this);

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

    public final StringPath typeCategory = createString("typeCategory");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QMultiTechnologyAccessType(String variable) {
        super(MultiTechnologyAccessType.class, forVariable(variable));
    }

    public QMultiTechnologyAccessType(Path<? extends MultiTechnologyAccessType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QMultiTechnologyAccessType(PathMetadata metadata) {
        super(MultiTechnologyAccessType.class, metadata);
    }

}

