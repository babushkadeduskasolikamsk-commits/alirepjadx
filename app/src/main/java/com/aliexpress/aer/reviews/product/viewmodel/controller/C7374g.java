package com.aliexpress.aer.reviews.product.viewmodel.controller;

import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.data.pojo.Product;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7358c;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import hc0.AbstractC15098b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p193en.InterfaceC14275b;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.controller.g */
/* loaded from: classes4.dex */
public final class C7374g implements InterfaceC7373f {

    /* renamed from: a */
    public final InterfaceC18369w0 f23013a;

    /* renamed from: b */
    public final InterfaceC7358c f23014b;

    /* renamed from: c */
    public final Function1 f23015c;

    public C7374g(InterfaceC18369w0 state, InterfaceC7358c detailizationUseCase, Function1 bizEventSender) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(detailizationUseCase, "detailizationUseCase");
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        this.f23013a = state;
        this.f23014b = detailizationUseCase;
        this.f23015c = bizEventSender;
    }

    /* renamed from: d */
    private final ConfigResult m28017d() {
        return ((ProductState) m28019f().getValue()).getConfig();
    }

    /* renamed from: e */
    public final Map m28018e() {
        return ((ProductState) m28019f().getValue()).getDetailization().getRatings();
    }

    /* renamed from: f */
    public InterfaceC18369w0 m28019f() {
        return this.f23013a;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object mo27983c(InterfaceC7356a.e eVar, Continuation continuation) {
        Product product;
        String id2;
        Object objMo27864a;
        if (Intrinsics.areEqual(eVar, InterfaceC7356a.e.a.f22954a)) {
            this.f23015c.invoke(InterfaceC7356a.f.f22956a);
        } else {
            if (!(eVar instanceof InterfaceC7356a.e.b)) {
                throw new NoWhenBranchMatchedException();
            }
            ConfigResult configResultM28017d = m28017d();
            if (configResultM28017d != null && (product = configResultM28017d.getProduct()) != null && (id2 = product.getId()) != null && (objMo27864a = this.f23014b.mo27864a(((InterfaceC7356a.e.b) eVar).m27905a(), m28022i(), m28018e(), AbstractC15098b.m52747S(id2, 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objMo27864a;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Object mo27982b(InterfaceC14275b.b bVar, Continuation continuation) {
        if (bVar instanceof InterfaceC14275b.b.a) {
            InterfaceC14275b.b.a aVar = (InterfaceC14275b.b.a) bVar;
            m28024k(aVar.m50400a(), aVar.m50401b());
        } else if (Intrinsics.areEqual(bVar, InterfaceC14275b.b.C23713b.f42168a)) {
            m28023j();
        } else {
            if (!Intrinsics.areEqual(bVar, InterfaceC14275b.b.c.f42169a)) {
                throw new NoWhenBranchMatchedException();
            }
            m28025l();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: i */
    public final Boolean m28022i() {
        return ((ProductState) m28019f().getValue()).getDetailization().isUserRecommendation();
    }

    /* renamed from: j */
    public final void m28023j() {
        Object value;
        ProductState productState;
        ProductState.Detailization detailization;
        Boolean bool;
        InterfaceC18369w0 interfaceC18369w0M28019f = m28019f();
        do {
            value = interfaceC18369w0M28019f.getValue();
            productState = (ProductState) value;
            detailization = productState.getDetailization();
            Boolean boolM28022i = m28022i();
            bool = Boolean.FALSE;
            if (Intrinsics.areEqual(boolM28022i, bool)) {
                bool = null;
            }
        } while (!interfaceC18369w0M28019f.mo58754e(value, ProductState.copy$default(productState, null, null, null, null, false, false, false, null, null, ProductState.Detailization.copy$default(detailization, bool, null, 2, null), null, 1535, null)));
    }

    /* renamed from: k */
    public final void m28024k(long j11, int i11) {
        Object value;
        ProductState productState;
        ProductState.Detailization detailization;
        LinkedHashMap linkedHashMap;
        InterfaceC18369w0 interfaceC18369w0M28019f = m28019f();
        do {
            value = interfaceC18369w0M28019f.getValue();
            productState = (ProductState) value;
            detailization = productState.getDetailization();
            if (productState.getDetailization().getRatings() == null) {
                linkedHashMap = MapsKt.linkedMapOf(TuplesKt.m57998to(Long.valueOf(j11), Integer.valueOf(i11)));
            } else {
                linkedHashMap = new LinkedHashMap(productState.getDetailization().getRatings());
                linkedHashMap.put(Long.valueOf(j11), Integer.valueOf(i11));
                Unit unit = Unit.INSTANCE;
            }
        } while (!interfaceC18369w0M28019f.mo58754e(value, ProductState.copy$default(productState, null, null, null, null, false, false, false, null, null, ProductState.Detailization.copy$default(detailization, null, linkedHashMap, 1, null), null, 1535, null)));
    }

    /* renamed from: l */
    public final void m28025l() {
        Object value;
        ProductState productState;
        ProductState.Detailization detailization;
        Boolean bool;
        InterfaceC18369w0 interfaceC18369w0M28019f = m28019f();
        do {
            value = interfaceC18369w0M28019f.getValue();
            productState = (ProductState) value;
            detailization = productState.getDetailization();
            Boolean boolM28022i = m28022i();
            bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolM28022i, bool)) {
                bool = null;
            }
        } while (!interfaceC18369w0M28019f.mo58754e(value, ProductState.copy$default(productState, null, null, null, null, false, false, false, null, null, ProductState.Detailization.copy$default(detailization, bool, null, 2, null), null, 1535, null)));
    }
}
