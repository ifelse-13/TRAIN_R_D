// ============================================================================
//
// Copyright (c) 2006-2015, Talend SA
//
// Ce code source a été automatiquement généré par_Talend Open Studio for Data Integration
// / Soumis à la Licence Apache, Version 2.0 (la "Licence") ;
// votre utilisation de ce fichier doit respecter les termes de la Licence.
// Vous pouvez obtenir une copie de la Licence sur
// http://www.apache.org/licenses/LICENSE-2.0
// 
// Sauf lorsqu'explicitement prévu par la loi en vigueur ou accepté par écrit, le logiciel
// distribué sous la Licence est distribué "TEL QUEL",
// SANS GARANTIE OU CONDITION D'AUCUNE SORTE, expresse ou implicite.
// Consultez la Licence pour connaître la terminologie spécifique régissant les autorisations et
// les limites prévues par la Licence.

package bi_next.copie_agenda_0_1;

import routines.Numeric;
import routines.DataOperation;
import routines.TalendDataGenerator;
import routines.TalendStringUtil;
import routines.TalendString;
import routines.Utils;
import routines.StringHandling;
import routines.Relational;
import routines.TalendDate;
import routines.Mathematical;
import routines.system.*;
import routines.system.api.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Comparator;

@SuppressWarnings("unused")

/**
 * Job: copie_agenda Purpose: <br>
 * Description: <br>
 * 
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status
 */
public class copie_agenda implements TalendJob {

	protected static void logIgnoredError(String message, Throwable cause) {
		System.err.println(message);
		if (cause != null) {
			cause.printStackTrace();
		}

	}

	public final Object obj = new Object();

	// for transmiting parameters purpose
	private Object valueObject = null;

	public Object getValueObject() {
		return this.valueObject;
	}

	public void setValueObject(Object valueObject) {
		this.valueObject = valueObject;
	}

	private final static String defaultCharset = java.nio.charset.Charset.defaultCharset().name();

	private final static String utf8Charset = "UTF-8";

	// contains type for every context property
	public class PropertiesWithType extends java.util.Properties {
		private static final long serialVersionUID = 1L;
		private java.util.Map<String, String> propertyTypes = new java.util.HashMap<>();

		public PropertiesWithType(java.util.Properties properties) {
			super(properties);
		}

		public PropertiesWithType() {
			super();
		}

		public void setContextType(String key, String type) {
			propertyTypes.put(key, type);
		}

		public String getContextType(String key) {
			return propertyTypes.get(key);
		}
	}

	// create and load default properties
	private java.util.Properties defaultProps = new java.util.Properties();

	// create application properties with default
	public class ContextProperties extends PropertiesWithType {

		private static final long serialVersionUID = 1L;

		public ContextProperties(java.util.Properties properties) {
			super(properties);
		}

		public ContextProperties() {
			super();
		}

		public void synchronizeContext() {

			if (file_in_client_id != null) {

				this.setProperty("file_in_client_id", file_in_client_id.toString());

			}

			if (file_in_google_drive != null) {

				this.setProperty("file_in_google_drive", file_in_google_drive.toString());

			}

			if (folder_archives_root != null) {

				this.setProperty("folder_archives_root", folder_archives_root.toString());

			}

			if (folder_in_root != null) {

				this.setProperty("folder_in_root", folder_in_root.toString());

			}

			if (folder_out_log_sequenceur != null) {

				this.setProperty("folder_out_log_sequenceur", folder_out_log_sequenceur.toString());

			}

			if (folder_out_root != null) {

				this.setProperty("folder_out_root", folder_out_root.toString());

			}

			if (script_python != null) {

				this.setProperty("script_python", script_python.toString());

			}

			if (MYSQL_ODS_AdditionalParams != null) {

				this.setProperty("MYSQL_ODS_AdditionalParams", MYSQL_ODS_AdditionalParams.toString());

			}

			if (MYSQL_ODS_Database != null) {

				this.setProperty("MYSQL_ODS_Database", MYSQL_ODS_Database.toString());

			}

			if (MYSQL_ODS_Login != null) {

				this.setProperty("MYSQL_ODS_Login", MYSQL_ODS_Login.toString());

			}

			if (MYSQL_ODS_Password != null) {

				this.setProperty("MYSQL_ODS_Password", MYSQL_ODS_Password.toString());

			}

			if (MYSQL_ODS_Port != null) {

				this.setProperty("MYSQL_ODS_Port", MYSQL_ODS_Port.toString());

			}

			if (MYSQL_ODS_Server != null) {

				this.setProperty("MYSQL_ODS_Server", MYSQL_ODS_Server.toString());

			}

			if (SERVICE_OPCON_accessToken != null) {

				this.setProperty("SERVICE_OPCON_accessToken", SERVICE_OPCON_accessToken.toString());

			}

			if (SERVICE_OPCON_applicationName != null) {

				this.setProperty("SERVICE_OPCON_applicationName", SERVICE_OPCON_applicationName.toString());

			}

			if (SERVICE_OPCON_clientId != null) {

				this.setProperty("SERVICE_OPCON_clientId", SERVICE_OPCON_clientId.toString());

			}

			if (SERVICE_OPCON_clientSecret != null) {

				this.setProperty("SERVICE_OPCON_clientSecret", SERVICE_OPCON_clientSecret.toString());

			}

			if (SERVICE_OPCON_clientSecretFile != null) {

				this.setProperty("SERVICE_OPCON_clientSecretFile", SERVICE_OPCON_clientSecretFile.toString());

			}

			if (SERVICE_OPCON_datastorePath != null) {

				this.setProperty("SERVICE_OPCON_datastorePath", SERVICE_OPCON_datastorePath.toString());

			}

			if (SERVICE_OPCON_proxyHost != null) {

				this.setProperty("SERVICE_OPCON_proxyHost", SERVICE_OPCON_proxyHost.toString());

			}

			if (SERVICE_OPCON_proxyPort != null) {

				this.setProperty("SERVICE_OPCON_proxyPort", SERVICE_OPCON_proxyPort.toString());

			}

			if (SERVICE_OPCON_readTimeout != null) {

				this.setProperty("SERVICE_OPCON_readTimeout", SERVICE_OPCON_readTimeout.toString());

			}

			if (SERVICE_OPCON_serviceAccountFile != null) {

				this.setProperty("SERVICE_OPCON_serviceAccountFile", SERVICE_OPCON_serviceAccountFile.toString());

			}

			if (SERVICE_OPCON_sslAlgorithm != null) {

				this.setProperty("SERVICE_OPCON_sslAlgorithm", SERVICE_OPCON_sslAlgorithm.toString());

			}

			if (SERVICE_OPCON_sslTrustStore != null) {

				this.setProperty("SERVICE_OPCON_sslTrustStore", SERVICE_OPCON_sslTrustStore.toString());

			}

			if (SERVICE_OPCON_sslTrustStorePassword != null) {

				this.setProperty("SERVICE_OPCON_sslTrustStorePassword", SERVICE_OPCON_sslTrustStorePassword.toString());

			}

			if (log_application != null) {

				this.setProperty("log_application", log_application.toString());

			}

			if (log_body != null) {

				this.setProperty("log_body", log_body.toString());

			}

			if (log_detail != null) {

				this.setProperty("log_detail", log_detail.toString());

			}

			if (log_filename_formation != null) {

				this.setProperty("log_filename_formation", log_filename_formation.toString());

			}

			if (log_hostname != null) {

				this.setProperty("log_hostname", log_hostname.toString());

			}

			if (log_id != null) {

				this.setProperty("log_id", log_id.toString());

			}

			if (log_message != null) {

				this.setProperty("log_message", log_message.toString());

			}

			if (log_projet != null) {

				this.setProperty("log_projet", log_projet.toString());

			}

			if (log_statut != null) {

				this.setProperty("log_statut", log_statut.toString());

			}

			if (log_type_trt != null) {

				this.setProperty("log_type_trt", log_type_trt.toString());

			}

			if (log_url != null) {

				this.setProperty("log_url", log_url.toString());

			}

		}

		// if the stored or passed value is "<TALEND_NULL>" string, it mean null
		public String getStringValue(String key) {
			String origin_value = this.getProperty(key);
			if (NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY.equals(origin_value)) {
				return null;
			}
			return origin_value;
		}

		public String file_in_client_id;

		public String getFile_in_client_id() {
			return this.file_in_client_id;
		}

		public String file_in_google_drive;

		public String getFile_in_google_drive() {
			return this.file_in_google_drive;
		}

		public String folder_archives_root;

		public String getFolder_archives_root() {
			return this.folder_archives_root;
		}

		public String folder_in_root;

		public String getFolder_in_root() {
			return this.folder_in_root;
		}

		public String folder_out_log_sequenceur;

		public String getFolder_out_log_sequenceur() {
			return this.folder_out_log_sequenceur;
		}

		public String folder_out_root;

		public String getFolder_out_root() {
			return this.folder_out_root;
		}

		public String script_python;

		public String getScript_python() {
			return this.script_python;
		}

		public String MYSQL_ODS_AdditionalParams;

		public String getMYSQL_ODS_AdditionalParams() {
			return this.MYSQL_ODS_AdditionalParams;
		}

		public String MYSQL_ODS_Database;

		public String getMYSQL_ODS_Database() {
			return this.MYSQL_ODS_Database;
		}

		public String MYSQL_ODS_Login;

		public String getMYSQL_ODS_Login() {
			return this.MYSQL_ODS_Login;
		}

		public java.lang.String MYSQL_ODS_Password;

		public java.lang.String getMYSQL_ODS_Password() {
			return this.MYSQL_ODS_Password;
		}

		public String MYSQL_ODS_Port;

		public String getMYSQL_ODS_Port() {
			return this.MYSQL_ODS_Port;
		}

		public String MYSQL_ODS_Server;

		public String getMYSQL_ODS_Server() {
			return this.MYSQL_ODS_Server;
		}

		public String SERVICE_OPCON_accessToken;

		public String getSERVICE_OPCON_accessToken() {
			return this.SERVICE_OPCON_accessToken;
		}

		public String SERVICE_OPCON_applicationName;

		public String getSERVICE_OPCON_applicationName() {
			return this.SERVICE_OPCON_applicationName;
		}

		public String SERVICE_OPCON_clientId;

		public String getSERVICE_OPCON_clientId() {
			return this.SERVICE_OPCON_clientId;
		}

		public java.lang.String SERVICE_OPCON_clientSecret;

		public java.lang.String getSERVICE_OPCON_clientSecret() {
			return this.SERVICE_OPCON_clientSecret;
		}

		public String SERVICE_OPCON_clientSecretFile;

		public String getSERVICE_OPCON_clientSecretFile() {
			return this.SERVICE_OPCON_clientSecretFile;
		}

		public String SERVICE_OPCON_datastorePath;

		public String getSERVICE_OPCON_datastorePath() {
			return this.SERVICE_OPCON_datastorePath;
		}

		public String SERVICE_OPCON_proxyHost;

		public String getSERVICE_OPCON_proxyHost() {
			return this.SERVICE_OPCON_proxyHost;
		}

		public Integer SERVICE_OPCON_proxyPort;

		public Integer getSERVICE_OPCON_proxyPort() {
			return this.SERVICE_OPCON_proxyPort;
		}

		public Integer SERVICE_OPCON_readTimeout;

		public Integer getSERVICE_OPCON_readTimeout() {
			return this.SERVICE_OPCON_readTimeout;
		}

		public String SERVICE_OPCON_serviceAccountFile;

		public String getSERVICE_OPCON_serviceAccountFile() {
			return this.SERVICE_OPCON_serviceAccountFile;
		}

		public String SERVICE_OPCON_sslAlgorithm;

		public String getSERVICE_OPCON_sslAlgorithm() {
			return this.SERVICE_OPCON_sslAlgorithm;
		}

		public String SERVICE_OPCON_sslTrustStore;

		public String getSERVICE_OPCON_sslTrustStore() {
			return this.SERVICE_OPCON_sslTrustStore;
		}

		public java.lang.String SERVICE_OPCON_sslTrustStorePassword;

		public java.lang.String getSERVICE_OPCON_sslTrustStorePassword() {
			return this.SERVICE_OPCON_sslTrustStorePassword;
		}

		public String log_application;

		public String getLog_application() {
			return this.log_application;
		}

		public String log_body;

		public String getLog_body() {
			return this.log_body;
		}

		public String log_detail;

		public String getLog_detail() {
			return this.log_detail;
		}

		public String log_filename_formation;

		public String getLog_filename_formation() {
			return this.log_filename_formation;
		}

		public String log_hostname;

		public String getLog_hostname() {
			return this.log_hostname;
		}

		public Integer log_id;

		public Integer getLog_id() {
			return this.log_id;
		}

		public String log_message;

		public String getLog_message() {
			return this.log_message;
		}

		public String log_projet;

		public String getLog_projet() {
			return this.log_projet;
		}

		public String log_statut;

		public String getLog_statut() {
			return this.log_statut;
		}

		public String log_type_trt;

		public String getLog_type_trt() {
			return this.log_type_trt;
		}

		public String log_url;

		public String getLog_url() {
			return this.log_url;
		}
	}

	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.

	public ContextProperties getContext() {
		return this.context;
	}

	private final String jobVersion = "0.1";
	private final String jobName = "copie_agenda";
	private final String projectName = "BI_NEXT";
	public Integer errorCode = null;
	private String currentComponent = "";

	private final java.util.Map<String, Object> globalMap = new java.util.HashMap<String, Object>();
	private final static java.util.Map<String, Object> junitGlobalMap = new java.util.HashMap<String, Object>();

	private final java.util.Map<String, Long> start_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Long> end_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Boolean> ok_Hash = new java.util.HashMap<String, Boolean>();
	public final java.util.List<String[]> globalBuffer = new java.util.ArrayList<String[]>();

	private RunStat runStat = new RunStat();

	// OSGi DataSource
	private final static String KEY_DB_DATASOURCES = "KEY_DB_DATASOURCES";

	private final static String KEY_DB_DATASOURCES_RAW = "KEY_DB_DATASOURCES_RAW";

