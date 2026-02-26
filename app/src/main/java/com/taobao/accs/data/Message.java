package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.p119ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.MessageStreamBuilder;
import com.taobao.accs.utl.RomInfoCollecter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.orange.OConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.json.JSONException;

/* loaded from: classes.dex */
public class Message {
    public static int CONTROL_MAX_RETRY_TIMES = 5;
    public static final int EXT_HEADER_VALUE_MAX_LEN = 1023;
    public static final int FLAG_ACK_TYPE = 32;
    public static final int FLAG_BIZ_RET = 64;
    public static final int FLAG_DATA_TYPE = 32768;
    public static final int FLAG_ERR = 4096;
    public static final int FLAG_REQ_BIT1 = 16384;
    public static final int FLAG_REQ_BIT2 = 8192;
    public static final int FLAG_RET = 2048;
    public static final String KEY_BINDAPP = "ctrl_bindapp";
    public static final String KEY_BINDSERVICE = "ctrl_bindservice";
    public static final String KEY_BINDUSER = "ctrl_binduser";
    public static final String KEY_UNBINDAPP = "ctrl_unbindapp";
    public static final String KEY_UNBINDSERVICE = "ctrl_unbindservice";
    public static final String KEY_UNBINDUSER = "ctrl_unbinduser";
    public static final int MAX_RETRY_TIMES = 3;
    private static final String TAG = "Msg";
    static long baseMessageId = 1;
    public String cunstomDataId;
    byte[] data;
    public String dataId;
    short dataLength;
    Map<Integer, String> extHeader;
    short extHeaderLength;
    short flags;
    public URL host;
    transient NetPerformanceMonitor netPerformanceMonitor;
    int node;
    long sendTime;
    String source;
    byte sourceLength;
    public long startSendTime;
    String target;
    byte targetLength;
    short totalLength;
    public boolean isAck = false;
    public boolean force = false;
    public boolean isCancel = false;
    byte compress = 0;
    byte noUse = 0;
    int type = -1;
    String packageName = null;
    public Integer command = null;
    Integer updateDevice = 0;
    String appKey = null;
    public String appSign = null;
    Integer osType = null;
    String osVersion = null;
    String venderOsName = null;
    String venderOsVersion = null;
    String exts = null;
    String appVersion = null;
    Integer sdkVersion = null;
    String ttid = null;
    String macAddress = null;
    public String userinfo = null;
    public String serviceId = null;
    String model = null;
    String brand = null;
    String imei = null;
    String imsi = null;
    String notifyEnable = null;
    public long delyTime = 0;
    public int retryTimes = 0;
    public int timeout = 40000;
    public String bizId = null;
    String tag = null;

    /* loaded from: classes5.dex */
    public static class MsgResType {
        public static final int INVALID = -1;
        public static final int NEED_ACK = 1;
        public static final int NO_ACK = 0;

        public static String name(int i11) {
            return i11 != 0 ? i11 != 1 ? "INVALID" : "NEED_ACK" : "NO_ACK";
        }

        public static int valueOf(int i11) {
            return i11 != 0 ? 1 : 0;
        }
    }

    /* loaded from: classes5.dex */
    public static class MsgType {
        public static final int CONTROL = 0;
        public static final int DATA = 1;
        public static final int HANDSHAKE = 3;
        public static final int INVALID = -1;
        public static final int PING = 2;

        public static String name(int i11) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? "INVALID" : "HANDSHAKE" : "PING" : "DATA" : "CONTROL";
        }

