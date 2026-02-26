package p507q4;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.util.InterfaceC1607b;
import androidx.work.AbstractC2995m;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.C2949e0;
import androidx.work.impl.InterfaceC2975t;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p667v4.AbstractC22378l;
import p667v4.AbstractC22390x;
import p667v4.C22375i;
import p667v4.C22379m;
import p667v4.C22387u;
import p667v4.InterfaceC22388v;
import p697w4.C22654h;

/* renamed from: q4.d */
/* loaded from: classes.dex */
public class C20363d implements InterfaceC2975t {

    /* renamed from: e */
    public static final String f59961e = AbstractC2995m.m14049i("SystemJobScheduler");

    /* renamed from: a */
    public final Context f59962a;

    /* renamed from: b */
    public final JobScheduler f59963b;

    /* renamed from: c */
    public final C2949e0 f59964c;

    /* renamed from: d */
    public final C20362c f59965d;

    public C20363d(Context context, C2949e0 c2949e0) {
        this(context, c2949e0, (JobScheduler) context.getSystemService("jobscheduler"), new C20362c(context));
    }

    /* renamed from: b */
    public static void m65181b(Context context) {
        List listM65184g;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listM65184g = m65184g(context, jobScheduler)) == null || listM65184g.isEmpty()) {
            return;
        }
        Iterator it = listM65184g.iterator();
        while (it.hasNext()) {
            m65182c(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    /* renamed from: c */
    public static void m65182c(JobScheduler jobScheduler, int i11) {
        try {
            jobScheduler.cancel(i11);
        } catch (Throwable th2) {
            AbstractC2995m.m14047e().mo14053d(f59961e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i11)), th2);
        }
    }

    /* renamed from: f */
    public static List m65183f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM65184g = m65184g(context, jobScheduler);
        if (listM65184g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM65184g) {
            C22379m c22379mM65185h = m65185h(jobInfo);
            if (c22379mM65185h != null && str.equals(c22379mM65185h.m71324b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static List m65184g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th2) {
            AbstractC2995m.m14047e().mo14053d(f59961e, "getAllPendingJobs() is not reliable on this device.", th2);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static C22379m m65185h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C22379m(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m65186i(Context context, C2949e0 c2949e0) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM65184g = m65184g(context, jobScheduler);
        List listMo71314d = c2949e0.m13907u().mo13800h0().mo71314d();
        boolean z11 = false;
        HashSet hashSet = new HashSet(listM65184g != null ? listM65184g.size() : 0);
        if (listM65184g != null && !listM65184g.isEmpty()) {
            for (JobInfo jobInfo : listM65184g) {
                C22379m c22379mM65185h = m65185h(jobInfo);
                if (c22379mM65185h != null) {
                    hashSet.add(c22379mM65185h.m71324b());
                } else {
                    m65182c(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it = listMo71314d.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                AbstractC2995m.m14047e().mo14050a(f59961e, "Reconciling jobs");
                z11 = true;
                break;
            }
        }
        if (!z11) {
            return z11;
        }
        WorkDatabase workDatabaseM13907u = c2949e0.m13907u();
        workDatabaseM13907u.m12638l();
        try {
            InterfaceC22388v interfaceC22388vMo13803k0 = workDatabaseM13907u.mo13803k0();
            Iterator it2 = listMo71314d.iterator();
            while (it2.hasNext()) {
                interfaceC22388vMo13803k0.mo71363n((String) it2.next(), -1L);
            }
            workDatabaseM13907u.m12633c0();
            workDatabaseM13907u.m12645u();
            return z11;
        } catch (Throwable th2) {
            workDatabaseM13907u.m12645u();
            throw th2;
        }
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: a */
    public void mo13973a(C22387u... c22387uArr) {
        List listM65183f;
        WorkDatabase workDatabaseM13907u = this.f59964c.m13907u();
        C22654h c22654h = new C22654h(workDatabaseM13907u);
        for (C22387u c22387u : c22387uArr) {
            workDatabaseM13907u.m12638l();
            try {
                C22387u c22387uMo71357h = workDatabaseM13907u.mo13803k0().mo71357h(c22387u.f66478a);
                if (c22387uMo71357h == null) {
                    AbstractC2995m.m14047e().mo14057k(f59961e, "Skipping scheduling " + c22387u.f66478a + " because it's no longer in the DB");
                    workDatabaseM13907u.m12633c0();
                } else if (c22387uMo71357h.f66479b != WorkInfo$State.ENQUEUED) {
                    AbstractC2995m.m14047e().mo14057k(f59961e, "Skipping scheduling " + c22387u.f66478a + " because it is no longer enqueued");
                    workDatabaseM13907u.m12633c0();
                } else {
                    C22379m c22379mM71375a = AbstractC22390x.m71375a(c22387u);
                    C22375i c22375iMo71315e = workDatabaseM13907u.mo13800h0().mo71315e(c22379mM71375a);
                    int iM72185e = c22375iMo71315e != null ? c22375iMo71315e.f66451c : c22654h.m72185e(this.f59964c.m13902n().m13745i(), this.f59964c.m13902n().m13743g());
                    if (c22375iMo71315e == null) {
                        this.f59964c.m13907u().mo13800h0().mo71313c(AbstractC22378l.m71322a(c22379mM71375a, iM72185e));
                    }
                    m65187j(c22387u, iM72185e);
                    if (Build.VERSION.SDK_INT == 23 && (listM65183f = m65183f(this.f59962a, this.f59963b, c22387u.f66478a)) != null) {
                        int iIndexOf = listM65183f.indexOf(Integer.valueOf(iM72185e));
                        if (iIndexOf >= 0) {
                            listM65183f.remove(iIndexOf);
                        }
                        m65187j(c22387u, !listM65183f.isEmpty() ? ((Integer) listM65183f.get(0)).intValue() : c22654h.m72185e(this.f59964c.m13902n().m13745i(), this.f59964c.m13902n().m13743g()));
                    }
                    workDatabaseM13907u.m12633c0();
                }
            } finally {
                workDatabaseM13907u.m12645u();
            }
        }
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: d */
    public void mo13974d(String str) {
        List listM65183f = m65183f(this.f59962a, this.f59963b, str);
        if (listM65183f == null || listM65183f.isEmpty()) {
            return;
        }
        Iterator it = listM65183f.iterator();
        while (it.hasNext()) {
            m65182c(this.f59963b, ((Integer) it.next()).intValue());
        }
        this.f59964c.m13907u().mo13800h0().mo71317g(str);
    }

    @Override // androidx.work.impl.InterfaceC2975t
    /* renamed from: e */
    public boolean mo13975e() {
        return true;
    }

    /* renamed from: j */
    public void m65187j(C22387u c22387u, int i11) {
        JobInfo jobInfoM65180a = this.f59965d.m65180a(c22387u, i11);
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        String str = f59961e;
        abstractC2995mM14047e.mo14050a(str, "Scheduling work ID " + c22387u.f66478a + "Job ID " + i11);
        try {
            if (this.f59963b.schedule(jobInfoM65180a) == 0) {
                AbstractC2995m.m14047e().mo14057k(str, "Unable to schedule work ID " + c22387u.f66478a);
                if (c22387u.f66494q && c22387u.f66495r == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c22387u.f66494q = false;
                    AbstractC2995m.m14047e().mo14050a(str, String.format("Scheduling a non-expedited job (work ID %s)", c22387u.f66478a));
                    m65187j(c22387u, i11);
                }
            }
        } catch (IllegalStateException e11) {
            List listM65184g = m65184g(this.f59962a, this.f59963b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listM65184g != null ? listM65184g.size() : 0), Integer.valueOf(this.f59964c.m13907u().mo13803k0().mo71353d().size()), Integer.valueOf(this.f59964c.m13902n().m13744h()));
            AbstractC2995m.m14047e().mo14052c(f59961e, str2);
            IllegalStateException illegalStateException = new IllegalStateException(str2, e11);
            InterfaceC1607b interfaceC1607bM13748l = this.f59964c.m13902n().m13748l();
            if (interfaceC1607bM13748l == null) {
                throw illegalStateException;
            }
            interfaceC1607bM13748l.accept(illegalStateException);
        } catch (Throwable th2) {
            AbstractC2995m.m14047e().mo14053d(f59961e, "Unable to schedule " + c22387u, th2);
        }
    }

    public C20363d(Context context, C2949e0 c2949e0, JobScheduler jobScheduler, C20362c c20362c) {
        this.f59962a = context;
        this.f59964c = c2949e0;
        this.f59963b = jobScheduler;
        this.f59965d = c20362c;
    }
}
