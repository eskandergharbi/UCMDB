package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSRanControllerType is a Querydsl query type for SRanControllerType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSRanControllerType extends EntityPathBase<SRanControllerType> {

    private static final long serialVersionUID = -166106466L;

    public static final QSRanControllerType sRanControllerType = new QSRanControllerType("sRanControllerType");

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

    public QSRanControllerType(String variable) {
        super(SRanControllerType.class, forVariable(variable));
    }

    public QSRanControllerType(Path<? extends SRanControllerType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSRanControllerType(PathMetadata metadata) {
        super(SRanControllerType.class, metadata);
    }

}

