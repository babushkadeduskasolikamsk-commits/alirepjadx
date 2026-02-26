package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Mk */
/* loaded from: classes6.dex */
public final class C15802Mk {

    /* renamed from: a */
    public final String f46552a;

    /* renamed from: b */
    public final String f46553b;

    /* renamed from: c */
    public final Integer f46554c;

    /* renamed from: d */
    public final Integer f46555d;

    /* renamed from: e */
    public final String f46556e;

    /* renamed from: f */
    public final Boolean f46557f;

    public C15802Mk(String str, String str2, Integer num, Integer num2, String str3, Boolean bool) {
        this.f46552a = str;
        this.f46553b = str2;
        this.f46554c = num;
        this.f46555d = num2;
        this.f46556e = str3;
        this.f46557f = bool;
    }

    public C15802Mk(StackTraceElement stackTraceElement) {
        this(stackTraceElement.getClassName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), null, stackTraceElement.getMethodName(), Boolean.valueOf(stackTraceElement.isNativeMethod()));
    }
}
