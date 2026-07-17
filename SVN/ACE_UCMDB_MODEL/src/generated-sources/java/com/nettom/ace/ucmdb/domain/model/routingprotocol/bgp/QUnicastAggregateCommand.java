package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QUnicastAggregateCommand is a Querydsl query type for UnicastAggregateCommand
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QUnicastAggregateCommand extends EntityPathBase<UnicastAggregateCommand> {

    private static final long serialVersionUID = 867679521L;

    public static final QUnicastAggregateCommand unicastAggregateCommand = new QUnicastAggregateCommand("unicastAggregateCommand");

    public final BooleanPath asSetPathAttribute = createBoolean("asSetPathAttribute");

    public final BooleanPath attributePolicy = createBoolean("attributePolicy");

    public final StringPath attributePolicyRouteMap = createString("attributePolicyRouteMap");

    public final BooleanPath detailSuppressed = createBoolean("detailSuppressed");

    public final StringPath id = createString("id");

    public final StringPath ipAddress = createString("ipAddress");

    public final NumberPath<Integer> length = createNumber("length", Integer.class);

    public final StringPath mask = createString("mask");

    public final BooleanPath originPolicy = createBoolean("originPolicy");

    public final StringPath originPolicyRouteMap = createString("originPolicyRouteMap");

    public final BooleanPath suppressPolicy = createBoolean("suppressPolicy");

    public final StringPath suppressPolicyRouteMap = createString("suppressPolicyRouteMap");

    public final StringPath unicastInstanceId = createString("unicastInstanceId");

    public QUnicastAggregateCommand(String variable) {
        super(UnicastAggregateCommand.class, forVariable(variable));
    }

    public QUnicastAggregateCommand(Path<? extends UnicastAggregateCommand> path) {
        super(path.getType(), path.getMetadata());
    }

    public QUnicastAggregateCommand(PathMetadata metadata) {
        super(UnicastAggregateCommand.class, metadata);
    }

}

