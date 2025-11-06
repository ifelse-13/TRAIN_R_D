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

package bi_next.cmprhsion_0_1;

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
 * Job: cmprhsion Purpose: <br>
 * Description: <br>
 * 
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status
 */
public class cmprhsion implements TalendJob {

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

			if (MYSQL_ODS_Login != null) {

				this.setProperty("MYSQL_ODS_Login", MYSQL_ODS_Login.toString());

			}

			if (MYSQL_ODS_Password != null) {

				this.setProperty("MYSQL_ODS_Password", MYSQL_ODS_Password.toString());

			}

			if (MYSQL_ODS_Server != null) {

				this.setProperty("MYSQL_ODS_Server", MYSQL_ODS_Server.toString());

			}

			if (MYSQL_ODS_Database != null) {

				this.setProperty("MYSQL_ODS_Database", MYSQL_ODS_Database.toString());

			}

			if (MYSQL_ODS_AdditionalParams != null) {

				this.setProperty("MYSQL_ODS_AdditionalParams", MYSQL_ODS_AdditionalParams.toString());

			}

			if (MYSQL_ODS_Port != null) {

				this.setProperty("MYSQL_ODS_Port", MYSQL_ODS_Port.toString());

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

		public String MYSQL_ODS_Login;

		public String getMYSQL_ODS_Login() {
			return this.MYSQL_ODS_Login;
		}

		public java.lang.String MYSQL_ODS_Password;

		public java.lang.String getMYSQL_ODS_Password() {
			return this.MYSQL_ODS_Password;
		}

		public String MYSQL_ODS_Server;

		public String getMYSQL_ODS_Server() {
			return this.MYSQL_ODS_Server;
		}

		public String MYSQL_ODS_Database;

		public String getMYSQL_ODS_Database() {
			return this.MYSQL_ODS_Database;
		}

		public String MYSQL_ODS_AdditionalParams;

		public String getMYSQL_ODS_AdditionalParams() {
			return this.MYSQL_ODS_AdditionalParams;
		}

		public String MYSQL_ODS_Port;

		public String getMYSQL_ODS_Port() {
			return this.MYSQL_ODS_Port;
		}
	}

	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.

	public ContextProperties getContext() {
		return this.context;
	}

	private final String jobVersion = "0.1";
	private final String jobName = "cmprhsion";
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
					cmprhsion.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(cmprhsion.this, new Object[] { e, currentComponent, globalMap });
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

	public void tFileInputJSON_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputJSON_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputJSON_4_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputJSON_4_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputJSON_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputJSON_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputJSON_6_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputJSON_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputJSON_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputJSON_3_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputJSON_4_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputJSON_5_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputJSON_6_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tFileInputJSON_3Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputJSON_3_SUBPROCESS_STATE", 0);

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
				 * [tFileInputJSON_3 begin ] start
				 */

				ok_Hash.put("tFileInputJSON_3", false);
				start_Hash.put("tFileInputJSON_3", System.currentTimeMillis());

				currentComponent = "tFileInputJSON_3";

				int tos_count_tFileInputJSON_3 = 0;

				class JsonPathCache_tFileInputJSON_3 {
					final java.util.Map<String, com.jayway.jsonpath.JsonPath> jsonPathString2compiledJsonPath = new java.util.HashMap<String, com.jayway.jsonpath.JsonPath>();

					public com.jayway.jsonpath.JsonPath getCompiledJsonPath(String jsonPath) {
						if (jsonPathString2compiledJsonPath.containsKey(jsonPath)) {
							return jsonPathString2compiledJsonPath.get(jsonPath);
						} else {
							com.jayway.jsonpath.JsonPath compiledLoopPath = com.jayway.jsonpath.JsonPath
									.compile(jsonPath);
							jsonPathString2compiledJsonPath.put(jsonPath, compiledLoopPath);
							return compiledLoopPath;
						}
					}
				}

				int nb_line_tFileInputJSON_3 = 0;

				JsonPathCache_tFileInputJSON_3 jsonPathCache_tFileInputJSON_3 = new JsonPathCache_tFileInputJSON_3();

				String loopPath_tFileInputJSON_3 = "$.data[*]";
				java.util.List<Object> resultset_tFileInputJSON_3 = new java.util.ArrayList<Object>();

				java.io.InputStream is_tFileInputJSON_3 = null;
				com.jayway.jsonpath.ParseContext parseContext_tFileInputJSON_3 = com.jayway.jsonpath.JsonPath
						.using(com.jayway.jsonpath.Configuration.defaultConfiguration());
				Object filenameOrStream_tFileInputJSON_3 = null;
				try {
					filenameOrStream_tFileInputJSON_3 = ((String) globalMap.get("tFileOutputRaw_1_FILENAME_PATH"));
				} catch (java.lang.Exception e_tFileInputJSON_3) {
					globalMap.put("tFileInputJSON_3_ERROR_MESSAGE", e_tFileInputJSON_3.getMessage());

					globalMap.put("tFileInputJSON_3_ERROR_MESSAGE", e_tFileInputJSON_3.getMessage());
					System.err.println(e_tFileInputJSON_3.getMessage());
				}

				com.jayway.jsonpath.ReadContext document_tFileInputJSON_3 = null;
				try {
					if (filenameOrStream_tFileInputJSON_3 instanceof java.io.InputStream) {
						is_tFileInputJSON_3 = (java.io.InputStream) filenameOrStream_tFileInputJSON_3;
					} else {

						is_tFileInputJSON_3 = new java.io.FileInputStream((String) filenameOrStream_tFileInputJSON_3);

					}

					document_tFileInputJSON_3 = parseContext_tFileInputJSON_3.parse(is_tFileInputJSON_3, "ISO-8859-1");
					com.jayway.jsonpath.JsonPath compiledLoopPath_tFileInputJSON_3 = jsonPathCache_tFileInputJSON_3
							.getCompiledJsonPath(loopPath_tFileInputJSON_3);
					Object result_tFileInputJSON_3 = document_tFileInputJSON_3.read(compiledLoopPath_tFileInputJSON_3,
							net.minidev.json.JSONObject.class);
					if (result_tFileInputJSON_3 instanceof net.minidev.json.JSONArray) {
						resultset_tFileInputJSON_3 = (net.minidev.json.JSONArray) result_tFileInputJSON_3;
					} else {
						resultset_tFileInputJSON_3.add(result_tFileInputJSON_3);
					}
				} catch (java.lang.Exception e_tFileInputJSON_3) {
					globalMap.put("tFileInputJSON_3_ERROR_MESSAGE", e_tFileInputJSON_3.getMessage());
					globalMap.put("tFileInputJSON_3_ERROR_MESSAGE", e_tFileInputJSON_3.getMessage());
					System.err.println(e_tFileInputJSON_3.getMessage());
				} finally {
					if (is_tFileInputJSON_3 != null) {
						is_tFileInputJSON_3.close();
					}
				}

				String jsonPath_tFileInputJSON_3 = null;
				com.jayway.jsonpath.JsonPath compiledJsonPath_tFileInputJSON_3 = null;

				Object value_tFileInputJSON_3 = null;
				Object root_tFileInputJSON_3 = null;
				for (Object row_tFileInputJSON_3 : resultset_tFileInputJSON_3) {
					nb_line_tFileInputJSON_3++;

					/**
					 * [tFileInputJSON_3 begin ] stop
					 */

					/**
					 * [tFileInputJSON_3 main ] start
					 */

					currentComponent = "tFileInputJSON_3";

					tos_count_tFileInputJSON_3++;

					/**
					 * [tFileInputJSON_3 main ] stop
					 */

					/**
					 * [tFileInputJSON_3 process_data_begin ] start
					 */

					currentComponent = "tFileInputJSON_3";

					/**
					 * [tFileInputJSON_3 process_data_begin ] stop
					 */

					/**
					 * [tFileInputJSON_3 process_data_end ] start
					 */

					currentComponent = "tFileInputJSON_3";

					/**
					 * [tFileInputJSON_3 process_data_end ] stop
					 */

					/**
					 * [tFileInputJSON_3 end ] start
					 */

					currentComponent = "tFileInputJSON_3";

				}
				globalMap.put("tFileInputJSON_3_NB_LINE", nb_line_tFileInputJSON_3);

				ok_Hash.put("tFileInputJSON_3", true);
				end_Hash.put("tFileInputJSON_3", System.currentTimeMillis());

				/**
				 * [tFileInputJSON_3 end ] stop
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
				 * [tFileInputJSON_3 finally ] start
				 */

				currentComponent = "tFileInputJSON_3";

				/**
				 * [tFileInputJSON_3 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputJSON_3_SUBPROCESS_STATE", 1);
	}

	public void tFileInputJSON_4Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputJSON_4_SUBPROCESS_STATE", 0);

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
				 * [tFileInputJSON_4 begin ] start
				 */

				ok_Hash.put("tFileInputJSON_4", false);
				start_Hash.put("tFileInputJSON_4", System.currentTimeMillis());

				currentComponent = "tFileInputJSON_4";

				int tos_count_tFileInputJSON_4 = 0;

				class JsonPathCache_tFileInputJSON_4 {
					final java.util.Map<String, com.jayway.jsonpath.JsonPath> jsonPathString2compiledJsonPath = new java.util.HashMap<String, com.jayway.jsonpath.JsonPath>();

