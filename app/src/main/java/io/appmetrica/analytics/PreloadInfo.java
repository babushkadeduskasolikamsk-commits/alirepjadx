package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public class PreloadInfo {

    /* renamed from: a */
    private final String f45577a;

    /* renamed from: b */
    private final Map f45578b;

    public static class Builder {

        /* renamed from: a */
        private final String f45579a;

        /* renamed from: b */
        private final HashMap f45580b;

        public /* synthetic */ Builder(String str, int i11) {
            this(str);
        }

        public PreloadInfo build() {
            return new PreloadInfo(this, 0);
        }

        public Builder setAdditionalParams(String str, String str2) {
            if (str != null && str2 != null) {
                this.f45580b.put(str, str2);
            }
            return this;
        }

        private Builder(String str) {
            this.f45579a = str;
            this.f45580b = new HashMap();
        }
    }

    public /* synthetic */ PreloadInfo(Builder builder, int i11) {
        this(builder);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str, 0);
    }

    public Map<String, String> getAdditionalParams() {
        return this.f45578b;
    }

    public String getTrackingId() {
        return this.f45577a;
    }

    private PreloadInfo(Builder builder) {
        this.f45577a = builder.f45579a;
        this.f45578b = CollectionUtils.unmodifiableMapCopy(builder.f45580b);
    }
}