        public static int valueOf(int i11) {
            int i12 = 1;
            if (i11 != 1) {
                i12 = 2;
                if (i11 != 2) {
                    i12 = 3;
                    if (i11 != 3) {
                        return 0;
                    }
                }
            }
            return i12;
        }
    }

    public enum ReqType {
        DATA,
        ACK,
        REQ,
        RES;

        public static ReqType valueOf(int i11) {
            return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? DATA : RES : REQ : ACK : DATA;
        }
    }

    private Message() {
        synchronized (Message.class) {
            long j11 = baseMessageId;
            baseMessageId = 1 + j11;
            this.dataId = String.valueOf(j11);
        }
        this.startSendTime = System.currentTimeMillis();
    }

    public static Message BuildPing(boolean z11, int i11) {
        Message message = new Message();
        message.type = 2;
        message.command = 201;
        message.force = z11;
        message.delyTime = i11;
        return message;
    }

    public static Message buildBindApp(BaseConnection baseConnection, Context context, Intent intent) {
        Message messageBuildBindApp = null;
        try {
            String stringExtra = intent.getStringExtra(Constants.KEY_PACKAGE_NAME);
            String stringExtra2 = intent.getStringExtra("userInfo");
            String stringExtra3 = intent.getStringExtra("appKey");
            String stringExtra4 = intent.getStringExtra("ttid");
            String stringExtra5 = intent.getStringExtra(Constants.KEY_SID);
            String stringExtra6 = intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE);
            messageBuildBindApp = buildBindApp(context, baseConnection.mConfigTag, stringExtra3, intent.getStringExtra("app_sercet"), stringExtra, stringExtra4, intent.getStringExtra("appVersion"), stringExtra5, stringExtra2, stringExtra6);
            setControlHost(baseConnection, context, messageBuildBindApp);
            return messageBuildBindApp;
        } catch (Exception e11) {
            ALog.m46595e(TAG, "buildBindApp", e11.getMessage());
            return messageBuildBindApp;
        }
    }

    public static Message buildBindService(BaseConnection baseConnection, Context context, Intent intent) {
        Message messageBuildBindService = null;
        try {
            messageBuildBindService = buildBindService(context, intent.getStringExtra(Constants.KEY_PACKAGE_NAME), intent.getStringExtra("appKey"), intent.getStringExtra("serviceId"), intent.getStringExtra(Constants.KEY_SID), intent.getStringExtra("userInfo"), intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE));
            messageBuildBindService.tag = baseConnection.mConfigTag;
            setControlHost(baseConnection, context, messageBuildBindService);
            return messageBuildBindService;
        } catch (Exception e11) {
            ALog.m46594e(TAG, "buildBindService", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildBindService;
        }
    }

    public static Message buildBindUser(BaseConnection baseConnection, Context context, Intent intent) {
        Message messageBuildBindUser = null;
        try {
            messageBuildBindUser = buildBindUser(context, intent.getStringExtra(Constants.KEY_PACKAGE_NAME), intent.getStringExtra("appKey"), intent.getStringExtra(Constants.KEY_SID), intent.getStringExtra("userInfo"), intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE));
            if (messageBuildBindUser == null) {
                return messageBuildBindUser;
            }
            messageBuildBindUser.tag = baseConnection.mConfigTag;
            setControlHost(baseConnection, context, messageBuildBindUser);
            return messageBuildBindUser;
        } catch (Exception e11) {
            ALog.m46594e(TAG, "buildBindUser", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildBindUser;
        }
    }

    public static Message buildHandshake(String str) {
        Message message = new Message();
        message.type(3, ReqType.DATA, 1);
        message.packageName = str;
        message.target = Constants.TARGET_CONTROL;
        message.command = 200;
        return message;
    }

    public static Message buildParameterError(String str, int i11) {
        Message message = new Message();
        message.type(1, ReqType.ACK, 0);
        message.command = Integer.valueOf(i11);
        message.packageName = str;
        return message;
    }

    public static Message buildPushAck(BaseConnection baseConnection, String str, String str2, String str3, boolean z11, short s11, String str4, Map<Integer, String> map) {
        Message message = new Message();
        message.node = 1;
        message.setPushAckFlag(s11, z11);
        message.source = str;
        message.target = str2;
        message.dataId = str3;
        message.isAck = true;
        message.extHeader = map;
        try {
            try {
                if (TextUtils.isEmpty(str4)) {
                    message.host = new URL(baseConnection.getHost(GlobalClientInfo.getContext(), null));
                } else {
                    message.host = new URL(str4);
                }
                message.tag = baseConnection.mConfigTag;
                if (message.host == null) {
                    message.host = new URL(baseConnection.getHost(GlobalClientInfo.getContext(), null));
                    return message;
                }
            } catch (Throwable th2) {
                try {
                    ALog.m46594e(TAG, "buildPushAck", th2, new Object[0]);
                    if (message.host == null) {
                        message.host = new URL(baseConnection.getHost(GlobalClientInfo.getContext(), null));
                    }
                } catch (Throwable th3) {
                    if (message.host == null) {
                        try {
                            message.host = new URL(baseConnection.getHost(GlobalClientInfo.getContext(), null));
                        } catch (MalformedURLException e11) {
                            e11.printStackTrace();
                        }
                    }
                    throw th3;
                }
            }
        } catch (MalformedURLException e12) {
            e12.printStackTrace();
        }
        return message;
    }

    public static Message buildRequest(BaseConnection baseConnection, Context context, String str, String str2, ACCSManager.AccsRequest accsRequest, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.REQ, 1);
        message.command = 100;
        message.packageName = str;
        message.serviceId = accsRequest.serviceId;
        message.userinfo = accsRequest.userId;
        message.data = accsRequest.data;
        String str3 = TextUtils.isEmpty(accsRequest.targetServiceName) ? accsRequest.serviceId : accsRequest.targetServiceName;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Constants.TARGET_SERVICE_PRE);
        sb2.append(str3);
        sb2.append("|");
        String str4 = accsRequest.target;
        if (str4 == null) {
            str4 = "";
        }
        sb2.append(str4);
        message.target = sb2.toString();
        message.cunstomDataId = accsRequest.dataId;
        message.bizId = accsRequest.businessId;
        message.tag = baseConnection.mConfigTag;
        int i11 = accsRequest.timeout;
        if (i11 > 0) {
            message.timeout = i11;
        }
        if (z11) {
            setUnit(baseConnection, context, message, accsRequest);
        } else {
            message.host = accsRequest.host;
        }
        fillExtHeader(context, message, GlobalClientInfo.getInstance(context).getSid(baseConnection.mConfigTag), GlobalClientInfo.getInstance(context).getUserId(baseConnection.mConfigTag), GlobalClientInfo.mCookieSec, accsRequest.businessId, accsRequest.tag);
        NetPerformanceMonitor netPerformanceMonitor = new NetPerformanceMonitor();
        message.netPerformanceMonitor = netPerformanceMonitor;
        netPerformanceMonitor.setDataId(accsRequest.dataId);
        message.netPerformanceMonitor.setServiceId(accsRequest.serviceId);
        message.netPerformanceMonitor.setHost(message.host.toString());
        message.tag = baseConnection.mConfigTag;
        return message;
    }

    public static Message buildSendData(BaseConnection baseConnection, Context context, String str, String str2, ACCSManager.AccsRequest accsRequest) {
        return buildSendData(baseConnection, context, str, str2, accsRequest, true);
    }

    public static Message buildUnbindApp(BaseConnection baseConnection, Context context, Intent intent) {
        ALog.m46595e(TAG, "buildUnbindApp1" + UtilityImpl.getStackMsg(new Exception()), new Object[0]);
        Message messageBuildUnbindApp = null;
        try {
            messageBuildUnbindApp = buildUnbindApp(baseConnection, context, intent.getStringExtra(Constants.KEY_PACKAGE_NAME), intent.getStringExtra(Constants.KEY_SID), intent.getStringExtra("userInfo"), intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE));
            setControlHost(baseConnection, context, messageBuildUnbindApp);
            return messageBuildUnbindApp;
        } catch (Exception e11) {
            ALog.m46595e(TAG, "buildUnbindApp1", e11.getMessage());
            return messageBuildUnbindApp;
        }
    }

    public static Message buildUnbindService(BaseConnection baseConnection, Context context, Intent intent) {
        Message messageBuildUnbindService = null;
        try {
            messageBuildUnbindService = buildUnbindService(context, intent.getStringExtra(Constants.KEY_PACKAGE_NAME), intent.getStringExtra("appKey"), intent.getStringExtra("serviceId"), intent.getStringExtra(Constants.KEY_SID), intent.getStringExtra("userInfo"), intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE));
            messageBuildUnbindService.tag = baseConnection.mConfigTag;
            setControlHost(baseConnection, context, messageBuildUnbindService);
            return messageBuildUnbindService;
        } catch (Exception e11) {
            ALog.m46594e(TAG, "buildUnbindService", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildUnbindService;
        }
    }

    public static Message buildUnbindUser(BaseConnection baseConnection, Context context, Intent intent) {
        Message messageBuildUnbindUser = null;
        try {
            messageBuildUnbindUser = buildUnbindUser(context, intent.getStringExtra(Constants.KEY_PACKAGE_NAME), intent.getStringExtra("appKey"), intent.getStringExtra(Constants.KEY_SID), intent.getStringExtra("userInfo"), intent.getStringExtra(Constants.KEY_ANTI_BRUSH_COOKIE));
            messageBuildUnbindUser.tag = baseConnection.mConfigTag;
            setControlHost(baseConnection, context, messageBuildUnbindUser);
            return messageBuildUnbindUser;
        } catch (Exception e11) {
            ALog.m46594e(TAG, "buildUnbindUser", e11, new Object[0]);
            e11.printStackTrace();
            return messageBuildUnbindUser;
        }
    }

    private static void fillExtHeader(Context context, Message message, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str5) && str3 == null) {
            return;
        }
        message.extHeader = new HashMap();
        if (str4 != null && UtilityImpl.getByteLen(str4) <= 1023) {
            message.extHeader.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_BUSINESS.ordinal()), str4);
        }
        if (str != null && UtilityImpl.getByteLen(str) <= 1023) {
            message.extHeader.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_SID.ordinal()), str);
        }
        if (str2 != null && UtilityImpl.getByteLen(str2) <= 1023) {
            message.extHeader.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_USERID.ordinal()), str2);
        }
        if (str5 != null && UtilityImpl.getByteLen(str5) <= 1023) {
            message.extHeader.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_TAG.ordinal()), str5);
        }
        if (str3 == null || UtilityImpl.getByteLen(str3) > 1023) {
            return;
        }
        message.extHeader.put(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_COOKIE.ordinal()), str3);
    }

    private String getTag() {
        return TAG + "_" + this.tag;
    }

    private static void setControlHost(BaseConnection baseConnection, Context context, Message message) {
        try {
            message.host = new URL(baseConnection.getHost(context, null));
        } catch (Exception e11) {
            ALog.m46594e(TAG, "setControlHost", e11, new Object[0]);
        }
    }

    private void setPushAckFlag(short s11, boolean z11) {
        this.type = 1;
        short s12 = (short) (((short) (((short) (((short) (s11 & (-16385))) | 8192)) & (-2049))) & (-65));
        this.flags = s12;
        if (z11) {
            this.flags = (short) (s12 | 32);
        }
    }

    private static void setUnit(BaseConnection baseConnection, Context context, Message message, ACCSManager.AccsRequest accsRequest) {
        URL url = accsRequest.host;
        if (url != null) {
            message.host = url;
            return;
        }
        try {
            message.host = new URL(baseConnection.getHost(context, null));
        } catch (MalformedURLException e11) {
            ALog.m46594e(TAG, "setUnit", e11, new Object[0]);
            e11.printStackTrace();
        }
    }

    private void type(int i11, ReqType reqType, int i12) {
        this.type = i11;
        if (i11 != 2) {
            this.flags = (short) (((((i11 & 1) << 4) | (reqType.ordinal() << 2)) | i12) << 11);
        }
    }

    public byte[] build(Context context, int i11) throws IOException {
        byte[] bytes;
        try {
            buildData(context);
        } catch (UnsupportedEncodingException e11) {
            ALog.m46594e(getTag(), "build2", e11, new Object[0]);
        } catch (JSONException e12) {
            ALog.m46594e(getTag(), "build1", e12, new Object[0]);
        }
        byte[] bArr = this.data;
        String str = bArr != null ? new String(bArr) : "";
        compressData();
        if (!this.isAck) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(UtilityImpl.getDeviceId(context));
            sb2.append("|");
            sb2.append(this.packageName);
            sb2.append("|");
            String str2 = this.serviceId;
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append("|");
            String str3 = this.userinfo;
            if (str3 == null) {
                str3 = "";
            }
            sb2.append(str3);
            this.source = sb2.toString();
        }
        try {
            bytes = (this.dataId + "").getBytes(OConstant.UTF_8);
            this.sourceLength = (byte) this.source.getBytes(OConstant.UTF_8).length;
            this.targetLength = (byte) this.target.getBytes(OConstant.UTF_8).length;
        } catch (Exception e13) {
            e13.printStackTrace();
            ALog.m46594e(getTag(), "build3", e13, new Object[0]);
            bytes = (this.dataId + "").getBytes();
            this.sourceLength = (byte) this.source.getBytes().length;
            this.targetLength = (byte) this.target.getBytes().length;
        }
        short extHeaderLen = getExtHeaderLen(this.extHeader);
        int length = this.targetLength + 4 + this.sourceLength + 1 + bytes.length;
        byte[] bArr2 = this.data;
        short length2 = (short) (length + (bArr2 == null ? 0 : bArr2.length) + extHeaderLen + 2);
        this.dataLength = length2;
        this.totalLength = (short) (length2 + 2);
        MessageStreamBuilder messageStreamBuilder = new MessageStreamBuilder(this.totalLength + 6);
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            ALog.m46593d(getTag(), "Build Message", Constants.KEY_DATA_ID, new String(bytes));
        }
        try {
            messageStreamBuilder.writeByte((byte) (this.compress | 32));
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tversion:2 compress:" + ((int) this.compress), new Object[0]);
            }
            if (i11 == 0) {
                messageStreamBuilder.writeByte(ByteCompanionObject.MIN_VALUE);
                if (ALog.isPrintLog(level)) {
                    ALog.m46593d(getTag(), "\tflag: 0x80", new Object[0]);
                }
            } else {
                messageStreamBuilder.writeByte((byte) 64);
                if (ALog.isPrintLog(level)) {
                    ALog.m46593d(getTag(), "\tflag: 0x40", new Object[0]);
                }
            }
            messageStreamBuilder.writeShort(this.totalLength);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\ttotalLength:" + ((int) this.totalLength), new Object[0]);
            }
            messageStreamBuilder.writeShort(this.dataLength);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tdataLength:" + ((int) this.dataLength), new Object[0]);
            }
            messageStreamBuilder.writeShort(this.flags);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tflags:" + Integer.toHexString(this.flags), new Object[0]);
            }
            messageStreamBuilder.writeByte(this.targetLength);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\ttargetLength:" + ((int) this.targetLength), new Object[0]);
            }
            messageStreamBuilder.write(this.target.getBytes(OConstant.UTF_8));
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\ttarget:" + new String(this.target), new Object[0]);
            }
            messageStreamBuilder.writeByte(this.sourceLength);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tsourceLength:" + ((int) this.sourceLength), new Object[0]);
            }
            messageStreamBuilder.write(this.source.getBytes(OConstant.UTF_8));
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tsource:" + new String(this.source), new Object[0]);
            }
            messageStreamBuilder.writeByte((byte) bytes.length);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tdataIdLength:" + bytes.length, new Object[0]);
            }
            messageStreamBuilder.write(bytes);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\tdataId:" + new String(bytes), new Object[0]);
            }
            messageStreamBuilder.writeShort(extHeaderLen);
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(getTag(), "\textHeader len:" + ((int) extHeaderLen), new Object[0]);
            }
            Map<Integer, String> map = this.extHeader;
            if (map != null) {
                for (Integer num : map.keySet()) {
                    int iIntValue = num.intValue();
                    String str4 = this.extHeader.get(num);
                    if (!TextUtils.isEmpty(str4)) {
                        messageStreamBuilder.writeShort((short) ((((short) iIntValue) << 10) | ((short) (str4.getBytes(OConstant.UTF_8).length & EXT_HEADER_VALUE_MAX_LEN))));
                        messageStreamBuilder.write(str4.getBytes(OConstant.UTF_8));
                        if (ALog.isPrintLog(ALog.Level.D)) {
                            ALog.m46593d(getTag(), "\textHeader key:" + iIntValue + " value:" + str4, new Object[0]);
                        }
                    }
                }
            }
            byte[] bArr3 = this.data;
            if (bArr3 != null) {
                messageStreamBuilder.write(bArr3);
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(getTag(), "\toriData:" + str, new Object[0]);
            }
            messageStreamBuilder.flush();
        } catch (IOException e14) {
            ALog.m46594e(getTag(), "build4", e14, new Object[0]);
        }
        byte[] byteArray = messageStreamBuilder.toByteArray();
        try {
            messageStreamBuilder.close();
        } catch (IOException e15) {
            ALog.m46594e(getTag(), "build5", e15, new Object[0]);
        }
        return byteArray;
    }

    public void buildData(Context context) throws JSONException, UnsupportedEncodingException {
        Integer num = this.command;
        if (num == null || num.intValue() == 100 || this.command.intValue() == 102) {
            return;
        }
        this.data = new JsonUtility.JsonObjectBuilder().put("command", this.command.intValue() == 100 ? null : this.command).put("appKey", this.appKey).put(Constants.KEY_OS_TYPE, this.osType).put(Constants.KEY_SECURITY_SIGN, this.appSign).put(Constants.KEY_SDK_VERSION, this.sdkVersion).put("appVersion", this.appVersion).put("ttid", this.ttid).put("model", this.model).put(Constants.KEY_BRAND, this.brand).put(Constants.KEY_IMEI, this.imei).put(Constants.KEY_IMSI, this.imsi).put(Constants.KEY_OS_VERSION, this.osVersion).put(Constants.KEY_EXTS, this.exts).build().toString().getBytes(OConstant.UTF_8);
    }

    public void compressData() throws IOException {
        GZIPOutputStream gZIPOutputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            try {
                if (this.data == null) {
                    return;
                }
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(this.data);
                        gZIPOutputStream.finish();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray != null && byteArray.length < this.data.length) {
                            this.data = byteArray;
                            this.compress = (byte) 1;
                        }
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            Log.e(getTag(), th2.toString());
                            th2.printStackTrace();
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        } catch (Throwable th4) {
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (Exception unused) {
                                    throw th4;
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    gZIPOutputStream = null;
                    th2 = th5;
                }
            } catch (Throwable th6) {
                gZIPOutputStream = null;
                th2 = th6;
                byteArrayOutputStream = null;
            }
        } catch (Exception unused2) {
        }
    }

    public String getDataId() {
        return this.dataId;
    }

    public long getDelyTime() {
        return this.delyTime;
    }

    public short getExtHeaderLen(Map<Integer, String> map) {
        short length = 0;
        if (map != null) {
            try {
                for (Integer num : map.keySet()) {
                    num.intValue();
                    String str = map.get(num);
                    if (!TextUtils.isEmpty(str)) {
                        length = (short) (length + ((short) (str.getBytes(OConstant.UTF_8).length & EXT_HEADER_VALUE_MAX_LEN)) + 2);
                    }
                }
                return length;
            } catch (Exception e11) {
                e11.toString();
            }
        }
        return length;
    }

    public int getIntDataId() {
        try {
            return !this.isAck ? Integer.valueOf(this.dataId).intValue() : -((int) baseMessageId);
        } catch (Exception unused) {
            ALog.m46599w(TAG, "parse int dataId error " + this.dataId, new Object[0]);
            return -1;
        }
    }

    public NetPerformanceMonitor getNetPermanceMonitor() {
        return this.netPerformanceMonitor;
    }

    public int getNode() {
        return this.node;
    }

    public String getPackageName() {
        String str = this.packageName;
        return str == null ? "" : str;
    }

    public int getRetryTimes() {
        return this.retryTimes;
    }

    public int getType() {
        return this.type;
    }

    public boolean isControlFrame() {
        return Constants.TARGET_CONTROL.equals(this.target);
    }

    public boolean isTimeOut() {
        boolean z11 = (System.currentTimeMillis() - this.startSendTime) + this.delyTime >= ((long) this.timeout);
        if (z11) {
            ALog.m46595e(getTag(), "delay time:" + this.delyTime + " beforeSendTime:" + (System.currentTimeMillis() - this.startSendTime) + " timeout" + this.timeout, new Object[0]);
        }
        return z11;
    }

    public void printByte(byte[] bArr) {
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(getTag(), "len:" + bArr.length, new Object[0]);
            if (bArr.length < 512) {
                String str = "";
                for (byte b11 : bArr) {
                    str = str + Integer.toHexString(b11 & UByte.MAX_VALUE) + " ";
                }
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m46593d(getTag(), str, new Object[0]);
                }
            }
        }
    }

    public void setSendTime(long j11) {
        this.sendTime = j11;
    }

    public static Message buildSendData(BaseConnection baseConnection, Context context, String str, String str2, ACCSManager.AccsRequest accsRequest, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.DATA, 1);
        message.command = 100;
        message.packageName = str;
        message.serviceId = accsRequest.serviceId;
        message.userinfo = accsRequest.userId;
        message.data = accsRequest.data;
        String str3 = TextUtils.isEmpty(accsRequest.targetServiceName) ? accsRequest.serviceId : accsRequest.targetServiceName;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Constants.TARGET_SERVICE_PRE);
        sb2.append(str3);
        sb2.append("|");
        String str4 = accsRequest.target;
        if (str4 == null) {
            str4 = "";
        }
        sb2.append(str4);
        message.target = sb2.toString();
        message.cunstomDataId = accsRequest.dataId;
        message.bizId = accsRequest.businessId;
        int i11 = accsRequest.timeout;
        if (i11 > 0) {
            message.timeout = i11;
        }
        if (z11) {
            setUnit(baseConnection, context, message, accsRequest);
        } else {
            message.host = accsRequest.host;
        }
        fillExtHeader(context, message, GlobalClientInfo.getInstance(context).getSid(baseConnection.mConfigTag), GlobalClientInfo.getInstance(context).getUserId(baseConnection.mConfigTag), GlobalClientInfo.mCookieSec, accsRequest.businessId, accsRequest.tag);
        NetPerformanceMonitor netPerformanceMonitor = new NetPerformanceMonitor();
        message.netPerformanceMonitor = netPerformanceMonitor;
        netPerformanceMonitor.setDataId(accsRequest.dataId);
        message.netPerformanceMonitor.setServiceId(accsRequest.serviceId);
        message.netPerformanceMonitor.setHost(message.host.toString());
        message.tag = baseConnection.mConfigTag;
        return message;
    }

    public static Message buildUnbindApp(BaseConnection baseConnection, Context context, String str, String str2, String str3, String str4) {
        Message message = null;
        try {
            ALog.m46595e(TAG, "buildUnbindApp" + UtilityImpl.getStackMsg(new Exception()), new Object[0]);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Message message2 = new Message();
            try {
                message2.node = 1;
                message2.type(1, ReqType.DATA, 1);
                message2.packageName = str;
                message2.target = Constants.TARGET_CONTROL;
                message2.command = 2;
                message2.packageName = str;
                message2.sdkVersion = Integer.valueOf(Constants.SDK_VERSION_CODE);
                message2.cunstomDataId = KEY_UNBINDAPP;
                setControlHost(baseConnection, context, message2);
                return message2;
            } catch (Exception e11) {
                e = e11;
                message = message2;
                ALog.m46595e(TAG, "buildUnbindApp", e.getMessage());
                return message;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    public static Message buildBindUser(Context context, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.DATA, 1);
        message.packageName = str;
        message.userinfo = str4;
        message.target = Constants.TARGET_CONTROL;
        message.command = 3;
        message.packageName = str;
        message.userinfo = str4;
        message.sdkVersion = Integer.valueOf(Constants.SDK_VERSION_CODE);
        message.cunstomDataId = KEY_BINDUSER;
        return message;
    }

    public static Message buildUnbindUser(Context context, String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.DATA, 1);
        message.packageName = str;
        message.target = Constants.TARGET_CONTROL;
        message.command = 4;
        message.sdkVersion = Integer.valueOf(Constants.SDK_VERSION_CODE);
        message.cunstomDataId = KEY_UNBINDUSER;
        return message;
    }

    public static Message buildBindApp(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (TextUtils.isEmpty(str4)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.DATA, 1);
        message.osType = 1;
        message.osVersion = Build.VERSION.SDK_INT + "";
        message.packageName = str4;
        message.target = Constants.TARGET_CONTROL;
        message.command = 1;
        message.appKey = str2;
        message.appSign = UtilityImpl.getAppsign(context, str2, str3, UtilityImpl.getDeviceId(context), str);
        message.sdkVersion = Integer.valueOf(Constants.SDK_VERSION_CODE);
        message.appVersion = str6;
        message.packageName = str4;
        message.ttid = str5;
        message.model = Build.MODEL;
        message.brand = Build.BRAND;
        message.cunstomDataId = KEY_BINDAPP;
        message.tag = str;
        message.exts = new JsonUtility.JsonObjectBuilder().put("notifyEnable", UtilityImpl.isNotificationEnabled(context)).put("romInfo", RomInfoCollecter.getCollecter().collect()).build().toString();
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            message.imei = telephonyManager != null ? telephonyManager.getDeviceId() : null;
            message.imsi = telephonyManager != null ? telephonyManager.getSubscriberId() : null;
            return message;
        } catch (Throwable th2) {
            ALog.m46599w(TAG, "buildBindApp imei", th2.getMessage());
            return message;
        }
    }

    public static Message buildBindService(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.DATA, 1);
        message.packageName = str;
        message.serviceId = str3;
        message.target = Constants.TARGET_CONTROL;
        message.command = 5;
        message.packageName = str;
        message.serviceId = str3;
        message.sdkVersion = Integer.valueOf(Constants.SDK_VERSION_CODE);
        message.cunstomDataId = KEY_BINDSERVICE;
        return message;
    }

    public static Message buildUnbindService(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return null;
        }
        Message message = new Message();
        message.node = 1;
        message.type(1, ReqType.DATA, 1);
        message.packageName = str;
        message.serviceId = str3;
        message.target = Constants.TARGET_CONTROL;
        message.command = 6;
        message.packageName = str;
        message.serviceId = str3;
        message.sdkVersion = Integer.valueOf(Constants.SDK_VERSION_CODE);
        message.cunstomDataId = KEY_UNBINDSERVICE;
        return message;
    }
}
