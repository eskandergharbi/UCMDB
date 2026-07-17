package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAdmType is a Querydsl query type for AdmType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAdmType extends EntityPathBase<AdmType> {

    private static final long serialVersionUID = 885976232L;

    public static final QAdmType admType = new QAdmType("admType");

    public final QNodeType _super = new QNodeType(this);

    public final BooleanPath aggregationCapability = createBoolean("aggregationCapability");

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

    public QAdmType(String variable) {
        super(AdmType.class, forVariable(variable));
    }

    public QAdmType(Path<? extends AdmType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAdmType(PathMetadata metadata) {
        super(AdmType.class, metadata);
    }

}

