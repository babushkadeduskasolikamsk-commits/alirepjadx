package org.jetbrains.kotlin.gradle.tasks;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.Task;
import org.gradle.api.tasks.Nested;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.KotlinCommonCompilerOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinGradlePluginDsl;

@KotlinGradlePluginDsl
@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003J!\u0010\u0004\u001a\u00020\u00072\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\nH\u0016J\u0018\u0010\u0004\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u000bH\u0016R\u0014\u0010\u0004\u001a\u00028\u00008gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/tasks/KotlinCompilationTask;", "CO", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonCompilerOptions;", "Lorg/gradle/api/Task;", "compilerOptions", "getCompilerOptions", "()Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonCompilerOptions;", "", "configure", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lorg/gradle/api/Action;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinCompilationTask<CO extends KotlinCommonCompilerOptions> extends Task {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static <CO extends KotlinCommonCompilerOptions> void compilerOptions(@NotNull KotlinCompilationTask<? extends CO> kotlinCompilationTask, @NotNull Function1<? super CO, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            configure.invoke(kotlinCompilationTask.getCompilerOptions());
        }

        public static <CO extends KotlinCommonCompilerOptions> void compilerOptions(@NotNull KotlinCompilationTask<? extends CO> kotlinCompilationTask, @NotNull Action<? super CO> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            configure.execute(kotlinCompilationTask.getCompilerOptions());
        }
    }

    void compilerOptions(@NotNull Function1<? super CO, Unit> configure);

    void compilerOptions(@NotNull Action<? super CO> configure);

    @Nested
    @NotNull
    CO getCompilerOptions();
}
