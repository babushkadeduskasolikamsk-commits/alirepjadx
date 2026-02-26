package com.taobao.accs.antibrush;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.data.MsgDistribute;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public class AntiBrush {
    private static final String ANTI_ATTACK_ACTION = "mtopsdk.mtop.antiattack.checkcode.validate.activity_action";
    private static final String ANTI_ATTACK_RESULT_ACTION = "mtopsdk.extra.antiattack.result.notify.action";
    public static final int STATUS_BRUSH = 419;
    private static final String TAG = "AntiBrush";
    private static String mHost = null;
    private static volatile boolean mIsInCheckCodeActivity = false;
    private static ScheduledFuture<?> mTimeoutTask;
    private BroadcastReceiver mAntiAttackReceiver = null;
    private Context mContext;

    /* loaded from: classes5.dex */
    public static class AntiReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                try {
                    String stringExtra = intent.getStringExtra("Result");
                    ALog.m46595e(AntiBrush.TAG, "anti onReceive result: " + stringExtra, new Object[0]);
                    AntiBrush.onResult(GlobalClientInfo.getContext(), stringExtra.equalsIgnoreCase("success"));
                } catch (Exception e11) {
                    ALog.m46594e(AntiBrush.TAG, "anti onReceive", e11, new Object[0]);
                    AntiBrush.onResult(GlobalClientInfo.getContext(), false);
                }
            } catch (Throwable th2) {
                AntiBrush.onResult(GlobalClientInfo.getContext(), false);
                throw th2;
            }
        }
    }

    public AntiBrush(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private void handleantiBrush(String str) {
        if (mIsInCheckCodeActivity) {
            ALog.m46595e(TAG, "handleantiBrush return", "mIsInCheckCodeActivity", Boolean.valueOf(mIsInCheckCodeActivity));
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction(ANTI_ATTACK_ACTION);
            intent.setPackage(this.mContext.getPackageName());
            intent.setFlags(268435456);
            intent.putExtra("Location", str);
            ALog.m46595e(TAG, "handleAntiBrush:", new Object[0]);
            this.mContext.startActivity(intent);
            mIsInCheckCodeActivity = true;
            if (this.mAntiAttackReceiver == null) {
                this.mAntiAttackReceiver = new AntiReceiver();
            }
            this.mContext.registerReceiver(this.mAntiAttackReceiver, new IntentFilter(ANTI_ATTACK_RESULT_ACTION));
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "handleantiBrush", th2, new Object[0]);
        }
    }

    public static void onResult(Context context, boolean z11) {
        mIsInCheckCodeActivity = false;
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("command", 104);
        intent.putExtra(Constants.KEY_ANTI_BRUSH_RET, z11);
        MsgDistribute.distribMessage(context, intent);
        ScheduledFuture<?> scheduledFuture = mTimeoutTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            mTimeoutTask = null;
        }
        String str = mHost;
        if (str != null) {
            UtilityImpl.storeCookie(context, CookieMgr.getCookieSec(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean checkAntiBrush(java.net.URL r8, java.util.Map<java.lang.Integer, java.lang.String> r9) {
        /*
            r7 = this;
            java.lang.String r0 = "AntiBrush"
            r1 = 0
            if (r9 == 0) goto L89
            android.content.Context r2 = r7.mContext     // Catch: java.lang.Throwable -> L6c
            boolean r2 = com.taobao.accs.utl.UtilityImpl.isForeground(r2)     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L89
            com.taobao.accs.base.TaoBaseService$ExtHeaderType r2 = com.taobao.accs.base.TaoBaseService.ExtHeaderType.TYPE_STATUS     // Catch: java.lang.Throwable -> L6c
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r2 = r9.get(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L6c
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L6c
            if (r3 == 0) goto L25
            r2 = 0
            goto L2d
        L25:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L6c
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L6c
        L2d:
            r3 = 419(0x1a3, float:5.87E-43)
            if (r2 != r3) goto L89
            com.taobao.accs.base.TaoBaseService$ExtHeaderType r2 = com.taobao.accs.base.TaoBaseService.ExtHeaderType.TYPE_LOCATION     // Catch: java.lang.Throwable -> L6c
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r9 = r9.get(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L6c
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch: java.lang.Throwable -> L6c
            if (r2 != 0) goto L89
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r2.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = "start anti bursh location:"
            r2.append(r3)     // Catch: java.lang.Throwable -> L6c
            r2.append(r9)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L6c
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L6c
            com.taobao.accs.utl.ALog.m46595e(r0, r2, r3)     // Catch: java.lang.Throwable -> L6c
            r7.handleantiBrush(r9)     // Catch: java.lang.Throwable -> L6c
            java.util.concurrent.ScheduledFuture<?> r9 = com.taobao.accs.antibrush.AntiBrush.mTimeoutTask     // Catch: java.lang.Throwable -> L6c
            r2 = 0
            r3 = 1
            if (r9 == 0) goto L6f
            r9.cancel(r3)     // Catch: java.lang.Throwable -> L6c
            com.taobao.accs.antibrush.AntiBrush.mTimeoutTask = r2     // Catch: java.lang.Throwable -> L6c
            goto L6f
        L6c:
            r8 = move-exception
            r3 = 0
            goto Lae
        L6f:
            com.taobao.accs.antibrush.AntiBrush$1 r9 = new com.taobao.accs.antibrush.AntiBrush$1     // Catch: java.lang.Throwable -> L6c
            r9.<init>()     // Catch: java.lang.Throwable -> L6c
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L6c
            r5 = 60000(0xea60, double:2.9644E-319)
            java.util.concurrent.ScheduledFuture r9 = com.taobao.accs.common.ThreadPoolExecutorFactory.schedule(r9, r5, r4)     // Catch: java.lang.Throwable -> L6c
            com.taobao.accs.antibrush.AntiBrush.mTimeoutTask = r9     // Catch: java.lang.Throwable -> L6c
            if (r8 != 0) goto L82
            goto L86
        L82:
            java.lang.String r2 = r8.getHost()     // Catch: java.lang.Throwable -> L6c
        L86:
            com.taobao.accs.antibrush.AntiBrush.mHost = r2     // Catch: java.lang.Throwable -> L6c
            goto L8a
        L89:
            r3 = 0
        L8a:
            java.lang.String r8 = com.taobao.accs.client.GlobalClientInfo.mCookieSec     // Catch: java.lang.Throwable -> Lab
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Throwable -> Lab
            if (r8 != 0) goto Lad
            java.lang.String r8 = com.taobao.accs.antibrush.AntiBrush.mHost     // Catch: java.lang.Throwable -> Lab
            java.lang.String r8 = com.taobao.accs.antibrush.CookieMgr.getCookieSec(r8)     // Catch: java.lang.Throwable -> Lab
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Throwable -> Lab
            if (r8 == 0) goto Lad
            java.lang.String r8 = "cookie invalid, clear"
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lab
            com.taobao.accs.utl.ALog.m46595e(r0, r8, r9)     // Catch: java.lang.Throwable -> Lab
            android.content.Context r8 = r7.mContext     // Catch: java.lang.Throwable -> Lab
            com.taobao.accs.utl.UtilityImpl.clearCookie(r8)     // Catch: java.lang.Throwable -> Lab
            return r3
        Lab:
            r8 = move-exception
            goto Lae
        Lad:
            return r3
        Lae:
            java.lang.String r9 = "checkAntiBrush error"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.taobao.accs.utl.ALog.m46594e(r0, r9, r8, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.antibrush.AntiBrush.checkAntiBrush(java.net.URL, java.util.Map):boolean");
    }
}
