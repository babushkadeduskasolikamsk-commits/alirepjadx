package org.jetbrains.kotlin.gradle.dsl;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.gradle.dsl.KotlinCommonOptions;

@Deprecated(message = "The kotlinOptions types are deprecated, please migrate to the compilerOptions types. More details are here: https://kotl.in/u1r8ln")
@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038V@VX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\bR(\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR(\u0010\u0017\u001a\u0004\u0018\u00010\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000eR*\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038V@VX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R$\u0010\"\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR(\u0010%\u001a\u0004\u0018\u00010\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000eR(\u0010(\u001a\u0004\u0018\u00010\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010\u000eR(\u0010+\u001a\u0004\u0018\u00010\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010\u000eR$\u0010.\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b/\u0010\f\"\u0004\b0\u0010\u000eR*\u00101\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038V@VX\u0097\u000e¢\u0006\u0012\u0012\u0004\b2\u0010\u0011\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010\bR(\u00105\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000f\u0010:\u001a\u00020;*\u00020\t8BX\u0082\u0004R\u000f\u0010<\u001a\u00020\t*\u00020;8BX\u0082\u0004R\u0013\u0010=\u001a\u0004\u0018\u00010>*\u0004\u0018\u00010\t8BX\u0082\u0004R\u0013\u0010?\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010>8BX\u0082\u0004R\u0013\u0010@\u001a\u0004\u0018\u00010A*\u0004\u0018\u00010\t8BX\u0082\u0004R\u0013\u0010B\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010A8BX\u0082\u0004R\u0013\u0010C\u001a\u0004\u0018\u00010D*\u0004\u0018\u00010\t8BX\u0082\u0004R\u0013\u0010E\u001a\u0004\u0018\u00010\t*\u0004\u0018\u00010D8BX\u0082\u0004¨\u0006F"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptions;", "value", "", "friendModulesDisabled", "getFriendModulesDisabled", "()Z", "setFriendModulesDisabled", "(Z)V", "", "main", "getMain", "()Ljava/lang/String;", "setMain", "(Ljava/lang/String;)V", "metaInfo", "getMetaInfo$annotations", "()V", "getMetaInfo", "setMetaInfo", "moduleKind", "getModuleKind", "setModuleKind", "moduleName", "getModuleName", "setModuleName", "noStdlib", "getNoStdlib$annotations", "getNoStdlib", "setNoStdlib", "options", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsCompilerOptions;", "getOptions", "()Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsCompilerOptions;", "sourceMap", "getSourceMap", "setSourceMap", "sourceMapEmbedSources", "getSourceMapEmbedSources", "setSourceMapEmbedSources", "sourceMapNamesPolicy", "getSourceMapNamesPolicy", "setSourceMapNamesPolicy", "sourceMapPrefix", "getSourceMapPrefix", "setSourceMapPrefix", "target", "getTarget", "setTarget", "typedArrays", "getTypedArrays$annotations", "getTypedArrays", "setTypedArrays", "useEsClasses", "getUseEsClasses", "()Ljava/lang/Boolean;", "setUseEsClasses", "(Ljava/lang/Boolean;)V", "mainCompilerOption", "Lorg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode;", "mainKotlinOption", "moduleKindCompilerOption", "Lorg/jetbrains/kotlin/gradle/dsl/JsModuleKind;", "moduleKindKotlinOption", "sourceMapEmbedSourcesCompilerOption", "Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapEmbedMode;", "sourceMapEmbedSourcesKotlinOption", "sourceMapNamesPolicyCompilerOption", "Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy;", "sourceMapNamesPolicyKotlinOption", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJsOptions extends KotlinCommonOptions {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nKotlinJsOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinJsOptions.kt\norg/jetbrains/kotlin/gradle/dsl/KotlinJsOptions$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
    public static final class DefaultImpls {
        public static boolean getAllWarningsAsErrors(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getAllWarningsAsErrors(kotlinJsOptions);
        }

        @Nullable
        public static String getApiVersion(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getApiVersion(kotlinJsOptions);
        }

        @NotNull
        public static List<String> getFreeCompilerArgs(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getFreeCompilerArgs(kotlinJsOptions);
        }

        public static boolean getFriendModulesDisabled(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getFriendModulesDisabled().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.friendModulesDisabled.get()");
            return ((Boolean) obj).booleanValue();
        }

        @Nullable
        public static String getLanguageVersion(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getLanguageVersion(kotlinJsOptions);
        }

        @NotNull
        public static String getMain(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getMain().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.main.get()");
            return getMainKotlinOption(kotlinJsOptions, (JsMainFunctionExecutionMode) obj);
        }

        private static JsMainFunctionExecutionMode getMainCompilerOption(KotlinJsOptions kotlinJsOptions, String str) {
            return JsMainFunctionExecutionMode.INSTANCE.fromMode(str);
        }

        private static String getMainKotlinOption(KotlinJsOptions kotlinJsOptions, JsMainFunctionExecutionMode jsMainFunctionExecutionMode) {
            return jsMainFunctionExecutionMode.getMode();
        }

        public static boolean getMetaInfo(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getMetaInfo().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.metaInfo.get()");
            return ((Boolean) obj).booleanValue();
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Only for legacy backend.")
        public static /* synthetic */ void getMetaInfo$annotations() {
        }

        @Nullable
        public static String getModuleKind(@NotNull KotlinJsOptions kotlinJsOptions) {
            return getModuleKindKotlinOption(kotlinJsOptions, (JsModuleKind) kotlinJsOptions.getOptions().getModuleKind().getOrNull());
        }

        private static JsModuleKind getModuleKindCompilerOption(KotlinJsOptions kotlinJsOptions, String str) {
            if (str != null) {
                return JsModuleKind.INSTANCE.fromKind(str);
            }
            return null;
        }

        private static String getModuleKindKotlinOption(KotlinJsOptions kotlinJsOptions, JsModuleKind jsModuleKind) {
            if (jsModuleKind != null) {
                return jsModuleKind.getKind();
            }
            return null;
        }

        @Nullable
        public static String getModuleName(@NotNull KotlinJsOptions kotlinJsOptions) {
            return (String) kotlinJsOptions.getOptions().getModuleName().getOrNull();
        }

        public static boolean getNoStdlib(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getNoStdlib().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.noStdlib.get()");
            return ((Boolean) obj).booleanValue();
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Only for legacy backend.")
        public static /* synthetic */ void getNoStdlib$annotations() {
        }

        public static boolean getSourceMap(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getSourceMap().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.sourceMap.get()");
            return ((Boolean) obj).booleanValue();
        }

        @Nullable
        public static String getSourceMapEmbedSources(@NotNull KotlinJsOptions kotlinJsOptions) {
            return getSourceMapEmbedSourcesKotlinOption(kotlinJsOptions, (JsSourceMapEmbedMode) kotlinJsOptions.getOptions().getSourceMapEmbedSources().getOrNull());
        }

        private static JsSourceMapEmbedMode getSourceMapEmbedSourcesCompilerOption(KotlinJsOptions kotlinJsOptions, String str) {
            if (str != null) {
                return JsSourceMapEmbedMode.INSTANCE.fromMode(str);
            }
            return null;
        }

        private static String getSourceMapEmbedSourcesKotlinOption(KotlinJsOptions kotlinJsOptions, JsSourceMapEmbedMode jsSourceMapEmbedMode) {
            if (jsSourceMapEmbedMode != null) {
                return jsSourceMapEmbedMode.getMode();
            }
            return null;
        }

        @Nullable
        public static String getSourceMapNamesPolicy(@NotNull KotlinJsOptions kotlinJsOptions) {
            return getSourceMapNamesPolicyKotlinOption(kotlinJsOptions, (JsSourceMapNamesPolicy) kotlinJsOptions.getOptions().getSourceMapNamesPolicy().getOrNull());
        }

        private static JsSourceMapNamesPolicy getSourceMapNamesPolicyCompilerOption(KotlinJsOptions kotlinJsOptions, String str) {
            if (str != null) {
                return JsSourceMapNamesPolicy.INSTANCE.fromPolicy(str);
            }
            return null;
        }

        private static String getSourceMapNamesPolicyKotlinOption(KotlinJsOptions kotlinJsOptions, JsSourceMapNamesPolicy jsSourceMapNamesPolicy) {
            if (jsSourceMapNamesPolicy != null) {
                return jsSourceMapNamesPolicy.getPolicy();
            }
            return null;
        }

        @Nullable
        public static String getSourceMapPrefix(@NotNull KotlinJsOptions kotlinJsOptions) {
            return (String) kotlinJsOptions.getOptions().getSourceMapPrefix().getOrNull();
        }

        public static boolean getSuppressWarnings(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getSuppressWarnings(kotlinJsOptions);
        }

        @NotNull
        public static String getTarget(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getTarget().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.target.get()");
            return (String) obj;
        }

        public static boolean getTypedArrays(@NotNull KotlinJsOptions kotlinJsOptions) {
            Object obj = kotlinJsOptions.getOptions().getTypedArrays().get();
            Intrinsics.checkNotNullExpressionValue(obj, "options.typedArrays.get()");
            return ((Boolean) obj).booleanValue();
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Only for legacy backend.")
        public static /* synthetic */ void getTypedArrays$annotations() {
        }

        @Nullable
        public static Boolean getUseEsClasses(@NotNull KotlinJsOptions kotlinJsOptions) {
            return (Boolean) kotlinJsOptions.getOptions().getUseEsClasses().getOrNull();
        }

        public static boolean getUseK2(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getUseK2(kotlinJsOptions);
        }

        public static boolean getVerbose(@NotNull KotlinJsOptions kotlinJsOptions) {
            return KotlinCommonOptions.DefaultImpls.getVerbose(kotlinJsOptions);
        }

        public static void setAllWarningsAsErrors(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            KotlinCommonOptions.DefaultImpls.setAllWarningsAsErrors(kotlinJsOptions, z11);
        }

        public static void setApiVersion(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            KotlinCommonOptions.DefaultImpls.setApiVersion(kotlinJsOptions, str);
        }

        public static void setFreeCompilerArgs(@NotNull KotlinJsOptions kotlinJsOptions, @NotNull List<String> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            KotlinCommonOptions.DefaultImpls.setFreeCompilerArgs(kotlinJsOptions, value);
        }

        public static void setFriendModulesDisabled(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            kotlinJsOptions.getOptions().getFriendModulesDisabled().set(Boolean.valueOf(z11));
        }

        public static void setLanguageVersion(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            KotlinCommonOptions.DefaultImpls.setLanguageVersion(kotlinJsOptions, str);
        }

        public static void setMain(@NotNull KotlinJsOptions kotlinJsOptions, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            kotlinJsOptions.getOptions().getMain().set(getMainCompilerOption(kotlinJsOptions, value));
        }

        public static void setMetaInfo(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            kotlinJsOptions.getOptions().getMetaInfo().set(Boolean.valueOf(z11));
        }

        public static void setModuleKind(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            kotlinJsOptions.getOptions().getModuleKind().set(getModuleKindCompilerOption(kotlinJsOptions, str));
        }

        public static void setModuleName(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            kotlinJsOptions.getOptions().getModuleName().set(str);
        }

        public static void setNoStdlib(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            kotlinJsOptions.getOptions().getNoStdlib().set(Boolean.valueOf(z11));
        }

        public static void setSourceMap(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            kotlinJsOptions.getOptions().getSourceMap().set(Boolean.valueOf(z11));
        }

        public static void setSourceMapEmbedSources(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            kotlinJsOptions.getOptions().getSourceMapEmbedSources().set(getSourceMapEmbedSourcesCompilerOption(kotlinJsOptions, str));
        }

        public static void setSourceMapNamesPolicy(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            kotlinJsOptions.getOptions().getSourceMapNamesPolicy().set(getSourceMapNamesPolicyCompilerOption(kotlinJsOptions, str));
        }

        public static void setSourceMapPrefix(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable String str) {
            kotlinJsOptions.getOptions().getSourceMapPrefix().set(str);
        }

        public static void setSuppressWarnings(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            KotlinCommonOptions.DefaultImpls.setSuppressWarnings(kotlinJsOptions, z11);
        }

        public static void setTarget(@NotNull KotlinJsOptions kotlinJsOptions, @NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            kotlinJsOptions.getOptions().getTarget().set(value);
        }

        public static void setTypedArrays(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            kotlinJsOptions.getOptions().getTypedArrays().set(Boolean.valueOf(z11));
        }

        public static void setUseEsClasses(@NotNull KotlinJsOptions kotlinJsOptions, @Nullable Boolean bool) {
            kotlinJsOptions.getOptions().getUseEsClasses().set(bool);
        }

        public static void setUseK2(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            KotlinCommonOptions.DefaultImpls.setUseK2(kotlinJsOptions, z11);
        }

        public static void setVerbose(@NotNull KotlinJsOptions kotlinJsOptions, boolean z11) {
            KotlinCommonOptions.DefaultImpls.setVerbose(kotlinJsOptions, z11);
        }
    }

    boolean getFriendModulesDisabled();

    @NotNull
    String getMain();

    boolean getMetaInfo();

    @Nullable
    String getModuleKind();

    @Nullable
    String getModuleName();

    boolean getNoStdlib();

    @Override // org.jetbrains.kotlin.gradle.dsl.KotlinCommonOptions, org.jetbrains.kotlin.gradle.dsl.KotlinCommonToolOptions
    @NotNull
    KotlinJsCompilerOptions getOptions();

    boolean getSourceMap();

    @Nullable
    String getSourceMapEmbedSources();

    @Nullable
    String getSourceMapNamesPolicy();

    @Nullable
    String getSourceMapPrefix();

    @NotNull
    String getTarget();

    boolean getTypedArrays();

    @Nullable
    Boolean getUseEsClasses();

    void setFriendModulesDisabled(boolean z11);

    void setMain(@NotNull String str);

    void setMetaInfo(boolean z11);

    void setModuleKind(@Nullable String str);

    void setModuleName(@Nullable String str);

    void setNoStdlib(boolean z11);

    void setSourceMap(boolean z11);

    void setSourceMapEmbedSources(@Nullable String str);

    void setSourceMapNamesPolicy(@Nullable String str);

    void setSourceMapPrefix(@Nullable String str);

    void setTarget(@NotNull String str);

    void setTypedArrays(boolean z11);

    void setUseEsClasses(@Nullable Boolean bool);
}
