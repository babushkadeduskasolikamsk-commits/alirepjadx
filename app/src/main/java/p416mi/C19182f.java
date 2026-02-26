package p416mi;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.C4606g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import p364kf.C17759a;
import p791yr.C23256a;
import sh.C21545a;
import th.C21861a;

/* renamed from: mi.f */
/* loaded from: classes.dex */
public final class C19182f {

    /* renamed from: a */
    public static final C19182f f55912a = new C19182f();

    /* renamed from: b */
    public static Lazy f55913b = LazyKt.lazy(new Function0() { // from class: mi.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C19182f.m61486g();
        }
    });

    /* renamed from: c */
    public static Lazy f55914c = LazyKt.lazy(new Function0() { // from class: mi.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C19182f.m61485c();
        }
    });

    /* renamed from: c */
    public static final AERNetworkClient m61485c() {
        String str = "https://" + f55912a.m61488e() + "/";
        C21861a c21861a = C21861a.f64931a;
        return new C4606g(str, new C19179c(), c21861a.m69866a(), c21861a.m69868c(), c21861a.m69872g(), null, null, null, 224, null).m19300c(C4603d.f16735t.m19283f()).m19301d();
    }

    /* renamed from: g */
    public static final AERNetworkClient m61486g() {
        return (C17759a.m57818N() ? new C4606g(C21545a.m69153a("mixer"), new C19179c(), C21545a.m69153a("mixerDev"), C21545a.m69153a("mixerStg"), C21861a.f64931a.m69872g(), null, null, null, 224, null) : new C4606g(C21545a.m69153a("newMobileState"), new C19179c(), C21545a.m69153a("newMobileStateDev"), C21545a.m69153a("newMobileStateStg"), C21861a.f64931a.m69872g(), null, null, null, 224, null)).m19300c(C4603d.f16735t.m19284g()).m19301d();
    }

    /* renamed from: d */
    public final AERNetworkClient m61487d() {
        return (AERNetworkClient) f55914c.getValue();
    }

    /* renamed from: e */
    public final String m61488e() {
        return C23256a.f69256a.m73620a() ? C21545a.m69153a("ruMobileStateDev") : C21545a.m69153a("ruMobileState");
    }

    /* renamed from: f */
    public final AERNetworkClient m61489f() {
        return (AERNetworkClient) f55913b.getValue();
    }
}
