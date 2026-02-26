package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.window.core.f */
/* loaded from: classes3.dex */
public final class C2884f extends SpecificationComputer {

    /* renamed from: b */
    public final Object f10458b;

    /* renamed from: c */
    public final String f10459c;

    /* renamed from: d */
    public final SpecificationComputer.VerificationMode f10460d;

    /* renamed from: e */
    public final InterfaceC2883e f10461e;

    public C2884f(Object value, String tag, SpecificationComputer.VerificationMode verificationMode, InterfaceC2883e logger) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f10458b = value;
        this.f10459c = tag;
        this.f10460d = verificationMode;
        this.f10461e = logger;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: a */
    public Object mo13571a() {
        return this.f10458b;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* renamed from: c */
    public SpecificationComputer mo13573c(String message, Function1 condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return ((Boolean) condition.invoke(this.f10458b)).booleanValue() ? this : new C2882d(this.f10458b, this.f10459c, message, this.f10461e, this.f10460d);
    }
}
