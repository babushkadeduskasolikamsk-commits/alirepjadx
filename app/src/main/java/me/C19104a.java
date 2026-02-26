package me;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18432j0;
import kotlinx.coroutines.InterfaceC18448n0;

/* renamed from: me.a */
/* loaded from: classes.dex */
public final class C19104a implements InterfaceC18448n0 {

    /* renamed from: a */
    public Function1 f55806a;

    /* renamed from: b */
    public final InterfaceC18432j0 f55807b;

    /* renamed from: c */
    public final CoroutineContext f55808c;

    /* renamed from: me.a$a */
    public static final class a extends AbstractCoroutineContextElement implements InterfaceC18432j0 {

        /* renamed from: a */
        public final /* synthetic */ C19104a f55809a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC18432j0.a aVar, C19104a c19104a) {
            super(aVar);
            this.f55809a = c19104a;
        }

        @Override // kotlinx.coroutines.InterfaceC18432j0
        /* renamed from: N */
        public void mo16075N(CoroutineContext coroutineContext, Throwable th2) {
            Function1 function1M61437a = this.f55809a.m61437a();
            if (function1M61437a != null) {
                function1M61437a.invoke(th2);
            }
        }
    }

    public C19104a(Function1 function1) {
        this.f55806a = function1;
        a aVar = new a(InterfaceC18432j0.f53654l0, this);
        this.f55807b = aVar;
        this.f55808c = C18527z0.m59437b().plus(AbstractC18450n2.m59144b(null, 1, null)).plus(aVar);
    }

    @Override // kotlinx.coroutines.InterfaceC18448n0
    /* renamed from: D0 */
    public CoroutineContext getCoroutineContext() {
        return this.f55808c;
    }

    /* renamed from: a */
    public final Function1 m61437a() {
        return this.f55806a;
    }

    public /* synthetic */ C19104a(Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : function1);
    }
}
