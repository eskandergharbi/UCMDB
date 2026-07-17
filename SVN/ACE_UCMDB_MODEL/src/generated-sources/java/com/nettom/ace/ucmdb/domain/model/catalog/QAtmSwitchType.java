package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAtmSwitchType is a Querydsl query type for AtmSwitchType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAtmSwitchType extends EntityPathBase<AtmSwitchType> {

    private static final long serialVersionUID = 661875052L;

    public static final QAtmSwitchType atmSwitchType = new QAtmSwitchType("atmSwitchType");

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

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QAtmSwitchType(String variable) {
        super(AtmSwitchType.class, forVariable(variable));
    }

    public QAtmSwitchType(Path<? extends AtmSwitchType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAtmSwitchType(PathMetadata metadata) {
        super(AtmSwitchType.class, metadata);
    }

}

