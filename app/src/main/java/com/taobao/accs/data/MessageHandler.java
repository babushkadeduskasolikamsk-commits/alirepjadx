package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.antibrush.AntiBrush;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.p119ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p119ut.monitor.TrafficsMonitor;
import com.taobao.accs.p119ut.statistics.BindAppStatistic;
import com.taobao.accs.p119ut.statistics.BindUserStatistic;
import com.taobao.accs.p119ut.statistics.ReceiveMsgStat;
import com.taobao.accs.p119ut.statistics.SendAckStatistic;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.MessageStreamReader;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.process.interaction.utils.MonitorContants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p009a5.AbstractC0115a;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class MessageHandler {
    private static final int MESSAGE_ID_CACHE_SIZE = 50;
    private String TAG;
    public AntiBrush mAntiBrush;
    public int mConnectType;
    private BaseConnection mConnection;
    private Context mContext;
    public FlowControl mFlowControl;
    private Message mLastSendMessage;
    private ReceiveMsgStat mReceiveMsgStat;
    protected TrafficsMonitor mTrafficMonitor;
    private ConcurrentMap<String, Message> unHandleMessage = new ConcurrentHashMap();
    public ConcurrentMap<String, ScheduledFuture<?>> reqTasks = new ConcurrentHashMap();
    private boolean unRevPing = false;
    public String mAccsDeviceToken = "";
    private LinkedHashMap<String, String> handledMessageId = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.data.MessageHandler.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 50;
        }
    };
    private Map<String, AssembleMessage> assembleMessageMap = new HashMap();
    private Runnable mRestoreTrafficsRunnable = new Runnable() { // from class: com.taobao.accs.data.MessageHandler.3
        @Override // java.lang.Runnable
        public void run() {
            TrafficsMonitor trafficsMonitor = MessageHandler.this.mTrafficMonitor;
            if (trafficsMonitor != null) {
                trafficsMonitor.restoreTraffics();
            }
        }
    };

    public MessageHandler(Context context, BaseConnection baseConnection) throws IOException {
        String str;
        this.TAG = "MsgRecv_";
        this.mContext = context;
        this.mConnection = baseConnection;
        this.mTrafficMonitor = new TrafficsMonitor(context);
        this.mFlowControl = new FlowControl(this.mContext);
        this.mAntiBrush = new AntiBrush(this.mContext);
        if (baseConnection == null) {
            str = this.TAG;
        } else {
            str = this.TAG + baseConnection.mConfigTag;
        }
        this.TAG = str;
        restoreMessageId();
        restoreTraffics();
    }

    private Intent buildBaseReceiveIntent(Message message) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(message.packageName);
        intent.putExtra("command", message.command);
        intent.putExtra("serviceId", message.serviceId);
        intent.putExtra("userInfo", message.userinfo);
        Integer num = message.command;
        if (num != null && num.intValue() == 100) {
            intent.putExtra(Constants.KEY_DATA_ID, message.cunstomDataId);
        }
        return intent;
    }

    private byte[] gzipInputStream(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = gZIPInputStream.read(bArr);
                    if (i11 <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
                return byteArray;
            } catch (Throwable th2) {
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        } catch (Exception e11) {
            ALog.m46595e(this.TAG, "uncompress data error " + e11.toString(), new Object[0]);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.mConnectType + " uncompress data error " + e11.toString());
            try {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused3) {
            }
            return null;
        }
    }

    private void handleControlMessage(Message message, byte[] bArr, byte[] bArr2, String str) {
        JSONArray jSONArray;
        int i11 = -8;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(this.TAG, "handleControlMessage parse", "json", jSONObject.toString());
            }
            i11 = jSONObject.getInt("code");
            if (i11 == 200) {
                int iIntValue = message.command.intValue();
                if (iIntValue == 1) {
                    UtilityImpl.saveUtdid(Constants.SP_FILE_NAME, this.mContext);
                    try {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        this.mAccsDeviceToken = JsonUtility.getString(jSONObject2, Constants.KEY_DEVICE_TOKEN, null);
                        if (jSONObject2 != null && (jSONArray = jSONObject2.getJSONArray(Constants.KEY_PACKAGE_NAMES)) != null) {
                            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                String string = jSONArray.getString(i12);
                                if (UtilityImpl.packageExist(this.mContext, string)) {
                                    this.mConnection.getClientManager().onAppBind(message.packageName);
                                } else {
                                    ALog.m46595e(this.TAG, "unbind app", "pkg", string);
                                    BaseConnection baseConnection = this.mConnection;
                                    baseConnection.send(Message.buildUnbindApp(baseConnection, this.mContext, string, null, null, null), true);
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        ALog.m46596i(this.TAG, "no token/invalid app", th3);
                    }
                } else if (iIntValue == 2) {
                    this.mConnection.getClientManager().onAppUnbind(message.packageName);
                } else if (iIntValue == 3) {
                    this.mConnection.getClientManager().onUserBind(message.packageName, message.userinfo);
                } else if (iIntValue == 4) {
                    this.mConnection.getClientManager().onUserUnBind(message.packageName, message.userinfo);
                }
            } else if (message.command.intValue() == 3 && i11 == 300) {
                this.mConnection.getClientManager().onAppUnbind(message.packageName);
            }
        } catch (Throwable th4) {
            th = th4;
            ALog.m46594e(this.TAG, "handleControlMessage", th, new Object[0]);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "handleControlMessage", "", this.mConnectType + th.toString());
            onResult(message, i11, null, bArr, null);
            addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, AbstractC3018e.m14185i(), str, bArr2.length));
        }
        onResult(message, i11, null, bArr, null);
        addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, AbstractC3018e.m14185i(), str, bArr2.length));
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    private void handleMessage(int r43, byte[] r44, java.lang.String r45, int r46) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.data.MessageHandler.handleMessage(int, byte[], java.lang.String, int):void");
    }

    private boolean isDuplicateMessage(String str) {
        return !TextUtils.isEmpty(str) && this.handledMessageId.containsKey(str);
    }

    private boolean isNetWorkError(int i11) {
        return i11 == -1 || i11 == -9 || i11 == -10 || i11 == -11;
    }

    private Map<Integer, String> parseExtHeader(MessageStreamReader messageStreamReader) {
        HashMap map = null;
        if (messageStreamReader == null) {
            return null;
        }
        try {
            int i11 = messageStreamReader.readShort();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(this.TAG, "extHeaderLen:" + i11, new Object[0]);
            }
            int i12 = 0;
            while (i12 < i11) {
                int i13 = messageStreamReader.readShort();
                int i14 = (64512 & i13) >> 10;
                int i15 = i13 & Message.EXT_HEADER_VALUE_MAX_LEN;
                String string = messageStreamReader.readString(i15);
                i12 = i12 + 2 + i15;
                if (map == null) {
                    map = new HashMap();
                }
                map.put(Integer.valueOf(i14), string);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m46593d(this.TAG, "", "extHeaderType", Integer.valueOf(i14), "value", string);
                }
            }
            return map;
        } catch (Exception e11) {
            ALog.m46594e(this.TAG, "parseExtHeader", e11, new Object[0]);
            return map;
        }
    }

    private byte[] putBurstMessage(String str, Map<Integer, String> map, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    int i11 = Integer.parseInt(map.get(17));
                    int i12 = Integer.parseInt(map.get(16));
                    if (i12 <= 1) {
                        throw new RuntimeException("burstNums <= 1");
                    }
                    if (i11 < 0 || i11 >= i12) {
                        throw new RuntimeException(String.format("burstNums:%s burstIndex:%s", Integer.valueOf(i12), Integer.valueOf(i11)));
                    }
                    String str2 = map.get(18);
                    long j11 = 0;
                    try {
                        String str3 = map.get(15);
                        if (!TextUtils.isEmpty(str3)) {
                            j11 = Long.parseLong(str3);
                        }
                    } catch (Throwable th2) {
                        ALog.m46598w(this.TAG, "putBurstMessage", th2, new Object[0]);
                    }
                    AssembleMessage assembleMessage = this.assembleMessageMap.get(str);
                    if (assembleMessage == null) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.m46596i(this.TAG, "putBurstMessage", Constants.KEY_DATA_ID, str, "burstLength", Integer.valueOf(i12));
                        }
                        assembleMessage = new AssembleMessage(str, i12, str2);
                        assembleMessage.setTimeOut(j11);
                        this.assembleMessageMap.put(str, assembleMessage);
                    }
                    return assembleMessage.putBurst(i11, i12, bArr);
                }
            } catch (Throwable th3) {
                ALog.m46598w(this.TAG, "putBurstMessage", th3, new Object[0]);
                return null;
            }
        }
        throw new RuntimeException("burstLength == 0");
    }

    private void putBusinessAckInfoToIntent(Intent intent, String str, String str2, short s11) {
        if (intent != null) {
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("source", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra("target", str2);
            }
            intent.putExtra(Constants.KEY_FLAGS, s11);
        }
    }

    private void putExtHeaderToIntent(Map<Integer, String> map, Intent intent) {
        if (map == null || intent == null) {
            return;
        }
        intent.putExtra(TaoBaseService.ExtraInfo.EXT_HEADER, (HashMap) map);
    }

    private void recordMessageId(String str) throws IOException {
        if (TextUtils.isEmpty(str) || this.handledMessageId.containsKey(str)) {
            return;
        }
        this.handledMessageId.put(str, str);
        saveMessageId();
    }

    private void restoreMessageId() throws IOException {
        try {
            File file = new File(this.mContext.getDir("accs", 0), "message" + this.mConnection.getAppkey());
            if (!file.exists()) {
                ALog.m46593d(this.TAG, "message file not exist", new Object[0]);
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return;
                }
                this.handledMessageId.put(line, line);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private void saveMessageId() throws IOException {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.mContext.getDir("accs", 0), "message" + this.mConnection.getAppkey()));
            fileWriter.write("");
            Iterator<String> it = this.handledMessageId.keySet().iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) (it.next() + "\r\n"));
            }
            fileWriter.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private void utStat(Message message, int i11) {
        if (message == null) {
            return;
        }
        String deviceId = UtilityImpl.getDeviceId(this.mContext);
        String str = System.currentTimeMillis() + "";
        boolean z11 = i11 == 200;
        int iIntValue = message.command.intValue();
        if (iIntValue == 1) {
            BindAppStatistic bindAppStatistic = new BindAppStatistic();
            bindAppStatistic.deviceId = deviceId;
            bindAppStatistic.time = str;
            bindAppStatistic.ret = z11;
            bindAppStatistic.setFailReason(i11);
            bindAppStatistic.commitUT();
            return;
        }
        if (iIntValue != 3) {
            return;
        }
        BindUserStatistic bindUserStatistic = new BindUserStatistic();
        bindUserStatistic.deviceId = deviceId;
        bindUserStatistic.time = str;
        bindUserStatistic.ret = z11;
        bindUserStatistic.userId = message.userinfo;
        bindUserStatistic.setFailReason(i11);
        bindUserStatistic.commitUT();
    }

    private void utStatSendAck(String str, String str2) {
        SendAckStatistic sendAckStatistic = new SendAckStatistic();
        sendAckStatistic.deviceId = UtilityImpl.getDeviceId(this.mContext);
        sendAckStatistic.dataId = str;
        sendAckStatistic.sendTime = "" + System.currentTimeMillis();
        sendAckStatistic.failReason = "";
        sendAckStatistic.serviceId = str2;
        sendAckStatistic.sessionId = "";
        sendAckStatistic.commitUT();
    }

    public void addTrafficsInfo(final TrafficsMonitor.TrafficInfo trafficInfo) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.data.MessageHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    TrafficsMonitor trafficsMonitor = MessageHandler.this.mTrafficMonitor;
                    if (trafficsMonitor != null) {
                        trafficsMonitor.addTrafficInfo(trafficInfo);
                    }
                }
            });
        } catch (Throwable th2) {
            ALog.m46594e(this.TAG, "addTrafficsInfo", th2, new Object[0]);
        }
    }

    public void cancelControlMessage(Message message) {
        if (this.unHandleMessage.keySet() == null || this.unHandleMessage.keySet().size() <= 0) {
            return;
        }
        Iterator<String> it = this.unHandleMessage.keySet().iterator();
        while (it.hasNext()) {
            Message message2 = this.unHandleMessage.get(it.next());
            if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                switch (message.command.intValue()) {
                    case 1:
                    case 2:
                        if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                            message2.isCancel = true;
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                        if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                            message2.isCancel = true;
                            break;
                        }
                        break;
                    case 5:
                    case 6:
                        if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                            message2.isCancel = true;
                            break;
                        }
                        break;
                }
            }
            if (message2 != null && message2.isCancel) {
                ALog.m46595e(this.TAG, "cancelControlMessage", "command", message2.command);
            }
        }
    }

    public ReceiveMsgStat getReceiveMsgStat() {
        return this.mReceiveMsgStat;
    }

    public int getUnhandledCount() {
        return this.unHandleMessage.size();
    }

    public Message getUnhandledMessage(String str) {
        return this.unHandleMessage.get(str);
    }

    public Collection<Message> getUnhandledMessages() {
        return this.unHandleMessage.values();
    }

    public boolean getUnrcvPing() {
        return this.unRevPing;
    }

    public void onMessage(byte[] bArr) throws IOException {
        onMessage(bArr, null);
    }

    public void onNetworkFail(int i11) {
        this.unRevPing = false;
        String[] strArr = (String[]) this.unHandleMessage.keySet().toArray(new String[0]);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        ALog.m46593d(this.TAG, "onNetworkFail", new Object[0]);
        for (String str : strArr) {
            Message messageRemove = this.unHandleMessage.remove(str);
            if (messageRemove != null) {
                onResult(messageRemove, i11);
            }
        }
    }

    public void onRcvPing() {
        ALog.m46593d(this.TAG, "onRcvPing", new Object[0]);
        synchronized (MessageHandler.class) {
            this.unRevPing = false;
        }
    }

    public void onResult(Message message, int i11) {
        onResult(message, i11, null, null, null);
    }

    public void onSend(Message message) {
        String str;
        String str2;
        Message message2 = this.mLastSendMessage;
        if (message2 != null && (str = message.cunstomDataId) != null && (str2 = message.serviceId) != null && message2.cunstomDataId == str && message2.serviceId == str2) {
            UTMini.getInstance().commitEvent(66001, "SEND_REPEAT", message.serviceId, message.cunstomDataId, Long.valueOf(Thread.currentThread().getId()));
        }
        if (message.getType() == -1 || message.getType() == 2 || message.isAck) {
            return;
        }
        this.unHandleMessage.put(message.getDataId(), message);
    }

    public void onSendPing() {
        ALog.m46593d(this.TAG, "onSendPing", new Object[0]);
        synchronized (MessageHandler.class) {
            this.unRevPing = true;
        }
    }

    public Message removeUnhandledMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.unHandleMessage.remove(str);
    }

    public void restoreTraffics() {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(this.mRestoreTrafficsRunnable);
        } catch (Throwable th2) {
            ALog.m46594e(this.TAG, "restoreTraffics", th2, new Object[0]);
        }
    }

    public void setReceiveMsgStat(ReceiveMsgStat receiveMsgStat) {
        this.mReceiveMsgStat = receiveMsgStat;
    }

    public void onMessage(byte[] bArr, String str) throws IOException {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(this.TAG, "onMessage", Constants.KEY_HOST, str);
        }
        MessageStreamReader messageStreamReader = new MessageStreamReader(bArr);
        try {
            int i11 = messageStreamReader.readByte();
            int i12 = (i11 & 240) >> 4;
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(this.TAG, "version:" + i12, new Object[0]);
            }
            int i13 = i11 & 15;
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(this.TAG, "compress:" + i13, new Object[0]);
            }
            messageStreamReader.readByte();
            int i14 = messageStreamReader.readShort();
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(this.TAG, "totalLen:" + i14, new Object[0]);
            }
            int i15 = 0;
            while (i15 < i14) {
                int i16 = messageStreamReader.readShort();
                int i17 = i15 + 2;
                if (i16 <= 0) {
                    throw new IOException("data format error");
                }
                byte[] bArr2 = new byte[i16];
                messageStreamReader.read(bArr2);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m46593d(this.TAG, "buf len:" + i16, new Object[0]);
                }
                i15 = i17 + i16;
                handleMessage(i13, bArr2, str, i12);
            }
        } catch (Throwable th2) {
            try {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.mConnectType + th2.toString());
                ALog.m46594e(this.TAG, "", th2, new Object[0]);
            } finally {
                messageStreamReader.close();
            }
        }
    }

    public void onResult(Message message, int i11, Map<Integer, String> map) {
        onResult(message, i11, null, null, map);
    }

    public void onResult(Message message, int i11, Message.ReqType reqType, byte[] bArr, Map<Integer, String> map) {
        int i12;
        byte[] bArr2;
        Map<Integer, String> map2;
        Message.ReqType reqType2;
        if (message.command != null && message.getType() >= 0 && message.getType() != 2) {
            String str = message.cunstomDataId;
            if (str != null) {
                this.reqTasks.remove(str);
            }
            if (this.mAntiBrush.checkAntiBrush(message.host, map)) {
                i12 = ErrorCode.SERVIER_ANTI_BRUSH;
                reqType2 = null;
                bArr2 = null;
                map2 = null;
            } else {
                i12 = i11;
                bArr2 = bArr;
                map2 = map;
                reqType2 = reqType;
            }
            int iUpdateFlowCtrlInfo = this.mFlowControl.updateFlowCtrlInfo(map2, message.serviceId);
            if (iUpdateFlowCtrlInfo != 0) {
                i12 = iUpdateFlowCtrlInfo == 2 ? ErrorCode.SERVIER_HIGH_LIMIT : iUpdateFlowCtrlInfo == 3 ? ErrorCode.SERVIER_HIGH_LIMIT_BRUSH : ErrorCode.SERVIER_LOW_LIMIT;
                reqType2 = null;
                bArr2 = null;
                map2 = null;
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(this.TAG, "onResult", "command", message.command, "erorcode", Integer.valueOf(i12));
            }
            if (message.command.intValue() == 102) {
                return;
            }
            if (!message.isCancel) {
                if (isNetWorkError(i12) && message.command.intValue() != 100 && message.retryTimes <= Message.CONTROL_MAX_RETRY_TIMES) {
                    message.startSendTime = System.currentTimeMillis();
                    int i13 = message.retryTimes + 1;
                    message.retryTimes = i13;
                    ALog.m46593d(this.TAG, "onResult", "retryTimes", Integer.valueOf(i13));
                    this.mConnection.send(message, true);
                } else {
                    Intent intentBuildBaseReceiveIntent = buildBaseReceiveIntent(message);
                    intentBuildBaseReceiveIntent.putExtra("errorCode", i12);
                    Message.ReqType reqTypeValueOf = Message.ReqType.valueOf((message.flags >> 13) & 3);
                    if (reqType2 == Message.ReqType.RES || reqTypeValueOf == Message.ReqType.REQ) {
                        intentBuildBaseReceiveIntent.putExtra(Constants.KEY_SEND_TYPE, Constants.SEND_TYPE_RES);
                    }
                    if (i12 == 200) {
                        intentBuildBaseReceiveIntent.putExtra("data", bArr2);
                    }
                    intentBuildBaseReceiveIntent.putExtra("appKey", this.mConnection.mAppkey);
                    intentBuildBaseReceiveIntent.putExtra(Constants.KEY_CONFIG_TAG, this.mConnection.mConfigTag);
                    putExtHeaderToIntent(map2, intentBuildBaseReceiveIntent);
                    MsgDistribute.distribMessage(this.mContext, intentBuildBaseReceiveIntent);
                    if (!TextUtils.isEmpty(message.serviceId)) {
                        UTMini.getInstance().commitEvent(66001, "MsgToBuss0", "commandId=" + message.command, "serviceId=" + message.serviceId + " errorCode=" + i12 + " dataId=" + message.dataId, Integer.valueOf(Constants.SDK_VERSION_CODE));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("1commandId=");
                        sb2.append(message.command);
                        sb2.append("serviceId=");
                        sb2.append(message.serviceId);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb2.toString(), 0.0d);
                    }
                }
            } else {
                ALog.m46595e(this.TAG, "onResult message is cancel", "command", message.command);
            }
            NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
            if (netPermanceMonitor != null) {
                netPermanceMonitor.onToBizDate();
                URL url = message.host;
                String string = url == null ? null : url.toString();
                if (i12 == 200) {
                    netPermanceMonitor.setRet(true);
                    if (message.retryTimes > 0) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ", 0.0d);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ_" + message.retryTimes, 0.0d);
                    } else {
                        AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQUEST, string);
                    }
                } else {
                    if (message.retryTimes > 0) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail＿" + i12, 0.0d);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, MonitorContants.IpcPhaseFail, 0.0d);
                    } else if (i12 != -13) {
                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQUEST, string, UtilityImpl.int2String(i12), this.mConnectType + message.serviceId + message.timeout);
                    }
                    netPermanceMonitor.setRet(false);
                    netPermanceMonitor.setFailReason(i12);
                }
                AbstractC0115a.m388b().mo392c(message.getNetPermanceMonitor());
            }
            utStat(message, i12);
            return;
        }
        ALog.m46593d(this.TAG, "onError, skip ping/ack", new Object[0]);
    }
}
