package io.appmetrica.analytics.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public class StackTraceItem {

    /* renamed from: a */
    private final String f49143a;

    /* renamed from: b */
    private final String f49144b;

    /* renamed from: c */
    private final Integer f49145c;

    /* renamed from: d */
    private final Integer f49146d;

    /* renamed from: e */
    private final String f49147e;

    public static class Builder {

        /* renamed from: a */
        private String f49148a;

        /* renamed from: b */
        private String f49149b;

        /* renamed from: c */
        private Integer f49150c;

        /* renamed from: d */
        private Integer f49151d;

        /* renamed from: e */
        private String f49152e;

        @NonNull
        public StackTraceItem build() {
            return new StackTraceItem(this.f49148a, this.f49149b, this.f49150c, this.f49151d, this.f49152e, 0);
        }

        @NonNull
        public Builder withClassName(@Nullable String str) {
            this.f49148a = str;
            return this;
        }

        @NonNull
        public Builder withColumn(@Nullable Integer num) {
            this.f49151d = num;
            return this;
        }

        @NonNull
        public Builder withFileName(@Nullable String str) {
            this.f49149b = str;
            return this;
        }

        @NonNull
        public Builder withLine(@Nullable Integer num) {
            this.f49150c = num;
            return this;
        }

        @NonNull
        public Builder withMethodName(@Nullable String str) {
            this.f49152e = str;
            return this;
        }
    }

    public /* synthetic */ StackTraceItem(String str, String str2, Integer num, Integer num2, String str3, int i11) {
        this(str, str2, num, num2, str3);
    }

    @Nullable
    public String getClassName() {
        return this.f49143a;
    }

    @Nullable
    public Integer getColumn() {
        return this.f49146d;
    }

    @Nullable
    public String getFileName() {
        return this.f49144b;
    }

    @Nullable
    public Integer getLine() {
        return this.f49145c;
    }

    @Nullable
    public String getMethodName() {
        return this.f49147e;
    }

    private StackTraceItem(String str, String str2, Integer num, Integer num2, String str3) {
        this.f49143a = str;
        this.f49144b = str2;
        this.f49145c = num;
        this.f49146d = num2;
        this.f49147e = str3;
    }
}
