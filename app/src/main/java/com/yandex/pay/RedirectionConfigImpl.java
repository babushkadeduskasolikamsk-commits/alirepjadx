package com.yandex.pay;

import com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase;
import e80.InterfaceC14184a;
import f80.C14455b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import q70.InterfaceC20394b;

/* loaded from: classes4.dex */
public final class RedirectionConfigImpl implements InterfaceC14184a {

    /* renamed from: e */
    public static final C13432a f40120e = new C13432a(null);

    /* renamed from: a */
    public final InterfaceC20394b f40121a;

    /* renamed from: b */
    public final GetRedirectionConfigUseCase f40122b;

    /* renamed from: c */
    public final InterfaceC18369w0 f40123c;

    /* renamed from: d */
    public volatile C14455b f40124d;

    /* renamed from: com.yandex.pay.RedirectionConfigImpl$a */
    public static final class C13432a {
        public /* synthetic */ C13432a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C13432a() {
        }
    }

    public RedirectionConfigImpl(InterfaceC20394b coroutineScopes, GetRedirectionConfigUseCase getRedirectionConfigUseCase) {
        Intrinsics.checkNotNullParameter(coroutineScopes, "coroutineScopes");
        Intrinsics.checkNotNullParameter(getRedirectionConfigUseCase, "getRedirectionConfigUseCase");
        this.f40121a = coroutineScopes;
        this.f40122b = getRedirectionConfigUseCase;
        this.f40123c = AbstractC18311i1.m58842a(Boolean.FALSE);
        m47890f();
    }

    @Override // e80.InterfaceC14184a
    /* renamed from: a */
    public C14455b mo47888a() {
        return this.f40124d;
    }

    @Override // e80.InterfaceC14184a
    /* renamed from: b */
    public Object mo47889b(Continuation continuation) {
        Object objM58310e = TimeoutKt.m58310e(1500L, new RedirectionConfigImpl$waitForLoadingFinished$2(this, null), continuation);
        return objM58310e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58310e : Unit.INSTANCE;
    }

    /* renamed from: f */
    public final void m47890f() {
        AbstractC18431j.m59116d(this.f40121a.mo65289a(), null, null, new RedirectionConfigImpl$loadRedirectionConfig$1(this, null), 3, null);
    }
}
