package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QRouterType is a Querydsl query type for RouterType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QRouterType extends EntityPathBase<RouterType> {

    private static final long serialVersionUID = -1382193665L;

    public static final QRouterType routerType = new QRouterType("routerType");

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

    public QRouterType(String variable) {
        super(RouterType.class, forVariable(variable));
    }

    public QRouterType(Path<? extends RouterType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QRouterType(PathMetadata metadata) {
        super(RouterType.class, metadata);
    }

}

