package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Optional;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX§\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\f\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0006R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0006R \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX§\u0004¢\u0006\f\u0012\u0004\b$\u0010\f\u001a\u0004\b%\u0010\u0006R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0006¨\u0006("}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsCompilerOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonCompilerOptions;", "friendModulesDisabled", "Lorg/gradle/api/provider/Property;", "", "getFriendModulesDisabled", "()Lorg/gradle/api/provider/Property;", "main", "Lorg/jetbrains/kotlin/gradle/dsl/JsMainFunctionExecutionMode;", "getMain", "metaInfo", "getMetaInfo$annotations", "()V", "getMetaInfo", "moduleKind", "Lorg/jetbrains/kotlin/gradle/dsl/JsModuleKind;", "getModuleKind", "moduleName", "", "getModuleName", "noStdlib", "getNoStdlib$annotations", "getNoStdlib", "sourceMap", "getSourceMap", "sourceMapEmbedSources", "Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapEmbedMode;", "getSourceMapEmbedSources", "sourceMapNamesPolicy", "Lorg/jetbrains/kotlin/gradle/dsl/JsSourceMapNamesPolicy;", "getSourceMapNamesPolicy", "sourceMapPrefix", "getSourceMapPrefix", "target", "getTarget", "typedArrays", "getTypedArrays$annotations", "getTypedArrays", "useEsClasses", "getUseEsClasses", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJsCompilerOptions extends KotlinCommonCompilerOptions {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @Deprecated(level = DeprecationLevel.ERROR, message = "Only for legacy backend.")
        public static /* synthetic */ void getMetaInfo$annotations() {
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Only for legacy backend.")
        public static /* synthetic */ void getNoStdlib$annotations() {
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Only for legacy backend.")
        public static /* synthetic */ void getTypedArrays$annotations() {
        }
    }

    @Input
    @NotNull
    Property<Boolean> getFriendModulesDisabled();

    @Input
    @NotNull
    Property<JsMainFunctionExecutionMode> getMain();

    @Input
    @NotNull
    Property<Boolean> getMetaInfo();

    @Input
    @Optional
    @NotNull
    Property<JsModuleKind> getModuleKind();

    @Input
    @Optional
    @NotNull
    Property<String> getModuleName();

    @Input
    @NotNull
    Property<Boolean> getNoStdlib();

    @Input
    @NotNull
    Property<Boolean> getSourceMap();

    @Input
    @Optional
    @NotNull
    Property<JsSourceMapEmbedMode> getSourceMapEmbedSources();

    @Input
    @Optional
    @NotNull
    Property<JsSourceMapNamesPolicy> getSourceMapNamesPolicy();

    @Input
    @Optional
    @NotNull
    Property<String> getSourceMapPrefix();

    @Input
    @NotNull
    Property<String> getTarget();

    @Input
    @NotNull
    Property<Boolean> getTypedArrays();

    @Input
    @Optional
    @NotNull
    Property<Boolean> getUseEsClasses();
}
