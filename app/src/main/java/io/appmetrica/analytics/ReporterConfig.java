package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.C15582Dm;
import io.appmetrica.analytics.impl.C16168c0;
import io.appmetrica.analytics.impl.C16598t5;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class ReporterConfig {

    @NonNull
    public final Map<String, Object> additionalConfig;

    @NonNull
    public final String apiKey;
    public final Map<String, String> appEnvironment;

    @Nullable
    public final Boolean dataSendingEnabled;

    @Nullable
    public final Integer dispatchPeriodSeconds;

    @Nullable
    public final Boolean logs;

    @Nullable
    public final Integer maxReportsCount;

    @Nullable
    public final Integer maxReportsInDatabaseCount;

    @Nullable
    public final Integer sessionTimeout;

    @Nullable
    public final String userProfileID;

    public static class Builder {

        /* renamed from: l */
        private static final C15582Dm f45581l = new C15582Dm(new C16168c0());

        /* renamed from: a */
        private final C16598t5 f45582a;

        /* renamed from: b */
        private final String f45583b;

        /* renamed from: c */
        private Integer f45584c;

        /* renamed from: d */
        private Boolean f45585d;

        /* renamed from: e */
        private Boolean f45586e;

        /* renamed from: f */
        private Integer f45587f;

        /* renamed from: g */
        private String f45588g;

        /* renamed from: h */
        private Integer f45589h;

        /* renamed from: i */
        private Integer f45590i;

        /* renamed from: j */
        private final HashMap f45591j;

        /* renamed from: k */
        private final HashMap f45592k;

        public /* synthetic */ Builder(String str, int i11) {
            this(str);
        }

        @NonNull
        public ReporterConfig build() {
            return new ReporterConfig(this, 0);
        }

        @NonNull
        public Builder withAdditionalConfig(@NonNull String str, @Nullable Object obj) {
            this.f45592k.put(str, obj);
            return this;
        }

        @NonNull
        public Builder withAppEnvironmentValue(String str, String str2) {
            this.f45591j.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withDataSendingEnabled(boolean z11) {
            this.f45586e = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withDispatchPeriodSeconds(int i11) {
            this.f45589h = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withLogs() {
            this.f45585d = Boolean.TRUE;
            return this;
        }

        @NonNull
        public Builder withMaxReportsCount(int i11) {
            this.f45590i = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withMaxReportsInDatabaseCount(int i11) {
            this.f45587f = Integer.valueOf(this.f45582a.m55423a(i11));
            return this;
        }

        @NonNull
        public Builder withSessionTimeout(int i11) {
            this.f45584c = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withUserProfileID(@Nullable String str) {
            this.f45588g = str;
            return this;
        }

        private Builder(String str) {
            this.f45591j = new HashMap();
            this.f45592k = new HashMap();
            f45581l.mo53754a(str);
            this.f45582a = new C16598t5(str);
            this.f45583b = str;
        }
    }

    public /* synthetic */ ReporterConfig(Builder builder, int i11) {
        this(builder);
    }

    @NonNull
    public static Builder newConfigBuilder(@NonNull String str) {
        return new Builder(str, 0);
    }

    private ReporterConfig(Builder builder) {
        this.apiKey = builder.f45583b;
        this.sessionTimeout = builder.f45584c;
        this.logs = builder.f45585d;
        this.dataSendingEnabled = builder.f45586e;
        this.maxReportsInDatabaseCount = builder.f45587f;
        this.userProfileID = builder.f45588g;
        this.dispatchPeriodSeconds = builder.f45589h;
        this.maxReportsCount = builder.f45590i;
        this.appEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f45591j);
        this.additionalConfig = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f45592k);
    }
}
