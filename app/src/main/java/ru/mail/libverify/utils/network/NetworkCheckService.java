package ru.mail.libverify.utils.network;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.JobIntentService;
import androidx.core.app.VerifySafeJobIntentService;
import gf0.AbstractC14831e;
import hh0.AbstractC15131a;

/* loaded from: classes6.dex */
public class NetworkCheckService extends VerifySafeJobIntentService {

    /* renamed from: b */
    public final Object f63102b = new Object();

    /* renamed from: a */
    public final long f63101a = System.nanoTime();

    /* renamed from: f */
    public static void m68350f(Context context) {
        try {
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null) {
                if (jobScheduler.schedule(new JobInfo.Builder(context.getResources().getInteger(AbstractC14831e.f43825c), new ComponentName(context, (Class<?>) NetworkCheckService.class)).setRequiredNetworkType(1).build()) == 1) {
                    return;
                }
            }
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("NetworkCheckService", "failed to start network check", th2);
        }
        try {
            JobIntentService.enqueueWork(context.getApplicationContext(), (Class<?>) NetworkCheckService.class, context.getResources().getInteger(AbstractC14831e.f43825c), new Intent("check_default"));
        } catch (Throwable th3) {
            AbstractC15131a.m52858g("NetworkCheckService", "failed to start a service", th3);
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final void onDestroy() {
        AbstractC15131a.m52861j("NetworkCheckService", "service destroyed");
        super.onDestroy();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085 A[EDGE_INSN: B:39:0x0085->B:34:0x0085 BREAK  A[LOOP:0: B:7:0x0022->B:6:0x001e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0076 -> B:28:0x0078). Please report as a decompilation issue!!! */
    @Override // androidx.core.app.JobIntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onHandleWork(android.content.Intent r18) {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r0 = "NetworkCheckService"
            java.lang.String r2 = "onHandleIntent started"
            hh0.AbstractC15131a.m52861j(r0, r2)
            long r2 = java.lang.System.nanoTime()
            long r4 = r1.f63101a
            long r2 = r2 - r4
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 / r4
            r0 = 1
            r6 = 0
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 >= 0) goto L1d
            r8 = 1
            goto L78
        L1d:
            r8 = 1
        L1e:
            r9 = 600000(0x927c0, double:2.964394E-318)
            long r9 = r9 - r2
        L22:
            int r2 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r2 <= 0) goto L85
            java.lang.Object r3 = r1.f63102b
            monitor-enter(r3)
            java.lang.String r11 = "NetworkCheckService"
            java.lang.String r12 = "onHandleIntent on iteration = %d remaining time = %d"
            java.lang.Integer r13 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            java.lang.Long r14 = java.lang.Long.valueOf(r9)     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            r15 = 2
            java.lang.Object[] r15 = new java.lang.Object[r15]     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            r16 = 0
            r15[r16] = r13     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            r15[r0] = r14     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            hh0.AbstractC15131a.m52863l(r11, r12, r15)     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            java.lang.Object r11 = r1.f63102b     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            if (r2 >= 0) goto L47
            r9 = r6
            goto L52
        L47:
            int r2 = r8 * r8
            int r2 = r2 * 200
            long r12 = (long) r2     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            int r2 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r2 <= 0) goto L51
            goto L52
        L51:
            r9 = r12
        L52:
            r11.wait(r9)     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            ru.mail.verify.core.utils.network.NetworkStateReceiver.m68406j(r1)     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            boolean r2 = ru.mail.verify.core.utils.network.NetworkStateReceiver.m68399c()     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            if (r2 == 0) goto L69
            java.lang.String r0 = "NetworkCheckService"
            java.lang.String r2 = "onHandleIntent internet connection detected"
            hh0.AbstractC15131a.m52861j(r0, r2)     // Catch: java.lang.Throwable -> L67 java.lang.InterruptedException -> L7a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
            goto L85
        L67:
            r0 = move-exception
            goto L83
        L69:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
            int r8 = r8 + 1
            long r2 = java.lang.System.nanoTime()
            long r9 = r1.f63101a
            long r2 = r2 - r9
            long r2 = r2 / r4
            int r9 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r9 >= 0) goto L1e
        L78:
            r9 = r6
            goto L22
        L7a:
            java.lang.String r0 = "NetworkCheckService"
            java.lang.String r2 = "onHandleIntent wait loop interrupted"
            hh0.AbstractC15131a.m52857f(r0, r2)     // Catch: java.lang.Throwable -> L67
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
            goto L85
        L83:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
            throw r0
        L85:
            java.lang.String r0 = "NetworkCheckService"
            java.lang.String r2 = "onHandleIntent completed"
            hh0.AbstractC15131a.m52861j(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.utils.network.NetworkCheckService.onHandleWork(android.content.Intent):void");
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        AbstractC15131a.m52861j("NetworkCheckService", "onStartCommand");
        return super.onStartCommand(intent, i11, i12);
    }
}
