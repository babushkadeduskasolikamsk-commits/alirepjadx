package org.android.agoo.control;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.intent.IntentUtil;
import org.android.agoo.message.MessageService;

/* loaded from: classes6.dex */
public abstract class BaseIntentService extends IntentService {
    private static final String TAG = "BaseIntentService";
    private static final String msgStatus = "4";
    private AgooFactory agooFactory;
    private Context mContext;
    private MessageService messageService;
    private Messenger messenger;
    private NotifManager notifyManager;

    public BaseIntentService() {
        super("AgooIntentService");
        this.mContext = null;
        this.messenger = new Messenger(new Handler() { // from class: org.android.agoo.control.BaseIntentService.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message != null) {
                    ALog.m46596i(BaseIntentService.TAG, "handleMessage on receive msg", "msg", message.toString());
                    Intent intent = (Intent) message.getData().getParcelable("intent");
                    if (intent != null) {
                        ALog.m46596i(BaseIntentService.TAG, "handleMessage get intent success", "intent", intent.toString());
                        BaseIntentService.this.onStart(intent, 0);
                    }
                }
            }
        });
    }

    private final String getTrace(Context context, long j11) {
        String str = TextUtils.isEmpty(null) ? "unknow" : null;
        String str2 = TextUtils.isEmpty(null) ? "unknow" : null;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("appkey");
        stringBuffer.append("|");
        stringBuffer.append(j11);
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(str);
        stringBuffer.append("|");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x017b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:33:0x00b9, B:35:0x00c1, B:39:0x0110, B:41:0x0139, B:43:0x0143, B:45:0x0155, B:50:0x0175, B:54:0x018e, B:53:0x0184, B:46:0x0160, B:32:0x009f), top: B:124:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0139 A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:33:0x00b9, B:35:0x00c1, B:39:0x0110, B:41:0x0139, B:43:0x0143, B:45:0x0155, B:50:0x0175, B:54:0x018e, B:53:0x0184, B:46:0x0160, B:32:0x009f), top: B:124:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018e A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #3 {all -> 0x0107, blocks: (B:33:0x00b9, B:35:0x00c1, B:39:0x0110, B:41:0x0139, B:43:0x0143, B:45:0x0155, B:50:0x0175, B:54:0x018e, B:53:0x0184, B:46:0x0160, B:32:0x009f), top: B:124:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0204 A[Catch: all -> 0x0230, TryCatch #7 {all -> 0x0230, blocks: (B:68:0x01fc, B:70:0x0204, B:72:0x020c, B:75:0x0233, B:76:0x023c, B:78:0x0244, B:109:0x02f8, B:93:0x0299, B:95:0x02a1, B:67:0x01e1), top: B:131:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023c A[Catch: all -> 0x0230, TryCatch #7 {all -> 0x0230, blocks: (B:68:0x01fc, B:70:0x0204, B:72:0x020c, B:75:0x0233, B:76:0x023c, B:78:0x0244, B:109:0x02f8, B:93:0x0299, B:95:0x02a1, B:67:0x01e1), top: B:131:0x01e1 }] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void handleRemoteMessage(android.content.Context r31, android.content.Intent r32) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.control.BaseIntentService.handleRemoteMessage(android.content.Context, android.content.Intent):void");
    }

    private final void handleRemovePackage(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(TAG, "handleRemovePackage---->[replacing:" + booleanExtra + "],uninstallPack=" + schemeSpecificPart, new Object[0]);
        }
        if (booleanExtra) {
            return;
        }
        this.notifyManager.doUninstall(schemeSpecificPart, booleanExtra);
    }

    public static final void runIntentInService(Context context, Intent intent, String str) {
        try {
            intent.setClassName(context, str);
            context.startService(intent);
        } catch (Throwable th2) {
            ALog.m46598w(TAG, "runIntentInService", th2, new Object[0]);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public IBinder onBind(Intent intent) {
        return this.messenger.getBinder();
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
        NotifManager notifManager = new NotifManager();
        this.notifyManager = notifManager;
        notifManager.init(getApplicationContext());
        MessageService messageService = new MessageService();
        this.messageService = messageService;
        messageService.init(getApplicationContext());
        AgooFactory agooFactory = new AgooFactory();
        this.agooFactory = agooFactory;
        agooFactory.init(getApplicationContext(), this.notifyManager, this.messageService);
        super.onCreate();
    }

    public abstract void onError(Context context, String str);

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        this.mContext = getApplicationContext();
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        String agooCommand = IntentUtil.getAgooCommand(this.mContext);
        String thirdPushCommand = IntentUtil.getThirdPushCommand(this.mContext);
        ALog.m46596i(TAG, "onHandleIntent,action=" + action + ",agooCommand=" + agooCommand + ",mipushCommand=" + thirdPushCommand, new Object[0]);
        try {
            if (TextUtils.equals(action, agooCommand)) {
                String stringExtra = intent.getStringExtra("command");
                ALog.m46593d(TAG, "actionCommand --->[" + stringExtra + "]", new Object[0]);
                if (TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_READED) || TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_DELETED)) {
                    onUserCommand(this.mContext, intent);
                }
            } else if (TextUtils.equals(action, thirdPushCommand)) {
                String stringExtra2 = intent.getStringExtra("command");
                String stringExtra3 = intent.getStringExtra(AgooConstants.THIRD_PUSH_ID);
                if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_MIPUSHID_REPORT)) {
                    this.notifyManager.reportThirdPushToken(stringExtra3, "MI_TOKEN", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_HUAWEIPUSHID_REPORT)) {
                    ALog.m46593d(TAG, "HW_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "HW_TOKEN", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_GCMIPUSHID_REPORT)) {
                    ALog.m46596i(TAG, "GCM_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "gcm", false);
                }
            } else if (action.equals(AgooConstants.INTENT_FROM_AGOO_MESSAGE)) {
                handleRemoteMessage(this.mContext, intent);
            } else if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                handleRemovePackage(this.mContext, intent);
            } else if (TextUtils.equals(action, AgooConstants.INTENT_FROM_AGOO_REPORT) || TextUtils.equals(action, "android.net.conn.CONNECTIVITY_CHANGE") || TextUtils.equals(action, "android.intent.action.BOOT_COMPLETED") || TextUtils.equals(action, "android.intent.action.PACKAGE_ADDED") || TextUtils.equals(action, "android.intent.action.PACKAGE_REPLACED") || TextUtils.equals(action, "android.intent.action.USER_PRESENT") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_CONNECTED") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                try {
                    ALog.m46596i(TAG, "is report cache msg,Config.isReportCacheMsg(mContext)=" + Config.isReportCacheMsg(this.mContext), new Object[0]);
                    if (Config.isReportCacheMsg(this.mContext) && AdapterUtilityImpl.isNetworkConnected(this.mContext)) {
                        Config.clearReportTimes(this.mContext);
                        this.agooFactory.reportCacheMsg();
                        this.messageService.deleteCacheMessage();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.m46596i(TAG, "is clear all msg=" + Config.isClearTime(this.mContext, jCurrentTimeMillis), new Object[0]);
                    }
                    if (Config.isClearTime(this.mContext, jCurrentTimeMillis)) {
                        Config.setClearTimes(this.mContext, jCurrentTimeMillis);
                        this.messageService.deleteCacheMessage();
                    }
                } catch (Throwable th2) {
                    ALog.m46594e(TAG, "reportCacheMsg", th2, new Object[0]);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public abstract void onMessage(Context context, Intent intent);

    public abstract void onRegistered(Context context, String str);

    public void onUserCommand(Context context, Intent intent) {
    }
}