	public void setDataSources(java.util.Map<String, javax.sql.DataSource> dataSources) {
		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		for (java.util.Map.Entry<String, javax.sql.DataSource> dataSourceEntry : dataSources.entrySet()) {
			talendDataSources.put(dataSourceEntry.getKey(),
					new routines.system.TalendDataSource(dataSourceEntry.getValue()));
		}
		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	public void setDataSourceReferences(List serviceReferences) throws Exception {

		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		java.util.Map<String, javax.sql.DataSource> dataSources = new java.util.HashMap<String, javax.sql.DataSource>();

		for (java.util.Map.Entry<String, javax.sql.DataSource> entry : BundleUtils
				.getServices(serviceReferences, javax.sql.DataSource.class).entrySet()) {
			dataSources.put(entry.getKey(), entry.getValue());
			talendDataSources.put(entry.getKey(), new routines.system.TalendDataSource(entry.getValue()));
		}

		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	private final java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
	private final java.io.PrintStream errorMessagePS = new java.io.PrintStream(new java.io.BufferedOutputStream(baos));

	public String getExceptionStackTrace() {
		if ("failure".equals(this.getStatus())) {
			errorMessagePS.flush();
			return baos.toString();
		}
		return null;
	}

	private Exception exception;

	public Exception getException() {
		if ("failure".equals(this.getStatus())) {
			return this.exception;
		}
		return null;
	}

	private class TalendException extends Exception {

		private static final long serialVersionUID = 1L;

		private java.util.Map<String, Object> globalMap = null;
		private Exception e = null;
		private String currentComponent = null;
		private String virtualComponentName = null;

		public void setVirtualComponentName(String virtualComponentName) {
			this.virtualComponentName = virtualComponentName;
		}

		private TalendException(Exception e, String errorComponent, final java.util.Map<String, Object> globalMap) {
			this.currentComponent = errorComponent;
			this.globalMap = globalMap;
			this.e = e;
		}

		public Exception getException() {
			return this.e;
		}

		public String getCurrentComponent() {
			return this.currentComponent;
		}

		public String getExceptionCauseMessage(Exception e) {
			Throwable cause = e;
			String message = null;
			int i = 10;
			while (null != cause && 0 < i--) {
				message = cause.getMessage();
				if (null == message) {
					cause = cause.getCause();
				} else {
					break;
				}
			}
			if (null == message) {
				message = e.getClass().getName();
			}
			return message;
		}

		@Override
		public void printStackTrace() {
			if (!(e instanceof TalendException || e instanceof TDieException)) {
				if (virtualComponentName != null && currentComponent.indexOf(virtualComponentName + "_") == 0) {
					globalMap.put(virtualComponentName + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				}
				globalMap.put(currentComponent + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				System.err.println("Exception in component " + currentComponent + " (" + jobName + ")");
			}
			if (!(e instanceof TDieException)) {
				if (e instanceof TalendException) {
					e.printStackTrace();
				} else {
					e.printStackTrace();
					e.printStackTrace(errorMessagePS);
					copie_agenda.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(copie_agenda.this, new Object[] { e, currentComponent, globalMap });
							break;
						}
					}

					if (!(e instanceof TDieException)) {
					}
				} catch (Exception e) {
					this.e.printStackTrace();
				}
			}
		}
	}

	public void tBufferInput_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_6_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tReplaceList_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_8_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileOutputDelimited_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tCreateTemporaryFile_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tCreateTemporaryFile_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_3_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFlowToIterate_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_2_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tNormalize_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_5_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileOutputDelimited_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_4_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tNormalize_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_4_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tBufferOutput_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_7_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tHash_out_remplacement_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tCreateTemporaryFile_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputDelimited_2_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputDelimited_4_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputDelimited_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputDelimited_5_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public static class row5Struct implements routines.system.IPersistableComparableLookupRow<row5Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String ID_NAME;

		public String getID_NAME() {
			return this.ID_NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		public Integer rowNumber;

		public Integer getRowNumber() {
			return this.rowNumber;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.rowNumber == null) ? 0 : this.rowNumber.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row5Struct other = (row5Struct) obj;

			if (this.rowNumber == null) {
				if (other.rowNumber != null)
					return false;

			} else if (!this.rowNumber.equals(other.rowNumber))

				return false;

			return true;
		}

		public void copyDataTo(row5Struct other) {

			other.ID_NAME = this.ID_NAME;
			other.ligne = this.ligne;
			other.rowNumber = this.rowNumber;

		}

		public void copyKeysDataTo(row5Struct other) {

			other.rowNumber = this.rowNumber;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.rowNumber, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.rowNumber, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.ID_NAME = readString(dis, ois);

				this.ligne = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.ID_NAME = readString(dis, objectIn);

				this.ligne = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				writeString(this.ID_NAME, dos, oos);

				writeString(this.ligne, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				writeString(this.ID_NAME, dos, objectOut);

				writeString(this.ligne, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_NAME=" + ID_NAME);
			sb.append(",ligne=" + ligne);
			sb.append(",rowNumber=" + String.valueOf(rowNumber));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row5Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.rowNumber, other.rowNumber);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tBufferInput_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tBufferInput_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row5Struct row5 = new row5Struct();

				/**
				 * [tAdvancedHash_row5 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row5", false);
				start_Hash.put("tAdvancedHash_row5", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row5";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row5");
				}

				int tos_count_tAdvancedHash_row5 = 0;

				// connection name:row5
				// source node:tBufferInput_1 - inputs:(after_tFileInputDelimited_4)
				// outputs:(row5,row5) | target node:tAdvancedHash_row5 - inputs:(row5)
				// outputs:()
				// linked node: tMap_6 - inputs:(row5,row4) outputs:(out_planning)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row5 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.UNIQUE_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row5Struct> tHash_Lookup_row5 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row5Struct>getLookup(matchingModeEnum_row5);

				globalMap.put("tHash_Lookup_row5", tHash_Lookup_row5);

				/**
				 * [tAdvancedHash_row5 begin ] stop
				 */

				/**
				 * [tBufferInput_1 begin ] start
				 */

				ok_Hash.put("tBufferInput_1", false);
				start_Hash.put("tBufferInput_1", System.currentTimeMillis());

				currentComponent = "tBufferInput_1";

				int tos_count_tBufferInput_1 = 0;

				int nb_line_tBufferInput_1 = 0;

				String[] row_tBufferInput_1 = new String[3];
				for (int n = 0; n < globalBuffer.size(); n++) {
					row_tBufferInput_1 = (String[]) globalBuffer.get(n);
					if (0 < row_tBufferInput_1.length) {

						row5.ID_NAME = row_tBufferInput_1[0];

					}

					else {
						row5.ID_NAME = null;
					}
					if (1 < row_tBufferInput_1.length) {

						row5.ligne = row_tBufferInput_1[1];

					}

					else {
						row5.ligne = null;
					}
					if (2 < row_tBufferInput_1.length) {

						row5.rowNumber = ParserUtils.parseTo_Integer(row_tBufferInput_1[2]);

					}

					/**
					 * [tBufferInput_1 begin ] stop
					 */

					/**
					 * [tBufferInput_1 main ] start
					 */

					currentComponent = "tBufferInput_1";

					tos_count_tBufferInput_1++;

					/**
					 * [tBufferInput_1 main ] stop
					 */

					/**
					 * [tBufferInput_1 process_data_begin ] start
					 */

					currentComponent = "tBufferInput_1";

					/**
					 * [tBufferInput_1 process_data_begin ] stop
					 */

					/**
					 * [tAdvancedHash_row5 main ] start
					 */

					currentComponent = "tAdvancedHash_row5";

					if (execStat) {
						runStat.updateStatOnConnection(iterateId, 1, 1

								, "row5"

						);
					}

					row5Struct row5_HashRow = new row5Struct();

					row5_HashRow.ID_NAME = row5.ID_NAME;

					row5_HashRow.ligne = row5.ligne;

					row5_HashRow.rowNumber = row5.rowNumber;

					tHash_Lookup_row5.put(row5_HashRow);

					tos_count_tAdvancedHash_row5++;

					/**
					 * [tAdvancedHash_row5 main ] stop
					 */

					/**
					 * [tAdvancedHash_row5 process_data_begin ] start
					 */

					currentComponent = "tAdvancedHash_row5";

					/**
					 * [tAdvancedHash_row5 process_data_begin ] stop
					 */

					/**
					 * [tAdvancedHash_row5 process_data_end ] start
					 */

					currentComponent = "tAdvancedHash_row5";

					/**
					 * [tAdvancedHash_row5 process_data_end ] stop
					 */

					/**
					 * [tBufferInput_1 process_data_end ] start
					 */

					currentComponent = "tBufferInput_1";

					/**
					 * [tBufferInput_1 process_data_end ] stop
					 */

					/**
					 * [tBufferInput_1 end ] start
					 */

					currentComponent = "tBufferInput_1";

					nb_line_tBufferInput_1++;
				}
				globalMap.put("tBufferInput_1_NB_LINE", nb_line_tBufferInput_1);

				ok_Hash.put("tBufferInput_1", true);
				end_Hash.put("tBufferInput_1", System.currentTimeMillis());

				/**
				 * [tBufferInput_1 end ] stop
				 */

				/**
				 * [tAdvancedHash_row5 end ] start
				 */

				currentComponent = "tAdvancedHash_row5";

				tHash_Lookup_row5.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row5");
				}

				ok_Hash.put("tAdvancedHash_row5", true);
				end_Hash.put("tAdvancedHash_row5", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row5 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tBufferInput_1 finally ] start
				 */

				currentComponent = "tBufferInput_1";

				/**
				 * [tBufferInput_1 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row5 finally ] start
				 */

				currentComponent = "tAdvancedHash_row5";

				/**
				 * [tAdvancedHash_row5 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tBufferInput_1_SUBPROCESS_STATE", 1);
	}

	public void tCreateTemporaryFile_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tCreateTemporaryFile_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				/**
				 * [tCreateTemporaryFile_1 begin ] start
				 */

				ok_Hash.put("tCreateTemporaryFile_1", false);
				start_Hash.put("tCreateTemporaryFile_1", System.currentTimeMillis());

				currentComponent = "tCreateTemporaryFile_1";

				int tos_count_tCreateTemporaryFile_1 = 0;

				java.io.File dir_tCreateTemporaryFile_1 = new java.io.File(
						"C:/Users/ntouman/Documents/PROJET BI INTERNE");
				dir_tCreateTemporaryFile_1.mkdirs();
				java.io.File file_tCreateTemporaryFile_1;
				String name_tCreateTemporaryFile_1 = "talend_";
				String suffix_tCreateTemporaryFile_1 = ("".equals("tmp")) ? null : "." + "tmp".replaceAll("\\.", "");
				file_tCreateTemporaryFile_1 = java.io.File.createTempFile(name_tCreateTemporaryFile_1,
						suffix_tCreateTemporaryFile_1, dir_tCreateTemporaryFile_1);

				if (true || file_tCreateTemporaryFile_1.createNewFile()) {
					file_tCreateTemporaryFile_1.deleteOnExit();
				}
				globalMap.put("tCreateTemporaryFile_1_FILEPATH", file_tCreateTemporaryFile_1.getCanonicalPath());

				/**
				 * [tCreateTemporaryFile_1 begin ] stop
				 */

				/**
				 * [tCreateTemporaryFile_1 main ] start
				 */

				currentComponent = "tCreateTemporaryFile_1";

				tos_count_tCreateTemporaryFile_1++;

				/**
				 * [tCreateTemporaryFile_1 main ] stop
				 */

				/**
				 * [tCreateTemporaryFile_1 process_data_begin ] start
				 */

				currentComponent = "tCreateTemporaryFile_1";

				/**
				 * [tCreateTemporaryFile_1 process_data_begin ] stop
				 */

				/**
				 * [tCreateTemporaryFile_1 process_data_end ] start
				 */

				currentComponent = "tCreateTemporaryFile_1";

				/**
				 * [tCreateTemporaryFile_1 process_data_end ] stop
				 */

				/**
				 * [tCreateTemporaryFile_1 end ] start
				 */

				currentComponent = "tCreateTemporaryFile_1";

				ok_Hash.put("tCreateTemporaryFile_1", true);
				end_Hash.put("tCreateTemporaryFile_1", System.currentTimeMillis());

				/**
				 * [tCreateTemporaryFile_1 end ] stop
				 */
			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tCreateTemporaryFile_1:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk6", 0, "ok");
			}

			tFileInputDelimited_2Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tCreateTemporaryFile_1 finally ] start
				 */

				currentComponent = "tCreateTemporaryFile_1";

				/**
				 * [tCreateTemporaryFile_1 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tCreateTemporaryFile_1_SUBPROCESS_STATE", 1);
	}

	public static class out_row_numb_ligneStruct implements routines.system.IPersistableRow<out_row_numb_ligneStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public Integer ID;

		public Integer getID() {
			return this.ID;
		}

		public String NAME;

		public String getNAME() {
			return this.NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		public int rowNumber;

		public int getRowNumber() {
			return this.rowNumber;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

				// int

				dos.writeInt(this.rowNumber);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

				// int

				dos.writeInt(this.rowNumber);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID=" + String.valueOf(ID));
			sb.append(",NAME=" + NAME);
			sb.append(",ligne=" + ligne);
			sb.append(",rowNumber=" + String.valueOf(rowNumber));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_row_numb_ligneStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row3Struct implements routines.system.IPersistableRow<row3Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public Integer ID;

		public Integer getID() {
			return this.ID;
		}

		public String NAME;

		public String getNAME() {
			return this.NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID=" + String.valueOf(ID));
			sb.append(",NAME=" + NAME);
			sb.append(",ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row3Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class out_ligneStruct implements routines.system.IPersistableRow<out_ligneStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public Integer ID;

		public Integer getID() {
			return this.ID;
		}

		public String NAME;

		public String getNAME() {
			return this.NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID=" + String.valueOf(ID));
			sb.append(",NAME=" + NAME);
			sb.append(",ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_ligneStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class in_ligneStruct implements routines.system.IPersistableRow<in_ligneStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(in_ligneStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class out_num_ligneStruct implements routines.system.IPersistableRow<out_num_ligneStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public Integer ligne;

		public Integer getLigne() {
			return this.ligne;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ligne=" + String.valueOf(ligne));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_num_ligneStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class in_fichierStruct implements routines.system.IPersistableRow<in_fichierStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(in_fichierStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_2Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_2_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				in_fichierStruct in_fichier = new in_fichierStruct();
				out_num_ligneStruct out_num_ligne = new out_num_ligneStruct();
				in_ligneStruct in_ligne = new in_ligneStruct();
				out_ligneStruct out_ligne = new out_ligneStruct();
				row3Struct row3 = new row3Struct();
				out_row_numb_ligneStruct out_row_numb_ligne = new out_row_numb_ligneStruct();

				/**
				 * [tFlowToIterate_1 begin ] start
				 */

				int NB_ITERATE_tFileInputDelimited_3 = 0; // for statistics

				ok_Hash.put("tFlowToIterate_1", false);
				start_Hash.put("tFlowToIterate_1", System.currentTimeMillis());

				currentComponent = "tFlowToIterate_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_num_ligne");
				}

				int tos_count_tFlowToIterate_1 = 0;

				int nb_line_tFlowToIterate_1 = 0;
				int counter_tFlowToIterate_1 = 0;

				/**
				 * [tFlowToIterate_1 begin ] stop
				 */

				/**
				 * [tMap_3 begin ] start
				 */

				ok_Hash.put("tMap_3", false);
				start_Hash.put("tMap_3", System.currentTimeMillis());

				currentComponent = "tMap_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "in_fichier");
				}

				int tos_count_tMap_3 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_3__Struct {
					String vID;
				}
				Var__tMap_3__Struct Var__tMap_3 = new Var__tMap_3__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_num_ligneStruct out_num_ligne_tmp = new out_num_ligneStruct();
// ###############################

				/**
				 * [tMap_3 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_2 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_2", false);
				start_Hash.put("tFileInputDelimited_2", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_2";

				int tos_count_tFileInputDelimited_2 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_2 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_2 = 0;
				org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_2 = null;
				int limit_tFileInputDelimited_2 = -1;
				try {

					Object filename_tFileInputDelimited_2 = "C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv";
					if (filename_tFileInputDelimited_2 instanceof java.io.InputStream) {

						int footer_value_tFileInputDelimited_2 = 0, random_value_tFileInputDelimited_2 = -1;
						if (footer_value_tFileInputDelimited_2 > 0 || random_value_tFileInputDelimited_2 > 0) {
							throw new java.lang.Exception(
									"When the input source is a stream,footer and random shouldn't be bigger than 0.");
						}

					}
					try {
						fid_tFileInputDelimited_2 = new org.talend.fileprocess.FileInputDelimited(
								"C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv", "UTF-8", ";", "\n",
								true, 4, 0, limit_tFileInputDelimited_2, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_2_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_2 != null && fid_tFileInputDelimited_2.nextRecord()) {
						rowstate_tFileInputDelimited_2.reset();

						in_fichier = null;

						boolean whetherReject_tFileInputDelimited_2 = false;
						in_fichier = new in_fichierStruct();
						try {

							int columnIndexWithD_tFileInputDelimited_2 = 0;

							columnIndexWithD_tFileInputDelimited_2 = 0;

							in_fichier.ligne = fid_tFileInputDelimited_2.get(columnIndexWithD_tFileInputDelimited_2);

							if (rowstate_tFileInputDelimited_2.getException() != null) {
								throw rowstate_tFileInputDelimited_2.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_2_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_2 = true;

							System.err.println(e.getMessage());
							in_fichier = null;

						}

						/**
						 * [tFileInputDelimited_2 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_2 main ] start
						 */

						currentComponent = "tFileInputDelimited_2";

						tos_count_tFileInputDelimited_2++;

						/**
						 * [tFileInputDelimited_2 main ] stop
						 */

						/**
						 * [tFileInputDelimited_2 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_2";

						/**
						 * [tFileInputDelimited_2 process_data_begin ] stop
						 */
// Start of branch "in_fichier"
						if (in_fichier != null) {

							/**
							 * [tMap_3 main ] start
							 */

							currentComponent = "tMap_3";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "in_fichier"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_3 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_3 = false;
							boolean mainRowRejected_tMap_3 = false;

							// ###############################
							{ // start of Var scope

								// ###############################
								// # Vars tables

								Var__tMap_3__Struct Var = Var__tMap_3;
								Var.vID = in_fichier.ligne.substring(0, in_fichier.ligne.indexOf(","));// ###############################
								// ###############################
								// # Output tables

								out_num_ligne = null;

// # Output table : 'out_num_ligne'
// # Filter conditions 
								if (

								!"".equals(Var.vID)

								) {
									out_num_ligne_tmp.ligne = Integer.parseInt(Var.vID);
									out_num_ligne = out_num_ligne_tmp;
								} // closing filter/reject
// ###############################

							} // end of Var scope

							rejectedInnerJoin_tMap_3 = false;

							tos_count_tMap_3++;

							/**
							 * [tMap_3 main ] stop
							 */

							/**
							 * [tMap_3 process_data_begin ] start
							 */

							currentComponent = "tMap_3";

							/**
							 * [tMap_3 process_data_begin ] stop
							 */
// Start of branch "out_num_ligne"
							if (out_num_ligne != null) {

								/**
								 * [tFlowToIterate_1 main ] start
								 */

								currentComponent = "tFlowToIterate_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "out_num_ligne"

									);
								}

								globalMap.put("out_num_ligne.ligne", out_num_ligne.ligne);

								nb_line_tFlowToIterate_1++;
								counter_tFlowToIterate_1++;
								globalMap.put("tFlowToIterate_1_CURRENT_ITERATION", counter_tFlowToIterate_1);

								tos_count_tFlowToIterate_1++;

								/**
								 * [tFlowToIterate_1 main ] stop
								 */

								/**
								 * [tFlowToIterate_1 process_data_begin ] start
								 */

								currentComponent = "tFlowToIterate_1";

								/**
								 * [tFlowToIterate_1 process_data_begin ] stop
								 */
								NB_ITERATE_tFileInputDelimited_3++;

								if (execStat) {
									runStat.updateStatOnConnection("out_ligne", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("row3", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("out_row_numb_ligne", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("in_ligne", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("iterate1", 1,
											"exec" + NB_ITERATE_tFileInputDelimited_3);
									// Thread.sleep(1000);
								}

								/**
								 * [tFileOutputDelimited_1 begin ] start
								 */

								ok_Hash.put("tFileOutputDelimited_1", false);
								start_Hash.put("tFileOutputDelimited_1", System.currentTimeMillis());

								currentComponent = "tFileOutputDelimited_1";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_row_numb_ligne");
								}

								int tos_count_tFileOutputDelimited_1 = 0;

								String fileName_tFileOutputDelimited_1 = "";
								fileName_tFileOutputDelimited_1 = (new java.io.File(
										((String) globalMap.get("tCreateTemporaryFile_1_FILEPATH")))).getAbsolutePath()
												.replace("\\", "/");
								String fullName_tFileOutputDelimited_1 = null;
								String extension_tFileOutputDelimited_1 = null;
								String directory_tFileOutputDelimited_1 = null;
								if ((fileName_tFileOutputDelimited_1.indexOf("/") != -1)) {
									if (fileName_tFileOutputDelimited_1
											.lastIndexOf(".") < fileName_tFileOutputDelimited_1.lastIndexOf("/")) {
										fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1;
										extension_tFileOutputDelimited_1 = "";
									} else {
										fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1.substring(0,
												fileName_tFileOutputDelimited_1.lastIndexOf("."));
										extension_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1
												.substring(fileName_tFileOutputDelimited_1.lastIndexOf("."));
									}
									directory_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1.substring(0,
											fileName_tFileOutputDelimited_1.lastIndexOf("/"));
								} else {
									if (fileName_tFileOutputDelimited_1.lastIndexOf(".") != -1) {
										fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1.substring(0,
												fileName_tFileOutputDelimited_1.lastIndexOf("."));
										extension_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1
												.substring(fileName_tFileOutputDelimited_1.lastIndexOf("."));
									} else {
										fullName_tFileOutputDelimited_1 = fileName_tFileOutputDelimited_1;
										extension_tFileOutputDelimited_1 = "";
									}
									directory_tFileOutputDelimited_1 = "";
								}
								boolean isFileGenerated_tFileOutputDelimited_1 = true;
								java.io.File filetFileOutputDelimited_1 = new java.io.File(
										fileName_tFileOutputDelimited_1);
								globalMap.put("tFileOutputDelimited_1_FILE_NAME", fileName_tFileOutputDelimited_1);
								if (filetFileOutputDelimited_1.exists()) {
									isFileGenerated_tFileOutputDelimited_1 = false;
								}
								int nb_line_tFileOutputDelimited_1 = 0;
								int splitedFileNo_tFileOutputDelimited_1 = 0;
								int currentRow_tFileOutputDelimited_1 = 0;

								final String OUT_DELIM_tFileOutputDelimited_1 = /**
																				 * Start field
																				 * tFileOutputDelimited_1:FIELDSEPARATOR
																				 */
										";"/** End field tFileOutputDelimited_1:FIELDSEPARATOR */
								;

								final String OUT_DELIM_ROWSEP_tFileOutputDelimited_1 = /**
																						 * Start field
																						 * tFileOutputDelimited_1:ROWSEPARATOR
																						 */
										"\n"/** End field tFileOutputDelimited_1:ROWSEPARATOR */
								;

								// create directory only if not exists
								if (directory_tFileOutputDelimited_1 != null
										&& directory_tFileOutputDelimited_1.trim().length() != 0) {
									java.io.File dir_tFileOutputDelimited_1 = new java.io.File(
											directory_tFileOutputDelimited_1);
									if (!dir_tFileOutputDelimited_1.exists()) {
										dir_tFileOutputDelimited_1.mkdirs();
									}
								}

								// routines.system.Row
								java.io.Writer outtFileOutputDelimited_1 = null;

								outtFileOutputDelimited_1 = new java.io.BufferedWriter(new java.io.OutputStreamWriter(
										new java.io.FileOutputStream(fileName_tFileOutputDelimited_1, true),
										"ISO-8859-15"));

								resourceMap.put("out_tFileOutputDelimited_1", outtFileOutputDelimited_1);
								resourceMap.put("nb_line_tFileOutputDelimited_1", nb_line_tFileOutputDelimited_1);

								/**
								 * [tFileOutputDelimited_1 begin ] stop
								 */

								/**
								 * [tMap_5 begin ] start
								 */

								ok_Hash.put("tMap_5", false);
								start_Hash.put("tMap_5", System.currentTimeMillis());

								currentComponent = "tMap_5";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row3");
								}

								int tos_count_tMap_5 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
								class Var__tMap_5__Struct {
									int vRowNumber;
								}
								Var__tMap_5__Struct Var__tMap_5 = new Var__tMap_5__Struct();
// ###############################

// ###############################
// # Outputs initialization
								out_row_numb_ligneStruct out_row_numb_ligne_tmp = new out_row_numb_ligneStruct();
// ###############################

								/**
								 * [tMap_5 begin ] stop
								 */

								/**
								 * [tNormalize_2 begin ] start
								 */

								ok_Hash.put("tNormalize_2", false);
								start_Hash.put("tNormalize_2", System.currentTimeMillis());

								currentComponent = "tNormalize_2";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_ligne");
								}

								int tos_count_tNormalize_2 = 0;

								int lastNoEmptyIndex_tNormalize_2 = 0;
								int nb_line_tNormalize_2 = 0;
								String tmp_tNormalize_2 = null;
								StringBuilder currentRecord_tNormalize_2 = null;
								String[] normalizeRecord_tNormalize_2 = null;
								java.util.Set<String> recordSet_tNormalize_2 = new java.util.HashSet<String>();

								if (((String) ",").length() == 0) {
									throw new IllegalArgumentException("Field Separator must be assigned a char.");
								}

								if (((String) "\"").length() == 0) {
									throw new IllegalArgumentException("Text enclosure must be assigned a char.");
								}

								/**
								 * [tNormalize_2 begin ] stop
								 */

								/**
								 * [tMap_2 begin ] start
								 */

								ok_Hash.put("tMap_2", false);
								start_Hash.put("tMap_2", System.currentTimeMillis());

								currentComponent = "tMap_2";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "in_ligne");
								}

								int tos_count_tMap_2 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
								class Var__tMap_2__Struct {
									int vID;
									String vNAME;
								}
								Var__tMap_2__Struct Var__tMap_2 = new Var__tMap_2__Struct();
