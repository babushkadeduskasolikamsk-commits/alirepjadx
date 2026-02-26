package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.xe */
/* loaded from: classes6.dex */
public final class C16707xe implements InterfaceC16140an {

    /* renamed from: a */
    public final boolean f48862a;

    public C16707xe(@NotNull C16757ze c16757ze) {
        boolean z11;
        List<C16732ye> list = c16757ze.f48927b;
        if ((list instanceof Collection) && list.isEmpty()) {
            z11 = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C16732ye) it.next()).f48898c == EnumC15861P7.f46652c) {
                    z11 = false;
                    break;
                }
            }
            z11 = true;
        }
        this.f48862a = z11;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C16732ye> invoke(@NotNull List<? extends C16732ye> list, @NotNull C15796Me c15796Me) {
        C16732ye c16732ye = new C16732ye(c15796Me.f46512a, c15796Me.f46513b, c15796Me.f46516e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C16732ye) it.next()).f48898c == c15796Me.f46516e) {
                    if (c16732ye.f48898c == EnumC15861P7.f46652c && this.f48862a) {
                        return CollectionsKt.plus((Collection<? extends C16732ye>) list, c16732ye);
                    }
                    return null;
                }
            }
        }
        return CollectionsKt.plus((Collection<? extends C16732ye>) list, c16732ye);
    }
}
