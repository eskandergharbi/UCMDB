package com.nettom.ace.ucmdb.domain.model.catalog;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QBoardTypePort is a Querydsl query type for BoardTypePort
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QBoardTypePort extends EntityPathBase<BoardTypePort> {

    private static final long serialVersionUID = 564102789L;

    public static final QBoardTypePort boardTypePort = new QBoardTypePort("boardTypePort");

    public final StringPath activePortCaption = createString("activePortCaption");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final StringPath boardTypePortId = createString("boardTypePortId");

    public final NumberPath<Integer> channelNumber = createNumber("channelNumber", Integer.class);

    public final StringPath drawingIndex = createString("drawingIndex");

    public final BooleanPath hasFunctionnality = createBoolean("hasFunctionnality");

    public final StringPath heightPercentage = createString("heightPercentage");

    public final StringPath id = createString("id");

    public final StringPath portCaption = createString("portCaption");

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection> portFlowDirection = createEnum("portFlowDirection", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection.class);

    public final StringPath portFrequency = createString("portFrequency");

    public final NumberPath<Integer> portIndex = createNumber("portIndex", Integer.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortMeduimType> portMeduimType = createEnum("portMeduimType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortMeduimType.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType> portType = createEnum("portType", com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.class);

    public final StringPath technology = createString("technology");

    public final StringPath widthPercentage = createString("widthPercentage");

    public final StringPath XPercentage = createString("XPercentage");

    public final StringPath YPercentage = createString("YPercentage");

    public QBoardTypePort(String variable) {
        super(BoardTypePort.class, forVariable(variable));
    }

    public QBoardTypePort(Path<? extends BoardTypePort> path) {
        super(path.getType(), path.getMetadata());
    }

    public QBoardTypePort(PathMetadata metadata) {
        super(BoardTypePort.class, metadata);
    }

}

