package com.nettom.ace.ucmdb.ua.action;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.kernel.useradmin.enumsynchronisation.DbEnumSync;
import com.mobinets.nep.kernel.useradmin.enumsynchronisation.EnumToSync;
import com.mobinets.nep.ua.db.databaseManager.DatabaseConfiguration;
import com.mobinets.nep.ua.db.databaseManager.DatabaseDefinition;
import com.mobinets.nep.ua.db.databaseManager.DatabaseManager;
import com.mobinets.nep.ua.db.databaseManager.FeatureDefinition;
import com.mobinets.nep.ua.db.databaseManager.SchemaDefinition;
import com.mobinets.toolbox.ua.ActionEnum;

@Configuration
public class UcmdbFeaturesDefinition implements HasLogger{

	static String actionInsert = "\"insert into UA_ACTION(ID,ACTION_NAME,GROUP_ID,ENABLE,INSERTDATE,CHANGEDATE) values (\\'\"+o.id()+\"\\' ,\\'\"+o.toString()+\"\\' , 'NEW_RELEASE', 1, SYSDATE, SYSDATE)\"";
	static String moduleActionInsert = "o.getActionModuleQuery(\"oracle\")";

	@Bean
	public UcmdbActionEnumValues UcmdbActionEnumValues() {
		return new UcmdbActionEnumValues();
	}

	@Bean
	public DatabaseConfiguration ucmdbUserAdminDbConfiguration(
			@Value("${ua.database.connection.username}") String username,
			@Value("${ua.database.connection.password}") String password,
			@Value("${ua.database.connection.driver_class}") String driverClass,
			@Value("${ua.database.connection.dialect}") String dialect,
			@Value("${ua.database.connection.url}") String url,
			@Value("${ua.database.connection.schema}") String databaseName) {

		DatabaseConfiguration dbConfiguration = new DatabaseConfiguration();
		dbConfiguration.setDataBaseName(databaseName);
		dbConfiguration.setUrl(url);
		dbConfiguration.setUsername(username);
		dbConfiguration.setPassword(password);
		dbConfiguration.setDriverClass(driverClass);
		dbConfiguration.setDialect(dialect);

		return dbConfiguration;
	}

	@Bean
	public SchemaDefinition ucmdbUserAdminSchemaDefinition() {
		SchemaDefinition schemaDefinition = new SchemaDefinition();
		schemaDefinition.setVersion(1);
		schemaDefinition.setLabel("");
		return schemaDefinition;
	}

	@Bean
	public DatabaseManager databaseInitializer(DatabaseDefinition ucmdbUserAdminDbDefinition) {
		DatabaseManager databaseManager = new DatabaseManager();
		databaseManager.setDatabases(Collections.singletonList(ucmdbUserAdminDbDefinition));
		databaseManager.initializeDataBases();
		return databaseManager;
	}

	@Bean
	public DatabaseDefinition ucmdbUserAdminDbDefinition(SchemaDefinition ucmdbUserAdminSchemaDefinition,
			DatabaseConfiguration ucmdbUserAdminDbConfiguration, FeatureDefinition ucmdbUaEnumsFeatureDefinition) {
        getLogger().info(" ucmdbUserAdminDbDefinition ...");
		DatabaseDefinition dbDefinition = new DatabaseDefinition();
		dbDefinition.setSchemaDefinition(ucmdbUserAdminSchemaDefinition);
		dbDefinition.setDatabaseConfiguration(ucmdbUserAdminDbConfiguration);
		dbDefinition.setFeatureDefinitions(Collections.singletonList(ucmdbUaEnumsFeatureDefinition));
		return dbDefinition;
	}

	@Bean
	public DbEnumSync dbEnumSynchro() {

		DbEnumSync dbEnumSync = new DbEnumSync();
		List<EnumToSync> enumsToSync = new ArrayList<>();

		EnumToSync actionEnumToSync = new EnumToSync();
		actionEnumToSync.setEnumClass(ActionEnum.class);
		actionEnumToSync.setInsertQueryFormat(actionInsert);
		enumsToSync.add(actionEnumToSync);

		EnumToSync moduleActionEnumToSync = new EnumToSync();
		moduleActionEnumToSync.setEnumClass(ActionEnum.class);
		moduleActionEnumToSync.setInsertQueryFormat(moduleActionInsert);
		enumsToSync.add(moduleActionEnumToSync);

		//dbEnumSync.setEnumsToSync(enumsToSync);
		return dbEnumSync;
	}

	@Bean
	public FeatureDefinition ucmdbUaEnumsFeatureDefinition(DbEnumSync dbEnumSynchro) {
		FeatureDefinition featureDefinition = new FeatureDefinition();
		featureDefinition.setDescription("Ucmdb actions enums update features integration");
		featureDefinition.setFeatureExecutor(dbEnumSynchro);
		return featureDefinition;
	}
}
