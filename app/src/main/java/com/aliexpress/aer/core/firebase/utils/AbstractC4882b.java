package com.aliexpress.aer.core.firebase.utils;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import p364kf.C17759a;
import p745xh.C22991a;
import s30.C21413g;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.core.firebase.utils.b */
/* loaded from: classes.dex */
public abstract class AbstractC4882b {
    /* renamed from: b */
    public static final boolean m20314b(Throwable th2) {
        Object objM72854m;
        C22991a c22991a = C22991a.f68269m;
        boolean zM72878M = c22991a.m72878M();
        if (zM72878M) {
            c22991a.m72852k().mo65355a();
            objM72854m = c22991a.m72854m("non_fatals_config", NonFatalsConfig.class, NonFatalsConfig.INSTANCE.serializer());
        } else {
            if (zM72878M) {
                throw new NoWhenBranchMatchedException();
            }
            objM72854m = null;
        }
        NonFatalsConfig nonFatalsConfig = (NonFatalsConfig) objM72854m;
        if (nonFatalsConfig == null) {
            return false;
        }
        Iterator it = SequencesKt.generateSequence(th2, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.aliexpress.aer.core.firebase.utils.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC4882b.m20315c((Throwable) obj);
            }
        }).iterator();
        while (it.hasNext()) {
            if (nonFatalsConfig.getDisabledNonFatals().contains(((Throwable) it.next()).getClass().getSimpleName())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public static final Throwable m20315c(Throwable current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return current.getCause();
    }

    /* renamed from: d */
    public static final void m20316d(C21415i c21415i, Exception exception) {
        Intrinsics.checkNotNullParameter(c21415i, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        m20318f(c21415i, exception, null, 2, null);
    }

    /* renamed from: e */
    public static final void m20317e(C21415i c21415i, Exception exception, C21413g c21413g) {
        Intrinsics.checkNotNullParameter(c21415i, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (C17759a.m57844h() && m20314b(exception)) {
            if (c21413g == null) {
                c21415i.m68743e(exception);
            } else {
                c21415i.m68744f(exception, c21413g);
            }
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m20318f(C21415i c21415i, Exception exc, C21413g c21413g, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c21413g = null;
        }
        m20317e(c21415i, exc, c21413g);
    }
}