					public com.jayway.jsonpath.JsonPath getCompiledJsonPath(String jsonPath) {
						if (jsonPathString2compiledJsonPath.containsKey(jsonPath)) {
							return jsonPathString2compiledJsonPath.get(jsonPath);
						} else {
							com.jayway.jsonpath.JsonPath compiledLoopPath = com.jayway.jsonpath.JsonPath
									.compile(jsonPath);
							jsonPathString2compiledJsonPath.put(jsonPath, compiledLoopPath);
							return compiledLoopPath;
						}
					}
				}

				int nb_line_tFileInputJSON_4 = 0;

				JsonPathCache_tFileInputJSON_4 jsonPathCache_tFileInputJSON_4 = new JsonPathCache_tFileInputJSON_4();

				String loopPath_tFileInputJSON_4 = "$.data[*]";
				java.util.List<Object> resultset_tFileInputJSON_4 = new java.util.ArrayList<Object>();

				java.io.InputStream is_tFileInputJSON_4 = null;
				com.jayway.jsonpath.ParseContext parseContext_tFileInputJSON_4 = com.jayway.jsonpath.JsonPath
						.using(com.jayway.jsonpath.Configuration.defaultConfiguration());
				Object filenameOrStream_tFileInputJSON_4 = null;
				try {
					filenameOrStream_tFileInputJSON_4 = ((String) globalMap.get("tFileOutputRaw_1_FILENAME_PATH"));
				} catch (java.lang.Exception e_tFileInputJSON_4) {
					globalMap.put("tFileInputJSON_4_ERROR_MESSAGE", e_tFileInputJSON_4.getMessage());

					globalMap.put("tFileInputJSON_4_ERROR_MESSAGE", e_tFileInputJSON_4.getMessage());
					System.err.println(e_tFileInputJSON_4.getMessage());
				}

				com.jayway.jsonpath.ReadContext document_tFileInputJSON_4 = null;
				try {
					if (filenameOrStream_tFileInputJSON_4 instanceof java.io.InputStream) {
						is_tFileInputJSON_4 = (java.io.InputStream) filenameOrStream_tFileInputJSON_4;
					} else {

						is_tFileInputJSON_4 = new java.io.FileInputStream((String) filenameOrStream_tFileInputJSON_4);

					}

					document_tFileInputJSON_4 = parseContext_tFileInputJSON_4.parse(is_tFileInputJSON_4, "ISO-8859-1");
					com.jayway.jsonpath.JsonPath compiledLoopPath_tFileInputJSON_4 = jsonPathCache_tFileInputJSON_4
							.getCompiledJsonPath(loopPath_tFileInputJSON_4);
					Object result_tFileInputJSON_4 = document_tFileInputJSON_4.read(compiledLoopPath_tFileInputJSON_4,
							net.minidev.json.JSONObject.class);
					if (result_tFileInputJSON_4 instanceof net.minidev.json.JSONArray) {
						resultset_tFileInputJSON_4 = (net.minidev.json.JSONArray) result_tFileInputJSON_4;
					} else {
						resultset_tFileInputJSON_4.add(result_tFileInputJSON_4);
					}
				} catch (java.lang.Exception e_tFileInputJSON_4) {
					globalMap.put("tFileInputJSON_4_ERROR_MESSAGE", e_tFileInputJSON_4.getMessage());
					globalMap.put("tFileInputJSON_4_ERROR_MESSAGE", e_tFileInputJSON_4.getMessage());
					System.err.println(e_tFileInputJSON_4.getMessage());
				} finally {
					if (is_tFileInputJSON_4 != null) {
						is_tFileInputJSON_4.close();
					}
				}

				String jsonPath_tFileInputJSON_4 = null;
				com.jayway.jsonpath.JsonPath compiledJsonPath_tFileInputJSON_4 = null;

				Object value_tFileInputJSON_4 = null;
				Object root_tFileInputJSON_4 = null;
				for (Object row_tFileInputJSON_4 : resultset_tFileInputJSON_4) {
					nb_line_tFileInputJSON_4++;

					/**
					 * [tFileInputJSON_4 begin ] stop
					 */

					/**
					 * [tFileInputJSON_4 main ] start
					 */

					currentComponent = "tFileInputJSON_4";

					tos_count_tFileInputJSON_4++;

					/**
					 * [tFileInputJSON_4 main ] stop
					 */

					/**
					 * [tFileInputJSON_4 process_data_begin ] start
					 */

					currentComponent = "tFileInputJSON_4";

					/**
					 * [tFileInputJSON_4 process_data_begin ] stop
					 */

					/**
					 * [tFileInputJSON_4 process_data_end ] start
					 */

					currentComponent = "tFileInputJSON_4";

					/**
					 * [tFileInputJSON_4 process_data_end ] stop
					 */

					/**
					 * [tFileInputJSON_4 end ] start
					 */

					currentComponent = "tFileInputJSON_4";

				}
				globalMap.put("tFileInputJSON_4_NB_LINE", nb_line_tFileInputJSON_4);

				ok_Hash.put("tFileInputJSON_4", true);
				end_Hash.put("tFileInputJSON_4", System.currentTimeMillis());

				/**
				 * [tFileInputJSON_4 end ] stop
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
				 * [tFileInputJSON_4 finally ] start
				 */

				currentComponent = "tFileInputJSON_4";

				/**
				 * [tFileInputJSON_4 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputJSON_4_SUBPROCESS_STATE", 1);
	}

	public void tFileInputJSON_5Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputJSON_5_SUBPROCESS_STATE", 0);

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
				 * [tFileInputJSON_5 begin ] start
				 */

				ok_Hash.put("tFileInputJSON_5", false);
				start_Hash.put("tFileInputJSON_5", System.currentTimeMillis());

				currentComponent = "tFileInputJSON_5";

				int tos_count_tFileInputJSON_5 = 0;

				class JsonPathCache_tFileInputJSON_5 {
					final java.util.Map<String, com.jayway.jsonpath.JsonPath> jsonPathString2compiledJsonPath = new java.util.HashMap<String, com.jayway.jsonpath.JsonPath>();

					public com.jayway.jsonpath.JsonPath getCompiledJsonPath(String jsonPath) {
						if (jsonPathString2compiledJsonPath.containsKey(jsonPath)) {
							return jsonPathString2compiledJsonPath.get(jsonPath);
						} else {
							com.jayway.jsonpath.JsonPath compiledLoopPath = com.jayway.jsonpath.JsonPath
									.compile(jsonPath);
							jsonPathString2compiledJsonPath.put(jsonPath, compiledLoopPath);
							return compiledLoopPath;
						}
					}
				}

				int nb_line_tFileInputJSON_5 = 0;

				JsonPathCache_tFileInputJSON_5 jsonPathCache_tFileInputJSON_5 = new JsonPathCache_tFileInputJSON_5();

				String loopPath_tFileInputJSON_5 = "$.data[*]";
				java.util.List<Object> resultset_tFileInputJSON_5 = new java.util.ArrayList<Object>();

				java.io.InputStream is_tFileInputJSON_5 = null;
				com.jayway.jsonpath.ParseContext parseContext_tFileInputJSON_5 = com.jayway.jsonpath.JsonPath
						.using(com.jayway.jsonpath.Configuration.defaultConfiguration());
				Object filenameOrStream_tFileInputJSON_5 = null;
				try {
					filenameOrStream_tFileInputJSON_5 = ((String) globalMap.get("tFileOutputRaw_1_FILENAME_PATH"));
				} catch (java.lang.Exception e_tFileInputJSON_5) {
					globalMap.put("tFileInputJSON_5_ERROR_MESSAGE", e_tFileInputJSON_5.getMessage());

					globalMap.put("tFileInputJSON_5_ERROR_MESSAGE", e_tFileInputJSON_5.getMessage());
					System.err.println(e_tFileInputJSON_5.getMessage());
				}

				com.jayway.jsonpath.ReadContext document_tFileInputJSON_5 = null;
				try {
					if (filenameOrStream_tFileInputJSON_5 instanceof java.io.InputStream) {
						is_tFileInputJSON_5 = (java.io.InputStream) filenameOrStream_tFileInputJSON_5;
					} else {

						is_tFileInputJSON_5 = new java.io.FileInputStream((String) filenameOrStream_tFileInputJSON_5);

					}

					document_tFileInputJSON_5 = parseContext_tFileInputJSON_5.parse(is_tFileInputJSON_5, "ISO-8859-1");
					com.jayway.jsonpath.JsonPath compiledLoopPath_tFileInputJSON_5 = jsonPathCache_tFileInputJSON_5
							.getCompiledJsonPath(loopPath_tFileInputJSON_5);
					Object result_tFileInputJSON_5 = document_tFileInputJSON_5.read(compiledLoopPath_tFileInputJSON_5,
							net.minidev.json.JSONObject.class);
					if (result_tFileInputJSON_5 instanceof net.minidev.json.JSONArray) {
						resultset_tFileInputJSON_5 = (net.minidev.json.JSONArray) result_tFileInputJSON_5;
					} else {
						resultset_tFileInputJSON_5.add(result_tFileInputJSON_5);
					}
				} catch (java.lang.Exception e_tFileInputJSON_5) {
					globalMap.put("tFileInputJSON_5_ERROR_MESSAGE", e_tFileInputJSON_5.getMessage());
					globalMap.put("tFileInputJSON_5_ERROR_MESSAGE", e_tFileInputJSON_5.getMessage());
					System.err.println(e_tFileInputJSON_5.getMessage());
				} finally {
					if (is_tFileInputJSON_5 != null) {
						is_tFileInputJSON_5.close();
					}
				}

				String jsonPath_tFileInputJSON_5 = null;
				com.jayway.jsonpath.JsonPath compiledJsonPath_tFileInputJSON_5 = null;