// ###############################

// ###############################
// # Outputs initialization
								out_ligneStruct out_ligne_tmp = new out_ligneStruct();
// ###############################

								/**
								 * [tMap_2 begin ] stop
								 */

								/**
								 * [tFileInputDelimited_3 begin ] start
								 */

								ok_Hash.put("tFileInputDelimited_3", false);
								start_Hash.put("tFileInputDelimited_3", System.currentTimeMillis());

								currentComponent = "tFileInputDelimited_3";

								int tos_count_tFileInputDelimited_3 = 0;

								final routines.system.RowState rowstate_tFileInputDelimited_3 = new routines.system.RowState();

								int nb_line_tFileInputDelimited_3 = 0;
								org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_3 = null;
								int limit_tFileInputDelimited_3 = 1;
								try {

									Object filename_tFileInputDelimited_3 = "C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv";
									if (filename_tFileInputDelimited_3 instanceof java.io.InputStream) {

										int footer_value_tFileInputDelimited_3 = 0,
												random_value_tFileInputDelimited_3 = -1;
										if (footer_value_tFileInputDelimited_3 > 0
												|| random_value_tFileInputDelimited_3 > 0) {
											throw new java.lang.Exception(
													"When the input source is a stream,footer and random shouldn't be bigger than 0.");
										}

									}
									try {
										fid_tFileInputDelimited_3 = new org.talend.fileprocess.FileInputDelimited(
												"C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv",
												"UTF-8", ";", "\n", true,
												((Integer) globalMap.get("out_num_ligne.ligne")) + 3, 0,
												limit_tFileInputDelimited_3, -1, false);
									} catch (java.lang.Exception e) {
										globalMap.put("tFileInputDelimited_3_ERROR_MESSAGE", e.getMessage());

										System.err.println(e.getMessage());

									}

									while (fid_tFileInputDelimited_3 != null
											&& fid_tFileInputDelimited_3.nextRecord()) {
										rowstate_tFileInputDelimited_3.reset();

										in_ligne = null;

										boolean whetherReject_tFileInputDelimited_3 = false;
										in_ligne = new in_ligneStruct();
										try {

											int columnIndexWithD_tFileInputDelimited_3 = 0;

											columnIndexWithD_tFileInputDelimited_3 = 0;

											in_ligne.ligne = fid_tFileInputDelimited_3
													.get(columnIndexWithD_tFileInputDelimited_3);

											if (rowstate_tFileInputDelimited_3.getException() != null) {
												throw rowstate_tFileInputDelimited_3.getException();
											}

										} catch (java.lang.Exception e) {
											globalMap.put("tFileInputDelimited_3_ERROR_MESSAGE", e.getMessage());
											whetherReject_tFileInputDelimited_3 = true;

											System.err.println(e.getMessage());
											in_ligne = null;

										}

										/**
										 * [tFileInputDelimited_3 begin ] stop
										 */

										/**
										 * [tFileInputDelimited_3 main ] start
										 */

										currentComponent = "tFileInputDelimited_3";

										tos_count_tFileInputDelimited_3++;

										/**
										 * [tFileInputDelimited_3 main ] stop
										 */

										/**
										 * [tFileInputDelimited_3 process_data_begin ] start
										 */

										currentComponent = "tFileInputDelimited_3";

										/**
										 * [tFileInputDelimited_3 process_data_begin ] stop
										 */
// Start of branch "in_ligne"
										if (in_ligne != null) {

											/**
											 * [tMap_2 main ] start
											 */

											currentComponent = "tMap_2";

											if (execStat) {
												runStat.updateStatOnConnection(iterateId, 1, 1

														, "in_ligne"

												);
											}

											boolean hasCasePrimitiveKeyWithNull_tMap_2 = false;

											// ###############################
											// # Input tables (lookups)
											boolean rejectedInnerJoin_tMap_2 = false;
											boolean mainRowRejected_tMap_2 = false;

											// ###############################
											{ // start of Var scope

												// ###############################
												// # Vars tables

												Var__tMap_2__Struct Var = Var__tMap_2;
												Var.vID = ((Integer) globalMap.get("out_num_ligne.ligne"));
												Var.vNAME = in_ligne.ligne
														.substring(0,
																in_ligne.ligne.replaceFirst(",", ";")
																		.replaceFirst(",", "|").indexOf("|"))
														.split(",")[1];// ###############################
												// ###############################
												// # Output tables

												out_ligne = null;

// # Output table : 'out_ligne'
												out_ligne_tmp.ID = Var.vID;
												out_ligne_tmp.NAME = Var.vNAME;
												out_ligne_tmp.ligne = in_ligne.ligne.substring(in_ligne.ligne
														.replaceFirst(",", ";").replaceFirst(",", "|").indexOf("|"));
												out_ligne = out_ligne_tmp;
// ###############################

											} // end of Var scope

											rejectedInnerJoin_tMap_2 = false;

											tos_count_tMap_2++;

											/**
											 * [tMap_2 main ] stop
											 */

											/**
											 * [tMap_2 process_data_begin ] start
											 */

											currentComponent = "tMap_2";

											/**
											 * [tMap_2 process_data_begin ] stop
											 */
// Start of branch "out_ligne"
											if (out_ligne != null) {

												/**
												 * [tNormalize_2 main ] start
												 */

												currentComponent = "tNormalize_2";

												if (execStat) {
													runStat.updateStatOnConnection(iterateId, 1, 1

															, "out_ligne"

													);
												}

												normalizeRecord_tNormalize_2 = new String[1];
												if (out_ligne.ligne != null) {
													if ("".equals(out_ligne.ligne)) {
														normalizeRecord_tNormalize_2[0] = "";
													} else {

														com.talend.csv.CSVReader reader_tNormalize_2 = new com.talend.csv.CSVReader(
																new java.io.StringReader(out_ligne.ligne),
																",".charAt(0));
														reader_tNormalize_2.setTrimWhitespace(false);

														reader_tNormalize_2.setEscapeChar("\"".charAt(0));

														reader_tNormalize_2.setQuoteChar("\"".charAt(0));
														if (reader_tNormalize_2.readNext()) {
															normalizeRecord_tNormalize_2 = reader_tNormalize_2
																	.getValues();
														}

													}
												}
												lastNoEmptyIndex_tNormalize_2 = normalizeRecord_tNormalize_2.length;

												for (int i_tNormalize_2 = 0; i_tNormalize_2 < lastNoEmptyIndex_tNormalize_2; i_tNormalize_2++) {

													currentRecord_tNormalize_2 = new StringBuilder();
													nb_line_tNormalize_2++;

													row3.ID = out_ligne.ID;

													row3.NAME = out_ligne.NAME;

													row3.ligne = normalizeRecord_tNormalize_2[i_tNormalize_2];

													tos_count_tNormalize_2++;

													/**
													 * [tNormalize_2 main ] stop
													 */

													/**
													 * [tNormalize_2 process_data_begin ] start
													 */

													currentComponent = "tNormalize_2";

													/**
													 * [tNormalize_2 process_data_begin ] stop
													 */

													/**
													 * [tMap_5 main ] start
													 */

													currentComponent = "tMap_5";

													if (execStat) {
														runStat.updateStatOnConnection(iterateId, 1, 1

																, "row3"

														);
													}

													boolean hasCasePrimitiveKeyWithNull_tMap_5 = false;

													// ###############################
													// # Input tables (lookups)
													boolean rejectedInnerJoin_tMap_5 = false;
													boolean mainRowRejected_tMap_5 = false;

													// ###############################
													{ // start of Var scope

														// ###############################
														// # Vars tables

														Var__tMap_5__Struct Var = Var__tMap_5;
														Var.vRowNumber = Numeric.sequence(row3.NAME, 1, 1);// ###############################
														// ###############################
														// # Output tables

														out_row_numb_ligne = null;

// # Output table : 'out_row_numb_ligne'
														out_row_numb_ligne_tmp.ID = row3.ID;
														out_row_numb_ligne_tmp.NAME = row3.NAME;
														out_row_numb_ligne_tmp.ligne = row3.ligne;
														out_row_numb_ligne_tmp.rowNumber = Var.vRowNumber;
														out_row_numb_ligne = out_row_numb_ligne_tmp;
// ###############################

													} // end of Var scope

													rejectedInnerJoin_tMap_5 = false;

													tos_count_tMap_5++;

													/**
													 * [tMap_5 main ] stop
													 */

													/**
													 * [tMap_5 process_data_begin ] start
													 */

													currentComponent = "tMap_5";

													/**
													 * [tMap_5 process_data_begin ] stop
													 */
// Start of branch "out_row_numb_ligne"
													if (out_row_numb_ligne != null) {

														/**
														 * [tFileOutputDelimited_1 main ] start
														 */

														currentComponent = "tFileOutputDelimited_1";

														if (execStat) {
															runStat.updateStatOnConnection(iterateId, 1, 1

																	, "out_row_numb_ligne"

															);
														}

														StringBuilder sb_tFileOutputDelimited_1 = new StringBuilder();
														if (out_row_numb_ligne.ID != null) {
															sb_tFileOutputDelimited_1.append(out_row_numb_ligne.ID);
														}
														sb_tFileOutputDelimited_1
																.append(OUT_DELIM_tFileOutputDelimited_1);
														if (out_row_numb_ligne.NAME != null) {
															sb_tFileOutputDelimited_1.append(out_row_numb_ligne.NAME);
														}
														sb_tFileOutputDelimited_1
																.append(OUT_DELIM_tFileOutputDelimited_1);
														if (out_row_numb_ligne.ligne != null) {
															sb_tFileOutputDelimited_1.append(out_row_numb_ligne.ligne);
														}
														sb_tFileOutputDelimited_1
																.append(OUT_DELIM_tFileOutputDelimited_1);
														sb_tFileOutputDelimited_1.append(out_row_numb_ligne.rowNumber);
														sb_tFileOutputDelimited_1
																.append(OUT_DELIM_ROWSEP_tFileOutputDelimited_1);

														nb_line_tFileOutputDelimited_1++;
														resourceMap.put("nb_line_tFileOutputDelimited_1",
																nb_line_tFileOutputDelimited_1);

														outtFileOutputDelimited_1
																.write(sb_tFileOutputDelimited_1.toString());

														tos_count_tFileOutputDelimited_1++;

														/**
														 * [tFileOutputDelimited_1 main ] stop
														 */

														/**
														 * [tFileOutputDelimited_1 process_data_begin ] start
														 */

														currentComponent = "tFileOutputDelimited_1";

														/**
														 * [tFileOutputDelimited_1 process_data_begin ] stop
														 */

														/**
														 * [tFileOutputDelimited_1 process_data_end ] start
														 */

														currentComponent = "tFileOutputDelimited_1";

														/**
														 * [tFileOutputDelimited_1 process_data_end ] stop
														 */

													} // End of branch "out_row_numb_ligne"

													/**
													 * [tMap_5 process_data_end ] start
													 */

													currentComponent = "tMap_5";

													/**
													 * [tMap_5 process_data_end ] stop
													 */
													// end for
												}

												/**
												 * [tNormalize_2 process_data_end ] start
												 */

												currentComponent = "tNormalize_2";

												/**
												 * [tNormalize_2 process_data_end ] stop
												 */

											} // End of branch "out_ligne"

											/**
											 * [tMap_2 process_data_end ] start
											 */

											currentComponent = "tMap_2";

											/**
											 * [tMap_2 process_data_end ] stop
											 */

										} // End of branch "in_ligne"

										/**
										 * [tFileInputDelimited_3 process_data_end ] start
										 */

										currentComponent = "tFileInputDelimited_3";

										/**
										 * [tFileInputDelimited_3 process_data_end ] stop
										 */

										/**
										 * [tFileInputDelimited_3 end ] start
										 */

										currentComponent = "tFileInputDelimited_3";

									}
								} finally {
									if (!((Object) ("C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv") instanceof java.io.InputStream)) {
										if (fid_tFileInputDelimited_3 != null) {
											fid_tFileInputDelimited_3.close();
										}
									}
									if (fid_tFileInputDelimited_3 != null) {
										globalMap.put("tFileInputDelimited_3_NB_LINE",
												fid_tFileInputDelimited_3.getRowNumber());

									}
								}

								ok_Hash.put("tFileInputDelimited_3", true);
								end_Hash.put("tFileInputDelimited_3", System.currentTimeMillis());

								/**
								 * [tFileInputDelimited_3 end ] stop
								 */

								/**
								 * [tMap_2 end ] start
								 */

								currentComponent = "tMap_2";

// ###############################
// # Lookup hashes releasing
// ###############################      

								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "in_ligne");
								}

								ok_Hash.put("tMap_2", true);
								end_Hash.put("tMap_2", System.currentTimeMillis());

								/**
								 * [tMap_2 end ] stop
								 */

								/**
								 * [tNormalize_2 end ] start
								 */

								currentComponent = "tNormalize_2";

								globalMap.put("tNormalize_2_NB_LINE", nb_line_tNormalize_2);
								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "out_ligne");
								}

								ok_Hash.put("tNormalize_2", true);
								end_Hash.put("tNormalize_2", System.currentTimeMillis());

								/**
								 * [tNormalize_2 end ] stop
								 */

								/**
								 * [tMap_5 end ] start
								 */

								currentComponent = "tMap_5";

