package p507q4;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.AbstractC2995m;
import androidx.work.BackoffPolicy;
import androidx.work.C2924c;
import androidx.work.NetworkType;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import p667v4.C22387u;

/* renamed from: q4.c */
/* loaded from: classes.dex */
public class C20362c {

    /* renamed from: b */
    public static final String f59958b = AbstractC2995m.m14049i("SystemJobInfoConverter");

    /* renamed from: a */
    public final ComponentName f59959a;

    /* renamed from: q4.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f59960a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f59960a = iArr;
            try {
                iArr[NetworkType.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59960a[NetworkType.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59960a[NetworkType.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59960a[NetworkType.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59960a[NetworkType.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C20362c(Context context) {
        this.f59959a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* renamed from: b */
    public static JobInfo.TriggerContentUri m65177b(C2924c.c cVar) {
        boolean zM13771b = cVar.m13771b();
        AbstractC20361b.m65176a();
        return AbstractC20360a.m65175a(cVar.m13770a(), zM13771b ? 1 : 0);
    }

    /* renamed from: c */
    public static int m65178c(NetworkType networkType) {
        int i11 = a.f59960a[networkType.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 != 4) {
            if (i11 == 5 && Build.VERSION.SDK_INT >= 26) {
                return 4;
            }
        } else if (Build.VERSION.SDK_INT >= 24) {
            return 3;
        }
        AbstractC2995m.m14047e().mo14050a(f59958b, "API version too low. Cannot convert network type value " + networkType);
        return 1;
    }

    /* renamed from: d */
    public static void m65179d(JobInfo.Builder builder, NetworkType networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m65178c(networkType));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* renamed from: a */
    public JobInfo m65180a(C22387u c22387u, int i11) {
        C2924c c2924c = c22387u.f66487j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c22387u.f66478a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c22387u.m71343f());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c22387u.m71347j());
        JobInfo.Builder extras = new JobInfo.Builder(i11, this.f59959a).setRequiresCharging(c2924c.m13761g()).setRequiresDeviceIdle(c2924c.m13762h()).setExtras(persistableBundle);
        m65179d(extras, c2924c.m13758d());
        if (!c2924c.m13762h()) {
            extras.setBackoffCriteria(c22387u.f66490m, c22387u.f66489l == BackoffPolicy.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(c22387u.m71341c() - System.currentTimeMillis(), 0L);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c22387u.f66494q) {
            extras.setImportantWhileForeground(true);
        }
        if (i12 >= 24 && c2924c.m13759e()) {
            Iterator it = c2924c.m13757c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m65177b((C2924c.c) it.next()));
            }
            extras.setTriggerContentUpdateDelay(c2924c.m13756b());
            extras.setTriggerContentMaxDelay(c2924c.m13755a());
        }
        extras.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 26) {
            extras.setRequiresBatteryNotLow(c2924c.m13760f());
            extras.setRequiresStorageNotLow(c2924c.m13763i());
        }
        boolean z11 = c22387u.f66488k > 0;
        boolean z12 = jMax > 0;
        if (i13 >= 31 && c22387u.f66494q && !z11 && !z12) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
