package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QSmartExtensionType is a Querydsl query type for SmartExtensionType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QSmartExtensionType extends EntityPathBase<SmartExtensionType> {

    private static final long serialVersionUID = -1817908052L;

    public static final QSmartExtensionType smartExtensionType = new QSmartExtensionType("smartExtensionType");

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

    public QSmartExtensionType(String variable) {
        super(SmartExtensionType.class, forVariable(variable));
    }

    public QSmartExtensionType(Path<? extends SmartExtensionType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QSmartExtensionType(PathMetadata metadata) {
        super(SmartExtensionType.class, metadata);
    }

}

