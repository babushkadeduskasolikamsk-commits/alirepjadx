package ru.mail.libverify.utils;

import android.content.BroadcastReceiver;

/* loaded from: classes6.dex */
public class BatteryLevelReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static volatile boolean f63096a = false;

    /* renamed from: a */
    public static boolean m68347a() {
        return f63096a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceive(android.content.Context r6, android.content.Intent r7) {
        /*
            r5 = this;
            if (r6 == 0) goto La0
            if (r7 == 0) goto La0
            java.lang.String r0 = r7.getAction()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L10
            goto La0
        L10:
            boolean r0 = ru.mail.libverify.api.AbstractC21064g.m67482g(r6)
            if (r0 != 0) goto L18
            goto La0
        L18:
            java.lang.String r0 = r7.getAction()
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r0
            java.lang.String r0 = "BatteryLevelReceiver"
            java.lang.String r4 = "onReceive %s"
            hh0.AbstractC15131a.m52855d(r0, r4, r2)
            java.lang.String r7 = r7.getAction()
            int r0 = r7.hashCode()
            r2 = -1980154005(0xffffffff89f93f6b, float:-6.0004207E-33)
            r4 = 2
            if (r0 == r2) goto L65
            r2 = -1886648615(0xffffffff8f8c06d9, float:-1.3807703E-29)
            if (r0 == r2) goto L5b
            r2 = 490310653(0x1d398bfd, float:2.4556918E-21)
            if (r0 == r2) goto L51
            r2 = 1019184907(0x3cbf870b, float:0.023379823)
            if (r0 == r2) goto L47
            goto L6f
        L47:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L6f
            r7 = 1
            goto L70
        L51:
            java.lang.String r0 = "android.intent.action.BATTERY_LOW"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L6f
            r7 = 0
            goto L70
        L5b:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L6f
            r7 = 3
            goto L70
        L65:
            java.lang.String r0 = "android.intent.action.BATTERY_OKAY"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L6f
            r7 = 2
            goto L70
        L6f:
            r7 = -1
        L70:
            java.lang.String r0 = "battery_level_low"
            if (r7 == 0) goto L8b
            if (r7 == r1) goto L7a
            if (r7 == r4) goto L7a
            r7 = 0
            goto L9b
        L7a:
            ru.mail.libverify.utils.BatteryLevelReceiver.f63096a = r3
            android.content.Intent r7 = new android.content.Intent
            ru.mail.libverify.q0.a r1 = ru.mail.libverify.p584q0.EnumC21234a.SERVICE_SETTINGS_BATTERY_STATE_CHANGED
            java.lang.String r1 = r1.name()
            r7.<init>(r1)
            r7.putExtra(r0, r3)
            goto L9b
        L8b:
            ru.mail.libverify.utils.BatteryLevelReceiver.f63096a = r1
            android.content.Intent r7 = new android.content.Intent
            ru.mail.libverify.q0.a r2 = ru.mail.libverify.p584q0.EnumC21234a.SERVICE_SETTINGS_BATTERY_STATE_CHANGED
            java.lang.String r2 = r2.name()
            r7.<init>(r2)
            r7.putExtra(r0, r1)
        L9b:
            if (r7 == 0) goto La0
            hh0.AbstractC15135e.m52864a(r6, r7)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.utils.BatteryLevelReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