				Object value_tFileInputJSON_5 = null;
				Object root_tFileInputJSON_5 = null;
				for (Object row_tFileInputJSON_5 : resultset_tFileInputJSON_5) {
					nb_line_tFileInputJSON_5++;

					/**
					 * [tFileInputJSON_5 begin ] stop
					 */

					/**
					 * [tFileInputJSON_5 main ] start
					 */

					currentComponent = "tFileInputJSON_5";

					tos_count_tFileInputJSON_5++;

					/**
					 * [tFileInputJSON_5 main ] stop
					 */

					/**
					 * [tFileInputJSON_5 process_data_begin ] start
					 */

					currentComponent = "tFileInputJSON_5";

					/**
					 * [tFileInputJSON_5 process_data_begin ] stop
					 */

					/**
					 * [tFileInputJSON_5 process_data_end ] start
					 */

					currentComponent = "tFileInputJSON_5";

					/**
					 * [tFileInputJSON_5 process_data_end ] stop
					 */

					/**
					 * [tFileInputJSON_5 end ] start
					 */

					currentComponent = "tFileInputJSON_5";

				}
				globalMap.put("tFileInputJSON_5_NB_LINE", nb_line_tFileInputJSON_5);

				ok_Hash.put("tFileInputJSON_5", true);
				end_Hash.put("tFileInputJSON_5", System.currentTimeMillis());

				/**
				 * [tFileInputJSON_5 end ] stop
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
				 * [tFileInputJSON_5 finally ] start
				 */

				currentComponent = "tFileInputJSON_5";

