package com.taobao.accs.init;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.orange.OConstant;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import p326j9.AbstractC17449a;

/* loaded from: classes5.dex */
public class Launcher_InitAccs implements Serializable {
    public static final Map<String, String> SERVICES;
    private static final String TAG = "Launcher_InitAccs";
    public static String defaultAppkey = "21646297";
    public static IAppReceiver mAppReceiver = new IAppReceiver() { // from class: com.taobao.accs.init.Launcher_InitAccs.2
        @Override // com.taobao.accs.IAppReceiver
        public Map<String, String> getAllServices() {
            return Launcher_InitAccs.SERVICES;
        }

        @Override // com.taobao.accs.IAppReceiver
        public String getService(String str) {
            return Launcher_InitAccs.SERVICES.get(str);
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onBindApp(int i11) {
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.m46593d(Launcher_InitAccs.TAG, "onBindApp,  errorCode:" + i11, new Object[0]);
            }
            if (i11 == 200) {
                if (!TextUtils.isEmpty(Launcher_InitAccs.mUserId)) {
                    ACCSManager.bindUser(Launcher_InitAccs.mContext, Launcher_InitAccs.mUserId, Launcher_InitAccs.mForceBindUser);
                    Launcher_InitAccs.mForceBindUser = false;
                } else if (ALog.isPrintLog(level)) {
                    ALog.m46593d(Launcher_InitAccs.TAG, "onBindApp,  bindUser userid :" + Launcher_InitAccs.mUserId, new Object[0]);
                }
            }
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onBindUser(String str, int i11) {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(Launcher_InitAccs.TAG, "onBindUser, userId:" + str + " errorCode:" + i11, new Object[0]);
            }
            if (i11 == 300) {
                ACCSManager.bindApp(Launcher_InitAccs.mContext, AbstractC17449a.m56989a(), Launcher_InitAccs.mTtid, null);
            }
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onData(String str, String str2, byte[] bArr) {
            if (ALog.isPrintLog(ALog.Level.D)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onData,  userId:");
                sb2.append(str);
                sb2.append("dataId:");
                sb2.append(str2);
                sb2.append(" dataLen:");
                sb2.append(bArr == null ? 0 : bArr.length);
                ALog.m46593d(Launcher_InitAccs.TAG, sb2.toString(), new Object[0]);
            }
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onSendData(String str, int i11) {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(Launcher_InitAccs.TAG, "onSendData,  dataId:" + str + " errorCode:" + i11, new Object[0]);
            }
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onUnbindApp(int i11) {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(Launcher_InitAccs.TAG, "onUnbindApp,  errorCode:" + i11, new Object[0]);
            }
        }

        @Override // com.taobao.accs.IAppReceiver
        public void onUnbindUser(int i11) {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(Launcher_InitAccs.TAG, "onUnbindUser, errorCode:" + i11, new Object[0]);
            }
        }
    };
    public static String mAppkey = null;
    public static Context mContext = null;
    public static boolean mForceBindUser = false;
    public static boolean mIsInited = false;
    public static String mSid;
    public static String mTtid;
    public static String mUserId;

    public static class AccsLoginInfo implements ILoginInfo {
        @Override // com.taobao.accs.ILoginInfo
        public boolean getCommentUsed() {
            return false;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getEcode() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getHeadPicLink() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getNick() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getSid() {
            return Launcher_InitAccs.mSid;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getSsoToken() {
            return null;
        }

        @Override // com.taobao.accs.ILoginInfo
        public String getUserId() {
            return Launcher_InitAccs.mUserId;
        }
    }

    static {
        HashMap map = new HashMap();
        SERVICES = map;
        map.put("im", "com.taobao.tao.amp.remote.AccsReceiverCallback");
        map.put("powermsg", "com.taobao.appfrmbundle.mkt.AccsReceiverService");
        map.put("pmmonitor", "com.taobao.appfrmbundle.mkt.AccsReceiverService");
        map.put("motu-remote", "com.taobao.tao.log.collect.AccsTlogService");
        map.put("cloudsync", "com.taobao.datasync.network.accs.AccsCloudSyncService");
        map.put("acds", "com.taobao.acds.compact.AccsACDSService");
        map.put(GlobalClientInfo.AGOO_SERVICE_ID, "org.android.agoo.accs.AgooService");
        map.put(AgooConstants.AGOO_SERVICE_AGOOACK, "org.android.agoo.accs.AgooService");
        map.put("agooTokenReport", "org.android.agoo.accs.AgooService");
        map.put("AliLive", "com.taobao.playbudyy.gameplugin.danmu.DanmuCallbackService");
        map.put(OConstant.ORANGE, "com.taobao.orange.accssupport.OrangeAccsService");
        map.put("tsla", "com.taobao.android.festival.accs.HomepageAccsMassService");
        map.put("taobaoWaimaiAccsService", "com.taobao.takeout.order.detail.service.TakeoutOrderDetailACCSService");
        map.put("login", "com.taobao.android.sso.v2.service.LoginAccsService");
        map.put("ranger_abtest", "com.taobao.ranger3.RangerACCSService");
        map.put("accs_poplayer", "com.taobao.tbpoplayer.AccsPopLayerService");
        map.put("dm_abtest", "com.tmall.wireless.ant.accs.AntAccsService");
        map.put("family", "com.taobao.family.FamilyAccsService");
        map.put("taobao-dingtalk", "com.laiwang.protocol.android.LwpAccsService");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:3:0x000d, B:5:0x0020, B:33:0x009d, B:35:0x00a5, B:36:0x00b0, B:38:0x00b6, B:39:0x00c7, B:41:0x0101, B:43:0x010d, B:44:0x0118, B:32:0x0095), top: B:52:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:3:0x000d, B:5:0x0020, B:33:0x009d, B:35:0x00a5, B:36:0x00b0, B:38:0x00b6, B:39:0x00c7, B:41:0x0101, B:43:0x010d, B:44:0x0118, B:32:0x0095), top: B:52:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void init(android.app.Application r11, java.util.HashMap<java.lang.String, java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.init.Launcher_InitAccs.init(android.app.Application, java.util.HashMap):void");
    }
}
