package com.aliexpress.aer.reviews.product.viewmodel.controller;

import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.data.pojo.DetailizationState;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7384c;
import hc0.AbstractC15098b;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p193en.InterfaceC14274a;
import p193en.InterfaceC14275b;
import p222fn.AbstractC14516e;
import p222fn.AbstractC14518g;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.controller.e */
/* loaded from: classes4.dex */
public final class C7372e implements InterfaceC7371d {

    /* renamed from: a */
    public final InterfaceC18369w0 f23009a;

    /* renamed from: b */
    public final InterfaceC7384c f23010b;

    /* renamed from: c */
    public final Function1 f23011c;

    /* renamed from: com.aliexpress.aer.reviews.product.viewmodel.controller.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23012a;

        static {
            int[] iArr = new int[DetailizationState.values().length];
            try {
                iArr[DetailizationState.NEW_SCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23012a = iArr;
        }
    }

    public C7372e(InterfaceC18369w0 state, InterfaceC7384c analytics, Function1 effectSender) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(effectSender, "effectSender");
        this.f23009a = state;
        this.f23010b = analytics;
        this.f23011c = effectSender;
    }

    /* renamed from: d */
    public final void m28004d(InterfaceC14275b.a.C23712a c23712a) {
        Object value;
        this.f23010b.mo28069m(c23712a.m50397a());
        InterfaceC18369w0 interfaceC18369w0M28010j = m28010j();
        do {
            value = interfaceC18369w0M28010j.getValue();
        } while (!interfaceC18369w0M28010j.mo58754e(value, ProductState.copy$default((ProductState) value, null, null, null, null, c23712a.m50397a(), false, false, null, null, null, null, 2031, null)));
    }

    /* renamed from: e */
    public final void m28005e() {
        InterfaceC14274a.g dVar;
        ConfigResult configResultM28008h = m28008h();
        if (configResultM28008h != null) {
            if (a.f23012a[configResultM28008h.getDetailizationState().ordinal()] == 1) {
                dVar = new InterfaceC14274a.g.a(((ProductState) m28010j().getValue()).getSentReviewId(), AbstractC15098b.m52747S(configResultM28008h.getProduct().getId(), 0L), configResultM28008h.getProduct().getSource(), configResultM28008h.getProduct().getOrderId());
            } else {
                Boolean boolIsRateMoreProductsDisable = configResultM28008h.isRateMoreProductsDisable();
                dVar = new InterfaceC14274a.g.d(boolIsRateMoreProductsDisable != null ? boolIsRateMoreProductsDisable.booleanValue() : false, configResultM28008h.getProduct().getOrderId());
            }
            this.f23011c.invoke(dVar);
        }
    }

    /* renamed from: f */
    public final void m28006f() {
        InterfaceC14274a cVar;
        String text;
        Translations translationsM28011k = m28011k();
        if (translationsM28011k != null) {
            if (m28009i().isEmpty() && ((text = m28007g().getText()) == null || text.length() == 0)) {
                cVar = InterfaceC14274a.a.f42130a;
            } else {
                this.f23010b.mo28067k();
                cVar = new InterfaceC14274a.c(translationsM28011k.getCloseReviewSheetTitle(), translationsM28011k.getCloseReviewSheetSubtitle(), translationsM28011k.getCloseReviewSheetButtonTitleClose(), translationsM28011k.getCloseReviewSheetButtonTitleContinue());
            }
            this.f23011c.invoke(cVar);
        }
    }

    /* renamed from: g */
    public final ProductState.Comment m28007g() {
        return ((ProductState) m28010j().getValue()).getComment();
    }

    /* renamed from: h */
    public final ConfigResult m28008h() {
        return ((ProductState) m28010j().getValue()).getConfig();
    }

    /* renamed from: i */
    public final LinkedHashMap m28009i() {
        return ((ProductState) m28010j().getValue()).getPhotos();
    }

    /* renamed from: j */
    public InterfaceC18369w0 m28010j() {
        return this.f23009a;
    }

