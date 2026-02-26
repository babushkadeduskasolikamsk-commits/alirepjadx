package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy;", "", "policy", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPolicy", "()Ljava/lang/String;", "SOURCE_MAP_NAMES_POLICY_FQ_NAMES", "SOURCE_MAP_NAMES_POLICY_SIMPLE_NAMES", "SOURCE_MAP_NAMES_POLICY_NO", "Companion", "kotlin-gradle-compiler-types"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public enum JsSourceMapNamesPolicy {
    SOURCE_MAP_NAMES_POLICY_FQ_NAMES("fully-qualified-names"),
    SOURCE_MAP_NAMES_POLICY_SIMPLE_NAMES("simple-names"),
    SOURCE_MAP_NAMES_POLICY_NO("no");


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String policy;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy$Companion;", "", "()V", "fromPolicy", "Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy;", "policy", "", "kotlin-gradle-compiler-types"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nJsSourceMapNamesPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsSourceMapNamesPolicy.kt\norg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,21:1\n1310#2,2:22\n*S KotlinDebug\n*F\n+ 1 JsSourceMapNamesPolicy.kt\norg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy$Companion\n*L\n17#1:22,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final JsSourceMapNamesPolicy fromPolicy(@NotNull String policy) {
            JsSourceMapNamesPolicy jsSourceMapNamesPolicy;
            Intrinsics.checkNotNullParameter(policy, "policy");
            JsSourceMapNamesPolicy[] jsSourceMapNamesPolicyArrValues = JsSourceMapNamesPolicy.values();
            int length = jsSourceMapNamesPolicyArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    jsSourceMapNamesPolicy = null;
                    break;
                }
                jsSourceMapNamesPolicy = jsSourceMapNamesPolicyArrValues[i11];
                if (Intrinsics.areEqual(jsSourceMapNamesPolicy.getPolicy(), policy)) {
                    break;
                }
                i11++;
            }
            if (jsSourceMapNamesPolicy != null) {
                return jsSourceMapNamesPolicy;
            }
            throw new IllegalArgumentException("Unknown JS source map names policy: " + policy);
        }

        private Companion() {
        }
    }

    JsSourceMapNamesPolicy(String str) {
        this.policy = str;
    }

    @JvmStatic
    @NotNull
    public static final JsSourceMapNamesPolicy fromPolicy(@NotNull String str) {
        return INSTANCE.fromPolicy(str);
    }

    @NotNull
    public final String getPolicy() {
        return this.policy;
    }
}
