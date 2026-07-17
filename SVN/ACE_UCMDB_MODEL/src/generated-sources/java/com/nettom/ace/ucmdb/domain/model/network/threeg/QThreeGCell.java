package com.nettom.ace.ucmdb.domain.model.network.threeg;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QThreeGCell is a Querydsl query type for ThreeGCell
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QThreeGCell extends EntityPathBase<ThreeGCell> {

    private static final long serialVersionUID = -2130267223L;

    public static final QThreeGCell threeGCell = new QThreeGCell("threeGCell");

    public final com.nettom.ace.ucmdb.domain.model.network.QCell _super = new com.nettom.ace.ucmdb.domain.model.network.QCell(this);

    public final StringPath allQoSResults = createString("allQoSResults");

    public final NumberPath<Float> avgCellTrput = createNumber("avgCellTrput", Float.class);

    //inherited
    public final EnumPath<com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology> cellTechnology = _super.cellTechnology;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final BooleanPath dtxEnabled = createBoolean("dtxEnabled");

    //inherited
    public final StringPath elementNodeId = _super.elementNodeId;

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath frequencyBand = createString("frequencyBand");

    public final BooleanPath hsupaEnabled = createBoolean("hsupaEnabled");

    //inherited
    public final StringPath id = _super.id;

    public final BooleanPath inNRA = createBoolean("inNRA");

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final NumberPath<Float> maxHsdpaTrput100 = createNumber("maxHsdpaTrput100", Float.class);

    public final NumberPath<Float> maxHsdpaTrput95 = createNumber("maxHsdpaTrput95", Float.class);

    public final NumberPath<Float> maxHsdpaTrput98 = createNumber("maxHsdpaTrput98", Float.class);

    public final NumberPath<Float> maxHsdpaUserPower = createNumber("maxHsdpaUserPower", Float.class);

    //inherited
    public final NumberPath<Long> maxNb2GCells = _super.maxNb2GCells;

    //inherited
    public final NumberPath<Long> maxNb3GCells = _super.maxNb3GCells;

    //inherited
    public final NumberPath<Long> maxNb4GCells = _super.maxNb4GCells;

    public final NumberPath<Long> maxNbHsdpsUsersPerTTI = createNumber("maxNbHsdpsUsersPerTTI", Long.class);

    //inherited
    public final NumberPath<Float> maxNeighborDist2G = _super.maxNeighborDist2G;

    //inherited
    public final NumberPath<Float> maxNeighborDist3G = _super.maxNeighborDist3G;

    //inherited
    public final NumberPath<Float> maxNeighborDist4G = _super.maxNeighborDist4G;

    public final NumberPath<Float> maxTransmissionPower = createNumber("maxTransmissionPower", Float.class);

    public final StringPath mimoConfiguration = createString("mimoConfiguration");

    public final BooleanPath mimoEnabled = createBoolean("mimoEnabled");

    public final StringPath name = createString("name");

    public final StringPath nameWithinParent = createString("nameWithinParent");

    public final NumberPath<Float> nbControlCE4ReverseLookup = createNumber("nbControlCE4ReverseLookup", Float.class);

    public final NumberPath<Float> nbErlangAverage = createNumber("nbErlangAverage", Float.class);

    public final NumberPath<Long> nbSimActiveHsdpaCodes100 = createNumber("nbSimActiveHsdpaCodes100", Long.class);

    public final NumberPath<Long> nbSimActiveHsdpaCodes95 = createNumber("nbSimActiveHsdpaCodes95", Long.class);

    public final NumberPath<Long> nbSimActiveHsdpaCodes98 = createNumber("nbSimActiveHsdpaCodes98", Long.class);

    public final NumberPath<Long> nbSimCsUsers100 = createNumber("nbSimCsUsers100", Long.class);

    public final NumberPath<Long> nbSimCsUsers95 = createNumber("nbSimCsUsers95", Long.class);

    public final NumberPath<Long> nbSimCsUsers98 = createNumber("nbSimCsUsers98", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers100 = createNumber("nbSimHsdpaUsers100", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers95 = createNumber("nbSimHsdpaUsers95", Long.class);

    public final NumberPath<Long> nbSimHsdpaUsers98 = createNumber("nbSimHsdpaUsers98", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers100 = createNumber("nbSimUmtsPsUsers100", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers95 = createNumber("nbSimUmtsPsUsers95", Long.class);

    public final NumberPath<Long> nbSimUmtsPsUsers98 = createNumber("nbSimUmtsPsUsers98", Long.class);

    public final NumberPath<Long> nbSimUsers100 = createNumber("nbSimUsers100", Long.class);

    public final NumberPath<Long> nbSimUsers95 = createNumber("nbSimUsers95", Long.class);

    public final NumberPath<Long> nbSimUsers98 = createNumber("nbSimUsers98", Long.class);

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeB = createString("nodeB");

    public final StringPath objectId = createString("objectId");

    public final StringPath oldLocationArea = createString("oldLocationArea");

    public final StringPath oldRoutingArea = createString("oldRoutingArea");

    public final NumberPath<Float> pagingCapacity = createNumber("pagingCapacity", Float.class);

    public final DateTimePath<java.time.LocalDateTime> provisionedDate = createDateTime("provisionedDate", java.time.LocalDateTime.class);

    public final NumberPath<Integer> pscrambcode = createNumber("pscrambcode", Integer.class);

    public final BooleanPath qam64Enabled = createBoolean("qam64Enabled");

    public final StringPath registrationArea = createString("registrationArea");

    public final StringPath serviceArea = createString("serviceArea");

    public final BooleanPath simulationStable = createBoolean("simulationStable");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final BooleanPath supportsHspda = createBoolean("supportsHspda");

    public final StringPath threeGLocationArea = createString("threeGLocationArea");

    public final StringPath threeGRoutingArea = createString("threeGRoutingArea");

    public QThreeGCell(String variable) {
        super(ThreeGCell.class, forVariable(variable));
    }

    public QThreeGCell(Path<? extends ThreeGCell> path) {
        super(path.getType(), path.getMetadata());
    }

    public QThreeGCell(PathMetadata metadata) {
        super(ThreeGCell.class, metadata);
    }

}

