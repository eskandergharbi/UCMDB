package com.nettom.ace.ucmdb.domain.model.network;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QLayer is a Querydsl query type for Layer
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QLayer extends EntityPathBase<Layer> {

    private static final long serialVersionUID = 967318090L;

    public static final QLayer layer = new QLayer("layer");

    public final NumberPath<java.math.BigDecimal> bitdepth = createNumber("bitdepth", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> cmethod = createNumber("cmethod", java.math.BigDecimal.class);

    public final StringPath cparams = createString("cparams");

    public final DatePath<java.util.Date> created = createDate("created", java.util.Date.class);

    public final StringPath createmethod = createString("createmethod");

    public final StringPath defcolconvtab = createString("defcolconvtab");

    public final StringPath defcoltab = createString("defcoltab");

    public final NumberPath<java.math.BigDecimal> deflen = createNumber("deflen", java.math.BigDecimal.class);

    public final StringPath defvalue = createString("defvalue");

    public final StringPath description = createString("description");

    public final NumberPath<java.math.BigDecimal> domainidx = createNumber("domainidx", java.math.BigDecimal.class);

    public final NumberPath<Double> dxpix = createNumber("dxpix", Double.class);

    public final NumberPath<Double> dypix = createNumber("dypix", Double.class);

    public final NumberPath<java.math.BigDecimal> factor = createNumber("factor", java.math.BigDecimal.class);

    public final StringPath id = createString("id");

    public final StringPath layername = createString("layername");

    public final EnumPath<Layer.LayerType> layerType = createEnum("layerType", Layer.LayerType.class);

    public final StringPath lversion = createString("lversion");

    public final NumberPath<Double> mbrxmax = createNumber("mbrxmax", Double.class);

    public final NumberPath<Double> mbrxmin = createNumber("mbrxmin", Double.class);

    public final NumberPath<Double> mbrymax = createNumber("mbrymax", Double.class);

    public final NumberPath<Double> mbrymin = createNumber("mbrymin", Double.class);

    public final DatePath<java.util.Date> modified = createDate("modified", java.util.Date.class);

    public final NumberPath<java.math.BigDecimal> nxblocks = createNumber("nxblocks", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> nxpixpb = createNumber("nxpixpb", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> nyblocks = createNumber("nyblocks", java.math.BigDecimal.class);

    public final NumberPath<java.math.BigDecimal> nypixpb = createNumber("nypixpb", java.math.BigDecimal.class);

    public final DatePath<java.util.Date> parent = createDate("parent", java.util.Date.class);

    public final NumberPath<java.math.BigDecimal> pixeltypeidx = createNumber("pixeltypeidx", java.math.BigDecimal.class);

    public final NumberPath<Double> rlevel = createNumber("rlevel", Double.class);

    public final StringPath special = createString("special");

    public final NumberPath<java.math.BigDecimal> unitidx = createNumber("unitidx", java.math.BigDecimal.class);

    public final NumberPath<Double> xmin = createNumber("xmin", Double.class);

    public final NumberPath<Double> ymin = createNumber("ymin", Double.class);

    public QLayer(String variable) {
        super(Layer.class, forVariable(variable));
    }

    public QLayer(Path<? extends Layer> path) {
        super(path.getType(), path.getMetadata());
    }

    public QLayer(PathMetadata metadata) {
        super(Layer.class, metadata);
    }

}

