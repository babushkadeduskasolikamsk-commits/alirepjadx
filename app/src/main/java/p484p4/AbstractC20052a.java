package p484p4;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC2995m;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.C2938a;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import p667v4.AbstractC22378l;
import p667v4.C22375i;
import p667v4.C22379m;
import p667v4.InterfaceC22376j;
import p697w4.C22654h;

/* renamed from: p4.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20052a {

    /* renamed from: a */
    public static final String f58805a = AbstractC2995m.m14049i("Alarms");

    /* renamed from: p4.a$a */
    public static class a {
        /* renamed from: a */
        public static void m64348a(AlarmManager alarmManager, int i11, long j11, PendingIntent pendingIntent) {
            alarmManager.setExact(i11, j11, pendingIntent);
        }
    }

    /* renamed from: a */
    public static void m64344a(Context context, WorkDatabase workDatabase, C22379m c22379m) {
        InterfaceC22376j interfaceC22376jMo13800h0 = workDatabase.mo13800h0();
        C22375i c22375iMo71315e = interfaceC22376jMo13800h0.mo71315e(c22379m);
        if (c22375iMo71315e != null) {
            m64345b(context, c22379m, c22375iMo71315e.f66451c);
            AbstractC2995m.m14047e().mo14050a(f58805a, "Removing SystemIdInfo for workSpecId (" + c22379m + ")");
            interfaceC22376jMo13800h0.mo71311a(c22379m);
        }
    }

    /* renamed from: b */
    public static void m64345b(Context context, C22379m c22379m, int i11) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i11, C2938a.m13839b(context, c22379m), Build.VERSION.SDK_INT >= 23 ? 603979776 : UCCore.VERIFY_POLICY_PAK_QUICK);
        if (service == null || alarmManager == null) {
            return;
        }
        AbstractC2995m.m14047e().mo14050a(f58805a, "Cancelling existing alarm with (workSpecId, systemId) (" + c22379m + AVFSCacheConstants.COMMA_SEP + i11 + ")");
        alarmManager.cancel(service);
    }

    /* renamed from: c */
    public static void m64346c(Context context, WorkDatabase workDatabase, C22379m c22379m, long j11) {
        InterfaceC22376j interfaceC22376jMo13800h0 = workDatabase.mo13800h0();
        C22375i c22375iMo71315e = interfaceC22376jMo13800h0.mo71315e(c22379m);
        if (c22375iMo71315e != null) {
            m64345b(context, c22379m, c22375iMo71315e.f66451c);
            m64347d(context, c22379m, c22375iMo71315e.f66451c, j11);
        } else {
            int iM72184c = new C22654h(workDatabase).m72184c();
            interfaceC22376jMo13800h0.mo71313c(AbstractC22378l.m71322a(c22379m, iM72184c));
            m64347d(context, c22379m, iM72184c, j11);
        }
    }

    /* renamed from: d */
    public static void m64347d(Context context, C22379m c22379m, int i11, long j11) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i11, C2938a.m13839b(context, c22379m), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            a.m64348a(alarmManager, 0, j11, service);
        }
    }
}
