package com.aliexpress.module.traffic;

import android.app.Activity;
import android.content.Context;
import androidx.view.C2149g0;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.module.traffic.service.interf.ITrafficManager;
import com.aliexpress.module.traffic.src.TrafficLifecycleObserver;
import com.aliexpress.service.utils.AbstractC8190i;
import dk.C14059a;
import java.util.Map;

/* renamed from: com.aliexpress.module.traffic.s */
/* loaded from: classes.dex */
public class C8123s implements ITrafficManager {

    /* renamed from: c */
    public static volatile C8123s f25005c = null;

    /* renamed from: d */
    public static volatile boolean f25006d = false;

    /* renamed from: e */
    public static volatile boolean f25007e = false;

    /* renamed from: a */
    public C8122r f25008a = new C8122r();

    /* renamed from: b */
    public C8107c f25009b = new C8107c();

    /* renamed from: com.aliexpress.module.traffic.s$a */
    public class a implements InterfaceC8119o {
        public a() {
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: a */
        public void mo22650a(String str, String str2, Object... objArr) {
            AbstractC8190i.m30870h(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: b */
        public void mo22651b(String str, String str2, Object... objArr) {
            AbstractC8190i.m30867e(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: c */
        public void mo22652c(String str, String str2, Throwable th2, Object... objArr) {
            AbstractC8190i.m30869g(str, str2, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: d */
        public void mo22653d(String str, String str2, Throwable th2, Object... objArr) {
            AbstractC8190i.m30864b(str, str2, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: e */
        public void mo22654e(String str, Throwable th2, Object... objArr) {
            AbstractC8190i.m30866d(str, th2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: f */
        public void mo22655f(String str, String str2, Object... objArr) {
            AbstractC8190i.m30863a(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: g */
        public void mo22656g(String str, String str2, Object... objArr) {
            AbstractC8190i.m30865c(str, str2, objArr);
        }

        @Override // com.aliexpress.service.utils.AbstractC8190i.a
        /* renamed from: h */
        public void mo22657h(String str, String str2, Object... objArr) {
            AbstractC8190i.m30868f(str, str2, objArr);
        }
    }

    /* renamed from: com.aliexpress.module.traffic.s$b */
    public class b implements InterfaceC8126u {
        public b() {
        }

        @Override // com.aliexpress.module.traffic.InterfaceC8126u
        /* renamed from: a */
        public void mo30576a(String str, Map map) {
            try {
                TrackUtil.onCommitEvent(str, map);
            } catch (Exception e11) {
                C8118n.m30552b("Traffic.Traffic", e11, new Object[0]);
            }
        }
    }

    /* renamed from: c */
    public static C8123s m30564c() {
        if (f25005c == null) {
            synchronized (C8123s.class) {
                try {
                    if (f25005c == null) {
                        f25005c = new C8123s();
                    }
                } finally {
                }
            }
        }
        return f25005c;
    }

    /* renamed from: d */
    public static String m30565d() {
        return C14059a.m49704b().m49710g(TrafficConstants.KEY_SOURCE_APP, null);
    }

    /* renamed from: a */
    public String m30566a() {
        return this.f25009b.m30451a();
    }

    /* renamed from: b */
    public String m30567b() {
        return C8116l.m30533d().m30536c();
    }

    /* renamed from: e */
    public long m30568e() {
        return this.f25008a.m30562a();
    }

    /* renamed from: f */
    public long m30569f() {
        return this.f25008a.m30563b();
    }

    /* renamed from: g */
    public void m30570g(Context context) {
        if (f25006d) {
            return;
        }
        synchronized (this) {
            try {
                if (!f25006d) {
                    m30571h(context);
                    f25006d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.aliexpress.module.traffic.service.interf.ITrafficManager
    public String getActivityReferrer(Activity activity) {
        return C8120p.m30558a().getActivityReferrer(activity);
    }

    /* renamed from: h */
    public final void m30571h(Context context) {
        C8117m.m30545h().m30550k(context);
        C8118n.m30553c().m30557f(new a());
        C8118n.m30554e("Traffic.Traffic", "Application launch, TrafficSdk initialize", new Object[0]);
        C8125t.m30577a().m30580d(new b());
        C8120p.m30558a().m30559b();
        C2149g0.m10339l().mo1133U1().mo10257a(new TrafficLifecycleObserver());
    }

    /* renamed from: i */
    public void m30572i(String str, IReferrerManager$Source iReferrerManager$Source) {
        C8116l.m30533d().m30539g(str, iReferrerManager$Source);
    }

    /* renamed from: j */
    public void m30573j(String str) {
        this.f25009b.m30452b(str);
    }

    /* renamed from: k */
    public void m30574k() {
        if (f25007e) {
            return;
        }
        synchronized (this) {
            try {
                if (!f25007e) {
                    m30575l();
                    f25007e = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public final void m30575l() {
        C8125t.m30578c(TrafficTrackEventId.TRAFFIC_APP_LAUNCH, AbstractC8130v.m30587b());
        ActiveManager.m30410i().m30416l();
    }
}
