package org.jetbrains.kotlin.buildtools.api;

import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.buildtools.api.internal.KotlinCompilerVersion;
import org.jetbrains.kotlin.buildtools.api.internal.KotlinCompilerVersionKt;
import org.jetbrains.kotlin.buildtools.api.internal.wrappers.PreKotlin_2_1_21_Wrapper;
import org.jetbrains.kotlin.buildtools.api.jvm.ClassSnapshotGranularity;
import org.jetbrains.kotlin.buildtools.api.jvm.ClasspathEntrySnapshot;
import org.jetbrains.kotlin.buildtools.api.jvm.JvmCompilationConfiguration;
import org.jetbrains.kotlin.konan.library.NativeLibraryConstantsKt;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\bg\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J<\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0013H&J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u0018\u001a\u00020\u0015H&J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H&J\b\u0010\u001c\u001a\u00020\u000fH&J\b\u0010\u001d\u001a\u00020\u0011H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/CompilationService;", "", "calculateClasspathSnapshot", "Lorg/jetbrains/kotlin/buildtools/api/jvm/ClasspathEntrySnapshot;", "classpathEntry", "Ljava/io/File;", "granularity", "Lorg/jetbrains/kotlin/buildtools/api/jvm/ClassSnapshotGranularity;", "parseInlinedLocalClasses", "", "compileJvm", "Lorg/jetbrains/kotlin/buildtools/api/CompilationResult;", "projectId", "Lorg/jetbrains/kotlin/buildtools/api/ProjectId;", "strategyConfig", "Lorg/jetbrains/kotlin/buildtools/api/CompilerExecutionStrategyConfiguration;", "compilationConfig", "Lorg/jetbrains/kotlin/buildtools/api/jvm/JvmCompilationConfiguration;", NativeLibraryConstantsKt.KONAN_DISTRIBUTION_SOURCES_DIR, "", "arguments", "", "finishProjectCompilation", "", "getCompilerVersion", "getCustomKotlinScriptFilenameExtensions", "", "classpath", "makeCompilerExecutionStrategyConfiguration", "makeJvmCompilationConfiguration", "Companion", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@ExperimentalBuildToolsApi
/* loaded from: classes6.dex */
public interface CompilationService {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/CompilationService$Companion;", "", "()V", "loadImplementation", "Lorg/jetbrains/kotlin/buildtools/api/CompilationService;", "classLoader", "Ljava/lang/ClassLoader;", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    @ExperimentalBuildToolsApi
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final CompilationService loadImplementation(@NotNull ClassLoader classLoader) {
            Intrinsics.checkNotNullParameter(classLoader, "classLoader");
            CompilationService compilationService = (CompilationService) SharedApiClassesClassLoader.loadImplementation(Reflection.getOrCreateKotlinClass(CompilationService.class), classLoader);
            return KotlinCompilerVersionKt.KotlinCompilerVersion(compilationService.getCompilerVersion()).compareTo(new KotlinCompilerVersion(2, 1, 20, null)) <= 0 ? new PreKotlin_2_1_21_Wrapper(compilationService) : compilationService;
        }
    }

    @NotNull
    ClasspathEntrySnapshot calculateClasspathSnapshot(@NotNull File classpathEntry, @NotNull ClassSnapshotGranularity granularity);

    @NotNull
    ClasspathEntrySnapshot calculateClasspathSnapshot(@NotNull File classpathEntry, @NotNull ClassSnapshotGranularity granularity, boolean parseInlinedLocalClasses);

    @NotNull
    CompilationResult compileJvm(@NotNull ProjectId projectId, @NotNull CompilerExecutionStrategyConfiguration strategyConfig, @NotNull JvmCompilationConfiguration compilationConfig, @NotNull List<? extends File> sources, @NotNull List<String> arguments);

    void finishProjectCompilation(@NotNull ProjectId projectId);

    @NotNull
    String getCompilerVersion();

    @NotNull
    Collection<String> getCustomKotlinScriptFilenameExtensions(@NotNull List<? extends File> classpath);

    @NotNull
    CompilerExecutionStrategyConfiguration makeCompilerExecutionStrategyConfiguration();

    @NotNull
    JvmCompilationConfiguration makeJvmCompilationConfiguration();
}
