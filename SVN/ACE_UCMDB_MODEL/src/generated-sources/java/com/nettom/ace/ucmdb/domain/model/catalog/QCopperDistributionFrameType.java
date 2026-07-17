package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QCopperDistributionFrameType is a Querydsl query type for CopperDistributionFrameType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QCopperDistributionFrameType extends EntityPathBase<CopperDistributionFrameType> {

    private static final long serialVersionUID = 795428910L;

    public static final QCopperDistributionFrameType copperDistributionFrameType = new QCopperDistributionFrameType("copperDistributionFrameType");

    public final QNodeType _super = new QNodeType(this);

    public final BooleanPath autoCreateBsw = createBoolean("autoCreateBsw");

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath name = createString("name");

    public final StringPath typeCategory = createString("typeCategory");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QCopperDistributionFrameType(String variable) {
        super(CopperDistributionFrameType.class, forVariable(variable));
    }

    public QCopperDistributionFrameType(Path<? extends CopperDistributionFrameType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QCopperDistributionFrameType(PathMetadata metadata) {
        super(CopperDistributionFrameType.class, metadata);
    }

}