// ###############################
// # Lookup hashes releasing
// ###############################      

								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "row3");
								}

								ok_Hash.put("tMap_5", true);
								end_Hash.put("tMap_5", System.currentTimeMillis());

								/**
								 * [tMap_5 end ] stop
								 */

								/**
								 * [tFileOutputDelimited_1 end ] start
								 */

								currentComponent = "tFileOutputDelimited_1";

								if (outtFileOutputDelimited_1 != null) {
									outtFileOutputDelimited_1.flush();
									outtFileOutputDelimited_1.close();
								}

								globalMap.put("tFileOutputDelimited_1_NB_LINE", nb_line_tFileOutputDelimited_1);
								globalMap.put("tFileOutputDelimited_1_FILE_NAME", fileName_tFileOutputDelimited_1);

								resourceMap.put("finish_tFileOutputDelimited_1", true);

								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "out_row_numb_ligne");
								}

								ok_Hash.put("tFileOutputDelimited_1", true);
								end_Hash.put("tFileOutputDelimited_1", System.currentTimeMillis());

								/**
								 * [tFileOutputDelimited_1 end ] stop
								 */

								if (execStat) {
									runStat.updateStatOnConnection("iterate1", 2,
											"exec" + NB_ITERATE_tFileInputDelimited_3);
								}

								/**
								 * [tFlowToIterate_1 process_data_end ] start
								 */

								currentComponent = "tFlowToIterate_1";

								/**
								 * [tFlowToIterate_1 process_data_end ] stop
								 */

							} // End of branch "out_num_ligne"

							/**
							 * [tMap_3 process_data_end ] start
							 */

							currentComponent = "tMap_3";

							/**
							 * [tMap_3 process_data_end ] stop
							 */

						} // End of branch "in_fichier"

						/**
						 * [tFileInputDelimited_2 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_2";

						/**
						 * [tFileInputDelimited_2 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_2 end ] start
						 */

						currentComponent = "tFileInputDelimited_2";

					}
				} finally {
					if (!((Object) ("C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv") instanceof java.io.InputStream)) {
						if (fid_tFileInputDelimited_2 != null) {
							fid_tFileInputDelimited_2.close();
						}
					}
					if (fid_tFileInputDelimited_2 != null) {
						globalMap.put("tFileInputDelimited_2_NB_LINE", fid_tFileInputDelimited_2.getRowNumber());

					}
				}

				ok_Hash.put("tFileInputDelimited_2", true);
				end_Hash.put("tFileInputDelimited_2", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_2 end ] stop
				 */

				/**
				 * [tMap_3 end ] start
				 */

				currentComponent = "tMap_3";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "in_fichier");
				}

				ok_Hash.put("tMap_3", true);
				end_Hash.put("tMap_3", System.currentTimeMillis());

				/**
				 * [tMap_3 end ] stop
				 */

				/**
				 * [tFlowToIterate_1 end ] start
				 */

				currentComponent = "tFlowToIterate_1";

				globalMap.put("tFlowToIterate_1_NB_LINE", nb_line_tFlowToIterate_1);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_num_ligne");
				}

				ok_Hash.put("tFlowToIterate_1", true);
				end_Hash.put("tFlowToIterate_1", System.currentTimeMillis());

				/**
				 * [tFlowToIterate_1 end ] stop
				 */

			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tFileInputDelimited_2:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk7", 0, "ok");
			}

			tFileInputDelimited_4Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tFileInputDelimited_2 finally ] start
				 */

				currentComponent = "tFileInputDelimited_2";

				/**
				 * [tFileInputDelimited_2 finally ] stop
				 */

				/**
				 * [tMap_3 finally ] start
				 */

				currentComponent = "tMap_3";

				/**
				 * [tMap_3 finally ] stop
				 */

				/**
				 * [tFlowToIterate_1 finally ] start
				 */

				currentComponent = "tFlowToIterate_1";

				/**
				 * [tFlowToIterate_1 finally ] stop
				 */

				/**
				 * [tFileInputDelimited_3 finally ] start
				 */

				currentComponent = "tFileInputDelimited_3";

				/**
				 * [tFileInputDelimited_3 finally ] stop
				 */

				/**
				 * [tMap_2 finally ] start
				 */

				currentComponent = "tMap_2";

				/**
				 * [tMap_2 finally ] stop
				 */

				/**
				 * [tNormalize_2 finally ] start
				 */

				currentComponent = "tNormalize_2";

				/**
				 * [tNormalize_2 finally ] stop
				 */

				/**
				 * [tMap_5 finally ] start
				 */

				currentComponent = "tMap_5";

				/**
				 * [tMap_5 finally ] stop
				 */

				/**
				 * [tFileOutputDelimited_1 finally ] start
				 */

				currentComponent = "tFileOutputDelimited_1";

				if (resourceMap.get("finish_tFileOutputDelimited_1") == null) {

					java.io.Writer outtFileOutputDelimited_1 = (java.io.Writer) resourceMap
							.get("out_tFileOutputDelimited_1");
					if (outtFileOutputDelimited_1 != null) {
						outtFileOutputDelimited_1.flush();
						outtFileOutputDelimited_1.close();
					}

				}

				/**
				 * [tFileOutputDelimited_1 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_2_SUBPROCESS_STATE", 1);
	}

	public static class out_qualitStruct implements routines.system.IPersistableRow<out_qualitStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public int rowNumber;

		public int getRowNumber() {
			return this.rowNumber;
		}

		public Integer ID_PLANNING;

		public Integer getID_PLANNING() {
			return this.ID_PLANNING;
		}

		public String nom_ressource;

		public String getNom_ressource() {
			return this.nom_ressource;
		}

		public String date_courte;

		public String getDate_courte() {
			return this.date_courte;
		}

		public String planning;

		public String getPlanning() {
			return this.planning;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = dis.readInt();

					this.ID_PLANNING = readInteger(dis);

					this.nom_ressource = readString(dis);

					this.date_courte = readString(dis);

					this.planning = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = dis.readInt();

					this.ID_PLANNING = readInteger(dis);

					this.nom_ressource = readString(dis);

					this.date_courte = readString(dis);

					this.planning = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.rowNumber);

				// Integer

				writeInteger(this.ID_PLANNING, dos);

				// String

				writeString(this.nom_ressource, dos);

				// String

				writeString(this.date_courte, dos);

				// String

				writeString(this.planning, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.rowNumber);

				// Integer

				writeInteger(this.ID_PLANNING, dos);

				// String

				writeString(this.nom_ressource, dos);

				// String

				writeString(this.date_courte, dos);

				// String

				writeString(this.planning, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("rowNumber=" + String.valueOf(rowNumber));
			sb.append(",ID_PLANNING=" + String.valueOf(ID_PLANNING));
			sb.append(",nom_ressource=" + nom_ressource);
			sb.append(",date_courte=" + date_courte);
			sb.append(",planning=" + planning);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_qualitStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row7Struct implements routines.system.IPersistableRow<row7Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public int rowNumber;

		public int getRowNumber() {
			return this.rowNumber;
		}

		public Integer ID_PLANNING;

		public Integer getID_PLANNING() {
			return this.ID_PLANNING;
		}

		public String nom_ressource;

		public String getNom_ressource() {
			return this.nom_ressource;
		}

		public String date_courte;

		public String getDate_courte() {
			return this.date_courte;
		}

		public String planning;

		public String getPlanning() {
			return this.planning;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = dis.readInt();

					this.ID_PLANNING = readInteger(dis);

					this.nom_ressource = readString(dis);

					this.date_courte = readString(dis);

					this.planning = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = dis.readInt();

					this.ID_PLANNING = readInteger(dis);

					this.nom_ressource = readString(dis);

					this.date_courte = readString(dis);

					this.planning = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.rowNumber);

				// Integer

				writeInteger(this.ID_PLANNING, dos);

				// String

				writeString(this.nom_ressource, dos);

				// String

				writeString(this.date_courte, dos);

				// String

				writeString(this.planning, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.rowNumber);

				// Integer

				writeInteger(this.ID_PLANNING, dos);

				// String

				writeString(this.nom_ressource, dos);

				// String

				writeString(this.date_courte, dos);

				// String

				writeString(this.planning, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("rowNumber=" + String.valueOf(rowNumber));
			sb.append(",ID_PLANNING=" + String.valueOf(ID_PLANNING));
			sb.append(",nom_ressource=" + nom_ressource);
			sb.append(",date_courte=" + date_courte);
			sb.append(",planning=" + planning);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row7Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class out_planningStruct implements routines.system.IPersistableRow<out_planningStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public int rowNumber;

		public int getRowNumber() {
			return this.rowNumber;
		}

		public Integer ID_PLANNING;

		public Integer getID_PLANNING() {
			return this.ID_PLANNING;
		}

		public String nom_ressource;

		public String getNom_ressource() {
			return this.nom_ressource;
		}

		public String date_courte;

		public String getDate_courte() {
			return this.date_courte;
		}

		public String planning;

		public String getPlanning() {
			return this.planning;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private java.util.Date readDate(ObjectInputStream dis) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, ObjectOutputStream dos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = dis.readInt();

					this.ID_PLANNING = readInteger(dis);

					this.nom_ressource = readString(dis);

					this.date_courte = readString(dis);

					this.planning = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.rowNumber = dis.readInt();

					this.ID_PLANNING = readInteger(dis);

					this.nom_ressource = readString(dis);

					this.date_courte = readString(dis);

					this.planning = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.rowNumber);

				// Integer

				writeInteger(this.ID_PLANNING, dos);

				// String

				writeString(this.nom_ressource, dos);

				// String

				writeString(this.date_courte, dos);

				// String

				writeString(this.planning, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.rowNumber);

				// Integer

				writeInteger(this.ID_PLANNING, dos);

				// String

				writeString(this.nom_ressource, dos);

				// String

				writeString(this.date_courte, dos);

				// String

				writeString(this.planning, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("rowNumber=" + String.valueOf(rowNumber));
			sb.append(",ID_PLANNING=" + String.valueOf(ID_PLANNING));
			sb.append(",nom_ressource=" + nom_ressource);
			sb.append(",date_courte=" + date_courte);
			sb.append(",planning=" + planning);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_planningStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row4Struct implements routines.system.IPersistableRow<row4Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public Integer ID;

		public Integer getID() {
			return this.ID;
		}

		public String NAME;

		public String getNAME() {
			return this.NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		public int rowNumber;

		public int getRowNumber() {
			return this.rowNumber;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

				// int

				dos.writeInt(this.rowNumber);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

				// int

				dos.writeInt(this.rowNumber);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID=" + String.valueOf(ID));
			sb.append(",NAME=" + NAME);
			sb.append(",ligne=" + ligne);
			sb.append(",rowNumber=" + String.valueOf(rowNumber));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row4Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class after_tFileInputDelimited_4Struct
			implements routines.system.IPersistableRow<after_tFileInputDelimited_4Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public Integer ID;

		public Integer getID() {
			return this.ID;
		}

		public String NAME;

		public String getNAME() {
			return this.NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		public int rowNumber;

		public int getRowNumber() {
			return this.rowNumber;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID = readInteger(dis);

					this.NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

				// int

				dos.writeInt(this.rowNumber);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.ID, dos);

				// String

				writeString(this.NAME, dos);

				// String

				writeString(this.ligne, dos);

				// int

				dos.writeInt(this.rowNumber);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID=" + String.valueOf(ID));
			sb.append(",NAME=" + NAME);
			sb.append(",ligne=" + ligne);
			sb.append(",rowNumber=" + String.valueOf(rowNumber));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(after_tFileInputDelimited_4Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_4Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_4_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				tBufferInput_1Process(globalMap);
				tFileInputDelimited_5Process(globalMap);

				row4Struct row4 = new row4Struct();
				out_planningStruct out_planning = new out_planningStruct();
				out_planningStruct row7 = out_planning;
				out_qualitStruct out_qualit = new out_qualitStruct();

				/**
				 * [tFileOutputDelimited_2 begin ] start
				 */

				ok_Hash.put("tFileOutputDelimited_2", false);
				start_Hash.put("tFileOutputDelimited_2", System.currentTimeMillis());

				currentComponent = "tFileOutputDelimited_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_qualit");
				}

				int tos_count_tFileOutputDelimited_2 = 0;

				String fileName_tFileOutputDelimited_2 = "";
				fileName_tFileOutputDelimited_2 = (new java.io.File(
						"C:/TOS_DI-20211109_1610-V8.0.1/TOS_DI-20211109_1610-V8.0.1/workspace/out_plannig.csv"))
								.getAbsolutePath().replace("\\", "/");
				String fullName_tFileOutputDelimited_2 = null;
				String extension_tFileOutputDelimited_2 = null;
				String directory_tFileOutputDelimited_2 = null;
				if ((fileName_tFileOutputDelimited_2.indexOf("/") != -1)) {
					if (fileName_tFileOutputDelimited_2.lastIndexOf(".") < fileName_tFileOutputDelimited_2
							.lastIndexOf("/")) {
						fullName_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2;
						extension_tFileOutputDelimited_2 = "";
					} else {
						fullName_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2.substring(0,
								fileName_tFileOutputDelimited_2.lastIndexOf("."));
						extension_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2
								.substring(fileName_tFileOutputDelimited_2.lastIndexOf("."));
					}
					directory_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2.substring(0,
							fileName_tFileOutputDelimited_2.lastIndexOf("/"));
				} else {
					if (fileName_tFileOutputDelimited_2.lastIndexOf(".") != -1) {
						fullName_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2.substring(0,
								fileName_tFileOutputDelimited_2.lastIndexOf("."));
						extension_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2
								.substring(fileName_tFileOutputDelimited_2.lastIndexOf("."));
					} else {
						fullName_tFileOutputDelimited_2 = fileName_tFileOutputDelimited_2;
						extension_tFileOutputDelimited_2 = "";
					}
					directory_tFileOutputDelimited_2 = "";
				}
				boolean isFileGenerated_tFileOutputDelimited_2 = true;
				java.io.File filetFileOutputDelimited_2 = new java.io.File(fileName_tFileOutputDelimited_2);
				globalMap.put("tFileOutputDelimited_2_FILE_NAME", fileName_tFileOutputDelimited_2);
				int nb_line_tFileOutputDelimited_2 = 0;
				int splitedFileNo_tFileOutputDelimited_2 = 0;
				int currentRow_tFileOutputDelimited_2 = 0;

				final String OUT_DELIM_tFileOutputDelimited_2 = /** Start field tFileOutputDelimited_2:FIELDSEPARATOR */
						","/** End field tFileOutputDelimited_2:FIELDSEPARATOR */
				;

				final String OUT_DELIM_ROWSEP_tFileOutputDelimited_2 = /**
																		 * Start field
																		 * tFileOutputDelimited_2:ROWSEPARATOR
																		 */
						"\n"/** End field tFileOutputDelimited_2:ROWSEPARATOR */
				;

				// create directory only if not exists
				if (directory_tFileOutputDelimited_2 != null && directory_tFileOutputDelimited_2.trim().length() != 0) {
					java.io.File dir_tFileOutputDelimited_2 = new java.io.File(directory_tFileOutputDelimited_2);
					if (!dir_tFileOutputDelimited_2.exists()) {
						dir_tFileOutputDelimited_2.mkdirs();
					}
				}

				// routines.system.Row
				java.io.Writer outtFileOutputDelimited_2 = null;

				java.io.File fileToDelete_tFileOutputDelimited_2 = new java.io.File(fileName_tFileOutputDelimited_2);
				if (fileToDelete_tFileOutputDelimited_2.exists()) {
					fileToDelete_tFileOutputDelimited_2.delete();
				}
				outtFileOutputDelimited_2 = new java.io.BufferedWriter(new java.io.OutputStreamWriter(
						new java.io.FileOutputStream(fileName_tFileOutputDelimited_2, false), "ISO-8859-15"));

				resourceMap.put("out_tFileOutputDelimited_2", outtFileOutputDelimited_2);
				resourceMap.put("nb_line_tFileOutputDelimited_2", nb_line_tFileOutputDelimited_2);

				/**
				 * [tFileOutputDelimited_2 begin ] stop
				 */

				/**
				 * [tMap_8 begin ] start
				 */

				ok_Hash.put("tMap_8", false);
				start_Hash.put("tMap_8", System.currentTimeMillis());

				currentComponent = "tMap_8";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row7");
				}

				int tos_count_tMap_8 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_8__Struct {
				}
				Var__tMap_8__Struct Var__tMap_8 = new Var__tMap_8__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_qualitStruct out_qualit_tmp = new out_qualitStruct();
// ###############################

				/**
				 * [tMap_8 begin ] stop
				 */

				/**
				 * [tReplaceList_1 begin ] start
				 */

				ok_Hash.put("tReplaceList_1", false);
				start_Hash.put("tReplaceList_1", System.currentTimeMillis());

				currentComponent = "tReplaceList_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_planning");
				}

				int tos_count_tReplaceList_1 = 0;

				java.util.Map<out_remplacementStruct, out_remplacementStruct> tMap_out_remplacement_tReplaceList_1 = (java.util.Map<out_remplacementStruct, out_remplacementStruct>) globalMap
						.get("tHash_out_remplacement");
				java.util.Map<String, String> replace_tReplaceList_1 = new java.util.LinkedHashMap<String, String>();

				for (Object o : tMap_out_remplacement_tReplaceList_1.keySet()) {

					String search = tMap_out_remplacement_tReplaceList_1.get(o).liste_place;
					String replacement = tMap_out_remplacement_tReplaceList_1.get(o).vide;
					if (search != null && !"".equals(search)) {
						replace_tReplaceList_1.put(search, replacement);
					}
				}

				/**
				 * [tReplaceList_1 begin ] stop
				 */

				/**
				 * [tMap_6 begin ] start
				 */

				ok_Hash.put("tMap_6", false);
				start_Hash.put("tMap_6", System.currentTimeMillis());

				currentComponent = "tMap_6";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row4");
				}

				int tos_count_tMap_6 = 0;

// ###############################
// # Lookup's keys initialization

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row5Struct> tHash_Lookup_row5 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row5Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row5Struct>) globalMap
						.get("tHash_Lookup_row5"));

				row5Struct row5HashKey = new row5Struct();
				row5Struct row5Default = new row5Struct();
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_6__Struct {
				}
				Var__tMap_6__Struct Var__tMap_6 = new Var__tMap_6__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_planningStruct out_planning_tmp = new out_planningStruct();
// ###############################

				/**
				 * [tMap_6 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_4 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_4", false);
				start_Hash.put("tFileInputDelimited_4", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_4";

				int tos_count_tFileInputDelimited_4 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_4 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_4 = 0;
				org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_4 = null;
				int limit_tFileInputDelimited_4 = -1;
				try {

					Object filename_tFileInputDelimited_4 = "C:/Users/ntouman/Documents/PROJET BI INTERNE/TALEND/talend_15735983771629446324.tmp";
					if (filename_tFileInputDelimited_4 instanceof java.io.InputStream) {

						int footer_value_tFileInputDelimited_4 = 0, random_value_tFileInputDelimited_4 = -1;
						if (footer_value_tFileInputDelimited_4 > 0 || random_value_tFileInputDelimited_4 > 0) {
							throw new java.lang.Exception(
									"When the input source is a stream,footer and random shouldn't be bigger than 0.");
						}

					}
					try {
						fid_tFileInputDelimited_4 = new org.talend.fileprocess.FileInputDelimited(
								"C:/Users/ntouman/Documents/PROJET BI INTERNE/TALEND/talend_15735983771629446324.tmp",
								"ISO-8859-15", ";", "\n", true, 0, 0, limit_tFileInputDelimited_4, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_4_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_4 != null && fid_tFileInputDelimited_4.nextRecord()) {
						rowstate_tFileInputDelimited_4.reset();

						row4 = null;

						boolean whetherReject_tFileInputDelimited_4 = false;
						row4 = new row4Struct();
						try {

							int columnIndexWithD_tFileInputDelimited_4 = 0;

							String temp = "";

							columnIndexWithD_tFileInputDelimited_4 = 0;

							temp = fid_tFileInputDelimited_4.get(columnIndexWithD_tFileInputDelimited_4);
							if (temp.length() > 0) {

								try {

									row4.ID = ParserUtils.parseTo_Integer(temp);

								} catch (java.lang.Exception ex_tFileInputDelimited_4) {
									globalMap.put("tFileInputDelimited_4_ERROR_MESSAGE",
											ex_tFileInputDelimited_4.getMessage());
									rowstate_tFileInputDelimited_4.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"ID", "row4", temp, ex_tFileInputDelimited_4), ex_tFileInputDelimited_4));
								}

							} else {

								row4.ID = null;

							}

							columnIndexWithD_tFileInputDelimited_4 = 1;

							row4.NAME = fid_tFileInputDelimited_4.get(columnIndexWithD_tFileInputDelimited_4);

							columnIndexWithD_tFileInputDelimited_4 = 2;

							row4.ligne = fid_tFileInputDelimited_4.get(columnIndexWithD_tFileInputDelimited_4);

							columnIndexWithD_tFileInputDelimited_4 = 3;

							temp = fid_tFileInputDelimited_4.get(columnIndexWithD_tFileInputDelimited_4);
							if (temp.length() > 0) {

								try {

									row4.rowNumber = ParserUtils.parseTo_int(temp);

								} catch (java.lang.Exception ex_tFileInputDelimited_4) {
									globalMap.put("tFileInputDelimited_4_ERROR_MESSAGE",
											ex_tFileInputDelimited_4.getMessage());
									rowstate_tFileInputDelimited_4.setException(new RuntimeException(String.format(
											"Couldn't parse value for column '%s' in '%s', value is '%s'. Details: %s",
											"rowNumber", "row4", temp, ex_tFileInputDelimited_4),
											ex_tFileInputDelimited_4));
								}

							} else {

								rowstate_tFileInputDelimited_4.setException(new RuntimeException(
										"Value is empty for column : 'rowNumber' in 'row4' connection, value is invalid or this column should be nullable or have a default value."));

							}

							if (rowstate_tFileInputDelimited_4.getException() != null) {
								throw rowstate_tFileInputDelimited_4.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_4_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_4 = true;

							System.err.println(e.getMessage());
							row4 = null;

						}

						/**
						 * [tFileInputDelimited_4 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_4 main ] start
						 */

						currentComponent = "tFileInputDelimited_4";

						tos_count_tFileInputDelimited_4++;

						/**
						 * [tFileInputDelimited_4 main ] stop
						 */

						/**
						 * [tFileInputDelimited_4 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_4";

						/**
						 * [tFileInputDelimited_4 process_data_begin ] stop
						 */
// Start of branch "row4"
						if (row4 != null) {

							/**
							 * [tMap_6 main ] start
							 */

							currentComponent = "tMap_6";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row4"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_6 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_6 = false;
							boolean mainRowRejected_tMap_6 = false;

							///////////////////////////////////////////////
							// Starting Lookup Table "row5"
							///////////////////////////////////////////////

							boolean forceLooprow5 = false;

							row5Struct row5ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_6) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_6 = false;

								row5HashKey.rowNumber = row4.rowNumber;

								row5HashKey.hashCodeDirty = true;

								tHash_Lookup_row5.lookup(row5HashKey);

							} // G_TM_M_020

							if (tHash_Lookup_row5 != null && tHash_Lookup_row5.getCount(row5HashKey) > 1) { // G 071

								// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup 'row5'
								// and it contains more one result from keys : row5.rowNumber = '" +
								// row5HashKey.rowNumber + "'");
							} // G 071

							row5Struct row5 = null;

							row5Struct fromLookup_row5 = null;
							row5 = row5Default;

							if (tHash_Lookup_row5 != null && tHash_Lookup_row5.hasNext()) { // G 099

								fromLookup_row5 = tHash_Lookup_row5.next();

							} // G 099

							if (fromLookup_row5 != null) {
								row5 = fromLookup_row5;
							}

							// ###############################
							{ // start of Var scope

								// ###############################
								// # Vars tables

								Var__tMap_6__Struct Var = Var__tMap_6;// ###############################
								// ###############################
								// # Output tables

								out_planning = null;

// # Output table : 'out_planning'
// # Filter conditions 
								if (

								!"".equals(row5.ligne)

								) {
									out_planning_tmp.rowNumber = row4.rowNumber;
									out_planning_tmp.ID_PLANNING = row4.ID;
									out_planning_tmp.nom_ressource = row4.NAME;
									out_planning_tmp.date_courte = row5.ligne;
									out_planning_tmp.planning = "".equals(row4.ligne) ? "1" : row4.ligne;
									out_planning_tmp.date_trt = Utils.getDateTraitement();
									out_planning = out_planning_tmp;
								} // closing filter/reject
// ###############################

							} // end of Var scope

							rejectedInnerJoin_tMap_6 = false;

							tos_count_tMap_6++;

							/**
							 * [tMap_6 main ] stop
							 */

							/**
							 * [tMap_6 process_data_begin ] start
							 */

							currentComponent = "tMap_6";

							/**
							 * [tMap_6 process_data_begin ] stop
							 */
