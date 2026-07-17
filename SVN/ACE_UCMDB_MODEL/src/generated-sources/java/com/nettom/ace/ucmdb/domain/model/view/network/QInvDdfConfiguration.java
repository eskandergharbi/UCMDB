package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDdfConfiguration is a Querydsl query type for InvDdfConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDdfConfiguration extends EntityPathBase<InvDdfConfiguration> {

    private static final long serialVersionUID = 1054050207L;

    public static final QInvDdfConfiguration invDdfConfiguration = new QInvDdfConfiguration("invDdfConfiguration");

    public final StringPath cabinetName = createString("cabinetName");

    public final NumberPath<Long> cabinetRowSize = createNumber("cabinetRowSize", Long.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath color = createString("color");

    public final NumberPath<Long> columnIndex = createNumber("columnIndex", Long.class);

    public final NumberPath<Long> columnSize = createNumber("columnSize", Long.class);

    public final StringPath connectedPortId = createString("connectedPortId");

    public final StringPath connectorType = createString("connectorType");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath magazineColumnSize = createString("magazineColumnSize");

    public final StringPath magazineId = createString("magazineId");

    public final StringPath magazineName = createString("magazineName");

    public final NumberPath<Long> magazineRowSize = createNumber("magazineRowSize", Long.class);

    public final StringPath magazineType = createString("magazineType");

    public final StringPath name = createString("name");

    public final StringPath neNodeType = createString("neNodeType");

    public final StringPath neObjectId = createString("neObjectId");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeInterface = createString("nodeInterface");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType> nodeType = createEnum("nodeType", com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType.class);

    public final StringPath objectId = createString("objectId");

    public final StringPath portId = createString("portId");

    public final StringPath portName = createString("portName");

    public final StringPath portType = createString("portType");

    public final NumberPath<Long> rowIndex = createNumber("rowIndex", Long.class);

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final NumberPath<Long> startColumnIndex = createNumber("startColumnIndex", Long.class);

    public final NumberPath<Long> startRowIndex = createNumber("startRowIndex", Long.class);

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvDdfConfiguration(String variable) {
        super(InvDdfConfiguration.class, forVariable(variable));
    }

    public QInvDdfConfiguration(Path<? extends InvDdfConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDdfConfiguration(PathMetadata metadata) {
        super(InvDdfConfiguration.class, metadata);
    }

}

