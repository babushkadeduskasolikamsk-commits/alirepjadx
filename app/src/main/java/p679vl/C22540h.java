package p679vl;

import android.content.Context;
import bm.C3431e;
import bm.InterfaceC3430d;
import com.aliexpress.aer.notifications.onboarding.data.repository.AgreementInfoRepository;
import com.aliexpress.framework.base.AEBasicActivity;
import fm.InterfaceC14511a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p713wl.InterfaceC22780a;
import p713wl.InterfaceC22781b;

/* renamed from: vl.h */
/* loaded from: classes4.dex */
public final class C22540h implements InterfaceC22533a {

    /* renamed from: a */
    public final Context f67010a;

    /* renamed from: b */
    public final Lazy f67011b;

    /* renamed from: c */
    public final Lazy f67012c;

    /* renamed from: d */
    public final Lazy f67013d;

    /* renamed from: e */
    public final Lazy f67014e;

    public C22540h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f67010a = context;
        this.f67011b = LazyKt.lazy(new Function0() { // from class: vl.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22540h.m71873f(this.f67007a);
            }
        });
        this.f67012c = LazyKt.lazy(new Function0() { // from class: vl.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22540h.m71874k(this.f67008a);
            }
        });
        this.f67013d = LazyKt.lazy(new Function0() { // from class: vl.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22540h.m71875l();
            }
        });
        this.f67014e = LazyKt.lazy(new Function0() { // from class: vl.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22540h.m71872e(this.f67009a);
            }
        });
    }

    /* renamed from: e */
    public static final C3431e m71872e(C22540h c22540h) {
        Context context = c22540h.f67010a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.aliexpress.framework.base.AEBasicActivity");
        String strMo17148S0 = ((AEBasicActivity) context).mo17148S0();
        Intrinsics.checkNotNullExpressionValue(strMo17148S0, "getPageId(...)");
        return new C3431e(strMo17148S0);
    }

    /* renamed from: f */
    public static final AgreementInfoRepository m71873f(C22540h c22540h) {
        return (AgreementInfoRepository) AgreementInfoRepository.f22453c.m49732a(c22540h.f67010a);
    }

    /* renamed from: k */
    public static final InterfaceC22780a m71874k(C22540h c22540h) {
        return c22540h.m71877h();
    }

    /* renamed from: l */
    public static final InterfaceC14511a m71875l() {
        return InterfaceC14511a.f42893a.m51065a();
    }

    /* renamed from: g */
    public final InterfaceC3430d m71876g() {
        return (InterfaceC3430d) this.f67014e.getValue();
    }

    /* renamed from: h */
    public final InterfaceC22780a m71877h() {
        return (InterfaceC22780a) this.f67011b.getValue();
    }

    /* renamed from: i */
    public final InterfaceC22781b m71878i() {
        return (InterfaceC22781b) this.f67012c.getValue();
    }

    /* renamed from: j */
    public final InterfaceC14511a m71879j() {
        return (InterfaceC14511a) this.f67013d.getValue();
    }
}
