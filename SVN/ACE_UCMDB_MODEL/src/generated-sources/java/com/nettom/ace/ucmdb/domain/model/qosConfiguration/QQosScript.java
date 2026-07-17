package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QQosScript is a Querydsl query type for QosScript
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QQosScript extends EntityPathBase<QosScript> {

    private static final long serialVersionUID = -449464806L;

    public static final QQosScript qosScript = new QQosScript("qosScript");

    public final QQosConfigurationItem _super = new QQosConfigurationItem(this);

    public final StringPath commandLine = createString("commandLine");

    //inherited
    public final StringPath description = _super.description;

    public final StringPath dumpsScript = createString("dumpsScript");

    //inherited
    public final StringPath id = _super.id;

    //inherited
    public final DateTimePath<java.util.Date> insertDate = _super.insertDate;

    //inherited
    public final StringPath insertedBy = _super.insertedBy;

    //inherited
    public final StringPath interfaceId = _super.interfaceId;

    //inherited
    public final StringPath name = _super.name;

    //inherited
    public final StringPath neId = _super.neId;

    //inherited
    public final StringPath nepType = _super.nepType;

    //inherited
    public final DateTimePath<java.util.Date> updateDate = _super.updateDate;

    //inherited
    public final StringPath updatedBy = _super.updatedBy;

    //inherited
    public final StringPath versionId = _super.versionId;

    public QQosScript(String variable) {
        super(QosScript.class, forVariable(variable));
    }

    public QQosScript(Path<? extends QosScript> path) {
        super(path.getType(), path.getMetadata());
    }

    public QQosScript(PathMetadata metadata) {
        super(QosScript.class, metadata);
    }

}

