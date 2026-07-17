package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNamingRules is a Querydsl query type for NamingRules
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNamingRules extends EntityPathBase<NamingRules> {

    private static final long serialVersionUID = -1983766456L;

    public static final QNamingRules namingRules = new QNamingRules("namingRules");

    public final NumberPath<Integer> counterLength = createNumber("counterLength", Integer.class);

    public final StringPath equipmentModel = createString("equipmentModel");

    public final StringPath id = createString("id");

    public final StringPath nameRule = createString("nameRule");

    public final EnumPath<UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", UserTypes.PossibleNodeType.class);

    public QNamingRules(String variable) {
        super(NamingRules.class, forVariable(variable));
    }

    public QNamingRules(Path<? extends NamingRules> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNamingRules(PathMetadata metadata) {
        super(NamingRules.class, metadata);
    }

}

