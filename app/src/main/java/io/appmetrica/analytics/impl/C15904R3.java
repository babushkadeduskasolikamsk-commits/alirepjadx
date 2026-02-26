package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.R3 */
/* loaded from: classes6.dex */
public final class C15904R3 implements InterfaceC15885Q7 {

    /* renamed from: a */
    public final Map f46760a;

    /* renamed from: b */
    public final EnumC15861P7 f46761b;

    public C15904R3(@Nullable Map<String, String> map, @NotNull EnumC15861P7 enumC15861P7) {
        this.f46760a = map;
        this.f46761b = enumC15861P7;
    }

    @NotNull
    /* renamed from: a */
    public final C15904R3 m54181a(@Nullable Map<String, String> map, @NotNull EnumC15861P7 enumC15861P7) {
        return new C15904R3(map, enumC15861P7);
    }

    @Nullable
    /* renamed from: b */
    public final Map<String, String> m54182b() {
        return this.f46760a;
    }

    @NotNull
    /* renamed from: c */
    public final EnumC15861P7 m54183c() {
        return this.f46761b;
    }

    @Nullable
    /* renamed from: d */
    public final Map<String, String> m54184d() {
        return this.f46760a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15904R3)) {
            return false;
        }
        C15904R3 c15904r3 = (C15904R3) obj;
        return Intrinsics.areEqual(this.f46760a, c15904r3.f46760a) && this.f46761b == c15904r3.f46761b;
    }

    public final int hashCode() {
        Map map = this.f46760a;
        return this.f46761b.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    @NotNull
    public final String toString() {
        return "Candidate(clids=" + this.f46760a + ", source=" + this.f46761b + ')';
    }

    /* renamed from: a */
    public static C15904R3 m54180a(C15904R3 c15904r3, Map map, EnumC15861P7 enumC15861P7, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = c15904r3.f46760a;
        }
        if ((i11 & 2) != 0) {
            enumC15861P7 = c15904r3.f46761b;
        }
        c15904r3.getClass();
        return new C15904R3(map, enumC15861P7);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15885Q7
    @NotNull
    /* renamed from: a */
    public final EnumC15861P7 mo54015a() {
        return this.f46761b;
    }
}