// Start of branch "out_planning"
							if (out_planning != null) {

								/**
								 * [tReplaceList_1 main ] start
								 */

								currentComponent = "tReplaceList_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "out_planning"

									);
								}

								String inputFlow_tReplaceList_1_planning = (null != out_planning.planning)
										? String.valueOf(out_planning.planning)
										: null;

								if (null != inputFlow_tReplaceList_1_planning) {
									for (Object o : replace_tReplaceList_1.keySet()) {
										if (o.getClass().getSimpleName().equals("String")) {
											String searchtReplaceList_1 = String.valueOf(o);
											if (replace_tReplaceList_1.get(o) == null || replace_tReplaceList_1.get(o)
													.getClass().getSimpleName().equals("String")) {
												String replacetReplaceList_1 = (null != replace_tReplaceList_1.get(o))
														? String.valueOf(replace_tReplaceList_1.get(o))
														: "";
												final String searchPatterntReplaceList_1 = java.util.regex.Pattern
														.quote(searchtReplaceList_1);
												inputFlow_tReplaceList_1_planning = inputFlow_tReplaceList_1_planning
														.replaceAll(searchPatterntReplaceList_1, replacetReplaceList_1);
											}
										}
									}
								}
								if (null == inputFlow_tReplaceList_1_planning) {
									out_planning.planning = null;
								} else {
									out_planning.planning = String.valueOf(inputFlow_tReplaceList_1_planning);
								}

								row7 = out_planning;

								tos_count_tReplaceList_1++;

								/**
								 * [tReplaceList_1 main ] stop
								 */

								/**
								 * [tReplaceList_1 process_data_begin ] start
								 */

								currentComponent = "tReplaceList_1";

								/**
								 * [tReplaceList_1 process_data_begin ] stop
								 */

								/**
								 * [tMap_8 main ] start
								 */

								currentComponent = "tMap_8";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "row7"

									);
								}

								boolean hasCasePrimitiveKeyWithNull_tMap_8 = false;

								// ###############################
								// # Input tables (lookups)
								boolean rejectedInnerJoin_tMap_8 = false;
								boolean mainRowRejected_tMap_8 = false;

								// ###############################
								{ // start of Var scope

									// ###############################
									// # Vars tables

									Var__tMap_8__Struct Var = Var__tMap_8;// ###############################
									// ###############################
									// # Output tables

									out_qualit = null;

// # Output table : 'out_qualit'
									out_qualit_tmp.rowNumber = row7.rowNumber;
									out_qualit_tmp.ID_PLANNING = row7.ID_PLANNING;
									out_qualit_tmp.nom_ressource = row7.nom_ressource;
									out_qualit_tmp.date_courte = row7.date_courte;
									out_qualit_tmp.planning = "".equals(row7.planning) ? "1"
											: row7.planning.endsWith("  -  ")
													? StringHandling.LEFT(row7.planning, row7.planning.length() - 5)
													: row7.planning.startsWith("  -  ")
															? StringHandling.RIGHT(row7.planning,
																	row7.planning.length() - 5)
															: row7.planning;
									out_qualit_tmp.date_trt = row7.date_trt;
									out_qualit = out_qualit_tmp;
// ###############################

								} // end of Var scope

								rejectedInnerJoin_tMap_8 = false;

								tos_count_tMap_8++;

								/**
								 * [tMap_8 main ] stop
								 */

								/**
								 * [tMap_8 process_data_begin ] start
								 */

								currentComponent = "tMap_8";

								/**
								 * [tMap_8 process_data_begin ] stop
								 */
// Start of branch "out_qualit"
								if (out_qualit != null) {

									/**
									 * [tFileOutputDelimited_2 main ] start
									 */

									currentComponent = "tFileOutputDelimited_2";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "out_qualit"

										);
									}

									StringBuilder sb_tFileOutputDelimited_2 = new StringBuilder();
									sb_tFileOutputDelimited_2.append(out_qualit.rowNumber);
									sb_tFileOutputDelimited_2.append(OUT_DELIM_tFileOutputDelimited_2);
									if (out_qualit.ID_PLANNING != null) {
										sb_tFileOutputDelimited_2.append(out_qualit.ID_PLANNING);
									}
									sb_tFileOutputDelimited_2.append(OUT_DELIM_tFileOutputDelimited_2);
									if (out_qualit.nom_ressource != null) {
										sb_tFileOutputDelimited_2.append(out_qualit.nom_ressource);
									}
									sb_tFileOutputDelimited_2.append(OUT_DELIM_tFileOutputDelimited_2);
									if (out_qualit.date_courte != null) {
										sb_tFileOutputDelimited_2.append(out_qualit.date_courte);
									}
									sb_tFileOutputDelimited_2.append(OUT_DELIM_tFileOutputDelimited_2);
									if (out_qualit.planning != null) {
										sb_tFileOutputDelimited_2.append(out_qualit.planning);
									}
									sb_tFileOutputDelimited_2.append(OUT_DELIM_tFileOutputDelimited_2);
									if (out_qualit.date_trt != null) {
										sb_tFileOutputDelimited_2
												.append(FormatterUtils.format_Date(out_qualit.date_trt, "dd-MM-yyyy"));
									}
									sb_tFileOutputDelimited_2.append(OUT_DELIM_ROWSEP_tFileOutputDelimited_2);

									nb_line_tFileOutputDelimited_2++;
									resourceMap.put("nb_line_tFileOutputDelimited_2", nb_line_tFileOutputDelimited_2);

									outtFileOutputDelimited_2.write(sb_tFileOutputDelimited_2.toString());

									tos_count_tFileOutputDelimited_2++;

									/**
									 * [tFileOutputDelimited_2 main ] stop
									 */

									/**
									 * [tFileOutputDelimited_2 process_data_begin ] start
									 */

									currentComponent = "tFileOutputDelimited_2";

									/**
									 * [tFileOutputDelimited_2 process_data_begin ] stop
									 */

									/**
									 * [tFileOutputDelimited_2 process_data_end ] start
									 */

									currentComponent = "tFileOutputDelimited_2";

									/**
									 * [tFileOutputDelimited_2 process_data_end ] stop
									 */

								} // End of branch "out_qualit"

								/**
								 * [tMap_8 process_data_end ] start
								 */

								currentComponent = "tMap_8";

								/**
								 * [tMap_8 process_data_end ] stop
								 */

								/**
								 * [tReplaceList_1 process_data_end ] start
								 */

								currentComponent = "tReplaceList_1";

								/**
								 * [tReplaceList_1 process_data_end ] stop
								 */

							} // End of branch "out_planning"

							/**
							 * [tMap_6 process_data_end ] start
							 */

							currentComponent = "tMap_6";

							/**
							 * [tMap_6 process_data_end ] stop
							 */

						} // End of branch "row4"

						/**
						 * [tFileInputDelimited_4 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_4";

						/**
						 * [tFileInputDelimited_4 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_4 end ] start
						 */

						currentComponent = "tFileInputDelimited_4";

					}
				} finally {
					if (!((Object) ("C:/Users/ntouman/Documents/PROJET BI INTERNE/TALEND/talend_15735983771629446324.tmp") instanceof java.io.InputStream)) {
						if (fid_tFileInputDelimited_4 != null) {
							fid_tFileInputDelimited_4.close();
						}
					}
					if (fid_tFileInputDelimited_4 != null) {
						globalMap.put("tFileInputDelimited_4_NB_LINE", fid_tFileInputDelimited_4.getRowNumber());

					}
				}

				ok_Hash.put("tFileInputDelimited_4", true);
				end_Hash.put("tFileInputDelimited_4", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_4 end ] stop
				 */

				/**
				 * [tMap_6 end ] start
				 */

				currentComponent = "tMap_6";

// ###############################
// # Lookup hashes releasing
				if (tHash_Lookup_row5 != null) {
					tHash_Lookup_row5.endGet();
				}
				globalMap.remove("tHash_Lookup_row5");

// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row4");
				}

				ok_Hash.put("tMap_6", true);
				end_Hash.put("tMap_6", System.currentTimeMillis());

				/**
				 * [tMap_6 end ] stop
				 */

				/**
				 * [tReplaceList_1 end ] start
				 */

				currentComponent = "tReplaceList_1";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_planning");
				}

				ok_Hash.put("tReplaceList_1", true);
				end_Hash.put("tReplaceList_1", System.currentTimeMillis());

				/**
				 * [tReplaceList_1 end ] stop
				 */

				/**
				 * [tMap_8 end ] start
				 */

				currentComponent = "tMap_8";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row7");
				}

				ok_Hash.put("tMap_8", true);
				end_Hash.put("tMap_8", System.currentTimeMillis());

				/**
				 * [tMap_8 end ] stop
				 */

				/**
				 * [tFileOutputDelimited_2 end ] start
				 */

				currentComponent = "tFileOutputDelimited_2";

				if (outtFileOutputDelimited_2 != null) {
					outtFileOutputDelimited_2.flush();
					outtFileOutputDelimited_2.close();
				}

				globalMap.put("tFileOutputDelimited_2_NB_LINE", nb_line_tFileOutputDelimited_2);
				globalMap.put("tFileOutputDelimited_2_FILE_NAME", fileName_tFileOutputDelimited_2);

				resourceMap.put("finish_tFileOutputDelimited_2", true);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_qualit");
				}

				ok_Hash.put("tFileOutputDelimited_2", true);
				end_Hash.put("tFileOutputDelimited_2", System.currentTimeMillis());

				/**
				 * [tFileOutputDelimited_2 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			// free memory for "tReplaceList_1"
			globalMap.remove("tHash_out_remplacement");

			// free memory for "tMap_6"
			globalMap.remove("tHash_Lookup_row5");

			try {

				/**
				 * [tFileInputDelimited_4 finally ] start
				 */

				currentComponent = "tFileInputDelimited_4";

				/**
				 * [tFileInputDelimited_4 finally ] stop
				 */

				/**
				 * [tMap_6 finally ] start
				 */

				currentComponent = "tMap_6";

				/**
				 * [tMap_6 finally ] stop
				 */

				/**
				 * [tReplaceList_1 finally ] start
				 */

				currentComponent = "tReplaceList_1";

				/**
				 * [tReplaceList_1 finally ] stop
				 */

				/**
				 * [tMap_8 finally ] start
				 */

				currentComponent = "tMap_8";

				/**
				 * [tMap_8 finally ] stop
				 */

				/**
				 * [tFileOutputDelimited_2 finally ] start
				 */

				currentComponent = "tFileOutputDelimited_2";

				if (resourceMap.get("finish_tFileOutputDelimited_2") == null) {

					java.io.Writer outtFileOutputDelimited_2 = (java.io.Writer) resourceMap
							.get("out_tFileOutputDelimited_2");
					if (outtFileOutputDelimited_2 != null) {
						outtFileOutputDelimited_2.flush();
						outtFileOutputDelimited_2.close();
					}

				}

				/**
				 * [tFileOutputDelimited_2 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_4_SUBPROCESS_STATE", 1);
	}

	public static class out_row_numberStruct implements routines.system.IPersistableRow<out_row_numberStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ID_NAME;

		public String getID_NAME() {
			return this.ID_NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		public Integer rowNumber;

		public Integer getRowNumber() {
			return this.rowNumber;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID_NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID_NAME = readString(dis);

					this.ligne = readString(dis);

					this.rowNumber = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ID_NAME, dos);

				// String

				writeString(this.ligne, dos);

				// Integer

				writeInteger(this.rowNumber, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ID_NAME, dos);

				// String

				writeString(this.ligne, dos);

				// Integer

				writeInteger(this.rowNumber, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_NAME=" + ID_NAME);
			sb.append(",ligne=" + ligne);
			sb.append(",rowNumber=" + String.valueOf(rowNumber));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_row_numberStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row1Struct implements routines.system.IPersistableRow<row1Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ID_NAME;

		public String getID_NAME() {
			return this.ID_NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID_NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID_NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ID_NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ID_NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_NAME=" + ID_NAME);
			sb.append(",ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row1Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class out_headerStruct implements routines.system.IPersistableRow<out_headerStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ID_NAME;

		public String getID_NAME() {
			return this.ID_NAME;
		}

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID_NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ID_NAME = readString(dis);

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ID_NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ID_NAME, dos);

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_NAME=" + ID_NAME);
			sb.append(",ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_headerStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class afficheStruct implements routines.system.IPersistableRow<afficheStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		public String ID_NAME;

		public String getID_NAME() {
			return this.ID_NAME;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

					this.ID_NAME = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

					this.ID_NAME = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ligne, dos);

				// String

				writeString(this.ID_NAME, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ligne, dos);

				// String

				writeString(this.ID_NAME, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ligne=" + ligne);
			sb.append(",ID_NAME=" + ID_NAME);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(afficheStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class in_headerStruct implements routines.system.IPersistableRow<in_headerStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String ligne;

		public String getLigne() {
			return this.ligne;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.ligne, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ligne=" + ligne);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(in_headerStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				in_headerStruct in_header = new in_headerStruct();
				out_headerStruct out_header = new out_headerStruct();
				row1Struct row1 = new row1Struct();
				out_row_numberStruct out_row_number = new out_row_numberStruct();
				afficheStruct affiche = new afficheStruct();

				/**
				 * [tBufferOutput_1 begin ] start
				 */

				ok_Hash.put("tBufferOutput_1", false);
				start_Hash.put("tBufferOutput_1", System.currentTimeMillis());

				currentComponent = "tBufferOutput_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_row_number");
				}

				int tos_count_tBufferOutput_1 = 0;

				/**
				 * [tBufferOutput_1 begin ] stop
				 */

				/**
				 * [tMap_4 begin ] start
				 */

				ok_Hash.put("tMap_4", false);
				start_Hash.put("tMap_4", System.currentTimeMillis());

				currentComponent = "tMap_4";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row1");
				}

				int tos_count_tMap_4 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_4__Struct {
					int vRowNumber;
				}
				Var__tMap_4__Struct Var__tMap_4 = new Var__tMap_4__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_row_numberStruct out_row_number_tmp = new out_row_numberStruct();
// ###############################

				/**
				 * [tMap_4 begin ] stop
				 */

				/**
				 * [tNormalize_1 begin ] start
				 */

				ok_Hash.put("tNormalize_1", false);
				start_Hash.put("tNormalize_1", System.currentTimeMillis());

				currentComponent = "tNormalize_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_header");
				}

				int tos_count_tNormalize_1 = 0;

				int lastNoEmptyIndex_tNormalize_1 = 0;
				int nb_line_tNormalize_1 = 0;
				String tmp_tNormalize_1 = null;
				StringBuilder currentRecord_tNormalize_1 = null;
				String[] normalizeRecord_tNormalize_1 = null;
				java.util.Set<String> recordSet_tNormalize_1 = new java.util.HashSet<String>();

				if (((String) ",").length() == 0) {
					throw new IllegalArgumentException("Field Separator must be assigned a char.");
				}

				/**
				 * [tNormalize_1 begin ] stop
				 */

				/**
				 * [tLogRow_1 begin ] start
				 */

				ok_Hash.put("tLogRow_1", false);
				start_Hash.put("tLogRow_1", System.currentTimeMillis());

				currentComponent = "tLogRow_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "affiche");
				}

				int tos_count_tLogRow_1 = 0;

				///////////////////////

				class Util_tLogRow_1 {

					String[] des_top = { ".", ".", "-", "+" };

					String[] des_head = { "|=", "=|", "-", "+" };

					String[] des_bottom = { "'", "'", "-", "+" };

					String name = "";

					java.util.List<String[]> list = new java.util.ArrayList<String[]>();

					int[] colLengths = new int[2];

					public void addRow(String[] row) {

						for (int i = 0; i < 2; i++) {
							if (row[i] != null) {
								colLengths[i] = Math.max(colLengths[i], row[i].length());
							}
						}
						list.add(row);
					}

					public void setTableName(String name) {

						this.name = name;
					}

					public StringBuilder format() {

						StringBuilder sb = new StringBuilder();

						sb.append(print(des_top));

						int totals = 0;
						for (int i = 0; i < colLengths.length; i++) {
							totals = totals + colLengths[i];
						}

						// name
						sb.append("|");
						int k = 0;
						for (k = 0; k < (totals + 1 - name.length()) / 2; k++) {
							sb.append(' ');
						}
						sb.append(name);
						for (int i = 0; i < totals + 1 - name.length() - k; i++) {
							sb.append(' ');
						}
						sb.append("|\n");

						// head and rows
						sb.append(print(des_head));
						for (int i = 0; i < list.size(); i++) {

							String[] row = list.get(i);

							java.util.Formatter formatter = new java.util.Formatter(new StringBuilder());

							StringBuilder sbformat = new StringBuilder();
							sbformat.append("|%1$-");
							sbformat.append(colLengths[0]);
							sbformat.append("s");

							sbformat.append("|%2$-");
							sbformat.append(colLengths[1]);
							sbformat.append("s");

							sbformat.append("|\n");

							formatter.format(sbformat.toString(), (Object[]) row);

							sb.append(formatter.toString());
							if (i == 0)
								sb.append(print(des_head)); // print the head
						}

						// end
						sb.append(print(des_bottom));
						return sb;
					}

					private StringBuilder print(String[] fillChars) {
						StringBuilder sb = new StringBuilder();
						// first column
						sb.append(fillChars[0]);
						for (int i = 0; i < colLengths[0] - fillChars[0].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);

						// last column
						for (int i = 0; i < colLengths[1] - fillChars[1].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[1]);
						sb.append("\n");
						return sb;
					}

					public boolean isTableEmpty() {
						if (list.size() > 1)
							return false;
						return true;
					}
				}
				Util_tLogRow_1 util_tLogRow_1 = new Util_tLogRow_1();
				util_tLogRow_1.setTableName("tLogRow_1");
				util_tLogRow_1.addRow(new String[] { "ligne", "ID_NAME", });
				StringBuilder strBuffer_tLogRow_1 = null;
				int nb_line_tLogRow_1 = 0;
///////////////////////    			

				/**
				 * [tLogRow_1 begin ] stop
				 */

				/**
				 * [tMap_1 begin ] start
				 */

				ok_Hash.put("tMap_1", false);
				start_Hash.put("tMap_1", System.currentTimeMillis());

				currentComponent = "tMap_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "in_header");
				}

				int tos_count_tMap_1 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_1__Struct {
				}
				Var__tMap_1__Struct Var__tMap_1 = new Var__tMap_1__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_headerStruct out_header_tmp = new out_headerStruct();
				afficheStruct affiche_tmp = new afficheStruct();
