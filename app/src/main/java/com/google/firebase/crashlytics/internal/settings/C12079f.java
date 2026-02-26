package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.C11992e0;
import com.google.firebase.crashlytics.internal.common.C12000i0;
import com.google.firebase.crashlytics.internal.common.C12020s0;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.InterfaceC11990d0;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.settings.C12079f;
import i10.AbstractC15274l;
import i10.C15270j;
import i10.InterfaceC15268i;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import t30.C21734g;
import x30.C22901b;
import y30.C23132g;

/* renamed from: com.google.firebase.crashlytics.internal.settings.f */
/* loaded from: classes.dex */
public class C12079f implements InterfaceC12082i {

    /* renamed from: a */
    public final Context f36401a;

    /* renamed from: b */
    public final C12083j f36402b;

    /* renamed from: c */
    public final C12080g f36403c;

    /* renamed from: d */
    public final InterfaceC11990d0 f36404d;

    /* renamed from: e */
    public final C12074a f36405e;

    /* renamed from: f */
    public final InterfaceC12084k f36406f;

    /* renamed from: g */
    public final C11992e0 f36407g;

    /* renamed from: h */
    public final AtomicReference f36408h;

    /* renamed from: i */
    public final AtomicReference f36409i;

    /* renamed from: com.google.firebase.crashlytics.internal.settings.f$a */
    public class a implements InterfaceC15268i {

        /* renamed from: a */
        public final /* synthetic */ CrashlyticsWorkers f36410a;

        public a(CrashlyticsWorkers crashlyticsWorkers) {
            this.f36410a = crashlyticsWorkers;
        }

        @Override // i10.InterfaceC15268i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Task then(Void r52) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.f36410a.f36369d.m43394d().submit(new Callable() { // from class: com.google.firebase.crashlytics.internal.settings.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C12079f.a aVar = this.f36400a;
                    return C12079f.this.f36406f.mo43411a(C12079f.this.f36402b, true);
                }
            }).get();
            if (jSONObject != null) {
                C12077d c12077dM43441b = C12079f.this.f36403c.m43441b(jSONObject);
                C12079f.this.f36405e.m43408c(c12077dM43441b.f36389c, jSONObject);
                C12079f.this.m43436q(jSONObject, "Loaded settings: ");
                C12079f c12079f = C12079f.this;
                c12079f.m43437r(c12079f.f36402b.f36418f);
                C12079f.this.f36408h.set(c12077dM43441b);
                ((C15270j) C12079f.this.f36409i.get()).m53171e(c12077dM43441b);
            }
            return AbstractC15274l.m53186e(null);
        }
    }

    public C12079f(Context context, C12083j c12083j, InterfaceC11990d0 interfaceC11990d0, C12080g c12080g, C12074a c12074a, InterfaceC12084k interfaceC12084k, C11992e0 c11992e0) {
        AtomicReference atomicReference = new AtomicReference();
        this.f36408h = atomicReference;
        this.f36409i = new AtomicReference(new C15270j());
        this.f36401a = context;
        this.f36402b = c12083j;
        this.f36404d = interfaceC11990d0;
        this.f36403c = c12080g;
        this.f36405e = c12074a;
        this.f36406f = interfaceC12084k;
        this.f36407g = c11992e0;
        atomicReference.set(C12075b.m43409b(interfaceC11990d0));
    }

    /* renamed from: l */
    public static C12079f m43428l(Context context, String str, C12000i0 c12000i0, C22901b c22901b, String str2, String str3, C23132g c23132g, C11992e0 c11992e0) {
        String strM43228g = c12000i0.m43228g();
        C12020s0 c12020s0 = new C12020s0();
        return new C12079f(context, new C12083j(str, c12000i0.m43229h(), c12000i0.m43230i(), c12000i0.m43231j(), c12000i0, CommonUtils.m43123h(CommonUtils.m43128m(context), str, str3, str2), str3, str2, DeliveryMechanism.determineFrom(strM43228g).getId()), c12020s0, new C12080g(c12020s0), new C12074a(c23132g), new C12076c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), c22901b), c11992e0);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.InterfaceC12082i
    /* renamed from: a */
    public Task mo43429a() {
        return ((C15270j) this.f36409i.get()).m53167a();
    }

    @Override // com.google.firebase.crashlytics.internal.settings.InterfaceC12082i
    /* renamed from: b */
    public C12077d mo43430b() {
        return (C12077d) this.f36408h.get();
    }

    /* renamed from: k */
    public boolean m43431k() {
        return !m43433n().equals(this.f36402b.f36418f);
    }

    /* renamed from: m */
    public final C12077d m43432m(SettingsCacheBehavior settingsCacheBehavior) throws Throwable {
        C12077d c12077d = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectM43407b = this.f36405e.m43407b();
                if (jSONObjectM43407b != null) {
                    C12077d c12077dM43441b = this.f36403c.m43441b(jSONObjectM43407b);
                    if (c12077dM43441b == null) {
                        C21734g.m69545f().m69550e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    m43436q(jSONObjectM43407b, "Loaded cached settings: ");
                    long jMo43182a = this.f36404d.mo43182a();
                    if (!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) && c12077dM43441b.m43419a(jMo43182a)) {
                        C21734g.m69545f().m69553i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        C21734g.m69545f().m69553i("Returning cached settings.");
                        return c12077dM43441b;
                    } catch (Exception e11) {
                        e = e11;
                        c12077d = c12077dM43441b;
                        C21734g.m69545f().m69550e("Failed to get cached settings", e);
                        return c12077d;
                    }
                }
                C21734g.m69545f().m69547b("No cached settings data found.");
            }
            return null;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: n */
    public final String m43433n() {
        return CommonUtils.m43132q(this.f36401a).getString("existing_instance_identifier", "");
    }

    /* renamed from: o */
    public Task m43434o(CrashlyticsWorkers crashlyticsWorkers) {
        return m43435p(SettingsCacheBehavior.USE_CACHE, crashlyticsWorkers);
    }

    /* renamed from: p */
    public Task m43435p(SettingsCacheBehavior settingsCacheBehavior, CrashlyticsWorkers crashlyticsWorkers) throws Throwable {
        C12077d c12077dM43432m;
        if (!m43431k() && (c12077dM43432m = m43432m(settingsCacheBehavior)) != null) {
            this.f36408h.set(c12077dM43432m);
            ((C15270j) this.f36409i.get()).m53171e(c12077dM43432m);
            return AbstractC15274l.m53186e(null);
        }
        C12077d c12077dM43432m2 = m43432m(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (c12077dM43432m2 != null) {
            this.f36408h.set(c12077dM43432m2);
            ((C15270j) this.f36409i.get()).m53171e(c12077dM43432m2);
        }
        return this.f36407g.m43198k().mo37735s(crashlyticsWorkers.f36366a, new a(crashlyticsWorkers));
    }

    /* renamed from: q */
    public final void m43436q(JSONObject jSONObject, String str) {
        C21734g.m69545f().m69547b(str + jSONObject.toString());
    }

    /* renamed from: r */
    public final boolean m43437r(String str) {
        SharedPreferences.Editor editorEdit = CommonUtils.m43132q(this.f36401a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }
}
