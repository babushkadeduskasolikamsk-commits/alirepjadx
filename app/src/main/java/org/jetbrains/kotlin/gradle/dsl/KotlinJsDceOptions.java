package org.jetbrains.kotlin.gradle.dsl;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.KotlinCommonToolOptions;

@Deprecated(level = DeprecationLevel.ERROR, message = KotlinJsDceOptionsKt.KOTLIN_JS_DCE_TOOL_DEPRECATION_MESSAGE)
@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsDceOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonToolOptions;", "value", "", "devMode", "getDevMode$annotations", "()V", "getDevMode", "()Z", "setDevMode", "(Z)V", "options", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsDceCompilerToolOptions;", "getOptions", "()Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsDceCompilerToolOptions;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJsDceOptions extends KotlinCommonToolOptions {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static boolean getAllWarningsAsErrors(@NotNull KotlinJsDceOptions kotlinJsDceOptions) {
            return KotlinCommonToolOptions.DefaultImpls.getAllWarningsAsErrors(kotlinJsDceOptions);
        }

        public static boolean getDevMode(@NotNull KotlinJsDceOptions kotlinJsDceOptions) {
            Object obj = kotlinJsDceOptions.getOptions().getDevMode().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.devMode.get()");
            return ((Boolean) obj).booleanValue();
        }

        public static /* synthetic */ void getDevMode$annotations() {
        }

        @NotNull
        public static List<String> getFreeCompilerArgs(@NotNull KotlinJsDceOptions kotlinJsDceOptions) {
            return KotlinCommonToolOptions.DefaultImpls.getFreeCompilerArgs(kotlinJsDceOptions);
        }

        public static boolean getSuppressWarnings(@NotNull KotlinJsDceOptions kotlinJsDceOptions) {
            return KotlinCommonToolOptions.DefaultImpls.getSuppressWarnings(kotlinJsDceOptions);
        }

        public static boolean getVerbose(@NotNull KotlinJsDceOptions kotlinJsDceOptions) {
            return KotlinCommonToolOptions.DefaultImpls.getVerbose(kotlinJsDceOptions);
        }

        public static void setAllWarningsAsErrors(@NotNull KotlinJsDceOptions kotlinJsDceOptions, boolean z11) {
            KotlinCommonToolOptions.DefaultImpls.setAllWarningsAsErrors(kotlinJsDceOptions, z11);
        }

        public static void setDevMode(@NotNull KotlinJsDceOptions kotlinJsDceOptions, boolean z11) {
            kotlinJsDceOptions.getOptions().getDevMode().set(Boolean.valueOf(z11));
        }

        public static void setFreeCompilerArgs(@NotNull KotlinJsDceOptions kotlinJsDceOptions, @NotNull List<String> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            KotlinCommonToolOptions.DefaultImpls.setFreeCompilerArgs(kotlinJsDceOptions, value);
        }

        public static void setSuppressWarnings(@NotNull KotlinJsDceOptions kotlinJsDceOptions, boolean z11) {
            KotlinCommonToolOptions.DefaultImpls.setSuppressWarnings(kotlinJsDceOptions, z11);
        }

        public static void setVerbose(@NotNull KotlinJsDceOptions kotlinJsDceOptions, boolean z11) {
            KotlinCommonToolOptions.DefaultImpls.setVerbose(kotlinJsDceOptions, z11);
        }
    }

    boolean getDevMode();

    @Override // org.jetbrains.kotlin.gradle.dsl.KotlinCommonToolOptions
    @NotNull
    KotlinJsDceCompilerToolOptions getOptions();

    void setDevMode(boolean z11);
}
