package com.p130vk.api.sdk;

import d60.C13971a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class VKApiCredentials {

    /* renamed from: c */
    public static final Companion f39623c = new Companion(null);

    /* renamed from: a */
    public final String f39624a;

    /* renamed from: b */
    public final String f39625b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Lazy m47493a(final String accessToken, final String str) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            return LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VKApiCredentials>() { // from class: com.vk.api.sdk.VKApiCredentials$Companion$lazyFrom$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final VKApiCredentials invoke() {
                    return new VKApiCredentials(accessToken, str);
                }
            });
        }

        /* renamed from: b */
        public final Lazy m47494b(final Function0 tokenProvider) {
            Intrinsics.checkNotNullParameter(tokenProvider, "tokenProvider");
            return LazyKt.lazy(new Function0<VKApiCredentials>() { // from class: com.vk.api.sdk.VKApiCredentials$Companion$lazyFrom$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final VKApiCredentials invoke() {
                    String strM49475b;
                    C13971a c13971aInvoke = tokenProvider.invoke();
                    String str = "";
                    if (c13971aInvoke != null && (strM49475b = c13971aInvoke.m49475b()) != null) {
                        str = strM49475b;
                    }
                    return new VKApiCredentials(str, c13971aInvoke == null ? null : c13971aInvoke.m49477d());
                }
            });
        }

        public Companion() {
        }
    }

    public VKApiCredentials(String accessToken, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.f39624a = accessToken;
        this.f39625b = str;
    }

    /* renamed from: a */
    public final String m47491a() {
        return this.f39624a;
    }

    /* renamed from: b */
    public final String m47492b() {
        return this.f39625b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VKApiCredentials)) {
            return false;
        }
        VKApiCredentials vKApiCredentials = (VKApiCredentials) obj;
        return Intrinsics.areEqual(this.f39624a, vKApiCredentials.f39624a) && Intrinsics.areEqual(this.f39625b, vKApiCredentials.f39625b);
    }

    public int hashCode() {
        int iHashCode = this.f39624a.hashCode() * 31;
        String str = this.f39625b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "VKApiCredentials(accessToken=" + this.f39624a + ", secret=" + ((Object) this.f39625b) + ')';
    }
}
