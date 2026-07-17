package com.nettom.ace.ucmdb.domain.model.autoimporter;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QAutoImporterReport is a Querydsl query type for AutoImporterReport
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QAutoImporterReport extends EntityPathBase<AutoImporterReport> {

    private static final long serialVersionUID = -1805916037L;

    public static final QAutoImporterReport autoImporterReport = new QAutoImporterReport("autoImporterReport");

    public final StringPath fileName = createString("fileName");

    public final StringPath id = createString("id");

    public final DateTimePath<java.util.Date> reportDate = createDateTime("reportDate", java.util.Date.class);

    public final StringPath versionId = createString("versionId");

    public QAutoImporterReport(String variable) {
        super(AutoImporterReport.class, forVariable(variable));
    }

    public QAutoImporterReport(Path<? extends AutoImporterReport> path) {
        super(path.getType(), path.getMetadata());
    }

    public QAutoImporterReport(PathMetadata metadata) {
        super(AutoImporterReport.class, metadata);
    }

}

