package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvBoard is a Querydsl query type for InvBoard
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvBoard extends EntityPathBase<InvBoard> {

    private static final long serialVersionUID = 477740454L;

    public static final QInvBoard invBoard = new QInvBoard("invBoard");

    public final StringPath assetType = createString("assetType");

    public final StringPath boardCaption = createString("boardCaption");

    public final NumberPath<Integer> boardIndexOnSlot = createNumber("boardIndexOnSlot", Integer.class);

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath boardTypeId = createString("boardTypeId");

    public final NumberPath<Integer> cabinetIndex = createNumber("cabinetIndex", Integer.class);

    public final StringPath caption = createString("caption");

    public final StringPath description = createString("description");

    public final StringPath dumpsSerialNumber = createString("dumpsSerialNumber");

    public final StringPath farEndId = createString("farEndId");

    public final StringPath id = createString("id");

    public final NumberPath<Long> issueNumber = createNumber("issueNumber", Long.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath manufacturerDate = createString("manufacturerDate");

    public final StringPath model = createString("model");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath nodeIndex = createString("nodeIndex");

    public final StringPath nodeName = createString("nodeName");

    public final StringPath nodeType = createString("nodeType");

    public final StringPath objectId = createString("objectId");

    public final StringPath partNumber = createString("partNumber");

    public final StringPath protectionBoardId = createString("protectionBoardId");

    public final StringPath serialNumber = createString("serialNumber");

    public final NumberPath<Integer> shelfIndex = createNumber("shelfIndex", Integer.class);

    public final NumberPath<Integer> slotIndex = createNumber("slotIndex", Integer.class);

    public final BooleanPath supportPmp = createBoolean("supportPmp");

    public final StringPath terminalId = createString("terminalId");

    public final StringPath typeCategory = createString("typeCategory");

    public final StringPath versionId = createString("versionId");

    public final StringPath xpicBoardId = createString("xpicBoardId");

    public QInvBoard(String variable) {
        super(InvBoard.class, forVariable(variable));
    }

    public QInvBoard(Path<? extends InvBoard> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvBoard(PathMetadata metadata) {
        super(InvBoard.class, metadata);
    }

}