				/**
				 * [tFileInputJSON_5 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tFileInputJSON_5_SUBPROCESS_STATE", 1);
	}

	public static class row10Struct implements routines.system.IPersistableRow<row10Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_cmprhsion = new byte[0];
		static byte[] commonByteArray_BI_NEXT_cmprhsion = new byte[0];

		public String Date_AO;

		public String getDate_AO() {
			return this.Date_AO;
		}

		public String NOM_TEC;

		public String getNOM_TEC() {
			return this.NOM_TEC;
		}

		public String owner_name;

		public String getOwner_name() {
			return this.owner_name;
		}

		public Long owner_id;

		public Long getOwner_id() {
			return this.owner_id;
		}

		public String owner_email;

		public String getOwner_email() {
			return this.owner_email;
		}

		public String Montant_ACV;

		public String getMontant_ACV() {
			return this.Montant_ACV;
		}

		public String Last_Activity_Time;

		public String getLast_Activity_Time() {
			return this.Last_Activity_Time;
		}

		public Boolean Lead_d_clar_diteur;

		public Boolean getLead_d_clar_diteur() {
			return this.Lead_d_clar_diteur;
		}

		public String CAMPAGNE;

		public String getCAMPAGNE() {
			return this.CAMPAGNE;
		}

		public String Deal_Name;

		public String getDeal_Name() {
			return this.Deal_Name;
		}

		public Integer Exchange_Rate;

		public Integer getExchange_Rate() {
			return this.Exchange_Rate;
		}

		public String Responsable_de_la_vente_name;

		public String getResponsable_de_la_vente_name() {
			return this.Responsable_de_la_vente_name;
		}

		public String Responsable_de_la_vente_id;

		public String getResponsable_de_la_vente_id() {
			return this.Responsable_de_la_vente_id;
		}

		public String Currency;

		public String getCurrency() {
			return this.Currency;
		}

		public String Stage;

		public String getStage() {
			return this.Stage;
		}

		public Long id;

		public Long getId() {
			return this.id;
		}

		public String Created_Time;

		public String getCreated_Time() {
			return this.Created_Time;
		}

		public Integer Score;

		public Integer getScore() {
			return this.Score;
		}

		public String Created_By_name;

		public String getCreated_By_name() {
			return this.Created_By_name;
		}

		public Long Created_By_id;

		public Long getCreated_By_id() {
			return this.Created_By_id;
		}

		public String Created_By_email;

		public String getCreated_By_email() {
			return this.Created_By_email;
		}

		public String Nombre_de_jours_estim_s;

		public String getNombre_de_jours_estim_s() {
			return this.Nombre_de_jours_estim_s;
		}

		public String Nbr_ann_e_eng;

		public String getNbr_ann_e_eng() {
			return this.Nbr_ann_e_eng;
		}

		public String Secteur_commercial;

		public String getSecteur_commercial() {
			return this.Secteur_commercial;
		}

		public String Description;

		public String getDescription() {
			return this.Description;
		}

		public Boolean Revue_comit;

		public Boolean getRevue_comit() {
			return this.Revue_comit;
		}

		public String Closing_Date;

		public String getClosing_Date() {
			return this.Closing_Date;
		}

		public String Record_Image;

		public String getRecord_Image() {
			return this.Record_Image;
		}

		public String EDITEURS;

		public String getEDITEURS() {
			return this.EDITEURS;
		}

		public String Modified_By_name;

		public String getModified_By_name() {
			return this.Modified_By_name;
		}

		public Long Modified_By_id;

		public Long getModified_By_id() {
			return this.Modified_By_id;
		}

		public String Modified_By_email;

		public String getModified_By_email() {
			return this.Modified_By_email;
		}

		public String Origine;

		public String getOrigine() {
			return this.Origine;
		}

		public String Lead_Conversion_Time;

		public String getLead_Conversion_Time() {
			return this.Lead_Conversion_Time;
		}

		public Boolean Quasi_s_re;

		public Boolean getQuasi_s_re() {
			return this.Quasi_s_re;
		}

		public BigDecimal Expected_Revenue;

		public BigDecimal getExpected_Revenue() {
			return this.Expected_Revenue;
		}

		public Integer Overall_Sales_Duration;

		public Integer getOverall_Sales_Duration() {
			return this.Overall_Sales_Duration;
		}

		public String Account_Name_name;

		public String getAccount_Name_name() {
			return this.Account_Name_name;
		}

		public Long Account_Name_id;

		public Long getAccount_Name_id() {
			return this.Account_Name_id;
		}

		public String Date_de_Prochaine_Action;

		public String getDate_de_Prochaine_Action() {
			return this.Date_de_Prochaine_Action;
		}

		public String ORGA_RH_BIG_DATA_BI;

		public String getORGA_RH_BIG_DATA_BI() {
			return this.ORGA_RH_BIG_DATA_BI;
		}

		public String Modified_Time;

		public String getModified_Time() {
			return this.Modified_Time;
		}

		public BigDecimal Amount;

		public BigDecimal getAmount() {
			return this.Amount;
		}

		public String Date_de_d_marrage_demand_e;

		public String getDate_de_d_marrage_demand_e() {
			return this.Date_de_d_marrage_demand_e;
		}

		public Integer Probability;

		public Integer getProbability() {
			return this.Probability;
		}

		public String NB_jours_pr_pa_AO_est;

		public String getNB_jours_pr_pa_AO_est() {
			return this.NB_jours_pr_pa_AO_est;
		}

		public String TECHNO_PRINCIPALE;

		public String getTECHNO_PRINCIPALE() {
			return this.TECHNO_PRINCIPALE;
		}

		public String Contact_Name_name;

		public String getContact_Name_name() {
			return this.Contact_Name_name;
		}

		public String Contact_Name_id;

		public String getContact_Name_id() {
			return this.Contact_Name_id;
		}

		public Integer Sales_Cycle_Duration;

		public Integer getSales_Cycle_Duration() {
			return this.Sales_Cycle_Duration;
		}

		public String Type;

		public String getType() {
			return this.Type;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_cmprhsion.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_cmprhsion.length == 0) {
						commonByteArray_BI_NEXT_cmprhsion = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_cmprhsion = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_cmprhsion, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_cmprhsion, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_cmprhsion.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_cmprhsion.length == 0) {
						commonByteArray_BI_NEXT_cmprhsion = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_cmprhsion = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_cmprhsion, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_cmprhsion, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_cmprhsion) {

				try {

					int length = 0;

					this.Date_AO = readString(dis);

					this.NOM_TEC = readString(dis);

					this.owner_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.owner_id = null;
					} else {
						this.owner_id = dis.readLong();
					}

					this.owner_email = readString(dis);

					this.Montant_ACV = readString(dis);

					this.Last_Activity_Time = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Lead_d_clar_diteur = null;
					} else {
						this.Lead_d_clar_diteur = dis.readBoolean();
					}

					this.CAMPAGNE = readString(dis);

					this.Deal_Name = readString(dis);

					this.Exchange_Rate = readInteger(dis);

					this.Responsable_de_la_vente_name = readString(dis);

					this.Responsable_de_la_vente_id = readString(dis);

					this.Currency = readString(dis);

					this.Stage = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.id = null;
					} else {
						this.id = dis.readLong();
					}

					this.Created_Time = readString(dis);

					this.Score = readInteger(dis);

					this.Created_By_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Created_By_id = null;
					} else {
						this.Created_By_id = dis.readLong();
					}

					this.Created_By_email = readString(dis);

					this.Nombre_de_jours_estim_s = readString(dis);

					this.Nbr_ann_e_eng = readString(dis);

					this.Secteur_commercial = readString(dis);

					this.Description = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Revue_comit = null;
					} else {
						this.Revue_comit = dis.readBoolean();
					}

					this.Closing_Date = readString(dis);

					this.Record_Image = readString(dis);

					this.EDITEURS = readString(dis);

					this.Modified_By_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Modified_By_id = null;
					} else {
						this.Modified_By_id = dis.readLong();
					}

					this.Modified_By_email = readString(dis);

					this.Origine = readString(dis);

					this.Lead_Conversion_Time = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Quasi_s_re = null;
					} else {
						this.Quasi_s_re = dis.readBoolean();
					}

					this.Expected_Revenue = (BigDecimal) dis.readObject();

					this.Overall_Sales_Duration = readInteger(dis);

					this.Account_Name_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Account_Name_id = null;
					} else {
						this.Account_Name_id = dis.readLong();
					}

					this.Date_de_Prochaine_Action = readString(dis);

					this.ORGA_RH_BIG_DATA_BI = readString(dis);

					this.Modified_Time = readString(dis);

					this.Amount = (BigDecimal) dis.readObject();

					this.Date_de_d_marrage_demand_e = readString(dis);

					this.Probability = readInteger(dis);

					this.NB_jours_pr_pa_AO_est = readString(dis);

					this.TECHNO_PRINCIPALE = readString(dis);

					this.Contact_Name_name = readString(dis);

					this.Contact_Name_id = readString(dis);

					this.Sales_Cycle_Duration = readInteger(dis);

					this.Type = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_cmprhsion) {

				try {

					int length = 0;

					this.Date_AO = readString(dis);

					this.NOM_TEC = readString(dis);

					this.owner_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.owner_id = null;
					} else {
						this.owner_id = dis.readLong();
					}

					this.owner_email = readString(dis);

					this.Montant_ACV = readString(dis);

					this.Last_Activity_Time = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Lead_d_clar_diteur = null;
					} else {
						this.Lead_d_clar_diteur = dis.readBoolean();
					}

					this.CAMPAGNE = readString(dis);

					this.Deal_Name = readString(dis);

					this.Exchange_Rate = readInteger(dis);

					this.Responsable_de_la_vente_name = readString(dis);

					this.Responsable_de_la_vente_id = readString(dis);

					this.Currency = readString(dis);

					this.Stage = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.id = null;
					} else {
						this.id = dis.readLong();
					}

					this.Created_Time = readString(dis);

					this.Score = readInteger(dis);

					this.Created_By_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Created_By_id = null;
					} else {
						this.Created_By_id = dis.readLong();
					}

					this.Created_By_email = readString(dis);

					this.Nombre_de_jours_estim_s = readString(dis);

					this.Nbr_ann_e_eng = readString(dis);

					this.Secteur_commercial = readString(dis);

					this.Description = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Revue_comit = null;
					} else {
						this.Revue_comit = dis.readBoolean();
					}

					this.Closing_Date = readString(dis);

					this.Record_Image = readString(dis);

					this.EDITEURS = readString(dis);

					this.Modified_By_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Modified_By_id = null;
					} else {
						this.Modified_By_id = dis.readLong();
					}

					this.Modified_By_email = readString(dis);

					this.Origine = readString(dis);

					this.Lead_Conversion_Time = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Quasi_s_re = null;
					} else {
						this.Quasi_s_re = dis.readBoolean();
					}

					this.Expected_Revenue = (BigDecimal) dis.readObject();

					this.Overall_Sales_Duration = readInteger(dis);

					this.Account_Name_name = readString(dis);

					length = dis.readByte();
					if (length == -1) {
						this.Account_Name_id = null;
					} else {
						this.Account_Name_id = dis.readLong();
					}

					this.Date_de_Prochaine_Action = readString(dis);

					this.ORGA_RH_BIG_DATA_BI = readString(dis);

					this.Modified_Time = readString(dis);

					this.Amount = (BigDecimal) dis.readObject();

					this.Date_de_d_marrage_demand_e = readString(dis);

					this.Probability = readInteger(dis);

					this.NB_jours_pr_pa_AO_est = readString(dis);

					this.TECHNO_PRINCIPALE = readString(dis);

					this.Contact_Name_name = readString(dis);

					this.Contact_Name_id = readString(dis);

					this.Sales_Cycle_Duration = readInteger(dis);

					this.Type = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Date_AO, dos);

				// String

				writeString(this.NOM_TEC, dos);

				// String

				writeString(this.owner_name, dos);

				// Long

				if (this.owner_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.owner_id);
				}

				// String

				writeString(this.owner_email, dos);

				// String

				writeString(this.Montant_ACV, dos);

				// String

				writeString(this.Last_Activity_Time, dos);

				// Boolean

				if (this.Lead_d_clar_diteur == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.Lead_d_clar_diteur);
				}

				// String

				writeString(this.CAMPAGNE, dos);

				// String

				writeString(this.Deal_Name, dos);

				// Integer

				writeInteger(this.Exchange_Rate, dos);

				// String

				writeString(this.Responsable_de_la_vente_name, dos);

				// String

				writeString(this.Responsable_de_la_vente_id, dos);

				// String

				writeString(this.Currency, dos);

				// String

				writeString(this.Stage, dos);

				// Long

				if (this.id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.id);
				}

				// String

				writeString(this.Created_Time, dos);

				// Integer

				writeInteger(this.Score, dos);

				// String

				writeString(this.Created_By_name, dos);

				// Long

				if (this.Created_By_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.Created_By_id);
				}

				// String

				writeString(this.Created_By_email, dos);

				// String

				writeString(this.Nombre_de_jours_estim_s, dos);

				// String

				writeString(this.Nbr_ann_e_eng, dos);

				// String

				writeString(this.Secteur_commercial, dos);

				// String

				writeString(this.Description, dos);

				// Boolean

				if (this.Revue_comit == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.Revue_comit);
				}

				// String

				writeString(this.Closing_Date, dos);

				// String

				writeString(this.Record_Image, dos);

				// String

				writeString(this.EDITEURS, dos);

				// String

				writeString(this.Modified_By_name, dos);

				// Long

				if (this.Modified_By_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.Modified_By_id);
				}

				// String

				writeString(this.Modified_By_email, dos);

				// String

				writeString(this.Origine, dos);

				// String

				writeString(this.Lead_Conversion_Time, dos);

				// Boolean

				if (this.Quasi_s_re == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.Quasi_s_re);
				}

				// BigDecimal

				dos.writeObject(this.Expected_Revenue);

				// Integer

				writeInteger(this.Overall_Sales_Duration, dos);

				// String

				writeString(this.Account_Name_name, dos);

				// Long

				if (this.Account_Name_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.Account_Name_id);
				}

				// String

				writeString(this.Date_de_Prochaine_Action, dos);

				// String

				writeString(this.ORGA_RH_BIG_DATA_BI, dos);

				// String

				writeString(this.Modified_Time, dos);

				// BigDecimal

				dos.writeObject(this.Amount);

				// String

				writeString(this.Date_de_d_marrage_demand_e, dos);

				// Integer

				writeInteger(this.Probability, dos);

				// String

				writeString(this.NB_jours_pr_pa_AO_est, dos);

				// String

				writeString(this.TECHNO_PRINCIPALE, dos);

				// String

				writeString(this.Contact_Name_name, dos);

				// String

				writeString(this.Contact_Name_id, dos);

				// Integer

				writeInteger(this.Sales_Cycle_Duration, dos);

				// String

				writeString(this.Type, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Date_AO, dos);

				// String

				writeString(this.NOM_TEC, dos);

				// String

				writeString(this.owner_name, dos);

				// Long

				if (this.owner_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.owner_id);
				}

				// String

				writeString(this.owner_email, dos);

				// String

				writeString(this.Montant_ACV, dos);

				// String

				writeString(this.Last_Activity_Time, dos);

				// Boolean

				if (this.Lead_d_clar_diteur == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.Lead_d_clar_diteur);
				}

				// String

				writeString(this.CAMPAGNE, dos);

				// String

				writeString(this.Deal_Name, dos);

				// Integer

				writeInteger(this.Exchange_Rate, dos);

				// String

				writeString(this.Responsable_de_la_vente_name, dos);

				// String

				writeString(this.Responsable_de_la_vente_id, dos);

				// String

				writeString(this.Currency, dos);

				// String

				writeString(this.Stage, dos);

				// Long

				if (this.id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.id);
				}

				// String

				writeString(this.Created_Time, dos);

				// Integer

				writeInteger(this.Score, dos);

				// String

				writeString(this.Created_By_name, dos);

				// Long

				if (this.Created_By_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.Created_By_id);
				}

				// String

				writeString(this.Created_By_email, dos);

				// String

				writeString(this.Nombre_de_jours_estim_s, dos);

				// String

				writeString(this.Nbr_ann_e_eng, dos);

				// String

				writeString(this.Secteur_commercial, dos);

				// String

				writeString(this.Description, dos);

				// Boolean

				if (this.Revue_comit == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.Revue_comit);
				}

				// String

				writeString(this.Closing_Date, dos);

				// String

				writeString(this.Record_Image, dos);

				// String

				writeString(this.EDITEURS, dos);

				// String

				writeString(this.Modified_By_name, dos);

				// Long

				if (this.Modified_By_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.Modified_By_id);
				}

				// String

				writeString(this.Modified_By_email, dos);

				// String

				writeString(this.Origine, dos);

				// String

				writeString(this.Lead_Conversion_Time, dos);

				// Boolean

				if (this.Quasi_s_re == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeBoolean(this.Quasi_s_re);
				}

				// BigDecimal

				dos.writeObject(this.Expected_Revenue);

				// Integer

				writeInteger(this.Overall_Sales_Duration, dos);

				// String

				writeString(this.Account_Name_name, dos);

				// Long

				if (this.Account_Name_id == null) {
					dos.writeByte(-1);
				} else {
					dos.writeByte(0);
					dos.writeLong(this.Account_Name_id);
				}

				// String

				writeString(this.Date_de_Prochaine_Action, dos);

				// String

				writeString(this.ORGA_RH_BIG_DATA_BI, dos);

				// String

				writeString(this.Modified_Time, dos);

				// BigDecimal

				dos.writeObject(this.Amount);

				// String

				writeString(this.Date_de_d_marrage_demand_e, dos);

				// Integer

				writeInteger(this.Probability, dos);

				// String

				writeString(this.NB_jours_pr_pa_AO_est, dos);

				// String

				writeString(this.TECHNO_PRINCIPALE, dos);

				// String

				writeString(this.Contact_Name_name, dos);

				// String

				writeString(this.Contact_Name_id, dos);

				// Integer

				writeInteger(this.Sales_Cycle_Duration, dos);

				// String

				writeString(this.Type, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("Date_AO=" + Date_AO);
			sb.append(",NOM_TEC=" + NOM_TEC);
			sb.append(",owner_name=" + owner_name);
			sb.append(",owner_id=" + String.valueOf(owner_id));
			sb.append(",owner_email=" + owner_email);
			sb.append(",Montant_ACV=" + Montant_ACV);
			sb.append(",Last_Activity_Time=" + Last_Activity_Time);
			sb.append(",Lead_d_clar_diteur=" + String.valueOf(Lead_d_clar_diteur));
			sb.append(",CAMPAGNE=" + CAMPAGNE);
			sb.append(",Deal_Name=" + Deal_Name);
			sb.append(",Exchange_Rate=" + String.valueOf(Exchange_Rate));
			sb.append(",Responsable_de_la_vente_name=" + Responsable_de_la_vente_name);
			sb.append(",Responsable_de_la_vente_id=" + Responsable_de_la_vente_id);
			sb.append(",Currency=" + Currency);
			sb.append(",Stage=" + Stage);
			sb.append(",id=" + String.valueOf(id));
			sb.append(",Created_Time=" + Created_Time);
			sb.append(",Score=" + String.valueOf(Score));
			sb.append(",Created_By_name=" + Created_By_name);
			sb.append(",Created_By_id=" + String.valueOf(Created_By_id));
			sb.append(",Created_By_email=" + Created_By_email);
			sb.append(",Nombre_de_jours_estim_s=" + Nombre_de_jours_estim_s);
			sb.append(",Nbr_ann_e_eng=" + Nbr_ann_e_eng);
			sb.append(",Secteur_commercial=" + Secteur_commercial);
			sb.append(",Description=" + Description);
			sb.append(",Revue_comit=" + String.valueOf(Revue_comit));
			sb.append(",Closing_Date=" + Closing_Date);
			sb.append(",Record_Image=" + Record_Image);
			sb.append(",EDITEURS=" + EDITEURS);
			sb.append(",Modified_By_name=" + Modified_By_name);
			sb.append(",Modified_By_id=" + String.valueOf(Modified_By_id));
			sb.append(",Modified_By_email=" + Modified_By_email);
			sb.append(",Origine=" + Origine);
			sb.append(",Lead_Conversion_Time=" + Lead_Conversion_Time);
			sb.append(",Quasi_s_re=" + String.valueOf(Quasi_s_re));
			sb.append(",Expected_Revenue=" + String.valueOf(Expected_Revenue));
			sb.append(",Overall_Sales_Duration=" + String.valueOf(Overall_Sales_Duration));
			sb.append(",Account_Name_name=" + Account_Name_name);
			sb.append(",Account_Name_id=" + String.valueOf(Account_Name_id));
			sb.append(",Date_de_Prochaine_Action=" + Date_de_Prochaine_Action);
			sb.append(",ORGA_RH_BIG_DATA_BI=" + ORGA_RH_BIG_DATA_BI);
			sb.append(",Modified_Time=" + Modified_Time);
			sb.append(",Amount=" + String.valueOf(Amount));
			sb.append(",Date_de_d_marrage_demand_e=" + Date_de_d_marrage_demand_e);
			sb.append(",Probability=" + String.valueOf(Probability));
			sb.append(",NB_jours_pr_pa_AO_est=" + NB_jours_pr_pa_AO_est);
			sb.append(",TECHNO_PRINCIPALE=" + TECHNO_PRINCIPALE);
			sb.append(",Contact_Name_name=" + Contact_Name_name);
			sb.append(",Contact_Name_id=" + Contact_Name_id);
			sb.append(",Sales_Cycle_Duration=" + String.valueOf(Sales_Cycle_Duration));
			sb.append(",Type=" + Type);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row10Struct other) {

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

	public void tFileInputJSON_6Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tFileInputJSON_6_SUBPROCESS_STATE", 0);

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

				row10Struct row10 = new row10Struct();

				/**
				 * [tLogRow_1 begin ] start
				 */

