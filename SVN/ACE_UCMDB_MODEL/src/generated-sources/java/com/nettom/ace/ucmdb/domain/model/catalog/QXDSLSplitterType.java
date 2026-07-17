package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QXDSLSplitterType is a Querydsl query type for XDSLSplitterType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QXDSLSplitterType extends EntityPathBase<XDSLSplitterType> {

    private static final long serialVersionUID = 307493954L;

    public static final QXDSLSplitterType xDSLSplitterType = new QXDSLSplitterType("xDSLSplitterType");

    public final QNodeType _super = new QNodeType(this);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    public final StringPath manufacturerName = createString("manufacturerName");

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QXDSLSplitterType(String variable) {
        super(XDSLSplitterType.class, forVariable(variable));
    }

    public QXDSLSplitterType(Path<? extends XDSLSplitterType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QXDSLSplitterType(PathMetadata metadata) {
        super(XDSLSplitterType.class, metadata);
    }

}

