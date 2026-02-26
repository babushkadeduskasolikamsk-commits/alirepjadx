package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.AbstractC2995m;
import androidx.work.C2927f;
import androidx.work.impl.C2949e0;
import androidx.work.impl.InterfaceC2948e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p543r4.C20655e;
import p543r4.InterfaceC20653c;
import p543r4.InterfaceC20654d;
import p667v4.AbstractC22390x;
import p667v4.C22379m;
import p667v4.C22387u;
import p732x4.InterfaceC22905c;

/* renamed from: androidx.work.impl.foreground.a */
/* loaded from: classes3.dex */
public class C2957a implements InterfaceC20653c, InterfaceC2948e {

    /* renamed from: k */
    public static final String f10724k = AbstractC2995m.m14049i("SystemFgDispatcher");

    /* renamed from: a */
    public Context f10725a;

    /* renamed from: b */
    public C2949e0 f10726b;

    /* renamed from: c */
    public final InterfaceC22905c f10727c;

    /* renamed from: d */
    public final Object f10728d = new Object();

    /* renamed from: e */
    public C22379m f10729e;

    /* renamed from: f */
    public final Map f10730f;

    /* renamed from: g */
    public final Map f10731g;

    /* renamed from: h */
    public final Set f10732h;

    /* renamed from: i */
    public final InterfaceC20654d f10733i;

    /* renamed from: j */
    public b f10734j;

    /* renamed from: androidx.work.impl.foreground.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f10735a;

        public a(String str) {
            this.f10735a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22387u c22387uM13962h = C2957a.this.f10726b.m13904r().m13962h(this.f10735a);
            if (c22387uM13962h == null || !c22387uM13962h.m71345h()) {
                return;
            }
            synchronized (C2957a.this.f10728d) {
                C2957a.this.f10731g.put(AbstractC22390x.m71375a(c22387uM13962h), c22387uM13962h);
                C2957a.this.f10732h.add(c22387uM13962h);
                C2957a c2957a = C2957a.this;
                c2957a.f10733i.mo66095a(c2957a.f10732h);
            }
        }
    }

    /* renamed from: androidx.work.impl.foreground.a$b */
    public interface b {
        /* renamed from: a */
        void mo13916a(int i11, Notification notification);

        /* renamed from: c */
        void mo13917c(int i11, int i12, Notification notification);

        /* renamed from: d */
        void mo13918d(int i11);

        void stop();
    }

    public C2957a(Context context) {
        this.f10725a = context;
        C2949e0 c2949e0M13893p = C2949e0.m13893p(context);
        this.f10726b = c2949e0M13893p;
        this.f10727c = c2949e0M13893p.m13908v();
        this.f10729e = null;
        this.f10730f = new LinkedHashMap();
        this.f10732h = new HashSet();
        this.f10731g = new HashMap();
        this.f10733i = new C20655e(this.f10726b.m13906t(), this);
        this.f10726b.m13904r().m13961g(this);
    }

