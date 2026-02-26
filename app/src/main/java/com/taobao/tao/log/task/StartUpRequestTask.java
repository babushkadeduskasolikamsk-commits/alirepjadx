package com.taobao.tao.log.task;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.StartupRequest;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.message.SendMessage;
import com.taobao.tao.log.monitor.TLogStage;
import com.taobao.tao.log.upload.UploaderInfo;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes5.dex */
public class StartUpRequestTask {
    private static String TAG = "TLOG.StartUpRequestTask";
    private static String dirName = "logStartUp";
    private static String fileName = "adapter.config";
    private static Integer min = 0;
    private static Integer max = 10000;
    private static OutputStream mOutputStream = null;
    private static Integer localSampling = 10000;

    private static Boolean defaultConfig() {
        int iIntValue = getRandom().intValue();
        return (iIntValue <= 0 || iIntValue > localSampling.intValue()) ? Boolean.FALSE : Boolean.TRUE;
    }

    public static void execute() {
        try {
            final Long lValueOf = Long.valueOf(System.currentTimeMillis());
            if (!isSendStartUp(TLogInitializer.getInstance().getContext(), TLogInitializer.getInstance().getAppVersion()).booleanValue()) {
                TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：不发送启动事件");
            } else {
                new Timer().schedule(new TimerTask() { // from class: com.taobao.tao.log.task.StartUpRequestTask.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, StartUpRequestTask.TAG, "启动事件：发送启动事件");
                            UploaderInfo uploadInfo = TLogInitializer.getInstance().getLogUploader().getUploadInfo();
                            StartupRequest startupRequest = new StartupRequest();
                            startupRequest.user = TLogInitializer.getInstance().getUserNick();
                            startupRequest.appVersion = TLogInitializer.getInstance().getAppVersion();
                            startupRequest.appKey = TLogInitializer.getInstance().getAppkey();
                            startupRequest.appId = TLogInitializer.getInstance().getAppId();
                            startupRequest.utdid = TLogInitializer.getUTDID();
                            startupRequest.opCode = "RDWP_STARTUP";
                            UploadTokenInfo uploadTokenInfo = new UploadTokenInfo();
                            startupRequest.tokenType = uploadInfo.type;
                            if (uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_OSS) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_ARUP) || uploadInfo.type.equals(TLogConstant.TOKEN_TYPE_CEPH)) {
                                uploadTokenInfo.put(TLogConstant.TOKEN_OSS_BUCKET_NAME_KEY, TLogInitializer.getInstance().ossBucketName);
                            }
                            startupRequest.tokenInfo = uploadTokenInfo;
                            startupRequest.osPlatform = ConstantDeviceInfo.APP_PLATFORM;
                            startupRequest.osVersion = Build.VERSION.RELEASE;
                            startupRequest.brand = Build.BRAND;
                            startupRequest.deviceModel = Build.MODEL;
                            startupRequest.ip = StartUpRequestTask.getLocalIpAddress();
                            startupRequest.clientTime = lValueOf;
                            RequestResult requestResultBuild = startupRequest.build();
                            if (requestResultBuild != null) {
                                SendMessage.send(TLogInitializer.getInstance().getContext(), requestResultBuild, Boolean.TRUE);
                            }
                        } catch (Exception e11) {
                            Log.e(StartUpRequestTask.TAG, "start up request build error", e11);
                            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, StartUpRequestTask.TAG, e11);
                        }
                    }
                }, 5000L);
            }
        } catch (Exception e11) {
            Log.e(TAG, "send startUpRequest error", e11);
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, TAG, e11);
        }
    }

    private static String getLocalConfig(Context context) throws Throwable {
        String str = read(getStorePath(context) + File.separator + fileName);
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getLocalIpAddress() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return "-";
        } catch (Exception e11) {
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_SEND, TAG, "启动事件：getLocalIpAddress 异常:" + e11.getMessage());
            return "-";
        }
    }

    private static Integer getRandom() {
        return Integer.valueOf((new Random().nextInt(max.intValue()) % ((max.intValue() - min.intValue()) + 1)) + min.intValue());
    }

    private static String getStorePath(Context context) {
        String str = context.getDir("tombstone", 0).getAbsolutePath() + File.separator + dirName;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    private static Boolean isSendStartUp(Context context, String str) throws Throwable {
        String localConfig = getLocalConfig(context);
        if (localConfig == null) {
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：文件内容不存在，执行随机采样");
            return updateConfig(str, context, defaultConfig());
        }
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：采样内容存在：" + localConfig);
        String[] strArrSplit = localConfig.split("\\^");
        if (strArrSplit.length <= 1) {
            return Boolean.FALSE;
        }
        String str2 = strArrSplit[0];
        try {
            Boolean boolValueOf = Boolean.valueOf(strArrSplit[1]);
            if (str2.equals(str)) {
                return boolValueOf;
            }
            TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：版本号变更了，更新采样：" + localConfig);
            return updateConfig(str, context, defaultConfig());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String read(java.lang.String r5) throws java.lang.Throwable {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r5)
            boolean r5 = r0.exists()
            r1 = 0
            if (r5 != 0) goto Ld
            return r1
        Ld:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            r5.<init>()     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.lang.String r0 = "utf-8"
            r3.<init>(r4, r0)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
        L23:
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            if (r0 == 0) goto L32
            r5.append(r0)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            goto L23
        L2d:
            r5 = move-exception
            r1 = r2
            goto L47
        L30:
            r5 = move-exception
            goto L3e
        L32:
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L30
            r2.close()     // Catch: java.lang.Exception -> L39
        L39:
            return r5
        L3a:
            r5 = move-exception
            goto L47
        L3c:
            r5 = move-exception
            r2 = r1
        L3e:
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L46
            r2.close()     // Catch: java.lang.Exception -> L46
        L46:
            return r1
        L47:
            if (r1 == 0) goto L4c
            r1.close()     // Catch: java.lang.Exception -> L4c
        L4c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.tao.log.task.StartUpRequestTask.read(java.lang.String):java.lang.String");
    }

    private static Boolean serverConfig(Integer num) {
        Integer random = getRandom();
        return num != null ? num.equals(0) ? Boolean.FALSE : (random.intValue() <= 0 || random.intValue() > num.intValue()) ? Boolean.FALSE : Boolean.TRUE : defaultConfig();
    }

    private static synchronized Boolean updateConfig(String str, Context context, Boolean bool) {
        writeToLocalConfig(context, str + "^" + bool);
        return bool;
    }

    public static void updateSample(Integer num) {
        if (num == null) {
            return;
        }
        localSampling = num;
        TLogInitializer.getInstance().gettLogMonitor().stageInfo(TLogStage.MSG_PULL, TAG, "启动事件：收到服务端采样配置,更新采样：" + num);
        updateConfig(TLogInitializer.getInstance().getAppVersion(), TLogInitializer.getInstance().getContext(), serverConfig(num));
    }

    private static void write(String str, String str2) throws IOException {
        OutputStream outputStream;
        if (mOutputStream == null) {
            try {
                mOutputStream = new FileOutputStream(str);
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            }
        }
        try {
            try {
                mOutputStream.write(str2.getBytes(Constants.ENCODING));
                mOutputStream.flush();
                outputStream = mOutputStream;
                if (outputStream == null) {
                    return;
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                outputStream = mOutputStream;
                if (outputStream == null) {
                    return;
                }
            }
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            OutputStream outputStream2 = mOutputStream;
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (Exception unused2) {
                }
            }
            throw th2;
        }
    }

    private static void writeToLocalConfig(Context context, String str) throws IOException {
        write(getStorePath(context) + File.separator + fileName, str);
    }
}
