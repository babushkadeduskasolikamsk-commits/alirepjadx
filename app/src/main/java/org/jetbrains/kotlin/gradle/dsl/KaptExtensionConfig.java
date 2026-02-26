package org.jetbrains.kotlin.gradle.dsl;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\tH&J!\u0010.\u001a\u00020,2\u0012\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0/\"\u00020\tH&¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020,2\f\u00102\u001a\b\u0012\u0004\u0012\u00020403H\u0016J!\u00101\u001a\u00020,2\u0017\u00102\u001a\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020,05¢\u0006\u0002\b6H&J\u0014\u00107\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t08H&J\u0016\u00109\u001a\u00020,2\f\u00102\u001a\b\u0012\u0004\u0012\u00020:03H\u0016J!\u00109\u001a\u00020,2\u0017\u00102\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020,05¢\u0006\u0002\b6H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0005\"\u0004\b\u0018\u0010\u0007R\u0018\u0010\u0019\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0005\"\u0004\b\u001b\u0010\u0007R\u0018\u0010\u001c\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0005\"\u0004\b\u001e\u0010\u0007R\u0018\u0010\u001f\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0005\"\u0004\b!\u0010\u0007R\u0018\u0010\"\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0005\"\u0004\b$\u0010\u0007R\u0018\u0010%\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0005\"\u0004\b'\u0010\u0007R\u0018\u0010(\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0005\"\u0004\b*\u0010\u0007¨\u0006;"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KaptExtensionConfig;", "", "correctErrorTypes", "", "getCorrectErrorTypes", "()Z", "setCorrectErrorTypes", "(Z)V", "detectMemoryLeaks", "", "getDetectMemoryLeaks", "()Ljava/lang/String;", "setDetectMemoryLeaks", "(Ljava/lang/String;)V", "dumpDefaultParameterValues", "getDumpDefaultParameterValues", "setDumpDefaultParameterValues", "includeCompileClasspath", "getIncludeCompileClasspath", "()Ljava/lang/Boolean;", "setIncludeCompileClasspath", "(Ljava/lang/Boolean;)V", "keepJavacAnnotationProcessors", "getKeepJavacAnnotationProcessors", "setKeepJavacAnnotationProcessors", "mapDiagnosticLocations", "getMapDiagnosticLocations", "setMapDiagnosticLocations", "showProcessorStats", "getShowProcessorStats", "setShowProcessorStats", "strictMode", "getStrictMode", "setStrictMode", "stripMetadata", "getStripMetadata", "setStripMetadata", "useBuildCache", "getUseBuildCache", "setUseBuildCache", "useLightAnalysis", "getUseLightAnalysis", "setUseLightAnalysis", "annotationProcessor", "", "fqName", "annotationProcessors", "", "([Ljava/lang/String;)V", "arguments", "action", "Lorg/gradle/api/Action;", "Lorg/jetbrains/kotlin/gradle/dsl/KaptArguments;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getJavacOptions", "", "javacOptions", "Lorg/jetbrains/kotlin/gradle/dsl/KaptJavacOption;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KaptExtensionConfig {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void arguments(@NotNull KaptExtensionConfig kaptExtensionConfig, @NotNull final Action<KaptArguments> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            kaptExtensionConfig.arguments(new Function1<KaptArguments, Unit>() { // from class: org.jetbrains.kotlin.gradle.dsl.KaptExtensionConfig.arguments.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(KaptArguments kaptArguments) {
                    invoke2(kaptArguments);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(KaptArguments arguments) {
                    Intrinsics.checkNotNullParameter(arguments, "$this$arguments");
                    action.execute(arguments);
                }
            });
        }

        public static void javacOptions(@NotNull KaptExtensionConfig kaptExtensionConfig, @NotNull final Action<KaptJavacOption> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            kaptExtensionConfig.javacOptions(new Function1<KaptJavacOption, Unit>() { // from class: org.jetbrains.kotlin.gradle.dsl.KaptExtensionConfig.javacOptions.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(KaptJavacOption kaptJavacOption) {
                    invoke2(kaptJavacOption);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(KaptJavacOption javacOptions) {
                    Intrinsics.checkNotNullParameter(javacOptions, "$this$javacOptions");
                    action.execute(javacOptions);
                }
            });
        }
    }

    void annotationProcessor(@NotNull String fqName);

    void annotationProcessors(@NotNull String... fqName);

    void arguments(@NotNull Function1<? super KaptArguments, Unit> action);

    void arguments(@NotNull Action<KaptArguments> action);

    boolean getCorrectErrorTypes();

    @NotNull
    String getDetectMemoryLeaks();

    boolean getDumpDefaultParameterValues();

    @Nullable
    Boolean getIncludeCompileClasspath();

    @NotNull
    Map<String, String> getJavacOptions();

    boolean getKeepJavacAnnotationProcessors();

    boolean getMapDiagnosticLocations();

    boolean getShowProcessorStats();

    boolean getStrictMode();

    boolean getStripMetadata();

    boolean getUseBuildCache();

    boolean getUseLightAnalysis();

    void javacOptions(@NotNull Function1<? super KaptJavacOption, Unit> action);

    void javacOptions(@NotNull Action<KaptJavacOption> action);

    void setCorrectErrorTypes(boolean z11);

    void setDetectMemoryLeaks(@NotNull String str);

    void setDumpDefaultParameterValues(boolean z11);

    void setIncludeCompileClasspath(@Nullable Boolean bool);

    void setKeepJavacAnnotationProcessors(boolean z11);

    void setMapDiagnosticLocations(boolean z11);

    void setShowProcessorStats(boolean z11);

    void setStrictMode(boolean z11);

    void setStripMetadata(boolean z11);

    void setUseBuildCache(boolean z11);

    void setUseLightAnalysis(boolean z11);
}
