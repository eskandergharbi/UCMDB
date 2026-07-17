package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvTrauBoard is a Querydsl query type for InvTrauBoard
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvTrauBoard extends EntityPathBase<InvTrauBoard> {

    private static final long serialVersionUID = -159647547L;

    public static final QInvTrauBoard invTrauBoard = new QInvTrauBoard("invTrauBoard");

    public final NumberPath<Float> aMarginThreShold = createNumber("aMarginThreShold", Float.class);

    public final NumberPath<Long> aReqNbPcmChanBsfAlloc = createNumber("aReqNbPcmChanBsfAlloc", Long.class);

    public final NumberPath<Long> aReqNbPcmChanUsed = createNumber("aReqNbPcmChanUsed", Long.class);

    public final NumberPath<Float> aterCsMarginThreShold = createNumber("aterCsMarginThreShold", Float.class);

    public final NumberPath<Long> aterCsReqNbpCmChanBsFalloc = createNumber("aterCsReqNbpCmChanBsFalloc", Long.class);

    public final NumberPath<Long> aterCsReqNbpCmChanUsed = createNumber("aterCsReqNbpCmChanUsed", Long.class);

    public final StringPath bscId = createString("bscId");

    public final StringPath bscName = createString("bscName");

    public final StringPath bscPieceId = createString("bscPieceId");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath mscId = createString("mscId");

    public final StringPath name = createString("name");

    public final StringPath nameWithInParent = createString("nameWithInParent");

    public final NumberPath<Long> nb16KbPsAterCsChan100 = createNumber("nb16KbPsAterCsChan100", Long.class);

    public final NumberPath<Long> nb16KbPsAterCsChan95 = createNumber("nb16KbPsAterCsChan95", Long.class);

    public final NumberPath<Long> nb16KbPsAterCsChan98 = createNumber("nb16KbPsAterCsChan98", Long.class);

    public final NumberPath<Long> nbApcmChan100 = createNumber("nbApcmChan100", Long.class);

    public final NumberPath<Long> nbApcmChan95 = createNumber("nbApcmChan95", Long.class);

    public final NumberPath<Long> nbApcmChan98 = createNumber("nbApcmChan98", Long.class);

    public final NumberPath<Long> nbDropPedCalls100 = createNumber("nbDropPedCalls100", Long.class);

    public final NumberPath<Long> nbDropPedCalls95 = createNumber("nbDropPedCalls95", Long.class);

    public final NumberPath<Long> nbDropPedCalls98 = createNumber("nbDropPedCalls98", Long.class);

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath trauBoardTypeId = createString("trauBoardTypeId");

    public final StringPath trauId = createString("trauId");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvTrauBoard(String variable) {
        super(InvTrauBoard.class, forVariable(variable));
    }

    public QInvTrauBoard(Path<? extends InvTrauBoard> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvTrauBoard(PathMetadata metadata) {
        super(InvTrauBoard.class, metadata);
    }

}

