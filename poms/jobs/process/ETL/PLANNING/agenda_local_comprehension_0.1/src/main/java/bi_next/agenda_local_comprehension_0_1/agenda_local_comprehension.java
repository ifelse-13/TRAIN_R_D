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

package bi_next.agenda_local_comprehension_0_1;

import routines.Numeric;
import routines.DataOperation;
import routines.TalendDataGenerator;
import routines.TalendStringUtil;
import routines.TalendString;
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
 * Job: agenda_local_comprehension Purpose: Comprendre le flux originel<br>
 * Description: permet de relaancer le flux avec la donnée en local afin de
 * pouvoir comprendre le fonctionnement après la requête sur Google Drive <br>
 * 
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status
 */
public class agenda_local_comprehension implements TalendJob {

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

		}

		// if the stored or passed value is "<TALEND_NULL>" string, it mean null
		public String getStringValue(String key) {
			String origin_value = this.getProperty(key);
			if (NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY.equals(origin_value)) {
				return null;
			}
			return origin_value;
		}

	}

	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.

	public ContextProperties getContext() {
		return this.context;
	}

	private final String jobVersion = "0.1";
	private final String jobName = "agenda_local_comprehension";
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
					agenda_local_comprehension.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(agenda_local_comprehension.this, new Object[] { e, currentComponent, globalMap });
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

	public void tFlowToIterate_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileInputDelimited_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_2_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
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

	public void tMap_3_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tFileInputDelimited_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tFileOutputDelimited_1_error(Exception exception, String errorComponent,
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

	public void tFileInputDelimited_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public static class row1Struct implements routines.system.IPersistableRow<row1Struct> {
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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

	public static class out_row_numb_ligneStruct implements routines.system.IPersistableRow<out_row_numb_ligneStruct> {
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

				try {

					int length = 0;

					this.ligne = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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
		final static byte[] commonByteArrayLock_BI_NEXT_agenda_local_comprehension = new byte[0];
		static byte[] commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[0];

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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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
				if (length > commonByteArray_BI_NEXT_agenda_local_comprehension.length) {
					if (length < 1024 && commonByteArray_BI_NEXT_agenda_local_comprehension.length == 0) {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[1024];
					} else {
						commonByteArray_BI_NEXT_agenda_local_comprehension = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length);
				strReturn = new String(commonByteArray_BI_NEXT_agenda_local_comprehension, 0, length, utf8Charset);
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

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

				try {

					int length = 0;

					this.ligne = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_BI_NEXT_agenda_local_comprehension) {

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

				in_fichierStruct in_fichier = new in_fichierStruct();
				out_num_ligneStruct out_num_ligne = new out_num_ligneStruct();
				in_ligneStruct in_ligne = new in_ligneStruct();
				out_ligneStruct out_ligne = new out_ligneStruct();
				row3Struct row3 = new row3Struct();
				out_row_numb_ligneStruct out_row_numb_ligne = new out_row_numb_ligneStruct();
				out_row_numb_ligneStruct row1 = out_row_numb_ligne;

				/**
				 * [tFlowToIterate_1 begin ] start
				 */

				int NB_ITERATE_tFileInputDelimited_2 = 0; // for statistics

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
				 * [tMap_1 begin ] start
				 */

				ok_Hash.put("tMap_1", false);
				start_Hash.put("tMap_1", System.currentTimeMillis());

				currentComponent = "tMap_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "in_fichier");
				}

				int tos_count_tMap_1 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_1__Struct {
					String vID;
				}
				Var__tMap_1__Struct Var__tMap_1 = new Var__tMap_1__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out_num_ligneStruct out_num_ligne_tmp = new out_num_ligneStruct();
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
				int limit_tFileInputDelimited_1 = -1;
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
								true, 4, 0, limit_tFileInputDelimited_1, -1, false);
					} catch (java.lang.Exception e) {
						globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());

						System.err.println(e.getMessage());

					}

					while (fid_tFileInputDelimited_1 != null && fid_tFileInputDelimited_1.nextRecord()) {
						rowstate_tFileInputDelimited_1.reset();

						in_fichier = null;

						boolean whetherReject_tFileInputDelimited_1 = false;
						in_fichier = new in_fichierStruct();
						try {

							int columnIndexWithD_tFileInputDelimited_1 = 0;

							columnIndexWithD_tFileInputDelimited_1 = 0;

							in_fichier.ligne = fid_tFileInputDelimited_1.get(columnIndexWithD_tFileInputDelimited_1);

							if (rowstate_tFileInputDelimited_1.getException() != null) {
								throw rowstate_tFileInputDelimited_1.getException();
							}

						} catch (java.lang.Exception e) {
							globalMap.put("tFileInputDelimited_1_ERROR_MESSAGE", e.getMessage());
							whetherReject_tFileInputDelimited_1 = true;

							System.err.println(e.getMessage());
							in_fichier = null;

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
// Start of branch "in_fichier"
						if (in_fichier != null) {

							/**
							 * [tMap_1 main ] start
							 */

							currentComponent = "tMap_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "in_fichier"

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

								Var__tMap_1__Struct Var = Var__tMap_1;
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
								NB_ITERATE_tFileInputDelimited_2++;

								if (execStat) {
									runStat.updateStatOnConnection("row3", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("in_ligne", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("out_ligne", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("out_row_numb_ligne", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("row1", 3, 0);
								}

								if (execStat) {
									runStat.updateStatOnConnection("iterate1", 1,
											"exec" + NB_ITERATE_tFileInputDelimited_2);
									// Thread.sleep(1000);
								}

								/**
								 * [tLogRow_1 begin ] start
								 */

								ok_Hash.put("tLogRow_1", false);
								start_Hash.put("tLogRow_1", System.currentTimeMillis());

								currentComponent = "tLogRow_1";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row1");
								}

								int tos_count_tLogRow_1 = 0;

								///////////////////////

								class Util_tLogRow_1 {

									String[] des_top = { ".", ".", "-", "+" };

									String[] des_head = { "|=", "=|", "-", "+" };

									String[] des_bottom = { "'", "'", "-", "+" };

									String name = "";

									java.util.List<String[]> list = new java.util.ArrayList<String[]>();

									int[] colLengths = new int[4];

									public void addRow(String[] row) {

										for (int i = 0; i < 4; i++) {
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
										for (k = 0; k < (totals + 3 - name.length()) / 2; k++) {
											sb.append(' ');
										}
										sb.append(name);
										for (int i = 0; i < totals + 3 - name.length() - k; i++) {
											sb.append(' ');
										}
										sb.append("|\n");

										// head and rows
										sb.append(print(des_head));
										for (int i = 0; i < list.size(); i++) {

											String[] row = list.get(i);

											java.util.Formatter formatter = new java.util.Formatter(
													new StringBuilder());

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

										// last column
										for (int i = 0; i < colLengths[3] - fillChars[1].length() + 1; i++) {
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
								util_tLogRow_1.addRow(new String[] { "ID", "NAME", "ligne", "rowNumber", });
								StringBuilder strBuffer_tLogRow_1 = null;
								int nb_line_tLogRow_1 = 0;
///////////////////////    			

								/**
								 * [tLogRow_1 begin ] stop
								 */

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
										"C:/Users/ntouman/Documents/PROJET BI INTERNE/TALEND/talend_15735983771629446324.tmp"))
												.getAbsolutePath().replace("\\", "/");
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
								 * [tMap_3 begin ] start
								 */

								ok_Hash.put("tMap_3", false);
								start_Hash.put("tMap_3", System.currentTimeMillis());

								currentComponent = "tMap_3";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row3");
								}

								int tos_count_tMap_3 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
								class Var__tMap_3__Struct {
									int vRowNumber;
								}
								Var__tMap_3__Struct Var__tMap_3 = new Var__tMap_3__Struct();
// ###############################

// ###############################
// # Outputs initialization
								out_row_numb_ligneStruct out_row_numb_ligne_tmp = new out_row_numb_ligneStruct();
// ###############################

								/**
								 * [tMap_3 begin ] stop
								 */

								/**
								 * [tNormalize_1 begin ] start
								 */

								ok_Hash.put("tNormalize_1", false);
								start_Hash.put("tNormalize_1", System.currentTimeMillis());

								currentComponent = "tNormalize_1";

								if (execStat) {
									runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out_ligne");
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

								if (((String) "\"").length() == 0) {
									throw new IllegalArgumentException("Text enclosure must be assigned a char.");
								}

								/**
								 * [tNormalize_1 begin ] stop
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
								 * [tFileInputDelimited_2 begin ] start
								 */

								ok_Hash.put("tFileInputDelimited_2", false);
								start_Hash.put("tFileInputDelimited_2", System.currentTimeMillis());

								currentComponent = "tFileInputDelimited_2";

								int tos_count_tFileInputDelimited_2 = 0;

								final routines.system.RowState rowstate_tFileInputDelimited_2 = new routines.system.RowState();

								int nb_line_tFileInputDelimited_2 = 0;
								org.talend.fileprocess.FileInputDelimited fid_tFileInputDelimited_2 = null;
								int limit_tFileInputDelimited_2 = 1;
								try {

									Object filename_tFileInputDelimited_2 = "C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv";
									if (filename_tFileInputDelimited_2 instanceof java.io.InputStream) {

										int footer_value_tFileInputDelimited_2 = 0,
												random_value_tFileInputDelimited_2 = -1;
										if (footer_value_tFileInputDelimited_2 > 0
												|| random_value_tFileInputDelimited_2 > 0) {
											throw new java.lang.Exception(
													"When the input source is a stream,footer and random shouldn't be bigger than 0.");
										}

									}
									try {
										fid_tFileInputDelimited_2 = new org.talend.fileprocess.FileInputDelimited(
												"C:/Users/ntouman/Documents/PROJET BI INTERNE/drive_agenda.csv",
												"UTF-8", ";", "\n", true,
												((Integer) globalMap.get("out_num_ligne.ligne")) + 3, 0,
												limit_tFileInputDelimited_2, -1, false);
									} catch (java.lang.Exception e) {
										globalMap.put("tFileInputDelimited_2_ERROR_MESSAGE", e.getMessage());

										System.err.println(e.getMessage());

									}

									while (fid_tFileInputDelimited_2 != null
											&& fid_tFileInputDelimited_2.nextRecord()) {
										rowstate_tFileInputDelimited_2.reset();

										in_ligne = null;

										boolean whetherReject_tFileInputDelimited_2 = false;
										in_ligne = new in_ligneStruct();
										try {

											int columnIndexWithD_tFileInputDelimited_2 = 0;

											columnIndexWithD_tFileInputDelimited_2 = 0;

											in_ligne.ligne = fid_tFileInputDelimited_2
													.get(columnIndexWithD_tFileInputDelimited_2);

											if (rowstate_tFileInputDelimited_2.getException() != null) {
												throw rowstate_tFileInputDelimited_2.getException();
											}

										} catch (java.lang.Exception e) {
											globalMap.put("tFileInputDelimited_2_ERROR_MESSAGE", e.getMessage());
											whetherReject_tFileInputDelimited_2 = true;

											System.err.println(e.getMessage());
											in_ligne = null;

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
												 * [tNormalize_1 main ] start
												 */

												currentComponent = "tNormalize_1";

												if (execStat) {
													runStat.updateStatOnConnection(iterateId, 1, 1

															, "out_ligne"

													);
												}

												normalizeRecord_tNormalize_1 = new String[1];
												if (out_ligne.ligne != null) {
													if ("".equals(out_ligne.ligne)) {
														normalizeRecord_tNormalize_1[0] = "";
													} else {

														com.talend.csv.CSVReader reader_tNormalize_1 = new com.talend.csv.CSVReader(
																new java.io.StringReader(out_ligne.ligne),
																",".charAt(0));
														reader_tNormalize_1.setTrimWhitespace(false);

														reader_tNormalize_1.setEscapeChar("\"".charAt(0));

														reader_tNormalize_1.setQuoteChar("\"".charAt(0));
														if (reader_tNormalize_1.readNext()) {
															normalizeRecord_tNormalize_1 = reader_tNormalize_1
																	.getValues();
														}

													}
												}
												lastNoEmptyIndex_tNormalize_1 = normalizeRecord_tNormalize_1.length;

												for (int i_tNormalize_1 = 0; i_tNormalize_1 < lastNoEmptyIndex_tNormalize_1; i_tNormalize_1++) {

													currentRecord_tNormalize_1 = new StringBuilder();
													nb_line_tNormalize_1++;

													row3.ID = out_ligne.ID;

													row3.NAME = out_ligne.NAME;

													row3.ligne = normalizeRecord_tNormalize_1[i_tNormalize_1];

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
													 * [tMap_3 main ] start
													 */

													currentComponent = "tMap_3";

													if (execStat) {
														runStat.updateStatOnConnection(iterateId, 1, 1

																, "row3"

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

														row1 = out_row_numb_ligne;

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
														 * [tLogRow_1 main ] start
														 */

														currentComponent = "tLogRow_1";

														if (execStat) {
															runStat.updateStatOnConnection(iterateId, 1, 1

																	, "row1"

															);
														}

///////////////////////		

														String[] row_tLogRow_1 = new String[4];

														if (row1.ID != null) { //
															row_tLogRow_1[0] = String.valueOf(row1.ID);

														} //

														if (row1.NAME != null) { //
															row_tLogRow_1[1] = String.valueOf(row1.NAME);

														} //

														if (row1.ligne != null) { //
															row_tLogRow_1[2] = String.valueOf(row1.ligne);

														} //

														row_tLogRow_1[3] = String.valueOf(row1.rowNumber);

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

														/**
														 * [tFileOutputDelimited_1 process_data_end ] start
														 */

														currentComponent = "tFileOutputDelimited_1";

														/**
														 * [tFileOutputDelimited_1 process_data_end ] stop
														 */

													} // End of branch "out_row_numb_ligne"

													/**
													 * [tMap_3 process_data_end ] start
													 */

													currentComponent = "tMap_3";

													/**
													 * [tMap_3 process_data_end ] stop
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
										globalMap.put("tFileInputDelimited_2_NB_LINE",
												fid_tFileInputDelimited_2.getRowNumber());

									}
								}

								ok_Hash.put("tFileInputDelimited_2", true);
								end_Hash.put("tFileInputDelimited_2", System.currentTimeMillis());

								/**
								 * [tFileInputDelimited_2 end ] stop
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
								 * [tNormalize_1 end ] start
								 */

								currentComponent = "tNormalize_1";

								globalMap.put("tNormalize_1_NB_LINE", nb_line_tNormalize_1);
								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "out_ligne");
								}

								ok_Hash.put("tNormalize_1", true);
								end_Hash.put("tNormalize_1", System.currentTimeMillis());

								/**
								 * [tNormalize_1 end ] stop
								 */

								/**
								 * [tMap_3 end ] start
								 */

								currentComponent = "tMap_3";

// ###############################
// # Lookup hashes releasing
// ###############################      

								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "row3");
								}

								ok_Hash.put("tMap_3", true);
								end_Hash.put("tMap_3", System.currentTimeMillis());

								/**
								 * [tMap_3 end ] stop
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

								/**
								 * [tLogRow_1 end ] start
								 */

								currentComponent = "tLogRow_1";

//////

								java.io.PrintStream consoleOut_tLogRow_1 = null;
								if (globalMap.get("tLogRow_CONSOLE") != null) {
									consoleOut_tLogRow_1 = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
								} else {
									consoleOut_tLogRow_1 = new java.io.PrintStream(
											new java.io.BufferedOutputStream(System.out));
									globalMap.put("tLogRow_CONSOLE", consoleOut_tLogRow_1);
								}

								consoleOut_tLogRow_1.println(util_tLogRow_1.format().toString());
								consoleOut_tLogRow_1.flush();
//////
								globalMap.put("tLogRow_1_NB_LINE", nb_line_tLogRow_1);

///////////////////////    			

								if (execStat) {
									runStat.updateStat(resourceMap, iterateId, 2, 0, "row1");
								}

								ok_Hash.put("tLogRow_1", true);
								end_Hash.put("tLogRow_1", System.currentTimeMillis());

								/**
								 * [tLogRow_1 end ] stop
								 */

								if (execStat) {
									runStat.updateStatOnConnection("iterate1", 2,
											"exec" + NB_ITERATE_tFileInputDelimited_2);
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
							 * [tMap_1 process_data_end ] start
							 */

							currentComponent = "tMap_1";

							/**
							 * [tMap_1 process_data_end ] stop
							 */

						} // End of branch "in_fichier"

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
					runStat.updateStat(resourceMap, iterateId, 2, 0, "in_fichier");
				}

				ok_Hash.put("tMap_1", true);
				end_Hash.put("tMap_1", System.currentTimeMillis());

				/**
				 * [tMap_1 end ] stop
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
				 * [tFlowToIterate_1 finally ] start
				 */

				currentComponent = "tFlowToIterate_1";

				/**
				 * [tFlowToIterate_1 finally ] stop
				 */

				/**
				 * [tFileInputDelimited_2 finally ] start
				 */

				currentComponent = "tFileInputDelimited_2";

				/**
				 * [tFileInputDelimited_2 finally ] stop
				 */

				/**
				 * [tMap_2 finally ] start
				 */

				currentComponent = "tMap_2";

				/**
				 * [tMap_2 finally ] stop
				 */

				/**
				 * [tNormalize_1 finally ] start
				 */

				currentComponent = "tNormalize_1";

				/**
				 * [tNormalize_1 finally ] stop
				 */

				/**
				 * [tMap_3 finally ] start
				 */

				currentComponent = "tMap_3";

				/**
				 * [tMap_3 finally ] stop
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
		final agenda_local_comprehension agenda_local_comprehensionClass = new agenda_local_comprehension();

		int exitCode = agenda_local_comprehensionClass.runJobInTOS(args);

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
			java.io.InputStream inContext = agenda_local_comprehension.class.getClassLoader().getResourceAsStream(
					"bi_next/agenda_local_comprehension_0_1/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = agenda_local_comprehension.class.getClassLoader()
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
		}

		// Resume: init the resumeUtil
		resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
		resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
		resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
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
			System.out.println((endUsedMemory - startUsedMemory)
					+ " bytes memory increase when running : agenda_local_comprehension");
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
 * 112863 characters generated by Talend Open Studio for Data Integration on the
 * 3 avril 2025 à 12:15:38 CEST
 ************************************************************************************************/