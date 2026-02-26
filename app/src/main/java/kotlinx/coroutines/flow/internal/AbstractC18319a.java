package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18308h1;

/* renamed from: kotlinx.coroutines.flow.internal.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18319a {

    /* renamed from: a */
    public AbstractC18321c[] f53550a;

    /* renamed from: b */
    public int f53551b;

    /* renamed from: c */
    public int f53552c;

    /* renamed from: d */
    public C18337s f53553d;

    /* renamed from: c */
    public final InterfaceC18308h1 m58863c() {
        C18337s c18337s;
        synchronized (this) {
            c18337s = this.f53553d;
            if (c18337s == null) {
                c18337s = new C18337s(this.f53551b);
                this.f53553d = c18337s;
            }
        }
        return c18337s;
    }

    /* renamed from: i */
    public final AbstractC18321c m58864i() {
        AbstractC18321c abstractC18321cMo58747j;
        C18337s c18337s;
        synchronized (this) {
            try {
                AbstractC18321c[] abstractC18321cArrMo58748k = this.f53550a;
                if (abstractC18321cArrMo58748k == null) {
                    abstractC18321cArrMo58748k = mo58748k(2);
                    this.f53550a = abstractC18321cArrMo58748k;
                } else if (this.f53551b >= abstractC18321cArrMo58748k.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC18321cArrMo58748k, abstractC18321cArrMo58748k.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f53550a = (AbstractC18321c[]) objArrCopyOf;
                    abstractC18321cArrMo58748k = (AbstractC18321c[]) objArrCopyOf;
                }
                int i11 = this.f53552c;
                do {
                    abstractC18321cMo58747j = abstractC18321cArrMo58748k[i11];
                    if (abstractC18321cMo58747j == null) {
                        abstractC18321cMo58747j = mo58747j();
                        abstractC18321cArrMo58748k[i11] = abstractC18321cMo58747j;
                    }
                    i11++;
                    if (i11 >= abstractC18321cArrMo58748k.length) {
                        i11 = 0;
                    }
                    Intrinsics.checkNotNull(abstractC18321cMo58747j, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!abstractC18321cMo58747j.mo58771a(this));
                this.f53552c = i11;
                this.f53551b++;
                c18337s = this.f53553d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c18337s != null) {
            c18337s.m58880a0(1);
        }
        return abstractC18321cMo58747j;
    }

    /* renamed from: j */
    public abstract AbstractC18321c mo58747j();

    /* renamed from: k */
    public abstract AbstractC18321c[] mo58748k(int i11);

    /* renamed from: l */
    public final void m58865l(AbstractC18321c abstractC18321c) {
        C18337s c18337s;
        int i11;
        Continuation[] continuationArrMo58772b;
        synchronized (this) {
            try {
                int i12 = this.f53551b - 1;
                this.f53551b = i12;
                c18337s = this.f53553d;
                if (i12 == 0) {
                    this.f53552c = 0;
                }
                Intrinsics.checkNotNull(abstractC18321c, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo58772b = abstractC18321c.mo58772b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrMo58772b) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
            }
        }
        if (c18337s != null) {
            c18337s.m58880a0(-1);
        }
    }

    /* renamed from: m */
    public final int m58866m() {
        return this.f53551b;
    }

    /* renamed from: n */
    public final AbstractC18321c[] m58867n() {
        return this.f53550a;
    }
}
