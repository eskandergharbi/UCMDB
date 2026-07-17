package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLogicalHop is a Querydsl query type for LogicalHop
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLogicalHop extends EntityPathBase<LogicalHop> {

    private static final long serialVersionUID = 1017596423L;

    public static final QLogicalHop logicalHop = new QLogicalHop("logicalHop");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final StringPath identifier = createString("identifier");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interface1Id = createString("interface1Id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit> interface1Type = createEnum("interface1Type", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit.class);

    public final StringPath interface2Id = createString("interface2Id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit> interface2Type = createEnum("interface2Type", com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit.class);

    public final StringPath logicalCircuitId = createString("logicalCircuitId");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath node1Id = createString("node1Id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> node1Type = createEnum("node1Type", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath node2Id = createString("node2Id");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> node2Type = createEnum("node2Type", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final NumberPath<Integer> sequence = createNumber("sequence", Integer.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath tribDetails = createString("tribDetails");

    public final StringPath versionId = createString("versionId");

    public QLogicalHop(String variable) {
        super(LogicalHop.class, forVariable(variable));
    }

    public QLogicalHop(Path<? extends LogicalHop> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLogicalHop(PathMetadata metadata) {
        super(LogicalHop.class, metadata);
    }

}

