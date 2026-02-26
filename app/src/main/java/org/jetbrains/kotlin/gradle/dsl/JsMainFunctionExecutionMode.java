package org.jetbrains.kotlin.gradle.dsl;

import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode;", "", Constants.KEY_MODE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMode", "()Ljava/lang/String;", "CALL", "NO_CALL", "Companion", "kotlin-gradle-compiler-types"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public enum JsMainFunctionExecutionMode {
    CALL("call"),
    NO_CALL("noCall");


    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String mode;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode$Companion;", "", "()V", "fromMode", "Lorg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode;", Constants.KEY_MODE, "", "kotlin-gradle-compiler-types"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nJsMainFunctionExecutionMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsMainFunctionExecutionMode.kt\norg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,20:1\n1310#2,2:21\n*S KotlinDebug\n*F\n+ 1 JsMainFunctionExecutionMode.kt\norg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode$Companion\n*L\n16#1:21,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final JsMainFunctionExecutionMode fromMode(@NotNull String mode) {
            JsMainFunctionExecutionMode jsMainFunctionExecutionMode;
            Intrinsics.checkNotNullParameter(mode, "mode");
            JsMainFunctionExecutionMode[] jsMainFunctionExecutionModeArrValues = JsMainFunctionExecutionMode.values();
            int length = jsMainFunctionExecutionModeArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    jsMainFunctionExecutionMode = null;
                    break;
                }
                jsMainFunctionExecutionMode = jsMainFunctionExecutionModeArrValues[i11];
                if (Intrinsics.areEqual(jsMainFunctionExecutionMode.getMode(), mode)) {
                    break;
                }
                i11++;
            }
            if (jsMainFunctionExecutionMode != null) {
                return jsMainFunctionExecutionMode;
            }
            throw new IllegalArgumentException("Unknown main function execution mode: " + mode);
        }

        private Companion() {
        }
    }

    JsMainFunctionExecutionMode(String str) {
        this.mode = str;
    }

    @JvmStatic
    @NotNull
    public static final JsMainFunctionExecutionMode fromMode(@NotNull String str) {
        return INSTANCE.fromMode(str);
    }

    @NotNull
    public final String getMode() {
        return this.mode;
    }
}
