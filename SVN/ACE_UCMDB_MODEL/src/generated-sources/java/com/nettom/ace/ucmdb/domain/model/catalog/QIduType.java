package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIduType is a Querydsl query type for IduType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIduType extends EntityPathBase<IduType> {

    private static final long serialVersionUID = -596540744L;

    public static final QIduType iduType = new QIduType("iduType");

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

    public QIduType(String variable) {
        super(IduType.class, forVariable(variable));
    }

    public QIduType(Path<? extends IduType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIduType(PathMetadata metadata) {
        super(IduType.class, metadata);
    }

}

