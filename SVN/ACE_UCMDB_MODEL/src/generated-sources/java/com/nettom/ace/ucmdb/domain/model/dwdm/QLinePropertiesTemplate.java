package com.nettom.ace.ucmdb.domain.model.dwdm;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLinePropertiesTemplate is a Querydsl query type for LinePropertiesTemplate
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLinePropertiesTemplate extends EntityPathBase<LinePropertiesTemplate> {

    private static final long serialVersionUID = -1057564436L;

    public static final QLinePropertiesTemplate linePropertiesTemplate = new QLinePropertiesTemplate("linePropertiesTemplate");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath color = createString("color");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Integer> lineStroke = createNumber("lineStroke", Integer.class);

    public final NumberPath<Integer> linewidth = createNumber("linewidth", Integer.class);

    public final StringPath name = createString("name");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public QLinePropertiesTemplate(String variable) {
        super(LinePropertiesTemplate.class, forVariable(variable));
    }

    public QLinePropertiesTemplate(Path<? extends LinePropertiesTemplate> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLinePropertiesTemplate(PathMetadata metadata) {
        super(LinePropertiesTemplate.class, metadata);
    }

}

