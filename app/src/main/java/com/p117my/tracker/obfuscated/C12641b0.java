package com.p117my.tracker.obfuscated;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import com.p117my.tracker.ads.AdEvent;
import com.p117my.tracker.miniapps.MiniAppEvent;
import com.p117my.tracker.obfuscated.C12691m;
import com.p117my.tracker.plugins.MyTrackerPluginConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.b0 */
/* loaded from: classes.dex */
public final class C12641b0 {

    /* renamed from: a */
    final AtomicBoolean f37889a = new AtomicBoolean();

    /* renamed from: b */
    final C12732w0 f37890b;

    /* renamed from: c */
    final Application f37891c;

    /* renamed from: d */
    final C12691m f37892d;

    /* renamed from: e */
    final C12635a f37893e;

    /* renamed from: f */
    final C12655e f37894f;

    /* renamed from: g */
    final C12675i f37895g;

    /* renamed from: h */
    final C12708q0 f37896h;

    /* renamed from: i */
    final C12716s0 f37897i;

    /* renamed from: j */
    C12680j0 f37898j;

    /* renamed from: com.my.tracker.obfuscated.b0$a */
    public final class a implements C12691m.a {
        public a() {
        }

        @Override // com.p117my.tracker.obfuscated.C12691m.a
        /* renamed from: a */
        public void mo45939a() {
            C12641b0.this.f37893e.m45908e();
        }

        @Override // com.p117my.tracker.obfuscated.C12691m.a
        /* renamed from: a */
        public void mo45940a(String str) {
            C12641b0.this.f37894f.m46005b(str);
        }
    }

    public C12641b0(C12732w0 c12732w0, Application application) {
        this.f37890b = c12732w0;
        this.f37891c = application;
        C12728v0.m46445c("MyTracker created, version: 3.0.12");
        C12691m c12691mM46140a = C12691m.m46140a(c12732w0, new a(), application);
        this.f37892d = c12691mM46140a;
        C12716s0 c12716s0M46407a = C12716s0.m46407a(c12691mM46140a, c12732w0.m46451a(), application);
        this.f37897i = c12716s0M46407a;
        this.f37893e = C12635a.m45894a(c12691mM46140a, c12732w0, c12716s0M46407a, application);
        this.f37894f = C12655e.m45999a(c12732w0, application);
        this.f37895g = C12675i.m46054a(c12691mM46140a);
        this.f37896h = C12708q0.m46383a(c12691mM46140a, application);
    }

    /* renamed from: a */
    public static C12641b0 m45922a(String str, C12732w0 c12732w0, Application application) {
        c12732w0.m46462b(str);
        return new C12641b0(c12732w0, application);
    }

    /* renamed from: b */
    public void m45936b(String str, String str2, Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46222b(str, str2, map);
    }

    /* renamed from: a */
    public String m45923a(Intent intent) {
        return this.f37895g.m46055a(intent);
    }

    /* renamed from: b */
    public void m45937b(Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46228d(map);
    }

    /* renamed from: a */
    public void m45924a() {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46200a();
    }

    /* renamed from: b */
    public boolean m45938b() {
        boolean z11 = this.f37889a.get();
        boolean z12 = !z11;
        if (!z11) {
            C12728v0.m46443b("MyTracker error: tracker hasn't been initialized");
        }
        return z12;
    }

    /* renamed from: a */
    public void m45925a(int i11, Intent intent) {
        if (m45938b()) {
            return;
        }
        if (this.f37890b.m46483n()) {
            this.f37896h.m46389a(i11, intent);
        } else {
            C12728v0.m46439a("MyTracker: autotrackingPurchase is disabled, you should enable it before using onActivityResult(*) method");
        }
    }

    /* renamed from: a */
    public void m45926a(int i11, List<Object> list) {
        if (m45938b()) {
            return;
        }
        if (this.f37890b.m46483n()) {
            this.f37896h.m46390a(i11, list);
        } else {
            C12728v0.m46439a("MyTracker: autotrackingPurchase is disabled, you should enable it before using onPurchasesUpdated(*) method");
        }
    }

    /* renamed from: a */
    public void m45927a(int i11, Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46203a(i11, map);
    }

    /* renamed from: a */
    public void m45928a(Activity activity) {
        if (m45938b()) {
            return;
        }
        this.f37893e.m45907d(activity);
    }

    /* renamed from: a */
    public void m45929a(AdEvent adEvent) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46206a(adEvent);
    }

    /* renamed from: a */
    public void m45930a(MiniAppEvent miniAppEvent) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46207a(miniAppEvent);
    }

    /* renamed from: a */
    public void m45931a(String str, String str2, Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46213a(str, str2, map);
    }

    /* renamed from: a */
    public void m45932a(String str, Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46214a(str, map);
    }

    /* renamed from: a */
    public void m45933a(List<MyTrackerPluginConfig> list) {
        if (!this.f37889a.compareAndSet(false, true)) {
            C12728v0.m46439a("MyTracker: tracker has already been initialized");
            return;
        }
        C12728v0.m46445c("MyTracker is initialized with id: " + this.f37890b.m46476g());
        C12636a0.m45912c(this.f37891c);
        this.f37892d.m46227d();
        C12731w.m46447a(this.f37890b, this.f37892d, this.f37897i, this.f37891c);
        C12707q.m46369a(this.f37892d, this.f37894f, this.f37891c);
        C12727v.m46434a(this.f37892d, this.f37894f, this.f37891c);
        this.f37893e.m45903a();
        this.f37896h.m46388a();
        if (list.isEmpty()) {
            return;
        }
        C12680j0 c12680j0M46065a = C12680j0.m46065a(this.f37892d, this.f37891c);
        this.f37898j = c12680j0M46065a;
        c12680j0M46065a.m46068a(list);
    }

    /* renamed from: a */
    public void m45934a(Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        this.f37892d.m46226c(map);
    }

    /* renamed from: a */
    public void m45935a(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        if (m45938b()) {
            return;
        }
        if (this.f37890b.m46483n()) {
            C12728v0.m46439a("MyTracker: autotrackingPurchase is enabled, you mustn't use trackPurchase(*) method");
        } else {
            this.f37896h.m46392a(jSONObject, jSONObject2, str, map);
        }
    }
}
