package com.nettom.ace.ucmdb.ui.explorer;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.geotools.data.DataStore;
import org.geotools.data.DataStoreFactorySpi;
import org.geotools.data.DefaultTransaction;
import org.geotools.data.FeatureWriter;
import org.geotools.data.Transaction;
import org.geotools.data.shapefile.ShapefileDataStoreFactory;
import org.geotools.feature.simple.SimpleFeatureTypeBuilder;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;

import com.nettom.ace.gis.support.geojson.Feature;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.io.WKTReader;
import com.vividsolutions.jts.io.ParseException;

/**
 * Tbah
 * Shapefile Generation Utility (GeoTools 12.0 + com.vividsolutions.jts)
 */
public abstract class ShapeFileUtils {

    /**
     * 
     * Converts a geometry from org.locationtech.jts to com.vividsolutions.jts
     */
    private static Geometry toVividGeometry(org.locationtech.jts.geom.Geometry locGeom) {
        try {
            return new WKTReader().read(locGeom.toText());
        } catch (ParseException e) {
            throw new RuntimeException("JTS conversion error", e);
        }
    }

    /**
     * Generates a Shapefile (ZIP) from a Feature collection
     * and uses WGS84 as the CRS
     */
    public static InputStream toInputStream(Collection<Feature> features, String baseName) {
        try {
            if (features == null || features.isEmpty()) {
                throw new IllegalArgumentException("Feature collection is empty");
            }

            List<Feature> featureList = new ArrayList<>(features);

            // Determination of geometric type
            Geometry firstGeom = toVividGeometry(featureList.get(0).getGeometry());
            Class<? extends Geometry> geomClass;
            if (firstGeom instanceof com.vividsolutions.jts.geom.Point) {
                geomClass = com.vividsolutions.jts.geom.Point.class;
            } else if (firstGeom instanceof com.vividsolutions.jts.geom.LineString) {
                geomClass = com.vividsolutions.jts.geom.LineString.class;
            } else if (firstGeom instanceof com.vividsolutions.jts.geom.Polygon) {
                geomClass = com.vividsolutions.jts.geom.Polygon.class;
            } else {
                throw new IllegalArgumentException("Unsupported geometry type: " + firstGeom.getClass());
            }

            // Schema Definition
            SimpleFeatureTypeBuilder typeBuilder = new SimpleFeatureTypeBuilder();
            typeBuilder.setName("ShapeFeature");
            typeBuilder.setCRS(org.geotools.referencing.crs.DefaultGeographicCRS.WGS84);
            typeBuilder.add("the_geom", geomClass);
            typeBuilder.add("id", String.class);
            SimpleFeatureType featureType = typeBuilder.buildFeatureType();

            //A unique temporary directory is created (will be deleted later)
            Path tempDir = Files.createTempDirectory("shp_export_");
            File shpFile = tempDir.resolve(baseName + ".shp").toFile();

            //Creation of the DataStore
            Map<String, Serializable> params = new HashMap<>();
            params.put("url", shpFile.toURI().toURL());
            params.put("create spatial index", Boolean.TRUE);

            DataStoreFactorySpi factory = new ShapefileDataStoreFactory();
            DataStore dataStore = factory.createDataStore(params);
            dataStore.createSchema(featureType);

            Transaction transaction = new DefaultTransaction("create");
            try (FeatureWriter<SimpleFeatureType, SimpleFeature> writer =
                         dataStore.getFeatureWriterAppend(dataStore.getTypeNames()[0], transaction)) {

                int i = 1;
                for (Feature feature : featureList) {
                    SimpleFeature simpleFeature = writer.next();
                    Geometry vividGeom = toVividGeometry(feature.getGeometry());
                    simpleFeature.setAttribute("the_geom", vividGeom);
                    simpleFeature.setAttribute("id", "F" + i++);
                    writer.write();
                }
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            } finally {
                transaction.close();
                dataStore.dispose();
            }

            // Directly in-memory compression
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            try (java.util.zip.ZipOutputStream zos = new java.util.zip.ZipOutputStream(baos)) {
                String[] exts = {".shp", ".shx", ".dbf", ".prj", ".fix"};
                for (String ext : exts) {
                    File f = tempDir.resolve(baseName + ext).toFile();
                    if (f.exists()) {
                        zos.putNextEntry(new java.util.zip.ZipEntry(f.getName()));
                        Files.copy(f.toPath(), zos);
                        zos.closeEntry();
                    }
                }
            }

            // Cleaning the temporary directory
            Files.walk(tempDir)
                .map(Path::toFile)
                .forEach(File::delete);

            return new ByteArrayInputStream(baos.toByteArray());

        } catch (Exception e) {
            throw new RuntimeException("Error generating shapefile", e);
        }
    }

}
