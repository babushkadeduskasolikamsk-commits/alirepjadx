package com.p130vk.api.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class RateLimitTokenBackoff {

    /* renamed from: a */
    public final InterfaceC13363a f39793a;

    /* renamed from: b */
    public final long f39794b;

    /* renamed from: c */
    public final long f39795c;

    /* renamed from: d */
    public final float f39796d;

    /* renamed from: e */
    public final Function0 f39797e;

    public static final class TokenPrefStore implements InterfaceC13363a {

        /* renamed from: b */
        public static final C13362a f39798b = new C13362a(null);

        /* renamed from: a */
        public final Lazy f39799a;

        /* renamed from: com.vk.api.sdk.utils.RateLimitTokenBackoff$TokenPrefStore$a */
        public static final class C13362a {
            public /* synthetic */ C13362a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C13362a() {
            }
        }

        public TokenPrefStore(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f39799a = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.vk.api.sdk.utils.RateLimitTokenBackoff$TokenPrefStore$prefStorage$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final SharedPreferences invoke() {
                    return context.getSharedPreferences("rate_limit_backoff_storage", 0);
                }
            });
        }

        @Override // com.p130vk.api.sdk.utils.RateLimitTokenBackoff.InterfaceC13363a
        /* renamed from: a */
        public void mo47755a(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            m47759e().edit().remove(token).apply();
        }

        @Override // com.p130vk.api.sdk.utils.RateLimitTokenBackoff.InterfaceC13363a
        /* renamed from: b */
        public Pair mo47756b(String token, long j11) {
            Intrinsics.checkNotNullParameter(token, "token");
            return TuplesKt.m57998to(Long.valueOf(m47759e().getLong(token, j11)), 0);
        }

        @Override // com.p130vk.api.sdk.utils.RateLimitTokenBackoff.InterfaceC13363a
        /* renamed from: c */
        public boolean mo47757c(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return m47759e().contains(token);
        }

        @Override // com.p130vk.api.sdk.utils.RateLimitTokenBackoff.InterfaceC13363a
        /* renamed from: d */
        public void mo47758d(String token, long j11) {
            Intrinsics.checkNotNullParameter(token, "token");
            m47759e().edit().putLong(token, j11).apply();
        }

        /* renamed from: e */
        public final SharedPreferences m47759e() {
            return (SharedPreferences) this.f39799a.getValue();
        }
    }

    /* renamed from: com.vk.api.sdk.utils.RateLimitTokenBackoff$a */
    public interface InterfaceC13363a {
        /* renamed from: a */
        void mo47755a(String str);

        /* renamed from: b */
        Pair mo47756b(String str, long j11);

        /* renamed from: c */
        boolean mo47757c(String str);

        /* renamed from: d */
        void mo47758d(String str, long j11);
    }

    public RateLimitTokenBackoff(InterfaceC13363a store, long j11, long j12, float f11, Function0 timeProvider) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f39793a = store;
        this.f39794b = j11;
        this.f39795c = j12;
        this.f39796d = f11;
        this.f39797e = timeProvider;
    }

    /* renamed from: a */
    public final void m47749a(String operationKey) {
        Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        this.f39793a.mo47758d(operationKey, m47753e());
    }

    /* renamed from: b */
    public final long m47750b(int i11) {
        long j11 = this.f39794b;
        int i12 = 0;
        while (i12 < i11) {
            i12++;
            j11 = (long) (j11 * this.f39796d);
        }
        return Math.min(j11, this.f39795c);
    }

    /* renamed from: c */
    public final void m47751c(String operationKey) {
        Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        if (this.f39793a.mo47757c(operationKey)) {
            this.f39793a.mo47755a(operationKey);
        }
    }

    /* renamed from: d */
    public final boolean m47752d(String operationKey) {
        Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        return m47754f(operationKey) > 0;
    }

    /* renamed from: e */
    public final long m47753e() {
        return ((Number) this.f39797e.invoke()).longValue();
    }

    /* renamed from: f */
    public final long m47754f(String operationKey) {
        Intrinsics.checkNotNullParameter(operationKey, "operationKey");
        if (!this.f39793a.mo47757c(operationKey)) {
            return 0L;
        }
        Pair pairMo47756b = this.f39793a.mo47756b(operationKey, LongCompanionObject.MAX_VALUE);
        long jLongValue = ((Number) pairMo47756b.component1()).longValue();
        int iIntValue = ((Number) pairMo47756b.component2()).intValue();
        long jM47753e = m47753e() - jLongValue;
        long jM47750b = m47750b(iIntValue);
        if (jM47753e >= 0 && jM47753e < jM47750b) {
            return jM47750b - jM47753e;
        }
        return 0L;
    }

    public /* synthetic */ RateLimitTokenBackoff(InterfaceC13363a interfaceC13363a, long j11, long j12, float f11, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC13363a, j11, (i11 & 4) != 0 ? j11 : j12, (i11 & 8) != 0 ? 1.5f : f11, (i11 & 16) != 0 ? new Function0<Long>() { // from class: com.vk.api.sdk.utils.RateLimitTokenBackoff.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                return Long.valueOf(SystemClock.elapsedRealtime());
            }
        } : function0);
    }
}
