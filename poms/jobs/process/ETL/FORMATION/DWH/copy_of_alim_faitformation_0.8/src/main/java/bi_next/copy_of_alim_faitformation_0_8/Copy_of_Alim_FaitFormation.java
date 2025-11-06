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

package bi_next.copy_of_alim_faitformation_0_8;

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
import routines.Hachage;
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

//the import part of tJava_3
//import java.util.List;

//the import part of tJava_2
//import java.util.List;

@SuppressWarnings("unused")

/**
 * Job: Copy_of_Alim_FaitFormation Purpose: <br>
 * Description: <br>
 * 
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status
 */
public class Copy_of_Alim_FaitFormation implements TalendJob {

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

			if (MYSQL_DWH_AdditionalParams != null) {

				this.setProperty("MYSQL_DWH_AdditionalParams", MYSQL_DWH_AdditionalParams.toString());

			}

			if (MYSQL_DWH_Database != null) {

				this.setProperty("MYSQL_DWH_Database", MYSQL_DWH_Database.toString());

			}

			if (MYSQL_DWH_Login != null) {

				this.setProperty("MYSQL_DWH_Login", MYSQL_DWH_Login.toString());

			}

			if (MYSQL_DWH_Password != null) {

				this.setProperty("MYSQL_DWH_Password", MYSQL_DWH_Password.toString());

			}

			if (MYSQL_DWH_Port != null) {

				this.setProperty("MYSQL_DWH_Port", MYSQL_DWH_Port.toString());

			}

			if (MYSQL_DWH_Server != null) {

				this.setProperty("MYSQL_DWH_Server", MYSQL_DWH_Server.toString());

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

		public String MYSQL_DWH_AdditionalParams;

		public String getMYSQL_DWH_AdditionalParams() {
			return this.MYSQL_DWH_AdditionalParams;
		}

		public String MYSQL_DWH_Database;

		public String getMYSQL_DWH_Database() {
			return this.MYSQL_DWH_Database;
		}

		public String MYSQL_DWH_Login;

		public String getMYSQL_DWH_Login() {
			return this.MYSQL_DWH_Login;
		}

		public java.lang.String MYSQL_DWH_Password;

		public java.lang.String getMYSQL_DWH_Password() {
			return this.MYSQL_DWH_Password;
		}

		public String MYSQL_DWH_Port;

		public String getMYSQL_DWH_Port() {
			return this.MYSQL_DWH_Port;
		}

		public String MYSQL_DWH_Server;

		public String getMYSQL_DWH_Server() {
			return this.MYSQL_DWH_Server;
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

	private final String jobVersion = "0.8";
	private final String jobName = "Copy_of_Alim_FaitFormation";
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
					Copy_of_Alim_FaitFormation.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(Copy_of_Alim_FaitFormation.this, new Object[] { e, currentComponent, globalMap });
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

	public void tDBInput_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFlowToIterate_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJava_3_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_4_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBOutput_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_6_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_7_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBOutput_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_10_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tNormalize_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_11_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFilterRow_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_12_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBOutput_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_7_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_7_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJava_2_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tJava_2_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_4_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row8_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_6_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_3_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_6_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_2_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_7_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tJava_2_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public static class row4Struct implements routines.system.IPersistableRow<row4Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public long nb_lignes_src;

		public long getNb_lignes_src() {
			return this.nb_lignes_src;
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.nb_lignes_src = dis.readLong();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.nb_lignes_src = dis.readLong();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// long

				dos.writeLong(this.nb_lignes_src);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// long

				dos.writeLong(this.nb_lignes_src);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("nb_lignes_src=" + String.valueOf(nb_lignes_src));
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

	public void tDBInput_3Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_3_SUBPROCESS_STATE", 0);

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

				row4Struct row4 = new row4Struct();

				/**
				 * [tFlowToIterate_1 begin ] start
				 */

				int NB_ITERATE_tJava_3 = 0; // for statistics

				ok_Hash.put("tFlowToIterate_1", false);
				start_Hash.put("tFlowToIterate_1", System.currentTimeMillis());

				currentComponent = "tFlowToIterate_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row4");
				}

				int tos_count_tFlowToIterate_1 = 0;

				int nb_line_tFlowToIterate_1 = 0;
				int counter_tFlowToIterate_1 = 0;

				/**
				 * [tFlowToIterate_1 begin ] stop
				 */

				/**
				 * [tDBInput_3 begin ] start
				 */

				ok_Hash.put("tDBInput_3", false);
				start_Hash.put("tDBInput_3", System.currentTimeMillis());

				currentComponent = "tDBInput_3";

				int tos_count_tDBInput_3 = 0;

				java.util.Calendar calendar_tDBInput_3 = java.util.Calendar.getInstance();
				calendar_tDBInput_3.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_3 = calendar_tDBInput_3.getTime();
				int nb_line_tDBInput_3 = 0;
				java.sql.Connection conn_tDBInput_3 = null;
				String driverClass_tDBInput_3 = "com.mysql.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_3 = java.lang.Class.forName(driverClass_tDBInput_3);
				String dbUser_tDBInput_3 = root;

				final String decryptedPassword_tDBInput_3 = root;

				String dbPwd_tDBInput_3 = decryptedPassword_tDBInput_3;

				String properties_tDBInput_3 = context.MYSQL_ODS_AdditionalParams;
				if (properties_tDBInput_3 == null || properties_tDBInput_3.trim().length() == 0) {
					properties_tDBInput_3 = "";
				}
				String url_tDBInput_3 = "jdbc:mysql://" + "localhost" + ":" + 3306 + "/" + ods_developpement + "?"
						+ properties_tDBInput_3;

				conn_tDBInput_3 = java.sql.DriverManager.getConnection(url_tDBInput_3, dbUser_tDBInput_3,
						dbPwd_tDBInput_3);

				java.sql.Statement stmt_tDBInput_3 = conn_tDBInput_3.createStatement();

				String dbquery_tDBInput_3 = "SELECT count(*) as nb_lignes_src\nFROM `formation_notes_stagiaires`";

				globalMap.put("tDBInput_3_QUERY", dbquery_tDBInput_3);
				java.sql.ResultSet rs_tDBInput_3 = null;

				try {
					rs_tDBInput_3 = stmt_tDBInput_3.executeQuery(dbquery_tDBInput_3);
					java.sql.ResultSetMetaData rsmd_tDBInput_3 = rs_tDBInput_3.getMetaData();
					int colQtyInRs_tDBInput_3 = rsmd_tDBInput_3.getColumnCount();

					String tmpContent_tDBInput_3 = null;

					while (rs_tDBInput_3.next()) {
						nb_line_tDBInput_3++;

						if (colQtyInRs_tDBInput_3 < 1) {
							row4.nb_lignes_src = 0;
						} else {

							row4.nb_lignes_src = rs_tDBInput_3.getLong(1);
							if (rs_tDBInput_3.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}

						/**
						 * [tDBInput_3 begin ] stop
						 */

						/**
						 * [tDBInput_3 main ] start
						 */

						currentComponent = "tDBInput_3";

						tos_count_tDBInput_3++;

						/**
						 * [tDBInput_3 main ] stop
						 */

						/**
						 * [tDBInput_3 process_data_begin ] start
						 */

						currentComponent = "tDBInput_3";

						/**
						 * [tDBInput_3 process_data_begin ] stop
						 */

						/**
						 * [tFlowToIterate_1 main ] start
						 */

						currentComponent = "tFlowToIterate_1";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row4"

							);
						}

						globalMap.put("row4.nb_lignes_src", row4.nb_lignes_src);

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
						NB_ITERATE_tJava_3++;

						if (execStat) {
							runStat.updateStatOnConnection("row1", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("copyOfout8", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row11", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row8", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("copyOfto_dwh2", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("out1", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("out_qcm", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("If1", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row13", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("to_normalize3", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("after_tDBInput_1", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("OnSubjobOk6", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("OnSubjobOk3", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("OnSubjobOk4", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row2", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row12", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row8", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row10", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("out3", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("after_tDBInput_6", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("row2", 3, 0);
						}

						if (execStat) {
							runStat.updateStatOnConnection("iterate1", 1, "exec" + NB_ITERATE_tJava_3);
							// Thread.sleep(1000);
						}

						/**
						 * [tJava_3 begin ] start
						 */

						ok_Hash.put("tJava_3", false);
						start_Hash.put("tJava_3", System.currentTimeMillis());

						currentComponent = "tJava_3";

						int tos_count_tJava_3 = 0;

						/**
						 * [tJava_3 begin ] stop
						 */

						/**
						 * [tJava_3 main ] start
						 */

						currentComponent = "tJava_3";

						tos_count_tJava_3++;

						/**
						 * [tJava_3 main ] stop
						 */

						/**
						 * [tJava_3 process_data_begin ] start
						 */

						currentComponent = "tJava_3";

						/**
						 * [tJava_3 process_data_begin ] stop
						 */

						/**
						 * [tJava_3 process_data_end ] start
						 */

						currentComponent = "tJava_3";

						/**
						 * [tJava_3 process_data_end ] stop
						 */

						/**
						 * [tJava_3 end ] start
						 */

						currentComponent = "tJava_3";

						ok_Hash.put("tJava_3", true);
						end_Hash.put("tJava_3", System.currentTimeMillis());

						if (((Long) globalMap.get("row4.nb_lignes_src")) != 0) {

							if (execStat) {
								runStat.updateStatOnConnection("If1", 0, "true");
							}
							tDBInput_1Process(globalMap);
						}

						else {
							if (execStat) {
								runStat.updateStatOnConnection("If1", 0, "false");
							}
						}

						/**
						 * [tJava_3 end ] stop
						 */
						if (execStat) {
							runStat.updateStatOnConnection("iterate1", 2, "exec" + NB_ITERATE_tJava_3);
						}

						/**
						 * [tFlowToIterate_1 process_data_end ] start
						 */

						currentComponent = "tFlowToIterate_1";

						/**
						 * [tFlowToIterate_1 process_data_end ] stop
						 */

						/**
						 * [tDBInput_3 process_data_end ] start
						 */

						currentComponent = "tDBInput_3";

						/**
						 * [tDBInput_3 process_data_end ] stop
						 */

						/**
						 * [tDBInput_3 end ] start
						 */

						currentComponent = "tDBInput_3";

					}
				} finally {
					if (rs_tDBInput_3 != null) {
						rs_tDBInput_3.close();
					}
					if (stmt_tDBInput_3 != null) {
						stmt_tDBInput_3.close();
					}
					if (conn_tDBInput_3 != null && !conn_tDBInput_3.isClosed()) {

						conn_tDBInput_3.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_3_NB_LINE", nb_line_tDBInput_3);

				ok_Hash.put("tDBInput_3", true);
				end_Hash.put("tDBInput_3", System.currentTimeMillis());

				/**
				 * [tDBInput_3 end ] stop
				 */

				/**
				 * [tFlowToIterate_1 end ] start
				 */

				currentComponent = "tFlowToIterate_1";

				globalMap.put("tFlowToIterate_1_NB_LINE", nb_line_tFlowToIterate_1);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row4");
				}

				ok_Hash.put("tFlowToIterate_1", true);
				end_Hash.put("tFlowToIterate_1", System.currentTimeMillis());

				/**
				 * [tFlowToIterate_1 end ] stop
				 */

			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tDBInput_3:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk2", 0, "ok");
			}

			tJava_2Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_3 finally ] start
				 */

				currentComponent = "tDBInput_3";

				/**
				 * [tDBInput_3 finally ] stop
				 */

				/**
				 * [tFlowToIterate_1 finally ] start
				 */

				currentComponent = "tFlowToIterate_1";

				/**
				 * [tFlowToIterate_1 finally ] stop
				 */

				/**
				 * [tJava_3 finally ] start
				 */

				currentComponent = "tJava_3";

				/**
				 * [tJava_3 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_3_SUBPROCESS_STATE", 1);
	}

	public static class out_qcmStruct implements routines.system.IPersistableRow<out_qcmStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note;

		public BigDecimal getMax_note() {
			return this.max_note;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note = (BigDecimal) dis.readObject();

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note = (BigDecimal) dis.readObject();

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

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

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note=" + String.valueOf(max_note));
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out_qcmStruct other) {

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

	public static class out1Struct implements routines.system.IPersistableRow<out1Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out1Struct other) {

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
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public java.util.Date dateSoumission;

		public java.util.Date getDateSoumission() {
			return this.dateSoumission;
		}

		public String mail;

		public String getMail() {
			return this.mail;
		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public String societe;

		public String getSociete() {
			return this.societe;
		}

		public Integer accepte_contacte;

		public Integer getAccepte_contacte() {
			return this.accepte_contacte;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",dateSoumission=" + String.valueOf(dateSoumission));
			sb.append(",mail=" + mail);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",telephone=" + telephone);
			sb.append(",societe=" + societe);
			sb.append(",accepte_contacte=" + String.valueOf(accepte_contacte));
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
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

	public static class after_tDBInput_1Struct implements routines.system.IPersistableRow<after_tDBInput_1Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public java.util.Date dateSoumission;

		public java.util.Date getDateSoumission() {
			return this.dateSoumission;
		}

		public String mail;

		public String getMail() {
			return this.mail;
		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public String societe;

		public String getSociete() {
			return this.societe;
		}

		public Integer accepte_contacte;

		public Integer getAccepte_contacte() {
			return this.accepte_contacte;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",dateSoumission=" + String.valueOf(dateSoumission));
			sb.append(",mail=" + mail);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",telephone=" + telephone);
			sb.append(",societe=" + societe);
			sb.append(",accepte_contacte=" + String.valueOf(accepte_contacte));
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(after_tDBInput_1Struct other) {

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

	public void tDBInput_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_1_SUBPROCESS_STATE", 0);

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

				tDBInput_4Process(globalMap);

				row1Struct row1 = new row1Struct();
				out1Struct out1 = new out1Struct();
				out_qcmStruct out_qcm = new out_qcmStruct();

				/**
				 * [tDBOutput_1 begin ] start
				 */

				ok_Hash.put("tDBOutput_1", false);
				start_Hash.put("tDBOutput_1", System.currentTimeMillis());

				currentComponent = "tDBOutput_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_qcm");
				}

				int tos_count_tDBOutput_1 = 0;

				int nb_line_tDBOutput_1 = 0;
				int nb_line_update_tDBOutput_1 = 0;
				int nb_line_inserted_tDBOutput_1 = 0;
				int nb_line_deleted_tDBOutput_1 = 0;
				int nb_line_rejected_tDBOutput_1 = 0;

				int deletedCount_tDBOutput_1 = 0;
				int updatedCount_tDBOutput_1 = 0;
				int insertedCount_tDBOutput_1 = 0;
				int rowsToCommitCount_tDBOutput_1 = 0;
				int rejectedCount_tDBOutput_1 = 0;

				String tableName_tDBOutput_1 = "f_formations";
				boolean whetherReject_tDBOutput_1 = false;

				java.util.Calendar calendar_tDBOutput_1 = java.util.Calendar.getInstance();
				calendar_tDBOutput_1.set(1, 0, 1, 0, 0, 0);
				long year1_tDBOutput_1 = calendar_tDBOutput_1.getTime().getTime();
				calendar_tDBOutput_1.set(10000, 0, 1, 0, 0, 0);
				long year10000_tDBOutput_1 = calendar_tDBOutput_1.getTime().getTime();
				long date_tDBOutput_1;

				java.sql.Connection conn_tDBOutput_1 = null;

				String properties_tDBOutput_1 = context.MYSQL_DWH_AdditionalParams;
				if (properties_tDBOutput_1 == null || properties_tDBOutput_1.trim().length() == 0) {
					properties_tDBOutput_1 = "rewriteBatchedStatements=true&allowLoadLocalInfile=true";
				} else {
					if (!properties_tDBOutput_1.contains("rewriteBatchedStatements=")) {
						properties_tDBOutput_1 += "&rewriteBatchedStatements=true";
					}

					if (!properties_tDBOutput_1.contains("allowLoadLocalInfile=")) {
						properties_tDBOutput_1 += "&allowLoadLocalInfile=true";
					}
				}

				String url_tDBOutput_1 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_develop + "?"
						+ properties_tDBOutput_1;

				String driverClass_tDBOutput_1 = "com.mysql.cj.jdbc.Driver";

				String dbUser_tDBOutput_1 = root;

				final String decryptedPassword_tDBOutput_1 = root;

				String dbPwd_tDBOutput_1 = decryptedPassword_tDBOutput_1;
				java.lang.Class.forName(driverClass_tDBOutput_1);

				conn_tDBOutput_1 = java.sql.DriverManager.getConnection(url_tDBOutput_1, dbUser_tDBOutput_1,
						dbPwd_tDBOutput_1);

				resourceMap.put("conn_tDBOutput_1", conn_tDBOutput_1);
				conn_tDBOutput_1.setAutoCommit(false);
				int commitEvery_tDBOutput_1 = 10000;
				int commitCounter_tDBOutput_1 = 0;

				int count_tDBOutput_1 = 0;

				java.sql.DatabaseMetaData dbMetaData_tDBOutput_1 = conn_tDBOutput_1.getMetaData();
				java.sql.ResultSet rsTable_tDBOutput_1 = dbMetaData_tDBOutput_1.getTables(ods_develop, null, null,
						new String[] { "TABLE" });
				boolean whetherExist_tDBOutput_1 = false;
				while (rsTable_tDBOutput_1.next()) {
					String table_tDBOutput_1 = rsTable_tDBOutput_1.getString("TABLE_NAME");
					if (table_tDBOutput_1.equalsIgnoreCase("f_formations")) {
						whetherExist_tDBOutput_1 = true;
						break;
					}
				}
				if (whetherExist_tDBOutput_1) {
					try (java.sql.Statement stmtDrop_tDBOutput_1 = conn_tDBOutput_1.createStatement()) {
						stmtDrop_tDBOutput_1.execute("DROP TABLE `" + tableName_tDBOutput_1 + "`");
					}
				}
				try (java.sql.Statement stmtCreate_tDBOutput_1 = conn_tDBOutput_1.createStatement()) {
					stmtCreate_tDBOutput_1.execute("CREATE TABLE `" + tableName_tDBOutput_1
							+ "`(`reference_formation` VARCHAR(255)  ,`ID_stagiaire` INT(100)  ,`mail_stagiaire` VARCHAR(255)  ,`mail_relance` INT(1)  ,`second_mail_relance` INT(1)  ,`est_repondu1` INT(10)  ,`est_repondu2` INT(10)  ,`est_repondu3` INT(10)  ,`est_repondu4` INT(10)  ,`est_repondu5` INT(10)  ,`est_repondu6` INT(10)  ,`est_repondu7` INT(10)  ,`est_repondu8` INT(10)  ,`est_repondu9` INT(10)  ,`est_repondu10` INT(10)  ,`est_repondu11` INT(10)  ,`est_repondu12` INT(10)  ,`est_repondu13` INT(10)  ,`est_repondu14` INT(10)  ,`est_repondu15` INT(10)  ,`est_repondu16` INT(10)  ,`est_repondu17` INT(10)  ,`est_repondu18` INT(10)  ,`est_repondu19` INT(10)  ,`est_repondu20` INT(10)  ,`est_repondu21` INT(10)  ,`est_repondu22` INT(10)  ,`est_repondu23` INT(10)  ,`est_repondu24` INT(10)  ,`est_repondu25` INT(10)  ,`est_repondu26` INT(10)  ,`est_repondu27` INT(10)  ,`est_repondu28` INT(10)  ,`est_repondu29` INT(10)  ,`est_repondu30` INT(10)  ,`reponse1` INT(10)  ,`reponse2` INT(10)  ,`reponse3` INT(10)  ,`reponse4` INT(10)  ,`reponse5` INT(10)  ,`reponse6` INT(10)  ,`reponse7` INT(10)  ,`reponse8` INT(10)  ,`reponse9` INT(10)  ,`reponse10` INT(10)  ,`reponse11` INT(10)  ,`reponse12` INT(10)  ,`reponse13` INT(10)  ,`reponse14` INT(10)  ,`reponse15` INT(10)  ,`reponse16` INT(10)  ,`reponse17` INT(10)  ,`reponse18` INT(10)  ,`reponse19` INT(10)  ,`reponse20` INT(10)  ,`reponse21` INT(10)  ,`reponse22` INT(10)  ,`reponse23` INT(10)  ,`reponse24` INT(10)  ,`reponse25` INT(10)  ,`reponse26` INT(10)  ,`reponse27` INT(10)  ,`reponse28` INT(10)  ,`reponse29` INT(10)  ,`reponse30` INT(10)  ,`remarque1` VARCHAR(255)  ,`remarque2` VARCHAR(255)  ,`remarque3` VARCHAR(255)  ,`remarque4` VARCHAR(255)  ,`remarque5` VARCHAR(255)  ,`remarque6` VARCHAR(255)  ,`remarque7` VARCHAR(255)  ,`note` DECIMAL(32,2)  ,`max_note` DECIMAL ,`filename` VARCHAR(100)  ,`date_trt` DATETIME )");
				}

				String insert_tDBOutput_1 = "INSERT INTO `" + "f_formations"
						+ "` (`reference_formation`,`ID_stagiaire`,`mail_stagiaire`,`mail_relance`,`second_mail_relance`,`est_repondu1`,`est_repondu2`,`est_repondu3`,`est_repondu4`,`est_repondu5`,`est_repondu6`,`est_repondu7`,`est_repondu8`,`est_repondu9`,`est_repondu10`,`est_repondu11`,`est_repondu12`,`est_repondu13`,`est_repondu14`,`est_repondu15`,`est_repondu16`,`est_repondu17`,`est_repondu18`,`est_repondu19`,`est_repondu20`,`est_repondu21`,`est_repondu22`,`est_repondu23`,`est_repondu24`,`est_repondu25`,`est_repondu26`,`est_repondu27`,`est_repondu28`,`est_repondu29`,`est_repondu30`,`reponse1`,`reponse2`,`reponse3`,`reponse4`,`reponse5`,`reponse6`,`reponse7`,`reponse8`,`reponse9`,`reponse10`,`reponse11`,`reponse12`,`reponse13`,`reponse14`,`reponse15`,`reponse16`,`reponse17`,`reponse18`,`reponse19`,`reponse20`,`reponse21`,`reponse22`,`reponse23`,`reponse24`,`reponse25`,`reponse26`,`reponse27`,`reponse28`,`reponse29`,`reponse30`,`remarque1`,`remarque2`,`remarque3`,`remarque4`,`remarque5`,`remarque6`,`remarque7`,`note`,`max_note`,`filename`,`date_trt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
				int batchSize_tDBOutput_1 = 100;
				int batchSizeCounter_tDBOutput_1 = 0;

				java.sql.PreparedStatement pstmt_tDBOutput_1 = conn_tDBOutput_1.prepareStatement(insert_tDBOutput_1);
				resourceMap.put("pstmt_tDBOutput_1", pstmt_tDBOutput_1);

				/**
				 * [tDBOutput_1 begin ] stop
				 */

				/**
				 * [tMap_4 begin ] start
				 */

				ok_Hash.put("tMap_4", false);
				start_Hash.put("tMap_4", System.currentTimeMillis());

				currentComponent = "tMap_4";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out1");
				}

				int tos_count_tMap_4 = 0;

// ###############################
// # Lookup's keys initialization

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row8Struct> tHash_Lookup_row8 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row8Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row8Struct>) globalMap
						.get("tHash_Lookup_row8"));

				row8Struct row8HashKey = new row8Struct();
				row8Struct row8Default = new row8Struct();
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_4__Struct {
					BigDecimal vNote;
					BigDecimal vMaxNote;
					BigDecimal vNbLignes;
				}
				Var__tMap_4__Struct Var__tMap_4 = new Var__tMap_4__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_qcmStruct out_qcm_tmp = new out_qcmStruct();
// ###############################

				/**
				 * [tMap_4 begin ] stop
				 */

				/**
				 * [tMap_1 begin ] start
				 */

				ok_Hash.put("tMap_1", false);
				start_Hash.put("tMap_1", System.currentTimeMillis());

				currentComponent = "tMap_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row1");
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
				out1Struct out1_tmp = new out1Struct();
