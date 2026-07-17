package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QOpticalSplitterType is a Querydsl query type for OpticalSplitterType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QOpticalSplitterType extends EntityPathBase<OpticalSplitterType> {

    private static final long serialVersionUID = -1155541411L;

    public static final QOpticalSplitterType opticalSplitterType = new QOpticalSplitterType("opticalSplitterType");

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

    public QOpticalSplitterType(String variable) {
        super(OpticalSplitterType.class, forVariable(variable));
    }

    public QOpticalSplitterType(Path<? extends OpticalSplitterType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QOpticalSplitterType(PathMetadata metadata) {
        super(OpticalSplitterType.class, metadata);
    }

}

