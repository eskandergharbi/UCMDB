package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvExchange is a Querydsl query type for InvExchange
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvExchange extends EntityPathBase<InvExchange> {

    private static final long serialVersionUID = 1220767141L;

    public static final QInvExchange invExchange = new QInvExchange("invExchange");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final StringPath area = createString("area");

    public final NumberPath<Integer> capacity = createNumber("capacity", Integer.class);

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath code = createString("code");

    public final StringPath code2 = createString("code2");

    public final StringPath company = createString("company");

    public final StringPath connectedExchanges = createString("connectedExchanges");

    public final StringPath division = createString("division");

    public final StringPath exchLoc = createString("exchLoc");

    public final StringPath exchRegion = createString("exchRegion");

    public final StringPath exchType = createString("exchType");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath featureType = createString("featureType");

    public final StringPath fromSubNo = createString("fromSubNo");

    public final StringPath g3eFid = createString("g3eFid");

    public final StringPath gdis = createString("gdis");

    public final StringPath gfname = createString("gfname");

    public final StringPath glat = createString("glat");

    public final StringPath glong = createString("glong");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final DateTimePath<java.time.LocalDateTime> installationDate = createDateTime("installationDate", java.time.LocalDateTime.class);

    public final StringPath jobState = createString("jobState");

    public final StringPath motherExc = createString("motherExc");

    public final StringPath name = createString("name");

    public final StringPath net = createString("net");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath note = createString("note");

    public final StringPath note2 = createString("note2");

    public final StringPath note3 = createString("note3");

    public final StringPath note4 = createString("note4");

    public final StringPath note5 = createString("note5");

    public final StringPath singord = createString("singord");

    public final StringPath siteId = createString("siteId");

    public final StringPath siteName = createString("siteName");

    public final StringPath siteObjectId = createString("siteObjectId");

    public final StringPath slmc = createString("slmc");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final StringPath system = createString("system");

    public final StringPath toSubNo = createString("toSubNo");

    public final StringPath versionId = createString("versionId");

    public final StringPath warea = createString("warea");

    public final StringPath zone = createString("zone");

    public QInvExchange(String variable) {
        super(InvExchange.class, forVariable(variable));
    }

    public QInvExchange(Path<? extends InvExchange> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvExchange(PathMetadata metadata) {
        super(InvExchange.class, metadata);
    }

}

