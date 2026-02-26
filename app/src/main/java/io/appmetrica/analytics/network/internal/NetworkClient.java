package io.appmetrica.analytics.network.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.network.impl.C16803c;
import io.appmetrica.analytics.network.impl.C16804d;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes6.dex */
public class NetworkClient {

    /* renamed from: a */
    private final Integer f49041a;

    /* renamed from: b */
    private final Integer f49042b;

    /* renamed from: c */
    private final SSLSocketFactory f49043c;

    /* renamed from: d */
    private final Boolean f49044d;

    /* renamed from: e */
    private final Boolean f49045e;

    /* renamed from: f */
    private final int f49046f;

    public static class Builder {

        /* renamed from: a */
        private Integer f49047a;

        /* renamed from: b */
        private Integer f49048b;

        /* renamed from: c */
        private SSLSocketFactory f49049c;

        /* renamed from: d */
        private Boolean f49050d;

        /* renamed from: e */
        private Boolean f49051e;

        /* renamed from: f */
        private Integer f49052f;

        @NonNull
        public NetworkClient build() {
            return new NetworkClient(this.f49047a, this.f49048b, this.f49049c, this.f49050d, this.f49051e, this.f49052f, 0);
        }

        @NonNull
        public Builder withConnectTimeout(int i11) {
            this.f49047a = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withInstanceFollowRedirects(boolean z11) {
            this.f49051e = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withMaxResponseSize(int i11) {
            this.f49052f = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withReadTimeout(int i11) {
            this.f49048b = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withSslSocketFactory(@Nullable SSLSocketFactory sSLSocketFactory) {
            this.f49049c = sSLSocketFactory;
            return this;
        }

        @NonNull
        public Builder withUseCaches(boolean z11) {
            this.f49050d = Boolean.valueOf(z11);
            return this;
        }
    }

    public /* synthetic */ NetworkClient(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, Integer num3, int i11) {
        this(num, num2, sSLSocketFactory, bool, bool2, num3);
    }

    @Nullable
    public Integer getConnectTimeout() {
        return this.f49041a;
    }

    @Nullable
    public Boolean getInstanceFollowRedirects() {
        return this.f49045e;
    }

    public int getMaxResponseSize() {
        return this.f49046f;
    }

    @Nullable
    public Integer getReadTimeout() {
        return this.f49042b;
    }

    @Nullable
    public SSLSocketFactory getSslSocketFactory() {
        return this.f49043c;
    }

    @Nullable
    public Boolean getUseCaches() {
        return this.f49044d;
    }

    @NonNull
    public Call newCall(@NonNull Request request) {
        return new C16803c(this, request, new C16804d());
    }

    public String toString() {
        return "NetworkClient{connectTimeout=" + this.f49041a + ", readTimeout=" + this.f49042b + ", sslSocketFactory=" + this.f49043c + ", useCaches=" + this.f49044d + ", instanceFollowRedirects=" + this.f49045e + ", maxResponseSize=" + this.f49046f + '}';
    }

    private NetworkClient(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, Integer num3) {
        this.f49041a = num;
        this.f49042b = num2;
        this.f49043c = sSLSocketFactory;
        this.f49044d = bool;
        this.f49045e = bool2;
        this.f49046f = num3 == null ? Integer.MAX_VALUE : num3.intValue();
    }
}
