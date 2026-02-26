package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.AbstractC2995m;
import androidx.work.impl.C2987v;
import androidx.work.impl.C2988w;
import androidx.work.impl.InterfaceC2948e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.C2941d;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p484p4.AbstractC20052a;
import p667v4.C22379m;
import p667v4.C22387u;

/* renamed from: androidx.work.impl.background.systemalarm.a */
/* loaded from: classes3.dex */
public class C2938a implements InterfaceC2948e {

    /* renamed from: e */
    public static final String f10644e = AbstractC2995m.m14049i("CommandHandler");

    /* renamed from: a */
    public final Context f10645a;

    /* renamed from: b */
    public final Map f10646b = new HashMap();

    /* renamed from: c */
    public final Object f10647c = new Object();

    /* renamed from: d */
    public final C2988w f10648d;

    public C2938a(Context context, C2988w c2988w) {
        this.f10645a = context;
        this.f10648d = c2988w;
    }

    /* renamed from: a */
    public static Intent m13838a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* renamed from: b */
    public static Intent m13839b(Context context, C22379m c22379m) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return m13847s(intent, c22379m);
    }

    /* renamed from: d */
    public static Intent m13840d(Context context, C22379m c22379m, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z11);
        return m13847s(intent, c22379m);
    }

    /* renamed from: e */
    public static Intent m13841e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    /* renamed from: f */
    public static Intent m13842f(Context context, C22379m c22379m) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return m13847s(intent, c22379m);
    }

    /* renamed from: g */
    public static Intent m13843g(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* renamed from: h */
    public static Intent m13844h(Context context, C22379m c22379m) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return m13847s(intent, c22379m);
    }

    /* renamed from: o */
    public static boolean m13845o(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public static C22379m m13846r(Intent intent) {
        return new C22379m(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* renamed from: s */
    public static Intent m13847s(Intent intent, C22379m c22379m) {
        intent.putExtra("KEY_WORKSPEC_ID", c22379m.m71324b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", c22379m.m71323a());
        return intent;
    }

    @Override // androidx.work.impl.InterfaceC2948e
    /* renamed from: c */
    public void mo13848c(C22379m c22379m, boolean z11) {
        synchronized (this.f10647c) {
            try {
                C2940c c2940c = (C2940c) this.f10646b.remove(c22379m);
                this.f10648d.m14016b(c22379m);
                if (c2940c != null) {
                    c2940c.m13865h(z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final void m13849i(Intent intent, int i11, C2941d c2941d) {
        AbstractC2995m.m14047e().mo14050a(f10644e, "Handling constraints changed " + intent);
        new C2939b(this.f10645a, i11, c2941d).m13857a();
    }

    /* renamed from: j */
    public final void m13850j(Intent intent, int i11, C2941d c2941d) {
        synchronized (this.f10647c) {
            try {
                C22379m c22379mM13846r = m13846r(intent);
                AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
                String str = f10644e;
                abstractC2995mM14047e.mo14050a(str, "Handing delay met for " + c22379mM13846r);
                if (this.f10646b.containsKey(c22379mM13846r)) {
                    AbstractC2995m.m14047e().mo14050a(str, "WorkSpec " + c22379mM13846r + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    C2940c c2940c = new C2940c(this.f10645a, i11, c2941d, this.f10648d.m14018d(c22379mM13846r));
                    this.f10646b.put(c22379mM13846r, c2940c);
                    c2940c.m13864g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public final void m13851k(Intent intent, int i11) {
        C22379m c22379mM13846r = m13846r(intent);
        boolean z11 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        AbstractC2995m.m14047e().mo14050a(f10644e, "Handling onExecutionCompleted " + intent + AVFSCacheConstants.COMMA_SEP + i11);
        mo13848c(c22379mM13846r, z11);
    }

    /* renamed from: l */
    public final void m13852l(Intent intent, int i11, C2941d c2941d) {
        AbstractC2995m.m14047e().mo14050a(f10644e, "Handling reschedule " + intent + AVFSCacheConstants.COMMA_SEP + i11);
        c2941d.m13873g().m13911y();
    }

    /* renamed from: m */
    public final void m13853m(Intent intent, int i11, C2941d c2941d) {
        C22379m c22379mM13846r = m13846r(intent);
        AbstractC2995m abstractC2995mM14047e = AbstractC2995m.m14047e();
        String str = f10644e;
        abstractC2995mM14047e.mo14050a(str, "Handling schedule work for " + c22379mM13846r);
        WorkDatabase workDatabaseM13907u = c2941d.m13873g().m13907u();
        workDatabaseM13907u.m12638l();
        try {
            C22387u c22387uMo71357h = workDatabaseM13907u.mo13803k0().mo71357h(c22379mM13846r.m71324b());
            if (c22387uMo71357h == null) {
                AbstractC2995m.m14047e().mo14057k(str, "Skipping scheduling " + c22379mM13846r + " because it's no longer in the DB");
                return;
            }
            if (c22387uMo71357h.f66479b.isFinished()) {
                AbstractC2995m.m14047e().mo14057k(str, "Skipping scheduling " + c22379mM13846r + "because it is finished.");
                return;
            }
            long jM71341c = c22387uMo71357h.m71341c();
            if (c22387uMo71357h.m71345h()) {
                AbstractC2995m.m14047e().mo14050a(str, "Opportunistically setting an alarm for " + c22379mM13846r + "at " + jM71341c);
                AbstractC20052a.m64346c(this.f10645a, workDatabaseM13907u, c22379mM13846r, jM71341c);
                c2941d.m13872f().mo72562a().execute(new C2941d.b(c2941d, m13838a(this.f10645a), i11));
            } else {
                AbstractC2995m.m14047e().mo14050a(str, "Setting up Alarms for " + c22379mM13846r + "at " + jM71341c);
                AbstractC20052a.m64346c(this.f10645a, workDatabaseM13907u, c22379mM13846r, jM71341c);
            }
            workDatabaseM13907u.m12633c0();
        } finally {
            workDatabaseM13907u.m12645u();
        }
    }

    /* renamed from: n */
    public final void m13854n(Intent intent, C2941d c2941d) {
        List<C2987v> listM14017c;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i11 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listM14017c = new ArrayList(1);
            C2987v c2987vM14016b = this.f10648d.m14016b(new C22379m(string, i11));
            if (c2987vM14016b != null) {
                listM14017c.add(c2987vM14016b);
            }
        } else {
            listM14017c = this.f10648d.m14017c(string);
        }
        for (C2987v c2987v : listM14017c) {
            AbstractC2995m.m14047e().mo14050a(f10644e, "Handing stopWork work for " + string);
            c2941d.m13873g().m13897D(c2987v);
            AbstractC20052a.m64344a(this.f10645a, c2941d.m13873g().m13907u(), c2987v.m14014a());
            c2941d.mo13848c(c2987v.m14014a(), false);
        }
    }

    /* renamed from: p */
    public boolean m13855p() {
        boolean z11;
        synchronized (this.f10647c) {
            z11 = !this.f10646b.isEmpty();
        }
        return z11;
    }

    /* renamed from: q */
    public void m13856q(Intent intent, int i11, C2941d c2941d) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m13849i(intent, i11, c2941d);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m13852l(intent, i11, c2941d);
            return;
        }
        if (!m13845o(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            AbstractC2995m.m14047e().mo14052c(f10644e, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m13853m(intent, i11, c2941d);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m13850j(intent, i11, c2941d);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m13854n(intent, c2941d);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m13851k(intent, i11);
            return;
        }
        AbstractC2995m.m14047e().mo14057k(f10644e, "Ignoring intent " + intent);
    }
}
