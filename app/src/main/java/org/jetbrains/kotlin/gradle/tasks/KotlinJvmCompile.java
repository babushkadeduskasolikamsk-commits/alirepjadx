package org.jetbrains.kotlin.gradle.tasks;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;
import org.gradle.api.tasks.Optional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.KotlinCompile;
import org.jetbrains.kotlin.gradle.dsl.KotlinCompileKt;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmCompilerOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmOptions;
import org.jetbrains.kotlin.gradle.dsl.jvm.JvmTargetValidationMode;
import org.jetbrains.kotlin.gradle.tasks.KotlinCompilationTask;
import org.jetbrains.kotlin.gradle.tasks.UsesKotlinJavaToolchain;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u001a\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0002j\f\u0012\b\u0012\u00060\u0003j\u0002`\u0004`\u00052\b\u0012\u0004\u0012\u00020\u00070\u00062\u00020\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR$\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\n8gX§\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\r¨\u0006\u0015"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/tasks/KotlinJvmCompile;", "Lorg/jetbrains/kotlin/gradle/tasks/BaseKotlinCompile;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCompile;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmOptionsDeprecated;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCompileDeprecated;", "Lorg/jetbrains/kotlin/gradle/tasks/KotlinCompilationTask;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmCompilerOptions;", "Lorg/jetbrains/kotlin/gradle/tasks/UsesKotlinJavaToolchain;", "jvmTargetValidationMode", "Lorg/gradle/api/provider/Property;", "Lorg/jetbrains/kotlin/gradle/dsl/jvm/JvmTargetValidationMode;", "getJvmTargetValidationMode", "()Lorg/gradle/api/provider/Property;", "moduleName", "", "getModuleName", "parentKotlinOptions", "getParentKotlinOptions$annotations", "()V", "getParentKotlinOptions", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJvmCompile extends BaseKotlinCompile, KotlinCompile<KotlinJvmOptions>, KotlinCompilationTask<KotlinJvmCompilerOptions>, UsesKotlinJavaToolchain {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void compilerOptions(@NotNull KotlinJvmCompile kotlinJvmCompile, @NotNull Function1<? super KotlinJvmCompilerOptions, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            KotlinCompilationTask.DefaultImpls.compilerOptions(kotlinJvmCompile, configure);
        }

        @Internal
        @NotNull
        public static KotlinJavaToolchain getKotlinJavaToolchain(@NotNull KotlinJvmCompile kotlinJvmCompile) {
            return UsesKotlinJavaToolchain.DefaultImpls.getKotlinJavaToolchain(kotlinJvmCompile);
        }

        @Deprecated(message = "Configure compilerOptions directly", replaceWith = @ReplaceWith(expression = "compilerOptions", imports = {}))
        public static /* synthetic */ void getParentKotlinOptions$annotations() {
        }

        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static void kotlinOptions(@NotNull KotlinJvmCompile kotlinJvmCompile, @NotNull Function1<? super KotlinJvmOptions, Unit> fn2) {
            Intrinsics.checkNotNullParameter(fn2, "fn");
            KotlinCompile.DefaultImpls.kotlinOptions(kotlinJvmCompile, fn2);
        }

        public static void compilerOptions(@NotNull KotlinJvmCompile kotlinJvmCompile, @NotNull Action<? super KotlinJvmCompilerOptions> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            KotlinCompilationTask.DefaultImpls.compilerOptions(kotlinJvmCompile, configure);
        }

        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static void kotlinOptions(@NotNull KotlinJvmCompile kotlinJvmCompile, @NotNull Action<? super KotlinJvmOptions> fn2) {
            Intrinsics.checkNotNullParameter(fn2, "fn");
            KotlinCompile.DefaultImpls.kotlinOptions(kotlinJvmCompile, fn2);
        }
    }

    @Input
    @NotNull
    Property<JvmTargetValidationMode> getJvmTargetValidationMode();

    @Override // org.jetbrains.kotlin.gradle.tasks.BaseKotlinCompile
    @Input
    @Optional
    @NotNull
    @Deprecated(message = "Please migrate to compilerOptions.moduleName", replaceWith = @ReplaceWith(expression = "compilerOptions.moduleName", imports = {}))
    Property<String> getModuleName();

    @Internal("Takes part in compiler args.")
    @NotNull
    Property<KotlinJvmOptions> getParentKotlinOptions();
}