    /* renamed from: k */
    public final Translations m28011k() {
        ConfigResult configResultM28008h = m28008h();
        if (configResultM28008h != null) {
            return configResultM28008h.getStaticText();
        }
        return null;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Object mo27983c(InterfaceC7356a.d dVar, Continuation continuation) {
        if (dVar instanceof InterfaceC7356a.d.b) {
            m28016p(((InterfaceC7356a.d.b) dVar).m27904a());
        } else {
            if (!Intrinsics.areEqual(dVar, InterfaceC7356a.d.a.f22952a)) {
                throw new NoWhenBranchMatchedException();
            }
            m28005e();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: m */
    public final void m28013m(String str) {
        Object value;
        ProductState productState;
        Object value2;
        ProductState productState2;
        Object value3;
        ProductState productState3;
        int length = str != null ? str.length() : 0;
        ConfigResult configResultM28008h = m28008h();
        Integer numValueOf = configResultM28008h != null ? Integer.valueOf(configResultM28008h.getTextLimit()) : null;
        if (numValueOf == null) {
            InterfaceC18369w0 interfaceC18369w0M28010j = m28010j();
            do {
                value = interfaceC18369w0M28010j.getValue();
                productState = (ProductState) value;
            } while (!interfaceC18369w0M28010j.mo58754e(value, ProductState.copy$default(productState, null, null, null, ProductState.Comment.copy$default(productState.getComment(), false, str, 1, null), false, false, false, null, null, null, null, 2039, null)));
            return;
        }
        if (length <= numValueOf.intValue()) {
            InterfaceC18369w0 interfaceC18369w0M28010j2 = m28010j();
            do {
                value3 = interfaceC18369w0M28010j2.getValue();
                productState3 = (ProductState) value3;
            } while (!interfaceC18369w0M28010j2.mo58754e(value3, ProductState.copy$default(productState3, null, null, null, productState3.getComment().copy(false, str), false, false, false, null, null, null, null, 2039, null)));
            return;
        }
        InterfaceC18369w0 interfaceC18369w0M28010j3 = m28010j();
        do {
            value2 = interfaceC18369w0M28010j3.getValue();
            productState2 = (ProductState) value2;
        } while (!interfaceC18369w0M28010j3.mo58754e(value2, ProductState.copy$default(productState2, null, null, null, productState2.getComment().copy(true, str), false, false, false, null, null, null, null, 2039, null)));
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Object mo27982b(InterfaceC14275b.a aVar, Continuation continuation) {
        if (Intrinsics.areEqual(aVar, InterfaceC14275b.a.b.f42161a)) {
            m28006f();
        } else if (Intrinsics.areEqual(aVar, InterfaceC14275b.a.d.f42163a)) {
            this.f23010b.mo28061h();
        } else if (Intrinsics.areEqual(aVar, InterfaceC14275b.a.e.f42164a)) {
            m28005e();
        } else if (aVar instanceof InterfaceC14275b.a.f) {
            m28015o((InterfaceC14275b.a.f) aVar);
        } else if (aVar instanceof InterfaceC14275b.a.C23712a) {
            m28004d((InterfaceC14275b.a.C23712a) aVar);
        } else {
            if (!(aVar instanceof InterfaceC14275b.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            m28013m(((InterfaceC14275b.a.c) aVar).m50398a());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public final void m28015o(InterfaceC14275b.a.f fVar) {
        Object value;
        Translations staticText;
        this.f23010b.mo28065j(fVar.m50399a());
        int iM51086a = AbstractC14518g.m51086a(fVar.m50399a());
        ConfigResult configResultM28008h = m28008h();
        String strM51076a = (configResultM28008h == null || (staticText = configResultM28008h.getStaticText()) == null) ? null : AbstractC14516e.m51076a(staticText, iM51086a);
        InterfaceC18369w0 interfaceC18369w0M28010j = m28010j();
        do {
            value = interfaceC18369w0M28010j.getValue();
        } while (!interfaceC18369w0M28010j.mo58754e(value, ProductState.copy$default((ProductState) value, new ProductState.Rating(fVar.m50399a(), strM51076a), null, null, null, false, false, false, null, null, null, null, 2046, null)));
    }

    /* renamed from: p */
    public final void m28016p(float f11) {
        if (f11 > 3) {
            this.f23011c.invoke(InterfaceC14274a.g.c.f42153a);
        } else {
            m28005e();
        }
    }
}
