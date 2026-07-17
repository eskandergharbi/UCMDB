package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QNodeInterfacesView is a Querydsl query type for NodeInterfacesView
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QNodeInterfacesView extends EntityPathBase<NodeInterfacesView> {

    private static final long serialVersionUID = 736901554L;

    public static final QNodeInterfacesView nodeInterfacesView = new QNodeInterfacesView("nodeInterfacesView");

    public final StringPath boardTypeCode = createString("boardTypeCode");

    public final StringPath id = createString("id");

    public final NumberPath<Integer> interfaceIndex = createNumber("interfaceIndex", Integer.class);

    public final StringPath interfaceName = createString("interfaceName");

    public final StringPath ipDataId = createString("ipDataId");

    public final StringPath nodeId = createString("nodeId");

    public final StringPath portCaption = createString("portCaption");

    public final StringPath versionId = createString("versionId");

    public QNodeInterfacesView(String variable) {
        super(NodeInterfacesView.class, forVariable(variable));
    }

    public QNodeInterfacesView(Path<? extends NodeInterfacesView> path) {
        super(path.getType(), path.getMetadata());
    }

    public QNodeInterfacesView(PathMetadata metadata) {
        super(NodeInterfacesView.class, metadata);
    }

}

