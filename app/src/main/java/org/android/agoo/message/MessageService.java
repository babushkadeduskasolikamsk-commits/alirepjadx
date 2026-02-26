package org.android.agoo.message;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteClosable;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.MsgDO;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class MessageService {
    private static final String ACCS_SPACE_NAME = "accs_message";
    private static final String ADD_MESSAGE = "accs.add_agoo_message";
    private static final String BODY_CODE = "body_code";
    private static final String CREATE_TIME = "create_time";
    private static final String DATABASE_NAME = "message_accs_db";
    private static final int DATABASE_VERSION = 3;
    private static final String DEAL_MESSAGE = "accs.dealMessage";

    /* renamed from: ID */
    private static final String f58599ID = "id";
    private static final String MESSAGE = "message";
    private static final String MESSAGE_TARGET_TIME = "target_time";
    private static final String MESSAGE_TARGET_TIME_INTERVAL = "interval";
    public static final String MSG_ACCS_NOTIFY_CLICK = "8";
    public static final String MSG_ACCS_NOTIFY_DISMISS = "9";
    public static final String MSG_ACCS_READY_REPORT = "4";
    public static final String MSG_DB_COMPLETE = "100";
    public static final String MSG_DB_NOTIFY_CLICK = "2";
    public static final String MSG_DB_NOTIFY_DISMISS = "3";
    public static final String MSG_DB_NOTIFY_REACHED = "1";
    public static final String MSG_DB_READY_REPORT = "0";
    private static final int NOTICE = 1;
    private static final String NOTIFY = "notify";
    private static final String REPORT = "report";
    private static final String SPACE_NAME = "message";
    private static final String STATE = "state";
    private static final String TAG = "MessageService";
    private static final String TYPE = "type";
    private static Context mContext;
    private static Map<String, Integer> messageStores;
    private volatile SQLiteOpenHelper sqliteOpenHelper = null;

    public static class MessageDBHelper extends SQLiteOpenHelper {
        public MessageDBHelper(Context context) {
            super(context, MessageService.DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 3);
        }

        private String createmMessageTableSQL() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("create table accs_message");
            stringBuffer.append("(");
            stringBuffer.append("id text UNIQUE not null,");
            stringBuffer.append("state text,");
            stringBuffer.append("message text,");
            stringBuffer.append("create_time date");
            stringBuffer.append(");");
            return stringBuffer.toString();
        }

        private String getCreateBodyCodeIndexSQL() {
            return "CREATE INDEX body_code_index ON message(body_code)";
        }

        private String getCreateIdIndexSQL() {
            return "CREATE INDEX id_index ON message(id)";
        }

        private String getCreateTableSQL() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("create table message");
            stringBuffer.append("(");
            stringBuffer.append("id text UNIQUE not null,");
            stringBuffer.append("state integer,");
            stringBuffer.append("body_code integer,");
            stringBuffer.append("report long,");
            stringBuffer.append("target_time long,");
            stringBuffer.append("interval integer,");
            stringBuffer.append("type text,");
            stringBuffer.append("message text,");
            stringBuffer.append("notify integer,");
            stringBuffer.append("create_time date");
            stringBuffer.append(");");
            return stringBuffer.toString();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (AdapterUtilityImpl.checkIsWritable(super.getWritableDatabase().getPath(), 102400)) {
                return super.getWritableDatabase();
            }
            return null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL(getCreateTableSQL());
                    sQLiteDatabase.execSQL(getCreateIdIndexSQL());
                    sQLiteDatabase.execSQL(getCreateBodyCodeIndexSQL());
                    sQLiteDatabase.execSQL(createmMessageTableSQL());
                } catch (Throwable th2) {
                    ALog.m46594e(MessageService.TAG, "messagedbhelper create", th2, new Object[0]);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
                } catch (Throwable th2) {
                    try {
                        ALog.m46594e(MessageService.TAG, "messagedbhelper create", th2, new Object[0]);
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                            sQLiteDatabase.execSQL(createmMessageTableSQL());
                            return;
                        } catch (Throwable th3) {
                            ALog.m46594e(MessageService.TAG, "MessageService onUpgrade is error", th3, new Object[0]);
                            return;
                        }
                    } catch (Throwable th4) {
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                            sQLiteDatabase.execSQL(createmMessageTableSQL());
                        } catch (Throwable th5) {
                            ALog.m46594e(MessageService.TAG, "MessageService onUpgrade is error", th5, new Object[0]);
                        }
                        throw th4;
                    }
                }
            }
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                sQLiteDatabase.execSQL(createmMessageTableSQL());
            } catch (Throwable th6) {
                ALog.m46594e(MessageService.TAG, "MessageService onUpgrade is error", th6, new Object[0]);
            }
        }
    }

    public static final boolean checkPackage(Context context, String str) {
        return context.getPackageManager().getApplicationInfo(str, 0) != null;
    }

    private static Bundle getFlag(long j11, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j11).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("");
                    sb2.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb2.toString());
                    if (charArray[6] == '1') {
                        bundle.putString("report", "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString("notify", "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt(AgooConstants.MESSAGE_POPUP, 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    private String getStackMsg(Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer();
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stringBuffer.append(stackTraceElement.toString() + "\n");
            }
        }
        return stringBuffer.toString();
    }

    public void addAccsMessage(String str, String str2, String str3) {
        Throwable th2;
        Cursor cursor;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, "addAccsMessage sqlite3--->[" + str + ",message=" + str2 + ",state=" + str3 + "]", new Object[0]);
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                        return;
                    }
                    return;
                }
                try {
                    Cursor cursorRawQuery = writableDatabase.rawQuery("select count(1) from accs_message where id = ?", new String[]{str});
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > 0) {
                        cursorRawQuery.close();
                        cursorRawQuery.close();
                        writableDatabase.close();
                    } else {
                        writableDatabase.execSQL("INSERT INTO accs_message VALUES(?,?,?,date('now'))", new Object[]{str, str3, str2});
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        writableDatabase.close();
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    cursor = null;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.m46595e(TAG, "addAccsMessage error,e--->[" + th2 + "],ex=" + getStackMsg(th2), new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addAccsMessageFailed", th2.toString());
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            cursor = null;
        }
    }

    public void addMessage(String str, String str2, String str3, int i11) {
        addMessage(str, str2, str3, 1, -1L, -1, i11);
    }

    public MsgDO createMsg(String str, String str2) {
        boolean z11;
        ALog.Level level = ALog.Level.I;
        if (ALog.isPrintLog(level)) {
            ALog.m46596i(TAG, "msgRecevie,message--->[" + str + "],utdid=" + AdapterUtilityImpl.getDeviceId(mContext), new Object[0]);
        }
        String string = null;
        if (TextUtils.isEmpty(str)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "message==null");
            if (ALog.isPrintLog(level)) {
                ALog.m46596i(TAG, "handleMessage message==null,utdid=" + AdapterUtilityImpl.getDeviceId(mContext), new Object[0]);
            }
            return null;
        }
        MsgDO msgDO = new MsgDO();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            new Bundle();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                if (jSONObject != null) {
                    String string2 = jSONObject.getString("p");
                    String string3 = jSONObject.getString("i");
                    String string4 = jSONObject.getString("b");
                    long j11 = jSONObject.getLong("f");
                    if (!jSONObject.isNull("ext")) {
                        string = jSONObject.getString("ext");
                    }
                    msgDO.msgIds = string3;
                    msgDO.extData = string;
                    msgDO.messageSource = "accs";
                    msgDO.type = "cache";
                    if (TextUtils.isEmpty(string4)) {
                        msgDO.errorCode = "11";
                    } else if (TextUtils.isEmpty(string2)) {
                        msgDO.errorCode = "12";
                    } else if (j11 == -1) {
                        msgDO.errorCode = "13";
                    } else if (checkPackage(mContext, string2)) {
                        String string5 = getFlag(j11, msgDO).getString(AgooConstants.MESSAGE_ENCRYPTED);
                        if (!mContext.getPackageName().equals(string2)) {
                            z11 = true;
                        } else if (TextUtils.equals(Integer.toString(0), string5) || TextUtils.equals(Integer.toString(4), string5)) {
                            z11 = false;
                        } else {
                            msgDO.errorCode = "15";
                            ALog.m46595e(TAG, "error encrypted: " + string5, new Object[0]);
                        }
                        msgDO.agooFlag = z11;
                        if (!TextUtils.isEmpty(str2)) {
                            msgDO.msgStatus = str2;
                        }
                    } else {
                        ALog.m46593d(TAG, "ondata checkpackage is del,pack=" + string2, new Object[0]);
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "deletePack", string2);
                        msgDO.removePacks = string2;
                    }
                }
            }
        } catch (Throwable th2) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m46595e(TAG, "createMsg is error,e: " + th2, new Object[0]);
            }
        }
        return msgDO;
    }

    public void deleteCacheMessage() {
        SQLiteClosable sQLiteClosable = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase != null) {
                    writableDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
                    writableDatabase.execSQL("delete from accs_message where create_time< date('now','-1 day') ");
                    writableDatabase.close();
                } else if (writableDatabase != null) {
                    try {
                        writableDatabase.close();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th2) {
                try {
                    ALog.m46594e(TAG, "deleteCacheMessage sql Throwable", th2, new Object[0]);
                    if (0 != 0) {
                        sQLiteClosable.close();
                    }
                } catch (Throwable th3) {
                    if (0 != 0) {
                        try {
                            sQLiteClosable.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0157 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #8 {all -> 0x016f, blocks: (B:67:0x014f, B:69:0x0157), top: B:111:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017c A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #3 {all -> 0x0178, blocks: (B:74:0x0174, B:78:0x017c), top: B:101:0x0174 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList<org.android.agoo.common.MsgDO> getUnReportMsg() {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.message.MessageService.getUnReportMsg():java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean hasMessageDuplicate(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            java.util.Map<java.lang.String, java.lang.Integer> r2 = org.android.agoo.message.MessageService.messageStores     // Catch: java.lang.Throwable -> L2c
            boolean r2 = r2.containsKey(r7)     // Catch: java.lang.Throwable -> L2c
            r3 = 1
            if (r2 == 0) goto L31
            com.taobao.accs.utl.ALog$Level r2 = com.taobao.accs.utl.ALog.Level.E     // Catch: java.lang.Throwable -> L2c
            boolean r2 = com.taobao.accs.utl.ALog.isPrintLog(r2)     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2f
            java.lang.String r2 = "MessageService"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2c
            r4.<init>()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r5 = "hasMessageDuplicate,msgid="
            r4.append(r5)     // Catch: java.lang.Throwable -> L2c
            r4.append(r7)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L2c
            com.taobao.accs.utl.ALog.m46595e(r2, r4, r5)     // Catch: java.lang.Throwable -> L2c
            goto L2f
        L2c:
            r4 = r0
            goto L69
        L2f:
            r2 = 1
            goto L32
        L31:
            r2 = 0
        L32:
            android.database.sqlite.SQLiteOpenHelper r4 = r6.sqliteOpenHelper     // Catch: java.lang.Throwable -> L66
            android.database.sqlite.SQLiteDatabase r4 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L66
            if (r4 != 0) goto L40
            if (r4 == 0) goto L3f
            r4.close()     // Catch: java.lang.Throwable -> L3f
        L3f:
            return r2
        L40:
            java.lang.String r5 = "select count(1) from message where id = ?"
            java.lang.String[] r7 = new java.lang.String[]{r7}     // Catch: java.lang.Throwable -> L59
            android.database.Cursor r0 = r4.rawQuery(r5, r7)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L5c
            boolean r7 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L59
            if (r7 == 0) goto L5c
            int r7 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L59
            if (r7 <= 0) goto L5c
            goto L5d
        L59:
        L5a:
            r1 = r2
            goto L69
        L5c:
            r3 = r2
        L5d:
            if (r0 == 0) goto L62
            r0.close()     // Catch: java.lang.Throwable -> L74
        L62:
            r4.close()     // Catch: java.lang.Throwable -> L74
            goto L74
        L66:
            r4 = r0
            goto L5a
        L69:
            if (r0 == 0) goto L6e
            r0.close()     // Catch: java.lang.Throwable -> L73
        L6e:
            if (r4 == 0) goto L73
            r4.close()     // Catch: java.lang.Throwable -> L73
        L73:
            r3 = r1
        L74:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.message.MessageService.hasMessageDuplicate(java.lang.String):boolean");
    }

    public void init(Context context) {
        messageStores = new HashMap();
        mContext = context;
        this.sqliteOpenHelper = new MessageDBHelper(context);
    }

    public void updateAccsMessage(String str, String str2) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, "updateAccsMessage sqlite3--->[" + str + ",state=" + str2 + "]", new Object[0]);
        }
        SQLiteClosable sQLiteClosable = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } else {
                    if (TextUtils.equals(str2, "1")) {
                        writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ? and state = ?", new Object[]{str2, str, "0"});
                    } else {
                        writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ?", new Object[]{str2, str});
                    }
                    writableDatabase.close();
                }
            }
        } catch (Throwable th2) {
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m46595e(TAG, "updateAccsMessage error,e--->[" + th2 + "],ex=" + th2.getStackTrace().toString(), new Object[0]);
                }
                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "updateAccsMessageFailed", th2.toString());
                if (0 != 0) {
                    sQLiteClosable.close();
                }
            } finally {
            }
        }
    }

    private void addMessage(String str, String str2, String str3, int i11, long j11, int i12, int i13) {
        String str4;
        int iHashCode;
        String str5;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("add sqlite3--->[");
        sb2.append(str);
        sb2.append("]");
        ALog.m46593d(TAG, sb2.toString(), new Object[0]);
        SQLiteClosable sQLiteClosable = null;
        try {
            str4 = "";
            if (TextUtils.isEmpty(str2)) {
                str5 = "";
                iHashCode = -1;
            } else {
                iHashCode = str2.hashCode();
                str5 = str2;
            }
            if (!TextUtils.isEmpty(str3)) {
                str4 = str3;
            }
            if (!messageStores.containsKey(str)) {
                messageStores.put(str, Integer.valueOf(iHashCode));
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m46596i(TAG, "addMessage,messageId=" + str + ",messageStores＝" + messageStores.toString(), new Object[0]);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.execSQL("INSERT INTO message VALUES(?,?,?,?,?,?,?,?,?,date('now'))", new Object[]{str, Integer.valueOf(i11), Integer.valueOf(iHashCode), 0, Long.valueOf(j11), Integer.valueOf(i12), str4, str5, Integer.valueOf(i13)});
                try {
                    writableDatabase.close();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.m46595e(TAG, "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                    }
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addMessageDBcloseFailed", th.toString());
                }
            }
            if (writableDatabase != null) {
                try {
                    writableDatabase.close();
                } catch (Throwable th4) {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.m46595e(TAG, "addMessage,db.close(),error,e--->[" + th4 + "]", new Object[0]);
                    }
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addMessageDBcloseFailed", th4.toString());
                }
            }
        } catch (Throwable th5) {
            th = th5;
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m46595e(TAG, "addMessage error,e--->[" + th + "]", new Object[0]);
                }
                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addMessageFailed", th.toString());
                if (0 != 0) {
                    try {
                        sQLiteClosable.close();
                    } catch (Throwable th6) {
                        th = th6;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.m46595e(TAG, "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addMessageDBcloseFailed", th.toString());
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean hasMessageDuplicate(java.lang.String r9, int r10) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            java.util.Map<java.lang.String, java.lang.Integer> r2 = org.android.agoo.message.MessageService.messageStores     // Catch: java.lang.Throwable -> L38
            boolean r2 = r2.containsKey(r9)     // Catch: java.lang.Throwable -> L38
            r3 = 1
            if (r2 == 0) goto L3d
            java.util.Map<java.lang.String, java.lang.Integer> r2 = org.android.agoo.message.MessageService.messageStores     // Catch: java.lang.Throwable -> L38
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L38
            boolean r2 = r2.containsValue(r4)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L3d
            com.taobao.accs.utl.ALog$Level r2 = com.taobao.accs.utl.ALog.Level.I     // Catch: java.lang.Throwable -> L38
            boolean r2 = com.taobao.accs.utl.ALog.isPrintLog(r2)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L3b
            java.lang.String r2 = "MessageService"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L38
            r4.<init>()     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = "addMessage,messageStores hasMessageDuplicate,msgid="
            r4.append(r5)     // Catch: java.lang.Throwable -> L38
            r4.append(r9)     // Catch: java.lang.Throwable -> L38
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L38
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L38
            com.taobao.accs.utl.ALog.m46596i(r2, r4, r5)     // Catch: java.lang.Throwable -> L38
            goto L3b
        L38:
            r4 = r0
            goto L86
        L3b:
            r2 = 1
            goto L3e
        L3d:
            r2 = 0
        L3e:
            android.database.sqlite.SQLiteOpenHelper r4 = r8.sqliteOpenHelper     // Catch: java.lang.Throwable -> L83
            android.database.sqlite.SQLiteDatabase r4 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L83
            if (r4 != 0) goto L4c
            if (r4 == 0) goto L4b
            r4.close()     // Catch: java.lang.Throwable -> L4b
        L4b:
            return r2
        L4c:
            java.lang.String r5 = "select count(1) from message where id = ? and body_code=? create_time< date('now','-1 day')"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
            r6.<init>()     // Catch: java.lang.Throwable -> L76
            java.lang.String r7 = ""
            r6.append(r7)     // Catch: java.lang.Throwable -> L76
            r6.append(r10)     // Catch: java.lang.Throwable -> L76
            java.lang.String r10 = r6.toString()     // Catch: java.lang.Throwable -> L76
            java.lang.String[] r9 = new java.lang.String[]{r9, r10}     // Catch: java.lang.Throwable -> L76
            android.database.Cursor r0 = r4.rawQuery(r5, r9)     // Catch: java.lang.Throwable -> L76
            if (r0 == 0) goto L79
            boolean r9 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L79
            int r9 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L76
            if (r9 <= 0) goto L79
            goto L7a
        L76:
        L77:
            r1 = r2
            goto L86
        L79:
            r3 = r2
        L7a:
            if (r0 == 0) goto L7f
            r0.close()     // Catch: java.lang.Throwable -> L91
        L7f:
            r4.close()     // Catch: java.lang.Throwable -> L91
            goto L91
        L83:
            r4 = r0
            goto L77
        L86:
            if (r0 == 0) goto L8b
            r0.close()     // Catch: java.lang.Throwable -> L90
        L8b:
            if (r4 == 0) goto L90
            r4.close()     // Catch: java.lang.Throwable -> L90
        L90:
            r3 = r1
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.message.MessageService.hasMessageDuplicate(java.lang.String, int):boolean");
    }
}
