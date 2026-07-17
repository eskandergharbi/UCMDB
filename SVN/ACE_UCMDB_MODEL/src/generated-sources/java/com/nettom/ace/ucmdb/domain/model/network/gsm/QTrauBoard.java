package com.nettom.ace.ucmdb.domain.model.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QTrauBoard is a Querydsl query type for TrauBoard
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QTrauBoard extends EntityPathBase<TrauBoard> {

    private static final long serialVersionUID = -713015776L;

    public static final QTrauBoard trauBoard = new QTrauBoard("trauBoard");

    public final NumberPath<Float> aMarginThreshold = createNumber("aMarginThreshold", Float.class);

    public final NumberPath<Long> aReqNbPcmChanBSFAlloc = createNumber("aReqNbPcmChanBSFAlloc", Long.class);

    public final NumberPath<Long> aReqNbPcmChanUsed = createNumber("aReqNbPcmChanUsed", Long.class);

    public final NumberPath<Float> aterCsMarginThreshold = createNumber("aterCsMarginThreshold", Float.class);

    public final NumberPath<Long> aterCsReqNbPcmChanBSFAlloc = createNumber("aterCsReqNbPcmChanBSFAlloc", Long.class);

    public final NumberPath<Long> aterCsReqNbPcmChanUsed = createNumber("aterCsReqNbPcmChanUsed", Long.class);

    public final StringPath bsc = createString("bsc");

    public final StringPath bscPiece = createString("bscPiece");

    public final StringPath elementNodeId = createString("elementNodeId");

    public final StringPath id = createString("id");

    public final StringPath msc = createString("msc");

    public final StringPath name = createString("name");

    public final StringPath nameWithinParent = createString("nameWithinParent");

    public final NumberPath<Long> nb16KbpsAterCsChan100 = createNumber("nb16KbpsAterCsChan100", Long.class);

    public final NumberPath<Long> nb16KbpsAterCsChan95 = createNumber("nb16KbpsAterCsChan95", Long.class);

    public final NumberPath<Long> nb16KbpsAterCsChan98 = createNumber("nb16KbpsAterCsChan98", Long.class);

    public final NumberPath<Long> nbAPcmChan100 = createNumber("nbAPcmChan100", Long.class);

    public final NumberPath<Long> nbAPcmChan95 = createNumber("nbAPcmChan95", Long.class);

    public final NumberPath<Long> nbAPcmChan98 = createNumber("nbAPcmChan98", Long.class);

    public final NumberPath<Long> nbDroppedCalls100 = createNumber("nbDroppedCalls100", Long.class);

    public final NumberPath<Long> nbDroppedCalls95 = createNumber("nbDroppedCalls95", Long.class);

    public final NumberPath<Long> nbDroppedCalls98 = createNumber("nbDroppedCalls98", Long.class);

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final StringPath trau = createString("trau");

    public final StringPath type = createString("type");

    public QTrauBoard(String variable) {
        super(TrauBoard.class, forVariable(variable));
    }

    public QTrauBoard(Path<? extends TrauBoard> path) {
        super(path.getType(), path.getMetadata());
    }

    public QTrauBoard(PathMetadata metadata) {
        super(TrauBoard.class, metadata);
    }

}

