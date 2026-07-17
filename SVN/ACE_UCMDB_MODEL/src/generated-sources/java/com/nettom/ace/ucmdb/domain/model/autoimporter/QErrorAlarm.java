package com.nettom.ace.ucmdb.domain.model.autoimporter;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QErrorAlarm is a Querydsl query type for ErrorAlarm
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QErrorAlarm extends EntityPathBase<ErrorAlarm> {

    private static final long serialVersionUID = 1224026415L;

    public static final QErrorAlarm errorAlarm = new QErrorAlarm("errorAlarm");

    public final StringPath additionalInfo = createString("additionalInfo");

    public final StringPath autoImporterReportId = createString("autoImporterReportId");

    public final StringPath category = createString("category");

    public final StringPath elementId = createString("elementId");

    public final StringPath elementName = createString("elementName");

    public final DateTimePath<java.util.Date> extractingDate = createDateTime("extractingDate", java.util.Date.class);

    public final StringPath id = createString("id");

    public final EnumPath<ImporterConnector> importerConnector = createEnum("importerConnector", ImporterConnector.class);

    public final EnumPath<com.nettom.ace.ucmdb.domain.model.autoimporter.report.ImporterReportCategory> importerReportCategory = createEnum("importerReportCategory", com.nettom.ace.ucmdb.domain.model.autoimporter.report.ImporterReportCategory.class);

    public final StringPath manufacturer = createString("manufacturer");

    public final StringPath message = createString("message");

    public final EnumPath<ErrorAlarm.ModificationType> modificationType = createEnum("modificationType", ErrorAlarm.ModificationType.class);

    public final StringPath neType = createString("neType");

    public final NumberPath<Integer> occurrenceNb = createNumber("occurrenceNb", Integer.class);

    public final DateTimePath<java.util.Date> ossExtractingDate = createDateTime("ossExtractingDate", java.util.Date.class);

    public final StringPath source = createString("source");

    public final DateTimePath<java.util.Date> time = createDateTime("time", java.util.Date.class);

    public final StringPath type = createString("type");

    public final StringPath unsuccessful = createString("unsuccessful");

    public QErrorAlarm(String variable) {
        super(ErrorAlarm.class, forVariable(variable));
    }

    public QErrorAlarm(Path<? extends ErrorAlarm> path) {
        super(path.getType(), path.getMetadata());
    }

    public QErrorAlarm(PathMetadata metadata) {
        super(ErrorAlarm.class, metadata);
    }

}