// ###############################

				/**
				 * [tMap_1 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_1 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_1", false);
				start_Hash.put("tFileInputDelimited_1", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_1";

				int tos_count_tFileInputDelimited_1 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_1 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_1 = 0;
				org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_1 = null;
				int limit_tFileInputDelimited_1 = 1;
				try {

					Object filename_tFileInputDelimited_1 = "C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv";
					if (filename_tFileInputDelimited_1 instanceof java.io.InputStream) {

						int footer_value_tFileInputDelimited_1 = 0, random_value_tFileInputDelimited_1 = -1;
						if (footer_value_tFileInputDelimited_1 > 0 || random_value_tFileInputDelimited_1 > 0) {
							throw new java.lang.Exception(
									"When the input source is a stream,footer and random shouldn't be bigger than 0.");
						}

					}
					try {
						fid_tFileInputDelimited_1 = new org.talend.fileprocess.FileInputDelimited(
								"C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv", "UTF-8", ";", "\n",
								true, 3, 0, limit_tFileInputDelimited_1, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_1 != null && fid_tFileInputDelimited_1.nextRecord()) {
						rowstate_tFileInputDelimited_1.reset();

						in_header = null;

						boolean whetherReject_tFileInputDelimited_1 = false;
						in_header = new in_headerStruct();
						try {

							int columnIndexWithD_tFileInputDelimited_1 = 0;

							columnIndexWithD_tFileInputDelimited_1 = 0;

							in_header.ligne = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							if (rowstate_tFileInputDelimited_1.getException() != null) {
								throw rowstate_tFileInputDelimited_1.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_1 = true;

							System.err.println(e.getMessage());
							in_header = null;

						}

						/**
						 * [tFileInputDelimited_1 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_1 main ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						tos_count_tFileInputDelimited_1++;

						/**
						 * [tFileInputDelimited_1 main ] stop
						 */

						/**
						 * [tFileInputDelimited_1 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						/**
						 * [tFileInputDelimited_1 process_data_begin ] stop
						 */
// Start of branch "in_header"
						if (in_header != null) {

							/**
							 * [tMap_1 main ] start
							 */

							currentComponent = "tMap_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "in_header"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_1 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_1 = false;
							boolean mainRowRejected_tMap_1 = false;

							// ###############################
							{ // start of Var scope

								// ###############################
								// # Vars tables

								Var__tMap_1__Struct Var = Var__tMap_1;// ###############################
								// ###############################
								// # Output tables

								out_header = null;
								affiche = null;

// # Output table : 'out_header'
								out_header_tmp.ID_NAME = in_header.ligne.substring(0,
										in_header.ligne.replaceFirst(",", ";").replaceFirst(",", "|").indexOf("|"))
										.replaceFirst(",", ";");
								out_header_tmp.ligne = in_header.ligne.substring(
										in_header.ligne.replaceFirst(",", ";").replaceFirst(",", "|").indexOf("|"));
								out_header = out_header_tmp;

// # Output table : 'affiche'
								affiche_tmp.ligne = in_header.ligne.substring(
										in_header.ligne.replaceFirst(",", ";").replaceFirst(",", "|").indexOf("|"));
								affiche_tmp.ID_NAME = in_header.ligne.substring(0,
										in_header.ligne.replaceFirst(",", ";").replaceFirst(",", "|").indexOf("|"))
										.replaceFirst(",", ";");
								affiche = affiche_tmp;
// ###############################

							} // end of Var scope

							rejectedInnerJoin_tMap_1 = false;

							tos_count_tMap_1++;

							/**
							 * [tMap_1 main ] stop
							 */

							/**
							 * [tMap_1 process_data_begin ] start
							 */

							currentComponent = "tMap_1";

							/**
							 * [tMap_1 process_data_begin ] stop
							 */
// Start of branch "out_header"
							if (out_header != null) {

								/**
								 * [tNormalize_1 main ] start
								 */

								currentComponent = "tNormalize_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "out_header"

									);
								}

								normalizeRecord_tNormalize_1 = new String[1];
								if (out_header.ligne != null) {
									if ("".equals(out_header.ligne)) {
										normalizeRecord_tNormalize_1[0] = "";
									} else {

										normalizeRecord_tNormalize_1 = out_header.ligne.split(",", -1);

									}
								}
								lastNoEmptyIndex_tNormalize_1 = normalizeRecord_tNormalize_1.length;

								for (int i_tNormalize_1 = 0; i_tNormalize_1 < lastNoEmptyIndex_tNormalize_1; i_tNormalize_1++) {

									currentRecord_tNormalize_1 = new StringBuilder();
									nb_line_tNormalize_1++;

									row1.ID_NAME = out_header.ID_NAME;

									row1.ligne = normalizeRecord_tNormalize_1[i_tNormalize_1];

									tos_count_tNormalize_1++;

									/**
									 * [tNormalize_1 main ] stop
									 */

									/**
									 * [tNormalize_1 process_data_begin ] start
									 */

									currentComponent = "tNormalize_1";

									/**
									 * [tNormalize_1 process_data_begin ] stop
									 */

									/**
									 * [tMap_4 main ] start
									 */

									currentComponent = "tMap_4";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "row1"

										);
									}

									boolean hasCasePrimitiveKeyWithNull_tMap_4 = false;

									// ###############################
									// # Input tables (lookups)
									boolean rejectedInnerJoin_tMap_4 = false;
									boolean mainRowRejected_tMap_4 = false;

									// ###############################
									{ // start of Var scope

										// ###############################
										// # Vars tables

										Var__tMap_4__Struct Var = Var__tMap_4;
										Var.vRowNumber = Numeric.sequence("rowNumber", 1, 1);// ###############################
										// ###############################
										// # Output tables

										out_row_number = null;

// # Output table : 'out_row_number'
										out_row_number_tmp.ID_NAME = row1.ID_NAME;
										out_row_number_tmp.ligne = row1.ligne;
										out_row_number_tmp.rowNumber = Var.vRowNumber;
										out_row_number = out_row_number_tmp;
// ###############################

									} // end of Var scope

									rejectedInnerJoin_tMap_4 = false;

									tos_count_tMap_4++;

									/**
									 * [tMap_4 main ] stop
									 */

									/**
									 * [tMap_4 process_data_begin ] start
									 */

									currentComponent = "tMap_4";

									/**
									 * [tMap_4 process_data_begin ] stop
									 */
// Start of branch "out_row_number"
									if (out_row_number != null) {

										/**
										 * [tBufferOutput_1 main ] start
										 */

										currentComponent = "tBufferOutput_1";

										if (execStat) {
											runStat.updateStatOnConnection(iterateId, 1, 1

													, "out_row_number"

											);
										}

										String[] row_tBufferOutput_1 = new String[] { "", "", "", };
										if (out_row_number.ID_NAME != null) {

											row_tBufferOutput_1[0] = out_row_number.ID_NAME;

										} else {
											row_tBufferOutput_1[0] = null;
										}
										if (out_row_number.ligne != null) {

											row_tBufferOutput_1[1] = out_row_number.ligne;

										} else {
											row_tBufferOutput_1[1] = null;
										}
										if (out_row_number.rowNumber != null) {

											row_tBufferOutput_1[2] = String.valueOf(out_row_number.rowNumber);

										} else {
											row_tBufferOutput_1[2] = null;
										}
										globalBuffer.add(row_tBufferOutput_1);

										tos_count_tBufferOutput_1++;

										/**
										 * [tBufferOutput_1 main ] stop
										 */

										/**
										 * [tBufferOutput_1 process_data_begin ] start
										 */

										currentComponent = "tBufferOutput_1";

										/**
										 * [tBufferOutput_1 process_data_begin ] stop
										 */

										/**
										 * [tBufferOutput_1 process_data_end ] start
										 */

										currentComponent = "tBufferOutput_1";

										/**
										 * [tBufferOutput_1 process_data_end ] stop
										 */

									} // End of branch "out_row_number"

									/**
									 * [tMap_4 process_data_end ] start
									 */

									currentComponent = "tMap_4";

									/**
									 * [tMap_4 process_data_end ] stop
									 */
									// end for
								}

								/**
								 * [tNormalize_1 process_data_end ] start
								 */

								currentComponent = "tNormalize_1";

								/**
								 * [tNormalize_1 process_data_end ] stop
								 */

							} // End of branch "out_header"

// Start of branch "affiche"
							if (affiche != null) {

								/**
								 * [tLogRow_1 main ] start
								 */

								currentComponent = "tLogRow_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "affiche"

									);
								}

///////////////////////		

								String[] row_tLogRow_1 = new String[2];

								if (affiche.ligne != null) { //
									row_tLogRow_1[0] = String.valueOf(affiche.ligne);

								} //

								if (affiche.ID_NAME != null) { //
									row_tLogRow_1[1] = String.valueOf(affiche.ID_NAME);

								} //

								util_tLogRow_1.addRow(row_tLogRow_1);
								nb_line_tLogRow_1++;
//////

//////                    

///////////////////////    			

								tos_count_tLogRow_1++;

								/**
								 * [tLogRow_1 main ] stop
								 */

								/**
								 * [tLogRow_1 process_data_begin ] start
								 */

								currentComponent = "tLogRow_1";

								/**
								 * [tLogRow_1 process_data_begin ] stop
								 */

								/**
								 * [tLogRow_1 process_data_end ] start
								 */

								currentComponent = "tLogRow_1";

								/**
								 * [tLogRow_1 process_data_end ] stop
								 */

							} // End of branch "affiche"

							/**
							 * [tMap_1 process_data_end ] start
							 */

							currentComponent = "tMap_1";

							/**
							 * [tMap_1 process_data_end ] stop
							 */

						} // End of branch "in_header"

						/**
						 * [tFileInputDelimited_1 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_1";

						/**
						 * [tFileInputDelimited_1 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_1 end ] start
						 */

						currentComponent = "tFileInputDelimited_1";

					}
				} finally {
					if (!((Object) ("C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv") instanceof java.io.InputStream)) {
						if (fid_tFileInputDelimited_1 != null) {
							fid_tFileInputDelimited_1.close();
						}
					}
					if (fid_tFileInputDelimited_1 != null) {
						globalMap.put("tFileInputDelimited_1_NB_LINE", fid_tFileInputDelimited_1.getRowNumber());

					}
				}

				ok_Hash.put("tFileInputDelimited_1", true);
				end_Hash.put("tFileInputDelimited_1", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_1 end ] stop
				 */

				/**
				 * [tMap_1 end ] start
				 */

				currentComponent = "tMap_1";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "in_header");
				}

				ok_Hash.put("tMap_1", true);
				end_Hash.put("tMap_1", System.currentTimeMillis());

				/**
				 * [tMap_1 end ] stop
				 */

				/**
				 * [tNormalize_1 end ] start
				 */

				currentComponent = "tNormalize_1";

				globalMap.put("tNormalize_1_NB_LINE", nb_line_tNormalize_1);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_header");
				}

				ok_Hash.put("tNormalize_1", true);
				end_Hash.put("tNormalize_1", System.currentTimeMillis());

				/**
				 * [tNormalize_1 end ] stop
				 */

				/**
				 * [tMap_4 end ] start
				 */

				currentComponent = "tMap_4";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row1");
				}

				ok_Hash.put("tMap_4", true);
				end_Hash.put("tMap_4", System.currentTimeMillis());

				/**
				 * [tMap_4 end ] stop
				 */

				/**
				 * [tBufferOutput_1 end ] start
				 */

				currentComponent = "tBufferOutput_1";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_row_number");
				}

				ok_Hash.put("tBufferOutput_1", true);
				end_Hash.put("tBufferOutput_1", System.currentTimeMillis());

				/**
				 * [tBufferOutput_1 end ] stop
				 */

				/**
				 * [tLogRow_1 end ] start
				 */

				currentComponent = "tLogRow_1";

//////

				java.io.PrintStream consoleOut_tLogRow_1 = null;
				if (globalMap.get("tLogRow_CONSOLE") != null) {
					consoleOut_tLogRow_1 = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
				} else {
					consoleOut_tLogRow_1 = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
					globalMap.put("tLogRow_CONSOLE", consoleOut_tLogRow_1);
				}

				consoleOut_tLogRow_1.println(util_tLogRow_1.format().toString());
				consoleOut_tLogRow_1.flush();
//////
				globalMap.put("tLogRow_1_NB_LINE", nb_line_tLogRow_1);

///////////////////////    			

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "affiche");
				}

				ok_Hash.put("tLogRow_1", true);
				end_Hash.put("tLogRow_1", System.currentTimeMillis());

				/**
				 * [tLogRow_1 end ] stop
				 */

			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tFileInputDelimited_1:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk5", 0, "ok");
			}

			tCreateTemporaryFile_1Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tFileInputDelimited_1 finally ] start
				 */

				currentComponent = "tFileInputDelimited_1";

				/**
				 * [tFileInputDelimited_1 finally ] stop
				 */

				/**
				 * [tMap_1 finally ] start
				 */

				currentComponent = "tMap_1";

				/**
				 * [tMap_1 finally ] stop
				 */

				/**
				 * [tNormalize_1 finally ] start
				 */

				currentComponent = "tNormalize_1";

				/**
				 * [tNormalize_1 finally ] stop
				 */

				/**
				 * [tMap_4 finally ] start
				 */

				currentComponent = "tMap_4";

				/**
				 * [tMap_4 finally ] stop
				 */

				/**
				 * [tBufferOutput_1 finally ] start
				 */

				currentComponent = "tBufferOutput_1";

				/**
				 * [tBufferOutput_1 finally ] stop
				 */

				/**
				 * [tLogRow_1 finally ] start
				 */

				currentComponent = "tLogRow_1";

				/**
				 * [tLogRow_1 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", 1);
	}

	public static class out_remplacementStruct implements routines.system.IPersistableRow<out_remplacementStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String liste_place;

		public String getListe_place() {
			return this.liste_place;
		}

		public String vide;

		public String getVide() {
			return this.vide;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.liste_place = readString(dis);

					this.vide = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.liste_place = readString(dis);

					this.vide = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.liste_place, dos);

				// String

				writeString(this.vide, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.liste_place, dos);

				// String

				writeString(this.vide, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("liste_place=" + liste_place);
			sb.append(",vide=" + vide);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_remplacementStruct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row6Struct implements routines.system.IPersistableRow<row6Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_copie_agenda = new byte[0];
		static byte[] commonByteArray_BI_NEXT_copie_agenda = new byte[0];

		public String liste_place;

		public String getListe_place() {
			return this.liste_place;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_copie_agenda.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_copie_agenda.length == 0) {
						commonByteArray_BI_NEXT_copie_agenda = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_copie_agenda = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_copie_agenda, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_copie_agenda, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.liste_place = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_copie_agenda) {

				try {

					int length = 0;

					this.liste_place = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.liste_place, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.liste_place, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("liste_place=" + liste_place);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row6Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tFileInputDelimited_5Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputDelimited_5_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row6Struct row6 = new row6Struct();
				out_remplacementStruct out_remplacement = new out_remplacementStruct();

				/**
				 * [tHash_out_remplacement begin ] start
				 */

				ok_Hash.put("tHash_out_remplacement", false);
				start_Hash.put("tHash_out_remplacement", System.currentTimeMillis());

				currentComponent = "tHash_out_remplacement";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_remplacement");
				}

				int tos_count_tHash_out_remplacement = 0;

				java.util.Map<out_remplacementStruct, out_remplacementStruct> tHash_out_remplacement = new java.util.LinkedHashMap<out_remplacementStruct, out_remplacementStruct>();
				globalMap.put("tHash_out_remplacement", tHash_out_remplacement);

				/**
				 * [tHash_out_remplacement begin ] stop
				 */

				/**
				 * [tMap_7 begin ] start
				 */

				ok_Hash.put("tMap_7", false);
				start_Hash.put("tMap_7", System.currentTimeMillis());

				currentComponent = "tMap_7";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row6");
				}

				int tos_count_tMap_7 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_7__Struct {
				}
				Var__tMap_7__Struct Var__tMap_7 = new Var__tMap_7__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_remplacementStruct out_remplacement_tmp = new out_remplacementStruct();
