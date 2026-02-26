package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class ModuleEvent {

    /* renamed from: a */
    private final int f45561a;

    /* renamed from: b */
    private final String f45562b;

    /* renamed from: c */
    private final String f45563c;

    /* renamed from: d */
    private final int f45564d;

    /* renamed from: e */
    private final HashMap f45565e;

    /* renamed from: f */
    private final HashMap f45566f;

    /* renamed from: g */
    private final HashMap f45567g;

    public static class Builder {

        /* renamed from: a */
        private final int f45568a;

        /* renamed from: b */
        private String f45569b;

        /* renamed from: c */
        private String f45570c;

        /* renamed from: d */
        private int f45571d;

        /* renamed from: e */
        private HashMap f45572e;

        /* renamed from: f */
        private HashMap f45573f;

        /* renamed from: g */
        private HashMap f45574g;

        public /* synthetic */ Builder(int i11, int i12) {
            this(i11);
        }

        public ModuleEvent build() {
            return new ModuleEvent(this, 0);
        }

        public Builder withAttributes(@Nullable Map<String, Object> map) {
            if (map != null) {
                this.f45574g = new HashMap(map);
            }
            return this;
        }

        public Builder withEnvironment(@Nullable Map<String, Object> map) {
            if (map != null) {
                this.f45572e = new HashMap(map);
            }
            return this;
        }

        public Builder withExtras(@Nullable Map<String, byte[]> map) {
            if (map != null) {
                this.f45573f = new HashMap(map);
            }
            return this;
        }

        public Builder withName(@Nullable String str) {
            this.f45569b = str;
            return this;
        }

        public Builder withServiceDataReporterType(int i11) {
            this.f45571d = i11;
            return this;
        }

        public Builder withValue(@Nullable String str) {
            this.f45570c = str;
            return this;
        }

        private Builder(int i11) {
            this.f45571d = 1;
            this.f45568a = i11;
        }
    }

    public /* synthetic */ ModuleEvent(Builder builder, int i11) {
        this(builder);
    }

    public static Builder newBuilder(int i11) {
        return new Builder(i11, 0);
    }

    @Nullable
    public Map<String, Object> getAttributes() {
        return this.f45567g;
    }

    @Nullable
    public Map<String, Object> getEnvironment() {
        return this.f45565e;
    }

    @Nullable
    public Map<String, byte[]> getExtras() {
        return this.f45566f;
    }

    @Nullable
    public String getName() {
        return this.f45562b;
    }

    public int getServiceDataReporterType() {
        return this.f45564d;
    }

    public int getType() {
        return this.f45561a;
    }

    @Nullable
    public String getValue() {
        return this.f45563c;
    }

    @NonNull
    public String toString() {
        return "ModuleEvent{type=" + this.f45561a + ", name='" + this.f45562b + "', value='" + this.f45563c + "', serviceDataReporterType=" + this.f45564d + ", environment=" + this.f45565e + ", extras=" + this.f45566f + ", attributes=" + this.f45567g + '}';
    }

    private ModuleEvent(Builder builder) {
        this.f45561a = builder.f45568a;
        this.f45562b = builder.f45569b;
        this.f45563c = builder.f45570c;
        this.f45564d = builder.f45571d;
        this.f45565e = builder.f45572e;
        this.f45566f = builder.f45573f;
        this.f45567g = builder.f45574g;
    }
}
