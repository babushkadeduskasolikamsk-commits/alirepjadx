package io.appmetrica.analytics.plugins;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class PluginErrorDetails {

    /* renamed from: a */
    private final String f49131a;

    /* renamed from: b */
    private final String f49132b;

    /* renamed from: c */
    private final ArrayList f49133c;

    /* renamed from: d */
    private final String f49134d;

    /* renamed from: e */
    private final String f49135e;

    /* renamed from: f */
    private final Map f49136f;

    public static class Builder {

        /* renamed from: a */
        private String f49137a;

        /* renamed from: b */
        private String f49138b;

        /* renamed from: c */
        private List f49139c;

        /* renamed from: d */
        private String f49140d;

        /* renamed from: e */
        private String f49141e;

        /* renamed from: f */
        private Map f49142f;

        @NonNull
        public PluginErrorDetails build() {
            return new PluginErrorDetails(this.f49137a, this.f49138b, (List) WrapUtils.getOrDefault(this.f49139c, new ArrayList()), this.f49140d, this.f49141e, (Map) WrapUtils.getOrDefault(this.f49142f, new HashMap()), 0);
        }

        @NonNull
        public Builder withExceptionClass(@Nullable String str) {
            this.f49137a = str;
            return this;
        }

        @NonNull
        public Builder withMessage(@Nullable String str) {
            this.f49138b = str;
            return this;
        }

        @NonNull
        public Builder withPlatform(@Nullable String str) {
            this.f49140d = str;
            return this;
        }

        @NonNull
        public Builder withPluginEnvironment(@Nullable Map<String, String> map) {
            this.f49142f = map;
            return this;
        }

        @NonNull
        public Builder withStacktrace(@Nullable List<StackTraceItem> list) {
            this.f49139c = list;
            return this;
        }

        @NonNull
        public Builder withVirtualMachineVersion(@Nullable String str) {
            this.f49141e = str;
            return this;
        }
    }

    public static final class Platform {
        public static final String CORDOVA = "cordova";
        public static final String FLUTTER = "flutter";
        public static final String NATIVE = "native";
        public static final String REACT_NATIVE = "react_native";
        public static final String UNITY = "unity";
        public static final String XAMARIN = "xamarin";
    }

    public /* synthetic */ PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map, int i11) {
        this(str, str2, list, str3, str4, map);
    }

    @Nullable
    public String getExceptionClass() {
        return this.f49131a;
    }

    @Nullable
    public String getMessage() {
        return this.f49132b;
    }

    @Nullable
    public String getPlatform() {
        return this.f49134d;
    }

    @NonNull
    public Map<String, String> getPluginEnvironment() {
        return this.f49136f;
    }

    @NonNull
    public List<StackTraceItem> getStacktrace() {
        return this.f49133c;
    }

    @Nullable
    public String getVirtualMachineVersion() {
        return this.f49135e;
    }

    private PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map) {
        this.f49131a = str;
        this.f49132b = str2;
        this.f49133c = new ArrayList(list);
        this.f49134d = str3;
        this.f49135e = str4;
        this.f49136f = CollectionUtils.getMapFromList(CollectionUtils.getListFromMap(map));
    }
}
