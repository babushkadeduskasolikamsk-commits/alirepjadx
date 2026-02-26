package ru.aliexpress.buyer.core.p566ug.affiliate;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InterfaceC18432j0;
import td0.InterfaceC21846b;

/* renamed from: ru.aliexpress.buyer.core.ug.affiliate.h */
/* loaded from: classes3.dex */
public abstract class AbstractC20890h {

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.h$a */
    public static final class a extends AbstractCoroutineContextElement implements InterfaceC18432j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21846b f61947a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC18432j0.a aVar, InterfaceC21846b interfaceC21846b) {
            super(aVar);
            this.f61947a = interfaceC21846b;
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            this.f61947a.mo69819a(new AffiliateReportingException(null, th2, 1, null));
        }
    }

    /* renamed from: a */
    public static final InterfaceC18432j0 m66861a(InterfaceC21846b interfaceC21846b) {
        return new a(InterfaceC18432j0.f53654l0, interfaceC21846b);
    }
}
