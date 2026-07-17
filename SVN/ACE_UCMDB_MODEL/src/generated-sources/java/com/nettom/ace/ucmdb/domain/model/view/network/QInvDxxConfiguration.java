package com.nettom.ace.ucmdb.domain.model.view.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QInvDxxConfiguration is a Querydsl query type for InvDxxConfiguration
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QInvDxxConfiguration extends EntityPathBase<InvDxxConfiguration> {

    private static final long serialVersionUID = 630194657L;

    public static final QInvDxxConfiguration invDxxConfiguration = new QInvDxxConfiguration("invDxxConfiguration");

    public final DateTimePath<java.time.LocalDateTime> changedate = createDateTime("changedate", java.time.LocalDateTime.class);

    public final StringPath changedby = createString("changedby");

    public final StringPath id = createString("id");

    public final StringPath insertBy = createString("insertBy");

    public final DateTimePath<java.time.LocalDateTime> insertdate = createDateTime("insertdate", java.time.LocalDateTime.class);

    public final StringPath manufacturerName = createString("manufacturerName");

    public final StringPath name = createString("name");

    public final StringPath netStatusName = createString("netStatusName");

    public final StringPath objectId = createString("objectId");

    public final StringPath siteId = createString("siteId");

    public final NumberPath<Double> siteLat = createNumber("siteLat", Double.class);

    public final NumberPath<Double> siteLong = createNumber("siteLong", Double.class);

    public final StringPath trafficId = createString("trafficId");

    public final StringPath trafficName = createString("trafficName");

    public final StringPath ts0 = createString("ts0");

    public final StringPath ts1 = createString("ts1");

    public final StringPath ts10 = createString("ts10");

    public final StringPath ts11 = createString("ts11");

    public final StringPath ts12 = createString("ts12");

    public final StringPath ts13 = createString("ts13");

    public final StringPath ts14 = createString("ts14");

    public final StringPath ts15 = createString("ts15");

    public final StringPath ts16 = createString("ts16");

    public final StringPath ts17 = createString("ts17");

    public final StringPath ts18 = createString("ts18");

    public final StringPath ts19 = createString("ts19");

    public final StringPath ts2 = createString("ts2");

    public final StringPath ts20 = createString("ts20");

    public final StringPath ts21 = createString("ts21");

    public final StringPath ts22 = createString("ts22");

    public final StringPath ts23 = createString("ts23");

    public final StringPath ts24 = createString("ts24");

    public final StringPath ts25 = createString("ts25");

    public final StringPath ts26 = createString("ts26");

    public final StringPath ts27 = createString("ts27");

    public final StringPath ts28 = createString("ts28");

    public final StringPath ts29 = createString("ts29");

    public final StringPath ts3 = createString("ts3");

    public final StringPath ts30 = createString("ts30");

    public final StringPath ts31 = createString("ts31");

    public final StringPath ts4 = createString("ts4");

    public final StringPath ts5 = createString("ts5");

    public final StringPath ts6 = createString("ts6");

    public final StringPath ts7 = createString("ts7");

    public final StringPath ts8 = createString("ts8");

    public final StringPath ts9 = createString("ts9");

    public final StringPath typeName = createString("typeName");

    public final StringPath versionId = createString("versionId");

    public QInvDxxConfiguration(String variable) {
        super(InvDxxConfiguration.class, forVariable(variable));
    }

    public QInvDxxConfiguration(Path<? extends InvDxxConfiguration> path) {
        super(path.getType(), path.getMetadata());
    }

    public QInvDxxConfiguration(PathMetadata metadata) {
        super(InvDxxConfiguration.class, metadata);
    }

}

