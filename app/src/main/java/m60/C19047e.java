package m60;

import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p321j4.InterfaceC17429a;

/* renamed from: m60.e */
/* loaded from: classes4.dex */
public final class C19047e extends AbstractC19043a {

    /* renamed from: a */
    public final Function2 f55498a;

    /* renamed from: b */
    public final Function3 f55499b;

    /* renamed from: c */
    public final Function1 f55500c;

    /* renamed from: d */
    public final Function1 f55501d;

    public C19047e(Function2 binding, Function3 on2, Function1 initializerBlock, Function1 layoutInflater) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(on2, "on");
        Intrinsics.checkNotNullParameter(initializerBlock, "initializerBlock");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this.f55498a = binding;
        this.f55499b = on2;
        this.f55500c = initializerBlock;
        this.f55501d = layoutInflater;
    }

    @Override // m60.AbstractC19043a
    /* renamed from: d */
    public boolean mo61051d(Object obj, List items, int i11) {
        Intrinsics.checkNotNullParameter(items, "items");
        return ((Boolean) this.f55499b.invoke(obj, items, Integer.valueOf(i11))).booleanValue();
    }

    @Override // m60.AbstractC19043a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo61053f(Object obj, C19045c holder, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Any");
        holder.m61061U(obj);
        Function1 function1M61060T = holder.m61060T();
        if (function1M61060T != null) {
            function1M61060T.invoke(payloads);
        }
    }

    @Override // m60.AbstractC19044b
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C19045c mo61055c(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C19045c c19045c = new C19045c((InterfaceC17429a) this.f55498a.invoke(this.f55501d.invoke(parent), parent), null, 2, null);
        this.f55500c.invoke(c19045c);
        return c19045c;
    }
}
