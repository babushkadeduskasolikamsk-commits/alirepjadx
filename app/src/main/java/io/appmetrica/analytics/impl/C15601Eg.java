package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Eg */
/* loaded from: classes6.dex */
public final class C15601Eg extends AbstractC16534qg {
    public C15601Eg(@NotNull C16348j5 c16348j5) {
        super(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NotNull C15954T5 c15954t5) {
        C15729Jj c15729JjM54908b;
        C16112Zj c16112Zj;
        C16327i9 c16327i9 = this.f48404a.f47966o;
        C16064Xj c16064Xj = c16327i9.f47893c;
        if (c16064Xj.f47104h == 0) {
            c15729JjM54908b = c16064Xj.f47101e.m54908b();
            if (c15729JjM54908b != null && c15729JjM54908b.m53933a(c15954t5.f46875i) && (c15729JjM54908b = c16064Xj.f47102f.m54908b()) != null && c15729JjM54908b.m53933a(c15954t5.f46875i)) {
                c15729JjM54908b = null;
            }
        } else {
            c15729JjM54908b = c16064Xj.f47103g;
        }
        if (c15729JjM54908b != null) {
            c16112Zj = new C16112Zj();
            c16112Zj.f47263a = c15729JjM54908b.f46357d;
            long andIncrement = c15729JjM54908b.f46359f.getAndIncrement();
            C16137ak c16137ak = c15729JjM54908b.f46355b;
            c16137ak.m54587a(C16137ak.f47334g, Long.valueOf(c15729JjM54908b.f46359f.get()));
            c16137ak.m54589b();
            c16112Zj.f47264b = andIncrement;
            c16112Zj.f47265c = TimeUnit.MILLISECONDS.toSeconds(c15729JjM54908b.f46363j);
            c16112Zj.f47266d = c15729JjM54908b.f46356c.f46544a;
        } else {
            long j11 = c15954t5.f46876j;
            long jM54406a = c16064Xj.f47098b.m54406a();
            C15764L6 c15764l6 = c16064Xj.f47097a.f47957f;
            EnumC16163bk enumC16163bk = EnumC16163bk.BACKGROUND;
            c15764l6.m53977a(jM54406a, enumC16163bk, j11);
            c16112Zj = new C16112Zj();
            c16112Zj.f47263a = jM54406a;
            c16112Zj.f47266d = enumC16163bk;
            c16112Zj.f47264b = 0L;
            c16112Zj.f47265c = 0L;
        }
        c16327i9.m54955a(c15954t5, c16112Zj);
        return true;
    }
}
