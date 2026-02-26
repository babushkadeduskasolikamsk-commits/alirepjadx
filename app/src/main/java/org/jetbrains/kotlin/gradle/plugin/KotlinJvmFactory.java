package org.jetbrains.kotlin.gradle.plugin;

import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.file.FileCollection;
import org.gradle.api.provider.Provider;
import org.gradle.api.provider.ProviderFactory;
import org.gradle.api.tasks.TaskProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.ExplicitApiMode;
import org.jetbrains.kotlin.gradle.dsl.KaptExtensionConfig;
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidExtension;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmCompilerOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmExtension;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinTopLevelExtensionConfig;
import org.jetbrains.kotlin.gradle.tasks.Kapt;
import org.jetbrains.kotlin.gradle.tasks.KaptGenerateStubs;
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile;

@Metadata(m57990d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&J\f\u0010\u001a\u001a\u00060\u001bj\u0002`\u001cH'J\b\u0010\u001d\u001a\u00020\u001eH&J\u0018\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#H'J@\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0 2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0013H&J\u0018\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020)0 2\u0006\u0010\"\u001a\u00020#H'J \u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020)0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0 2\u0006\u0010\"\u001a\u00020#H'J \u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010+\u001a\u00020#H'J2\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0 2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010,\u001a\u00020\u00152\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0013H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u00078&X§\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006-"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinJvmFactory;", "", "kaptExtension", "Lorg/jetbrains/kotlin/gradle/dsl/KaptExtensionConfig;", "getKaptExtension", "()Lorg/jetbrains/kotlin/gradle/dsl/KaptExtensionConfig;", "kotlinExtension", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinTopLevelExtensionConfig;", "getKotlinExtension$annotations", "()V", "getKotlinExtension", "()Lorg/jetbrains/kotlin/gradle/dsl/KotlinTopLevelExtensionConfig;", "providerFactory", "Lorg/gradle/api/provider/ProviderFactory;", "getProviderFactory", "()Lorg/gradle/api/provider/ProviderFactory;", "addCompilerPluginDependency", "", "dependency", "Lorg/gradle/api/provider/Provider;", "createCompilerJvmOptions", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmCompilerOptions;", "createKotlinAndroidExtension", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinAndroidExtension;", "createKotlinJvmExtension", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmExtension;", "createKotlinJvmOptions", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmOptionsDeprecated;", "getCompilerPlugins", "Lorg/gradle/api/file/FileCollection;", "registerKaptGenerateStubsTask", "Lorg/gradle/api/tasks/TaskProvider;", "Lorg/jetbrains/kotlin/gradle/tasks/KaptGenerateStubs;", "taskName", "", "compileTask", "Lorg/jetbrains/kotlin/gradle/tasks/KotlinJvmCompile;", "explicitApiMode", "Lorg/jetbrains/kotlin/gradle/dsl/ExplicitApiMode;", "registerKaptTask", "Lorg/jetbrains/kotlin/gradle/tasks/Kapt;", "registerKotlinJvmCompileTask", "moduleName", "compilerOptions", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJvmFactory {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @Deprecated(message = "Use API to create specific Kotlin extensions such as 'createKotlinJvmExtension()' or 'createKotlinAndroidExtension()'")
        public static /* synthetic */ void getKotlinExtension$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TaskProvider registerKaptGenerateStubsTask$default(KotlinJvmFactory kotlinJvmFactory, String str, TaskProvider taskProvider, KaptExtensionConfig kaptExtensionConfig, Provider provider, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerKaptGenerateStubsTask");
            }
            if ((i11 & 8) != 0) {
                provider = kotlinJvmFactory.getProviderFactory().provider(new Callable() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinJvmFactory.registerKaptGenerateStubsTask.1
                    @Override // java.util.concurrent.Callable
                    public final ExplicitApiMode call() {
                        return ExplicitApiMode.Disabled;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(provider, "providerFactory.provider…xplicitApiMode.Disabled }");
            }
            return kotlinJvmFactory.registerKaptGenerateStubsTask(str, taskProvider, kaptExtensionConfig, provider);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TaskProvider registerKotlinJvmCompileTask$default(KotlinJvmFactory kotlinJvmFactory, String str, KotlinJvmCompilerOptions kotlinJvmCompilerOptions, Provider provider, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerKotlinJvmCompileTask");
            }
            if ((i11 & 2) != 0) {
                kotlinJvmCompilerOptions = kotlinJvmFactory.createCompilerJvmOptions();
            }
            if ((i11 & 4) != 0) {
                provider = kotlinJvmFactory.getProviderFactory().provider(new Callable() { // from class: org.jetbrains.kotlin.gradle.plugin.KotlinJvmFactory.registerKotlinJvmCompileTask.1
                    @Override // java.util.concurrent.Callable
                    public final ExplicitApiMode call() {
                        return ExplicitApiMode.Disabled;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(provider, "providerFactory.provider…xplicitApiMode.Disabled }");
            }
            return kotlinJvmFactory.registerKotlinJvmCompileTask(str, kotlinJvmCompilerOptions, provider);
        }
    }

    void addCompilerPluginDependency(@NotNull Provider<Object> dependency);

    @NotNull
    KotlinJvmCompilerOptions createCompilerJvmOptions();

    @NotNull
    KotlinAndroidExtension createKotlinAndroidExtension();

    @NotNull
    KotlinJvmExtension createKotlinJvmExtension();

    @Deprecated(message = "Replaced by compilerJvmOptions", replaceWith = @ReplaceWith(expression = "createCompilerJvmOptions()", imports = {}))
    @NotNull
    KotlinJvmOptions createKotlinJvmOptions();

    @NotNull
    FileCollection getCompilerPlugins();

    @NotNull
    KaptExtensionConfig getKaptExtension();

    @NotNull
    KotlinTopLevelExtensionConfig getKotlinExtension();

    @NotNull
    ProviderFactory getProviderFactory();

    @Deprecated(message = "Replaced with 'registerKaptGenerateStubsTask(taskName, compileTask, kaptExtension, explicitApiMode)'")
    @NotNull
    TaskProvider<? extends KaptGenerateStubs> registerKaptGenerateStubsTask(@NotNull String taskName);

    @NotNull
    TaskProvider<? extends KaptGenerateStubs> registerKaptGenerateStubsTask(@NotNull String taskName, @NotNull TaskProvider<? extends KotlinJvmCompile> compileTask, @NotNull KaptExtensionConfig kaptExtension, @NotNull Provider<ExplicitApiMode> explicitApiMode);

    @Deprecated(message = "Replaced with 'registerKaptTask(taskName, kaptExtension)'")
    @NotNull
    TaskProvider<? extends Kapt> registerKaptTask(@NotNull String taskName);

    @NotNull
    TaskProvider<? extends Kapt> registerKaptTask(@NotNull String taskName, @NotNull KaptExtensionConfig kaptExtension);

    @Deprecated(message = "Replaced with 'registerKotlinJvmCompileTask(taskName, compilerOptions, explicitApiMode)'")
    @NotNull
    TaskProvider<? extends KotlinJvmCompile> registerKotlinJvmCompileTask(@NotNull String taskName);

    @Deprecated(message = "Replaced with 'registerKotlinJvmCompileTask(taskName, compilerOptions, explicitApiMode)'")
    @NotNull
    TaskProvider<? extends KotlinJvmCompile> registerKotlinJvmCompileTask(@NotNull String taskName, @NotNull String moduleName);

    @NotNull
    TaskProvider<? extends KotlinJvmCompile> registerKotlinJvmCompileTask(@NotNull String taskName, @NotNull KotlinJvmCompilerOptions compilerOptions, @NotNull Provider<ExplicitApiMode> explicitApiMode);
}
