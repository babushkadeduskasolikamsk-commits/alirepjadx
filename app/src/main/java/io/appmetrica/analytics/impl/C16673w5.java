package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.w5 */
/* loaded from: classes6.dex */
public final class C16673w5 implements InterfaceC16730yc {

    /* renamed from: a */
    public final String f48808a;

    public C16673w5(@NotNull String str) {
        this.f48808a = str;
    }

    @NotNull
    /* renamed from: a */
    public final C16673w5 m55536a(@NotNull String str) {
        return new C16673w5(str);
    }

    @NotNull
    /* renamed from: b */
    public final String m55537b() {
        return this.f48808a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C16673w5) && Intrinsics.areEqual(this.f48808a, ((C16673w5) obj).f48808a);
    }

    public final int hashCode() {
        return this.f48808a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ConstantModuleEntryPointProvider(className=" + this.f48808a + ')';
    }

    /* renamed from: a */
    public static C16673w5 m55535a(C16673w5 c16673w5, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c16673w5.f48808a;
        }
        c16673w5.getClass();
        return new C16673w5(str);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16730yc
    @NotNull
    /* renamed from: a */
    public final String mo55266a() {
        return this.f48808a;
    }
}
