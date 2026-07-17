package com.nettom.ace.ucmdb.domain.model;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNamingRuleCounterSize is a Querydsl query type for NamingRuleCounterSize
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNamingRuleCounterSize extends EntityPathBase<NamingRuleCounterSize> {

    private static final long serialVersionUID = 1208290706L;

    public static final QNamingRuleCounterSize namingRuleCounterSize = new QNamingRuleCounterSize("namingRuleCounterSize");

    public final NumberPath<Integer> counterSize = createNumber("counterSize", Integer.class);

    public final StringPath id = createString("id");

    public final EnumPath<UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", UserTypes.PossibleNodeType.class);

    public QNamingRuleCounterSize(String variable) {
        super(NamingRuleCounterSize.class, forVariable(variable));
    }

    public QNamingRuleCounterSize(Path<? extends NamingRuleCounterSize> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNamingRuleCounterSize(PathMetadata metadata) {
        super(NamingRuleCounterSize.class, metadata);
    }

}

