package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpclkType is a Querydsl query type for IpclkType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpclkType extends EntityPathBase<IpclkType> {

    private static final long serialVersionUID = -727955175L;

    public static final QIpclkType ipclkType = new QIpclkType("ipclkType");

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

    public QIpclkType(String variable) {
        super(IpclkType.class, forVariable(variable));
    }

    public QIpclkType(Path<? extends IpclkType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpclkType(PathMetadata metadata) {
        super(IpclkType.class, metadata);
    }

}

