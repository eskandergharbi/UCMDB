package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QJumperType is a Querydsl query type for JumperType
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QJumperType extends EntityPathBase<JumperType> {

    private static final long serialVersionUID = 1917461265L;

    public static final QJumperType jumperType = new QJumperType("jumperType");

    public final QNodeType _super = new QNodeType(this);

    public final NumberPath<Float> connectorAttenuation = createNumber("connectorAttenuation", Float.class);

    //inherited
    public final StringPath defaultBoardType = _super.defaultBoardType;

    //inherited
    public final StringPath eqModelfamily = _super.eqModelfamily;

    public final StringPath id = createString("id");

    public final NumberPath<Float> length = createNumber("length", Float.class);

    //inherited
    public final StringPath manufacturerId = _super.manufacturerId;

    //inherited
    public final StringPath manufacturerName = _super.manufacturerName;

    public final StringPath model = createString("model");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath typeModel = _super.typeModel;

    public QJumperType(String variable) {
        super(JumperType.class, forVariable(variable));
    }

    public QJumperType(Path<? extends JumperType> path) {
        super(path.getType(), path.getMetadata());
    }

    public QJumperType(PathMetadata metadata) {
        super(JumperType.class, metadata);
    }

}