// ###############################

				/**
				 * [tMap_7 begin ] stop
				 */

				/**
				 * [tFileInputDelimited_5 begin ] start
				 */

				ok_Hash.put("tFileInputDelimited_5", false);
				start_Hash.put("tFileInputDelimited_5", System.currentTimeMillis());

				currentComponent = "tFileInputDelimited_5";

				int tos_count_tFileInputDelimited_5 = 0;

				final routines.system.RowState rowstate_tFileInputDelimited_5 = new routines.system.RowState();

				int nb_line_tFileInputDelimited_5 = 0;
				int footer_tFileInputDelimited_5 = 0;
				int totalLinetFileInputDelimited_5 = 0;
				int limittFileInputDelimited_5 = -1;
				int lastLinetFileInputDelimited_5 = -1;

				char fieldSeparator_tFileInputDelimited_5[] = null;

				// support passing value (property: Field Separator) by 'context.fs' or
				// 'globalMap.get("fs")'.
				if (((String) ";").length() > 0) {
					fieldSeparator_tFileInputDelimited_5 = ((String) ";").toCharArray();
				} else {
					throw new IllegalArgumentException("Field Separator must be assigned a char.");
				}

				char rowSeparator_tFileInputDelimited_5[] = null;

				// support passing value (property: Row Separator) by 'context.rs' or
				// 'globalMap.get("rs")'.
				if (((String) "\n").length() > 0) {
					rowSeparator_tFileInputDelimited_5 = ((String) "\n").toCharArray();
				} else {
					throw new IllegalArgumentException("Row Separator must be assigned a char.");
				}

				Object filename_tFileInputDelimited_5 = /** Start field tFileInputDelimited_5:FILENAME */
						"D:/00_Production/Fichiers/in/OPERATION/liste_place.csv"/**
																				 * End field
																				 * tFileInputDelimited_5:FILENAME
																				 */
				;
				com.talend.csv.CSVReader csvReadertFileInputDelimited_5 = null;

				try {

					String[] rowtFileInputDelimited_5 = null;
					int currentLinetFileInputDelimited_5 = 0;
					int outputLinetFileInputDelimited_5 = 0;
					try {// TD110 begin
						if (filename_tFileInputDelimited_5 instanceof java.io.InputStream) {

							int footer_value_tFileInputDelimited_5 = 0;
							if (footer_value_tFileInputDelimited_5 > 0) {
								throw new java.lang.Exception(
										"When the input source is a stream,footer shouldn't be bigger than 0.");
							}

							csvReadertFileInputDelimited_5 = new com.talend.csv.CSVReader(
									(java.io.InputStream) filename_tFileInputDelimited_5,
									fieldSeparator_tFileInputDelimited_5[0], "UTF-8");
						} else {
							csvReadertFileInputDelimited_5 = new com.talend.csv.CSVReader(
									String.valueOf(filename_tFileInputDelimited_5),
									fieldSeparator_tFileInputDelimited_5[0], "UTF-8");
						}

						csvReadertFileInputDelimited_5.setTrimWhitespace(false);
						if ((rowSeparator_tFileInputDelimited_5[0] != '\n')
								&& (rowSeparator_tFileInputDelimited_5[0] != '\r'))
							csvReadertFileInputDelimited_5.setLineEnd("" + rowSeparator_tFileInputDelimited_5[0]);

						csvReadertFileInputDelimited_5.setQuoteChar('"');

						csvReadertFileInputDelimited_5.setEscapeChar(csvReadertFileInputDelimited_5.getQuoteChar());

						if (footer_tFileInputDelimited_5 > 0) {
							for (totalLinetFileInputDelimited_5 = 0; totalLinetFileInputDelimited_5 < 1; totalLinetFileInputDelimited_5++) {
								csvReadertFileInputDelimited_5.readNext();
							}
							csvReadertFileInputDelimited_5.setSkipEmptyRecords(false);
							while (csvReadertFileInputDelimited_5.readNext()) {

								totalLinetFileInputDelimited_5++;

							}
							int lastLineTemptFileInputDelimited_5 = totalLinetFileInputDelimited_5
									- footer_tFileInputDelimited_5 < 0 ? 0
											: totalLinetFileInputDelimited_5 - footer_tFileInputDelimited_5;
							if (lastLinetFileInputDelimited_5 > 0) {
								lastLinetFileInputDelimited_5 = lastLinetFileInputDelimited_5 < lastLineTemptFileInputDelimited_5
										? lastLinetFileInputDelimited_5
										: lastLineTemptFileInputDelimited_5;
							} else {
								lastLinetFileInputDelimited_5 = lastLineTemptFileInputDelimited_5;
							}

							csvReadertFileInputDelimited_5.close();
							if (filename_tFileInputDelimited_5 instanceof java.io.InputStream) {
								csvReadertFileInputDelimited_5 = new com.talend.csv.CSVReader(
										(java.io.InputStream) filename_tFileInputDelimited_5,
										fieldSeparator_tFileInputDelimited_5[0], "UTF-8");
							} else {
								csvReadertFileInputDelimited_5 = new com.talend.csv.CSVReader(
										String.valueOf(filename_tFileInputDelimited_5),
										fieldSeparator_tFileInputDelimited_5[0], "UTF-8");
							}
							csvReadertFileInputDelimited_5.setTrimWhitespace(false);
							if ((rowSeparator_tFileInputDelimited_5[0] != '\n')
									&& (rowSeparator_tFileInputDelimited_5[0] != '\r'))
								csvReadertFileInputDelimited_5.setLineEnd("" + rowSeparator_tFileInputDelimited_5[0]);

							csvReadertFileInputDelimited_5.setQuoteChar('"');

							csvReadertFileInputDelimited_5.setEscapeChar(csvReadertFileInputDelimited_5.getQuoteChar());

						}

						if (limittFileInputDelimited_5 != 0) {
							for (currentLinetFileInputDelimited_5 = 0; currentLinetFileInputDelimited_5 < 1; currentLinetFileInputDelimited_5++) {
								csvReadertFileInputDelimited_5.readNext();
							}
						}
						csvReadertFileInputDelimited_5.setSkipEmptyRecords(false);

					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_5_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					} // TD110 end

					while (limittFileInputDelimited_5 != 0 && csvReadertFileInputDelimited_5 != null
							&& csvReadertFileInputDelimited_5.readNext()) {
						rowstate_tFileInputDelimited_5.reset();

						rowtFileInputDelimited_5 = csvReadertFileInputDelimited_5.getValues();

						currentLinetFileInputDelimited_5++;

						if (lastLinetFileInputDelimited_5 > -1
								&& currentLinetFileInputDelimited_5 > lastLinetFileInputDelimited_5) {
							break;
						}
						outputLinetFileInputDelimited_5++;
						if (limittFileInputDelimited_5 > 0
								&& outputLinetFileInputDelimited_5 > limittFileInputDelimited_5) {
							break;
						}

						row6 = null;

						boolean whetherReject_tFileInputDelimited_5 = false;
						row6 = new row6Struct();
						try {

							char fieldSeparator_tFileInputDelimited_5_ListType[] = null;
							// support passing value (property: Field Separator) by 'context.fs' or
							// 'globalMap.get("fs")'.
							if (((String) ";").length() > 0) {
								fieldSeparator_tFileInputDelimited_5_ListType = ((String) ";").toCharArray();
							} else {
								throw new IllegalArgumentException("Field Separator must be assigned a char.");
							}
							if (rowtFileInputDelimited_5.length == 1 && ("\015").equals(rowtFileInputDelimited_5[0])) {// empty
																														// line
																														// when
																														// row
																														// separator
																														// is
																														// '\n'

								row6.liste_place = null;

							} else {

								int columnIndexWithD_tFileInputDelimited_5 = 0; // Column Index

								columnIndexWithD_tFileInputDelimited_5 = 0;

								if (columnIndexWithD_tFileInputDelimited_5 < rowtFileInputDelimited_5.length) {

									row6.liste_place = rowtFileInputDelimited_5[columnIndexWithD_tFileInputDelimited_5];

								} else {

									row6.liste_place = null;

								}

							}

							if (rowstate_tFileInputDelimited_5.getException() != null) {
								throw rowstate_tFileInputDelimited_5.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_5_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_5 = true;

							System.err.println(e.getMessage());
							row6 = null;

							globalMap.put("tFileInputDelimited_5_ERROR_MESSAGE", e.getMessage());

						}

						/**
						 * [tFileInputDelimited_5 begin ] stop
						 */

						/**
						 * [tFileInputDelimited_5 main ] start
						 */

						currentComponent = "tFileInputDelimited_5";

						tos_count_tFileInputDelimited_5++;

						/**
						 * [tFileInputDelimited_5 main ] stop
						 */

						/**
						 * [tFileInputDelimited_5 process_data_begin ] start
						 */

						currentComponent = "tFileInputDelimited_5";

						/**
						 * [tFileInputDelimited_5 process_data_begin ] stop
						 */
// Start of branch "row6"
						if (row6 != null) {

							/**
							 * [tMap_7 main ] start
							 */

							currentComponent = "tMap_7";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row6"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_7 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_7 = false;
							boolean mainRowRejected_tMap_7 = false;

							// ###############################
							{ // start of Var scope

								// ###############################
								// # Vars tables

								Var__tMap_7__Struct Var = Var__tMap_7;// ###############################
								// ###############################
								// # Output tables

								out_remplacement = null;

// # Output table : 'out_remplacement'
								out_remplacement_tmp.liste_place = row6.liste_place;
								out_remplacement_tmp.vide = "";
								out_remplacement = out_remplacement_tmp;
// ###############################

							} // end of Var scope

							rejectedInnerJoin_tMap_7 = false;

							tos_count_tMap_7++;

							/**
							 * [tMap_7 main ] stop
							 */

							/**
							 * [tMap_7 process_data_begin ] start
							 */

							currentComponent = "tMap_7";

							/**
							 * [tMap_7 process_data_begin ] stop
							 */
// Start of branch "out_remplacement"
							if (out_remplacement != null) {

								/**
								 * [tHash_out_remplacement main ] start
								 */

								currentComponent = "tHash_out_remplacement";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "out_remplacement"

									);
								}

								out_remplacementStruct out_remplacement_HashRow = new out_remplacementStruct();

								out_remplacement_HashRow.liste_place = out_remplacement.liste_place;
								out_remplacement_HashRow.vide = out_remplacement.vide;
								tHash_out_remplacement.put(out_remplacement_HashRow, out_remplacement_HashRow);

								tos_count_tHash_out_remplacement++;

								/**
								 * [tHash_out_remplacement main ] stop
								 */

								/**
								 * [tHash_out_remplacement process_data_begin ] start
								 */

								currentComponent = "tHash_out_remplacement";

								/**
								 * [tHash_out_remplacement process_data_begin ] stop
								 */

								/**
								 * [tHash_out_remplacement process_data_end ] start
								 */

								currentComponent = "tHash_out_remplacement";

								/**
								 * [tHash_out_remplacement process_data_end ] stop
								 */

							} // End of branch "out_remplacement"

							/**
							 * [tMap_7 process_data_end ] start
							 */

							currentComponent = "tMap_7";

							/**
							 * [tMap_7 process_data_end ] stop
							 */

						} // End of branch "row6"

						/**
						 * [tFileInputDelimited_5 process_data_end ] start
						 */

						currentComponent = "tFileInputDelimited_5";

						/**
						 * [tFileInputDelimited_5 process_data_end ] stop
						 */

						/**
						 * [tFileInputDelimited_5 end ] start
						 */

						currentComponent = "tFileInputDelimited_5";

						nb_line_tFileInputDelimited_5++;
					}

				} finally {
					if (!(filename_tFileInputDelimited_5 instanceof java.io.InputStream)) {
						if (csvReadertFileInputDelimited_5 != null) {
							csvReadertFileInputDelimited_5.close();
						}
					}
					if (csvReadertFileInputDelimited_5 != null) {
						globalMap.put("tFileInputDelimited_5_NB_LINE", nb_line_tFileInputDelimited_5);
					}

				}

				ok_Hash.put("tFileInputDelimited_5", true);
				end_Hash.put("tFileInputDelimited_5", System.currentTimeMillis());

				/**
				 * [tFileInputDelimited_5 end ] stop
				 */

				/**
				 * [tMap_7 end ] start
				 */

				currentComponent = "tMap_7";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row6");
				}

				ok_Hash.put("tMap_7", true);
				end_Hash.put("tMap_7", System.currentTimeMillis());

				/**
				 * [tMap_7 end ] stop
				 */

				/**
				 * [tHash_out_remplacement end ] start
				 */

				currentComponent = "tHash_out_remplacement";

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_remplacement");
				}

				ok_Hash.put("tHash_out_remplacement", true);
				end_Hash.put("tHash_out_remplacement", System.currentTimeMillis());

				/**
				 * [tHash_out_remplacement end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tFileInputDelimited_5 finally ] start
				 */

				currentComponent = "tFileInputDelimited_5";

				/**
				 * [tFileInputDelimited_5 finally ] stop
				 */

				/**
				 * [tMap_7 finally ] start
				 */

				currentComponent = "tMap_7";

				/**
				 * [tMap_7 finally ] stop
				 */

				/**
				 * [tHash_out_remplacement finally ] start
				 */

				currentComponent = "tHash_out_remplacement";

				/**
				 * [tHash_out_remplacement finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputDelimited_5_SUBPROCESS_STATE", 1);
	}

	public String resuming_logs_dir_path = null;
	public String resuming_checkpoint_path = null;
	public String parent_part_launcher = null;
	private String resumeEntryMethodName = null;
	private boolean globalResumeTicket = false;

	public boolean watch = false;
	// portStats is null, it means don't execute the statistics
	public Integer portStats = null;
	public int portTraces = 4334;
	public String clientHost;
	public String defaultClientHost = "localhost";
	public String contextStr = "DEV";
	public boolean isDefaultContext = true;
	public String pid = "0";
	public String rootPid = null;
	public String fatherPid = null;
	public String fatherNode = null;
	public long startTime = 0;
	public boolean isChildJob = false;
	public String log4jLevel = "";

	private boolean enableLogStash;

	private boolean execStat = true;

	private ThreadLocal<java.util.Map<String, String>> threadLocal = new ThreadLocal<java.util.Map<String, String>>() {
		protected java.util.Map<String, String> initialValue() {
			java.util.Map<String, String> threadRunResultMap = new java.util.HashMap<String, String>();
			threadRunResultMap.put("errorCode", null);
			threadRunResultMap.put("status", "");
			return threadRunResultMap;
		};
	};

	protected PropertiesWithType context_param = new PropertiesWithType();
	public java.util.Map<String, Object> parentContextMap = new java.util.HashMap<String, Object>();

	public String status = "";

	public static void main(String[] args) {
		final copie_agenda copie_agendaClass = new copie_agenda();

		int exitCode = copie_agendaClass.runJobInTOS(args);

		System.exit(exitCode);
	}

	public String[][] runJob(String[] args) {

		int exitCode = runJobInTOS(args);
		String[][] bufferValue = (String[][]) globalBuffer.toArray(new String[globalBuffer.size()][]);

		return bufferValue;
	}

	public boolean hastBufferOutputComponent() {
		boolean hastBufferOutput = false;

		hastBufferOutput = true;

		return hastBufferOutput;
	}

	public int runJobInTOS(String[] args) {
		// reset status
		status = "";

		String lastStr = "";
		for (String arg : args) {
			if (arg.equalsIgnoreCase("--context_param")) {
				lastStr = arg;
			} else if (lastStr.equals("")) {
				evalParam(arg);
			} else {
				evalParam(lastStr + " " + arg);
				lastStr = "";
			}
		}
		enableLogStash = "true".equalsIgnoreCase(System.getProperty("audit.enabled"));

		if (clientHost == null) {
			clientHost = defaultClientHost;
		}

		if (pid == null || "0".equals(pid)) {
			pid = TalendString.getAsciiRandomString(6);
		}

		if (rootPid == null) {
			rootPid = pid;
		}
		if (fatherPid == null) {
			fatherPid = pid;
		} else {
			isChildJob = true;
		}

		if (portStats != null) {
			// portStats = -1; //for testing
			if (portStats < 0 || portStats > 65535) {
				// issue:10869, the portStats is invalid, so this client socket can't open
				System.err.println("The statistics socket port " + portStats + " is invalid.");
				execStat = false;
			}
		} else {
			execStat = false;
		}
		boolean inOSGi = routines.system.BundleUtils.inOSGi();

		if (inOSGi) {
			java.util.Dictionary<String, Object> jobProperties = routines.system.BundleUtils.getJobProperties(jobName);

			if (jobProperties != null && jobProperties.get("context") != null) {
				contextStr = (String) jobProperties.get("context");
			}
		}

		try {
			// call job/subjob with an existing context, like: --context=production. if
			// without this parameter, there will use the default context instead.
			java.io.InputStream inContext = copie_agenda.class.getClassLoader()
					.getResourceAsStream("bi_next/copie_agenda_0_1/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = copie_agenda.class.getClassLoader()
						.getResourceAsStream("config/contexts/" + contextStr + ".properties");
			}
			if (inContext != null) {
				try {
					// defaultProps is in order to keep the original context value
					if (context != null && context.isEmpty()) {
						defaultProps.load(inContext);
						context = new ContextProperties(defaultProps);
					}
				} finally {
					inContext.close();
				}
			} else if (!isDefaultContext) {
				// print info and job continue to run, for case: context_param is not empty.
				System.err.println("Could not find the context " + contextStr);
			}

			if (!context_param.isEmpty()) {
				context.putAll(context_param);
				// set types for params from parentJobs
				for (Object key : context_param.keySet()) {
					String context_key = key.toString();
					String context_type = context_param.getContextType(context_key);
					context.setContextType(context_key, context_type);

				}
			}
			class ContextProcessing {
				private void processContext_0() {
					context.setContextType("file_in_client_id", "id_String");
					if (context.getStringValue("file_in_client_id") == null) {
						context.file_in_client_id = null;
					} else {
						context.file_in_client_id = (String) context.getProperty("file_in_client_id");
					}
					context.setContextType("file_in_google_drive", "id_String");
					if (context.getStringValue("file_in_google_drive") == null) {
						context.file_in_google_drive = null;
					} else {
						context.file_in_google_drive = (String) context.getProperty("file_in_google_drive");
					}
					context.setContextType("folder_archives_root", "id_String");
					if (context.getStringValue("folder_archives_root") == null) {
						context.folder_archives_root = null;
					} else {
						context.folder_archives_root = (String) context.getProperty("folder_archives_root");
					}
					context.setContextType("folder_in_root", "id_String");
					if (context.getStringValue("folder_in_root") == null) {
						context.folder_in_root = null;
					} else {
						context.folder_in_root = (String) context.getProperty("folder_in_root");
					}
					context.setContextType("folder_out_log_sequenceur", "id_String");
					if (context.getStringValue("folder_out_log_sequenceur") == null) {
						context.folder_out_log_sequenceur = null;
					} else {
						context.folder_out_log_sequenceur = (String) context.getProperty("folder_out_log_sequenceur");
					}
					context.setContextType("folder_out_root", "id_String");
					if (context.getStringValue("folder_out_root") == null) {
						context.folder_out_root = null;
					} else {
						context.folder_out_root = (String) context.getProperty("folder_out_root");
					}
					context.setContextType("script_python", "id_String");
					if (context.getStringValue("script_python") == null) {
						context.script_python = null;
					} else {
						context.script_python = (String) context.getProperty("script_python");
					}
					context.setContextType("MYSQL_ODS_AdditionalParams", "id_String");
					if (context.getStringValue("MYSQL_ODS_AdditionalParams") == null) {
						context.MYSQL_ODS_AdditionalParams = null;
					} else {
						context.MYSQL_ODS_AdditionalParams = (String) context.getProperty("MYSQL_ODS_AdditionalParams");
					}
					context.setContextType("MYSQL_ODS_Database", "id_String");
					if (context.getStringValue("MYSQL_ODS_Database") == null) {
						context.MYSQL_ODS_Database = null;
					} else {
						context.MYSQL_ODS_Database = (String) context.getProperty("MYSQL_ODS_Database");
					}
					context.setContextType("MYSQL_ODS_Login", "id_String");
					if (context.getStringValue("MYSQL_ODS_Login") == null) {
						context.MYSQL_ODS_Login = null;
					} else {
						context.MYSQL_ODS_Login = (String) context.getProperty("MYSQL_ODS_Login");
					}
					context.setContextType("MYSQL_ODS_Password", "id_Password");
					if (context.getStringValue("MYSQL_ODS_Password") == null) {
						context.MYSQL_ODS_Password = null;
					} else {
						String pwd_MYSQL_ODS_Password_value = context.getProperty("MYSQL_ODS_Password");
						context.MYSQL_ODS_Password = null;
						if (pwd_MYSQL_ODS_Password_value != null) {
							if (context_param.containsKey("MYSQL_ODS_Password")) {// no need to decrypt if it come from
																					// program argument or parent job
																					// runtime
								context.MYSQL_ODS_Password = pwd_MYSQL_ODS_Password_value;
							} else if (!pwd_MYSQL_ODS_Password_value.isEmpty()) {
								try {
									context.MYSQL_ODS_Password = routines.system.PasswordEncryptUtil
											.decryptPassword(pwd_MYSQL_ODS_Password_value);
									context.put("MYSQL_ODS_Password", context.MYSQL_ODS_Password);
								} catch (java.lang.RuntimeException e) {
									// do nothing
								}
							}
						}
					}
					context.setContextType("MYSQL_ODS_Port", "id_String");
					if (context.getStringValue("MYSQL_ODS_Port") == null) {
						context.MYSQL_ODS_Port = null;
					} else {
						context.MYSQL_ODS_Port = (String) context.getProperty("MYSQL_ODS_Port");
					}
					context.setContextType("MYSQL_ODS_Server", "id_String");
					if (context.getStringValue("MYSQL_ODS_Server") == null) {
						context.MYSQL_ODS_Server = null;
					} else {
						context.MYSQL_ODS_Server = (String) context.getProperty("MYSQL_ODS_Server");
					}
					context.setContextType("SERVICE_OPCON_accessToken", "id_String");
					if (context.getStringValue("SERVICE_OPCON_accessToken") == null) {
						context.SERVICE_OPCON_accessToken = null;
					} else {
						context.SERVICE_OPCON_accessToken = (String) context.getProperty("SERVICE_OPCON_accessToken");
					}
					context.setContextType("SERVICE_OPCON_applicationName", "id_String");
					if (context.getStringValue("SERVICE_OPCON_applicationName") == null) {
						context.SERVICE_OPCON_applicationName = null;
					} else {
						context.SERVICE_OPCON_applicationName = (String) context
								.getProperty("SERVICE_OPCON_applicationName");
					}
					context.setContextType("SERVICE_OPCON_clientId", "id_String");
					if (context.getStringValue("SERVICE_OPCON_clientId") == null) {
						context.SERVICE_OPCON_clientId = null;
					} else {
						context.SERVICE_OPCON_clientId = (String) context.getProperty("SERVICE_OPCON_clientId");
					}
					context.setContextType("SERVICE_OPCON_clientSecret", "id_Password");
					if (context.getStringValue("SERVICE_OPCON_clientSecret") == null) {
						context.SERVICE_OPCON_clientSecret = null;
					} else {
						String pwd_SERVICE_OPCON_clientSecret_value = context.getProperty("SERVICE_OPCON_clientSecret");
						context.SERVICE_OPCON_clientSecret = null;
						if (pwd_SERVICE_OPCON_clientSecret_value != null) {
							if (context_param.containsKey("SERVICE_OPCON_clientSecret")) {// no need to decrypt if it
																							// come from program
																							// argument or parent job
																							// runtime
								context.SERVICE_OPCON_clientSecret = pwd_SERVICE_OPCON_clientSecret_value;
							} else if (!pwd_SERVICE_OPCON_clientSecret_value.isEmpty()) {
								try {
									context.SERVICE_OPCON_clientSecret = routines.system.PasswordEncryptUtil
											.decryptPassword(pwd_SERVICE_OPCON_clientSecret_value);
									context.put("SERVICE_OPCON_clientSecret", context.SERVICE_OPCON_clientSecret);
								} catch (java.lang.RuntimeException e) {
									// do nothing
								}
							}
						}
					}
					context.setContextType("SERVICE_OPCON_clientSecretFile", "id_String");
					if (context.getStringValue("SERVICE_OPCON_clientSecretFile") == null) {
						context.SERVICE_OPCON_clientSecretFile = null;
					} else {
						context.SERVICE_OPCON_clientSecretFile = (String) context
								.getProperty("SERVICE_OPCON_clientSecretFile");
					}
					context.setContextType("SERVICE_OPCON_datastorePath", "id_String");
					if (context.getStringValue("SERVICE_OPCON_datastorePath") == null) {
						context.SERVICE_OPCON_datastorePath = null;
					} else {
						context.SERVICE_OPCON_datastorePath = (String) context
								.getProperty("SERVICE_OPCON_datastorePath");
					}
					context.setContextType("SERVICE_OPCON_proxyHost", "id_String");
					if (context.getStringValue("SERVICE_OPCON_proxyHost") == null) {
						context.SERVICE_OPCON_proxyHost = null;
					} else {
						context.SERVICE_OPCON_proxyHost = (String) context.getProperty("SERVICE_OPCON_proxyHost");
					}
					context.setContextType("SERVICE_OPCON_proxyPort", "id_Integer");
					if (context.getStringValue("SERVICE_OPCON_proxyPort") == null) {
						context.SERVICE_OPCON_proxyPort = null;
					} else {
						try {
							context.SERVICE_OPCON_proxyPort = routines.system.ParserUtils
									.parseTo_Integer(context.getProperty("SERVICE_OPCON_proxyPort"));
						} catch (NumberFormatException e) {
							System.err.println(String.format("Null value will be used for context parameter %s: %s",
									"SERVICE_OPCON_proxyPort", e.getMessage()));
							context.SERVICE_OPCON_proxyPort = null;
						}
					}
					context.setContextType("SERVICE_OPCON_readTimeout", "id_Integer");
					if (context.getStringValue("SERVICE_OPCON_readTimeout") == null) {
						context.SERVICE_OPCON_readTimeout = null;
					} else {
						try {
							context.SERVICE_OPCON_readTimeout = routines.system.ParserUtils
									.parseTo_Integer(context.getProperty("SERVICE_OPCON_readTimeout"));
						} catch (NumberFormatException e) {
							System.err.println(String.format("Null value will be used for context parameter %s: %s",
									"SERVICE_OPCON_readTimeout", e.getMessage()));
							context.SERVICE_OPCON_readTimeout = null;
						}
					}
					context.setContextType("SERVICE_OPCON_serviceAccountFile", "id_String");
					if (context.getStringValue("SERVICE_OPCON_serviceAccountFile") == null) {
						context.SERVICE_OPCON_serviceAccountFile = null;
					} else {
						context.SERVICE_OPCON_serviceAccountFile = (String) context
								.getProperty("SERVICE_OPCON_serviceAccountFile");
					}
					context.setContextType("SERVICE_OPCON_sslAlgorithm", "id_String");
					if (context.getStringValue("SERVICE_OPCON_sslAlgorithm") == null) {
						context.SERVICE_OPCON_sslAlgorithm = null;
					} else {
						context.SERVICE_OPCON_sslAlgorithm = (String) context.getProperty("SERVICE_OPCON_sslAlgorithm");
					}
					context.setContextType("SERVICE_OPCON_sslTrustStore", "id_String");
					if (context.getStringValue("SERVICE_OPCON_sslTrustStore") == null) {
						context.SERVICE_OPCON_sslTrustStore = null;
					} else {
						context.SERVICE_OPCON_sslTrustStore = (String) context
								.getProperty("SERVICE_OPCON_sslTrustStore");
					}
					context.setContextType("SERVICE_OPCON_sslTrustStorePassword", "id_Password");
					if (context.getStringValue("SERVICE_OPCON_sslTrustStorePassword") == null) {
						context.SERVICE_OPCON_sslTrustStorePassword = null;
					} else {
						String pwd_SERVICE_OPCON_sslTrustStorePassword_value = context
								.getProperty("SERVICE_OPCON_sslTrustStorePassword");
						context.SERVICE_OPCON_sslTrustStorePassword = null;
						if (pwd_SERVICE_OPCON_sslTrustStorePassword_value != null) {
							if (context_param.containsKey("SERVICE_OPCON_sslTrustStorePassword")) {// no need to decrypt
																									// if it come from
																									// program argument
																									// or parent job
																									// runtime
								context.SERVICE_OPCON_sslTrustStorePassword = pwd_SERVICE_OPCON_sslTrustStorePassword_value;
							} else if (!pwd_SERVICE_OPCON_sslTrustStorePassword_value.isEmpty()) {
								try {
									context.SERVICE_OPCON_sslTrustStorePassword = routines.system.PasswordEncryptUtil
											.decryptPassword(pwd_SERVICE_OPCON_sslTrustStorePassword_value);
									context.put("SERVICE_OPCON_sslTrustStorePassword",
											context.SERVICE_OPCON_sslTrustStorePassword);
								} catch (java.lang.RuntimeException e) {
									// do nothing
								}
							}
						}
					}
					context.setContextType("log_application", "id_String");
					if (context.getStringValue("log_application") == null) {
						context.log_application = null;
					} else {
						context.log_application = (String) context.getProperty("log_application");
					}
					context.setContextType("log_body", "id_String");
					if (context.getStringValue("log_body") == null) {
						context.log_body = null;
					} else {
						context.log_body = (String) context.getProperty("log_body");
					}
					context.setContextType("log_detail", "id_String");
					if (context.getStringValue("log_detail") == null) {
						context.log_detail = null;
					} else {
						context.log_detail = (String) context.getProperty("log_detail");
					}
					context.setContextType("log_filename_formation", "id_String");
					if (context.getStringValue("log_filename_formation") == null) {
						context.log_filename_formation = null;
					} else {
						context.log_filename_formation = (String) context.getProperty("log_filename_formation");
					}
					context.setContextType("log_hostname", "id_String");
					if (context.getStringValue("log_hostname") == null) {
						context.log_hostname = null;
					} else {
						context.log_hostname = (String) context.getProperty("log_hostname");
					}
					context.setContextType("log_id", "id_Integer");
					if (context.getStringValue("log_id") == null) {
						context.log_id = null;
					} else {
						try {
							context.log_id = routines.system.ParserUtils.parseTo_Integer(context.getProperty("log_id"));
						} catch (NumberFormatException e) {
							System.err.println(String.format("Null value will be used for context parameter %s: %s",
									"log_id", e.getMessage()));
							context.log_id = null;
						}
					}
					context.setContextType("log_message", "id_String");
					if (context.getStringValue("log_message") == null) {
						context.log_message = null;
					} else {
						context.log_message = (String) context.getProperty("log_message");
					}
					context.setContextType("log_projet", "id_String");
					if (context.getStringValue("log_projet") == null) {
						context.log_projet = null;
					} else {
						context.log_projet = (String) context.getProperty("log_projet");
					}
					context.setContextType("log_statut", "id_String");
					if (context.getStringValue("log_statut") == null) {
						context.log_statut = null;
					} else {
						context.log_statut = (String) context.getProperty("log_statut");
					}
					context.setContextType("log_type_trt", "id_String");
					if (context.getStringValue("log_type_trt") == null) {
						context.log_type_trt = null;
					} else {
						context.log_type_trt = (String) context.getProperty("log_type_trt");
					}
					context.setContextType("log_url", "id_String");
					if (context.getStringValue("log_url") == null) {
						context.log_url = null;
					} else {
						context.log_url = (String) context.getProperty("log_url");
					}
				}

				public void processAllContext() {
					processContext_0();
				}
			}

			new ContextProcessing().processAllContext();
		} catch (java.io.IOException ie) {
			System.err.println("Could not load context " + contextStr);
			ie.printStackTrace();
		}

		// get context value from parent directly
		if (parentContextMap != null && !parentContextMap.isEmpty()) {
			if (parentContextMap.containsKey("file_in_client_id")) {
				context.file_in_client_id = (String) parentContextMap.get("file_in_client_id");
			}
			if (parentContextMap.containsKey("file_in_google_drive")) {
				context.file_in_google_drive = (String) parentContextMap.get("file_in_google_drive");
			}
			if (parentContextMap.containsKey("folder_archives_root")) {
				context.folder_archives_root = (String) parentContextMap.get("folder_archives_root");
			}
			if (parentContextMap.containsKey("folder_in_root")) {
				context.folder_in_root = (String) parentContextMap.get("folder_in_root");
			}
			if (parentContextMap.containsKey("folder_out_log_sequenceur")) {
				context.folder_out_log_sequenceur = (String) parentContextMap.get("folder_out_log_sequenceur");
			}
			if (parentContextMap.containsKey("folder_out_root")) {
				context.folder_out_root = (String) parentContextMap.get("folder_out_root");
			}
			if (parentContextMap.containsKey("script_python")) {
				context.script_python = (String) parentContextMap.get("script_python");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_AdditionalParams")) {
				context.MYSQL_ODS_AdditionalParams = (String) parentContextMap.get("MYSQL_ODS_AdditionalParams");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Database")) {
				context.MYSQL_ODS_Database = (String) parentContextMap.get("MYSQL_ODS_Database");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Login")) {
				context.MYSQL_ODS_Login = (String) parentContextMap.get("MYSQL_ODS_Login");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Password")) {
				context.MYSQL_ODS_Password = (java.lang.String) parentContextMap.get("MYSQL_ODS_Password");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Port")) {
				context.MYSQL_ODS_Port = (String) parentContextMap.get("MYSQL_ODS_Port");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Server")) {
				context.MYSQL_ODS_Server = (String) parentContextMap.get("MYSQL_ODS_Server");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_accessToken")) {
				context.SERVICE_OPCON_accessToken = (String) parentContextMap.get("SERVICE_OPCON_accessToken");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_applicationName")) {
				context.SERVICE_OPCON_applicationName = (String) parentContextMap.get("SERVICE_OPCON_applicationName");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_clientId")) {
				context.SERVICE_OPCON_clientId = (String) parentContextMap.get("SERVICE_OPCON_clientId");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_clientSecret")) {
				context.SERVICE_OPCON_clientSecret = (java.lang.String) parentContextMap
						.get("SERVICE_OPCON_clientSecret");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_clientSecretFile")) {
				context.SERVICE_OPCON_clientSecretFile = (String) parentContextMap
						.get("SERVICE_OPCON_clientSecretFile");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_datastorePath")) {
				context.SERVICE_OPCON_datastorePath = (String) parentContextMap.get("SERVICE_OPCON_datastorePath");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_proxyHost")) {
				context.SERVICE_OPCON_proxyHost = (String) parentContextMap.get("SERVICE_OPCON_proxyHost");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_proxyPort")) {
				context.SERVICE_OPCON_proxyPort = (Integer) parentContextMap.get("SERVICE_OPCON_proxyPort");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_readTimeout")) {
				context.SERVICE_OPCON_readTimeout = (Integer) parentContextMap.get("SERVICE_OPCON_readTimeout");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_serviceAccountFile")) {
				context.SERVICE_OPCON_serviceAccountFile = (String) parentContextMap
						.get("SERVICE_OPCON_serviceAccountFile");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_sslAlgorithm")) {
				context.SERVICE_OPCON_sslAlgorithm = (String) parentContextMap.get("SERVICE_OPCON_sslAlgorithm");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_sslTrustStore")) {
				context.SERVICE_OPCON_sslTrustStore = (String) parentContextMap.get("SERVICE_OPCON_sslTrustStore");
			}
			if (parentContextMap.containsKey("SERVICE_OPCON_sslTrustStorePassword")) {
				context.SERVICE_OPCON_sslTrustStorePassword = (java.lang.String) parentContextMap
						.get("SERVICE_OPCON_sslTrustStorePassword");
			}
			if (parentContextMap.containsKey("log_application")) {
				context.log_application = (String) parentContextMap.get("log_application");
			}
			if (parentContextMap.containsKey("log_body")) {
				context.log_body = (String) parentContextMap.get("log_body");
			}
			if (parentContextMap.containsKey("log_detail")) {
				context.log_detail = (String) parentContextMap.get("log_detail");
			}
			if (parentContextMap.containsKey("log_filename_formation")) {
				context.log_filename_formation = (String) parentContextMap.get("log_filename_formation");
			}
			if (parentContextMap.containsKey("log_hostname")) {
				context.log_hostname = (String) parentContextMap.get("log_hostname");
			}
			if (parentContextMap.containsKey("log_id")) {
				context.log_id = (Integer) parentContextMap.get("log_id");
			}
			if (parentContextMap.containsKey("log_message")) {
				context.log_message = (String) parentContextMap.get("log_message");
			}
			if (parentContextMap.containsKey("log_projet")) {
				context.log_projet = (String) parentContextMap.get("log_projet");
			}
			if (parentContextMap.containsKey("log_statut")) {
				context.log_statut = (String) parentContextMap.get("log_statut");
			}
			if (parentContextMap.containsKey("log_type_trt")) {
				context.log_type_trt = (String) parentContextMap.get("log_type_trt");
			}
			if (parentContextMap.containsKey("log_url")) {
				context.log_url = (String) parentContextMap.get("log_url");
			}
		}

		// Resume: init the resumeUtil
		resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
		resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
		resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
		parametersToEncrypt.add("MYSQL_ODS_Password");
		parametersToEncrypt.add("SERVICE_OPCON_clientSecret");
		parametersToEncrypt.add("SERVICE_OPCON_sslTrustStorePassword");
		// Resume: jobStart
		resumeUtil.addLog("JOB_STARTED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "",
				"", "", "", "", resumeUtil.convertToJsonText(context, parametersToEncrypt));

		if (execStat) {
			try {
				runStat.openSocket(!isChildJob);
				runStat.setAllPID(rootPid, fatherPid, pid, jobName);
				runStat.startThreadStat(clientHost, portStats);
				runStat.updateStatOnJob(RunStat.JOBSTART, fatherNode);
			} catch (java.io.IOException ioException) {
				ioException.printStackTrace();
			}
		}

		java.util.concurrent.ConcurrentHashMap<Object, Object> concurrentHashMap = new java.util.concurrent.ConcurrentHashMap<Object, Object>();
		globalMap.put("concurrentHashMap", concurrentHashMap);

		long startUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		long endUsedMemory = 0;
		long end = 0;

		startTime = System.currentTimeMillis();

		this.globalResumeTicket = true;// to run tPreJob

		this.globalResumeTicket = false;// to run others jobs

		try {
			errorCode = null;
			tFileInputDelimited_1Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputDelimited_1) {
			globalMap.put("tFileInputDelimited_1_SUBPROCESS_STATE", -1);

			e_tFileInputDelimited_1.printStackTrace();

		}

		this.globalResumeTicket = true;// to run tPostJob

		end = System.currentTimeMillis();

		if (watch) {
			System.out.println((end - startTime) + " milliseconds");
		}

		endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		if (false) {
			System.out
					.println((endUsedMemory - startUsedMemory) + " bytes memory increase when running : copie_agenda");
		}

		if (execStat) {
			runStat.updateStatOnJob(RunStat.JOBEND, fatherNode);
			runStat.stopThreadStat();
		}
		int returnCode = 0;

		if (errorCode == null) {
			returnCode = status != null && status.equals("failure") ? 1 : 0;
		} else {
			returnCode = errorCode.intValue();
		}
		resumeUtil.addLog("JOB_ENDED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "", "",
				"" + returnCode, "", "", "");

		return returnCode;

	}

	// only for OSGi env
	public void destroy() {

	}

	private java.util.Map<String, Object> getSharedConnections4REST() {
		java.util.Map<String, Object> connections = new java.util.HashMap<String, Object>();

		return connections;
	}

	private void evalParam(String arg) {
		if (arg.startsWith("--resuming_logs_dir_path")) {
			resuming_logs_dir_path = arg.substring(25);
		} else if (arg.startsWith("--resuming_checkpoint_path")) {
			resuming_checkpoint_path = arg.substring(27);
		} else if (arg.startsWith("--parent_part_launcher")) {
			parent_part_launcher = arg.substring(23);
		} else if (arg.startsWith("--watch")) {
			watch = true;
		} else if (arg.startsWith("--stat_port=")) {
			String portStatsStr = arg.substring(12);
			if (portStatsStr != null && !portStatsStr.equals("null")) {
				portStats = Integer.parseInt(portStatsStr);
			}
		} else if (arg.startsWith("--trace_port=")) {
			portTraces = Integer.parseInt(arg.substring(13));
		} else if (arg.startsWith("--client_host=")) {
			clientHost = arg.substring(14);
		} else if (arg.startsWith("--context=")) {
			contextStr = arg.substring(10);
			isDefaultContext = false;
		} else if (arg.startsWith("--father_pid=")) {
			fatherPid = arg.substring(13);
		} else if (arg.startsWith("--root_pid=")) {
			rootPid = arg.substring(11);
		} else if (arg.startsWith("--father_node=")) {
			fatherNode = arg.substring(14);
		} else if (arg.startsWith("--pid=")) {
			pid = arg.substring(6);
		} else if (arg.startsWith("--context_type")) {
			String keyValue = arg.substring(15);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.setContextType(keyValue.substring(0, index),
							replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.setContextType(keyValue.substring(0, index), keyValue.substring(index + 1));
				}

			}

		} else if (arg.startsWith("--context_param")) {
			String keyValue = arg.substring(16);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.put(keyValue.substring(0, index), replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.put(keyValue.substring(0, index), keyValue.substring(index + 1));
				}
			}
		} else if (arg.startsWith("--log4jLevel=")) {
			log4jLevel = arg.substring(13);
		} else if (arg.startsWith("--audit.enabled") && arg.contains("=")) {// for trunjob call
			final int equal = arg.indexOf('=');
			final String key = arg.substring("--".length(), equal);
			System.setProperty(key, arg.substring(equal + 1));
		}
	}

	private static final String NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY = "<TALEND_NULL>";

	private final String[][] escapeChars = { { "\\\\", "\\" }, { "\\n", "\n" }, { "\\'", "\'" }, { "\\r", "\r" },
			{ "\\f", "\f" }, { "\\b", "\b" }, { "\\t", "\t" } };

	private String replaceEscapeChars(String keyValue) {

		if (keyValue == null || ("").equals(keyValue.trim())) {
			return keyValue;
		}

		StringBuilder result = new StringBuilder();
		int currIndex = 0;
		while (currIndex < keyValue.length()) {
			int index = -1;
			// judege if the left string includes escape chars
			for (String[] strArray : escapeChars) {
				index = keyValue.indexOf(strArray[0], currIndex);
				if (index >= 0) {

					result.append(keyValue.substring(currIndex, index + strArray[0].length()).replace(strArray[0],
							strArray[1]));
					currIndex = index + strArray[0].length();
					break;
				}
			}
			// if the left string doesn't include escape chars, append the left into the
			// result
			if (index < 0) {
				result.append(keyValue.substring(currIndex));
				currIndex = currIndex + keyValue.length();
			}
		}

		return result.toString();
	}

	public Integer getErrorCode() {
		return errorCode;
	}

	public String getStatus() {
		return status;
	}

	ResumeUtil resumeUtil = null;
}
/************************************************************************************************
 * 309835 characters generated by Talend Open Studio for Data Integration on the
 * 3 avril 2025 à 09:54:39 CEST
 ************************************************************************************************/