package com.yandex.pay.internal.strategy.chrome.presentation;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import androidx.view.C2155j0;
import com.yandex.pay.core.network.metrica.Metrica;
import com.yandex.pay.core.p133di.viewmodel.InterfaceC13481a;
import com.yandex.pay.domain.usecases.CreateRedirectIdUseCase;
import com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase;
import com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13763a;
import com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13764b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import s80.AbstractC21478a;

/* loaded from: classes4.dex */
public final class ChromeTabActivityViewModel extends AbstractC2165o0 {

    /* renamed from: q */
    public static final C13753a f41015q = new C13753a(null);

    /* renamed from: d */
    public final C2155j0 f41016d;

    /* renamed from: e */
    public final CreateRedirectIdUseCase f41017e;

    /* renamed from: f */
    public final PollPaymentUrlMetaInfoUseCase f41018f;

    /* renamed from: g */
    public final Metrica f41019g;

    /* renamed from: h */
    public InterfaceC18512v1 f41020h;

    /* renamed from: i */
    public InterfaceC18512v1 f41021i;

    /* renamed from: j */
    public InterfaceC18512v1 f41022j;

    /* renamed from: k */
    public String f41023k;

    /* renamed from: l */
    public final InterfaceC18369w0 f41024l;

    /* renamed from: m */
    public final InterfaceC18367v0 f41025m;

    /* renamed from: n */
    public boolean f41026n;

    /* renamed from: o */
    public final InterfaceC18308h1 f41027o;

    /* renamed from: p */
    public final InterfaceC18287a1 f41028p;

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$a */
    public static final class C13753a {
        public /* synthetic */ C13753a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C13753a() {
        }
    }

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$b */
    public interface InterfaceC13754b extends InterfaceC13481a {
    }

    public ChromeTabActivityViewModel(C2155j0 savedStateHandle, CreateRedirectIdUseCase createRedirectIdUseCase, PollPaymentUrlMetaInfoUseCase pollPaymentUrlMetaInfoUseCase, Metrica metrica) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(createRedirectIdUseCase, "createRedirectIdUseCase");
        Intrinsics.checkNotNullParameter(pollPaymentUrlMetaInfoUseCase, "pollPaymentUrlMetaInfoUseCase");
        this.f41016d = savedStateHandle;
        this.f41017e = createRedirectIdUseCase;
        this.f41018f = pollPaymentUrlMetaInfoUseCase;
        this.f41019g = metrica;
        this.f41023k = "";
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(InterfaceC13764b.d.f41047a);
        this.f41024l = interfaceC18369w0M58842a;
        InterfaceC18367v0 interfaceC18367v0M58764b = AbstractC18290b1.m58764b(1, 0, null, 6, null);
        this.f41025m = interfaceC18367v0M58764b;
        this.f41026n = true;
        this.f41027o = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f41028p = AbstractC18300f.m58809d(interfaceC18367v0M58764b);
    }

    /* renamed from: M */
    public final void m48918M() {
        InterfaceC18512v1 interfaceC18512v1 = this.f41020h;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f41020h = null;
        InterfaceC18512v1 interfaceC18512v12 = this.f41021i;
        if (interfaceC18512v12 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v12, null, 1, null);
        }
        this.f41021i = null;
        InterfaceC18512v1 interfaceC18512v13 = this.f41022j;
        if (interfaceC18512v13 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v13, null, 1, null);
        }
        this.f41022j = null;
    }

    /* renamed from: a0 */
    public final void m48919a0() {
        InterfaceC18512v1 interfaceC18512v1 = this.f41022j;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f41022j = AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChromeTabActivityViewModel$createRedirectId$1(this, null), 3, null);
    }

    /* renamed from: b0 */
    public final InterfaceC18287a1 m48920b0() {
        return this.f41028p;
    }

    /* renamed from: c0 */
    public final InterfaceC18308h1 m48921c0() {
        return this.f41027o;
    }

    /* renamed from: d0 */
    public final void m48922d0() {
        InterfaceC18512v1 interfaceC18512v1 = this.f41022j;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f41025m.mo58744b(InterfaceC13763a.a.f41043a);
    }

    /* renamed from: e0 */
    public final void m48923e0() {
        Metrica metrica = this.f41019g;
        if (metrica != null) {
            metrica.mo48052d(AbstractC21478a.b.f63677d);
        }
        this.f41024l.mo58744b(InterfaceC13764b.c.f41046a);
    }

    /* renamed from: f0 */
    public final void m48924f0(String shortUrl) {
        Intrinsics.checkNotNullParameter(shortUrl, "shortUrl");
        this.f41023k = shortUrl;
    }

    /* renamed from: g0 */
    public final void m48925g0() {
        if (!this.f41026n) {
            m48929k0(false);
        }
        this.f41026n = false;
        InterfaceC18512v1 interfaceC18512v1 = this.f41020h;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f41020h = AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChromeTabActivityViewModel$onActivityStarted$1(this, null), 3, null);
    }

    /* renamed from: h0 */
    public final void m48926h0() {
        Metrica metrica = this.f41019g;
        if (metrica != null) {
            metrica.mo48052d(AbstractC21478a.c.f63678d);
        }
        this.f41024l.mo58744b(InterfaceC13764b.c.f41046a);
    }

    /* renamed from: i0 */
    public final void m48927i0() {
        m48929k0(true);
    }

    /* renamed from: j0 */
    public final void m48928j0() {
        InterfaceC18512v1 interfaceC18512v1 = this.f41021i;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f41021i = AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new ChromeTabActivityViewModel$pollPaymentStatus$1(this, null), 3, null);
    }

    /* renamed from: k0 */
    public final void m48929k0(boolean z11) {
        Metrica metrica = this.f41019g;
        if (metrica != null) {
            metrica.mo48052d(new AbstractC21478a.d(z11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48930l0(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$startPollingPaymentStatus$1
            if (r0 == 0) goto L13
            r0 = r5
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$startPollingPaymentStatus$1 r0 = (com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$startPollingPaymentStatus$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$startPollingPaymentStatus$1 r0 = new com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel$startPollingPaymentStatus$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r0 = (com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L48
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.w0 r5 = r4.f41024l
            com.yandex.pay.internal.strategy.chrome.presentation.b$b r2 = com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13764b.b.f41045a
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            r0 = r4
        L48:
            r0.m48928j0()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel.m48930l0(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
