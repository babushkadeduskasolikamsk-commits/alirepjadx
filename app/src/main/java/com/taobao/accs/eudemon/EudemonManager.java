package com.taobao.accs.eudemon;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes5.dex */
public class EudemonManager implements Handler.Callback {
    public static final int ACT_START = 0;
    public static final int ACT_STOP = -1;
    public static final String AGOO_PID = "agoo.pid";
    public static String AMPARAMS = "startservice -n {packname}/com.taobao.accs.ChannelService";
    private static final int BUF_SIZE = 100;
    private static final String DAEMON_STAT_FILE = "eudemon";
    public static final String EX_FILE_NAME = "DaemonServer";
    private static final String PID = "daemonserver.pid";
    private static final String PKG_INSTALL_DIR = "/data/data/";
    public static final String PROCESS_NAME = "runServer";
    private static final String TAG = "com.taobao.accs.eudemon.EudemonManager";
    private static final ReentrantLock lock = new ReentrantLock();
    private static EudemonManager soManager = null;
    private static int timeoutAlarmDay = 2500;
    private static int timeoutAlarmNight = 7200;
    private String abi;
    private String appKey;
    private String checkPackagePath;
    public boolean debugMode;
    private Context mContext;
    private String reportKey;
    private String reportLoc;
    private int sdkVersion;
    private String serverIp;
    private int serverPort;
    private int timeout;

    /* renamed from: ua */
    private String f38529ua = "tb_accs_eudemon_1.1.3";
    private boolean isTransparentProxy = true;
    private Handler hanlder = null;
    private HandlerThread handerThread = null;

    public EudemonManager(Context context, int i11, boolean z11) {
        this.mContext = null;
        this.timeout = 1800;
        this.debugMode = false;
        this.reportKey = "100001";
        String str = "";
        this.checkPackagePath = "";
        this.appKey = "21646297";
        this.sdkVersion = 0;
        this.serverIp = "100.69.165.28";
        this.reportLoc = "http://100.69.165.28/agoo/report";
        this.serverPort = 80;
        initHandler();
        AMPARAMS = "startservice -n {packname}/com.taobao.accs.ChannelService";
        this.mContext = context;
        this.timeout = i11;
        this.debugMode = z11;
        this.abi = getFieldReflectively(new Build(), "CPU_ABI");
        this.checkPackagePath = PKG_INSTALL_DIR + context.getPackageName();
        this.sdkVersion = Constants.SDK_VERSION_CODE;
        String[] appkey = UtilityImpl.getAppkey(this.mContext);
        if (appkey != null && appkey.length != 0) {
            str = appkey[0];
        }
        this.appKey = str;
        if (Utils.getMode(context) == 0) {
            this.serverIp = "agoodm.m.taobao.com";
            this.serverPort = 80;
            this.reportLoc = "http://agoodm.m.taobao.com/agoo/report";
            this.reportKey = "1009527";
            return;
        }
        if (Utils.getMode(context) == 1) {
            this.serverIp = "110.75.98.154";
            this.serverPort = 80;
            this.reportLoc = "http://agoodm.wapa.taobao.com/agoo/report";
            this.reportKey = "1009527";
            return;
        }
        this.serverIp = "100.69.168.33";
        this.serverPort = 80;
        this.reportLoc = "http://100.69.168.33/agoo/report";
        this.timeout = 60;
        this.reportKey = "9527";
    }