    /* renamed from: d */
    public static Intent m13922d(Context context, C22379m c22379m, C2927f c2927f) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c2927f.m13794c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c2927f.m13792a());
        intent.putExtra("KEY_NOTIFICATION", c2927f.m13793b());
        intent.putExtra("KEY_WORKSPEC_ID", c22379m.m71324b());
        intent.putExtra("KEY_GENERATION", c22379m.m71323a());
        return intent;
    }

    /* renamed from: e */
    public static Intent m13923e(Context context, C22379m c22379m, C2927f c2927f) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c22379m.m71324b());
        intent.putExtra("KEY_GENERATION", c22379m.m71323a());
        intent.putExtra("KEY_NOTIFICATION_ID", c2927f.m13794c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c2927f.m13792a());
        intent.putExtra("KEY_NOTIFICATION", c2927f.m13793b());
        return intent;
    }

    /* renamed from: g */
    public static Intent m13924g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: b */
    public void mo13861b(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C22387u c22387u = (C22387u) it.next();
            String str = c22387u.f66478a;
            AbstractC2995m.m14047e().mo14050a(f10724k, "Constraints unmet for WorkSpec " + str);
            this.f10726b.m13896C(AbstractC22390x.m71375a(c22387u));
        }
    }

    @Override // androidx.work.impl.InterfaceC2948e
    /* renamed from: c */
    public void mo13848c(C22379m c22379m, boolean z11) {
        Map.Entry entry;
        synchronized (this.f10728d) {
            try {
                C22387u c22387u = (C22387u) this.f10731g.remove(c22379m);
                if (c22387u != null ? this.f10732h.remove(c22387u) : false) {
                    this.f10733i.mo66095a(this.f10732h);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C2927f c2927f = (C2927f) this.f10730f.remove(c22379m);
        if (c22379m.equals(this.f10729e) && this.f10730f.size() > 0) {
            Iterator it = this.f10730f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f10729e = (C22379m) entry.getKey();
            if (this.f10734j != null) {
                C2927f c2927f2 = (C2927f) entry.getValue();
                this.f10734j.mo13917c(c2927f2.m13794c(), c2927f2.m13792a(), c2927f2.m13793b());
                this.f10734j.mo13918d(c2927f2.m13794c());
            }
        }
        b bVar = this.f10734j;
        if (c2927f == null || bVar == null) {
            return;
        }
        AbstractC2995m.m14047e().mo14050a(f10724k, "Removing Notification (id: " + c2927f.m13794c() + ", workSpecId: " + c22379m + ", notificationType: " + c2927f.m13792a());
        bVar.mo13918d(c2927f.m13794c());
    }

    @Override // p543r4.InterfaceC20653c
    /* renamed from: f */
    public void mo13863f(List list) {
    }

    /* renamed from: h */
    public final void m13925h(Intent intent) {
        AbstractC2995m.m14047e().mo14054f(f10724k, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f10726b.m13898j(UUID.fromString(stringExtra));
    }

    /* renamed from: i */
    public final void m13926i(Intent intent) {
        int iM13792a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        C22379m c22379m = new C22379m(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC2995m.m14047e().mo14050a(f10724k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null || this.f10734j == null) {
            return;
        }
        this.f10730f.put(c22379m, new C2927f(intExtra, notification, intExtra2));
        if (this.f10729e == null) {
            this.f10729e = c22379m;
            this.f10734j.mo13917c(intExtra, intExtra2, notification);
            return;
        }
        this.f10734j.mo13916a(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f10730f.entrySet().iterator();
        while (it.hasNext()) {
            iM13792a |= ((C2927f) ((Map.Entry) it.next()).getValue()).m13792a();
        }
        C2927f c2927f = (C2927f) this.f10730f.get(this.f10729e);
        if (c2927f != null) {
            this.f10734j.mo13917c(c2927f.m13794c(), iM13792a, c2927f.m13793b());
        }
    }

    /* renamed from: j */
    public final void m13927j(Intent intent) {
        AbstractC2995m.m14047e().mo14054f(f10724k, "Started foreground service " + intent);
        this.f10727c.mo72564c(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    /* renamed from: k */
    public void m13928k(Intent intent) {
        AbstractC2995m.m14047e().mo14054f(f10724k, "Stopping foreground service");
        b bVar = this.f10734j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* renamed from: l */
    public void m13929l() {
        this.f10734j = null;
        synchronized (this.f10728d) {
            this.f10733i.reset();
        }
        this.f10726b.m13904r().m13965l(this);
    }

    /* renamed from: m */
    public void m13930m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m13927j(intent);
            m13926i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m13926i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m13925h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m13928k(intent);
        }
    }

    /* renamed from: n */
    public void m13931n(b bVar) {
        if (this.f10734j != null) {
            AbstractC2995m.m14047e().mo14052c(f10724k, "A callback already exists.");
        } else {
            this.f10734j = bVar;
        }
    }
}
