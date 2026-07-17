package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QWdmType is a Querydsl query type for WdmType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QWdmType extends EntityPathBase<WdmType> {

    private static final long serialVersionUID = -1063779266L;

    public static final QWdmType wdmType = new QWdmType("wdmType");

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

    public QWdmType(String variable) {
        super(WdmType.class, forVariable(variable));
    }

    public QWdmType(Path<? extends WdmType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QWdmType(PathMetadata metadata) {
        super(WdmType.class, metadata);
    }

}

