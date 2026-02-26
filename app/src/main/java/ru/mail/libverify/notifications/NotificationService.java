package ru.mail.libverify.notifications;

import android.app.IntentService;

/* loaded from: classes6.dex */
public class NotificationService extends IntentService {
    public NotificationService() {
        super("NotificationService");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onHandleIntent(android.content.Intent r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.String r0 = r8.getAction()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = "NotificationService"
            if (r1 == 0) goto L15
            java.lang.String r8 = "Wrong action type detected"
            hh0.AbstractC15131a.m52857f(r2, r8)
            return
        L15:
            java.lang.String r1 = "notification_id"
            java.lang.String r8 = r8.getStringExtra(r1)
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r4 = 0
            r3[r4] = r0
            r5 = 1
            r3[r5] = r8
            java.lang.String r6 = "received extra %s from notification %s"
            hh0.AbstractC15131a.m52863l(r2, r6, r3)
            r0.getClass()
            int r3 = r0.hashCode()
            r6 = -1
            switch(r3) {
                case -964594249: goto L4a;
                case 1064330403: goto L3f;
                case 1096596436: goto L36;
                default: goto L34;
            }
        L34:
            r1 = -1
            goto L54
        L36:
            java.lang.String r3 = "action_delete"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L54
            goto L34
        L3f:
            java.lang.String r1 = "action_cancel"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L48
            goto L34
        L48:
            r1 = 1
            goto L54
        L4a:
            java.lang.String r1 = "action_confirm"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L53
            goto L34
        L53:
            r1 = 0
        L54:
            switch(r1) {
                case 0: goto L81;
                case 1: goto L77;
                case 2: goto L77;
                default: goto L57;
            }
        L57:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.util.Locale r1 = java.util.Locale.US
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Wrong action type "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = " for NotificationService detected"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r8.<init>(r0)
            java.lang.String r0 = "wrong action type"
            ru.mail.libverify.p582o0.AbstractC21222f.m68250c(r2, r0, r8)
            return
        L77:
            ru.mail.libverify.q0.a r0 = ru.mail.libverify.p584q0.EnumC21234a.SERVICE_NOTIFICATION_CANCEL
            android.os.Message r8 = ru.mail.libverify.p584q0.AbstractC21235e.m68295a(r0, r8)
            lf0.AbstractC18921a.m60819b(r7, r8)
            return
        L81:
            ru.mail.libverify.q0.a r0 = ru.mail.libverify.p584q0.EnumC21234a.SERVICE_NOTIFICATION_CONFIRM
            android.os.Message r8 = ru.mail.libverify.p584q0.AbstractC21235e.m68295a(r0, r8)
            lf0.AbstractC18921a.m60819b(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.notifications.NotificationService.onHandleIntent(android.content.Intent):void");
    }
}
