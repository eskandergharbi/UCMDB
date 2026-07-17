package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCoreelementType is a Querydsl query type for CoreelementType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCoreelementType extends EntityPathBase<CoreelementType> {

    private static final long serialVersionUID = -426320645L;

    public static final QCoreelementType coreelementType = new QCoreelementType("coreelementType");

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

    public QCoreelementType(String variable) {
        super(CoreelementType.class, forVariable(variable));
    }

    public QCoreelementType(Path<? extends CoreelementType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCoreelementType(PathMetadata metadata) {
        super(CoreelementType.class, metadata);
    }

}

