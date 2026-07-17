package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeGCarrier is a Querydsl query type for ThreeGCarrier
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeGCarrier extends EntityPathBase<ThreeGCarrier> {

    private static final long serialVersionUID = -462767279L;

    public static final QThreeGCarrier threeGCarrier = new QThreeGCarrier("threeGCarrier");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath cell = createString("cell");

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath codeType1 = createString("codeType1");

    public final StringPath codeType10 = createString("codeType10");

    public final StringPath codeType11 = createString("codeType11");

    public final StringPath codeType12 = createString("codeType12");

    public final StringPath codeType13 = createString("codeType13");

    public final StringPath codeType14 = createString("codeType14");

    public final StringPath codeType15 = createString("codeType15");

    public final StringPath codeType16 = createString("codeType16");

    public final StringPath codeType2 = createString("codeType2");

    public final StringPath codeType3 = createString("codeType3");

    public final StringPath codeType4 = createString("codeType4");

    public final StringPath codeType5 = createString("codeType5");

    public final StringPath codeType6 = createString("codeType6");

    public final StringPath codeType7 = createString("codeType7");

    public final StringPath codeType8 = createString("codeType8");

    public final StringPath codeType9 = createString("codeType9");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath objectId = createString("objectId");

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final BooleanPath supportsHsdpa = createBoolean("supportsHsdpa");

    public final NumberPath<Long> uarfcnDownlink = createNumber("uarfcnDownlink", Long.class);

    public final NumberPath<Long> uarfcnUplink = createNumber("uarfcnUplink", Long.class);

    public QThreeGCarrier(String variable) {
        super(ThreeGCarrier.class, forVariable(variable));
    }

    public QThreeGCarrier(Path<? extends ThreeGCarrier> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeGCarrier(PathMetadata metadata) {
        super(ThreeGCarrier.class, metadata);
    }

}