// ###############################

				/**
				 * [tMap_1 begin ] stop
				 */

				/**
				 * [tDBInput_1 begin ] start
				 */

				ok_Hash.put("tDBInput_1", false);
				start_Hash.put("tDBInput_1", System.currentTimeMillis());

				currentComponent = "tDBInput_1";

				int tos_count_tDBInput_1 = 0;

				java.util.Calendar calendar_tDBInput_1 = java.util.Calendar.getInstance();
				calendar_tDBInput_1.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_1 = calendar_tDBInput_1.getTime();
				int nb_line_tDBInput_1 = 0;
				java.sql.Connection conn_tDBInput_1 = null;
				String driverClass_tDBInput_1 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_1 = java.lang.Class.forName(driverClass_tDBInput_1);
				String dbUser_tDBInput_1 = root;

				final String decryptedPassword_tDBInput_1 = root;

				String dbPwd_tDBInput_1 = decryptedPassword_tDBInput_1;

				String properties_tDBInput_1 = context.MYSQL_ODS_AdditionalParams;
				if (properties_tDBInput_1 == null || properties_tDBInput_1.trim().length() == 0) {
					properties_tDBInput_1 = "";
				}
				String url_tDBInput_1 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_developpement + "?"
						+ properties_tDBInput_1;

				conn_tDBInput_1 = java.sql.DriverManager.getConnection(url_tDBInput_1, dbUser_tDBInput_1,
						dbPwd_tDBInput_1);

				java.sql.Statement stmt_tDBInput_1 = conn_tDBInput_1.createStatement();

				String dbquery_tDBInput_1 = "SELECT * FROM formation_notes_stagiaires";

				globalMap.put("tDBInput_1_QUERY", dbquery_tDBInput_1);
				java.sql.ResultSet rs_tDBInput_1 = null;

				try {
					rs_tDBInput_1 = stmt_tDBInput_1.executeQuery(dbquery_tDBInput_1);
					java.sql.ResultSetMetaData rsmd_tDBInput_1 = rs_tDBInput_1.getMetaData();
					int colQtyInRs_tDBInput_1 = rsmd_tDBInput_1.getColumnCount();

					String tmpContent_tDBInput_1 = null;

					while (rs_tDBInput_1.next()) {
						nb_line_tDBInput_1++;

						if (colQtyInRs_tDBInput_1 < 1) {
							row1.reference_formation = null;
						} else {

							row1.reference_formation = routines.system.JDBCUtil.getString(rs_tDBInput_1, 1, false);
						}
						if (colQtyInRs_tDBInput_1 < 2) {
							row1.ID_stagiaire = null;
						} else {

							row1.ID_stagiaire = rs_tDBInput_1.getInt(2);
							if (rs_tDBInput_1.wasNull()) {
								row1.ID_stagiaire = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 3) {
							row1.mail_stagiaire = null;
						} else {

							row1.mail_stagiaire = routines.system.JDBCUtil.getString(rs_tDBInput_1, 3, false);
						}
						if (colQtyInRs_tDBInput_1 < 4) {
							row1.mail_relance = null;
						} else {

							row1.mail_relance = rs_tDBInput_1.getInt(4);
							if (rs_tDBInput_1.wasNull()) {
								row1.mail_relance = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 5) {
							row1.second_mail_relance = null;
						} else {

							row1.second_mail_relance = rs_tDBInput_1.getInt(5);
							if (rs_tDBInput_1.wasNull()) {
								row1.second_mail_relance = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 6) {
							row1.est_repondu1 = null;
						} else {

							row1.est_repondu1 = rs_tDBInput_1.getInt(6);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu1 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 7) {
							row1.est_repondu2 = null;
						} else {

							row1.est_repondu2 = rs_tDBInput_1.getInt(7);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu2 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 8) {
							row1.est_repondu3 = null;
						} else {

							row1.est_repondu3 = rs_tDBInput_1.getInt(8);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu3 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 9) {
							row1.est_repondu4 = null;
						} else {

							row1.est_repondu4 = rs_tDBInput_1.getInt(9);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu4 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 10) {
							row1.est_repondu5 = null;
						} else {

							row1.est_repondu5 = rs_tDBInput_1.getInt(10);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu5 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 11) {
							row1.est_repondu6 = null;
						} else {

							row1.est_repondu6 = rs_tDBInput_1.getInt(11);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu6 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 12) {
							row1.est_repondu7 = null;
						} else {

							row1.est_repondu7 = rs_tDBInput_1.getInt(12);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu7 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 13) {
							row1.est_repondu8 = null;
						} else {

							row1.est_repondu8 = rs_tDBInput_1.getInt(13);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu8 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 14) {
							row1.est_repondu9 = null;
						} else {

							row1.est_repondu9 = rs_tDBInput_1.getInt(14);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu9 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 15) {
							row1.est_repondu10 = null;
						} else {

							row1.est_repondu10 = rs_tDBInput_1.getInt(15);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu10 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 16) {
							row1.est_repondu11 = null;
						} else {

							row1.est_repondu11 = rs_tDBInput_1.getInt(16);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu11 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 17) {
							row1.est_repondu12 = null;
						} else {

							row1.est_repondu12 = rs_tDBInput_1.getInt(17);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu12 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 18) {
							row1.est_repondu13 = null;
						} else {

							row1.est_repondu13 = rs_tDBInput_1.getInt(18);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu13 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 19) {
							row1.est_repondu14 = null;
						} else {

							row1.est_repondu14 = rs_tDBInput_1.getInt(19);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu14 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 20) {
							row1.est_repondu15 = null;
						} else {

							row1.est_repondu15 = rs_tDBInput_1.getInt(20);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu15 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 21) {
							row1.est_repondu16 = null;
						} else {

							row1.est_repondu16 = rs_tDBInput_1.getInt(21);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu16 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 22) {
							row1.est_repondu17 = null;
						} else {

							row1.est_repondu17 = rs_tDBInput_1.getInt(22);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu17 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 23) {
							row1.est_repondu18 = null;
						} else {

							row1.est_repondu18 = rs_tDBInput_1.getInt(23);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu18 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 24) {
							row1.est_repondu19 = null;
						} else {

							row1.est_repondu19 = rs_tDBInput_1.getInt(24);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu19 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 25) {
							row1.est_repondu20 = null;
						} else {

							row1.est_repondu20 = rs_tDBInput_1.getInt(25);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu20 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 26) {
							row1.est_repondu21 = null;
						} else {

							row1.est_repondu21 = rs_tDBInput_1.getInt(26);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu21 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 27) {
							row1.est_repondu22 = null;
						} else {

							row1.est_repondu22 = rs_tDBInput_1.getInt(27);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu22 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 28) {
							row1.est_repondu23 = null;
						} else {

							row1.est_repondu23 = rs_tDBInput_1.getInt(28);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu23 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 29) {
							row1.est_repondu24 = null;
						} else {

							row1.est_repondu24 = rs_tDBInput_1.getInt(29);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu24 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 30) {
							row1.est_repondu25 = null;
						} else {

							row1.est_repondu25 = rs_tDBInput_1.getInt(30);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu25 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 31) {
							row1.est_repondu26 = null;
						} else {

							row1.est_repondu26 = rs_tDBInput_1.getInt(31);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu26 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 32) {
							row1.est_repondu27 = null;
						} else {

							row1.est_repondu27 = rs_tDBInput_1.getInt(32);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu27 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 33) {
							row1.est_repondu28 = null;
						} else {

							row1.est_repondu28 = rs_tDBInput_1.getInt(33);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu28 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 34) {
							row1.est_repondu29 = null;
						} else {

							row1.est_repondu29 = rs_tDBInput_1.getInt(34);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu29 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 35) {
							row1.est_repondu30 = null;
						} else {

							row1.est_repondu30 = rs_tDBInput_1.getInt(35);
							if (rs_tDBInput_1.wasNull()) {
								row1.est_repondu30 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 36) {
							row1.reponse1 = null;
						} else {

							row1.reponse1 = rs_tDBInput_1.getInt(36);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse1 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 37) {
							row1.reponse2 = null;
						} else {

							row1.reponse2 = rs_tDBInput_1.getInt(37);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse2 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 38) {
							row1.reponse3 = null;
						} else {

							row1.reponse3 = rs_tDBInput_1.getInt(38);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse3 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 39) {
							row1.reponse4 = null;
						} else {

							row1.reponse4 = rs_tDBInput_1.getInt(39);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse4 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 40) {
							row1.reponse5 = null;
						} else {

							row1.reponse5 = rs_tDBInput_1.getInt(40);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse5 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 41) {
							row1.reponse6 = null;
						} else {

							row1.reponse6 = rs_tDBInput_1.getInt(41);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse6 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 42) {
							row1.reponse7 = null;
						} else {

							row1.reponse7 = rs_tDBInput_1.getInt(42);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse7 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 43) {
							row1.reponse8 = null;
						} else {

							row1.reponse8 = rs_tDBInput_1.getInt(43);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse8 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 44) {
							row1.reponse9 = null;
						} else {

							row1.reponse9 = rs_tDBInput_1.getInt(44);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse9 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 45) {
							row1.reponse10 = null;
						} else {

							row1.reponse10 = rs_tDBInput_1.getInt(45);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse10 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 46) {
							row1.reponse11 = null;
						} else {

							row1.reponse11 = rs_tDBInput_1.getInt(46);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse11 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 47) {
							row1.reponse12 = null;
						} else {

							row1.reponse12 = rs_tDBInput_1.getInt(47);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse12 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 48) {
							row1.reponse13 = null;
						} else {

							row1.reponse13 = rs_tDBInput_1.getInt(48);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse13 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 49) {
							row1.reponse14 = null;
						} else {

							row1.reponse14 = rs_tDBInput_1.getInt(49);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse14 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 50) {
							row1.reponse15 = null;
						} else {

							row1.reponse15 = rs_tDBInput_1.getInt(50);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse15 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 51) {
							row1.reponse16 = null;
						} else {

							row1.reponse16 = rs_tDBInput_1.getInt(51);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse16 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 52) {
							row1.reponse17 = null;
						} else {

							row1.reponse17 = rs_tDBInput_1.getInt(52);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse17 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 53) {
							row1.reponse18 = null;
						} else {

							row1.reponse18 = rs_tDBInput_1.getInt(53);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse18 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 54) {
							row1.reponse19 = null;
						} else {

							row1.reponse19 = rs_tDBInput_1.getInt(54);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse19 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 55) {
							row1.reponse20 = null;
						} else {

							row1.reponse20 = rs_tDBInput_1.getInt(55);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse20 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 56) {
							row1.reponse21 = null;
						} else {

							row1.reponse21 = rs_tDBInput_1.getInt(56);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse21 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 57) {
							row1.reponse22 = null;
						} else {

							row1.reponse22 = rs_tDBInput_1.getInt(57);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse22 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 58) {
							row1.reponse23 = null;
						} else {

							row1.reponse23 = rs_tDBInput_1.getInt(58);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse23 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 59) {
							row1.reponse24 = null;
						} else {

							row1.reponse24 = rs_tDBInput_1.getInt(59);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse24 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 60) {
							row1.reponse25 = null;
						} else {

							row1.reponse25 = rs_tDBInput_1.getInt(60);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse25 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 61) {
							row1.reponse26 = null;
						} else {

							row1.reponse26 = rs_tDBInput_1.getInt(61);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse26 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 62) {
							row1.reponse27 = null;
						} else {

							row1.reponse27 = rs_tDBInput_1.getInt(62);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse27 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 63) {
							row1.reponse28 = null;
						} else {

							row1.reponse28 = rs_tDBInput_1.getInt(63);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse28 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 64) {
							row1.reponse29 = null;
						} else {

							row1.reponse29 = rs_tDBInput_1.getInt(64);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse29 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 65) {
							row1.reponse30 = null;
						} else {

							row1.reponse30 = rs_tDBInput_1.getInt(65);
							if (rs_tDBInput_1.wasNull()) {
								row1.reponse30 = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 66) {
							row1.remarque1 = null;
						} else {

							row1.remarque1 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 66, false);
						}
						if (colQtyInRs_tDBInput_1 < 67) {
							row1.remarque2 = null;
						} else {

							row1.remarque2 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 67, false);
						}
						if (colQtyInRs_tDBInput_1 < 68) {
							row1.remarque3 = null;
						} else {

							row1.remarque3 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 68, false);
						}
						if (colQtyInRs_tDBInput_1 < 69) {
							row1.remarque4 = null;
						} else {

							row1.remarque4 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 69, false);
						}
						if (colQtyInRs_tDBInput_1 < 70) {
							row1.remarque5 = null;
						} else {

							row1.remarque5 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 70, false);
						}
						if (colQtyInRs_tDBInput_1 < 71) {
							row1.remarque6 = null;
						} else {

							row1.remarque6 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 71, false);
						}
						if (colQtyInRs_tDBInput_1 < 72) {
							row1.remarque7 = null;
						} else {

							row1.remarque7 = routines.system.JDBCUtil.getString(rs_tDBInput_1, 72, false);
						}
						if (colQtyInRs_tDBInput_1 < 73) {
							row1.dateSoumission = null;
						} else {

							if (rs_tDBInput_1.getString(73) != null) {
								String dateString_tDBInput_1 = rs_tDBInput_1.getString(73);
								if (!("0000-00-00").equals(dateString_tDBInput_1)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_1)) {
									row1.dateSoumission = rs_tDBInput_1.getTimestamp(73);
								} else {
									row1.dateSoumission = (java.util.Date) year0_tDBInput_1.clone();
								}
							} else {
								row1.dateSoumission = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 74) {
							row1.mail = null;
						} else {

							row1.mail = routines.system.JDBCUtil.getString(rs_tDBInput_1, 74, false);
						}
						if (colQtyInRs_tDBInput_1 < 75) {
							row1.nom = null;
						} else {

							row1.nom = routines.system.JDBCUtil.getString(rs_tDBInput_1, 75, false);
						}
						if (colQtyInRs_tDBInput_1 < 76) {
							row1.prenom = null;
						} else {

							row1.prenom = routines.system.JDBCUtil.getString(rs_tDBInput_1, 76, false);
						}
						if (colQtyInRs_tDBInput_1 < 77) {
							row1.telephone = null;
						} else {

							row1.telephone = routines.system.JDBCUtil.getString(rs_tDBInput_1, 77, false);
						}
						if (colQtyInRs_tDBInput_1 < 78) {
							row1.societe = null;
						} else {

							row1.societe = routines.system.JDBCUtil.getString(rs_tDBInput_1, 78, false);
						}
						if (colQtyInRs_tDBInput_1 < 79) {
							row1.accepte_contacte = null;
						} else {

							row1.accepte_contacte = rs_tDBInput_1.getInt(79);
							if (rs_tDBInput_1.wasNull()) {
								row1.accepte_contacte = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 80) {
							row1.filename = null;
						} else {

							row1.filename = routines.system.JDBCUtil.getString(rs_tDBInput_1, 80, false);
						}
						if (colQtyInRs_tDBInput_1 < 81) {
							row1.date_trt = null;
						} else {

							if (rs_tDBInput_1.getString(81) != null) {
								String dateString_tDBInput_1 = rs_tDBInput_1.getString(81);
								if (!("0000-00-00").equals(dateString_tDBInput_1)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_1)) {
									row1.date_trt = rs_tDBInput_1.getTimestamp(81);
								} else {
									row1.date_trt = (java.util.Date) year0_tDBInput_1.clone();
								}
							} else {
								row1.date_trt = null;
							}
						}

						/**
						 * [tDBInput_1 begin ] stop
						 */

						/**
						 * [tDBInput_1 main ] start
						 */

						currentComponent = "tDBInput_1";

						tos_count_tDBInput_1++;

						/**
						 * [tDBInput_1 main ] stop
						 */

						/**
						 * [tDBInput_1 process_data_begin ] start
						 */

						currentComponent = "tDBInput_1";

						/**
						 * [tDBInput_1 process_data_begin ] stop
						 */

						/**
						 * [tMap_1 main ] start
						 */

						currentComponent = "tMap_1";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row1"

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

							out1 = null;

// # Output table : 'out1'
							out1_tmp.reference_formation = row1.reference_formation;
							out1_tmp.ID_stagiaire = row1.ID_stagiaire;
							out1_tmp.mail_stagiaire = row1.mail_stagiaire;
							out1_tmp.mail_relance = row1.mail_relance;
							out1_tmp.second_mail_relance = row1.second_mail_relance;
							out1_tmp.est_repondu1 = row1.est_repondu1;
							out1_tmp.est_repondu2 = row1.est_repondu2;
							out1_tmp.est_repondu3 = row1.est_repondu3;
							out1_tmp.est_repondu4 = row1.est_repondu4;
							out1_tmp.est_repondu5 = row1.est_repondu5;
							out1_tmp.est_repondu6 = row1.est_repondu6;
							out1_tmp.est_repondu7 = row1.est_repondu7;
							out1_tmp.est_repondu8 = row1.est_repondu8;
							out1_tmp.est_repondu9 = row1.est_repondu9;
							out1_tmp.est_repondu10 = row1.est_repondu10;
							out1_tmp.est_repondu11 = row1.est_repondu11;
							out1_tmp.est_repondu12 = row1.est_repondu12;
							out1_tmp.est_repondu13 = row1.est_repondu13;
							out1_tmp.est_repondu14 = row1.est_repondu14;
							out1_tmp.est_repondu15 = row1.est_repondu15;
							out1_tmp.est_repondu16 = row1.est_repondu16;
							out1_tmp.est_repondu17 = row1.est_repondu17;
							out1_tmp.est_repondu18 = row1.est_repondu18;
							out1_tmp.est_repondu19 = row1.est_repondu19;
							out1_tmp.est_repondu20 = row1.est_repondu20;
							out1_tmp.est_repondu21 = row1.est_repondu21;
							out1_tmp.est_repondu22 = row1.est_repondu22;
							out1_tmp.est_repondu23 = row1.est_repondu23;
							out1_tmp.est_repondu24 = row1.est_repondu24;
							out1_tmp.est_repondu25 = row1.est_repondu25;
							out1_tmp.est_repondu26 = row1.est_repondu26;
							out1_tmp.est_repondu27 = row1.est_repondu27;
							out1_tmp.est_repondu28 = row1.est_repondu28;
							out1_tmp.est_repondu29 = row1.est_repondu29;
							out1_tmp.est_repondu30 = row1.est_repondu30;
							out1_tmp.reponse1 = row1.reponse1;
							out1_tmp.reponse2 = row1.reponse2;
							out1_tmp.reponse3 = row1.reponse3;
							out1_tmp.reponse4 = row1.reponse4;
							out1_tmp.reponse5 = row1.reponse5;
							out1_tmp.reponse6 = row1.reponse6;
							out1_tmp.reponse7 = row1.reponse7;
							out1_tmp.reponse8 = row1.reponse8;
							out1_tmp.reponse9 = row1.reponse9;
							out1_tmp.reponse10 = row1.reponse10;
							out1_tmp.reponse11 = row1.reponse11;
							out1_tmp.reponse12 = row1.reponse12;
							out1_tmp.reponse13 = row1.reponse13;
							out1_tmp.reponse14 = row1.reponse14;
							out1_tmp.reponse15 = row1.reponse15;
							out1_tmp.reponse16 = row1.reponse16;
							out1_tmp.reponse17 = row1.reponse17;
							out1_tmp.reponse18 = row1.reponse18;
							out1_tmp.reponse19 = row1.reponse19;
							out1_tmp.reponse20 = row1.reponse20;
							out1_tmp.reponse21 = row1.reponse21;
							out1_tmp.reponse22 = row1.reponse22;
							out1_tmp.reponse23 = row1.reponse23;
							out1_tmp.reponse24 = row1.reponse24;
							out1_tmp.reponse25 = row1.reponse25;
							out1_tmp.reponse26 = row1.reponse26;
							out1_tmp.reponse27 = row1.reponse27;
							out1_tmp.reponse28 = row1.reponse28;
							out1_tmp.reponse29 = row1.reponse29;
							out1_tmp.reponse30 = row1.reponse30;
							out1_tmp.remarque1 = row1.remarque1;
							out1_tmp.remarque2 = row1.remarque2;
							out1_tmp.remarque3 = row1.remarque3;
							out1_tmp.remarque4 = row1.remarque4;
							out1_tmp.remarque5 = row1.remarque5;
							out1_tmp.remarque6 = row1.remarque6;
							out1_tmp.remarque7 = row1.remarque7;
							out1_tmp.filename = StringHandling.RIGHT(row1.filename, 5);
							out1_tmp.date_trt = Utils.getDateTraitement();
							out1 = out1_tmp;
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
// Start of branch "out1"
						if (out1 != null) {

							/**
							 * [tMap_4 main ] start
							 */

							currentComponent = "tMap_4";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "out1"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_4 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_4 = false;
							boolean mainRowRejected_tMap_4 = false;

							///////////////////////////////////////////////
							// Starting Lookup Table "row8"
							///////////////////////////////////////////////

							boolean forceLooprow8 = false;

							row8Struct row8ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_4) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_4 = false;

								row8HashKey.reference_session = out1.reference_formation;

								row8HashKey.mail = out1.mail_stagiaire;

								row8HashKey.hashCodeDirty = true;

								tHash_Lookup_row8.lookup(row8HashKey);

							} // G_TM_M_020

							if (tHash_Lookup_row8 != null && tHash_Lookup_row8.getCount(row8HashKey) > 1) { // G 071

								// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup 'row8'
								// and it contains more one result from keys : row8.reference_session = '" +
								// row8HashKey.reference_session + "', row8.mail = '" + row8HashKey.mail + "'");
							} // G 071

							row8Struct row8 = null;

							row8Struct fromLookup_row8 = null;
							row8 = row8Default;

							if (tHash_Lookup_row8 != null && tHash_Lookup_row8.hasNext()) { // G 099

								fromLookup_row8 = tHash_Lookup_row8.next();

							} // G 099

							if (fromLookup_row8 != null) {
								row8 = fromLookup_row8;
							}

							// ###############################
							{ // start of Var scope

								// ###############################
								// # Vars tables

								Var__tMap_4__Struct Var = Var__tMap_4;
								Var.vNote = row8.note;
								Var.vMaxNote = row8.max_note_value;
								Var.vNbLignes = row8.nb_lignes;// ###############################
								// ###############################
								// # Output tables

								out_qcm = null;

// # Output table : 'out_qcm'
								out_qcm_tmp.reference_formation = out1.reference_formation;
								out_qcm_tmp.ID_stagiaire = out1.ID_stagiaire;
								out_qcm_tmp.mail_stagiaire = "XXXX@YYYY.com";
								out_qcm_tmp.mail_relance = out1.mail_relance;
								out_qcm_tmp.second_mail_relance = out1.second_mail_relance;
								out_qcm_tmp.est_repondu1 = out1.est_repondu1;
								out_qcm_tmp.est_repondu2 = out1.est_repondu2;
								out_qcm_tmp.est_repondu3 = out1.est_repondu3;
								out_qcm_tmp.est_repondu4 = out1.est_repondu4;
								out_qcm_tmp.est_repondu5 = out1.est_repondu5;
								out_qcm_tmp.est_repondu6 = out1.est_repondu6;
								out_qcm_tmp.est_repondu7 = out1.est_repondu7;
								out_qcm_tmp.est_repondu8 = out1.est_repondu8;
								out_qcm_tmp.est_repondu9 = out1.est_repondu9;
								out_qcm_tmp.est_repondu10 = out1.est_repondu10;
								out_qcm_tmp.est_repondu11 = out1.est_repondu11;
								out_qcm_tmp.est_repondu12 = out1.est_repondu12;
								out_qcm_tmp.est_repondu13 = out1.est_repondu13;
								out_qcm_tmp.est_repondu14 = out1.est_repondu14;
								out_qcm_tmp.est_repondu15 = out1.est_repondu15;
								out_qcm_tmp.est_repondu16 = out1.est_repondu16;
								out_qcm_tmp.est_repondu17 = out1.est_repondu17;
								out_qcm_tmp.est_repondu18 = out1.est_repondu18;
								out_qcm_tmp.est_repondu19 = out1.est_repondu19;
								out_qcm_tmp.est_repondu20 = out1.est_repondu20;
								out_qcm_tmp.est_repondu21 = out1.est_repondu21;
								out_qcm_tmp.est_repondu22 = out1.est_repondu22;
								out_qcm_tmp.est_repondu23 = out1.est_repondu23;
								out_qcm_tmp.est_repondu24 = out1.est_repondu24;
								out_qcm_tmp.est_repondu25 = out1.est_repondu25;
								out_qcm_tmp.est_repondu26 = out1.est_repondu26;
								out_qcm_tmp.est_repondu27 = out1.est_repondu27;
								out_qcm_tmp.est_repondu28 = out1.est_repondu28;
								out_qcm_tmp.est_repondu29 = out1.est_repondu29;
								out_qcm_tmp.est_repondu30 = out1.est_repondu30;
								out_qcm_tmp.reponse1 = out1.reponse1;
								out_qcm_tmp.reponse2 = out1.reponse2;
								out_qcm_tmp.reponse3 = out1.reponse3;
								out_qcm_tmp.reponse4 = out1.reponse4;
								out_qcm_tmp.reponse5 = out1.reponse5;
								out_qcm_tmp.reponse6 = out1.reponse6;
								out_qcm_tmp.reponse7 = out1.reponse7;
								out_qcm_tmp.reponse8 = out1.reponse8;
								out_qcm_tmp.reponse9 = out1.reponse9;
								out_qcm_tmp.reponse10 = out1.reponse10;
								out_qcm_tmp.reponse11 = out1.reponse11;
								out_qcm_tmp.reponse12 = out1.reponse12;
								out_qcm_tmp.reponse13 = out1.reponse13;
								out_qcm_tmp.reponse14 = out1.reponse14;
								out_qcm_tmp.reponse15 = out1.reponse15;
								out_qcm_tmp.reponse16 = out1.reponse16;
								out_qcm_tmp.reponse17 = out1.reponse17;
								out_qcm_tmp.reponse18 = out1.reponse18;
								out_qcm_tmp.reponse19 = out1.reponse19;
								out_qcm_tmp.reponse20 = out1.reponse20;
								out_qcm_tmp.reponse21 = out1.reponse21;
								out_qcm_tmp.reponse22 = out1.reponse22;
								out_qcm_tmp.reponse23 = out1.reponse23;
								out_qcm_tmp.reponse24 = out1.reponse24;
								out_qcm_tmp.reponse25 = out1.reponse25;
								out_qcm_tmp.reponse26 = out1.reponse26;
								out_qcm_tmp.reponse27 = out1.reponse27;
								out_qcm_tmp.reponse28 = out1.reponse28;
								out_qcm_tmp.reponse29 = out1.reponse29;
								out_qcm_tmp.reponse30 = out1.reponse30;
								out_qcm_tmp.remarque1 = out1.remarque1;
								out_qcm_tmp.remarque2 = out1.remarque2;
								out_qcm_tmp.remarque3 = out1.remarque3;
								out_qcm_tmp.remarque4 = out1.remarque4;
								out_qcm_tmp.remarque5 = out1.remarque5;
								out_qcm_tmp.remarque6 = out1.remarque6;
								out_qcm_tmp.remarque7 = out1.remarque7;
								out_qcm_tmp.note = Relational.ISNULL(row8.note) ? null
										: row8.note.divide(row8.nb_lignes, 2, java.math.RoundingMode.HALF_UP);
								out_qcm_tmp.max_note = Relational.ISNULL(row8.note) ? null
										: row8.max_note_value.divide(row8.nb_lignes);
								out_qcm_tmp.filename = out1.filename;
								out_qcm_tmp.date_trt = out1.date_trt;
								out_qcm = out_qcm_tmp;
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
// Start of branch "out_qcm"
							if (out_qcm != null) {

								/**
								 * [tDBOutput_1 main ] start
								 */

								currentComponent = "tDBOutput_1";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "out_qcm"

									);
								}

								whetherReject_tDBOutput_1 = false;
								if (out_qcm.reference_formation == null) {
									pstmt_tDBOutput_1.setNull(1, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(1, out_qcm.reference_formation);
								}

								if (out_qcm.ID_stagiaire == null) {
									pstmt_tDBOutput_1.setNull(2, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(2, out_qcm.ID_stagiaire);
								}

								if (out_qcm.mail_stagiaire == null) {
									pstmt_tDBOutput_1.setNull(3, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(3, out_qcm.mail_stagiaire);
								}

								if (out_qcm.mail_relance == null) {
									pstmt_tDBOutput_1.setNull(4, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(4, out_qcm.mail_relance);
								}

								if (out_qcm.second_mail_relance == null) {
									pstmt_tDBOutput_1.setNull(5, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(5, out_qcm.second_mail_relance);
								}

								if (out_qcm.est_repondu1 == null) {
									pstmt_tDBOutput_1.setNull(6, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(6, out_qcm.est_repondu1);
								}

								if (out_qcm.est_repondu2 == null) {
									pstmt_tDBOutput_1.setNull(7, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(7, out_qcm.est_repondu2);
								}

								if (out_qcm.est_repondu3 == null) {
									pstmt_tDBOutput_1.setNull(8, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(8, out_qcm.est_repondu3);
								}

								if (out_qcm.est_repondu4 == null) {
									pstmt_tDBOutput_1.setNull(9, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(9, out_qcm.est_repondu4);
								}

								if (out_qcm.est_repondu5 == null) {
									pstmt_tDBOutput_1.setNull(10, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(10, out_qcm.est_repondu5);
								}

								if (out_qcm.est_repondu6 == null) {
									pstmt_tDBOutput_1.setNull(11, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(11, out_qcm.est_repondu6);
								}

								if (out_qcm.est_repondu7 == null) {
									pstmt_tDBOutput_1.setNull(12, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(12, out_qcm.est_repondu7);
								}

								if (out_qcm.est_repondu8 == null) {
									pstmt_tDBOutput_1.setNull(13, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(13, out_qcm.est_repondu8);
								}

								if (out_qcm.est_repondu9 == null) {
									pstmt_tDBOutput_1.setNull(14, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(14, out_qcm.est_repondu9);
								}

								if (out_qcm.est_repondu10 == null) {
									pstmt_tDBOutput_1.setNull(15, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(15, out_qcm.est_repondu10);
								}

								if (out_qcm.est_repondu11 == null) {
									pstmt_tDBOutput_1.setNull(16, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(16, out_qcm.est_repondu11);
								}

								if (out_qcm.est_repondu12 == null) {
									pstmt_tDBOutput_1.setNull(17, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(17, out_qcm.est_repondu12);
								}

								if (out_qcm.est_repondu13 == null) {
									pstmt_tDBOutput_1.setNull(18, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(18, out_qcm.est_repondu13);
								}

								if (out_qcm.est_repondu14 == null) {
									pstmt_tDBOutput_1.setNull(19, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(19, out_qcm.est_repondu14);
								}

								if (out_qcm.est_repondu15 == null) {
									pstmt_tDBOutput_1.setNull(20, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(20, out_qcm.est_repondu15);
								}

								if (out_qcm.est_repondu16 == null) {
									pstmt_tDBOutput_1.setNull(21, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(21, out_qcm.est_repondu16);
								}

								if (out_qcm.est_repondu17 == null) {
									pstmt_tDBOutput_1.setNull(22, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(22, out_qcm.est_repondu17);
								}

								if (out_qcm.est_repondu18 == null) {
									pstmt_tDBOutput_1.setNull(23, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(23, out_qcm.est_repondu18);
								}

								if (out_qcm.est_repondu19 == null) {
									pstmt_tDBOutput_1.setNull(24, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(24, out_qcm.est_repondu19);
								}

								if (out_qcm.est_repondu20 == null) {
									pstmt_tDBOutput_1.setNull(25, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(25, out_qcm.est_repondu20);
								}

								if (out_qcm.est_repondu21 == null) {
									pstmt_tDBOutput_1.setNull(26, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(26, out_qcm.est_repondu21);
								}

								if (out_qcm.est_repondu22 == null) {
									pstmt_tDBOutput_1.setNull(27, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(27, out_qcm.est_repondu22);
								}

								if (out_qcm.est_repondu23 == null) {
									pstmt_tDBOutput_1.setNull(28, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(28, out_qcm.est_repondu23);
								}

								if (out_qcm.est_repondu24 == null) {
									pstmt_tDBOutput_1.setNull(29, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(29, out_qcm.est_repondu24);
								}

								if (out_qcm.est_repondu25 == null) {
									pstmt_tDBOutput_1.setNull(30, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(30, out_qcm.est_repondu25);
								}

								if (out_qcm.est_repondu26 == null) {
									pstmt_tDBOutput_1.setNull(31, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(31, out_qcm.est_repondu26);
								}

								if (out_qcm.est_repondu27 == null) {
									pstmt_tDBOutput_1.setNull(32, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(32, out_qcm.est_repondu27);
								}

								if (out_qcm.est_repondu28 == null) {
									pstmt_tDBOutput_1.setNull(33, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(33, out_qcm.est_repondu28);
								}

								if (out_qcm.est_repondu29 == null) {
									pstmt_tDBOutput_1.setNull(34, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(34, out_qcm.est_repondu29);
								}

								if (out_qcm.est_repondu30 == null) {
									pstmt_tDBOutput_1.setNull(35, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(35, out_qcm.est_repondu30);
								}

								if (out_qcm.reponse1 == null) {
									pstmt_tDBOutput_1.setNull(36, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(36, out_qcm.reponse1);
								}

								if (out_qcm.reponse2 == null) {
									pstmt_tDBOutput_1.setNull(37, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(37, out_qcm.reponse2);
								}

								if (out_qcm.reponse3 == null) {
									pstmt_tDBOutput_1.setNull(38, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(38, out_qcm.reponse3);
								}

								if (out_qcm.reponse4 == null) {
									pstmt_tDBOutput_1.setNull(39, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(39, out_qcm.reponse4);
								}

								if (out_qcm.reponse5 == null) {
									pstmt_tDBOutput_1.setNull(40, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(40, out_qcm.reponse5);
								}

								if (out_qcm.reponse6 == null) {
									pstmt_tDBOutput_1.setNull(41, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(41, out_qcm.reponse6);
								}

								if (out_qcm.reponse7 == null) {
									pstmt_tDBOutput_1.setNull(42, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(42, out_qcm.reponse7);
								}

								if (out_qcm.reponse8 == null) {
									pstmt_tDBOutput_1.setNull(43, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(43, out_qcm.reponse8);
								}

								if (out_qcm.reponse9 == null) {
									pstmt_tDBOutput_1.setNull(44, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(44, out_qcm.reponse9);
								}

								if (out_qcm.reponse10 == null) {
									pstmt_tDBOutput_1.setNull(45, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(45, out_qcm.reponse10);
								}

								if (out_qcm.reponse11 == null) {
									pstmt_tDBOutput_1.setNull(46, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(46, out_qcm.reponse11);
								}

								if (out_qcm.reponse12 == null) {
									pstmt_tDBOutput_1.setNull(47, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(47, out_qcm.reponse12);
								}

								if (out_qcm.reponse13 == null) {
									pstmt_tDBOutput_1.setNull(48, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(48, out_qcm.reponse13);
								}

								if (out_qcm.reponse14 == null) {
									pstmt_tDBOutput_1.setNull(49, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(49, out_qcm.reponse14);
								}

								if (out_qcm.reponse15 == null) {
									pstmt_tDBOutput_1.setNull(50, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(50, out_qcm.reponse15);
								}

								if (out_qcm.reponse16 == null) {
									pstmt_tDBOutput_1.setNull(51, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(51, out_qcm.reponse16);
								}

								if (out_qcm.reponse17 == null) {
									pstmt_tDBOutput_1.setNull(52, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(52, out_qcm.reponse17);
								}

								if (out_qcm.reponse18 == null) {
									pstmt_tDBOutput_1.setNull(53, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(53, out_qcm.reponse18);
								}

								if (out_qcm.reponse19 == null) {
									pstmt_tDBOutput_1.setNull(54, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(54, out_qcm.reponse19);
								}

								if (out_qcm.reponse20 == null) {
									pstmt_tDBOutput_1.setNull(55, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(55, out_qcm.reponse20);
								}

								if (out_qcm.reponse21 == null) {
									pstmt_tDBOutput_1.setNull(56, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(56, out_qcm.reponse21);
								}

								if (out_qcm.reponse22 == null) {
									pstmt_tDBOutput_1.setNull(57, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(57, out_qcm.reponse22);
								}

								if (out_qcm.reponse23 == null) {
									pstmt_tDBOutput_1.setNull(58, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(58, out_qcm.reponse23);
								}

								if (out_qcm.reponse24 == null) {
									pstmt_tDBOutput_1.setNull(59, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(59, out_qcm.reponse24);
								}

								if (out_qcm.reponse25 == null) {
									pstmt_tDBOutput_1.setNull(60, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(60, out_qcm.reponse25);
								}

								if (out_qcm.reponse26 == null) {
									pstmt_tDBOutput_1.setNull(61, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(61, out_qcm.reponse26);
								}

								if (out_qcm.reponse27 == null) {
									pstmt_tDBOutput_1.setNull(62, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(62, out_qcm.reponse27);
								}

								if (out_qcm.reponse28 == null) {
									pstmt_tDBOutput_1.setNull(63, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(63, out_qcm.reponse28);
								}

								if (out_qcm.reponse29 == null) {
									pstmt_tDBOutput_1.setNull(64, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(64, out_qcm.reponse29);
								}

								if (out_qcm.reponse30 == null) {
									pstmt_tDBOutput_1.setNull(65, java.sql.Types.INTEGER);
								} else {
									pstmt_tDBOutput_1.setInt(65, out_qcm.reponse30);
								}

								if (out_qcm.remarque1 == null) {
									pstmt_tDBOutput_1.setNull(66, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(66, out_qcm.remarque1);
								}

								if (out_qcm.remarque2 == null) {
									pstmt_tDBOutput_1.setNull(67, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(67, out_qcm.remarque2);
								}

								if (out_qcm.remarque3 == null) {
									pstmt_tDBOutput_1.setNull(68, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(68, out_qcm.remarque3);
								}

								if (out_qcm.remarque4 == null) {
									pstmt_tDBOutput_1.setNull(69, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(69, out_qcm.remarque4);
								}

								if (out_qcm.remarque5 == null) {
									pstmt_tDBOutput_1.setNull(70, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(70, out_qcm.remarque5);
								}

								if (out_qcm.remarque6 == null) {
									pstmt_tDBOutput_1.setNull(71, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(71, out_qcm.remarque6);
								}

								if (out_qcm.remarque7 == null) {
									pstmt_tDBOutput_1.setNull(72, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(72, out_qcm.remarque7);
								}

								pstmt_tDBOutput_1.setBigDecimal(73, out_qcm.note);

								pstmt_tDBOutput_1.setBigDecimal(74, out_qcm.max_note);

								if (out_qcm.filename == null) {
									pstmt_tDBOutput_1.setNull(75, java.sql.Types.VARCHAR);
								} else {
									pstmt_tDBOutput_1.setString(75, out_qcm.filename);
								}

								if (out_qcm.date_trt != null) {
									date_tDBOutput_1 = out_qcm.date_trt.getTime();
									if (date_tDBOutput_1 < year1_tDBOutput_1
											|| date_tDBOutput_1 >= year10000_tDBOutput_1) {
										pstmt_tDBOutput_1.setString(76, "0000-00-00 00:00:00");
									} else {
										pstmt_tDBOutput_1.setTimestamp(76, new java.sql.Timestamp(date_tDBOutput_1));
									}
								} else {
									pstmt_tDBOutput_1.setNull(76, java.sql.Types.DATE);
								}

								pstmt_tDBOutput_1.addBatch();
								nb_line_tDBOutput_1++;

								batchSizeCounter_tDBOutput_1++;
								if (batchSize_tDBOutput_1 <= batchSizeCounter_tDBOutput_1) {
									try {
										int countSum_tDBOutput_1 = 0;
										for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
											countSum_tDBOutput_1 += (countEach_tDBOutput_1 == java.sql.Statement.EXECUTE_FAILED
													? 0
													: 1);
										}
										rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
										insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
									} catch (java.sql.BatchUpdateException e) {
										globalMap.put("tDBOutput_1_ERROR_MESSAGE", e.getMessage());
										int countSum_tDBOutput_1 = 0;
										for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
											countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0
													: countEach_tDBOutput_1);
										}
										rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
										insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
										System.err.println(e.getMessage());
									}

									batchSizeCounter_tDBOutput_1 = 0;
								}
								commitCounter_tDBOutput_1++;

								if (commitEvery_tDBOutput_1 <= commitCounter_tDBOutput_1) {

									try {
										int countSum_tDBOutput_1 = 0;
										for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
											countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0 : 1);
										}
										rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
										insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
									} catch (java.sql.BatchUpdateException e) {
										globalMap.put("tDBOutput_1_ERROR_MESSAGE", e.getMessage());
										int countSum_tDBOutput_1 = 0;
										for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
											countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0
													: countEach_tDBOutput_1);
										}
										rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
										insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
										System.err.println(e.getMessage());

									}
									if (rowsToCommitCount_tDBOutput_1 != 0) {
									}
									conn_tDBOutput_1.commit();
									if (rowsToCommitCount_tDBOutput_1 != 0) {
										rowsToCommitCount_tDBOutput_1 = 0;
									}
									commitCounter_tDBOutput_1 = 0;

								}

								tos_count_tDBOutput_1++;

								/**
								 * [tDBOutput_1 main ] stop
								 */

								/**
								 * [tDBOutput_1 process_data_begin ] start
								 */

								currentComponent = "tDBOutput_1";

								/**
								 * [tDBOutput_1 process_data_begin ] stop
								 */

								/**
								 * [tDBOutput_1 process_data_end ] start
								 */

								currentComponent = "tDBOutput_1";

								/**
								 * [tDBOutput_1 process_data_end ] stop
								 */

							} // End of branch "out_qcm"

							/**
							 * [tMap_4 process_data_end ] start
							 */

							currentComponent = "tMap_4";

							/**
							 * [tMap_4 process_data_end ] stop
							 */

						} // End of branch "out1"

						/**
						 * [tMap_1 process_data_end ] start
						 */

						currentComponent = "tMap_1";

						/**
						 * [tMap_1 process_data_end ] stop
						 */

						/**
						 * [tDBInput_1 process_data_end ] start
						 */

						currentComponent = "tDBInput_1";

						/**
						 * [tDBInput_1 process_data_end ] stop
						 */

						/**
						 * [tDBInput_1 end ] start
						 */

						currentComponent = "tDBInput_1";

					}
				} finally {
					if (rs_tDBInput_1 != null) {
						rs_tDBInput_1.close();
					}
					if (stmt_tDBInput_1 != null) {
						stmt_tDBInput_1.close();
					}
					if (conn_tDBInput_1 != null && !conn_tDBInput_1.isClosed()) {

						conn_tDBInput_1.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_1_NB_LINE", nb_line_tDBInput_1);

				ok_Hash.put("tDBInput_1", true);
				end_Hash.put("tDBInput_1", System.currentTimeMillis());

				/**
				 * [tDBInput_1 end ] stop
				 */

				/**
				 * [tMap_1 end ] start
				 */

				currentComponent = "tMap_1";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row1");
				}

				ok_Hash.put("tMap_1", true);
				end_Hash.put("tMap_1", System.currentTimeMillis());

				/**
				 * [tMap_1 end ] stop
				 */

				/**
				 * [tMap_4 end ] start
				 */

				currentComponent = "tMap_4";

// ###############################
// # Lookup hashes releasing
				if (tHash_Lookup_row8 != null) {
					tHash_Lookup_row8.endGet();
				}
				globalMap.remove("tHash_Lookup_row8");

// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out1");
				}

				ok_Hash.put("tMap_4", true);
				end_Hash.put("tMap_4", System.currentTimeMillis());

				/**
				 * [tMap_4 end ] stop
				 */

				/**
				 * [tDBOutput_1 end ] start
				 */

				currentComponent = "tDBOutput_1";

				try {
					if (batchSizeCounter_tDBOutput_1 != 0) {
						int countSum_tDBOutput_1 = 0;

						for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
							countSum_tDBOutput_1 += (countEach_tDBOutput_1 == java.sql.Statement.EXECUTE_FAILED ? 0
									: 1);
						}
						rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;

						insertedCount_tDBOutput_1 += countSum_tDBOutput_1;

					}

				} catch (java.sql.BatchUpdateException e) {
					globalMap.put(currentComponent + "_ERROR_MESSAGE", e.getMessage());

					int countSum_tDBOutput_1 = 0;
					for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
						countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0 : countEach_tDBOutput_1);
					}
					rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;

					insertedCount_tDBOutput_1 += countSum_tDBOutput_1;

					System.err.println(e.getMessage());

				}
				batchSizeCounter_tDBOutput_1 = 0;

				if (pstmt_tDBOutput_1 != null) {

					pstmt_tDBOutput_1.close();
					resourceMap.remove("pstmt_tDBOutput_1");

				}
				resourceMap.put("statementClosed_tDBOutput_1", true);
				if (commitCounter_tDBOutput_1 > 0 && rowsToCommitCount_tDBOutput_1 != 0) {

				}
				conn_tDBOutput_1.commit();
				if (commitCounter_tDBOutput_1 > 0 && rowsToCommitCount_tDBOutput_1 != 0) {

					rowsToCommitCount_tDBOutput_1 = 0;
				}
				commitCounter_tDBOutput_1 = 0;

				conn_tDBOutput_1.close();

				resourceMap.put("finish_tDBOutput_1", true);

				nb_line_deleted_tDBOutput_1 = nb_line_deleted_tDBOutput_1 + deletedCount_tDBOutput_1;
				nb_line_update_tDBOutput_1 = nb_line_update_tDBOutput_1 + updatedCount_tDBOutput_1;
				nb_line_inserted_tDBOutput_1 = nb_line_inserted_tDBOutput_1 + insertedCount_tDBOutput_1;
				nb_line_rejected_tDBOutput_1 = nb_line_rejected_tDBOutput_1 + rejectedCount_tDBOutput_1;

				globalMap.put("tDBOutput_1_NB_LINE", nb_line_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_UPDATED", nb_line_update_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_INSERTED", nb_line_inserted_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_DELETED", nb_line_deleted_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_REJECTED", nb_line_rejected_tDBOutput_1);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out_qcm");
				}

				ok_Hash.put("tDBOutput_1", true);
				end_Hash.put("tDBOutput_1", System.currentTimeMillis());

				/**
				 * [tDBOutput_1 end ] stop
				 */

			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tDBInput_1:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk3", 0, "ok");
			}

			tDBInput_6Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			// free memory for "tMap_4"
			globalMap.remove("tHash_Lookup_row8");

			try {

				/**
				 * [tDBInput_1 finally ] start
				 */

				currentComponent = "tDBInput_1";

				/**
				 * [tDBInput_1 finally ] stop
				 */

				/**
				 * [tMap_1 finally ] start
				 */

				currentComponent = "tMap_1";

				/**
				 * [tMap_1 finally ] stop
				 */

				/**
				 * [tMap_4 finally ] start
				 */

				currentComponent = "tMap_4";

				/**
				 * [tMap_4 finally ] stop
				 */

				/**
				 * [tDBOutput_1 finally ] start
				 */

				currentComponent = "tDBOutput_1";

				try {
					if (resourceMap.get("statementClosed_tDBOutput_1") == null) {
						java.sql.PreparedStatement pstmtToClose_tDBOutput_1 = null;
						if ((pstmtToClose_tDBOutput_1 = (java.sql.PreparedStatement) resourceMap
								.remove("pstmt_tDBOutput_1")) != null) {
							pstmtToClose_tDBOutput_1.close();
						}
					}
				} finally {
					if (resourceMap.get("finish_tDBOutput_1") == null) {
						java.sql.Connection ctn_tDBOutput_1 = null;
						if ((ctn_tDBOutput_1 = (java.sql.Connection) resourceMap.get("conn_tDBOutput_1")) != null) {
							try {
								ctn_tDBOutput_1.close();
							} catch (java.sql.SQLException sqlEx_tDBOutput_1) {
								String errorMessage_tDBOutput_1 = "failed to close the connection in tDBOutput_1 :"
										+ sqlEx_tDBOutput_1.getMessage();
								System.err.println(errorMessage_tDBOutput_1);
							}
						}
					}
				}

				/**
				 * [tDBOutput_1 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_1_SUBPROCESS_STATE", 1);
	}

	public static class out3Struct implements routines.system.IPersistableRow<out3Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note;

		public BigDecimal getMax_note() {
			return this.max_note;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note = (BigDecimal) dis.readObject();

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note = (BigDecimal) dis.readObject();

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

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

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note=" + String.valueOf(max_note));
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out3Struct other) {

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

	public static class row10Struct implements routines.system.IPersistableRow<row10Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public int id_resultat;

		public int getId_resultat() {
			return this.id_resultat;
		}

		public String reference_session;

		public String getReference_session() {
			return this.reference_session;
		}

		public String mail;

		public String getMail() {
			return this.mail;
		}

		public String titre_formation;

		public String getTitre_formation() {
			return this.titre_formation;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note_value;

		public BigDecimal getMax_note_value() {
			return this.max_note_value;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public java.util.Date dateSoumission;

		public java.util.Date getDateSoumission() {
			return this.dateSoumission;
		}

		public String mail1;

		public String getMail1() {
			return this.mail1;
		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public String societe;

		public String getSociete() {
			return this.societe;
		}

		public Integer accepte_contacte;

		public Integer getAccepte_contacte() {
			return this.accepte_contacte;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt1;

		public java.util.Date getDate_trt1() {
			return this.date_trt1;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.id_resultat = dis.readInt();

					this.reference_session = readString(dis);

					this.mail = readString(dis);

					this.titre_formation = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note_value = (BigDecimal) dis.readObject();

					this.date_trt = readDate(dis);

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail1 = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt1 = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.id_resultat = dis.readInt();

					this.reference_session = readString(dis);

					this.mail = readString(dis);

					this.titre_formation = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note_value = (BigDecimal) dis.readObject();

					this.date_trt = readDate(dis);

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail1 = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt1 = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id_resultat);

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.titre_formation, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note_value);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail1, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt1, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id_resultat);

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.titre_formation, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note_value);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail1, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt1, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_resultat=" + String.valueOf(id_resultat));
			sb.append(",reference_session=" + reference_session);
			sb.append(",mail=" + mail);
			sb.append(",titre_formation=" + titre_formation);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note_value=" + String.valueOf(max_note_value));
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append(",reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",dateSoumission=" + String.valueOf(dateSoumission));
			sb.append(",mail1=" + mail1);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",telephone=" + telephone);
			sb.append(",societe=" + societe);
			sb.append(",accepte_contacte=" + String.valueOf(accepte_contacte));
			sb.append(",filename=" + filename);
			sb.append(",date_trt1=" + String.valueOf(date_trt1));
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

	public static class after_tDBInput_6Struct implements routines.system.IPersistableRow<after_tDBInput_6Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public int id_resultat;

		public int getId_resultat() {
			return this.id_resultat;
		}

		public String reference_session;

		public String getReference_session() {
			return this.reference_session;
		}

		public String mail;

		public String getMail() {
			return this.mail;
		}

		public String titre_formation;

		public String getTitre_formation() {
			return this.titre_formation;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note_value;

		public BigDecimal getMax_note_value() {
			return this.max_note_value;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public java.util.Date dateSoumission;

		public java.util.Date getDateSoumission() {
			return this.dateSoumission;
		}

		public String mail1;

		public String getMail1() {
			return this.mail1;
		}

		public String nom;

		public String getNom() {
			return this.nom;
		}

		public String prenom;

		public String getPrenom() {
			return this.prenom;
		}

		public String telephone;

		public String getTelephone() {
			return this.telephone;
		}

		public String societe;

		public String getSociete() {
			return this.societe;
		}

		public Integer accepte_contacte;

		public Integer getAccepte_contacte() {
			return this.accepte_contacte;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt1;

		public java.util.Date getDate_trt1() {
			return this.date_trt1;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.id_resultat = dis.readInt();

					this.reference_session = readString(dis);

					this.mail = readString(dis);

					this.titre_formation = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note_value = (BigDecimal) dis.readObject();

					this.date_trt = readDate(dis);

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail1 = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt1 = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.id_resultat = dis.readInt();

					this.reference_session = readString(dis);

					this.mail = readString(dis);

					this.titre_formation = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note_value = (BigDecimal) dis.readObject();

					this.date_trt = readDate(dis);

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.dateSoumission = readDate(dis);

					this.mail1 = readString(dis);

					this.nom = readString(dis);

					this.prenom = readString(dis);

					this.telephone = readString(dis);

					this.societe = readString(dis);

					this.accepte_contacte = readInteger(dis);

					this.filename = readString(dis);

					this.date_trt1 = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id_resultat);

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.titre_formation, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note_value);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail1, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt1, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id_resultat);

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

				// String

				writeString(this.titre_formation, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note_value);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// java.util.Date

				writeDate(this.dateSoumission, dos);

				// String

				writeString(this.mail1, dos);

				// String

				writeString(this.nom, dos);

				// String

				writeString(this.prenom, dos);

				// String

				writeString(this.telephone, dos);

				// String

				writeString(this.societe, dos);

				// Integer

				writeInteger(this.accepte_contacte, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt1, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_resultat=" + String.valueOf(id_resultat));
			sb.append(",reference_session=" + reference_session);
			sb.append(",mail=" + mail);
			sb.append(",titre_formation=" + titre_formation);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note_value=" + String.valueOf(max_note_value));
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append(",reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",dateSoumission=" + String.valueOf(dateSoumission));
			sb.append(",mail1=" + mail1);
			sb.append(",nom=" + nom);
			sb.append(",prenom=" + prenom);
			sb.append(",telephone=" + telephone);
			sb.append(",societe=" + societe);
			sb.append(",accepte_contacte=" + String.valueOf(accepte_contacte));
			sb.append(",filename=" + filename);
			sb.append(",date_trt1=" + String.valueOf(date_trt1));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(after_tDBInput_6Struct other) {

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

	public void tDBInput_6Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_6_SUBPROCESS_STATE", 0);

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

				tDBInput_5Process(globalMap);

				row10Struct row10 = new row10Struct();
				out3Struct out3 = new out3Struct();

				/**
				 * [tDBOutput_3 begin ] start
				 */

				ok_Hash.put("tDBOutput_3", false);
				start_Hash.put("tDBOutput_3", System.currentTimeMillis());

				currentComponent = "tDBOutput_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out3");
				}

				int tos_count_tDBOutput_3 = 0;

				int nb_line_tDBOutput_3 = 0;
				int nb_line_update_tDBOutput_3 = 0;
				int nb_line_inserted_tDBOutput_3 = 0;
				int nb_line_deleted_tDBOutput_3 = 0;
				int nb_line_rejected_tDBOutput_3 = 0;

				int deletedCount_tDBOutput_3 = 0;
				int updatedCount_tDBOutput_3 = 0;
				int insertedCount_tDBOutput_3 = 0;
				int rowsToCommitCount_tDBOutput_3 = 0;
				int rejectedCount_tDBOutput_3 = 0;

				String tableName_tDBOutput_3 = "f_formations";
				boolean whetherReject_tDBOutput_3 = false;

				java.util.Calendar calendar_tDBOutput_3 = java.util.Calendar.getInstance();
				calendar_tDBOutput_3.set(1, 0, 1, 0, 0, 0);
				long year1_tDBOutput_3 = calendar_tDBOutput_3.getTime().getTime();
				calendar_tDBOutput_3.set(10000, 0, 1, 0, 0, 0);
				long year10000_tDBOutput_3 = calendar_tDBOutput_3.getTime().getTime();
				long date_tDBOutput_3;

				java.sql.Connection conn_tDBOutput_3 = null;

				String properties_tDBOutput_3 = context.MYSQL_DWH_AdditionalParams;
				if (properties_tDBOutput_3 == null || properties_tDBOutput_3.trim().length() == 0) {
					properties_tDBOutput_3 = "rewriteBatchedStatements=true&allowLoadLocalInfile=true";
				} else {
					if (!properties_tDBOutput_3.contains("rewriteBatchedStatements=")) {
						properties_tDBOutput_3 += "&rewriteBatchedStatements=true";
					}

					if (!properties_tDBOutput_3.contains("allowLoadLocalInfile=")) {
						properties_tDBOutput_3 += "&allowLoadLocalInfile=true";
					}
				}

				String url_tDBOutput_3 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_develop + "?"
						+ properties_tDBOutput_3;

				String driverClass_tDBOutput_3 = "com.mysql.cj.jdbc.Driver";

				String dbUser_tDBOutput_3 = root;

				final String decryptedPassword_tDBOutput_3 = root;

				String dbPwd_tDBOutput_3 = decryptedPassword_tDBOutput_3;
				java.lang.Class.forName(driverClass_tDBOutput_3);

				conn_tDBOutput_3 = java.sql.DriverManager.getConnection(url_tDBOutput_3, dbUser_tDBOutput_3,
						dbPwd_tDBOutput_3);

				resourceMap.put("conn_tDBOutput_3", conn_tDBOutput_3);
				conn_tDBOutput_3.setAutoCommit(false);
				int commitEvery_tDBOutput_3 = 10000;
				int commitCounter_tDBOutput_3 = 0;

				int count_tDBOutput_3 = 0;

				String insert_tDBOutput_3 = "INSERT INTO `" + "f_formations"
						+ "` (`reference_formation`,`ID_stagiaire`,`mail_stagiaire`,`mail_relance`,`second_mail_relance`,`est_repondu1`,`est_repondu2`,`est_repondu3`,`est_repondu4`,`est_repondu5`,`est_repondu6`,`est_repondu7`,`est_repondu8`,`est_repondu9`,`est_repondu10`,`est_repondu11`,`est_repondu12`,`est_repondu13`,`est_repondu14`,`est_repondu15`,`est_repondu16`,`est_repondu17`,`est_repondu18`,`est_repondu19`,`est_repondu20`,`est_repondu21`,`est_repondu22`,`est_repondu23`,`est_repondu24`,`est_repondu25`,`est_repondu26`,`est_repondu27`,`est_repondu28`,`est_repondu29`,`est_repondu30`,`reponse1`,`reponse2`,`reponse3`,`reponse4`,`reponse5`,`reponse6`,`reponse7`,`reponse8`,`reponse9`,`reponse10`,`reponse11`,`reponse12`,`reponse13`,`reponse14`,`reponse15`,`reponse16`,`reponse17`,`reponse18`,`reponse19`,`reponse20`,`reponse21`,`reponse22`,`reponse23`,`reponse24`,`reponse25`,`reponse26`,`reponse27`,`reponse28`,`reponse29`,`reponse30`,`remarque1`,`remarque2`,`remarque3`,`remarque4`,`remarque5`,`remarque6`,`remarque7`,`note`,`max_note`,`filename`,`date_trt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
				int batchSize_tDBOutput_3 = 100;
				int batchSizeCounter_tDBOutput_3 = 0;

				java.sql.PreparedStatement pstmt_tDBOutput_3 = conn_tDBOutput_3.prepareStatement(insert_tDBOutput_3);
				resourceMap.put("pstmt_tDBOutput_3", pstmt_tDBOutput_3);

				/**
				 * [tDBOutput_3 begin ] stop
				 */

				/**
				 * [tMap_7 begin ] start
				 */

				ok_Hash.put("tMap_7", false);
				start_Hash.put("tMap_7", System.currentTimeMillis());

				currentComponent = "tMap_7";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row10");
				}

				int tos_count_tMap_7 = 0;

// ###############################
// # Lookup's keys initialization

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row2Struct> tHash_Lookup_row2 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row2Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row2Struct>) globalMap
						.get("tHash_Lookup_row2"));

				row2Struct row2HashKey = new row2Struct();
				row2Struct row2Default = new row2Struct();
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_7__Struct {
					BigDecimal vNote;
					BigDecimal vMaxNote;
					BigDecimal vNbLignes;
				}
				Var__tMap_7__Struct Var__tMap_7 = new Var__tMap_7__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out3Struct out3_tmp = new out3Struct();
// ###############################

				/**
				 * [tMap_7 begin ] stop
				 */

				/**
				 * [tDBInput_6 begin ] start
				 */

				ok_Hash.put("tDBInput_6", false);
				start_Hash.put("tDBInput_6", System.currentTimeMillis());

				currentComponent = "tDBInput_6";

				int tos_count_tDBInput_6 = 0;

				java.util.Calendar calendar_tDBInput_6 = java.util.Calendar.getInstance();
				calendar_tDBInput_6.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_6 = calendar_tDBInput_6.getTime();
				int nb_line_tDBInput_6 = 0;
				java.sql.Connection conn_tDBInput_6 = null;
				String driverClass_tDBInput_6 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_6 = java.lang.Class.forName(driverClass_tDBInput_6);
				String dbUser_tDBInput_6 = root;

				final String decryptedPassword_tDBInput_6 = root;

				String dbPwd_tDBInput_6 = decryptedPassword_tDBInput_6;

				String properties_tDBInput_6 = context.MYSQL_ODS_AdditionalParams;
				if (properties_tDBInput_6 == null || properties_tDBInput_6.trim().length() == 0) {
					properties_tDBInput_6 = "";
				}
				String url_tDBInput_6 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_developpement + "?"
						+ properties_tDBInput_6;

				conn_tDBInput_6 = java.sql.DriverManager.getConnection(url_tDBInput_6, dbUser_tDBInput_6,
						dbPwd_tDBInput_6);

				java.sql.Statement stmt_tDBInput_6 = conn_tDBInput_6.createStatement();

				String dbquery_tDBInput_6 = "SELECT * FROM formation_qcm_result LEFT JOIN formation_notes_stagiaires ON formation_qcm_result.reference_session = for"
						+ "mation_notes_stagiaires.reference_formation\nWHERE formation_notes_stagiaires.reference_formation IS NULL;";

				globalMap.put("tDBInput_6_QUERY", dbquery_tDBInput_6);
				java.sql.ResultSet rs_tDBInput_6 = null;

				try {
					rs_tDBInput_6 = stmt_tDBInput_6.executeQuery(dbquery_tDBInput_6);
					java.sql.ResultSetMetaData rsmd_tDBInput_6 = rs_tDBInput_6.getMetaData();
					int colQtyInRs_tDBInput_6 = rsmd_tDBInput_6.getColumnCount();

					String tmpContent_tDBInput_6 = null;

					while (rs_tDBInput_6.next()) {
						nb_line_tDBInput_6++;

						if (colQtyInRs_tDBInput_6 < 1) {
							row10.id_resultat = 0;
						} else {

							row10.id_resultat = rs_tDBInput_6.getInt(1);
							if (rs_tDBInput_6.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_6 < 2) {
							row10.reference_session = null;
						} else {

							row10.reference_session = routines.system.JDBCUtil.getString(rs_tDBInput_6, 2, false);
						}
						if (colQtyInRs_tDBInput_6 < 3) {
							row10.mail = null;
						} else {

							row10.mail = routines.system.JDBCUtil.getString(rs_tDBInput_6, 3, false);
						}
						if (colQtyInRs_tDBInput_6 < 4) {
							row10.titre_formation = null;
						} else {

							row10.titre_formation = routines.system.JDBCUtil.getString(rs_tDBInput_6, 4, false);
						}
						if (colQtyInRs_tDBInput_6 < 5) {
							row10.note = null;
						} else {

							row10.note = rs_tDBInput_6.getBigDecimal(5);
							if (rs_tDBInput_6.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_6 < 6) {
							row10.max_note_value = null;
						} else {

							row10.max_note_value = rs_tDBInput_6.getBigDecimal(6);
							if (rs_tDBInput_6.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_6 < 7) {
							row10.date_trt = null;
						} else {

							if (rs_tDBInput_6.getString(7) != null) {
								String dateString_tDBInput_6 = rs_tDBInput_6.getString(7);
								if (!("0000-00-00").equals(dateString_tDBInput_6)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_6)) {
									row10.date_trt = rs_tDBInput_6.getTimestamp(7);
								} else {
									row10.date_trt = (java.util.Date) year0_tDBInput_6.clone();
								}
							} else {
								row10.date_trt = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 8) {
							row10.reference_formation = null;
						} else {

							row10.reference_formation = routines.system.JDBCUtil.getString(rs_tDBInput_6, 8, false);
						}
						if (colQtyInRs_tDBInput_6 < 9) {
							row10.ID_stagiaire = null;
						} else {

							row10.ID_stagiaire = rs_tDBInput_6.getInt(9);
							if (rs_tDBInput_6.wasNull()) {
								row10.ID_stagiaire = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 10) {
							row10.mail_stagiaire = null;
						} else {

							row10.mail_stagiaire = routines.system.JDBCUtil.getString(rs_tDBInput_6, 10, false);
						}
						if (colQtyInRs_tDBInput_6 < 11) {
							row10.mail_relance = null;
						} else {

							row10.mail_relance = rs_tDBInput_6.getInt(11);
							if (rs_tDBInput_6.wasNull()) {
								row10.mail_relance = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 12) {
							row10.second_mail_relance = null;
						} else {

							row10.second_mail_relance = rs_tDBInput_6.getInt(12);
							if (rs_tDBInput_6.wasNull()) {
								row10.second_mail_relance = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 13) {
							row10.est_repondu1 = null;
						} else {

							row10.est_repondu1 = rs_tDBInput_6.getInt(13);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu1 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 14) {
							row10.est_repondu2 = null;
						} else {

							row10.est_repondu2 = rs_tDBInput_6.getInt(14);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu2 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 15) {
							row10.est_repondu3 = null;
						} else {

							row10.est_repondu3 = rs_tDBInput_6.getInt(15);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu3 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 16) {
							row10.est_repondu4 = null;
						} else {

							row10.est_repondu4 = rs_tDBInput_6.getInt(16);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu4 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 17) {
							row10.est_repondu5 = null;
						} else {

							row10.est_repondu5 = rs_tDBInput_6.getInt(17);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu5 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 18) {
							row10.est_repondu6 = null;
						} else {

							row10.est_repondu6 = rs_tDBInput_6.getInt(18);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu6 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 19) {
							row10.est_repondu7 = null;
						} else {

							row10.est_repondu7 = rs_tDBInput_6.getInt(19);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu7 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 20) {
							row10.est_repondu8 = null;
						} else {

							row10.est_repondu8 = rs_tDBInput_6.getInt(20);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu8 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 21) {
							row10.est_repondu9 = null;
						} else {

							row10.est_repondu9 = rs_tDBInput_6.getInt(21);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu9 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 22) {
							row10.est_repondu10 = null;
						} else {

							row10.est_repondu10 = rs_tDBInput_6.getInt(22);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu10 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 23) {
							row10.est_repondu11 = null;
						} else {

							row10.est_repondu11 = rs_tDBInput_6.getInt(23);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu11 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 24) {
							row10.est_repondu12 = null;
						} else {

							row10.est_repondu12 = rs_tDBInput_6.getInt(24);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu12 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 25) {
							row10.est_repondu13 = null;
						} else {

							row10.est_repondu13 = rs_tDBInput_6.getInt(25);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu13 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 26) {
							row10.est_repondu14 = null;
						} else {

							row10.est_repondu14 = rs_tDBInput_6.getInt(26);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu14 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 27) {
							row10.est_repondu15 = null;
						} else {

							row10.est_repondu15 = rs_tDBInput_6.getInt(27);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu15 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 28) {
							row10.est_repondu16 = null;
						} else {

							row10.est_repondu16 = rs_tDBInput_6.getInt(28);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu16 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 29) {
							row10.est_repondu17 = null;
						} else {

							row10.est_repondu17 = rs_tDBInput_6.getInt(29);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu17 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 30) {
							row10.est_repondu18 = null;
						} else {

							row10.est_repondu18 = rs_tDBInput_6.getInt(30);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu18 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 31) {
							row10.est_repondu19 = null;
						} else {

							row10.est_repondu19 = rs_tDBInput_6.getInt(31);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu19 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 32) {
							row10.est_repondu20 = null;
						} else {

							row10.est_repondu20 = rs_tDBInput_6.getInt(32);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu20 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 33) {
							row10.est_repondu21 = null;
						} else {

							row10.est_repondu21 = rs_tDBInput_6.getInt(33);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu21 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 34) {
							row10.est_repondu22 = null;
						} else {

							row10.est_repondu22 = rs_tDBInput_6.getInt(34);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu22 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 35) {
							row10.est_repondu23 = null;
						} else {

							row10.est_repondu23 = rs_tDBInput_6.getInt(35);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu23 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 36) {
							row10.est_repondu24 = null;
						} else {

							row10.est_repondu24 = rs_tDBInput_6.getInt(36);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu24 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 37) {
							row10.est_repondu25 = null;
						} else {

							row10.est_repondu25 = rs_tDBInput_6.getInt(37);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu25 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 38) {
							row10.est_repondu26 = null;
						} else {

							row10.est_repondu26 = rs_tDBInput_6.getInt(38);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu26 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 39) {
							row10.est_repondu27 = null;
						} else {

							row10.est_repondu27 = rs_tDBInput_6.getInt(39);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu27 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 40) {
							row10.est_repondu28 = null;
						} else {

							row10.est_repondu28 = rs_tDBInput_6.getInt(40);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu28 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 41) {
							row10.est_repondu29 = null;
						} else {

							row10.est_repondu29 = rs_tDBInput_6.getInt(41);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu29 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 42) {
							row10.est_repondu30 = null;
						} else {

							row10.est_repondu30 = rs_tDBInput_6.getInt(42);
							if (rs_tDBInput_6.wasNull()) {
								row10.est_repondu30 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 43) {
							row10.reponse1 = null;
						} else {

							row10.reponse1 = rs_tDBInput_6.getInt(43);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse1 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 44) {
							row10.reponse2 = null;
						} else {

							row10.reponse2 = rs_tDBInput_6.getInt(44);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse2 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 45) {
							row10.reponse3 = null;
						} else {

							row10.reponse3 = rs_tDBInput_6.getInt(45);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse3 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 46) {
							row10.reponse4 = null;
						} else {

							row10.reponse4 = rs_tDBInput_6.getInt(46);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse4 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 47) {
							row10.reponse5 = null;
						} else {

							row10.reponse5 = rs_tDBInput_6.getInt(47);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse5 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 48) {
							row10.reponse6 = null;
						} else {

							row10.reponse6 = rs_tDBInput_6.getInt(48);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse6 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 49) {
							row10.reponse7 = null;
						} else {

							row10.reponse7 = rs_tDBInput_6.getInt(49);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse7 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 50) {
							row10.reponse8 = null;
						} else {

							row10.reponse8 = rs_tDBInput_6.getInt(50);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse8 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 51) {
							row10.reponse9 = null;
						} else {

							row10.reponse9 = rs_tDBInput_6.getInt(51);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse9 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 52) {
							row10.reponse10 = null;
						} else {

							row10.reponse10 = rs_tDBInput_6.getInt(52);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse10 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 53) {
							row10.reponse11 = null;
						} else {

							row10.reponse11 = rs_tDBInput_6.getInt(53);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse11 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 54) {
							row10.reponse12 = null;
						} else {

							row10.reponse12 = rs_tDBInput_6.getInt(54);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse12 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 55) {
							row10.reponse13 = null;
						} else {

							row10.reponse13 = rs_tDBInput_6.getInt(55);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse13 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 56) {
							row10.reponse14 = null;
						} else {

							row10.reponse14 = rs_tDBInput_6.getInt(56);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse14 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 57) {
							row10.reponse15 = null;
						} else {

							row10.reponse15 = rs_tDBInput_6.getInt(57);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse15 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 58) {
							row10.reponse16 = null;
						} else {

							row10.reponse16 = rs_tDBInput_6.getInt(58);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse16 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 59) {
							row10.reponse17 = null;
						} else {

							row10.reponse17 = rs_tDBInput_6.getInt(59);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse17 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 60) {
							row10.reponse18 = null;
						} else {

							row10.reponse18 = rs_tDBInput_6.getInt(60);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse18 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 61) {
							row10.reponse19 = null;
						} else {

							row10.reponse19 = rs_tDBInput_6.getInt(61);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse19 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 62) {
							row10.reponse20 = null;
						} else {

							row10.reponse20 = rs_tDBInput_6.getInt(62);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse20 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 63) {
							row10.reponse21 = null;
						} else {

							row10.reponse21 = rs_tDBInput_6.getInt(63);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse21 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 64) {
							row10.reponse22 = null;
						} else {

							row10.reponse22 = rs_tDBInput_6.getInt(64);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse22 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 65) {
							row10.reponse23 = null;
						} else {

							row10.reponse23 = rs_tDBInput_6.getInt(65);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse23 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 66) {
							row10.reponse24 = null;
						} else {

							row10.reponse24 = rs_tDBInput_6.getInt(66);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse24 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 67) {
							row10.reponse25 = null;
						} else {

							row10.reponse25 = rs_tDBInput_6.getInt(67);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse25 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 68) {
							row10.reponse26 = null;
						} else {

							row10.reponse26 = rs_tDBInput_6.getInt(68);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse26 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 69) {
							row10.reponse27 = null;
						} else {

							row10.reponse27 = rs_tDBInput_6.getInt(69);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse27 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 70) {
							row10.reponse28 = null;
						} else {

							row10.reponse28 = rs_tDBInput_6.getInt(70);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse28 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 71) {
							row10.reponse29 = null;
						} else {

							row10.reponse29 = rs_tDBInput_6.getInt(71);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse29 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 72) {
							row10.reponse30 = null;
						} else {

							row10.reponse30 = rs_tDBInput_6.getInt(72);
							if (rs_tDBInput_6.wasNull()) {
								row10.reponse30 = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 73) {
							row10.remarque1 = null;
						} else {

							row10.remarque1 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 73, false);
						}
						if (colQtyInRs_tDBInput_6 < 74) {
							row10.remarque2 = null;
						} else {

							row10.remarque2 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 74, false);
						}
						if (colQtyInRs_tDBInput_6 < 75) {
							row10.remarque3 = null;
						} else {

							row10.remarque3 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 75, false);
						}
						if (colQtyInRs_tDBInput_6 < 76) {
							row10.remarque4 = null;
						} else {

							row10.remarque4 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 76, false);
						}
						if (colQtyInRs_tDBInput_6 < 77) {
							row10.remarque5 = null;
						} else {

							row10.remarque5 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 77, false);
						}
						if (colQtyInRs_tDBInput_6 < 78) {
							row10.remarque6 = null;
						} else {

							row10.remarque6 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 78, false);
						}
						if (colQtyInRs_tDBInput_6 < 79) {
							row10.remarque7 = null;
						} else {

							row10.remarque7 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 79, false);
						}
						if (colQtyInRs_tDBInput_6 < 80) {
							row10.dateSoumission = null;
						} else {

							if (rs_tDBInput_6.getString(80) != null) {
								String dateString_tDBInput_6 = rs_tDBInput_6.getString(80);
								if (!("0000-00-00").equals(dateString_tDBInput_6)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_6)) {
									row10.dateSoumission = rs_tDBInput_6.getTimestamp(80);
								} else {
									row10.dateSoumission = (java.util.Date) year0_tDBInput_6.clone();
								}
							} else {
								row10.dateSoumission = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 81) {
							row10.mail1 = null;
						} else {

							row10.mail1 = routines.system.JDBCUtil.getString(rs_tDBInput_6, 81, false);
						}
						if (colQtyInRs_tDBInput_6 < 82) {
							row10.nom = null;
						} else {

							row10.nom = routines.system.JDBCUtil.getString(rs_tDBInput_6, 82, false);
						}
						if (colQtyInRs_tDBInput_6 < 83) {
							row10.prenom = null;
						} else {

							row10.prenom = routines.system.JDBCUtil.getString(rs_tDBInput_6, 83, false);
						}
						if (colQtyInRs_tDBInput_6 < 84) {
							row10.telephone = null;
						} else {

							row10.telephone = routines.system.JDBCUtil.getString(rs_tDBInput_6, 84, false);
						}
						if (colQtyInRs_tDBInput_6 < 85) {
							row10.societe = null;
						} else {

							row10.societe = routines.system.JDBCUtil.getString(rs_tDBInput_6, 85, false);
						}
						if (colQtyInRs_tDBInput_6 < 86) {
							row10.accepte_contacte = null;
						} else {

							row10.accepte_contacte = rs_tDBInput_6.getInt(86);
							if (rs_tDBInput_6.wasNull()) {
								row10.accepte_contacte = null;
							}
						}
						if (colQtyInRs_tDBInput_6 < 87) {
							row10.filename = null;
						} else {

							row10.filename = routines.system.JDBCUtil.getString(rs_tDBInput_6, 87, false);
						}
						if (colQtyInRs_tDBInput_6 < 88) {
							row10.date_trt1 = null;
						} else {

							if (rs_tDBInput_6.getString(88) != null) {
								String dateString_tDBInput_6 = rs_tDBInput_6.getString(88);
								if (!("0000-00-00").equals(dateString_tDBInput_6)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_6)) {
									row10.date_trt1 = rs_tDBInput_6.getTimestamp(88);
								} else {
									row10.date_trt1 = (java.util.Date) year0_tDBInput_6.clone();
								}
							} else {
								row10.date_trt1 = null;
							}
						}

						/**
						 * [tDBInput_6 begin ] stop
						 */

						/**
						 * [tDBInput_6 main ] start
						 */

						currentComponent = "tDBInput_6";

						tos_count_tDBInput_6++;

						/**
						 * [tDBInput_6 main ] stop
						 */

						/**
						 * [tDBInput_6 process_data_begin ] start
						 */

						currentComponent = "tDBInput_6";

						/**
						 * [tDBInput_6 process_data_begin ] stop
						 */

						/**
						 * [tMap_7 main ] start
						 */

						currentComponent = "tMap_7";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row10"

							);
						}

						boolean hasCasePrimitiveKeyWithNull_tMap_7 = false;

						// ###############################
						// # Input tables (lookups)
						boolean rejectedInnerJoin_tMap_7 = false;
						boolean mainRowRejected_tMap_7 = false;

						///////////////////////////////////////////////
						// Starting Lookup Table "row2"
						///////////////////////////////////////////////

						boolean forceLooprow2 = false;

						row2Struct row2ObjectFromLookup = null;

						if (!rejectedInnerJoin_tMap_7) { // G_TM_M_020

							hasCasePrimitiveKeyWithNull_tMap_7 = false;

							row2HashKey.reference_session = row10.reference_session;

							row2HashKey.mail = row10.mail;

							row2HashKey.hashCodeDirty = true;

							tHash_Lookup_row2.lookup(row2HashKey);

						} // G_TM_M_020

						if (tHash_Lookup_row2 != null && tHash_Lookup_row2.getCount(row2HashKey) > 1) { // G 071

							// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup 'row2'
							// and it contains more one result from keys : row2.reference_session = '" +
							// row2HashKey.reference_session + "', row2.mail = '" + row2HashKey.mail + "'");
						} // G 071

						row2Struct row2 = null;

						row2Struct fromLookup_row2 = null;
						row2 = row2Default;

						if (tHash_Lookup_row2 != null && tHash_Lookup_row2.hasNext()) { // G 099

							fromLookup_row2 = tHash_Lookup_row2.next();

						} // G 099

						if (fromLookup_row2 != null) {
							row2 = fromLookup_row2;
						}

						// ###############################
						{ // start of Var scope

							// ###############################
							// # Vars tables

							Var__tMap_7__Struct Var = Var__tMap_7;
							Var.vNote = row10.note;
							Var.vMaxNote = row10.max_note_value;
							Var.vNbLignes = row2.nb_lignes;// ###############################
							// ###############################
							// # Output tables

							out3 = null;

// # Output table : 'out3'
							out3_tmp.reference_formation = row10.reference_session;
							out3_tmp.ID_stagiaire = row10.ID_stagiaire;
							out3_tmp.mail_stagiaire = "XXXX@YYYY.com";
							out3_tmp.mail_relance = row10.mail_relance;
							out3_tmp.second_mail_relance = row10.second_mail_relance;
							out3_tmp.est_repondu1 = row10.est_repondu1;
							out3_tmp.est_repondu2 = row10.est_repondu2;
							out3_tmp.est_repondu3 = row10.est_repondu3;
							out3_tmp.est_repondu4 = row10.est_repondu4;
							out3_tmp.est_repondu5 = row10.est_repondu5;
							out3_tmp.est_repondu6 = row10.est_repondu6;
							out3_tmp.est_repondu7 = row10.est_repondu7;
							out3_tmp.est_repondu8 = row10.est_repondu8;
							out3_tmp.est_repondu9 = row10.est_repondu9;
							out3_tmp.est_repondu10 = row10.est_repondu10;
							out3_tmp.est_repondu11 = row10.est_repondu11;
							out3_tmp.est_repondu12 = row10.est_repondu12;
							out3_tmp.est_repondu13 = row10.est_repondu13;
							out3_tmp.est_repondu14 = row10.est_repondu14;
							out3_tmp.est_repondu15 = row10.est_repondu15;
							out3_tmp.est_repondu16 = row10.est_repondu16;
							out3_tmp.est_repondu17 = row10.est_repondu17;
							out3_tmp.est_repondu18 = row10.est_repondu18;
							out3_tmp.est_repondu19 = row10.est_repondu19;
							out3_tmp.est_repondu20 = row10.est_repondu20;
							out3_tmp.est_repondu21 = row10.est_repondu21;
							out3_tmp.est_repondu22 = row10.est_repondu22;
							out3_tmp.est_repondu23 = row10.est_repondu23;
							out3_tmp.est_repondu24 = row10.est_repondu24;
							out3_tmp.est_repondu25 = row10.est_repondu25;
							out3_tmp.est_repondu26 = row10.est_repondu26;
							out3_tmp.est_repondu27 = row10.est_repondu27;
							out3_tmp.est_repondu28 = row10.est_repondu28;
							out3_tmp.est_repondu29 = row10.est_repondu29;
							out3_tmp.est_repondu30 = row10.est_repondu30;
							out3_tmp.reponse1 = row10.reponse1;
							out3_tmp.reponse2 = row10.reponse2;
							out3_tmp.reponse3 = row10.reponse3;
							out3_tmp.reponse4 = row10.reponse4;
							out3_tmp.reponse5 = row10.reponse5;
							out3_tmp.reponse6 = row10.reponse6;
							out3_tmp.reponse7 = row10.reponse7;
							out3_tmp.reponse8 = row10.reponse8;
							out3_tmp.reponse9 = row10.reponse9;
							out3_tmp.reponse10 = row10.reponse10;
							out3_tmp.reponse11 = row10.reponse11;
							out3_tmp.reponse12 = row10.reponse12;
							out3_tmp.reponse13 = row10.reponse13;
							out3_tmp.reponse14 = row10.reponse14;
							out3_tmp.reponse15 = row10.reponse15;
							out3_tmp.reponse16 = row10.reponse16;
							out3_tmp.reponse17 = row10.reponse17;
							out3_tmp.reponse18 = row10.reponse18;
							out3_tmp.reponse19 = row10.reponse19;
							out3_tmp.reponse20 = row10.reponse20;
							out3_tmp.reponse21 = row10.reponse21;
							out3_tmp.reponse22 = row10.reponse22;
							out3_tmp.reponse23 = row10.reponse23;
							out3_tmp.reponse24 = row10.reponse24;
							out3_tmp.reponse25 = row10.reponse25;
							out3_tmp.reponse26 = row10.reponse26;
							out3_tmp.reponse27 = row10.reponse27;
							out3_tmp.reponse28 = row10.reponse28;
							out3_tmp.reponse29 = row10.reponse29;
							out3_tmp.reponse30 = row10.reponse30;
							out3_tmp.remarque1 = row10.remarque1;
							out3_tmp.remarque2 = row10.remarque2;
							out3_tmp.remarque3 = row10.remarque3;
							out3_tmp.remarque4 = row10.remarque4;
							out3_tmp.remarque5 = row10.remarque5;
							out3_tmp.remarque6 = row10.remarque6;
							out3_tmp.remarque7 = row10.remarque7;
							out3_tmp.note = Relational.ISNULL(row10.note) ? null
									: row10.note.divide(row2.nb_lignes, 2, java.math.RoundingMode.HALF_UP);
							out3_tmp.max_note = Relational.ISNULL(row10.max_note_value) ? null
									: row10.max_note_value.divide(row2.nb_lignes, 2, java.math.RoundingMode.HALF_UP);
							out3_tmp.filename = row10.filename;
							out3_tmp.date_trt = Utils.getDateTraitement();
							out3 = out3_tmp;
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
// Start of branch "out3"
						if (out3 != null) {

							/**
							 * [tDBOutput_3 main ] start
							 */

							currentComponent = "tDBOutput_3";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "out3"

								);
							}

							whetherReject_tDBOutput_3 = false;
							if (out3.reference_formation == null) {
								pstmt_tDBOutput_3.setNull(1, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(1, out3.reference_formation);
							}

							if (out3.ID_stagiaire == null) {
								pstmt_tDBOutput_3.setNull(2, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(2, out3.ID_stagiaire);
							}

							if (out3.mail_stagiaire == null) {
								pstmt_tDBOutput_3.setNull(3, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(3, out3.mail_stagiaire);
							}

							if (out3.mail_relance == null) {
								pstmt_tDBOutput_3.setNull(4, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(4, out3.mail_relance);
							}

							if (out3.second_mail_relance == null) {
								pstmt_tDBOutput_3.setNull(5, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(5, out3.second_mail_relance);
							}

							if (out3.est_repondu1 == null) {
								pstmt_tDBOutput_3.setNull(6, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(6, out3.est_repondu1);
							}

							if (out3.est_repondu2 == null) {
								pstmt_tDBOutput_3.setNull(7, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(7, out3.est_repondu2);
							}

							if (out3.est_repondu3 == null) {
								pstmt_tDBOutput_3.setNull(8, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(8, out3.est_repondu3);
							}

							if (out3.est_repondu4 == null) {
								pstmt_tDBOutput_3.setNull(9, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(9, out3.est_repondu4);
							}

							if (out3.est_repondu5 == null) {
								pstmt_tDBOutput_3.setNull(10, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(10, out3.est_repondu5);
							}

							if (out3.est_repondu6 == null) {
								pstmt_tDBOutput_3.setNull(11, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(11, out3.est_repondu6);
							}

							if (out3.est_repondu7 == null) {
								pstmt_tDBOutput_3.setNull(12, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(12, out3.est_repondu7);
							}

							if (out3.est_repondu8 == null) {
								pstmt_tDBOutput_3.setNull(13, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(13, out3.est_repondu8);
							}

							if (out3.est_repondu9 == null) {
								pstmt_tDBOutput_3.setNull(14, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(14, out3.est_repondu9);
							}

							if (out3.est_repondu10 == null) {
								pstmt_tDBOutput_3.setNull(15, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(15, out3.est_repondu10);
							}

							if (out3.est_repondu11 == null) {
								pstmt_tDBOutput_3.setNull(16, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(16, out3.est_repondu11);
							}

							if (out3.est_repondu12 == null) {
								pstmt_tDBOutput_3.setNull(17, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(17, out3.est_repondu12);
							}

							if (out3.est_repondu13 == null) {
								pstmt_tDBOutput_3.setNull(18, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(18, out3.est_repondu13);
							}

							if (out3.est_repondu14 == null) {
								pstmt_tDBOutput_3.setNull(19, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(19, out3.est_repondu14);
							}

							if (out3.est_repondu15 == null) {
								pstmt_tDBOutput_3.setNull(20, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(20, out3.est_repondu15);
							}

							if (out3.est_repondu16 == null) {
								pstmt_tDBOutput_3.setNull(21, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(21, out3.est_repondu16);
							}

							if (out3.est_repondu17 == null) {
								pstmt_tDBOutput_3.setNull(22, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(22, out3.est_repondu17);
							}

							if (out3.est_repondu18 == null) {
								pstmt_tDBOutput_3.setNull(23, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(23, out3.est_repondu18);
							}

							if (out3.est_repondu19 == null) {
								pstmt_tDBOutput_3.setNull(24, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(24, out3.est_repondu19);
							}

							if (out3.est_repondu20 == null) {
								pstmt_tDBOutput_3.setNull(25, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(25, out3.est_repondu20);
							}

							if (out3.est_repondu21 == null) {
								pstmt_tDBOutput_3.setNull(26, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(26, out3.est_repondu21);
							}

							if (out3.est_repondu22 == null) {
								pstmt_tDBOutput_3.setNull(27, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(27, out3.est_repondu22);
							}

							if (out3.est_repondu23 == null) {
								pstmt_tDBOutput_3.setNull(28, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(28, out3.est_repondu23);
							}

							if (out3.est_repondu24 == null) {
								pstmt_tDBOutput_3.setNull(29, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(29, out3.est_repondu24);
							}

							if (out3.est_repondu25 == null) {
								pstmt_tDBOutput_3.setNull(30, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(30, out3.est_repondu25);
							}

							if (out3.est_repondu26 == null) {
								pstmt_tDBOutput_3.setNull(31, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(31, out3.est_repondu26);
							}

							if (out3.est_repondu27 == null) {
								pstmt_tDBOutput_3.setNull(32, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(32, out3.est_repondu27);
							}

							if (out3.est_repondu28 == null) {
								pstmt_tDBOutput_3.setNull(33, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(33, out3.est_repondu28);
							}

							if (out3.est_repondu29 == null) {
								pstmt_tDBOutput_3.setNull(34, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(34, out3.est_repondu29);
							}

							if (out3.est_repondu30 == null) {
								pstmt_tDBOutput_3.setNull(35, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(35, out3.est_repondu30);
							}

							if (out3.reponse1 == null) {
								pstmt_tDBOutput_3.setNull(36, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(36, out3.reponse1);
							}

							if (out3.reponse2 == null) {
								pstmt_tDBOutput_3.setNull(37, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(37, out3.reponse2);
							}

							if (out3.reponse3 == null) {
								pstmt_tDBOutput_3.setNull(38, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(38, out3.reponse3);
							}

							if (out3.reponse4 == null) {
								pstmt_tDBOutput_3.setNull(39, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(39, out3.reponse4);
							}

							if (out3.reponse5 == null) {
								pstmt_tDBOutput_3.setNull(40, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(40, out3.reponse5);
							}

							if (out3.reponse6 == null) {
								pstmt_tDBOutput_3.setNull(41, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(41, out3.reponse6);
							}

							if (out3.reponse7 == null) {
								pstmt_tDBOutput_3.setNull(42, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(42, out3.reponse7);
							}

							if (out3.reponse8 == null) {
								pstmt_tDBOutput_3.setNull(43, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(43, out3.reponse8);
							}

							if (out3.reponse9 == null) {
								pstmt_tDBOutput_3.setNull(44, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(44, out3.reponse9);
							}

							if (out3.reponse10 == null) {
								pstmt_tDBOutput_3.setNull(45, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(45, out3.reponse10);
							}

							if (out3.reponse11 == null) {
								pstmt_tDBOutput_3.setNull(46, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(46, out3.reponse11);
							}

							if (out3.reponse12 == null) {
								pstmt_tDBOutput_3.setNull(47, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(47, out3.reponse12);
							}

							if (out3.reponse13 == null) {
								pstmt_tDBOutput_3.setNull(48, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(48, out3.reponse13);
							}

							if (out3.reponse14 == null) {
								pstmt_tDBOutput_3.setNull(49, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(49, out3.reponse14);
							}

							if (out3.reponse15 == null) {
								pstmt_tDBOutput_3.setNull(50, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(50, out3.reponse15);
							}

							if (out3.reponse16 == null) {
								pstmt_tDBOutput_3.setNull(51, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(51, out3.reponse16);
							}

							if (out3.reponse17 == null) {
								pstmt_tDBOutput_3.setNull(52, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(52, out3.reponse17);
							}

							if (out3.reponse18 == null) {
								pstmt_tDBOutput_3.setNull(53, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(53, out3.reponse18);
							}

							if (out3.reponse19 == null) {
								pstmt_tDBOutput_3.setNull(54, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(54, out3.reponse19);
							}

							if (out3.reponse20 == null) {
								pstmt_tDBOutput_3.setNull(55, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(55, out3.reponse20);
							}

							if (out3.reponse21 == null) {
								pstmt_tDBOutput_3.setNull(56, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(56, out3.reponse21);
							}

							if (out3.reponse22 == null) {
								pstmt_tDBOutput_3.setNull(57, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(57, out3.reponse22);
							}

							if (out3.reponse23 == null) {
								pstmt_tDBOutput_3.setNull(58, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(58, out3.reponse23);
							}

							if (out3.reponse24 == null) {
								pstmt_tDBOutput_3.setNull(59, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(59, out3.reponse24);
							}

							if (out3.reponse25 == null) {
								pstmt_tDBOutput_3.setNull(60, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(60, out3.reponse25);
							}

							if (out3.reponse26 == null) {
								pstmt_tDBOutput_3.setNull(61, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(61, out3.reponse26);
							}

							if (out3.reponse27 == null) {
								pstmt_tDBOutput_3.setNull(62, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(62, out3.reponse27);
							}

							if (out3.reponse28 == null) {
								pstmt_tDBOutput_3.setNull(63, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(63, out3.reponse28);
							}

							if (out3.reponse29 == null) {
								pstmt_tDBOutput_3.setNull(64, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(64, out3.reponse29);
							}

							if (out3.reponse30 == null) {
								pstmt_tDBOutput_3.setNull(65, java.sql.Types.INTEGER);
							} else {
								pstmt_tDBOutput_3.setInt(65, out3.reponse30);
							}

							if (out3.remarque1 == null) {
								pstmt_tDBOutput_3.setNull(66, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(66, out3.remarque1);
							}

							if (out3.remarque2 == null) {
								pstmt_tDBOutput_3.setNull(67, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(67, out3.remarque2);
							}

							if (out3.remarque3 == null) {
								pstmt_tDBOutput_3.setNull(68, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(68, out3.remarque3);
							}

							if (out3.remarque4 == null) {
								pstmt_tDBOutput_3.setNull(69, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(69, out3.remarque4);
							}

							if (out3.remarque5 == null) {
								pstmt_tDBOutput_3.setNull(70, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(70, out3.remarque5);
							}

							if (out3.remarque6 == null) {
								pstmt_tDBOutput_3.setNull(71, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(71, out3.remarque6);
							}

							if (out3.remarque7 == null) {
								pstmt_tDBOutput_3.setNull(72, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(72, out3.remarque7);
							}

							pstmt_tDBOutput_3.setBigDecimal(73, out3.note);

							pstmt_tDBOutput_3.setBigDecimal(74, out3.max_note);

							if (out3.filename == null) {
								pstmt_tDBOutput_3.setNull(75, java.sql.Types.VARCHAR);
							} else {
								pstmt_tDBOutput_3.setString(75, out3.filename);
							}

							if (out3.date_trt != null) {
								date_tDBOutput_3 = out3.date_trt.getTime();
								if (date_tDBOutput_3 < year1_tDBOutput_3 || date_tDBOutput_3 >= year10000_tDBOutput_3) {
									pstmt_tDBOutput_3.setString(76, "0000-00-00 00:00:00");
								} else {
									pstmt_tDBOutput_3.setTimestamp(76, new java.sql.Timestamp(date_tDBOutput_3));
								}
							} else {
								pstmt_tDBOutput_3.setNull(76, java.sql.Types.DATE);
							}

							pstmt_tDBOutput_3.addBatch();
							nb_line_tDBOutput_3++;

							batchSizeCounter_tDBOutput_3++;
							if (batchSize_tDBOutput_3 <= batchSizeCounter_tDBOutput_3) {
								try {
									int countSum_tDBOutput_3 = 0;
									for (int countEach_tDBOutput_3 : pstmt_tDBOutput_3.executeBatch()) {
										countSum_tDBOutput_3 += (countEach_tDBOutput_3 == java.sql.Statement.EXECUTE_FAILED
												? 0
												: 1);
									}
									rowsToCommitCount_tDBOutput_3 += countSum_tDBOutput_3;
									insertedCount_tDBOutput_3 += countSum_tDBOutput_3;
								} catch (java.sql.BatchUpdateException e) {
									globalMap.put("tDBOutput_3_ERROR_MESSAGE", e.getMessage());
									int countSum_tDBOutput_3 = 0;
									for (int countEach_tDBOutput_3 : e.getUpdateCounts()) {
										countSum_tDBOutput_3 += (countEach_tDBOutput_3 < 0 ? 0 : countEach_tDBOutput_3);
									}
									rowsToCommitCount_tDBOutput_3 += countSum_tDBOutput_3;
									insertedCount_tDBOutput_3 += countSum_tDBOutput_3;
									System.err.println(e.getMessage());
								}

								batchSizeCounter_tDBOutput_3 = 0;
							}
							commitCounter_tDBOutput_3++;

							if (commitEvery_tDBOutput_3 <= commitCounter_tDBOutput_3) {

								try {
									int countSum_tDBOutput_3 = 0;
									for (int countEach_tDBOutput_3 : pstmt_tDBOutput_3.executeBatch()) {
										countSum_tDBOutput_3 += (countEach_tDBOutput_3 < 0 ? 0 : 1);
									}
									rowsToCommitCount_tDBOutput_3 += countSum_tDBOutput_3;
									insertedCount_tDBOutput_3 += countSum_tDBOutput_3;
								} catch (java.sql.BatchUpdateException e) {
									globalMap.put("tDBOutput_3_ERROR_MESSAGE", e.getMessage());
									int countSum_tDBOutput_3 = 0;
									for (int countEach_tDBOutput_3 : e.getUpdateCounts()) {
										countSum_tDBOutput_3 += (countEach_tDBOutput_3 < 0 ? 0 : countEach_tDBOutput_3);
									}
									rowsToCommitCount_tDBOutput_3 += countSum_tDBOutput_3;
									insertedCount_tDBOutput_3 += countSum_tDBOutput_3;
									System.err.println(e.getMessage());

								}
								if (rowsToCommitCount_tDBOutput_3 != 0) {
								}
								conn_tDBOutput_3.commit();
								if (rowsToCommitCount_tDBOutput_3 != 0) {
									rowsToCommitCount_tDBOutput_3 = 0;
								}
								commitCounter_tDBOutput_3 = 0;

							}

							tos_count_tDBOutput_3++;

							/**
							 * [tDBOutput_3 main ] stop
							 */

							/**
							 * [tDBOutput_3 process_data_begin ] start
							 */

							currentComponent = "tDBOutput_3";

							/**
							 * [tDBOutput_3 process_data_begin ] stop
							 */

							/**
							 * [tDBOutput_3 process_data_end ] start
							 */

							currentComponent = "tDBOutput_3";

							/**
							 * [tDBOutput_3 process_data_end ] stop
							 */

						} // End of branch "out3"

						/**
						 * [tMap_7 process_data_end ] start
						 */

						currentComponent = "tMap_7";

						/**
						 * [tMap_7 process_data_end ] stop
						 */

						/**
						 * [tDBInput_6 process_data_end ] start
						 */

						currentComponent = "tDBInput_6";

						/**
						 * [tDBInput_6 process_data_end ] stop
						 */

						/**
						 * [tDBInput_6 end ] start
						 */

						currentComponent = "tDBInput_6";

					}
				} finally {
					if (rs_tDBInput_6 != null) {
						rs_tDBInput_6.close();
					}
					if (stmt_tDBInput_6 != null) {
						stmt_tDBInput_6.close();
					}
					if (conn_tDBInput_6 != null && !conn_tDBInput_6.isClosed()) {

						conn_tDBInput_6.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_6_NB_LINE", nb_line_tDBInput_6);

				ok_Hash.put("tDBInput_6", true);
				end_Hash.put("tDBInput_6", System.currentTimeMillis());

				/**
				 * [tDBInput_6 end ] stop
				 */

				/**
				 * [tMap_7 end ] start
				 */

				currentComponent = "tMap_7";

// ###############################
// # Lookup hashes releasing
				if (tHash_Lookup_row2 != null) {
					tHash_Lookup_row2.endGet();
				}
				globalMap.remove("tHash_Lookup_row2");

// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row10");
				}

				ok_Hash.put("tMap_7", true);
				end_Hash.put("tMap_7", System.currentTimeMillis());

				/**
				 * [tMap_7 end ] stop
				 */

				/**
				 * [tDBOutput_3 end ] start
				 */

				currentComponent = "tDBOutput_3";

				try {
					if (batchSizeCounter_tDBOutput_3 != 0) {
						int countSum_tDBOutput_3 = 0;

						for (int countEach_tDBOutput_3 : pstmt_tDBOutput_3.executeBatch()) {
							countSum_tDBOutput_3 += (countEach_tDBOutput_3 == java.sql.Statement.EXECUTE_FAILED ? 0
									: 1);
						}
						rowsToCommitCount_tDBOutput_3 += countSum_tDBOutput_3;

						insertedCount_tDBOutput_3 += countSum_tDBOutput_3;

					}

				} catch (java.sql.BatchUpdateException e) {
					globalMap.put(currentComponent + "_ERROR_MESSAGE", e.getMessage());

					int countSum_tDBOutput_3 = 0;
					for (int countEach_tDBOutput_3 : e.getUpdateCounts()) {
						countSum_tDBOutput_3 += (countEach_tDBOutput_3 < 0 ? 0 : countEach_tDBOutput_3);
					}
					rowsToCommitCount_tDBOutput_3 += countSum_tDBOutput_3;

					insertedCount_tDBOutput_3 += countSum_tDBOutput_3;

					System.err.println(e.getMessage());

				}
				batchSizeCounter_tDBOutput_3 = 0;

				if (pstmt_tDBOutput_3 != null) {

					pstmt_tDBOutput_3.close();
					resourceMap.remove("pstmt_tDBOutput_3");

				}
				resourceMap.put("statementClosed_tDBOutput_3", true);
				if (commitCounter_tDBOutput_3 > 0 && rowsToCommitCount_tDBOutput_3 != 0) {

				}
				conn_tDBOutput_3.commit();
				if (commitCounter_tDBOutput_3 > 0 && rowsToCommitCount_tDBOutput_3 != 0) {

					rowsToCommitCount_tDBOutput_3 = 0;
				}
				commitCounter_tDBOutput_3 = 0;

				conn_tDBOutput_3.close();

				resourceMap.put("finish_tDBOutput_3", true);

				nb_line_deleted_tDBOutput_3 = nb_line_deleted_tDBOutput_3 + deletedCount_tDBOutput_3;
				nb_line_update_tDBOutput_3 = nb_line_update_tDBOutput_3 + updatedCount_tDBOutput_3;
				nb_line_inserted_tDBOutput_3 = nb_line_inserted_tDBOutput_3 + insertedCount_tDBOutput_3;
				nb_line_rejected_tDBOutput_3 = nb_line_rejected_tDBOutput_3 + rejectedCount_tDBOutput_3;

				globalMap.put("tDBOutput_3_NB_LINE", nb_line_tDBOutput_3);
				globalMap.put("tDBOutput_3_NB_LINE_UPDATED", nb_line_update_tDBOutput_3);
				globalMap.put("tDBOutput_3_NB_LINE_INSERTED", nb_line_inserted_tDBOutput_3);
				globalMap.put("tDBOutput_3_NB_LINE_DELETED", nb_line_deleted_tDBOutput_3);
				globalMap.put("tDBOutput_3_NB_LINE_REJECTED", nb_line_rejected_tDBOutput_3);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out3");
				}

				ok_Hash.put("tDBOutput_3", true);
				end_Hash.put("tDBOutput_3", System.currentTimeMillis());

				/**
				 * [tDBOutput_3 end ] stop
				 */

			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tDBInput_6:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk4", 0, "ok");
			}

			tDBInput_2Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			// free memory for "tMap_7"
			globalMap.remove("tHash_Lookup_row2");

			try {

				/**
				 * [tDBInput_6 finally ] start
				 */

				currentComponent = "tDBInput_6";

				/**
				 * [tDBInput_6 finally ] stop
				 */

				/**
				 * [tMap_7 finally ] start
				 */

				currentComponent = "tMap_7";

				/**
				 * [tMap_7 finally ] stop
				 */

				/**
				 * [tDBOutput_3 finally ] start
				 */

				currentComponent = "tDBOutput_3";

				try {
					if (resourceMap.get("statementClosed_tDBOutput_3") == null) {
						java.sql.PreparedStatement pstmtToClose_tDBOutput_3 = null;
						if ((pstmtToClose_tDBOutput_3 = (java.sql.PreparedStatement) resourceMap
								.remove("pstmt_tDBOutput_3")) != null) {
							pstmtToClose_tDBOutput_3.close();
						}
					}
				} finally {
					if (resourceMap.get("finish_tDBOutput_3") == null) {
						java.sql.Connection ctn_tDBOutput_3 = null;
						if ((ctn_tDBOutput_3 = (java.sql.Connection) resourceMap.get("conn_tDBOutput_3")) != null) {
							try {
								ctn_tDBOutput_3.close();
							} catch (java.sql.SQLException sqlEx_tDBOutput_3) {
								String errorMessage_tDBOutput_3 = "failed to close the connection in tDBOutput_3 :"
										+ sqlEx_tDBOutput_3.getMessage();
								System.err.println(errorMessage_tDBOutput_3);
							}
						}
					}
				}

				/**
				 * [tDBOutput_3 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_6_SUBPROCESS_STATE", 1);
	}

	public static class copyOfout8Struct implements routines.system.IPersistableRow<copyOfout8Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public String num_reponse;

		public String getNum_reponse() {
			return this.num_reponse;
		}

		public Integer est_repondu;

		public Integer getEst_repondu() {
			return this.est_repondu;
		}

		public Integer reponse;

		public Integer getReponse() {
			return this.reponse;
		}

		public String remarque;

		public String getRemarque() {
			return this.remarque;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.num_reponse = readString(dis);

					this.est_repondu = readInteger(dis);

					this.reponse = readInteger(dis);

					this.remarque = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.num_reponse = readString(dis);

					this.est_repondu = readInteger(dis);

					this.reponse = readInteger(dis);

					this.remarque = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.num_reponse, dos);

				// Integer

				writeInteger(this.est_repondu, dos);

				// Integer

				writeInteger(this.reponse, dos);

				// String

				writeString(this.remarque, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.num_reponse, dos);

				// Integer

				writeInteger(this.est_repondu, dos);

				// Integer

				writeInteger(this.reponse, dos);

				// String

				writeString(this.remarque, dos);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",num_reponse=" + num_reponse);
			sb.append(",est_repondu=" + String.valueOf(est_repondu));
			sb.append(",reponse=" + String.valueOf(reponse));
			sb.append(",remarque=" + remarque);
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(copyOfout8Struct other) {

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

	public static class row13Struct implements routines.system.IPersistableRow<row13Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public String num_reponse;

		public String getNum_reponse() {
			return this.num_reponse;
		}

		public Integer est_repondu;

		public Integer getEst_repondu() {
			return this.est_repondu;
		}

		public Integer reponse;

		public Integer getReponse() {
			return this.reponse;
		}

		public String remarque;

		public String getRemarque() {
			return this.remarque;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.num_reponse = readString(dis);

					this.est_repondu = readInteger(dis);

					this.reponse = readInteger(dis);

					this.remarque = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.num_reponse = readString(dis);

					this.est_repondu = readInteger(dis);

					this.reponse = readInteger(dis);

					this.remarque = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.num_reponse, dos);

				// Integer

				writeInteger(this.est_repondu, dos);

				// Integer

				writeInteger(this.reponse, dos);

				// String

				writeString(this.remarque, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.num_reponse, dos);

				// Integer

				writeInteger(this.est_repondu, dos);

				// Integer

				writeInteger(this.reponse, dos);

				// String

				writeString(this.remarque, dos);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",num_reponse=" + num_reponse);
			sb.append(",est_repondu=" + String.valueOf(est_repondu));
			sb.append(",reponse=" + String.valueOf(reponse));
			sb.append(",remarque=" + remarque);
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row13Struct other) {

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

	public static class copyOfto_dwh2Struct implements routines.system.IPersistableRow<copyOfto_dwh2Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public String num_reponse;

		public String getNum_reponse() {
			return this.num_reponse;
		}

		public Integer est_repondu;

		public Integer getEst_repondu() {
			return this.est_repondu;
		}

		public Integer reponse;

		public Integer getReponse() {
			return this.reponse;
		}

		public String remarque;

		public String getRemarque() {
			return this.remarque;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.num_reponse = readString(dis);

					this.est_repondu = readInteger(dis);

					this.reponse = readInteger(dis);

					this.remarque = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.num_reponse = readString(dis);

					this.est_repondu = readInteger(dis);

					this.reponse = readInteger(dis);

					this.remarque = readString(dis);

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.num_reponse, dos);

				// Integer

				writeInteger(this.est_repondu, dos);

				// Integer

				writeInteger(this.reponse, dos);

				// String

				writeString(this.remarque, dos);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.num_reponse, dos);

				// Integer

				writeInteger(this.est_repondu, dos);

				// Integer

				writeInteger(this.reponse, dos);

				// String

				writeString(this.remarque, dos);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",num_reponse=" + num_reponse);
			sb.append(",est_repondu=" + String.valueOf(est_repondu));
			sb.append(",reponse=" + String.valueOf(reponse));
			sb.append(",remarque=" + remarque);
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(copyOfto_dwh2Struct other) {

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

	public static class row12Struct implements routines.system.IPersistableRow<row12Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public String reponse;

		public String getReponse() {
			return this.reponse;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.reponse = readString(dis);

					this.date_trt = readDate(dis);

					this.filename = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.reponse = readString(dis);

					this.date_trt = readDate(dis);

					this.filename = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.reponse, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.filename, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.reponse, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.filename, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",reponse=" + reponse);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append(",filename=" + filename);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row12Struct other) {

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

	public static class to_normalize3Struct implements routines.system.IPersistableRow<to_normalize3Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public String reponse;

		public String getReponse() {
			return this.reponse;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.reponse = readString(dis);

					this.date_trt = readDate(dis);

					this.filename = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.reponse = readString(dis);

					this.date_trt = readDate(dis);

					this.filename = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.reponse, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.filename, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// String

				writeString(this.reponse, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

				// String

				writeString(this.filename, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",reponse=" + reponse);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append(",filename=" + filename);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(to_normalize3Struct other) {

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

	public static class row11Struct implements routines.system.IPersistableRow<row11Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];

		public String reference_formation;

		public String getReference_formation() {
			return this.reference_formation;
		}

		public Integer ID_stagiaire;

		public Integer getID_stagiaire() {
			return this.ID_stagiaire;
		}

		public String mail_stagiaire;

		public String getMail_stagiaire() {
			return this.mail_stagiaire;
		}

		public Integer mail_relance;

		public Integer getMail_relance() {
			return this.mail_relance;
		}

		public Integer second_mail_relance;

		public Integer getSecond_mail_relance() {
			return this.second_mail_relance;
		}

		public Integer est_repondu1;

		public Integer getEst_repondu1() {
			return this.est_repondu1;
		}

		public Integer est_repondu2;

		public Integer getEst_repondu2() {
			return this.est_repondu2;
		}

		public Integer est_repondu3;

		public Integer getEst_repondu3() {
			return this.est_repondu3;
		}

		public Integer est_repondu4;

		public Integer getEst_repondu4() {
			return this.est_repondu4;
		}

		public Integer est_repondu5;

		public Integer getEst_repondu5() {
			return this.est_repondu5;
		}

		public Integer est_repondu6;

		public Integer getEst_repondu6() {
			return this.est_repondu6;
		}

		public Integer est_repondu7;

		public Integer getEst_repondu7() {
			return this.est_repondu7;
		}

		public Integer est_repondu8;

		public Integer getEst_repondu8() {
			return this.est_repondu8;
		}

		public Integer est_repondu9;

		public Integer getEst_repondu9() {
			return this.est_repondu9;
		}

		public Integer est_repondu10;

		public Integer getEst_repondu10() {
			return this.est_repondu10;
		}

		public Integer est_repondu11;

		public Integer getEst_repondu11() {
			return this.est_repondu11;
		}

		public Integer est_repondu12;

		public Integer getEst_repondu12() {
			return this.est_repondu12;
		}

		public Integer est_repondu13;

		public Integer getEst_repondu13() {
			return this.est_repondu13;
		}

		public Integer est_repondu14;

		public Integer getEst_repondu14() {
			return this.est_repondu14;
		}

		public Integer est_repondu15;

		public Integer getEst_repondu15() {
			return this.est_repondu15;
		}

		public Integer est_repondu16;

		public Integer getEst_repondu16() {
			return this.est_repondu16;
		}

		public Integer est_repondu17;

		public Integer getEst_repondu17() {
			return this.est_repondu17;
		}

		public Integer est_repondu18;

		public Integer getEst_repondu18() {
			return this.est_repondu18;
		}

		public Integer est_repondu19;

		public Integer getEst_repondu19() {
			return this.est_repondu19;
		}

		public Integer est_repondu20;

		public Integer getEst_repondu20() {
			return this.est_repondu20;
		}

		public Integer est_repondu21;

		public Integer getEst_repondu21() {
			return this.est_repondu21;
		}

		public Integer est_repondu22;

		public Integer getEst_repondu22() {
			return this.est_repondu22;
		}

		public Integer est_repondu23;

		public Integer getEst_repondu23() {
			return this.est_repondu23;
		}

		public Integer est_repondu24;

		public Integer getEst_repondu24() {
			return this.est_repondu24;
		}

		public Integer est_repondu25;

		public Integer getEst_repondu25() {
			return this.est_repondu25;
		}

		public Integer est_repondu26;

		public Integer getEst_repondu26() {
			return this.est_repondu26;
		}

		public Integer est_repondu27;

		public Integer getEst_repondu27() {
			return this.est_repondu27;
		}

		public Integer est_repondu28;

		public Integer getEst_repondu28() {
			return this.est_repondu28;
		}

		public Integer est_repondu29;

		public Integer getEst_repondu29() {
			return this.est_repondu29;
		}

		public Integer est_repondu30;

		public Integer getEst_repondu30() {
			return this.est_repondu30;
		}

		public Integer reponse1;

		public Integer getReponse1() {
			return this.reponse1;
		}

		public Integer reponse2;

		public Integer getReponse2() {
			return this.reponse2;
		}

		public Integer reponse3;

		public Integer getReponse3() {
			return this.reponse3;
		}

		public Integer reponse4;

		public Integer getReponse4() {
			return this.reponse4;
		}

		public Integer reponse5;

		public Integer getReponse5() {
			return this.reponse5;
		}

		public Integer reponse6;

		public Integer getReponse6() {
			return this.reponse6;
		}

		public Integer reponse7;

		public Integer getReponse7() {
			return this.reponse7;
		}

		public Integer reponse8;

		public Integer getReponse8() {
			return this.reponse8;
		}

		public Integer reponse9;

		public Integer getReponse9() {
			return this.reponse9;
		}

		public Integer reponse10;

		public Integer getReponse10() {
			return this.reponse10;
		}

		public Integer reponse11;

		public Integer getReponse11() {
			return this.reponse11;
		}

		public Integer reponse12;

		public Integer getReponse12() {
			return this.reponse12;
		}

		public Integer reponse13;

		public Integer getReponse13() {
			return this.reponse13;
		}

		public Integer reponse14;

		public Integer getReponse14() {
			return this.reponse14;
		}

		public Integer reponse15;

		public Integer getReponse15() {
			return this.reponse15;
		}

		public Integer reponse16;

		public Integer getReponse16() {
			return this.reponse16;
		}

		public Integer reponse17;

		public Integer getReponse17() {
			return this.reponse17;
		}

		public Integer reponse18;

		public Integer getReponse18() {
			return this.reponse18;
		}

		public Integer reponse19;

		public Integer getReponse19() {
			return this.reponse19;
		}

		public Integer reponse20;

		public Integer getReponse20() {
			return this.reponse20;
		}

		public Integer reponse21;

		public Integer getReponse21() {
			return this.reponse21;
		}

		public Integer reponse22;

		public Integer getReponse22() {
			return this.reponse22;
		}

		public Integer reponse23;

		public Integer getReponse23() {
			return this.reponse23;
		}

		public Integer reponse24;

		public Integer getReponse24() {
			return this.reponse24;
		}

		public Integer reponse25;

		public Integer getReponse25() {
			return this.reponse25;
		}

		public Integer reponse26;

		public Integer getReponse26() {
			return this.reponse26;
		}

		public Integer reponse27;

		public Integer getReponse27() {
			return this.reponse27;
		}

		public Integer reponse28;

		public Integer getReponse28() {
			return this.reponse28;
		}

		public Integer reponse29;

		public Integer getReponse29() {
			return this.reponse29;
		}

		public Integer reponse30;

		public Integer getReponse30() {
			return this.reponse30;
		}

		public String remarque1;

		public String getRemarque1() {
			return this.remarque1;
		}

		public String remarque2;

		public String getRemarque2() {
			return this.remarque2;
		}

		public String remarque3;

		public String getRemarque3() {
			return this.remarque3;
		}

		public String remarque4;

		public String getRemarque4() {
			return this.remarque4;
		}

		public String remarque5;

		public String getRemarque5() {
			return this.remarque5;
		}

		public String remarque6;

		public String getRemarque6() {
			return this.remarque6;
		}

		public String remarque7;

		public String getRemarque7() {
			return this.remarque7;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note;

		public BigDecimal getMax_note() {
			return this.max_note;
		}

		public String filename;

		public String getFilename() {
			return this.filename;
		}

		public java.util.Date date_trt;

		public java.util.Date getDate_trt() {
			return this.date_trt;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note = (BigDecimal) dis.readObject();

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_formation = readString(dis);

					this.ID_stagiaire = readInteger(dis);

					this.mail_stagiaire = readString(dis);

					this.mail_relance = readInteger(dis);

					this.second_mail_relance = readInteger(dis);

					this.est_repondu1 = readInteger(dis);

					this.est_repondu2 = readInteger(dis);

					this.est_repondu3 = readInteger(dis);

					this.est_repondu4 = readInteger(dis);

					this.est_repondu5 = readInteger(dis);

					this.est_repondu6 = readInteger(dis);

					this.est_repondu7 = readInteger(dis);

					this.est_repondu8 = readInteger(dis);

					this.est_repondu9 = readInteger(dis);

					this.est_repondu10 = readInteger(dis);

					this.est_repondu11 = readInteger(dis);

					this.est_repondu12 = readInteger(dis);

					this.est_repondu13 = readInteger(dis);

					this.est_repondu14 = readInteger(dis);

					this.est_repondu15 = readInteger(dis);

					this.est_repondu16 = readInteger(dis);

					this.est_repondu17 = readInteger(dis);

					this.est_repondu18 = readInteger(dis);

					this.est_repondu19 = readInteger(dis);

					this.est_repondu20 = readInteger(dis);

					this.est_repondu21 = readInteger(dis);

					this.est_repondu22 = readInteger(dis);

					this.est_repondu23 = readInteger(dis);

					this.est_repondu24 = readInteger(dis);

					this.est_repondu25 = readInteger(dis);

					this.est_repondu26 = readInteger(dis);

					this.est_repondu27 = readInteger(dis);

					this.est_repondu28 = readInteger(dis);

					this.est_repondu29 = readInteger(dis);

					this.est_repondu30 = readInteger(dis);

					this.reponse1 = readInteger(dis);

					this.reponse2 = readInteger(dis);

					this.reponse3 = readInteger(dis);

					this.reponse4 = readInteger(dis);

					this.reponse5 = readInteger(dis);

					this.reponse6 = readInteger(dis);

					this.reponse7 = readInteger(dis);

					this.reponse8 = readInteger(dis);

					this.reponse9 = readInteger(dis);

					this.reponse10 = readInteger(dis);

					this.reponse11 = readInteger(dis);

					this.reponse12 = readInteger(dis);

					this.reponse13 = readInteger(dis);

					this.reponse14 = readInteger(dis);

					this.reponse15 = readInteger(dis);

					this.reponse16 = readInteger(dis);

					this.reponse17 = readInteger(dis);

					this.reponse18 = readInteger(dis);

					this.reponse19 = readInteger(dis);

					this.reponse20 = readInteger(dis);

					this.reponse21 = readInteger(dis);

					this.reponse22 = readInteger(dis);

					this.reponse23 = readInteger(dis);

					this.reponse24 = readInteger(dis);

					this.reponse25 = readInteger(dis);

					this.reponse26 = readInteger(dis);

					this.reponse27 = readInteger(dis);

					this.reponse28 = readInteger(dis);

					this.reponse29 = readInteger(dis);

					this.reponse30 = readInteger(dis);

					this.remarque1 = readString(dis);

					this.remarque2 = readString(dis);

					this.remarque3 = readString(dis);

					this.remarque4 = readString(dis);

					this.remarque5 = readString(dis);

					this.remarque6 = readString(dis);

					this.remarque7 = readString(dis);

					this.note = (BigDecimal) dis.readObject();

					this.max_note = (BigDecimal) dis.readObject();

					this.filename = readString(dis);

					this.date_trt = readDate(dis);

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

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note);

				// String

				writeString(this.filename, dos);

				// java.util.Date

				writeDate(this.date_trt, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_formation, dos);

				// Integer

				writeInteger(this.ID_stagiaire, dos);

				// String

				writeString(this.mail_stagiaire, dos);

				// Integer

				writeInteger(this.mail_relance, dos);

				// Integer

				writeInteger(this.second_mail_relance, dos);

				// Integer

				writeInteger(this.est_repondu1, dos);

				// Integer

				writeInteger(this.est_repondu2, dos);

				// Integer

				writeInteger(this.est_repondu3, dos);

				// Integer

				writeInteger(this.est_repondu4, dos);

				// Integer

				writeInteger(this.est_repondu5, dos);

				// Integer

				writeInteger(this.est_repondu6, dos);

				// Integer

				writeInteger(this.est_repondu7, dos);

				// Integer

				writeInteger(this.est_repondu8, dos);

				// Integer

				writeInteger(this.est_repondu9, dos);

				// Integer

				writeInteger(this.est_repondu10, dos);

				// Integer

				writeInteger(this.est_repondu11, dos);

				// Integer

				writeInteger(this.est_repondu12, dos);

				// Integer

				writeInteger(this.est_repondu13, dos);

				// Integer

				writeInteger(this.est_repondu14, dos);

				// Integer

				writeInteger(this.est_repondu15, dos);

				// Integer

				writeInteger(this.est_repondu16, dos);

				// Integer

				writeInteger(this.est_repondu17, dos);

				// Integer

				writeInteger(this.est_repondu18, dos);

				// Integer

				writeInteger(this.est_repondu19, dos);

				// Integer

				writeInteger(this.est_repondu20, dos);

				// Integer

				writeInteger(this.est_repondu21, dos);

				// Integer

				writeInteger(this.est_repondu22, dos);

				// Integer

				writeInteger(this.est_repondu23, dos);

				// Integer

				writeInteger(this.est_repondu24, dos);

				// Integer

				writeInteger(this.est_repondu25, dos);

				// Integer

				writeInteger(this.est_repondu26, dos);

				// Integer

				writeInteger(this.est_repondu27, dos);

				// Integer

				writeInteger(this.est_repondu28, dos);

				// Integer

				writeInteger(this.est_repondu29, dos);

				// Integer

				writeInteger(this.est_repondu30, dos);

				// Integer

				writeInteger(this.reponse1, dos);

				// Integer

				writeInteger(this.reponse2, dos);

				// Integer

				writeInteger(this.reponse3, dos);

				// Integer

				writeInteger(this.reponse4, dos);

				// Integer

				writeInteger(this.reponse5, dos);

				// Integer

				writeInteger(this.reponse6, dos);

				// Integer

				writeInteger(this.reponse7, dos);

				// Integer

				writeInteger(this.reponse8, dos);

				// Integer

				writeInteger(this.reponse9, dos);

				// Integer

				writeInteger(this.reponse10, dos);

				// Integer

				writeInteger(this.reponse11, dos);

				// Integer

				writeInteger(this.reponse12, dos);

				// Integer

				writeInteger(this.reponse13, dos);

				// Integer

				writeInteger(this.reponse14, dos);

				// Integer

				writeInteger(this.reponse15, dos);

				// Integer

				writeInteger(this.reponse16, dos);

				// Integer

				writeInteger(this.reponse17, dos);

				// Integer

				writeInteger(this.reponse18, dos);

				// Integer

				writeInteger(this.reponse19, dos);

				// Integer

				writeInteger(this.reponse20, dos);

				// Integer

				writeInteger(this.reponse21, dos);

				// Integer

				writeInteger(this.reponse22, dos);

				// Integer

				writeInteger(this.reponse23, dos);

				// Integer

				writeInteger(this.reponse24, dos);

				// Integer

				writeInteger(this.reponse25, dos);

				// Integer

				writeInteger(this.reponse26, dos);

				// Integer

				writeInteger(this.reponse27, dos);

				// Integer

				writeInteger(this.reponse28, dos);

				// Integer

				writeInteger(this.reponse29, dos);

				// Integer

				writeInteger(this.reponse30, dos);

				// String

				writeString(this.remarque1, dos);

				// String

				writeString(this.remarque2, dos);

				// String

				writeString(this.remarque3, dos);

				// String

				writeString(this.remarque4, dos);

				// String

				writeString(this.remarque5, dos);

				// String

				writeString(this.remarque6, dos);

				// String

				writeString(this.remarque7, dos);

				// BigDecimal

				dos.writeObject(this.note);

				// BigDecimal

				dos.writeObject(this.max_note);

				// String

				writeString(this.filename, dos);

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
			sb.append("reference_formation=" + reference_formation);
			sb.append(",ID_stagiaire=" + String.valueOf(ID_stagiaire));
			sb.append(",mail_stagiaire=" + mail_stagiaire);
			sb.append(",mail_relance=" + String.valueOf(mail_relance));
			sb.append(",second_mail_relance=" + String.valueOf(second_mail_relance));
			sb.append(",est_repondu1=" + String.valueOf(est_repondu1));
			sb.append(",est_repondu2=" + String.valueOf(est_repondu2));
			sb.append(",est_repondu3=" + String.valueOf(est_repondu3));
			sb.append(",est_repondu4=" + String.valueOf(est_repondu4));
			sb.append(",est_repondu5=" + String.valueOf(est_repondu5));
			sb.append(",est_repondu6=" + String.valueOf(est_repondu6));
			sb.append(",est_repondu7=" + String.valueOf(est_repondu7));
			sb.append(",est_repondu8=" + String.valueOf(est_repondu8));
			sb.append(",est_repondu9=" + String.valueOf(est_repondu9));
			sb.append(",est_repondu10=" + String.valueOf(est_repondu10));
			sb.append(",est_repondu11=" + String.valueOf(est_repondu11));
			sb.append(",est_repondu12=" + String.valueOf(est_repondu12));
			sb.append(",est_repondu13=" + String.valueOf(est_repondu13));
			sb.append(",est_repondu14=" + String.valueOf(est_repondu14));
			sb.append(",est_repondu15=" + String.valueOf(est_repondu15));
			sb.append(",est_repondu16=" + String.valueOf(est_repondu16));
			sb.append(",est_repondu17=" + String.valueOf(est_repondu17));
			sb.append(",est_repondu18=" + String.valueOf(est_repondu18));
			sb.append(",est_repondu19=" + String.valueOf(est_repondu19));
			sb.append(",est_repondu20=" + String.valueOf(est_repondu20));
			sb.append(",est_repondu21=" + String.valueOf(est_repondu21));
			sb.append(",est_repondu22=" + String.valueOf(est_repondu22));
			sb.append(",est_repondu23=" + String.valueOf(est_repondu23));
			sb.append(",est_repondu24=" + String.valueOf(est_repondu24));
			sb.append(",est_repondu25=" + String.valueOf(est_repondu25));
			sb.append(",est_repondu26=" + String.valueOf(est_repondu26));
			sb.append(",est_repondu27=" + String.valueOf(est_repondu27));
			sb.append(",est_repondu28=" + String.valueOf(est_repondu28));
			sb.append(",est_repondu29=" + String.valueOf(est_repondu29));
			sb.append(",est_repondu30=" + String.valueOf(est_repondu30));
			sb.append(",reponse1=" + String.valueOf(reponse1));
			sb.append(",reponse2=" + String.valueOf(reponse2));
			sb.append(",reponse3=" + String.valueOf(reponse3));
			sb.append(",reponse4=" + String.valueOf(reponse4));
			sb.append(",reponse5=" + String.valueOf(reponse5));
			sb.append(",reponse6=" + String.valueOf(reponse6));
			sb.append(",reponse7=" + String.valueOf(reponse7));
			sb.append(",reponse8=" + String.valueOf(reponse8));
			sb.append(",reponse9=" + String.valueOf(reponse9));
			sb.append(",reponse10=" + String.valueOf(reponse10));
			sb.append(",reponse11=" + String.valueOf(reponse11));
			sb.append(",reponse12=" + String.valueOf(reponse12));
			sb.append(",reponse13=" + String.valueOf(reponse13));
			sb.append(",reponse14=" + String.valueOf(reponse14));
			sb.append(",reponse15=" + String.valueOf(reponse15));
			sb.append(",reponse16=" + String.valueOf(reponse16));
			sb.append(",reponse17=" + String.valueOf(reponse17));
			sb.append(",reponse18=" + String.valueOf(reponse18));
			sb.append(",reponse19=" + String.valueOf(reponse19));
			sb.append(",reponse20=" + String.valueOf(reponse20));
			sb.append(",reponse21=" + String.valueOf(reponse21));
			sb.append(",reponse22=" + String.valueOf(reponse22));
			sb.append(",reponse23=" + String.valueOf(reponse23));
			sb.append(",reponse24=" + String.valueOf(reponse24));
			sb.append(",reponse25=" + String.valueOf(reponse25));
			sb.append(",reponse26=" + String.valueOf(reponse26));
			sb.append(",reponse27=" + String.valueOf(reponse27));
			sb.append(",reponse28=" + String.valueOf(reponse28));
			sb.append(",reponse29=" + String.valueOf(reponse29));
			sb.append(",reponse30=" + String.valueOf(reponse30));
			sb.append(",remarque1=" + remarque1);
			sb.append(",remarque2=" + remarque2);
			sb.append(",remarque3=" + remarque3);
			sb.append(",remarque4=" + remarque4);
			sb.append(",remarque5=" + remarque5);
			sb.append(",remarque6=" + remarque6);
			sb.append(",remarque7=" + remarque7);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note=" + String.valueOf(max_note));
			sb.append(",filename=" + filename);
			sb.append(",date_trt=" + String.valueOf(date_trt));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row11Struct other) {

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

	public void tDBInput_2Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_2_SUBPROCESS_STATE", 0);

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

				row11Struct row11 = new row11Struct();
				to_normalize3Struct to_normalize3 = new to_normalize3Struct();
				row12Struct row12 = new row12Struct();
				copyOfto_dwh2Struct copyOfto_dwh2 = new copyOfto_dwh2Struct();
				row13Struct row13 = new row13Struct();
				copyOfout8Struct copyOfout8 = new copyOfout8Struct();

				/**
				 * [tDBOutput_5 begin ] start
				 */

				ok_Hash.put("tDBOutput_5", false);
				start_Hash.put("tDBOutput_5", System.currentTimeMillis());

				currentComponent = "tDBOutput_5";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "copyOfout8");
				}

				int tos_count_tDBOutput_5 = 0;

				int nb_line_tDBOutput_5 = 0;
				int nb_line_update_tDBOutput_5 = 0;
				int nb_line_inserted_tDBOutput_5 = 0;
				int nb_line_deleted_tDBOutput_5 = 0;
				int nb_line_rejected_tDBOutput_5 = 0;

				int deletedCount_tDBOutput_5 = 0;
				int updatedCount_tDBOutput_5 = 0;
				int insertedCount_tDBOutput_5 = 0;
				int rowsToCommitCount_tDBOutput_5 = 0;
				int rejectedCount_tDBOutput_5 = 0;

				String tableName_tDBOutput_5 = "f_formations_norm";
				boolean whetherReject_tDBOutput_5 = false;

				java.util.Calendar calendar_tDBOutput_5 = java.util.Calendar.getInstance();
				calendar_tDBOutput_5.set(1, 0, 1, 0, 0, 0);
				long year1_tDBOutput_5 = calendar_tDBOutput_5.getTime().getTime();
				calendar_tDBOutput_5.set(10000, 0, 1, 0, 0, 0);
				long year10000_tDBOutput_5 = calendar_tDBOutput_5.getTime().getTime();
				long date_tDBOutput_5;

				java.sql.Connection conn_tDBOutput_5 = null;

				String properties_tDBOutput_5 = context.MYSQL_DWH_AdditionalParams;
				if (properties_tDBOutput_5 == null || properties_tDBOutput_5.trim().length() == 0) {
					properties_tDBOutput_5 = "rewriteBatchedStatements=true&allowLoadLocalInfile=true";
				} else {
					if (!properties_tDBOutput_5.contains("rewriteBatchedStatements=")) {
						properties_tDBOutput_5 += "&rewriteBatchedStatements=true";
					}

					if (!properties_tDBOutput_5.contains("allowLoadLocalInfile=")) {
						properties_tDBOutput_5 += "&allowLoadLocalInfile=true";
					}
				}

				String url_tDBOutput_5 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_develop + "?"
						+ properties_tDBOutput_5;

				String driverClass_tDBOutput_5 = "com.mysql.cj.jdbc.Driver";

				String dbUser_tDBOutput_5 = root;

				final String decryptedPassword_tDBOutput_5 = root;

				String dbPwd_tDBOutput_5 = decryptedPassword_tDBOutput_5;
				java.lang.Class.forName(driverClass_tDBOutput_5);

				conn_tDBOutput_5 = java.sql.DriverManager.getConnection(url_tDBOutput_5, dbUser_tDBOutput_5,
						dbPwd_tDBOutput_5);

				resourceMap.put("conn_tDBOutput_5", conn_tDBOutput_5);
				conn_tDBOutput_5.setAutoCommit(false);
				int commitEvery_tDBOutput_5 = 10000;
				int commitCounter_tDBOutput_5 = 0;

				int count_tDBOutput_5 = 0;

				java.sql.DatabaseMetaData dbMetaData_tDBOutput_5 = conn_tDBOutput_5.getMetaData();
				java.sql.ResultSet rsTable_tDBOutput_5 = dbMetaData_tDBOutput_5.getTables(ods_develop, null, null,
						new String[] { "TABLE" });
				boolean whetherExist_tDBOutput_5 = false;
				while (rsTable_tDBOutput_5.next()) {
					String table_tDBOutput_5 = rsTable_tDBOutput_5.getString("TABLE_NAME");
					if (table_tDBOutput_5.equalsIgnoreCase("f_formations_norm")) {
						whetherExist_tDBOutput_5 = true;
						break;
					}
				}
				if (whetherExist_tDBOutput_5) {
					try (java.sql.Statement stmtDrop_tDBOutput_5 = conn_tDBOutput_5.createStatement()) {
						stmtDrop_tDBOutput_5.execute("DROP TABLE `" + tableName_tDBOutput_5 + "`");
					}
				}
				try (java.sql.Statement stmtCreate_tDBOutput_5 = conn_tDBOutput_5.createStatement()) {
					stmtCreate_tDBOutput_5.execute("CREATE TABLE `" + tableName_tDBOutput_5
							+ "`(`reference_formation` VARCHAR(255)  ,`ID_stagiaire` INT(100)  ,`mail_stagiaire` VARCHAR(255)  ,`mail_relance` INT(1)  ,`second_mail_relance` INT(1)  ,`num_reponse` VARCHAR(255)  ,`est_repondu` INT(255)  ,`reponse` INT(0)  ,`remarque` VARCHAR(255)  ,`filename` VARCHAR(100)  ,`date_trt` DATETIME )");
				}

				String insert_tDBOutput_5 = "INSERT INTO `" + "f_formations_norm"
						+ "` (`reference_formation`,`ID_stagiaire`,`mail_stagiaire`,`mail_relance`,`second_mail_relance`,`num_reponse`,`est_repondu`,`reponse`,`remarque`,`filename`,`date_trt`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
				int batchSize_tDBOutput_5 = 100;
				int batchSizeCounter_tDBOutput_5 = 0;

				java.sql.PreparedStatement pstmt_tDBOutput_5 = conn_tDBOutput_5.prepareStatement(insert_tDBOutput_5);
				resourceMap.put("pstmt_tDBOutput_5", pstmt_tDBOutput_5);

				/**
				 * [tDBOutput_5 begin ] stop
				 */

				/**
				 * [tMap_12 begin ] start
				 */

				ok_Hash.put("tMap_12", false);
				start_Hash.put("tMap_12", System.currentTimeMillis());

				currentComponent = "tMap_12";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row13");
				}

				int tos_count_tMap_12 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_12__Struct {
				}
				Var__tMap_12__Struct Var__tMap_12 = new Var__tMap_12__Struct();
// ###############################

// ###############################
// # Outputs initialization
				copyOfout8Struct copyOfout8_tmp = new copyOfout8Struct();
// ###############################

				/**
				 * [tMap_12 begin ] stop
				 */

				/**
				 * [tFilterRow_3 begin ] start
				 */

				ok_Hash.put("tFilterRow_3", false);
				start_Hash.put("tFilterRow_3", System.currentTimeMillis());

				currentComponent = "tFilterRow_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "copyOfto_dwh2");
				}

				int tos_count_tFilterRow_3 = 0;

				int nb_line_tFilterRow_3 = 0;
				int nb_line_ok_tFilterRow_3 = 0;
				int nb_line_reject_tFilterRow_3 = 0;

				class Operator_tFilterRow_3 {
					private String sErrorMsg = "";
					private boolean bMatchFlag = true;
					private String sUnionFlag = "&&";

					public Operator_tFilterRow_3(String unionFlag) {
						sUnionFlag = unionFlag;
						bMatchFlag = "||".equals(unionFlag) ? false : true;
					}

					public String getErrorMsg() {
						if (sErrorMsg != null && sErrorMsg.length() > 1)
							return sErrorMsg.substring(1);
						else
							return null;
					}

					public boolean getMatchFlag() {
						return bMatchFlag;
					}

					public void matches(boolean partMatched, String reason) {
						// no need to care about the next judgement
						if ("||".equals(sUnionFlag) && bMatchFlag) {
							return;
						}

						if (!partMatched) {
							sErrorMsg += "|" + reason;
						}

						if ("||".equals(sUnionFlag))
							bMatchFlag = bMatchFlag || partMatched;
						else
							bMatchFlag = bMatchFlag && partMatched;
					}
				}

				/**
				 * [tFilterRow_3 begin ] stop
				 */

				/**
				 * [tMap_11 begin ] start
				 */

				ok_Hash.put("tMap_11", false);
				start_Hash.put("tMap_11", System.currentTimeMillis());

				currentComponent = "tMap_11";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row12");
				}

				int tos_count_tMap_11 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_11__Struct {
				}
				Var__tMap_11__Struct Var__tMap_11 = new Var__tMap_11__Struct();
// ###############################

// ###############################
// # Outputs initialization
				copyOfto_dwh2Struct copyOfto_dwh2_tmp = new copyOfto_dwh2Struct();
// ###############################

				/**
				 * [tMap_11 begin ] stop
				 */

				/**
				 * [tNormalize_3 begin ] start
				 */

				ok_Hash.put("tNormalize_3", false);
				start_Hash.put("tNormalize_3", System.currentTimeMillis());

				currentComponent = "tNormalize_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "to_normalize3");
				}

				int tos_count_tNormalize_3 = 0;

				int lastNoEmptyIndex_tNormalize_3 = 0;
				int nb_line_tNormalize_3 = 0;
				String tmp_tNormalize_3 = null;
				StringBuilder currentRecord_tNormalize_3 = null;
				String[] normalizeRecord_tNormalize_3 = null;
				java.util.Set<String> recordSet_tNormalize_3 = new java.util.HashSet<String>();

				if (((String) "µ").length() == 0) {
					throw new IllegalArgumentException("Field Separator must be assigned a char.");
				}

				/**
				 * [tNormalize_3 begin ] stop
				 */

				/**
				 * [tMap_10 begin ] start
				 */

				ok_Hash.put("tMap_10", false);
				start_Hash.put("tMap_10", System.currentTimeMillis());

				currentComponent = "tMap_10";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row11");
				}

				int tos_count_tMap_10 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_10__Struct {
				}
				Var__tMap_10__Struct Var__tMap_10 = new Var__tMap_10__Struct();
// ###############################

// ###############################
// # Outputs initialization
				to_normalize3Struct to_normalize3_tmp = new to_normalize3Struct();
// ###############################

				/**
				 * [tMap_10 begin ] stop
				 */

				/**
				 * [tDBInput_2 begin ] start
				 */

				ok_Hash.put("tDBInput_2", false);
				start_Hash.put("tDBInput_2", System.currentTimeMillis());

				currentComponent = "tDBInput_2";

				int tos_count_tDBInput_2 = 0;

				java.util.Calendar calendar_tDBInput_2 = java.util.Calendar.getInstance();
				calendar_tDBInput_2.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_2 = calendar_tDBInput_2.getTime();
				int nb_line_tDBInput_2 = 0;
				java.sql.Connection conn_tDBInput_2 = null;
				String driverClass_tDBInput_2 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_2 = java.lang.Class.forName(driverClass_tDBInput_2);
				String dbUser_tDBInput_2 = root;

				final String decryptedPassword_tDBInput_2 = root;

				String dbPwd_tDBInput_2 = decryptedPassword_tDBInput_2;

				String properties_tDBInput_2 = context.MYSQL_DWH_AdditionalParams;
				if (properties_tDBInput_2 == null || properties_tDBInput_2.trim().length() == 0) {
					properties_tDBInput_2 = "";
				}
				String url_tDBInput_2 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_develop + "?"
						+ properties_tDBInput_2;

				conn_tDBInput_2 = java.sql.DriverManager.getConnection(url_tDBInput_2, dbUser_tDBInput_2,
						dbPwd_tDBInput_2);

				java.sql.Statement stmt_tDBInput_2 = conn_tDBInput_2.createStatement();

				String dbquery_tDBInput_2 = "SELECT * FROM f_formations";

				globalMap.put("tDBInput_2_QUERY", dbquery_tDBInput_2);
				java.sql.ResultSet rs_tDBInput_2 = null;

				try {
					rs_tDBInput_2 = stmt_tDBInput_2.executeQuery(dbquery_tDBInput_2);
					java.sql.ResultSetMetaData rsmd_tDBInput_2 = rs_tDBInput_2.getMetaData();
					int colQtyInRs_tDBInput_2 = rsmd_tDBInput_2.getColumnCount();

					String tmpContent_tDBInput_2 = null;

					while (rs_tDBInput_2.next()) {
						nb_line_tDBInput_2++;

						if (colQtyInRs_tDBInput_2 < 1) {
							row11.reference_formation = null;
						} else {

							row11.reference_formation = routines.system.JDBCUtil.getString(rs_tDBInput_2, 1, false);
						}
						if (colQtyInRs_tDBInput_2 < 2) {
							row11.ID_stagiaire = null;
						} else {

							row11.ID_stagiaire = rs_tDBInput_2.getInt(2);
							if (rs_tDBInput_2.wasNull()) {
								row11.ID_stagiaire = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 3) {
							row11.mail_stagiaire = null;
						} else {

							row11.mail_stagiaire = routines.system.JDBCUtil.getString(rs_tDBInput_2, 3, false);
						}
						if (colQtyInRs_tDBInput_2 < 4) {
							row11.mail_relance = null;
						} else {

							row11.mail_relance = rs_tDBInput_2.getInt(4);
							if (rs_tDBInput_2.wasNull()) {
								row11.mail_relance = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 5) {
							row11.second_mail_relance = null;
						} else {

							row11.second_mail_relance = rs_tDBInput_2.getInt(5);
							if (rs_tDBInput_2.wasNull()) {
								row11.second_mail_relance = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 6) {
							row11.est_repondu1 = null;
						} else {

							row11.est_repondu1 = rs_tDBInput_2.getInt(6);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu1 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 7) {
							row11.est_repondu2 = null;
						} else {

							row11.est_repondu2 = rs_tDBInput_2.getInt(7);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu2 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 8) {
							row11.est_repondu3 = null;
						} else {

							row11.est_repondu3 = rs_tDBInput_2.getInt(8);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu3 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 9) {
							row11.est_repondu4 = null;
						} else {

							row11.est_repondu4 = rs_tDBInput_2.getInt(9);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu4 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 10) {
							row11.est_repondu5 = null;
						} else {

							row11.est_repondu5 = rs_tDBInput_2.getInt(10);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu5 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 11) {
							row11.est_repondu6 = null;
						} else {

							row11.est_repondu6 = rs_tDBInput_2.getInt(11);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu6 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 12) {
							row11.est_repondu7 = null;
						} else {

							row11.est_repondu7 = rs_tDBInput_2.getInt(12);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu7 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 13) {
							row11.est_repondu8 = null;
						} else {

							row11.est_repondu8 = rs_tDBInput_2.getInt(13);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu8 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 14) {
							row11.est_repondu9 = null;
						} else {

							row11.est_repondu9 = rs_tDBInput_2.getInt(14);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu9 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 15) {
							row11.est_repondu10 = null;
						} else {

							row11.est_repondu10 = rs_tDBInput_2.getInt(15);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu10 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 16) {
							row11.est_repondu11 = null;
						} else {

							row11.est_repondu11 = rs_tDBInput_2.getInt(16);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu11 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 17) {
							row11.est_repondu12 = null;
						} else {

							row11.est_repondu12 = rs_tDBInput_2.getInt(17);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu12 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 18) {
							row11.est_repondu13 = null;
						} else {

							row11.est_repondu13 = rs_tDBInput_2.getInt(18);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu13 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 19) {
							row11.est_repondu14 = null;
						} else {

							row11.est_repondu14 = rs_tDBInput_2.getInt(19);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu14 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 20) {
							row11.est_repondu15 = null;
						} else {

							row11.est_repondu15 = rs_tDBInput_2.getInt(20);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu15 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 21) {
							row11.est_repondu16 = null;
						} else {

							row11.est_repondu16 = rs_tDBInput_2.getInt(21);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu16 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 22) {
							row11.est_repondu17 = null;
						} else {

							row11.est_repondu17 = rs_tDBInput_2.getInt(22);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu17 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 23) {
							row11.est_repondu18 = null;
						} else {

							row11.est_repondu18 = rs_tDBInput_2.getInt(23);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu18 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 24) {
							row11.est_repondu19 = null;
						} else {

							row11.est_repondu19 = rs_tDBInput_2.getInt(24);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu19 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 25) {
							row11.est_repondu20 = null;
						} else {

							row11.est_repondu20 = rs_tDBInput_2.getInt(25);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu20 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 26) {
							row11.est_repondu21 = null;
						} else {

							row11.est_repondu21 = rs_tDBInput_2.getInt(26);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu21 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 27) {
							row11.est_repondu22 = null;
						} else {

							row11.est_repondu22 = rs_tDBInput_2.getInt(27);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu22 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 28) {
							row11.est_repondu23 = null;
						} else {

							row11.est_repondu23 = rs_tDBInput_2.getInt(28);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu23 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 29) {
							row11.est_repondu24 = null;
						} else {

							row11.est_repondu24 = rs_tDBInput_2.getInt(29);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu24 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 30) {
							row11.est_repondu25 = null;
						} else {

							row11.est_repondu25 = rs_tDBInput_2.getInt(30);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu25 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 31) {
							row11.est_repondu26 = null;
						} else {

							row11.est_repondu26 = rs_tDBInput_2.getInt(31);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu26 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 32) {
							row11.est_repondu27 = null;
						} else {

							row11.est_repondu27 = rs_tDBInput_2.getInt(32);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu27 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 33) {
							row11.est_repondu28 = null;
						} else {

							row11.est_repondu28 = rs_tDBInput_2.getInt(33);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu28 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 34) {
							row11.est_repondu29 = null;
						} else {

							row11.est_repondu29 = rs_tDBInput_2.getInt(34);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu29 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 35) {
							row11.est_repondu30 = null;
						} else {

							row11.est_repondu30 = rs_tDBInput_2.getInt(35);
							if (rs_tDBInput_2.wasNull()) {
								row11.est_repondu30 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 36) {
							row11.reponse1 = null;
						} else {

							row11.reponse1 = rs_tDBInput_2.getInt(36);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse1 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 37) {
							row11.reponse2 = null;
						} else {

							row11.reponse2 = rs_tDBInput_2.getInt(37);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse2 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 38) {
							row11.reponse3 = null;
						} else {

							row11.reponse3 = rs_tDBInput_2.getInt(38);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse3 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 39) {
							row11.reponse4 = null;
						} else {

							row11.reponse4 = rs_tDBInput_2.getInt(39);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse4 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 40) {
							row11.reponse5 = null;
						} else {

							row11.reponse5 = rs_tDBInput_2.getInt(40);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse5 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 41) {
							row11.reponse6 = null;
						} else {

							row11.reponse6 = rs_tDBInput_2.getInt(41);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse6 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 42) {
							row11.reponse7 = null;
						} else {

							row11.reponse7 = rs_tDBInput_2.getInt(42);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse7 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 43) {
							row11.reponse8 = null;
						} else {

							row11.reponse8 = rs_tDBInput_2.getInt(43);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse8 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 44) {
							row11.reponse9 = null;
						} else {

							row11.reponse9 = rs_tDBInput_2.getInt(44);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse9 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 45) {
							row11.reponse10 = null;
						} else {

							row11.reponse10 = rs_tDBInput_2.getInt(45);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse10 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 46) {
							row11.reponse11 = null;
						} else {

							row11.reponse11 = rs_tDBInput_2.getInt(46);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse11 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 47) {
							row11.reponse12 = null;
						} else {

							row11.reponse12 = rs_tDBInput_2.getInt(47);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse12 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 48) {
							row11.reponse13 = null;
						} else {

							row11.reponse13 = rs_tDBInput_2.getInt(48);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse13 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 49) {
							row11.reponse14 = null;
						} else {

							row11.reponse14 = rs_tDBInput_2.getInt(49);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse14 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 50) {
							row11.reponse15 = null;
						} else {

							row11.reponse15 = rs_tDBInput_2.getInt(50);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse15 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 51) {
							row11.reponse16 = null;
						} else {

							row11.reponse16 = rs_tDBInput_2.getInt(51);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse16 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 52) {
							row11.reponse17 = null;
						} else {

							row11.reponse17 = rs_tDBInput_2.getInt(52);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse17 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 53) {
							row11.reponse18 = null;
						} else {

							row11.reponse18 = rs_tDBInput_2.getInt(53);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse18 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 54) {
							row11.reponse19 = null;
						} else {

							row11.reponse19 = rs_tDBInput_2.getInt(54);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse19 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 55) {
							row11.reponse20 = null;
						} else {

							row11.reponse20 = rs_tDBInput_2.getInt(55);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse20 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 56) {
							row11.reponse21 = null;
						} else {

							row11.reponse21 = rs_tDBInput_2.getInt(56);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse21 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 57) {
							row11.reponse22 = null;
						} else {

							row11.reponse22 = rs_tDBInput_2.getInt(57);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse22 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 58) {
							row11.reponse23 = null;
						} else {

							row11.reponse23 = rs_tDBInput_2.getInt(58);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse23 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 59) {
							row11.reponse24 = null;
						} else {

							row11.reponse24 = rs_tDBInput_2.getInt(59);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse24 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 60) {
							row11.reponse25 = null;
						} else {

							row11.reponse25 = rs_tDBInput_2.getInt(60);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse25 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 61) {
							row11.reponse26 = null;
						} else {

							row11.reponse26 = rs_tDBInput_2.getInt(61);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse26 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 62) {
							row11.reponse27 = null;
						} else {

							row11.reponse27 = rs_tDBInput_2.getInt(62);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse27 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 63) {
							row11.reponse28 = null;
						} else {

							row11.reponse28 = rs_tDBInput_2.getInt(63);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse28 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 64) {
							row11.reponse29 = null;
						} else {

							row11.reponse29 = rs_tDBInput_2.getInt(64);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse29 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 65) {
							row11.reponse30 = null;
						} else {

							row11.reponse30 = rs_tDBInput_2.getInt(65);
							if (rs_tDBInput_2.wasNull()) {
								row11.reponse30 = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 66) {
							row11.remarque1 = null;
						} else {

							row11.remarque1 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 66, false);
						}
						if (colQtyInRs_tDBInput_2 < 67) {
							row11.remarque2 = null;
						} else {

							row11.remarque2 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 67, false);
						}
						if (colQtyInRs_tDBInput_2 < 68) {
							row11.remarque3 = null;
						} else {

							row11.remarque3 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 68, false);
						}
						if (colQtyInRs_tDBInput_2 < 69) {
							row11.remarque4 = null;
						} else {

							row11.remarque4 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 69, false);
						}
						if (colQtyInRs_tDBInput_2 < 70) {
							row11.remarque5 = null;
						} else {

							row11.remarque5 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 70, false);
						}
						if (colQtyInRs_tDBInput_2 < 71) {
							row11.remarque6 = null;
						} else {

							row11.remarque6 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 71, false);
						}
						if (colQtyInRs_tDBInput_2 < 72) {
							row11.remarque7 = null;
						} else {

							row11.remarque7 = routines.system.JDBCUtil.getString(rs_tDBInput_2, 72, false);
						}
						if (colQtyInRs_tDBInput_2 < 73) {
							row11.note = null;
						} else {

							row11.note = rs_tDBInput_2.getBigDecimal(73);
							if (rs_tDBInput_2.wasNull()) {
								row11.note = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 74) {
							row11.max_note = null;
						} else {

							row11.max_note = rs_tDBInput_2.getBigDecimal(74);
							if (rs_tDBInput_2.wasNull()) {
								row11.max_note = null;
							}
						}
						if (colQtyInRs_tDBInput_2 < 75) {
							row11.filename = null;
						} else {

							row11.filename = routines.system.JDBCUtil.getString(rs_tDBInput_2, 75, false);
						}
						if (colQtyInRs_tDBInput_2 < 76) {
							row11.date_trt = null;
						} else {

							if (rs_tDBInput_2.getString(76) != null) {
								String dateString_tDBInput_2 = rs_tDBInput_2.getString(76);
								if (!("0000-00-00").equals(dateString_tDBInput_2)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_2)) {
									row11.date_trt = rs_tDBInput_2.getTimestamp(76);
								} else {
									row11.date_trt = (java.util.Date) year0_tDBInput_2.clone();
								}
							} else {
								row11.date_trt = null;
							}
						}

						/**
						 * [tDBInput_2 begin ] stop
						 */

						/**
						 * [tDBInput_2 main ] start
						 */

						currentComponent = "tDBInput_2";

						tos_count_tDBInput_2++;

						/**
						 * [tDBInput_2 main ] stop
						 */

						/**
						 * [tDBInput_2 process_data_begin ] start
						 */

						currentComponent = "tDBInput_2";

						/**
						 * [tDBInput_2 process_data_begin ] stop
						 */

						/**
						 * [tMap_10 main ] start
						 */

						currentComponent = "tMap_10";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row11"

							);
						}

						boolean hasCasePrimitiveKeyWithNull_tMap_10 = false;

						// ###############################
						// # Input tables (lookups)
						boolean rejectedInnerJoin_tMap_10 = false;
						boolean mainRowRejected_tMap_10 = false;

						// ###############################
						{ // start of Var scope

							// ###############################
							// # Vars tables

							Var__tMap_10__Struct Var = Var__tMap_10;// ###############################
							// ###############################
							// # Output tables

							to_normalize3 = null;

// # Output table : 'to_normalize3'
							to_normalize3_tmp.reference_formation = row11.reference_formation;
							to_normalize3_tmp.ID_stagiaire = row11.ID_stagiaire;
							to_normalize3_tmp.mail_stagiaire = row11.mail_stagiaire;
							to_normalize3_tmp.mail_relance = row11.mail_relance;
							to_normalize3_tmp.second_mail_relance = row11.second_mail_relance;
							to_normalize3_tmp.reponse = String.valueOf(row11.filename).equalsIgnoreCase("chaud")
									? String.join("µ",
											"reponse1_chaud$"
													+ (Relational.ISNULL(row11.est_repondu1) ? 0 : row11.est_repondu1)
													+ "$" + (Relational.ISNULL(row11.reponse1) ? -1 : row11.reponse1),
											"reponse2_chaud$"
													+ (Relational.ISNULL(row11.est_repondu2) ? 0 : row11.est_repondu2)
													+ "$" + (Relational.ISNULL(row11.reponse2) ? -1 : row11.reponse2),
											"reponse3_chaud$"
													+ (Relational.ISNULL(row11.est_repondu3) ? 0 : row11.est_repondu3)
													+ "$" + (Relational.ISNULL(row11.reponse3) ? -1 : row11.reponse3),
											"reponse4_chaud$"
													+ (Relational.ISNULL(row11.est_repondu4) ? 0 : row11.est_repondu4)
													+ "$" + (Relational.ISNULL(row11.reponse4) ? -1 : row11.reponse4),
											"reponse5_chaud$"
													+ (Relational.ISNULL(row11.est_repondu5) ? 0 : row11.est_repondu5)
													+ "$" + (Relational.ISNULL(row11.reponse5) ? -1 : row11.reponse5),
											"reponse6_chaud$"
													+ (Relational.ISNULL(row11.est_repondu6) ? 0 : row11.est_repondu6)
													+ "$" + (Relational.ISNULL(row11.reponse6) ? -1 : row11.reponse6),
											"reponse7_chaud$"
													+ (Relational.ISNULL(row11.est_repondu7) ? 0 : row11.est_repondu7)
													+ "$" + (Relational.ISNULL(row11.reponse7) ? -1 : row11.reponse7),
											"reponse8_chaud$"
													+ (Relational.ISNULL(row11.est_repondu8) ? 0 : row11.est_repondu8)
													+ "$" + (Relational.ISNULL(row11.reponse8) ? -1 : row11.reponse8),
											"reponse9_chaud$"
													+ (Relational.ISNULL(row11.est_repondu9) ? 0 : row11.est_repondu9)
													+ "$" + (Relational.ISNULL(row11.reponse9) ? -1 : row11.reponse9),
											"reponse10_chaud$"
													+ (Relational.ISNULL(row11.est_repondu10) ? 0 : row11.est_repondu10)
													+ "$" + (Relational.ISNULL(row11.reponse10) ? -1 : row11.reponse10),
											"reponse11_chaud$"
													+ (Relational.ISNULL(row11.est_repondu11) ? 0 : row11.est_repondu11)
													+ "$" + (Relational.ISNULL(row11.reponse11) ? -1 : row11.reponse11),
											"reponse12_chaud$"
													+ (Relational.ISNULL(row11.est_repondu12) ? 0 : row11.est_repondu12)
													+ "$" + (Relational.ISNULL(row11.reponse12) ? -1 : row11.reponse12),
											"reponse13_chaud$"
													+ (Relational.ISNULL(row11.est_repondu13) ? 0 : row11.est_repondu13)
													+ "$" + (Relational.ISNULL(row11.reponse13) ? -1 : row11.reponse13),
											"reponse14_chaud$"
													+ (Relational.ISNULL(row11.est_repondu14) ? 0 : row11.est_repondu14)
													+ "$" + (Relational.ISNULL(row11.reponse14) ? -1 : row11.reponse14),
											"reponse15_chaud$"
													+ (Relational.ISNULL(row11.est_repondu15) ? 0 : row11.est_repondu15)
													+ "$" + (Relational.ISNULL(row11.reponse15) ? -1 : row11.reponse15),
											"reponse16_chaud$"
													+ (Relational.ISNULL(row11.est_repondu16) ? 0 : row11.est_repondu16)
													+ "$" + (Relational.ISNULL(row11.reponse16) ? -1 : row11.reponse16),
											"reponse17_chaud$"
													+ (Relational.ISNULL(row11.est_repondu17) ? 0 : row11.est_repondu17)
													+ "$" + (Relational.ISNULL(row11.reponse17) ? -1 : row11.reponse17),
											"reponse18_chaud$"
													+ (Relational.ISNULL(row11.est_repondu18) ? 0 : row11.est_repondu18)
													+ "$" + (Relational.ISNULL(row11.reponse18) ? -1 : row11.reponse18),
											"reponse19_chaud$"
													+ (Relational.ISNULL(row11.est_repondu19) ? 0 : row11.est_repondu19)
													+ "$" + (Relational.ISNULL(row11.reponse19) ? -1 : row11.reponse19),
											"reponse20_chaud$"
													+ (Relational.ISNULL(row11.est_repondu20) ? 0 : row11.est_repondu20)
													+ "$" + (Relational.ISNULL(row11.reponse20) ? -1 : row11.reponse20),
											"reponse21_chaud$"
													+ (Relational.ISNULL(row11.est_repondu21) ? 0 : row11.est_repondu21)
													+ "$" + (Relational.ISNULL(row11.reponse21) ? -1 : row11.reponse21),
											"reponse22_chaud$"
													+ (Relational.ISNULL(row11.est_repondu22) ? 0 : row11.est_repondu22)
													+ "$" + (Relational.ISNULL(row11.reponse22) ? -1 : row11.reponse22),
											"reponse23_chaud$"
													+ (Relational.ISNULL(row11.est_repondu23) ? 0 : row11.est_repondu23)
													+ "$" + (Relational.ISNULL(row11.reponse23) ? -1 : row11.reponse23),
											"reponse24_chaud$"
													+ (Relational.ISNULL(row11.est_repondu24) ? 0 : row11.est_repondu24)
													+ "$" + (Relational.ISNULL(row11.reponse24) ? -1 : row11.reponse24),
											"reponse25_chaud$"
													+ (Relational.ISNULL(row11.est_repondu25) ? 0 : row11.est_repondu25)
													+ "$" + (Relational.ISNULL(row11.reponse25) ? -1 : row11.reponse25),
											"reponse26_chaud$"
													+ (Relational.ISNULL(row11.est_repondu26) ? 0 : row11.est_repondu26)
													+ "$" + (Relational.ISNULL(row11.reponse26) ? -1 : row11.reponse26),
											"reponse27_chaud$"
													+ (Relational.ISNULL(row11.est_repondu27) ? 0 : row11.est_repondu27)
													+ "$" + (Relational.ISNULL(row11.reponse27) ? -1 : row11.reponse27),
											"reponse28_chaud$"
													+ (Relational.ISNULL(row11.est_repondu28) ? 0 : row11.est_repondu28)
													+ "$" + (Relational.ISNULL(row11.reponse28) ? -1 : row11.reponse28),
											"reponse29_chaud$"
													+ (Relational.ISNULL(row11.est_repondu29) ? 0 : row11.est_repondu29)
													+ "$" + (Relational.ISNULL(row11.reponse29) ? -1 : row11.reponse29),
											"reponse30_chaud$"
													+ (Relational.ISNULL(row11.est_repondu30) ? 0 : row11.est_repondu30)
													+ "$" + (Relational.ISNULL(row11.reponse30) ? -1 : row11.reponse30),
											"remarque1_chaud$" + ("".equals(row11.remarque1) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque1) ? " " : row11.remarque1),
											"remarque2_chaud$" + ("".equals(row11.remarque2) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque2) ? " " : row11.remarque2),
											"remarque3_chaud$" + ("".equals(row11.remarque3) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque3) ? " " : row11.remarque3),
											"remarque4_chaud$" + ("".equals(row11.remarque4) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque4) ? " " : row11.remarque4),
											"remarque5_chaud$" + ("".equals(row11.remarque5) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque5) ? " " : row11.remarque5),
											"remarque6_chaud$" + ("".equals(row11.remarque6) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque6) ? " " : row11.remarque6),
											"remarque7_chaud$" + ("".equals(row11.remarque7) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque7) ? " " : row11.remarque7))
									: String.join("µ",
											"reponse1_froid$"
													+ (Relational.ISNULL(row11.est_repondu1) ? 0 : row11.est_repondu1)
													+ "$" + (Relational.ISNULL(row11.reponse1) ? -1 : row11.reponse1),
											"reponse2_froid$"
													+ (Relational.ISNULL(row11.est_repondu2) ? 0 : row11.est_repondu2)
													+ "$" + (Relational.ISNULL(row11.reponse2) ? -1 : row11.reponse2),
											"reponse3_froid$"
													+ (Relational.ISNULL(row11.est_repondu3) ? 0 : row11.est_repondu3)
													+ "$" + (Relational.ISNULL(row11.reponse3) ? -1 : row11.reponse3),
											"reponse4_froid$"
													+ (Relational.ISNULL(row11.est_repondu4) ? 0 : row11.est_repondu4)
													+ "$" + (Relational.ISNULL(row11.reponse4) ? -1 : row11.reponse4),
											"reponse5_froid$"
													+ (Relational.ISNULL(row11.est_repondu5) ? 0 : row11.est_repondu5)
													+ "$" + (Relational.ISNULL(row11.reponse5) ? -1 : row11.reponse5),
											"reponse6_froid$"
													+ (Relational.ISNULL(row11.est_repondu6) ? 0 : row11.est_repondu6)
													+ "$" + (Relational.ISNULL(row11.reponse6) ? -1 : row11.reponse6),
											"reponse7_froid$"
													+ (Relational.ISNULL(row11.est_repondu7) ? 0 : row11.est_repondu7)
													+ "$" + (Relational.ISNULL(row11.reponse7) ? -1 : row11.reponse7),
											"reponse8_froid$"
													+ (Relational.ISNULL(row11.est_repondu8) ? 0 : row11.est_repondu8)
													+ "$" + (Relational.ISNULL(row11.reponse8) ? -1 : row11.reponse8),
											"reponse9_froid$"
													+ (Relational.ISNULL(row11.est_repondu9) ? 0 : row11.est_repondu9)
													+ "$" + (Relational.ISNULL(row11.reponse9) ? -1 : row11.reponse9),
											"reponse10_froid$"
													+ (Relational.ISNULL(row11.est_repondu10) ? 0 : row11.est_repondu10)
													+ "$" + (Relational.ISNULL(row11.reponse10) ? -1 : row11.reponse10),
											"reponse11_froid$"
													+ (Relational.ISNULL(row11.est_repondu11) ? 0 : row11.est_repondu11)
													+ "$" + (Relational.ISNULL(row11.reponse11) ? -1 : row11.reponse11),
											"reponse12_froid$"
													+ (Relational.ISNULL(row11.est_repondu12) ? 0 : row11.est_repondu12)
													+ "$" + (Relational.ISNULL(row11.reponse12) ? -1 : row11.reponse12),
											"reponse13_froid$"
													+ (Relational.ISNULL(row11.est_repondu13) ? 0 : row11.est_repondu13)
													+ "$" + (Relational.ISNULL(row11.reponse13) ? -1 : row11.reponse13),
											"reponse14_froid$"
													+ (Relational.ISNULL(row11.est_repondu14) ? 0 : row11.est_repondu14)
													+ "$" + (Relational.ISNULL(row11.reponse14) ? -1 : row11.reponse14),
											"reponse15_froid$"
													+ (Relational.ISNULL(row11.est_repondu15) ? 0 : row11.est_repondu15)
													+ "$" + (Relational.ISNULL(row11.reponse15) ? -1 : row11.reponse15),
											"reponse16_froid$"
													+ (Relational.ISNULL(row11.est_repondu16) ? 0 : row11.est_repondu16)
													+ "$" + (Relational.ISNULL(row11.reponse16) ? -1 : row11.reponse16),
											"reponse17_froid$"
													+ (Relational.ISNULL(row11.est_repondu17) ? 0 : row11.est_repondu17)
													+ "$" + (Relational.ISNULL(row11.reponse17) ? -1 : row11.reponse17),
											"reponse18_froid$"
													+ (Relational.ISNULL(row11.est_repondu18) ? 0 : row11.est_repondu18)
													+ "$" + (Relational.ISNULL(row11.reponse18) ? -1 : row11.reponse18),
											"reponse19_froid$"
													+ (Relational.ISNULL(row11.est_repondu19) ? 0 : row11.est_repondu19)
													+ "$" + (Relational.ISNULL(row11.reponse19) ? -1 : row11.reponse19),
											"reponse20_froid$"
													+ (Relational.ISNULL(row11.est_repondu20) ? 0 : row11.est_repondu20)
													+ "$" + (Relational.ISNULL(row11.reponse20) ? -1 : row11.reponse20),
											"reponse21_froid$"
													+ (Relational.ISNULL(row11.est_repondu21) ? 0 : row11.est_repondu21)
													+ "$" + (Relational.ISNULL(row11.reponse21) ? -1 : row11.reponse21),
											"reponse22_froid$"
													+ (Relational.ISNULL(row11.est_repondu22) ? 0 : row11.est_repondu22)
													+ "$" + (Relational.ISNULL(row11.reponse22) ? -1 : row11.reponse22),
											"reponse23_froid$"
													+ (Relational.ISNULL(row11.est_repondu23) ? 0 : row11.est_repondu23)
													+ "$" + (Relational.ISNULL(row11.reponse23) ? -1 : row11.reponse23),
											"reponse24_froid$"
													+ (Relational.ISNULL(row11.est_repondu24) ? 0 : row11.est_repondu24)
													+ "$" + (Relational.ISNULL(row11.reponse24) ? -1 : row11.reponse24),
											"reponse25_froid$"
													+ (Relational.ISNULL(row11.est_repondu25) ? 0 : row11.est_repondu25)
													+ "$" + (Relational.ISNULL(row11.reponse25) ? -1 : row11.reponse25),
											"reponse26_froid$"
													+ (Relational.ISNULL(row11.est_repondu26) ? 0 : row11.est_repondu26)
													+ "$" + (Relational.ISNULL(row11.reponse26) ? -1 : row11.reponse26),
											"reponse27_froid$"
													+ (Relational.ISNULL(row11.est_repondu27) ? 0 : row11.est_repondu27)
													+ "$" + (Relational.ISNULL(row11.reponse27) ? -1 : row11.reponse27),
											"reponse28_froid$"
													+ (Relational.ISNULL(row11.est_repondu28) ? 0 : row11.est_repondu28)
													+ "$" + (Relational.ISNULL(row11.reponse28) ? -1 : row11.reponse28),
											"reponse29_froid$"
													+ (Relational.ISNULL(row11.est_repondu29) ? 0 : row11.est_repondu29)
													+ "$" + (Relational.ISNULL(row11.reponse29) ? -1 : row11.reponse29),
											"reponse30_froid$"
													+ (Relational.ISNULL(row11.est_repondu30) ? 0 : row11.est_repondu30)
													+ "$" + (Relational.ISNULL(row11.reponse30) ? -1 : row11.reponse30),
											"remarque1_froid$" + ("".equals(row11.remarque1) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque1) ? " " : row11.remarque1),
											"remarque2_froid$" + ("".equals(row11.remarque2) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque2) ? " " : row11.remarque2),
											"remarque3_froid$" + ("".equals(row11.remarque3) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque3) ? " " : row11.remarque3),
											"remarque4_froid$" + ("".equals(row11.remarque4) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque4) ? " " : row11.remarque4),
											"remarque5_froid$" + ("".equals(row11.remarque5) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque5) ? " " : row11.remarque5),
											"remarque6_froid$" + ("".equals(row11.remarque6) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque6) ? " " : row11.remarque6),
											"remarque7_froid$" + ("".equals(row11.remarque7) ? 0 : 1) + "$"
													+ ("".equals(row11.remarque7) ? " " : row11.remarque7));
							to_normalize3_tmp.date_trt = Utils.getDateTraitement();
							to_normalize3_tmp.filename = row11.filename;
							to_normalize3 = to_normalize3_tmp;
// ###############################

						} // end of Var scope

						rejectedInnerJoin_tMap_10 = false;

						tos_count_tMap_10++;

						/**
						 * [tMap_10 main ] stop
						 */

						/**
						 * [tMap_10 process_data_begin ] start
						 */

						currentComponent = "tMap_10";

						/**
						 * [tMap_10 process_data_begin ] stop
						 */
// Start of branch "to_normalize3"
						if (to_normalize3 != null) {

							/**
							 * [tNormalize_3 main ] start
							 */

							currentComponent = "tNormalize_3";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "to_normalize3"

								);
							}

							normalizeRecord_tNormalize_3 = new String[1];
							if (to_normalize3.reponse != null) {
								if ("".equals(to_normalize3.reponse)) {
									normalizeRecord_tNormalize_3[0] = "";
								} else {

									normalizeRecord_tNormalize_3 = to_normalize3.reponse.split("µ", -1);

								}
							}
							lastNoEmptyIndex_tNormalize_3 = normalizeRecord_tNormalize_3.length;

							for (int i_tNormalize_3 = 0; i_tNormalize_3 < lastNoEmptyIndex_tNormalize_3; i_tNormalize_3++) {

								currentRecord_tNormalize_3 = new StringBuilder();
								nb_line_tNormalize_3++;

								row12.reference_formation = to_normalize3.reference_formation;

								row12.ID_stagiaire = to_normalize3.ID_stagiaire;

								row12.mail_stagiaire = to_normalize3.mail_stagiaire;

								row12.mail_relance = to_normalize3.mail_relance;

								row12.second_mail_relance = to_normalize3.second_mail_relance;

								row12.reponse = normalizeRecord_tNormalize_3[i_tNormalize_3];

								row12.date_trt = to_normalize3.date_trt;

								row12.filename = to_normalize3.filename;

								tos_count_tNormalize_3++;

								/**
								 * [tNormalize_3 main ] stop
								 */

								/**
								 * [tNormalize_3 process_data_begin ] start
								 */

								currentComponent = "tNormalize_3";

								/**
								 * [tNormalize_3 process_data_begin ] stop
								 */

								/**
								 * [tMap_11 main ] start
								 */

								currentComponent = "tMap_11";

								if (execStat) {
									runStat.updateStatOnConnection(iterateId, 1, 1

											, "row12"

									);
								}

								boolean hasCasePrimitiveKeyWithNull_tMap_11 = false;

								// ###############################
								// # Input tables (lookups)
								boolean rejectedInnerJoin_tMap_11 = false;
								boolean mainRowRejected_tMap_11 = false;

								// ###############################
								{ // start of Var scope

									// ###############################
									// # Vars tables

									Var__tMap_11__Struct Var = Var__tMap_11;// ###############################
									// ###############################
									// # Output tables

									copyOfto_dwh2 = null;

// # Output table : 'copyOfto_dwh2'
									copyOfto_dwh2_tmp.reference_formation = row12.reference_formation;
									copyOfto_dwh2_tmp.ID_stagiaire = row12.ID_stagiaire;
									copyOfto_dwh2_tmp.mail_stagiaire = row12.mail_stagiaire;
									copyOfto_dwh2_tmp.mail_relance = row12.mail_relance;
									copyOfto_dwh2_tmp.second_mail_relance = row12.second_mail_relance;
									copyOfto_dwh2_tmp.num_reponse = row12.reponse.split("\\$")[0];
									copyOfto_dwh2_tmp.est_repondu = Integer.parseInt(row12.reponse.split("\\$")[1]);
									copyOfto_dwh2_tmp.reponse = StringHandling.LEFT(row12.reponse.split("\\$")[0], 8)
											.equals("remarque") ? null
													: (Integer.parseInt(row12.reponse.split("\\$")[2]) == -1 ? null
															: Integer.parseInt(row12.reponse.split("\\$")[2]));
									copyOfto_dwh2_tmp.remarque = StringHandling.LEFT(row12.reponse.split("\\$")[0], 8)
											.equals("remarque")
													? StringHandling.LEFT(row12.reponse.split("\\$")[2], 255)
													: null;
									copyOfto_dwh2_tmp.filename = row12.filename;
									copyOfto_dwh2_tmp.date_trt = row12.date_trt;
									copyOfto_dwh2 = copyOfto_dwh2_tmp;
// ###############################

								} // end of Var scope

								rejectedInnerJoin_tMap_11 = false;

								tos_count_tMap_11++;

								/**
								 * [tMap_11 main ] stop
								 */

								/**
								 * [tMap_11 process_data_begin ] start
								 */

								currentComponent = "tMap_11";

								/**
								 * [tMap_11 process_data_begin ] stop
								 */
// Start of branch "copyOfto_dwh2"
								if (copyOfto_dwh2 != null) {

									/**
									 * [tFilterRow_3 main ] start
									 */

									currentComponent = "tFilterRow_3";

									if (execStat) {
										runStat.updateStatOnConnection(iterateId, 1, 1

												, "copyOfto_dwh2"

										);
									}

									row13 = null;
									Operator_tFilterRow_3 ope_tFilterRow_3 = new Operator_tFilterRow_3("||");
									ope_tFilterRow_3.matches((copyOfto_dwh2.reponse == null), "reponse==null failed");
									ope_tFilterRow_3
											.matches(
													(copyOfto_dwh2.reponse == null ? false
															: copyOfto_dwh2.reponse.compareTo(ParserUtils
																	.parseTo_Integer(String.valueOf(4))) <= 0),
													"reponse.compareTo(4) <= 0 failed");

									if (ope_tFilterRow_3.getMatchFlag()) {
										if (row13 == null) {
											row13 = new row13Struct();
										}
										row13.reference_formation = copyOfto_dwh2.reference_formation;
										row13.ID_stagiaire = copyOfto_dwh2.ID_stagiaire;
										row13.mail_stagiaire = copyOfto_dwh2.mail_stagiaire;
										row13.mail_relance = copyOfto_dwh2.mail_relance;
										row13.second_mail_relance = copyOfto_dwh2.second_mail_relance;
										row13.num_reponse = copyOfto_dwh2.num_reponse;
										row13.est_repondu = copyOfto_dwh2.est_repondu;
										row13.reponse = copyOfto_dwh2.reponse;
										row13.remarque = copyOfto_dwh2.remarque;
										row13.filename = copyOfto_dwh2.filename;
										row13.date_trt = copyOfto_dwh2.date_trt;
										nb_line_ok_tFilterRow_3++;
									} else {
										nb_line_reject_tFilterRow_3++;
									}

									nb_line_tFilterRow_3++;

									tos_count_tFilterRow_3++;

									/**
									 * [tFilterRow_3 main ] stop
									 */

									/**
									 * [tFilterRow_3 process_data_begin ] start
									 */

									currentComponent = "tFilterRow_3";

									/**
									 * [tFilterRow_3 process_data_begin ] stop
									 */
// Start of branch "row13"
									if (row13 != null) {

										/**
										 * [tMap_12 main ] start
										 */

										currentComponent = "tMap_12";

										if (execStat) {
											runStat.updateStatOnConnection(iterateId, 1, 1

													, "row13"

											);
										}

										boolean hasCasePrimitiveKeyWithNull_tMap_12 = false;

										// ###############################
										// # Input tables (lookups)
										boolean rejectedInnerJoin_tMap_12 = false;
										boolean mainRowRejected_tMap_12 = false;

										// ###############################
										{ // start of Var scope

											// ###############################
											// # Vars tables

											Var__tMap_12__Struct Var = Var__tMap_12;// ###############################
											// ###############################
											// # Output tables

											copyOfout8 = null;

// # Output table : 'copyOfout8'
											copyOfout8_tmp.reference_formation = row13.reference_formation;
											copyOfout8_tmp.ID_stagiaire = row13.ID_stagiaire;
											copyOfout8_tmp.mail_stagiaire = row13.mail_stagiaire;
											copyOfout8_tmp.mail_relance = row13.mail_relance;
											copyOfout8_tmp.second_mail_relance = row13.second_mail_relance;
											copyOfout8_tmp.num_reponse = row13.num_reponse;
											copyOfout8_tmp.est_repondu = row13.est_repondu;
											copyOfout8_tmp.reponse = row13.reponse;
											copyOfout8_tmp.remarque = row13.remarque;
											copyOfout8_tmp.filename = row13.filename;
											copyOfout8_tmp.date_trt = row13.date_trt;
											copyOfout8 = copyOfout8_tmp;
// ###############################

										} // end of Var scope

										rejectedInnerJoin_tMap_12 = false;

										tos_count_tMap_12++;

										/**
										 * [tMap_12 main ] stop
										 */

										/**
										 * [tMap_12 process_data_begin ] start
										 */

										currentComponent = "tMap_12";

										/**
										 * [tMap_12 process_data_begin ] stop
										 */
// Start of branch "copyOfout8"
										if (copyOfout8 != null) {

											/**
											 * [tDBOutput_5 main ] start
											 */

											currentComponent = "tDBOutput_5";

											if (execStat) {
												runStat.updateStatOnConnection(iterateId, 1, 1

														, "copyOfout8"

												);
											}

											whetherReject_tDBOutput_5 = false;
											if (copyOfout8.reference_formation == null) {
												pstmt_tDBOutput_5.setNull(1, java.sql.Types.VARCHAR);
											} else {
												pstmt_tDBOutput_5.setString(1, copyOfout8.reference_formation);
											}

											if (copyOfout8.ID_stagiaire == null) {
												pstmt_tDBOutput_5.setNull(2, java.sql.Types.INTEGER);
											} else {
												pstmt_tDBOutput_5.setInt(2, copyOfout8.ID_stagiaire);
											}

											if (copyOfout8.mail_stagiaire == null) {
												pstmt_tDBOutput_5.setNull(3, java.sql.Types.VARCHAR);
											} else {
												pstmt_tDBOutput_5.setString(3, copyOfout8.mail_stagiaire);
											}

											if (copyOfout8.mail_relance == null) {
												pstmt_tDBOutput_5.setNull(4, java.sql.Types.INTEGER);
											} else {
												pstmt_tDBOutput_5.setInt(4, copyOfout8.mail_relance);
											}

											if (copyOfout8.second_mail_relance == null) {
												pstmt_tDBOutput_5.setNull(5, java.sql.Types.INTEGER);
											} else {
												pstmt_tDBOutput_5.setInt(5, copyOfout8.second_mail_relance);
											}

											if (copyOfout8.num_reponse == null) {
												pstmt_tDBOutput_5.setNull(6, java.sql.Types.VARCHAR);
											} else {
												pstmt_tDBOutput_5.setString(6, copyOfout8.num_reponse);
											}

											if (copyOfout8.est_repondu == null) {
												pstmt_tDBOutput_5.setNull(7, java.sql.Types.INTEGER);
											} else {
												pstmt_tDBOutput_5.setInt(7, copyOfout8.est_repondu);
											}

											if (copyOfout8.reponse == null) {
												pstmt_tDBOutput_5.setNull(8, java.sql.Types.INTEGER);
											} else {
												pstmt_tDBOutput_5.setInt(8, copyOfout8.reponse);
											}

											if (copyOfout8.remarque == null) {
												pstmt_tDBOutput_5.setNull(9, java.sql.Types.VARCHAR);
											} else {
												pstmt_tDBOutput_5.setString(9, copyOfout8.remarque);
											}

											if (copyOfout8.filename == null) {
												pstmt_tDBOutput_5.setNull(10, java.sql.Types.VARCHAR);
											} else {
												pstmt_tDBOutput_5.setString(10, copyOfout8.filename);
											}

											if (copyOfout8.date_trt != null) {
												date_tDBOutput_5 = copyOfout8.date_trt.getTime();
												if (date_tDBOutput_5 < year1_tDBOutput_5
														|| date_tDBOutput_5 >= year10000_tDBOutput_5) {
													pstmt_tDBOutput_5.setString(11, "0000-00-00 00:00:00");
												} else {
													pstmt_tDBOutput_5.setTimestamp(11,
															new java.sql.Timestamp(date_tDBOutput_5));
												}
											} else {
												pstmt_tDBOutput_5.setNull(11, java.sql.Types.DATE);
											}

											pstmt_tDBOutput_5.addBatch();
											nb_line_tDBOutput_5++;

											batchSizeCounter_tDBOutput_5++;
											if (batchSize_tDBOutput_5 <= batchSizeCounter_tDBOutput_5) {
												try {
													int countSum_tDBOutput_5 = 0;
													for (int countEach_tDBOutput_5 : pstmt_tDBOutput_5.executeBatch()) {
														countSum_tDBOutput_5 += (countEach_tDBOutput_5 == java.sql.Statement.EXECUTE_FAILED
																? 0
																: 1);
													}
													rowsToCommitCount_tDBOutput_5 += countSum_tDBOutput_5;
													insertedCount_tDBOutput_5 += countSum_tDBOutput_5;
												} catch (java.sql.BatchUpdateException e) {
													globalMap.put("tDBOutput_5_ERROR_MESSAGE", e.getMessage());
													int countSum_tDBOutput_5 = 0;
													for (int countEach_tDBOutput_5 : e.getUpdateCounts()) {
														countSum_tDBOutput_5 += (countEach_tDBOutput_5 < 0 ? 0
																: countEach_tDBOutput_5);
													}
													rowsToCommitCount_tDBOutput_5 += countSum_tDBOutput_5;
													insertedCount_tDBOutput_5 += countSum_tDBOutput_5;
													System.err.println(e.getMessage());
												}

												batchSizeCounter_tDBOutput_5 = 0;
											}
											commitCounter_tDBOutput_5++;

											if (commitEvery_tDBOutput_5 <= commitCounter_tDBOutput_5) {

												try {
													int countSum_tDBOutput_5 = 0;
													for (int countEach_tDBOutput_5 : pstmt_tDBOutput_5.executeBatch()) {
														countSum_tDBOutput_5 += (countEach_tDBOutput_5 < 0 ? 0 : 1);
													}
													rowsToCommitCount_tDBOutput_5 += countSum_tDBOutput_5;
													insertedCount_tDBOutput_5 += countSum_tDBOutput_5;
												} catch (java.sql.BatchUpdateException e) {
													globalMap.put("tDBOutput_5_ERROR_MESSAGE", e.getMessage());
													int countSum_tDBOutput_5 = 0;
													for (int countEach_tDBOutput_5 : e.getUpdateCounts()) {
														countSum_tDBOutput_5 += (countEach_tDBOutput_5 < 0 ? 0
																: countEach_tDBOutput_5);
													}
													rowsToCommitCount_tDBOutput_5 += countSum_tDBOutput_5;
													insertedCount_tDBOutput_5 += countSum_tDBOutput_5;
													System.err.println(e.getMessage());

												}
												if (rowsToCommitCount_tDBOutput_5 != 0) {
												}
												conn_tDBOutput_5.commit();
												if (rowsToCommitCount_tDBOutput_5 != 0) {
													rowsToCommitCount_tDBOutput_5 = 0;
												}
												commitCounter_tDBOutput_5 = 0;

											}

											tos_count_tDBOutput_5++;

											/**
											 * [tDBOutput_5 main ] stop
											 */

											/**
											 * [tDBOutput_5 process_data_begin ] start
											 */

											currentComponent = "tDBOutput_5";

											/**
											 * [tDBOutput_5 process_data_begin ] stop
											 */

											/**
											 * [tDBOutput_5 process_data_end ] start
											 */

											currentComponent = "tDBOutput_5";

											/**
											 * [tDBOutput_5 process_data_end ] stop
											 */

										} // End of branch "copyOfout8"

										/**
										 * [tMap_12 process_data_end ] start
										 */

										currentComponent = "tMap_12";

										/**
										 * [tMap_12 process_data_end ] stop
										 */

									} // End of branch "row13"

									/**
									 * [tFilterRow_3 process_data_end ] start
									 */

									currentComponent = "tFilterRow_3";

									/**
									 * [tFilterRow_3 process_data_end ] stop
									 */

								} // End of branch "copyOfto_dwh2"

								/**
								 * [tMap_11 process_data_end ] start
								 */

								currentComponent = "tMap_11";

								/**
								 * [tMap_11 process_data_end ] stop
								 */
								// end for
							}

							/**
							 * [tNormalize_3 process_data_end ] start
							 */

							currentComponent = "tNormalize_3";

							/**
							 * [tNormalize_3 process_data_end ] stop
							 */

						} // End of branch "to_normalize3"

						/**
						 * [tMap_10 process_data_end ] start
						 */

						currentComponent = "tMap_10";

						/**
						 * [tMap_10 process_data_end ] stop
						 */

						/**
						 * [tDBInput_2 process_data_end ] start
						 */

						currentComponent = "tDBInput_2";

						/**
						 * [tDBInput_2 process_data_end ] stop
						 */

						/**
						 * [tDBInput_2 end ] start
						 */

						currentComponent = "tDBInput_2";

					}
				} finally {
					if (rs_tDBInput_2 != null) {
						rs_tDBInput_2.close();
					}
					if (stmt_tDBInput_2 != null) {
						stmt_tDBInput_2.close();
					}
					if (conn_tDBInput_2 != null && !conn_tDBInput_2.isClosed()) {

						conn_tDBInput_2.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_2_NB_LINE", nb_line_tDBInput_2);

				ok_Hash.put("tDBInput_2", true);
				end_Hash.put("tDBInput_2", System.currentTimeMillis());

				/**
				 * [tDBInput_2 end ] stop
				 */

				/**
				 * [tMap_10 end ] start
				 */

				currentComponent = "tMap_10";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row11");
				}

				ok_Hash.put("tMap_10", true);
				end_Hash.put("tMap_10", System.currentTimeMillis());

				/**
				 * [tMap_10 end ] stop
				 */

				/**
				 * [tNormalize_3 end ] start
				 */

				currentComponent = "tNormalize_3";

				globalMap.put("tNormalize_3_NB_LINE", nb_line_tNormalize_3);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "to_normalize3");
				}

				ok_Hash.put("tNormalize_3", true);
				end_Hash.put("tNormalize_3", System.currentTimeMillis());

				/**
				 * [tNormalize_3 end ] stop
				 */

				/**
				 * [tMap_11 end ] start
				 */

				currentComponent = "tMap_11";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row12");
				}

				ok_Hash.put("tMap_11", true);
				end_Hash.put("tMap_11", System.currentTimeMillis());

				/**
				 * [tMap_11 end ] stop
				 */

				/**
				 * [tFilterRow_3 end ] start
				 */

				currentComponent = "tFilterRow_3";

				globalMap.put("tFilterRow_3_NB_LINE", nb_line_tFilterRow_3);
				globalMap.put("tFilterRow_3_NB_LINE_OK", nb_line_ok_tFilterRow_3);
				globalMap.put("tFilterRow_3_NB_LINE_REJECT", nb_line_reject_tFilterRow_3);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "copyOfto_dwh2");
				}

				ok_Hash.put("tFilterRow_3", true);
				end_Hash.put("tFilterRow_3", System.currentTimeMillis());

				/**
				 * [tFilterRow_3 end ] stop
				 */

				/**
				 * [tMap_12 end ] start
				 */

				currentComponent = "tMap_12";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row13");
				}

				ok_Hash.put("tMap_12", true);
				end_Hash.put("tMap_12", System.currentTimeMillis());

				/**
				 * [tMap_12 end ] stop
				 */

				/**
				 * [tDBOutput_5 end ] start
				 */

				currentComponent = "tDBOutput_5";

				try {
					if (batchSizeCounter_tDBOutput_5 != 0) {
						int countSum_tDBOutput_5 = 0;

						for (int countEach_tDBOutput_5 : pstmt_tDBOutput_5.executeBatch()) {
							countSum_tDBOutput_5 += (countEach_tDBOutput_5 == java.sql.Statement.EXECUTE_FAILED ? 0
									: 1);
						}
						rowsToCommitCount_tDBOutput_5 += countSum_tDBOutput_5;

						insertedCount_tDBOutput_5 += countSum_tDBOutput_5;

					}

				} catch (java.sql.BatchUpdateException e) {
					globalMap.put(currentComponent + "_ERROR_MESSAGE", e.getMessage());

					int countSum_tDBOutput_5 = 0;
					for (int countEach_tDBOutput_5 : e.getUpdateCounts()) {
						countSum_tDBOutput_5 += (countEach_tDBOutput_5 < 0 ? 0 : countEach_tDBOutput_5);
					}
					rowsToCommitCount_tDBOutput_5 += countSum_tDBOutput_5;

					insertedCount_tDBOutput_5 += countSum_tDBOutput_5;

					System.err.println(e.getMessage());

				}
				batchSizeCounter_tDBOutput_5 = 0;

				if (pstmt_tDBOutput_5 != null) {

					pstmt_tDBOutput_5.close();
					resourceMap.remove("pstmt_tDBOutput_5");

				}
				resourceMap.put("statementClosed_tDBOutput_5", true);
				if (commitCounter_tDBOutput_5 > 0 && rowsToCommitCount_tDBOutput_5 != 0) {

				}
				conn_tDBOutput_5.commit();
				if (commitCounter_tDBOutput_5 > 0 && rowsToCommitCount_tDBOutput_5 != 0) {

					rowsToCommitCount_tDBOutput_5 = 0;
				}
				commitCounter_tDBOutput_5 = 0;

				conn_tDBOutput_5.close();

				resourceMap.put("finish_tDBOutput_5", true);

				nb_line_deleted_tDBOutput_5 = nb_line_deleted_tDBOutput_5 + deletedCount_tDBOutput_5;
				nb_line_update_tDBOutput_5 = nb_line_update_tDBOutput_5 + updatedCount_tDBOutput_5;
				nb_line_inserted_tDBOutput_5 = nb_line_inserted_tDBOutput_5 + insertedCount_tDBOutput_5;
				nb_line_rejected_tDBOutput_5 = nb_line_rejected_tDBOutput_5 + rejectedCount_tDBOutput_5;

				globalMap.put("tDBOutput_5_NB_LINE", nb_line_tDBOutput_5);
				globalMap.put("tDBOutput_5_NB_LINE_UPDATED", nb_line_update_tDBOutput_5);
				globalMap.put("tDBOutput_5_NB_LINE_INSERTED", nb_line_inserted_tDBOutput_5);
				globalMap.put("tDBOutput_5_NB_LINE_DELETED", nb_line_deleted_tDBOutput_5);
				globalMap.put("tDBOutput_5_NB_LINE_REJECTED", nb_line_rejected_tDBOutput_5);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "copyOfout8");
				}

				ok_Hash.put("tDBOutput_5", true);
				end_Hash.put("tDBOutput_5", System.currentTimeMillis());

				/**
				 * [tDBOutput_5 end ] stop
				 */

			} // end the resume

			if (resumeEntryMethodName == null || globalResumeTicket) {
				resumeUtil.addLog("CHECKPOINT", "CONNECTION:SUBJOB_OK:tDBInput_2:OnSubjobOk", "",
						Thread.currentThread().getId() + "", "", "", "", "", "");
			}

			if (execStat) {
				runStat.updateStatOnConnection("OnSubjobOk6", 0, "ok");
			}

			tDBInput_7Process(globalMap);

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_2 finally ] start
				 */

				currentComponent = "tDBInput_2";

				/**
				 * [tDBInput_2 finally ] stop
				 */

				/**
				 * [tMap_10 finally ] start
				 */

				currentComponent = "tMap_10";

				/**
				 * [tMap_10 finally ] stop
				 */

				/**
				 * [tNormalize_3 finally ] start
				 */

				currentComponent = "tNormalize_3";

				/**
				 * [tNormalize_3 finally ] stop
				 */

				/**
				 * [tMap_11 finally ] start
				 */

				currentComponent = "tMap_11";

				/**
				 * [tMap_11 finally ] stop
				 */

				/**
				 * [tFilterRow_3 finally ] start
				 */

				currentComponent = "tFilterRow_3";

				/**
				 * [tFilterRow_3 finally ] stop
				 */

				/**
				 * [tMap_12 finally ] start
				 */

				currentComponent = "tMap_12";

				/**
				 * [tMap_12 finally ] stop
				 */

				/**
				 * [tDBOutput_5 finally ] start
				 */

				currentComponent = "tDBOutput_5";

				try {
					if (resourceMap.get("statementClosed_tDBOutput_5") == null) {
						java.sql.PreparedStatement pstmtToClose_tDBOutput_5 = null;
						if ((pstmtToClose_tDBOutput_5 = (java.sql.PreparedStatement) resourceMap
								.remove("pstmt_tDBOutput_5")) != null) {
							pstmtToClose_tDBOutput_5.close();
						}
					}
				} finally {
					if (resourceMap.get("finish_tDBOutput_5") == null) {
						java.sql.Connection ctn_tDBOutput_5 = null;
						if ((ctn_tDBOutput_5 = (java.sql.Connection) resourceMap.get("conn_tDBOutput_5")) != null) {
							try {
								ctn_tDBOutput_5.close();
							} catch (java.sql.SQLException sqlEx_tDBOutput_5) {
								String errorMessage_tDBOutput_5 = "failed to close the connection in tDBOutput_5 :"
										+ sqlEx_tDBOutput_5.getMessage();
								System.err.println(errorMessage_tDBOutput_5);
							}
						}
					}
				}

				/**
				 * [tDBOutput_5 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_2_SUBPROCESS_STATE", 1);
	}

	public void tDBInput_7Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_7_SUBPROCESS_STATE", 0);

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
				 * [tDBInput_7 begin ] start
				 */

				ok_Hash.put("tDBInput_7", false);
				start_Hash.put("tDBInput_7", System.currentTimeMillis());

				currentComponent = "tDBInput_7";

				int tos_count_tDBInput_7 = 0;

				java.util.Calendar calendar_tDBInput_7 = java.util.Calendar.getInstance();
				calendar_tDBInput_7.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_7 = calendar_tDBInput_7.getTime();
				int nb_line_tDBInput_7 = 0;
				java.sql.Connection conn_tDBInput_7 = null;
				String driverClass_tDBInput_7 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_7 = java.lang.Class.forName(driverClass_tDBInput_7);
				String dbUser_tDBInput_7 = root;

				final String decryptedPassword_tDBInput_7 = root;

				String dbPwd_tDBInput_7 = decryptedPassword_tDBInput_7;

				String properties_tDBInput_7 = context.MYSQL_ODS_AdditionalParams;
				if (properties_tDBInput_7 == null || properties_tDBInput_7.trim().length() == 0) {
					properties_tDBInput_7 = "";
				}
				String url_tDBInput_7 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_developpement + "?"
						+ properties_tDBInput_7;

				conn_tDBInput_7 = java.sql.DriverManager.getConnection(url_tDBInput_7, dbUser_tDBInput_7,
						dbPwd_tDBInput_7);

				java.sql.Statement stmt_tDBInput_7 = conn_tDBInput_7.createStatement();

				String dbquery_tDBInput_7 = "SELECT formation_qcm_result.* FROM formation_qcm_result LEFT JOIN formation_notes_stagiaires ON formation_qcm_result.re"
						+ "ference_session = formation_notes_stagiaires.reference_formation\nWHERE formation_notes_stagiaires.reference_formation I"
						+ "S NULL;";

				globalMap.put("tDBInput_7_QUERY", dbquery_tDBInput_7);
				java.sql.ResultSet rs_tDBInput_7 = null;

				try {
					rs_tDBInput_7 = stmt_tDBInput_7.executeQuery(dbquery_tDBInput_7);
					java.sql.ResultSetMetaData rsmd_tDBInput_7 = rs_tDBInput_7.getMetaData();
					int colQtyInRs_tDBInput_7 = rsmd_tDBInput_7.getColumnCount();

					String tmpContent_tDBInput_7 = null;

					while (rs_tDBInput_7.next()) {
						nb_line_tDBInput_7++;

						/**
						 * [tDBInput_7 begin ] stop
						 */

						/**
						 * [tDBInput_7 main ] start
						 */

						currentComponent = "tDBInput_7";

						tos_count_tDBInput_7++;

						/**
						 * [tDBInput_7 main ] stop
						 */

						/**
						 * [tDBInput_7 process_data_begin ] start
						 */

						currentComponent = "tDBInput_7";

						/**
						 * [tDBInput_7 process_data_begin ] stop
						 */

						/**
						 * [tDBInput_7 process_data_end ] start
						 */

						currentComponent = "tDBInput_7";

						/**
						 * [tDBInput_7 process_data_end ] stop
						 */

						/**
						 * [tDBInput_7 end ] start
						 */

						currentComponent = "tDBInput_7";

					}
				} finally {
					if (rs_tDBInput_7 != null) {
						rs_tDBInput_7.close();
					}
					if (stmt_tDBInput_7 != null) {
						stmt_tDBInput_7.close();
					}
					if (conn_tDBInput_7 != null && !conn_tDBInput_7.isClosed()) {

						conn_tDBInput_7.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_7_NB_LINE", nb_line_tDBInput_7);

				ok_Hash.put("tDBInput_7", true);
				end_Hash.put("tDBInput_7", System.currentTimeMillis());

				/**
				 * [tDBInput_7 end ] stop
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
				 * [tDBInput_7 finally ] start
				 */

				currentComponent = "tDBInput_7";

				/**
				 * [tDBInput_7 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_7_SUBPROCESS_STATE", 1);
	}

	public void tJava_2Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tJava_2_SUBPROCESS_STATE", 0);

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
				 * [tJava_2 begin ] start
				 */

				ok_Hash.put("tJava_2", false);
				start_Hash.put("tJava_2", System.currentTimeMillis());

				currentComponent = "tJava_2";

				int tos_count_tJava_2 = 0;

				context.log_message = "nb lignes: " + ((Integer) globalMap.get("tDBOutput_1_NB_LINE"));
				context.log_statut = "DONE";

				/**
				 * [tJava_2 begin ] stop
				 */

				/**
				 * [tJava_2 main ] start
				 */

				currentComponent = "tJava_2";

				tos_count_tJava_2++;

				/**
				 * [tJava_2 main ] stop
				 */

				/**
				 * [tJava_2 process_data_begin ] start
				 */

				currentComponent = "tJava_2";

				/**
				 * [tJava_2 process_data_begin ] stop
				 */

				/**
				 * [tJava_2 process_data_end ] start
				 */

				currentComponent = "tJava_2";

				/**
				 * [tJava_2 process_data_end ] stop
				 */

				/**
				 * [tJava_2 end ] start
				 */

				currentComponent = "tJava_2";

				ok_Hash.put("tJava_2", true);
				end_Hash.put("tJava_2", System.currentTimeMillis());

				/**
				 * [tJava_2 end ] stop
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
				 * [tJava_2 finally ] start
				 */

				currentComponent = "tJava_2";

				/**
				 * [tJava_2 finally ] stop
				 */
			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tJava_2_SUBPROCESS_STATE", 1);
	}

	public static class row8Struct implements routines.system.IPersistableComparableLookupRow<row8Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String reference_session;

		public String getReference_session() {
			return this.reference_session;
		}

		public String mail;

		public String getMail() {
			return this.mail;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note_value;

		public BigDecimal getMax_note_value() {
			return this.max_note_value;
		}

		public BigDecimal nb_lignes;

		public BigDecimal getNb_lignes() {
			return this.nb_lignes;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.reference_session == null) ? 0 : this.reference_session.hashCode());

				result = prime * result + ((this.mail == null) ? 0 : this.mail.hashCode());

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
			final row8Struct other = (row8Struct) obj;

			if (this.reference_session == null) {
				if (other.reference_session != null)
					return false;

			} else if (!this.reference_session.equals(other.reference_session))

				return false;

			if (this.mail == null) {
				if (other.mail != null)
					return false;

			} else if (!this.mail.equals(other.mail))

				return false;

			return true;
		}

		public void copyDataTo(row8Struct other) {

			other.reference_session = this.reference_session;
			other.mail = this.mail;
			other.note = this.note;
			other.max_note_value = this.max_note_value;
			other.nb_lignes = this.nb_lignes;

		}

		public void copyKeysDataTo(row8Struct other) {

			other.reference_session = this.reference_session;
			other.mail = this.mail;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_session = readString(dis);

					this.mail = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_session = readString(dis);

					this.mail = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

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

				this.note = (BigDecimal) ois.readObject();

				this.max_note_value = (BigDecimal) ois.readObject();

				this.nb_lignes = (BigDecimal) ois.readObject();

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.note = (BigDecimal) objectIn.readObject();

				this.max_note_value = (BigDecimal) objectIn.readObject();

				this.nb_lignes = (BigDecimal) objectIn.readObject();

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				oos.writeObject(this.note);

				oos.writeObject(this.max_note_value);

				oos.writeObject(this.nb_lignes);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeObject(this.note);

				objectOut.writeObject(this.max_note_value);

				objectOut.writeObject(this.nb_lignes);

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
			sb.append("reference_session=" + reference_session);
			sb.append(",mail=" + mail);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note_value=" + String.valueOf(max_note_value));
			sb.append(",nb_lignes=" + String.valueOf(nb_lignes));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row8Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.reference_session, other.reference_session);
			if (returnValue != 0) {
				return returnValue;
			}

			returnValue = checkNullsAndCompare(this.mail, other.mail);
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

	public void tDBInput_4Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_4_SUBPROCESS_STATE", 0);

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

				row8Struct row8 = new row8Struct();

				/**
				 * [tAdvancedHash_row8 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row8", false);
				start_Hash.put("tAdvancedHash_row8", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row8";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row8");
				}

				int tos_count_tAdvancedHash_row8 = 0;

				// connection name:row8
				// source node:tDBInput_4 - inputs:(after_tDBInput_1) outputs:(row8,row8) |
				// target node:tAdvancedHash_row8 - inputs:(row8) outputs:()
				// linked node: tMap_4 - inputs:(out1,row8) outputs:(out_qcm)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row8 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.UNIQUE_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row8Struct> tHash_Lookup_row8 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row8Struct>getLookup(matchingModeEnum_row8);

				globalMap.put("tHash_Lookup_row8", tHash_Lookup_row8);

				/**
				 * [tAdvancedHash_row8 begin ] stop
				 */

				/**
				 * [tDBInput_4 begin ] start
				 */

				ok_Hash.put("tDBInput_4", false);
				start_Hash.put("tDBInput_4", System.currentTimeMillis());

				currentComponent = "tDBInput_4";

				int tos_count_tDBInput_4 = 0;

				java.util.Calendar calendar_tDBInput_4 = java.util.Calendar.getInstance();
				calendar_tDBInput_4.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_4 = calendar_tDBInput_4.getTime();
				int nb_line_tDBInput_4 = 0;
				java.sql.Connection conn_tDBInput_4 = null;
				String driverClass_tDBInput_4 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_4 = java.lang.Class.forName(driverClass_tDBInput_4);
				String dbUser_tDBInput_4 = root;

				final String decryptedPassword_tDBInput_4 = root;

				String dbPwd_tDBInput_4 = decryptedPassword_tDBInput_4;

				String properties_tDBInput_4 = context.MYSQL_ODS_AdditionalParams;
				if (properties_tDBInput_4 == null || properties_tDBInput_4.trim().length() == 0) {
					properties_tDBInput_4 = "";
				}
				String url_tDBInput_4 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_developpement + "?"
						+ properties_tDBInput_4;

				conn_tDBInput_4 = java.sql.DriverManager.getConnection(url_tDBInput_4, dbUser_tDBInput_4,
						dbPwd_tDBInput_4);

				java.sql.Statement stmt_tDBInput_4 = conn_tDBInput_4.createStatement();

				String dbquery_tDBInput_4 = "SELECT \n	reference_session, \n	mail, \n  sum(note) as note, \n  sum(max_note_value) as max_note_value,\n  count(distinct i"
						+ "d_resultat)*1.0 as nb_lignes\nFROM formation_qcm_result\nGROUP BY 	reference_session, \n	mail";

				globalMap.put("tDBInput_4_QUERY", dbquery_tDBInput_4);
				java.sql.ResultSet rs_tDBInput_4 = null;

				try {
					rs_tDBInput_4 = stmt_tDBInput_4.executeQuery(dbquery_tDBInput_4);
					java.sql.ResultSetMetaData rsmd_tDBInput_4 = rs_tDBInput_4.getMetaData();
					int colQtyInRs_tDBInput_4 = rsmd_tDBInput_4.getColumnCount();

					String tmpContent_tDBInput_4 = null;

					while (rs_tDBInput_4.next()) {
						nb_line_tDBInput_4++;

						if (colQtyInRs_tDBInput_4 < 1) {
							row8.reference_session = null;
						} else {

							row8.reference_session = routines.system.JDBCUtil.getString(rs_tDBInput_4, 1, false);
						}
						if (colQtyInRs_tDBInput_4 < 2) {
							row8.mail = null;
						} else {

							row8.mail = routines.system.JDBCUtil.getString(rs_tDBInput_4, 2, false);
						}
						if (colQtyInRs_tDBInput_4 < 3) {
							row8.note = null;
						} else {

							row8.note = rs_tDBInput_4.getBigDecimal(3);
							if (rs_tDBInput_4.wasNull()) {
								row8.note = null;
							}
						}
						if (colQtyInRs_tDBInput_4 < 4) {
							row8.max_note_value = null;
						} else {

							row8.max_note_value = rs_tDBInput_4.getBigDecimal(4);
							if (rs_tDBInput_4.wasNull()) {
								row8.max_note_value = null;
							}
						}
						if (colQtyInRs_tDBInput_4 < 5) {
							row8.nb_lignes = null;
						} else {

							row8.nb_lignes = rs_tDBInput_4.getBigDecimal(5);
							if (rs_tDBInput_4.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}

						/**
						 * [tDBInput_4 begin ] stop
						 */

						/**
						 * [tDBInput_4 main ] start
						 */

						currentComponent = "tDBInput_4";

						tos_count_tDBInput_4++;

						/**
						 * [tDBInput_4 main ] stop
						 */

						/**
						 * [tDBInput_4 process_data_begin ] start
						 */

						currentComponent = "tDBInput_4";

						/**
						 * [tDBInput_4 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row8 main ] start
						 */

						currentComponent = "tAdvancedHash_row8";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row8"

							);
						}

						row8Struct row8_HashRow = new row8Struct();

						row8_HashRow.reference_session = row8.reference_session;

						row8_HashRow.mail = row8.mail;

						row8_HashRow.note = row8.note;

						row8_HashRow.max_note_value = row8.max_note_value;

						row8_HashRow.nb_lignes = row8.nb_lignes;

						tHash_Lookup_row8.put(row8_HashRow);

						tos_count_tAdvancedHash_row8++;

						/**
						 * [tAdvancedHash_row8 main ] stop
						 */

						/**
						 * [tAdvancedHash_row8 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row8";

						/**
						 * [tAdvancedHash_row8 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row8 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row8";

						/**
						 * [tAdvancedHash_row8 process_data_end ] stop
						 */

						/**
						 * [tDBInput_4 process_data_end ] start
						 */

						currentComponent = "tDBInput_4";

						/**
						 * [tDBInput_4 process_data_end ] stop
						 */

						/**
						 * [tDBInput_4 end ] start
						 */

						currentComponent = "tDBInput_4";

					}
				} finally {
					if (rs_tDBInput_4 != null) {
						rs_tDBInput_4.close();
					}
					if (stmt_tDBInput_4 != null) {
						stmt_tDBInput_4.close();
					}
					if (conn_tDBInput_4 != null && !conn_tDBInput_4.isClosed()) {

						conn_tDBInput_4.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_4_NB_LINE", nb_line_tDBInput_4);

				ok_Hash.put("tDBInput_4", true);
				end_Hash.put("tDBInput_4", System.currentTimeMillis());

				/**
				 * [tDBInput_4 end ] stop
				 */

				/**
				 * [tAdvancedHash_row8 end ] start
				 */

				currentComponent = "tAdvancedHash_row8";

				tHash_Lookup_row8.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row8");
				}

				ok_Hash.put("tAdvancedHash_row8", true);
				end_Hash.put("tAdvancedHash_row8", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row8 end ] stop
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
				 * [tDBInput_4 finally ] start
				 */

				currentComponent = "tDBInput_4";

				/**
				 * [tDBInput_4 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row8 finally ] start
				 */

				currentComponent = "tAdvancedHash_row8";

				/**
				 * [tAdvancedHash_row8 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_4_SUBPROCESS_STATE", 1);
	}

	public static class row2Struct implements routines.system.IPersistableComparableLookupRow<row2Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		static byte[] commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String reference_session;

		public String getReference_session() {
			return this.reference_session;
		}

		public String mail;

		public String getMail() {
			return this.mail;
		}

		public BigDecimal note;

		public BigDecimal getNote() {
			return this.note;
		}

		public BigDecimal max_note_value;

		public BigDecimal getMax_note_value() {
			return this.max_note_value;
		}

		public BigDecimal nb_lignes;

		public BigDecimal getNb_lignes() {
			return this.nb_lignes;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.reference_session == null) ? 0 : this.reference_session.hashCode());

				result = prime * result + ((this.mail == null) ? 0 : this.mail.hashCode());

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
			final row2Struct other = (row2Struct) obj;

			if (this.reference_session == null) {
				if (other.reference_session != null)
					return false;

			} else if (!this.reference_session.equals(other.reference_session))

				return false;

			if (this.mail == null) {
				if (other.mail != null)
					return false;

			} else if (!this.mail.equals(other.mail))

				return false;

			return true;
		}

		public void copyDataTo(row2Struct other) {

			other.reference_session = this.reference_session;
			other.mail = this.mail;
			other.note = this.note;
			other.max_note_value = this.max_note_value;
			other.nb_lignes = this.nb_lignes;

		}

		public void copyKeysDataTo(row2Struct other) {

			other.reference_session = this.reference_session;
			other.mail = this.mail;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation.length == 0) {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_Copy_of_Alim_FaitFormation, 0, length, utf8Charset);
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

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_session = readString(dis);

					this.mail = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_Copy_of_Alim_FaitFormation) {

				try {

					int length = 0;

					this.reference_session = readString(dis);

					this.mail = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.reference_session, dos);

				// String

				writeString(this.mail, dos);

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

				this.note = (BigDecimal) ois.readObject();

				this.max_note_value = (BigDecimal) ois.readObject();

				this.nb_lignes = (BigDecimal) ois.readObject();

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.note = (BigDecimal) objectIn.readObject();

				this.max_note_value = (BigDecimal) objectIn.readObject();

				this.nb_lignes = (BigDecimal) objectIn.readObject();

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				oos.writeObject(this.note);

				oos.writeObject(this.max_note_value);

				oos.writeObject(this.nb_lignes);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeObject(this.note);

				objectOut.writeObject(this.max_note_value);

				objectOut.writeObject(this.nb_lignes);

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
			sb.append("reference_session=" + reference_session);
			sb.append(",mail=" + mail);
			sb.append(",note=" + String.valueOf(note));
			sb.append(",max_note_value=" + String.valueOf(max_note_value));
			sb.append(",nb_lignes=" + String.valueOf(nb_lignes));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row2Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.reference_session, other.reference_session);
			if (returnValue != 0) {
				return returnValue;
			}

			returnValue = checkNullsAndCompare(this.mail, other.mail);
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

	public void tDBInput_5Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_5_SUBPROCESS_STATE", 0);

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

				row2Struct row2 = new row2Struct();

				/**
				 * [tAdvancedHash_row2 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row2", false);
				start_Hash.put("tAdvancedHash_row2", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row2");
				}

				int tos_count_tAdvancedHash_row2 = 0;

				// connection name:row2
				// source node:tDBInput_5 - inputs:(after_tDBInput_6) outputs:(row2,row2) |
				// target node:tAdvancedHash_row2 - inputs:(row2) outputs:()
				// linked node: tMap_7 - inputs:(row10,row2) outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row2 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.UNIQUE_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row2Struct> tHash_Lookup_row2 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row2Struct>getLookup(matchingModeEnum_row2);

				globalMap.put("tHash_Lookup_row2", tHash_Lookup_row2);

				/**
				 * [tAdvancedHash_row2 begin ] stop
				 */

				/**
				 * [tDBInput_5 begin ] start
				 */

				ok_Hash.put("tDBInput_5", false);
				start_Hash.put("tDBInput_5", System.currentTimeMillis());

				currentComponent = "tDBInput_5";

				int tos_count_tDBInput_5 = 0;

				java.util.Calendar calendar_tDBInput_5 = java.util.Calendar.getInstance();
				calendar_tDBInput_5.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_5 = calendar_tDBInput_5.getTime();
				int nb_line_tDBInput_5 = 0;
				java.sql.Connection conn_tDBInput_5 = null;
				String driverClass_tDBInput_5 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_5 = java.lang.Class.forName(driverClass_tDBInput_5);
				String dbUser_tDBInput_5 = root;

				final String decryptedPassword_tDBInput_5 = root;

				String dbPwd_tDBInput_5 = decryptedPassword_tDBInput_5;

				String properties_tDBInput_5 = context.MYSQL_ODS_AdditionalParams;
				if (properties_tDBInput_5 == null || properties_tDBInput_5.trim().length() == 0) {
					properties_tDBInput_5 = "";
				}
				String url_tDBInput_5 = "jdbc:mysql://" + localhost + ":" + 3306 + "/" + ods_developpement + "?"
						+ properties_tDBInput_5;

				conn_tDBInput_5 = java.sql.DriverManager.getConnection(url_tDBInput_5, dbUser_tDBInput_5,
						dbPwd_tDBInput_5);

				java.sql.Statement stmt_tDBInput_5 = conn_tDBInput_5.createStatement();

				String dbquery_tDBInput_5 = "SELECT \n	reference_session, \n	mail, \n  sum(note) as note, \n  sum(max_note_value) as max_note_value,\n  count(distinct i"
						+ "d_resultat)*1.0 as nb_lignes\nFROM formation_qcm_result\nGROUP BY 	reference_session, \n	mail";

				globalMap.put("tDBInput_5_QUERY", dbquery_tDBInput_5);
				java.sql.ResultSet rs_tDBInput_5 = null;

				try {
					rs_tDBInput_5 = stmt_tDBInput_5.executeQuery(dbquery_tDBInput_5);
					java.sql.ResultSetMetaData rsmd_tDBInput_5 = rs_tDBInput_5.getMetaData();
					int colQtyInRs_tDBInput_5 = rsmd_tDBInput_5.getColumnCount();

					String tmpContent_tDBInput_5 = null;

					while (rs_tDBInput_5.next()) {
						nb_line_tDBInput_5++;

						if (colQtyInRs_tDBInput_5 < 1) {
							row2.reference_session = null;
						} else {

							row2.reference_session = routines.system.JDBCUtil.getString(rs_tDBInput_5, 1, false);
						}
						if (colQtyInRs_tDBInput_5 < 2) {
							row2.mail = null;
						} else {

							row2.mail = routines.system.JDBCUtil.getString(rs_tDBInput_5, 2, false);
						}
						if (colQtyInRs_tDBInput_5 < 3) {
							row2.note = null;
						} else {

							row2.note = rs_tDBInput_5.getBigDecimal(3);
							if (rs_tDBInput_5.wasNull()) {
								row2.note = null;
							}
						}
						if (colQtyInRs_tDBInput_5 < 4) {
							row2.max_note_value = null;
						} else {

							row2.max_note_value = rs_tDBInput_5.getBigDecimal(4);
							if (rs_tDBInput_5.wasNull()) {
								row2.max_note_value = null;
							}
						}
						if (colQtyInRs_tDBInput_5 < 5) {
							row2.nb_lignes = null;
						} else {

							row2.nb_lignes = rs_tDBInput_5.getBigDecimal(5);
							if (rs_tDBInput_5.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}

						/**
						 * [tDBInput_5 begin ] stop
						 */

						/**
						 * [tDBInput_5 main ] start
						 */

						currentComponent = "tDBInput_5";

						tos_count_tDBInput_5++;

						/**
						 * [tDBInput_5 main ] stop
						 */

						/**
						 * [tDBInput_5 process_data_begin ] start
						 */

						currentComponent = "tDBInput_5";

						/**
						 * [tDBInput_5 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row2 main ] start
						 */

						currentComponent = "tAdvancedHash_row2";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row2"

							);
						}

						row2Struct row2_HashRow = new row2Struct();

						row2_HashRow.reference_session = row2.reference_session;

						row2_HashRow.mail = row2.mail;

						row2_HashRow.note = row2.note;

						row2_HashRow.max_note_value = row2.max_note_value;

						row2_HashRow.nb_lignes = row2.nb_lignes;

						tHash_Lookup_row2.put(row2_HashRow);

						tos_count_tAdvancedHash_row2++;

						/**
						 * [tAdvancedHash_row2 main ] stop
						 */

						/**
						 * [tAdvancedHash_row2 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row2";

						/**
						 * [tAdvancedHash_row2 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row2 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row2";

						/**
						 * [tAdvancedHash_row2 process_data_end ] stop
						 */

						/**
						 * [tDBInput_5 process_data_end ] start
						 */

						currentComponent = "tDBInput_5";

						/**
						 * [tDBInput_5 process_data_end ] stop
						 */

						/**
						 * [tDBInput_5 end ] start
						 */

						currentComponent = "tDBInput_5";

					}
				} finally {
					if (rs_tDBInput_5 != null) {
						rs_tDBInput_5.close();
					}
					if (stmt_tDBInput_5 != null) {
						stmt_tDBInput_5.close();
					}
					if (conn_tDBInput_5 != null && !conn_tDBInput_5.isClosed()) {

						conn_tDBInput_5.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_5_NB_LINE", nb_line_tDBInput_5);

				ok_Hash.put("tDBInput_5", true);
				end_Hash.put("tDBInput_5", System.currentTimeMillis());

				/**
				 * [tDBInput_5 end ] stop
				 */

				/**
				 * [tAdvancedHash_row2 end ] start
				 */

				currentComponent = "tAdvancedHash_row2";

				tHash_Lookup_row2.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row2");
				}

				ok_Hash.put("tAdvancedHash_row2", true);
				end_Hash.put("tAdvancedHash_row2", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row2 end ] stop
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
				 * [tDBInput_5 finally ] start
				 */

				currentComponent = "tDBInput_5";

				/**
				 * [tDBInput_5 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row2 finally ] start
				 */

				currentComponent = "tAdvancedHash_row2";

				/**
				 * [tAdvancedHash_row2 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_5_SUBPROCESS_STATE", 1);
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
		final Copy_of_Alim_FaitFormation Copy_of_Alim_FaitFormationClass = new Copy_of_Alim_FaitFormation();

		int exitCode = Copy_of_Alim_FaitFormationClass.runJobInTOS(args);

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
			java.io.InputStream inContext = Copy_of_Alim_FaitFormation.class.getClassLoader().getResourceAsStream(
					"bi_next/copy_of_alim_faitformation_0_8/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = Copy_of_Alim_FaitFormation.class.getClassLoader()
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
					context.setContextType("MYSQL_DWH_AdditionalParams", "id_String");
					if (context.getStringValue("MYSQL_DWH_AdditionalParams") == null) {
						context.MYSQL_DWH_AdditionalParams = null;
					} else {
						context.MYSQL_DWH_AdditionalParams = (String) context.getProperty("MYSQL_DWH_AdditionalParams");
					}
					context.setContextType("MYSQL_DWH_Database", "id_String");
					if (context.getStringValue("MYSQL_DWH_Database") == null) {
						context.MYSQL_DWH_Database = null;
					} else {
						context.MYSQL_DWH_Database = (String) context.getProperty("MYSQL_DWH_Database");
					}
					context.setContextType("MYSQL_DWH_Login", "id_String");
					if (context.getStringValue("MYSQL_DWH_Login") == null) {
						context.MYSQL_DWH_Login = null;
					} else {
						context.MYSQL_DWH_Login = (String) context.getProperty("MYSQL_DWH_Login");
					}
					context.setContextType("MYSQL_DWH_Password", "id_Password");
					if (context.getStringValue("MYSQL_DWH_Password") == null) {
						context.MYSQL_DWH_Password = null;
					} else {
						String pwd_MYSQL_DWH_Password_value = context.getProperty("MYSQL_DWH_Password");
						context.MYSQL_DWH_Password = null;
						if (pwd_MYSQL_DWH_Password_value != null) {
							if (context_param.containsKey("MYSQL_DWH_Password")) {// no need to decrypt if it come from
																					// program argument or parent job
																					// runtime
								context.MYSQL_DWH_Password = pwd_MYSQL_DWH_Password_value;
							} else if (!pwd_MYSQL_DWH_Password_value.isEmpty()) {
								try {
									context.MYSQL_DWH_Password = routines.system.PasswordEncryptUtil
											.decryptPassword(pwd_MYSQL_DWH_Password_value);
									context.put("MYSQL_DWH_Password", context.MYSQL_DWH_Password);
								} catch (java.lang.RuntimeException e) {
									// do nothing
								}
							}
						}
					}
					context.setContextType("MYSQL_DWH_Port", "id_String");
					if (context.getStringValue("MYSQL_DWH_Port") == null) {
						context.MYSQL_DWH_Port = null;
					} else {
						context.MYSQL_DWH_Port = (String) context.getProperty("MYSQL_DWH_Port");
					}
					context.setContextType("MYSQL_DWH_Server", "id_String");
					if (context.getStringValue("MYSQL_DWH_Server") == null) {
						context.MYSQL_DWH_Server = null;
					} else {
						context.MYSQL_DWH_Server = (String) context.getProperty("MYSQL_DWH_Server");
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
			if (parentContextMap.containsKey("MYSQL_DWH_AdditionalParams")) {
				context.MYSQL_DWH_AdditionalParams = (String) parentContextMap.get("MYSQL_DWH_AdditionalParams");
			}
			if (parentContextMap.containsKey("MYSQL_DWH_Database")) {
				context.MYSQL_DWH_Database = (String) parentContextMap.get("MYSQL_DWH_Database");
			}
			if (parentContextMap.containsKey("MYSQL_DWH_Login")) {
				context.MYSQL_DWH_Login = (String) parentContextMap.get("MYSQL_DWH_Login");
			}
			if (parentContextMap.containsKey("MYSQL_DWH_Password")) {
				context.MYSQL_DWH_Password = (java.lang.String) parentContextMap.get("MYSQL_DWH_Password");
			}
			if (parentContextMap.containsKey("MYSQL_DWH_Port")) {
				context.MYSQL_DWH_Port = (String) parentContextMap.get("MYSQL_DWH_Port");
			}
			if (parentContextMap.containsKey("MYSQL_DWH_Server")) {
				context.MYSQL_DWH_Server = (String) parentContextMap.get("MYSQL_DWH_Server");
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
		parametersToEncrypt.add("MYSQL_DWH_Password");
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
			tDBInput_3Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tDBInput_3) {
			globalMap.put("tDBInput_3_SUBPROCESS_STATE", -1);

			e_tDBInput_3.printStackTrace();

		}

		this.globalResumeTicket = true;// to run tPostJob

		end = System.currentTimeMillis();

		if (watch) {
			System.out.println((end - startTime) + " milliseconds");
		}

		endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		if (false) {
			System.out.println((endUsedMemory - startUsedMemory)
					+ " bytes memory increase when running : Copy_of_Alim_FaitFormation");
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
 * 713978 characters generated by Talend Open Studio for Data Integration on the
 * 22 avril 2025 à 15:47:07 CEST
 ************************************************************************************************/