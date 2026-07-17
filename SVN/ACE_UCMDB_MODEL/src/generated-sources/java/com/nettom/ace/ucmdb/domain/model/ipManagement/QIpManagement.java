package com.nettom.ace.ucmdb.domain.model.ipManagement;

import static com.querydsl.core.types.PathMetadataFactory.*;

import com.querydsl.core.types.dsl.*;

import com.querydsl.core.types.PathMetadata;
import javax.annotation.Generated;
import com.querydsl.core.types.Path;


/**
 * QIpManagement is a Querydsl query type for IpManagement
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QIpManagement extends EntityPathBase<IpManagement> {

    private static final long serialVersionUID = -2000067865L;

    public static final QIpManagement ipManagement = new QIpManagement("ipManagement");

    public final com.nettom.ace.ucmdb.domain.model.QFollowed _super = new com.nettom.ace.ucmdb.domain.model.QFollowed(this);

    public final NumberPath<Integer> adslNumber = createNumber("adslNumber", Integer.class);

    public final StringPath assignedBy = createString("assignedBy");

    public final NumberPath<Integer> bandwidth = createNumber("bandwidth", Integer.class);

    public final EnumPath<BandwidthUnit> bandwidthUnit = createEnum("bandwidthUnit", BandwidthUnit.class);

    //inherited
    public final DateTimePath<java.time.LocalDateTime> changedate = _super.changedate;

    //inherited
    public final StringPath changedby = _super.changedby;

    public final StringPath customerAccountNo = createString("customerAccountNo");

    public final StringPath customerEmail = createString("customerEmail");

    public final StringPath customerName = createString("customerName");

    public final StringPath device = createString("device");

    //inherited
    public final StringPath externalCode = _super.externalCode;

    public final StringPath id = createString("id");

    public final NumberPath<Integer> innerVlan = createNumber("innerVlan", Integer.class);

    //inherited
    public final StringPath insertBy = _super.insertBy;

    //inherited
    public final DateTimePath<java.time.LocalDateTime> insertdate = _super.insertdate;

    public final StringPath interfaceType = createString("interfaceType");

    public final StringPath ip = createString("ip");

    public final EnumPath<IpType> ipType = createEnum("ipType", IpType.class);

    public final StringPath msanManagementIp = createString("msanManagementIp");

    public final StringPath msanName = createString("msanName");

    public final StringPath msanPort = createString("msanPort");

    //inherited
    public final StringPath netStatus = _super.netStatus;

    public final StringPath nodeDetails = createString("nodeDetails");

    public final StringPath remark1 = createString("remark1");

    public final StringPath remark2 = createString("remark2");

    public final StringPath serviceCategory = createString("serviceCategory");

    public final NumberPath<Integer> serviceVlan = createNumber("serviceVlan", Integer.class);

    public final StringPath siteId = createString("siteId");

    public final StringPath siteObjectId = createString("siteObjectId");

    //inherited
    public final StringPath subNetStatus = _super.subNetStatus;

    public final EnumPath<SubnetStatus> subnetStatus = createEnum("subnetStatus", SubnetStatus.class);

    public final DateTimePath<java.util.Date> updateDate = createDateTime("updateDate", java.util.Date.class);

    public QIpManagement(String variable) {
        super(IpManagement.class, forVariable(variable));
    }

    public QIpManagement(Path<? extends IpManagement> path) {
        super(path.getType(), path.getMetadata());
    }

    public QIpManagement(PathMetadata metadata) {
        super(IpManagement.class, metadata);
    }

}

