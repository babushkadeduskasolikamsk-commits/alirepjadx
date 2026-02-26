package com.google.common.base;

/* renamed from: com.google.common.base.e */
/* loaded from: classes5.dex */
public abstract class AbstractC11257e {
    public static AbstractC11257e compile(String str) {
        return AbstractC11266n.m40593a(str);
    }

    public static boolean isPcreLike() {
        return AbstractC11266n.m40597e();
    }

    public abstract int flags();

    public abstract AbstractC11256d matcher(CharSequence charSequence);

    public abstract String pattern();
}