				ok_Hash.put("tLogRow_1", false);
				start_Hash.put("tLogRow_1", System.currentTimeMillis());

				currentComponent = "tLogRow_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row10");
				}

				int tos_count_tLogRow_1 = 0;

				///////////////////////

				class Util_tLogRow_1 {

					String[] des_top = { ".", ".", "-", "+" };

					String[] des_head = { "|=", "=|", "-", "+" };

					String[] des_bottom = { "'", "'", "-", "+" };

					String name = "";

					java.util.List<String[]> list = new java.util.ArrayList<String[]>();

					int[] colLengths = new int[51];

					public void addRow(String[] row) {

						for (int i = 0; i < 51; i++) {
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
						for (k = 0; k < (totals + 50 - name.length()) / 2; k++) {
							sb.append(' ');
						}
						sb.append(name);
						for (int i = 0; i < totals + 50 - name.length() - k; i++) {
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

							sbformat.append("|%3$-");
							sbformat.append(colLengths[2]);
							sbformat.append("s");

							sbformat.append("|%4$-");
							sbformat.append(colLengths[3]);
							sbformat.append("s");

							sbformat.append("|%5$-");
							sbformat.append(colLengths[4]);
							sbformat.append("s");

							sbformat.append("|%6$-");
							sbformat.append(colLengths[5]);
							sbformat.append("s");

							sbformat.append("|%7$-");
							sbformat.append(colLengths[6]);
							sbformat.append("s");

							sbformat.append("|%8$-");
							sbformat.append(colLengths[7]);
							sbformat.append("s");

							sbformat.append("|%9$-");
							sbformat.append(colLengths[8]);
							sbformat.append("s");

							sbformat.append("|%10$-");
							sbformat.append(colLengths[9]);
							sbformat.append("s");

							sbformat.append("|%11$-");
							sbformat.append(colLengths[10]);
							sbformat.append("s");

							sbformat.append("|%12$-");
							sbformat.append(colLengths[11]);
							sbformat.append("s");

							sbformat.append("|%13$-");
							sbformat.append(colLengths[12]);
							sbformat.append("s");

							sbformat.append("|%14$-");
							sbformat.append(colLengths[13]);
							sbformat.append("s");

							sbformat.append("|%15$-");
							sbformat.append(colLengths[14]);
							sbformat.append("s");

							sbformat.append("|%16$-");
							sbformat.append(colLengths[15]);
							sbformat.append("s");

							sbformat.append("|%17$-");
							sbformat.append(colLengths[16]);
							sbformat.append("s");

							sbformat.append("|%18$-");
							sbformat.append(colLengths[17]);
							sbformat.append("s");

							sbformat.append("|%19$-");
							sbformat.append(colLengths[18]);
							sbformat.append("s");

							sbformat.append("|%20$-");
							sbformat.append(colLengths[19]);
							sbformat.append("s");

							sbformat.append("|%21$-");
							sbformat.append(colLengths[20]);
							sbformat.append("s");

							sbformat.append("|%22$-");
							sbformat.append(colLengths[21]);
							sbformat.append("s");

							sbformat.append("|%23$-");
							sbformat.append(colLengths[22]);
							sbformat.append("s");

							sbformat.append("|%24$-");
							sbformat.append(colLengths[23]);
							sbformat.append("s");

							sbformat.append("|%25$-");
							sbformat.append(colLengths[24]);
							sbformat.append("s");

							sbformat.append("|%26$-");
							sbformat.append(colLengths[25]);
							sbformat.append("s");

							sbformat.append("|%27$-");
							sbformat.append(colLengths[26]);
							sbformat.append("s");

							sbformat.append("|%28$-");
							sbformat.append(colLengths[27]);
							sbformat.append("s");

							sbformat.append("|%29$-");
							sbformat.append(colLengths[28]);
							sbformat.append("s");

							sbformat.append("|%30$-");
							sbformat.append(colLengths[29]);
							sbformat.append("s");

							sbformat.append("|%31$-");
							sbformat.append(colLengths[30]);
							sbformat.append("s");

							sbformat.append("|%32$-");
							sbformat.append(colLengths[31]);
							sbformat.append("s");

							sbformat.append("|%33$-");
							sbformat.append(colLengths[32]);
							sbformat.append("s");

							sbformat.append("|%34$-");
							sbformat.append(colLengths[33]);
							sbformat.append("s");

							sbformat.append("|%35$-");
							sbformat.append(colLengths[34]);
							sbformat.append("s");

							sbformat.append("|%36$-");
							sbformat.append(colLengths[35]);
							sbformat.append("s");

							sbformat.append("|%37$-");
							sbformat.append(colLengths[36]);
							sbformat.append("s");

							sbformat.append("|%38$-");
							sbformat.append(colLengths[37]);
							sbformat.append("s");

							sbformat.append("|%39$-");
							sbformat.append(colLengths[38]);
							sbformat.append("s");

							sbformat.append("|%40$-");
							sbformat.append(colLengths[39]);
							sbformat.append("s");

							sbformat.append("|%41$-");
							sbformat.append(colLengths[40]);
							sbformat.append("s");

							sbformat.append("|%42$-");
							sbformat.append(colLengths[41]);
							sbformat.append("s");

							sbformat.append("|%43$-");
							sbformat.append(colLengths[42]);
							sbformat.append("s");

							sbformat.append("|%44$-");
							sbformat.append(colLengths[43]);
							sbformat.append("s");

							sbformat.append("|%45$-");
							sbformat.append(colLengths[44]);
							sbformat.append("s");

							sbformat.append("|%46$-");
							sbformat.append(colLengths[45]);
							sbformat.append("s");

							sbformat.append("|%47$-");
							sbformat.append(colLengths[46]);
							sbformat.append("s");

							sbformat.append("|%48$-");
							sbformat.append(colLengths[47]);
							sbformat.append("s");

							sbformat.append("|%49$-");
							sbformat.append(colLengths[48]);
							sbformat.append("s");

							sbformat.append("|%50$-");
							sbformat.append(colLengths[49]);
							sbformat.append("s");

							sbformat.append("|%51$-");
							sbformat.append(colLengths[50]);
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

						for (int i = 0; i < colLengths[1] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[2] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[3] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[4] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[5] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[6] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[7] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[8] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[9] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[10] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[11] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[12] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[13] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[14] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[15] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[16] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[17] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[18] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[19] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[20] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[21] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[22] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[23] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[24] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[25] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[26] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[27] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[28] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[29] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[30] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[31] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[32] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[33] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[34] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[35] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[36] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[37] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[38] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[39] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[40] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[41] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[42] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[43] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[44] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[45] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[46] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[47] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[48] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[49] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);

						// last column
						for (int i = 0; i < colLengths[50] - fillChars[1].length() + 1; i++) {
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
				util_tLogRow_1.addRow(new String[] { "Date_AO", "NOM_TEC", "owner_name", "owner_id", "owner_email",
						"Montant_ACV", "Last_Activity_Time", "Lead_d_clar_diteur", "CAMPAGNE", "Deal_Name",
						"Exchange_Rate", "Responsable_de_la_vente_name", "Responsable_de_la_vente_id", "Currency",
						"Stage", "id", "Created_Time", "Score", "Created_By_name", "Created_By_id", "Created_By_email",
						"Nombre_de_jours_estim_s", "Nbr_ann_e_eng", "Secteur_commercial", "Description", "Revue_comit",
						"Closing_Date", "Record_Image", "EDITEURS", "Modified_By_name", "Modified_By_id",
						"Modified_By_email", "Origine", "Lead_Conversion_Time", "Quasi_s_re", "Expected_Revenue",
						"Overall_Sales_Duration", "Account_Name_name", "Account_Name_id", "Date_de_Prochaine_Action",
						"ORGA_RH_BIG_DATA_BI", "Modified_Time", "Amount", "Date_de_d_marrage_demand_e", "Probability",
						"NB_jours_pr_pa_AO_est", "TECHNO_PRINCIPALE", "Contact_Name_name", "Contact_Name_id",
						"Sales_Cycle_Duration", "Type", });
				StringBuilder strBuffer_tLogRow_1 = null;
				int nb_line_tLogRow_1 = 0;
///////////////////////    			

				/**
				 * [tLogRow_1 begin ] stop
				 */

				/**
				 * [tFileInputJSON_6 begin ] start
				 */

				ok_Hash.put("tFileInputJSON_6", false);
				start_Hash.put("tFileInputJSON_6", System.currentTimeMillis());

				currentComponent = "tFileInputJSON_6";

				int tos_count_tFileInputJSON_6 = 0;

				class JsonPathCache_tFileInputJSON_6 {
					final java.util.Map<String, com.jayway.jsonpath.JsonPath> jsonPathString2compiledJsonPath = new java.util.HashMap<String, com.jayway.jsonpath.JsonPath>();

					public com.jayway.jsonpath.JsonPath getCompiledJsonPath(String jsonPath) {
						if (jsonPathString2compiledJsonPath.containsKey(jsonPath)) {
							return jsonPathString2compiledJsonPath.get(jsonPath);
						} else {
							com.jayway.jsonpath.JsonPath compiledLoopPath = com.jayway.jsonpath.JsonPath
									.compile(jsonPath);
							jsonPathString2compiledJsonPath.put(jsonPath, compiledLoopPath);
							return compiledLoopPath;
						}
					}
				}

				int nb_line_tFileInputJSON_6 = 0;

				JsonPathCache_tFileInputJSON_6 jsonPathCache_tFileInputJSON_6 = new JsonPathCache_tFileInputJSON_6();

				String loopPath_tFileInputJSON_6 = "$.data[*]";
				java.util.List<Object> resultset_tFileInputJSON_6 = new java.util.ArrayList<Object>();

				java.io.InputStream is_tFileInputJSON_6 = null;
				com.jayway.jsonpath.ParseContext parseContext_tFileInputJSON_6 = com.jayway.jsonpath.JsonPath
						.using(com.jayway.jsonpath.Configuration.defaultConfiguration());
				Object filenameOrStream_tFileInputJSON_6 = null;
				try {
					filenameOrStream_tFileInputJSON_6 = ((String) globalMap.get("tFileOutputRaw_1_FILENAME_PATH"));
				} catch (java.lang.Exception e_tFileInputJSON_6) {
					globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());

					globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
					System.err.println(e_tFileInputJSON_6.getMessage());
				}

				com.jayway.jsonpath.ReadContext document_tFileInputJSON_6 = null;
				try {
					if (filenameOrStream_tFileInputJSON_6 instanceof java.io.InputStream) {
						is_tFileInputJSON_6 = (java.io.InputStream) filenameOrStream_tFileInputJSON_6;
					} else {

						is_tFileInputJSON_6 = new java.io.FileInputStream((String) filenameOrStream_tFileInputJSON_6);

					}

					document_tFileInputJSON_6 = parseContext_tFileInputJSON_6.parse(is_tFileInputJSON_6, "ISO-8859-1");
					com.jayway.jsonpath.JsonPath compiledLoopPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
							.getCompiledJsonPath(loopPath_tFileInputJSON_6);
					Object result_tFileInputJSON_6 = document_tFileInputJSON_6.read(compiledLoopPath_tFileInputJSON_6,
							net.minidev.json.JSONObject.class);
					if (result_tFileInputJSON_6 instanceof net.minidev.json.JSONArray) {
						resultset_tFileInputJSON_6 = (net.minidev.json.JSONArray) result_tFileInputJSON_6;
					} else {
						resultset_tFileInputJSON_6.add(result_tFileInputJSON_6);
					}
				} catch (java.lang.Exception e_tFileInputJSON_6) {
					globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
					globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
					System.err.println(e_tFileInputJSON_6.getMessage());
				} finally {
					if (is_tFileInputJSON_6 != null) {
						is_tFileInputJSON_6.close();
					}
				}

				String jsonPath_tFileInputJSON_6 = null;
				com.jayway.jsonpath.JsonPath compiledJsonPath_tFileInputJSON_6 = null;

				Object value_tFileInputJSON_6 = null;
				Object root_tFileInputJSON_6 = null;
				for (Object row_tFileInputJSON_6 : resultset_tFileInputJSON_6) {
					nb_line_tFileInputJSON_6++;
					row10 = null;
					boolean whetherReject_tFileInputJSON_6 = false;
					row10 = new row10Struct();

					try {
						jsonPath_tFileInputJSON_6 = "Date_AO";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Date_AO = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Date_AO =

									null;
						}
						jsonPath_tFileInputJSON_6 = "NOM_TEC";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.NOM_TEC = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.NOM_TEC =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Owner.name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.owner_name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.owner_name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Owner.id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.owner_id = ParserUtils.parseTo_Long(value_tFileInputJSON_6.toString());
							} else {
								row10.owner_id =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.owner_id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Owner.email";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.owner_email = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.owner_email =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Montant_ACV";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Montant_ACV = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Montant_ACV =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Last_Activity_Time";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Last_Activity_Time = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Last_Activity_Time =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Lead_d_clar_diteur";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Lead_d_clar_diteur = ParserUtils
										.parseTo_Boolean(value_tFileInputJSON_6.toString());
							} else {
								row10.Lead_d_clar_diteur =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Lead_d_clar_diteur =

									null;
						}
						jsonPath_tFileInputJSON_6 = "CAMPAGNE";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.CAMPAGNE = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.CAMPAGNE =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Deal_Name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Deal_Name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Deal_Name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Exchange_Rate";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Exchange_Rate = ParserUtils.parseTo_Integer(value_tFileInputJSON_6.toString());
							} else {
								row10.Exchange_Rate =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Exchange_Rate =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Responsable_de_la_vente.name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Responsable_de_la_vente_name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Responsable_de_la_vente_name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Responsable_de_la_vente.id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Responsable_de_la_vente_id = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Responsable_de_la_vente_id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Currency";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Currency = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Currency =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Stage";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Stage = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Stage =

									null;
						}
						jsonPath_tFileInputJSON_6 = "id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.id = ParserUtils.parseTo_Long(value_tFileInputJSON_6.toString());
							} else {
								row10.id =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Created_Time";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Created_Time = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Created_Time =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Score";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Score = ParserUtils.parseTo_Integer(value_tFileInputJSON_6.toString());
							} else {
								row10.Score =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Score =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Created_By.name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Created_By_name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Created_By_name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Created_By.id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Created_By_id = ParserUtils.parseTo_Long(value_tFileInputJSON_6.toString());
							} else {
								row10.Created_By_id =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Created_By_id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Created_By.email";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Created_By_email = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Created_By_email =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Nombre_de_jours_estim_s";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Nombre_de_jours_estim_s = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Nombre_de_jours_estim_s =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Nbr_ann_e_eng";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Nbr_ann_e_eng = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Nbr_ann_e_eng =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Secteur_commercial";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Secteur_commercial = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Secteur_commercial =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Description";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Description = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Description =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Revue_comit";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Revue_comit = ParserUtils.parseTo_Boolean(value_tFileInputJSON_6.toString());
							} else {
								row10.Revue_comit =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Revue_comit =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Closing_Date";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Closing_Date = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Closing_Date =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Record_Image";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Record_Image = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Record_Image =

									null;
						}
						jsonPath_tFileInputJSON_6 = "EDITEURS";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.EDITEURS = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.EDITEURS =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Modified_By.name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Modified_By_name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Modified_By_name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Modified_By.id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Modified_By_id = ParserUtils.parseTo_Long(value_tFileInputJSON_6.toString());
							} else {
								row10.Modified_By_id =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Modified_By_id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Modified_By.email";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Modified_By_email = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Modified_By_email =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Origine";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Origine = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Origine =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Lead_Conversion_Time";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Lead_Conversion_Time = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Lead_Conversion_Time =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Quasi_s_re";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Quasi_s_re = ParserUtils.parseTo_Boolean(value_tFileInputJSON_6.toString());
							} else {
								row10.Quasi_s_re =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Quasi_s_re =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Expected_Revenue";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Expected_Revenue = ParserUtils
										.parseTo_BigDecimal(value_tFileInputJSON_6.toString());
							} else {
								row10.Expected_Revenue =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Expected_Revenue =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Overall_Sales_Duration";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Overall_Sales_Duration = ParserUtils
										.parseTo_Integer(value_tFileInputJSON_6.toString());
							} else {
								row10.Overall_Sales_Duration =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Overall_Sales_Duration =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Account_Name.name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Account_Name_name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Account_Name_name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Account_Name.id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Account_Name_id = ParserUtils.parseTo_Long(value_tFileInputJSON_6.toString());
							} else {
								row10.Account_Name_id =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Account_Name_id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Date_de_Prochaine_Action";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Date_de_Prochaine_Action = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Date_de_Prochaine_Action =

									null;
						}
						jsonPath_tFileInputJSON_6 = "ORGA_RH_BIG_DATA_BI";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.ORGA_RH_BIG_DATA_BI = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.ORGA_RH_BIG_DATA_BI =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Modified_Time";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Modified_Time = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Modified_Time =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Amount";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Amount = ParserUtils.parseTo_BigDecimal(value_tFileInputJSON_6.toString());
							} else {
								row10.Amount =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Amount =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Date_de_d_marrage_demand_e";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Date_de_d_marrage_demand_e = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Date_de_d_marrage_demand_e =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Probability";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Probability = ParserUtils.parseTo_Integer(value_tFileInputJSON_6.toString());
							} else {
								row10.Probability =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Probability =

									null;
						}
						jsonPath_tFileInputJSON_6 = "NB_jours_pr_pa_AO_est";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.NB_jours_pr_pa_AO_est = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.NB_jours_pr_pa_AO_est =

									null;
						}
						jsonPath_tFileInputJSON_6 = "TECHNO_PRINCIPALE";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.TECHNO_PRINCIPALE = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.TECHNO_PRINCIPALE =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Contact_Name.name";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Contact_Name_name = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Contact_Name_name =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Contact_Name.id";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Contact_Name_id = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Contact_Name_id =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Sales_Cycle_Duration";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							if (value_tFileInputJSON_6 != null && !value_tFileInputJSON_6.toString().isEmpty()) {
								row10.Sales_Cycle_Duration = ParserUtils
										.parseTo_Integer(value_tFileInputJSON_6.toString());
							} else {
								row10.Sales_Cycle_Duration =

										null;
							}
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Sales_Cycle_Duration =

									null;
						}
						jsonPath_tFileInputJSON_6 = "Type";
						compiledJsonPath_tFileInputJSON_6 = jsonPathCache_tFileInputJSON_6
								.getCompiledJsonPath(jsonPath_tFileInputJSON_6);

						try {

							if (jsonPath_tFileInputJSON_6.startsWith("$")) {
								if (root_tFileInputJSON_6 == null) {
									root_tFileInputJSON_6 = document_tFileInputJSON_6
											.read(jsonPathCache_tFileInputJSON_6.getCompiledJsonPath("$"));
								}
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(root_tFileInputJSON_6);
							} else {
								value_tFileInputJSON_6 = compiledJsonPath_tFileInputJSON_6.read(row_tFileInputJSON_6);
							}
							row10.Type = value_tFileInputJSON_6 == null ?

									null : value_tFileInputJSON_6.toString();
						} catch (com.jayway.jsonpath.PathNotFoundException e_tFileInputJSON_6) {
							globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
							row10.Type =

									null;
						}
					} catch (java.lang.Exception e_tFileInputJSON_6) {
						globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
						whetherReject_tFileInputJSON_6 = true;
						System.err.println(e_tFileInputJSON_6.getMessage());
						row10 = null;
						globalMap.put("tFileInputJSON_6_ERROR_MESSAGE", e_tFileInputJSON_6.getMessage());
					}
