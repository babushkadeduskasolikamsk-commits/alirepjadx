package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.modules.Debounce;
import com.fusion.functions.InterfaceC8684c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kw.C18797g;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.p */
/* loaded from: classes.dex */
public final class C5041p implements InterfaceC8684c {

    /* renamed from: d */
    public static final a f17780d = new a(null);

    /* renamed from: a */
    public final InterfaceC18448n0 f17781a;

    /* renamed from: b */
    public final Debounce f17782b;

    /* renamed from: c */
    public final String f17783c;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5041p(InterfaceC18448n0 scope, Debounce debounce) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(debounce, "debounce");
        this.f17781a = scope;
        this.f17782b = debounce;
        this.f17783c = "debounce";
    }

    /* renamed from: c */
    public static final Unit m20868c(InterfaceC8684c.a aVar, InterfaceC8684c.b bVar) {
        aVar.m32884c(3);
        bVar.m32888a();
        return Unit.INSTANCE;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(final InterfaceC8684c.a args, final InterfaceC8684c.b uiController) {
        String strM60492c;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
            C18797g c18797g = interfaceC18801kM32886e2 instanceof C18797g ? (C18797g) interfaceC18801kM32886e2 : null;
            if (c18797g != null) {
                this.f17782b.m20909d(this.f17781a, c18797g.m60486c(), strM60492c, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5041p.m20868c(args, uiController);
                    }
                });
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17783c;
    }
}
