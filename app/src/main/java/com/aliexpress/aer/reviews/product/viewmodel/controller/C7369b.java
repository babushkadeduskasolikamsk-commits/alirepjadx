package com.aliexpress.aer.reviews.product.viewmodel.controller;

import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7357b;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7383b;
import com.p125uc.webview.export.extension.UCCore;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p222fn.AbstractC14516e;
import p222fn.AbstractC14518g;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.controller.b */
/* loaded from: classes4.dex */
public final class C7369b implements InterfaceC7368a {

    /* renamed from: a */
    public final InterfaceC18369w0 f23002a;

    /* renamed from: b */
    public final Float f23003b;

    /* renamed from: c */
    public final boolean f23004c;

    /* renamed from: d */
    public final InterfaceC7357b f23005d;

    /* renamed from: e */
    public final InterfaceC7383b f23006e;

    /* renamed from: f */
    public final long f23007f;

    /* renamed from: g */
    public final Function1 f23008g;

    public C7369b(InterfaceC18369w0 state, Float f11, boolean z11, InterfaceC7357b configUseCase, InterfaceC7383b configStateHandler, long j11, Function1 bizEventSender) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(configUseCase, "configUseCase");
        Intrinsics.checkNotNullParameter(configStateHandler, "configStateHandler");
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        this.f23002a = state;
        this.f23003b = f11;
        this.f23004c = z11;
        this.f23005d = configUseCase;
        this.f23006e = configStateHandler;
        this.f23007f = j11;
        this.f23008g = bizEventSender;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7368a
    /* renamed from: a */
    public Object mo27993a(Continuation continuation) {
        if (((ProductState) m27999i().getValue()).getConfig() != null) {
            return Unit.INSTANCE;
        }
        Object objMo27861a = this.f23005d.mo27861a(this.f23007f, continuation);
        return objMo27861a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo27861a : Unit.INSTANCE;
    }

    /* renamed from: d */
    public final void m27994d() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0M27999i = m27999i();
        do {
            value = interfaceC18369w0M27999i.getValue();
        } while (!interfaceC18369w0M27999i.mo58754e(value, new ProductState(null, null, null, null, false, false, false, null, null, null, null, UCCore.SPEEDUP_DEXOPT_POLICY_ALL, null)));
    }

    /* renamed from: e */
    public final ProductState.Rating m27995e() {
        return ((ProductState) m27999i().getValue()).getRating();
    }

    /* renamed from: f */
    public final String m27996f(ConfigResult configResult) {
        ProductState.Rating ratingM27995e = m27995e();
        Integer numValueOf = ratingM27995e != null ? Integer.valueOf(AbstractC14518g.m51086a(ratingM27995e.getValue())) : null;
        if (numValueOf != null) {
            return AbstractC14516e.m51076a(configResult.getStaticText(), numValueOf.intValue());
        }
        return null;
    }

    /* renamed from: g */
    public final float m27997g(ConfigResult configResult) {
        if (this.f23003b == null && this.f23004c && configResult.getMainReviewGrade() != null) {
            return configResult.getMainReviewGrade().intValue();
        }
        Float f11 = this.f23003b;
        if (f11 == null) {
            return 1.0f;
        }
        return f11.floatValue();
    }

    /* renamed from: h */
    public final String m27998h(ConfigResult configResult) {
        Object detailizationState = configResult.getDetailizationState();
        if (detailizationState == null) {
            detailizationState = "DEFAULT";
        }
        return Intrinsics.areEqual(detailizationState, "NEW_SCREEN") ? configResult.getStaticText().getButtonTitleContinue() : configResult.getStaticText().getButtonTitlePublish();
    }

    /* renamed from: i */
    public InterfaceC18369w0 m27999i() {
        return this.f23002a;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object mo27983c(InterfaceC7356a.a aVar, Continuation continuation) {
        if (Intrinsics.areEqual(aVar, InterfaceC7356a.a.b.f22945a)) {
            m27994d();
        } else if (aVar instanceof InterfaceC7356a.a.C23665a) {
            m28003m((InterfaceC7356a.a.C23665a) aVar);
        } else if (aVar instanceof InterfaceC7356a.a.d) {
            m28002l(((InterfaceC7356a.a.d) aVar).m27899a());
        } else {
            if (!(aVar instanceof InterfaceC7356a.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m28001k(((InterfaceC7356a.a.c) aVar).m27898a());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public final void m28001k(ConfigResult configResult) {
        this.f23008g.invoke(new InterfaceC7356a.c(configResult));
    }

    /* renamed from: l */
    public final void m28002l(ConfigResult configResult) {
        this.f23008g.invoke(new InterfaceC7356a.b(configResult, new ProductState.Rating(m27997g(configResult), m27996f(configResult)), ((ProductState) m27999i().getValue()).getSendButton().copy(m27998h(configResult))));
        this.f23006e.mo28075e(configResult);
    }

    /* renamed from: m */
    public final void m28003m(InterfaceC7356a.a.C23665a c23665a) {
        Object value;
        ProductState productState;
        InterfaceC18369w0 interfaceC18369w0M27999i = m27999i();
        do {
            value = interfaceC18369w0M27999i.getValue();
            productState = (ProductState) value;
        } while (!interfaceC18369w0M27999i.mo58754e(value, ProductState.copy$default(productState, null, productState.getPage().copy(false, new ProductState.Page.C7380a(c23665a.m27897a())), null, null, false, false, false, null, null, null, null, 2041, null)));
    }
}
