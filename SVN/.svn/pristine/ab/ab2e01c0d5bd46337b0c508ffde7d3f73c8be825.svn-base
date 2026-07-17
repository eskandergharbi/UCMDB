package com.nettom.ace.ucmdb.dialect;

import java.io.Serializable;


import org.hibernate.boot.model.TypeContributions;
import org.hibernate.dialect.Oracle12cDialect;
import org.hibernate.dialect.function.SQLFunctionTemplate;
import org.hibernate.dialect.function.StandardSQLFunction;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.spatial.SpatialDialect;
import org.hibernate.spatial.SpatialFunction;
import org.hibernate.spatial.dialect.WithCustomJPAFilter;
import org.hibernate.spatial.dialect.oracle.OracleSpatial10gDialect;
import org.hibernate.type.StandardBasicTypes;

/**
 * 
 * @author majouz
 *
 */
public class CustomOracleSpatial12cDialect extends Oracle12cDialect implements SpatialDialect, WithCustomJPAFilter, Serializable{

    private static final long serialVersionUID = 1L;
    
    final OracleSpatial10gDialect spatialDialect;

    public CustomOracleSpatial12cDialect() {
        super();
        this.spatialDialect = new OracleSpatial10gDialect();
        
        registerFunction(
                "intersects",
                new SQLFunctionTemplate(
                    StandardBasicTypes.BOOLEAN,
                    "CASE WHEN SDO_RELATE(?1, ?2, 'MASK=ANYINTERACT') = 'TRUE' THEN 1 ELSE 0 END"
                )
            );
        
        
     // Aggregated bounding geometry
        registerFunction(
            "MDSYS.SDO_AGGR_MBR",
            // We never select this directly, only pass it to MIN/MAX_MBR_ORDINATE,
            // so the exact Java type is not very critical.
            new StandardSQLFunction("MDSYS.SDO_AGGR_MBR")
            // If GeometryType is annoying, you can use:
            // new StandardSQLFunction("MDSYS.SDO_AGGR_MBR", StandardBasicTypes.OBJECT)
        );

        // X-ordinate of global MBR
        registerFunction(
            "MDSYS.SDO_GEOM.SDO_MIN_MBR_ORDINATE",
            new StandardSQLFunction(
                "MDSYS.SDO_GEOM.SDO_MIN_MBR_ORDINATE",
                StandardBasicTypes.DOUBLE
            )
        );

        registerFunction(
            "MDSYS.SDO_GEOM.SDO_MAX_MBR_ORDINATE",
            new StandardSQLFunction(
                "MDSYS.SDO_GEOM.SDO_MAX_MBR_ORDINATE",
                StandardBasicTypes.DOUBLE
            )
        );

    }
    
    
    @Override
    public void contributeTypes(TypeContributions typeContributions, ServiceRegistry serviceRegistry) {
        super.contributeTypes(typeContributions, serviceRegistry);
        // delegate to OracleSpatial10gDialect so it can register geometry types
        spatialDialect.contributeTypes(typeContributions, serviceRegistry);
    }

   

	@Override
	public String getSpatialFilterExpression(String columnName) {
		return spatialDialect.getSpatialFilterExpression( columnName );
	}


	@Override
	public String getSpatialRelateSQL(String columnName, int spatialRelation) {
		return spatialDialect.getSpatialRelateSQL( columnName, spatialRelation );
	}

	@Override
	public String getSpatialAggregateSQL(String columnName, int aggregation) {
		return spatialDialect.getSpatialAggregateSQL( columnName, aggregation );
	}

	@Override
	public String getDWithinSQL(String columnName) {
		return spatialDialect.getDWithinSQL( columnName );
	}

	@Override
	public String getHavingSridSQL(String columnName) {
		return spatialDialect.getHavingSridSQL( columnName );
	}

	@Override
	public String getIsEmptySQL(String columnName, boolean isEmpty) {
		return spatialDialect.getIsEmptySQL( columnName, isEmpty );
	}

	@Override
	public boolean supportsFiltering() {
		return spatialDialect.supportsFiltering();
	}

	@Override
	public boolean supports(SpatialFunction function) {
		return spatialDialect.supports(function);
	}

	@Override
	public String filterExpression(String geometryParam, String filterParam) {
		return spatialDialect.filterExpression( geometryParam, filterParam );
	}

    
}