//}

					/**
					 * [tFileInputJSON_6 begin ] stop
					 */

					/**
					 * [tFileInputJSON_6 main ] start
					 */

					currentComponent = "tFileInputJSON_6";

					tos_count_tFileInputJSON_6++;

					/**
					 * [tFileInputJSON_6 main ] stop
					 */

					/**
					 * [tFileInputJSON_6 process_data_begin ] start
					 */

					currentComponent = "tFileInputJSON_6";

					/**
					 * [tFileInputJSON_6 process_data_begin ] stop
					 */
// Start of branch "row10"
					if (row10 != null) {

						/**
						 * [tLogRow_1 main ] start
						 */

						currentComponent = "tLogRow_1";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row10"

							);
						}

///////////////////////		

						String[] row_tLogRow_1 = new String[51];

						if (row10.Date_AO != null) { //
							row_tLogRow_1[0] = String.valueOf(row10.Date_AO);

						} //

						if (row10.NOM_TEC != null) { //
							row_tLogRow_1[1] = String.valueOf(row10.NOM_TEC);

						} //

						if (row10.owner_name != null) { //
							row_tLogRow_1[2] = String.valueOf(row10.owner_name);

						} //

						if (row10.owner_id != null) { //
							row_tLogRow_1[3] = String.valueOf(row10.owner_id);

						} //

						if (row10.owner_email != null) { //
							row_tLogRow_1[4] = String.valueOf(row10.owner_email);

						} //

						if (row10.Montant_ACV != null) { //
							row_tLogRow_1[5] = String.valueOf(row10.Montant_ACV);

						} //

						if (row10.Last_Activity_Time != null) { //
							row_tLogRow_1[6] = String.valueOf(row10.Last_Activity_Time);

						} //

						if (row10.Lead_d_clar_diteur != null) { //
							row_tLogRow_1[7] = String.valueOf(row10.Lead_d_clar_diteur);

						} //

						if (row10.CAMPAGNE != null) { //
							row_tLogRow_1[8] = String.valueOf(row10.CAMPAGNE);

						} //

						if (row10.Deal_Name != null) { //
							row_tLogRow_1[9] = String.valueOf(row10.Deal_Name);

						} //

						if (row10.Exchange_Rate != null) { //
							row_tLogRow_1[10] = String.valueOf(row10.Exchange_Rate);

						} //

						if (row10.Responsable_de_la_vente_name != null) { //
							row_tLogRow_1[11] = String.valueOf(row10.Responsable_de_la_vente_name);

						} //

						if (row10.Responsable_de_la_vente_id != null) { //
							row_tLogRow_1[12] = String.valueOf(row10.Responsable_de_la_vente_id);

						} //

						if (row10.Currency != null) { //
							row_tLogRow_1[13] = String.valueOf(row10.Currency);

						} //

						if (row10.Stage != null) { //
							row_tLogRow_1[14] = String.valueOf(row10.Stage);

						} //

						if (row10.id != null) { //
							row_tLogRow_1[15] = String.valueOf(row10.id);

						} //

						if (row10.Created_Time != null) { //
							row_tLogRow_1[16] = String.valueOf(row10.Created_Time);

						} //

						if (row10.Score != null) { //
							row_tLogRow_1[17] = String.valueOf(row10.Score);

						} //

						if (row10.Created_By_name != null) { //
							row_tLogRow_1[18] = String.valueOf(row10.Created_By_name);

						} //

						if (row10.Created_By_id != null) { //
							row_tLogRow_1[19] = String.valueOf(row10.Created_By_id);

						} //

						if (row10.Created_By_email != null) { //
							row_tLogRow_1[20] = String.valueOf(row10.Created_By_email);

						} //

						if (row10.Nombre_de_jours_estim_s != null) { //
							row_tLogRow_1[21] = String.valueOf(row10.Nombre_de_jours_estim_s);

						} //

						if (row10.Nbr_ann_e_eng != null) { //
							row_tLogRow_1[22] = String.valueOf(row10.Nbr_ann_e_eng);

						} //

						if (row10.Secteur_commercial != null) { //
							row_tLogRow_1[23] = String.valueOf(row10.Secteur_commercial);

						} //

						if (row10.Description != null) { //
							row_tLogRow_1[24] = String.valueOf(row10.Description);

						} //

						if (row10.Revue_comit != null) { //
							row_tLogRow_1[25] = String.valueOf(row10.Revue_comit);

						} //

						if (row10.Closing_Date != null) { //
							row_tLogRow_1[26] = String.valueOf(row10.Closing_Date);

						} //

						if (row10.Record_Image != null) { //
							row_tLogRow_1[27] = String.valueOf(row10.Record_Image);

						} //

						if (row10.EDITEURS != null) { //
							row_tLogRow_1[28] = String.valueOf(row10.EDITEURS);

						} //

						if (row10.Modified_By_name != null) { //
							row_tLogRow_1[29] = String.valueOf(row10.Modified_By_name);

						} //

						if (row10.Modified_By_id != null) { //
							row_tLogRow_1[30] = String.valueOf(row10.Modified_By_id);

						} //

						if (row10.Modified_By_email != null) { //
							row_tLogRow_1[31] = String.valueOf(row10.Modified_By_email);

						} //

						if (row10.Origine != null) { //
							row_tLogRow_1[32] = String.valueOf(row10.Origine);

						} //

						if (row10.Lead_Conversion_Time != null) { //
							row_tLogRow_1[33] = String.valueOf(row10.Lead_Conversion_Time);

						} //

						if (row10.Quasi_s_re != null) { //
							row_tLogRow_1[34] = String.valueOf(row10.Quasi_s_re);

						} //

						if (row10.Expected_Revenue != null) { //
							row_tLogRow_1[35] = row10.Expected_Revenue.setScale(2, java.math.RoundingMode.HALF_UP)
									.toPlainString();

						} //

						if (row10.Overall_Sales_Duration != null) { //
							row_tLogRow_1[36] = String.valueOf(row10.Overall_Sales_Duration);

						} //

						if (row10.Account_Name_name != null) { //
							row_tLogRow_1[37] = String.valueOf(row10.Account_Name_name);

						} //

						if (row10.Account_Name_id != null) { //
							row_tLogRow_1[38] = String.valueOf(row10.Account_Name_id);

						} //

						if (row10.Date_de_Prochaine_Action != null) { //
							row_tLogRow_1[39] = String.valueOf(row10.Date_de_Prochaine_Action);

						} //

						if (row10.ORGA_RH_BIG_DATA_BI != null) { //
							row_tLogRow_1[40] = String.valueOf(row10.ORGA_RH_BIG_DATA_BI);

						} //

						if (row10.Modified_Time != null) { //
							row_tLogRow_1[41] = String.valueOf(row10.Modified_Time);

						} //

						if (row10.Amount != null) { //
							row_tLogRow_1[42] = row10.Amount.setScale(2, java.math.RoundingMode.HALF_UP)
									.toPlainString();

						} //

						if (row10.Date_de_d_marrage_demand_e != null) { //
							row_tLogRow_1[43] = String.valueOf(row10.Date_de_d_marrage_demand_e);

						} //

						if (row10.Probability != null) { //
							row_tLogRow_1[44] = String.valueOf(row10.Probability);

						} //

						if (row10.NB_jours_pr_pa_AO_est != null) { //
							row_tLogRow_1[45] = String.valueOf(row10.NB_jours_pr_pa_AO_est);

						} //

						if (row10.TECHNO_PRINCIPALE != null) { //
							row_tLogRow_1[46] = String.valueOf(row10.TECHNO_PRINCIPALE);

						} //

						if (row10.Contact_Name_name != null) { //
							row_tLogRow_1[47] = String.valueOf(row10.Contact_Name_name);

						} //

						if (row10.Contact_Name_id != null) { //
							row_tLogRow_1[48] = String.valueOf(row10.Contact_Name_id);

						} //

						if (row10.Sales_Cycle_Duration != null) { //
							row_tLogRow_1[49] = String.valueOf(row10.Sales_Cycle_Duration);

						} //

						if (row10.Type != null) { //
							row_tLogRow_1[50] = String.valueOf(row10.Type);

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

					} // End of branch "row10"

					/**
					 * [tFileInputJSON_6 process_data_end ] start
					 */

					currentComponent = "tFileInputJSON_6";

					/**
					 * [tFileInputJSON_6 process_data_end ] stop
					 */

					/**
					 * [tFileInputJSON_6 end ] start
					 */

					currentComponent = "tFileInputJSON_6";

				}
				globalMap.put("tFileInputJSON_6_NB_LINE", nb_line_tFileInputJSON_6);

				ok_Hash.put("tFileInputJSON_6", true);
				end_Hash.put("tFileInputJSON_6", System.currentTimeMillis());

				/**
				 * [tFileInputJSON_6 end ] stop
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
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row10");
				}

				ok_Hash.put("tLogRow_1", true);
				end_Hash.put("tLogRow_1", System.currentTimeMillis());

				/**
				 * [tLogRow_1 end ] stop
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
				 * [tFileInputJSON_6 finally ] start
				 */

				currentComponent = "tFileInputJSON_6";

				/**
				 * [tFileInputJSON_6 finally ] stop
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

		globalMap.put("tFileInputJSON_6_SUBPROCESS_STATE", 1);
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
	public String contextStr = "Default";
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
		final cmprhsion cmprhsionClass = new cmprhsion();

		int exitCode = cmprhsionClass.runJobInTOS(args);

		System.exit(exitCode);
	}

	public String[][] runJob(String[] args) {

		int exitCode = runJobInTOS(args);
		String[][] bufferValue = new String[][] { { Integer.toString(exitCode) } };

		return bufferValue;
	}

	public boolean hastBufferOutputComponent() {
		boolean hastBufferOutput = false;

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
			java.io.InputStream inContext = cmprhsion.class.getClassLoader()
					.getResourceAsStream("bi_next/cmprhsion_0_1/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = cmprhsion.class.getClassLoader()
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
					context.setContextType("MYSQL_ODS_Server", "id_String");
					if (context.getStringValue("MYSQL_ODS_Server") == null) {
						context.MYSQL_ODS_Server = null;
					} else {
						context.MYSQL_ODS_Server = (String) context.getProperty("MYSQL_ODS_Server");
					}
					context.setContextType("MYSQL_ODS_Database", "id_String");
					if (context.getStringValue("MYSQL_ODS_Database") == null) {
						context.MYSQL_ODS_Database = null;
					} else {
						context.MYSQL_ODS_Database = (String) context.getProperty("MYSQL_ODS_Database");
					}
					context.setContextType("MYSQL_ODS_AdditionalParams", "id_String");
					if (context.getStringValue("MYSQL_ODS_AdditionalParams") == null) {
						context.MYSQL_ODS_AdditionalParams = null;
					} else {
						context.MYSQL_ODS_AdditionalParams = (String) context.getProperty("MYSQL_ODS_AdditionalParams");
					}
					context.setContextType("MYSQL_ODS_Port", "id_String");
					if (context.getStringValue("MYSQL_ODS_Port") == null) {
						context.MYSQL_ODS_Port = null;
					} else {
						context.MYSQL_ODS_Port = (String) context.getProperty("MYSQL_ODS_Port");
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
			if (parentContextMap.containsKey("MYSQL_ODS_Login")) {
				context.MYSQL_ODS_Login = (String) parentContextMap.get("MYSQL_ODS_Login");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Password")) {
				context.MYSQL_ODS_Password = (java.lang.String) parentContextMap.get("MYSQL_ODS_Password");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Server")) {
				context.MYSQL_ODS_Server = (String) parentContextMap.get("MYSQL_ODS_Server");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Database")) {
				context.MYSQL_ODS_Database = (String) parentContextMap.get("MYSQL_ODS_Database");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_AdditionalParams")) {
				context.MYSQL_ODS_AdditionalParams = (String) parentContextMap.get("MYSQL_ODS_AdditionalParams");
			}
			if (parentContextMap.containsKey("MYSQL_ODS_Port")) {
				context.MYSQL_ODS_Port = (String) parentContextMap.get("MYSQL_ODS_Port");
			}
		}

		// Resume: init the resumeUtil
		resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
		resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
		resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
		parametersToEncrypt.add("MYSQL_ODS_Password");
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
			tFileInputJSON_3Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputJSON_3) {
			globalMap.put("tFileInputJSON_3_SUBPROCESS_STATE", -1);

			e_tFileInputJSON_3.printStackTrace();

		}
		try {
			errorCode = null;
			tFileInputJSON_4Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputJSON_4) {
			globalMap.put("tFileInputJSON_4_SUBPROCESS_STATE", -1);

			e_tFileInputJSON_4.printStackTrace();

		}
		try {
			errorCode = null;
			tFileInputJSON_5Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputJSON_5) {
			globalMap.put("tFileInputJSON_5_SUBPROCESS_STATE", -1);

			e_tFileInputJSON_5.printStackTrace();

		}
		try {
			errorCode = null;
			tFileInputJSON_6Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tFileInputJSON_6) {
			globalMap.put("tFileInputJSON_6_SUBPROCESS_STATE", -1);

			e_tFileInputJSON_6.printStackTrace();

		}

		this.globalResumeTicket = true;// to run tPostJob

		end = System.currentTimeMillis();

		if (watch) {
			System.out.println((end - startTime) + " milliseconds");
		}

		endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		if (false) {
			System.out.println((endUsedMemory - startUsedMemory) + " bytes memory increase when running : cmprhsion");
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
 * 183063 characters generated by Talend Open Studio for Data Integration on the
 * 12 juin 2025 à 15:33:07 CEST
 ************************************************************************************************/