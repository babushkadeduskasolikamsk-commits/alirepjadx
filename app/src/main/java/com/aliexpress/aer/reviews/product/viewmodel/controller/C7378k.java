package com.aliexpress.aer.reviews.product.viewmodel.controller;

import com.aliexpress.aer.reviews.product.data.C7274f;
import com.aliexpress.aer.reviews.product.data.pojo.ConfigResult;
import com.aliexpress.aer.reviews.product.data.pojo.Translations;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import com.aliexpress.aer.reviews.product.usecase.InterfaceC7361f;
import com.aliexpress.aer.reviews.product.viewmodel.data.ProductState;
import com.aliexpress.aer.reviews.product.viewmodel.model.Photo;
import com.aliexpress.aer.reviews.product.viewmodel.model.Status;
import com.aliexpress.aer.reviews.product.viewmodel.repository.InterfaceC7387f;
import com.p125uc.webview.export.cyclone.ErrorCode;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p193en.InterfaceC14274a;
import p193en.InterfaceC14275b;

/* renamed from: com.aliexpress.aer.reviews.product.viewmodel.controller.k */
/* loaded from: classes4.dex */
public final class C7378k implements InterfaceC7377j {

    /* renamed from: a */
    public final InterfaceC18369w0 f23017a;

    /* renamed from: b */
    public final InterfaceC7387f f23018b;

    /* renamed from: c */
    public final InterfaceC7361f f23019c;

    /* renamed from: d */
    public final Function1 f23020d;

    /* renamed from: e */
    public final Function1 f23021e;

