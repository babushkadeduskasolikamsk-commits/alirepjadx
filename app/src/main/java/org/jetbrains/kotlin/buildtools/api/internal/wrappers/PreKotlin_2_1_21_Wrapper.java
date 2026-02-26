package org.jetbrains.kotlin.buildtools.api.internal.wrappers;

import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.buildtools.api.CompilationResult;
import org.jetbrains.kotlin.buildtools.api.CompilationService;
import org.jetbrains.kotlin.buildtools.api.CompilerExecutionStrategyConfiguration;
import org.jetbrains.kotlin.buildtools.api.ProjectId;
import org.jetbrains.kotlin.buildtools.api.jvm.ClassSnapshotGranularity;
import org.jetbrains.kotlin.buildtools.api.jvm.ClasspathEntrySnapshot;
import org.jetbrains.kotlin.buildtools.api.jvm.JvmCompilationConfiguration;
import org.jetbrains.kotlin.konan.library.NativeLibraryConstantsKt;

@Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096\u0001J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J=\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015H\u0096\u0001J\u0011\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u001a\u001a\u00020\u0017H\u0096\u0001J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015H\u0096\u0001J\t\u0010\u001e\u001a\u00020\u0011H\u0096\u0001J\t\u0010\u001f\u001a\u00020\u0013H\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m57991d2 = {"Lorg/jetbrains/kotlin/buildtools/api/internal/wrappers/PreKotlin_2_1_21_Wrapper;", "Lorg/jetbrains/kotlin/buildtools/api/CompilationService;", "base", "(Lorg/jetbrains/kotlin/buildtools/api/CompilationService;)V", "calculateClasspathSnapshot", "Lorg/jetbrains/kotlin/buildtools/api/jvm/ClasspathEntrySnapshot;", "classpathEntry", "Ljava/io/File;", "granularity", "Lorg/jetbrains/kotlin/buildtools/api/jvm/ClassSnapshotGranularity;", "parseInlinedLocalClasses", "", "compileJvm", "Lorg/jetbrains/kotlin/buildtools/api/CompilationResult;", "projectId", "Lorg/jetbrains/kotlin/buildtools/api/ProjectId;", "strategyConfig", "Lorg/jetbrains/kotlin/buildtools/api/CompilerExecutionStrategyConfiguration;", "compilationConfig", "Lorg/jetbrains/kotlin/buildtools/api/jvm/JvmCompilationConfiguration;", NativeLibraryConstantsKt.KONAN_DISTRIBUTION_SOURCES_DIR, "", "arguments", "", "finishProjectCompilation", "", "getCompilerVersion", "getCustomKotlinScriptFilenameExtensions", "", "classpath", "makeCompilerExecutionStrategyConfiguration", "makeJvmCompilationConfiguration", "kotlin-build-tools-api"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class PreKotlin_2_1_21_Wrapper implements CompilationService {

    @NotNull
    private final CompilationService base;

    public PreKotlin_2_1_21_Wrapper(@NotNull CompilationService base) {
        Intrinsics.checkNotNullParameter(base, "base");
        this.base = base;
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public ClasspathEntrySnapshot calculateClasspathSnapshot(@NotNull File classpathEntry, @NotNull ClassSnapshotGranularity granularity) {
        Intrinsics.checkNotNullParameter(classpathEntry, "classpathEntry");
        Intrinsics.checkNotNullParameter(granularity, "granularity");
        return this.base.calculateClasspathSnapshot(classpathEntry, granularity);
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public CompilationResult compileJvm(@NotNull ProjectId projectId, @NotNull CompilerExecutionStrategyConfiguration strategyConfig, @NotNull JvmCompilationConfiguration compilationConfig, @NotNull List<? extends File> sources, @NotNull List<String> arguments) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(strategyConfig, "strategyConfig");
        Intrinsics.checkNotNullParameter(compilationConfig, "compilationConfig");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return this.base.compileJvm(projectId, strategyConfig, compilationConfig, sources, arguments);
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    public void finishProjectCompilation(@NotNull ProjectId projectId) {
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        this.base.finishProjectCompilation(projectId);
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public String getCompilerVersion() {
        return this.base.getCompilerVersion();
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public Collection<String> getCustomKotlinScriptFilenameExtensions(@NotNull List<? extends File> classpath) {
        Intrinsics.checkNotNullParameter(classpath, "classpath");
        return this.base.getCustomKotlinScriptFilenameExtensions(classpath);
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public CompilerExecutionStrategyConfiguration makeCompilerExecutionStrategyConfiguration() {
        return this.base.makeCompilerExecutionStrategyConfiguration();
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public JvmCompilationConfiguration makeJvmCompilationConfiguration() {
        return this.base.makeJvmCompilationConfiguration();
    }

    @Override // org.jetbrains.kotlin.buildtools.api.CompilationService
    @NotNull
    public ClasspathEntrySnapshot calculateClasspathSnapshot(@NotNull File classpathEntry, @NotNull ClassSnapshotGranularity granularity, boolean parseInlinedLocalClasses) {
        Intrinsics.checkNotNullParameter(classpathEntry, "classpathEntry");
        Intrinsics.checkNotNullParameter(granularity, "granularity");
        return this.base.calculateClasspathSnapshot(classpathEntry, granularity);
    }
}
