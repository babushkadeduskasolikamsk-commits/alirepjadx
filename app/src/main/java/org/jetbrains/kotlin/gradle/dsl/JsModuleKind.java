package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/JsModuleKind;", "", "kind", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKind", "()Ljava/lang/String;", "MODULE_AMD", "MODULE_PLAIN", "MODULE_ES", "MODULE_COMMONJS", "MODULE_UMD", "Companion", "kotlin-gradle-compiler-types"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public enum JsModuleKind {
    MODULE_AMD("amd"),
    MODULE_PLAIN("plain"),
    MODULE_ES("es"),
    MODULE_COMMONJS("commonjs"),
    MODULE_UMD("umd");


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String kind;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/JsModuleKind$Companion;", "", "()V", "fromKind", "Lorg/jetbrains/kotlin/gradle/dsl/JsModuleKind;", "kind", "", "kotlin-gradle-compiler-types"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nJsModuleKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsModuleKind.kt\norg/jetbrains/kotlin/gradle/dsl/JsModuleKind$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,23:1\n1310#2,2:24\n*S KotlinDebug\n*F\n+ 1 JsModuleKind.kt\norg/jetbrains/kotlin/gradle/dsl/JsModuleKind$Companion\n*L\n19#1:24,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final JsModuleKind fromKind(@NotNull String kind) {
            JsModuleKind jsModuleKind;
            Intrinsics.checkNotNullParameter(kind, "kind");
            JsModuleKind[] jsModuleKindArrValues = JsModuleKind.values();
            int length = jsModuleKindArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    jsModuleKind = null;
                    break;
                }
                jsModuleKind = jsModuleKindArrValues[i11];
                if (Intrinsics.areEqual(jsModuleKind.getKind(), kind)) {
                    break;
                }
                i11++;
            }
            if (jsModuleKind != null) {
                return jsModuleKind;
            }
            throw new IllegalArgumentException("Unknown JS module kind: " + kind);
        }

        private Companion() {
        }
    }

    JsModuleKind(String str) {
        this.kind = str;
    }

    @JvmStatic
    @NotNull
    public static final JsModuleKind fromKind(@NotNull String str) {
        return INSTANCE.fromKind(str);
    }

    @NotNull
    public final String getKind() {
        return this.kind;
    }
}