    public C7378k(InterfaceC18369w0 state, InterfaceC7387f analytics, InterfaceC7361f publishUseCase, Function1 effectSender, Function1 bizEventSender) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(publishUseCase, "publishUseCase");
        Intrinsics.checkNotNullParameter(effectSender, "effectSender");
        Intrinsics.checkNotNullParameter(bizEventSender, "bizEventSender");
        this.f23017a = state;
        this.f23018b = analytics;
        this.f23019c = publishUseCase;
        this.f23020d = effectSender;
        this.f23021e = bizEventSender;
    }

    /* renamed from: f */
    private final ConfigResult m28026f() {
        return ((ProductState) m28032i().getValue()).getConfig();
    }

    /* renamed from: h */
    private final LinkedHashMap m28027h() {
        return ((ProductState) m28032i().getValue()).getPhotos();
    }

    /* renamed from: j */
    private final Translations m28028j() {
        ConfigResult configResultM28026f = m28026f();
        if (configResultM28026f != null) {
            return configResultM28026f.getStaticText();
        }
        return null;
    }

    /* renamed from: d */
    public final void m28029d() {
        Object value;
        InterfaceC18369w0 interfaceC18369w0M28032i = m28032i();
        do {
            value = interfaceC18369w0M28032i.getValue();
        } while (!interfaceC18369w0M28032i.mo58754e(value, ProductState.copy$default((ProductState) value, null, null, null, null, false, false, false, null, null, null, null, ErrorCode.UCSERVICE_IMPL_UNSEVENZIP_IMPL_NOT_FOUND, null)));
    }

    /* renamed from: e */
    public final List m28030e() {
        Collection collectionValues = m28027h().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            Status status = ((Photo) it.next()).getStatus();
            Status.Completed completed = status instanceof Status.Completed ? (Status.Completed) status : null;
            String filename = completed != null ? completed.getFilename() : null;
            if (filename != null) {
                arrayList.add(filename);
            }
        }
        return CollectionsKt.distinct(arrayList);
    }

    /* renamed from: g */
    public final boolean m28031g() {
        LinkedHashMap linkedHashMapM28027h = m28027h();
        if (linkedHashMapM28027h.isEmpty()) {
            return false;
        }
        Iterator it = linkedHashMapM28027h.entrySet().iterator();
        while (it.hasNext()) {
            if (!(((Photo) ((Map.Entry) it.next()).getValue()).getStatus() instanceof Status.Completed)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public InterfaceC18369w0 m28032i() {
        return this.f23017a;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public Object mo27983c(InterfaceC7356a.h hVar, Continuation continuation) {
        Object value;
        Object value2;
        if (hVar instanceof InterfaceC7356a.h.b) {
            InterfaceC18369w0 interfaceC18369w0M28032i = m28032i();
            do {
                value2 = interfaceC18369w0M28032i.getValue();
            } while (!interfaceC18369w0M28032i.mo58754e(value2, ProductState.copy$default((ProductState) value2, null, null, null, null, false, false, false, null, Boxing.boxLong(((InterfaceC7356a.h.b) hVar).m27911a()), null, null, 1791, null)));
            this.f23021e.invoke(InterfaceC7356a.i.f22968a);
        } else {
            if (!Intrinsics.areEqual(hVar, InterfaceC7356a.h.a.f22966a)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC18369w0 interfaceC18369w0M28032i2 = m28032i();
            do {
                value = interfaceC18369w0M28032i2.getValue();
            } while (!interfaceC18369w0M28032i2.mo58754e(value, ProductState.copy$default((ProductState) value, null, null, null, null, false, true, false, null, null, null, null, ErrorCode.UCSERVICE_IMPL_UNSEVENZIP_IMPL_NOT_FOUND, null)));
            InterfaceC7387f interfaceC7387f = this.f23018b;
            String text = ((ProductState) m28032i().getValue()).getComment().getText();
            if (text == null) {
                text = "";
            }
            InterfaceC7387f.a.m28079a(interfaceC7387f, null, text, MonitorContants.IpcPhaseFail, 0, 0, 0, 57, null);
            Function1 function1 = this.f23020d;
            Translations translationsM28028j = m28028j();
            function1.invoke(new InterfaceC14274a.j(translationsM28028j != null ? translationsM28028j.getToastPublishFailed() : null));
        }
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.reviews.product.viewmodel.controller.InterfaceC7370c
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Object mo27982b(InterfaceC14275b.d dVar, Continuation continuation) throws NumberFormatException {
        if (!(dVar instanceof InterfaceC14275b.d.a)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objM28035m = m28035m(((InterfaceC14275b.d.a) dVar).m50407a(), continuation);
        return objM28035m == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM28035m : Unit.INSTANCE;
    }

    /* renamed from: m */
    public final Object m28035m(boolean z11, Continuation continuation) throws NumberFormatException {
        Object value;
        this.f23018b.mo28063i();
        m28029d();
        if (!m28031g() || z11) {
            ProductState productState = (ProductState) m28032i().getValue();
            ProductState.Rating rating = productState.getRating();
            if ((rating != null ? Boxing.boxFloat(rating.getValue()) : null) != null && productState.getConfig() != null) {
                InterfaceC7361f interfaceC7361f = this.f23019c;
                long j11 = Long.parseLong(productState.getConfig().getProduct().getOrderLineId());
                int value2 = (int) productState.getRating().getValue();
                String text = productState.getComment().getText();
                if (text == null) {
                    text = "";
                }
                Object objMo27893a = interfaceC7361f.mo27893a(new C7274f(j11, value2, text, m28030e(), productState.isAnonymously()), continuation);
                if (objMo27893a == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objMo27893a;
                }
            }
        } else {
            this.f23018b.mo28071n();
            InterfaceC18369w0 interfaceC18369w0M28032i = m28032i();
            do {
                value = interfaceC18369w0M28032i.getValue();
            } while (!interfaceC18369w0M28032i.mo58754e(value, ProductState.copy$default((ProductState) value, null, null, null, null, false, true, false, null, null, null, null, ErrorCode.UCSERVICE_IMPL_UNSEVENZIP_IMPL_NOT_FOUND, null)));
            Translations translationsM28028j = m28028j();
            if (translationsM28028j != null) {
                this.f23020d.invoke(new InterfaceC14274a.e(translationsM28028j.getSomeImagesNotUploadedSheetTitle(), translationsM28028j.getSomeImagesNotUploadedSheetSubtitle(), translationsM28028j.getSomeImagesNotUploadedSheetButtonTitlePublish(), translationsM28028j.getSomeImagesNotUploadedSheetButtonTitleReturn()));
            }
        }
        return Unit.INSTANCE;
    }
}
