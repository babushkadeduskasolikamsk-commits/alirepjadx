package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.S3 */
/* loaded from: classes6.dex */
public final class C15928S3 implements InterfaceC15813N7 {

    /* renamed from: a */
    public final C15904R3 f46793a;

    /* renamed from: b */
    public final List f46794b;

    public C15928S3(@NotNull C15904R3 c15904r3, @NotNull List<C15904R3> list) {
        this.f46793a = c15904r3;
        this.f46794b = list;
    }

    @NotNull
    /* renamed from: a */
    public final C15928S3 m54210a(@NotNull C15904R3 c15904r3, @NotNull List<C15904R3> list) {
        return new C15928S3(c15904r3, list);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15813N7
    /* renamed from: b */
    public final Object mo54075b() {
        return this.f46793a;
    }

    @NotNull
    /* renamed from: c */
    public final C15904R3 m54211c() {
        return this.f46793a;
    }

    @NotNull
    /* renamed from: d */
    public final List<C15904R3> m54212d() {
        return this.f46794b;
    }

    @NotNull
    /* renamed from: e */
    public final C15904R3 m54213e() {
        return this.f46793a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15928S3)) {
            return false;
        }
        C15928S3 c15928s3 = (C15928S3) obj;
        return Intrinsics.areEqual(this.f46793a, c15928s3.f46793a) && Intrinsics.areEqual(this.f46794b, c15928s3.f46794b);
    }

    public final int hashCode() {
        return this.f46794b.hashCode() + (this.f46793a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "ClidsInfo(chosen=" + this.f46793a + ", candidates=" + this.f46794b + ')';
    }

    /* renamed from: a */
    public static C15928S3 m54209a(C15928S3 c15928s3, C15904R3 c15904r3, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c15904r3 = c15928s3.f46793a;
        }
        if ((i11 & 2) != 0) {
            list = c15928s3.f46794b;
        }
        c15928s3.getClass();
        return new C15928S3(c15904r3, list);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15813N7
    @NotNull
    /* renamed from: a */
    public final List<C15904R3> mo54074a() {
        return this.f46794b;
    }
}
