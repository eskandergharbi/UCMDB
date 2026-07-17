package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QExchange is a Querydsl query type for Exchange
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QExchange extends EntityPathBase<Exchange> {

    private static final long serialVersionUID = 1433139850L;

    public static final QExchange exchange = new QExchange("exchange");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath area = createString("area");

    public final NumberPath<Integer> capacity = createNumber("capacity", Integer.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath code = createString("code");

    public final StringPath code2 = createString("code2");

    public final StringPath company = createString("company");

    public final StringPath connectedExchanges = createString("connectedExchanges");

    public final StringPath division = createString("division");

    public final StringPath exchangeLocation = createString("exchangeLocation");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath featureType = createString("featureType");

    public final StringPath fromSubNo = createString("fromSubNo");

    public final StringPath g3eFid = createString("g3eFid");

    public final StringPath gdis = createString("gdis");

    public final StringPath gfname = createString("gfname");

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final DateTimePath<java.time.LocalDateTime> installationDate = createDateTime("installationDate", java.time.LocalDateTime.class);

    public final StringPath jobState = createString("jobState");

    public final StringPath motherExchange = createString("motherExchange");

    public final StringPath msan = createString("msan");

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath networkOrder = createString("networkOrder");

    public final StringPath note1 = createString("note1");

    public final StringPath note2 = createString("note2");

    public final StringPath note3 = createString("note3");

    public final StringPath note4 = createString("note4");

    public final StringPath note5 = createString("note5");

    public final StringPath region = createString("region");

    public final StringPath singleOrder = createString("singleOrder");

    public final StringPath site = createString("site");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath system = createString("system");

    public final StringPath toSubNo = createString("toSubNo");

    public final StringPath type = createString("type");

    public final StringPath versionId = createString("versionId");

    public final StringPath workArea = createString("workArea");

    public final StringPath zone = createString("zone");

    public QExchange(String variable) {
        super(Exchange.class, forVariable(variable));
    }

    public QExchange(Path<? extends Exchange> path) {
        super(path.getType(), path.getMetadata());
    }

    public QExchange(PathMetadata metadata) {
        super(Exchange.class, metadata);
    }

}

