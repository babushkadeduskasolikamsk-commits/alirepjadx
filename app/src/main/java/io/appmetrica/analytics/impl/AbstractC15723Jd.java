package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Jd */
/* loaded from: classes6.dex */
public abstract class AbstractC15723Jd {

    /* renamed from: a */
    public final int f46340a = -1;

    /* renamed from: b */
    public final int f46341b = 0;

    /* renamed from: c */
    public final int f46342c = 1;

    /* renamed from: a */
    public final int m53924a(@Nullable Boolean bool) {
        if (bool == null) {
            return this.f46340a;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return this.f46341b;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return this.f46342c;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    /* renamed from: a */
    public final Boolean m53925a(int i11) {
        if (i11 == this.f46341b) {
            return Boolean.FALSE;
        }
        if (i11 == this.f46342c) {
            return Boolean.TRUE;
        }
        return null;
    }
}