    public static void checkAndRenewPidFile(Context context) {
        FileWriter fileWriter;
        Throwable th2;
        int iMyPid;
        try {
            File file = new File(context.getFilesDir(), AGOO_PID);
            ALog.m46593d(TAG, "pid path:" + file.getAbsolutePath(), new Object[0]);
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            try {
                iMyPid = Process.myPid();
                fileWriter = new FileWriter(file);
            } catch (Throwable th3) {
                fileWriter = null;
                th2 = th3;
            }
            try {
                fileWriter.write(String.valueOf(iMyPid).toCharArray());
                try {
                    fileWriter.close();
                } catch (Throwable th4) {
                    ALog.m46594e(TAG, "error", th4, new Object[0]);
                }
            } catch (Throwable th5) {
                th2 = th5;
                try {
                    ALog.m46594e(TAG, "save pid error", th2, new Object[0]);
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Throwable th6) {
                            ALog.m46594e(TAG, "error", th6, new Object[0]);
                        }
                    }
                } catch (Throwable th7) {
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Throwable th8) {
                            ALog.m46594e(TAG, "error", th8, new Object[0]);
                        }
                    }
                    throw th7;
                }
            }
        } catch (Throwable th9) {
            ALog.m46594e(TAG, "error in create file", th9, new Object[0]);
        }
    }

    private String copyBinToFiles() throws IOException {
        File file = new File(this.mContext.getFilesDir(), EX_FILE_NAME);
        if (file.exists()) {
            file.delete();
        }
        ALog.m46599w(TAG, "open assets from = " + getAbiPath() + EX_FILE_NAME, new Object[0]);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        InputStream inputStreamOpen = null;
        try {
            try {
                if (this.debugMode) {
                    inputStreamOpen = this.mContext.getAssets().open(getAbiPath() + EX_FILE_NAME);
                    byte[] bArr = new byte[100];
                    while (true) {
                        int i11 = inputStreamOpen.read(bArr);
                        if (i11 <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                    }
                } else {
                    writeFileInRelease(fileOutputStream, file);
                }
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e11) {
                        ALog.m46594e(TAG, "error in close input file", e11, new Object[0]);
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e12) {
                    ALog.m46594e(TAG, "error in close io", e12, new Object[0]);
                }
            } catch (Exception e13) {
                ALog.m46594e(TAG, "error in copy daemon files", e13, new Object[0]);
                if (0 != 0) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e14) {
                        ALog.m46594e(TAG, "error in close input file", e14, new Object[0]);
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e15) {
                    ALog.m46594e(TAG, "error in close io", e15, new Object[0]);
                }
            }
            return file.getCanonicalPath();
        } finally {
        }
    }

    public static void createAlarm(Context context) {
        int i11 = Calendar.getInstance().get(11);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager != null) {
            PendingIntent intentForWakeup = getIntentForWakeup(context);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (i11 > 23 || i11 < 6) {
                ALog.m46599w(TAG, "time is night, do not wakeup cpu", new Object[0]);
                createNightAlarm(context, alarmManager, intentForWakeup, jElapsedRealtime);
            } else {
                ALog.m46599w(TAG, "time is daytime, wakeup cpu for keeping connecntion", new Object[0]);
                createDayAlarm(context, alarmManager, intentForWakeup, jElapsedRealtime);
            }
        }
    }

    private static void createDayAlarm(Context context, AlarmManager alarmManager, PendingIntent pendingIntent, long j11) {
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
            int i11 = timeoutAlarmDay;
            alarmManager.setRepeating(2, j11 + (i11 * 1000), i11 * 1000, pendingIntent);
        }
    }

    private static void createNightAlarm(Context context, AlarmManager alarmManager, PendingIntent pendingIntent, long j11) {
        alarmManager.cancel(pendingIntent);
        int i11 = timeoutAlarmNight;
        alarmManager.setRepeating(3, j11 + (i11 * 1000), i11 * 1000, pendingIntent);
    }

    private void doReportDaemonStat(String str, int i11, int i12, String str2, String str3, int i13) {
        UTMini.getInstance().commitEvent(66001, "EUDEMON_ENDSTAT", "AndroidVer=" + Build.VERSION.RELEASE + "&Model=" + Build.MODEL + "&AndroidSdk=" + Build.VERSION.SDK_INT + "&AccsVer=" + Constants.SDK_VERSION_CODE + "&Appkey=" + this.appKey + "&PullCount=" + str2 + "&Pid=" + str + "&StartTime=" + i11 + "&EndTime=" + i12 + "&ExitCode=" + str3 + "&AliveTime=" + i13);
    }

    public static boolean execShell(String str, String str2, StringBuilder sb2) throws InterruptedException, IOException {
        try {
            Process processExec = Runtime.getRuntime().exec("sh");
            DataInputStream dataInputStream = new DataInputStream(processExec.getInputStream());
            DataOutputStream dataOutputStream = new DataOutputStream(processExec.getOutputStream());
            if (str != null && !"".equals(str.trim())) {
                dataOutputStream.writeBytes("cd " + str + "\n");
            }
            dataOutputStream.writeBytes(str2 + " &\n");
            dataOutputStream.writeBytes("exit \n");
            dataOutputStream.flush();
            processExec.waitFor();
            byte[] bArr = new byte[dataInputStream.available()];
            dataInputStream.read(bArr);
            String str3 = new String(bArr);
            if (str3.length() == 0) {
                return true;
            }
            sb2.append(str3);
            return true;
        } catch (Exception e11) {
            sb2.append("Exception:" + e11.getMessage());
            return false;
        }
    }

    private String getAbiPath() {
        if (this.abi.startsWith("arm")) {
            return "armeabi/";
        }
        return this.abi + "/";
    }

    private String getAmParams() {
        return AMPARAMS.replaceAll("\\{packname\\}", this.mContext.getApplicationContext().getPackageName()) + " --user 0";
    }

    private String getBinParam() {
        StringBuilder sb2 = new StringBuilder();
        String str = PKG_INSTALL_DIR + this.mContext.getPackageName();
        sb2.append("-s \"" + str + "/lib/\" ");
        sb2.append("-n \"runServer\" ");
        sb2.append("-p \"" + getAmParams() + "\" ");
        sb2.append("-f \"" + str + "\" ");
        sb2.append("-t \"" + this.timeout + "\" ");
        sb2.append("-c \"agoo.pid\" ");
        if (this.checkPackagePath != null) {
            sb2.append("-P " + this.checkPackagePath + " ");
        }
        if (this.reportKey != null) {
            sb2.append("-K " + this.reportKey + " ");
        }
        if (this.f38529ua != null) {
            sb2.append("-U " + this.f38529ua + " ");
        }
        if (this.reportLoc != null) {
            sb2.append("-L " + this.reportLoc + " ");
        }
        sb2.append("-D " + getReportData() + " ");
        if (this.serverIp != null) {
            sb2.append("-I " + this.serverIp + " ");
        }
        if (this.serverPort > 0) {
            sb2.append("-O " + this.serverPort + " ");
        }
        String proxyHost = UtilityImpl.getProxyHost(this.mContext);
        int proxyPort = UtilityImpl.getProxyPort(this.mContext);
        if (proxyHost != null && proxyPort > 0) {
            sb2.append("-X " + proxyHost + " ");
            sb2.append("-Y " + proxyPort + " ");
        }
        if (this.isTransparentProxy) {
            sb2.append("-T ");
        }
        sb2.append("-Z ");
        return sb2.toString();
    }

    private static String getFieldReflectively(Build build, String str) {
        try {
            return Build.class.getField(str).get(build).toString();
        } catch (Throwable unused) {
            return "Unknown";
        }
    }

    public static EudemonManager getInstance(Context context, int i11, boolean z11) {
        try {
            try {
                ReentrantLock reentrantLock = lock;
                reentrantLock.lock();
                if (soManager == null) {
                    soManager = new EudemonManager(context, i11, z11);
                }
                reentrantLock.unlock();
            } catch (Exception e11) {
                ALog.m46594e(TAG, "getInstance", e11, new Object[0]);
                lock.unlock();
            }
            return soManager;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public static final PendingIntent getIntentForWakeup(Context context) {
        Intent intent = new Intent();
        intent.setAction(context.getApplicationContext().getPackageName() + ".intent.action.COCKROACH");
        intent.putExtra("cockroach", "cockroach-PPreotect");
        intent.putExtra("pack", context.getApplicationContext().getPackageName());
        return PendingIntent.getService(context, 0, intent, 134217728);
    }

    private String getReportData() {
        String deviceId = UtilityImpl.getDeviceId(this.mContext);
        if (TextUtils.isEmpty(deviceId)) {
            deviceId = "null";
        }
        String str = "{\"package\":\"" + this.mContext.getPackageName() + "\",\"appKey\":\"" + this.appKey + "\",\"utdid\":\"" + deviceId + "\",\"sdkVersion\":\"" + this.sdkVersion + "\"}";
        try {
            return URLEncoder.encode(str, com.adjust.sdk.Constants.ENCODING);
        } catch (Throwable unused) {
            ALog.m46595e(TAG, "getReportData failed for url encode, data:" + str, new Object[0]);
            return str;
        }
    }

    private void initHandler() {
        HandlerThread handlerThread = new HandlerThread("soManager-threads");
        this.handerThread = handlerThread;
        handlerThread.setPriority(5);
        this.handerThread.start();
        this.hanlder = new Handler(this.handerThread.getLooper(), this);
    }

    private void lauchIt(String str) throws InterruptedException, IOException {
        StringBuilder sb2 = new StringBuilder();
        execShell("", "chmod 500 " + str, sb2);
        execShell("", str + " " + getBinParam(), sb2);
        ALog.m46599w(TAG, str + " " + getBinParam(), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0183 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f A[Catch: IOException -> 0x0137, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0137, blocks: (B:44:0x0132, B:84:0x018f), top: B:110:0x0032 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0138 -> B:109:0x0192). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void reportDaemonStat() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.eudemon.EudemonManager.reportDaemonStat():void");
    }

    private void startInternal() {
        ALog.m46593d(TAG, "api level is:" + Build.VERSION.SDK_INT, new Object[0]);
        createAlarm(this.mContext);
        UTMini.getInstance().commitEvent(66001, "EUDEMON_START", "");
    }

    private void stopInternal() {
        File file = new File(PKG_INSTALL_DIR + this.mContext.getPackageName(), PID);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFileInRelease(java.io.FileOutputStream r9, java.io.File r10) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = r8.abi
            java.lang.String r0 = com.taobao.accs.eudemon.SoData.getData(r0)
            java.lang.String r1 = com.taobao.accs.eudemon.EudemonManager.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ">>>soDataSize:datasize:"
            r2.append(r3)
            int r3 = r0.length()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.taobao.accs.utl.ALog.m46593d(r1, r2, r4)
            byte[] r0 = r0.getBytes()
            byte[] r0 = android.util.Base64.decode(r0, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = ">>>soDataSize:"
            r2.append(r4)
            int r4 = r0.length
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.taobao.accs.utl.ALog.m46593d(r1, r2, r4)
            int r2 = r0.length
            if (r2 > 0) goto L47
            goto Laf
        L47:
            if (r9 != 0) goto L4a
            goto Laf
        L4a:
            android.os.StatFs r2 = new android.os.StatFs
            java.lang.String r10 = r10.getCanonicalPath()
            r2.<init>(r10)
            int r10 = r2.getBlockSize()
            int r2 = r2.getAvailableBlocks()
            long r4 = (long) r2
            long r6 = (long) r10
            long r6 = r6 * r4
            int r10 = r0.length
            long r4 = (long) r10
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 >= 0) goto L6b
            java.lang.String r9 = "Disk is not enough for writing this file"
            android.util.Log.e(r1, r9)
            return
        L6b:
            r10 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L97
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L93 java.io.IOException -> L97
            r10 = 100
            byte[] r0 = new byte[r10]     // Catch: java.lang.Throwable -> L7f java.io.IOException -> L81
        L75:
            int r2 = r1.read(r0, r3, r10)     // Catch: java.lang.Throwable -> L7f java.io.IOException -> L81
            if (r2 < 0) goto L83
            r9.write(r0, r3, r2)     // Catch: java.lang.Throwable -> L7f java.io.IOException -> L81
            goto L75
        L7f:
            r10 = move-exception
            goto Lb0
        L81:
            r10 = move-exception
            goto L9a
        L83:
            java.io.FileDescriptor r9 = r9.getFD()
            r9.sync()
            r1.close()     // Catch: java.io.IOException -> L8e
            return
        L8e:
            r9 = move-exception
            r9.printStackTrace()
            goto Laf
        L93:
            r0 = move-exception
            r1 = r10
            r10 = r0
            goto Lb0
        L97:
            r0 = move-exception
            r1 = r10
            r10 = r0
        L9a:
            java.lang.String r0 = com.taobao.accs.eudemon.EudemonManager.TAG     // Catch: java.lang.Throwable -> L7f
            java.lang.String r2 = "error in write files"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L7f
            com.taobao.accs.utl.ALog.m46594e(r0, r2, r10, r3)     // Catch: java.lang.Throwable -> L7f
            java.io.FileDescriptor r9 = r9.getFD()
            r9.sync()
            if (r1 == 0) goto Laf
            r1.close()     // Catch: java.io.IOException -> L8e
        Laf:
            return
        Lb0:
            java.io.FileDescriptor r9 = r9.getFD()
            r9.sync()
            if (r1 == 0) goto Lc1
            r1.close()     // Catch: java.io.IOException -> Lbd
            goto Lc1
        Lbd:
            r9 = move-exception
            r9.printStackTrace()
        Lc1:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.eudemon.EudemonManager.writeFileInRelease(java.io.FileOutputStream, java.io.File):void");
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            int i11 = message.what;
            if (i11 == 0) {
                startInternal();
            } else if (i11 == -1) {
                stopInternal();
            }
            return true;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "handleMessage error", th2, new Object[0]);
            return true;
        }
    }

    public void start() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        this.hanlder.sendMessage(messageObtain);
    }

    public void stop() {
        Message messageObtain = Message.obtain();
        messageObtain.what = -1;
        this.hanlder.sendMessage(messageObtain);
    }
}
