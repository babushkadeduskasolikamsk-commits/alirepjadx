package org.jetbrains.kotlin.gradle.tasks;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;
import org.gradle.api.tasks.Optional;
import org.gradle.api.tasks.OutputDirectory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.KotlinCompileKt;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmCompilerOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmOptions;
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078gX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/tasks/KaptGenerateStubs;", "Lorg/jetbrains/kotlin/gradle/tasks/KotlinJvmCompile;", "kaptClasspath", "Lorg/gradle/api/file/ConfigurableFileCollection;", "getKaptClasspath", "()Lorg/gradle/api/file/ConfigurableFileCollection;", "moduleName", "Lorg/gradle/api/provider/Property;", "", "getModuleName", "()Lorg/gradle/api/provider/Property;", "stubsDir", "Lorg/gradle/api/file/DirectoryProperty;", "getStubsDir", "()Lorg/gradle/api/file/DirectoryProperty;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KaptGenerateStubs extends KotlinJvmCompile {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void compilerOptions(@NotNull KaptGenerateStubs kaptGenerateStubs, @NotNull Function1<? super KotlinJvmCompilerOptions, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            KotlinJvmCompile.DefaultImpls.compilerOptions(kaptGenerateStubs, configure);
        }

        @Internal
        @NotNull
        public static KotlinJavaToolchain getKotlinJavaToolchain(@NotNull KaptGenerateStubs kaptGenerateStubs) {
            return KotlinJvmCompile.DefaultImpls.getKotlinJavaToolchain(kaptGenerateStubs);
        }

        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static void kotlinOptions(@NotNull KaptGenerateStubs kaptGenerateStubs, @NotNull Function1<? super KotlinJvmOptions, Unit> fn2) {
            Intrinsics.checkNotNullParameter(fn2, "fn");
            KotlinJvmCompile.DefaultImpls.kotlinOptions(kaptGenerateStubs, fn2);
        }

        public static void compilerOptions(@NotNull KaptGenerateStubs kaptGenerateStubs, @NotNull Action<? super KotlinJvmCompilerOptions> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            KotlinJvmCompile.DefaultImpls.compilerOptions(kaptGenerateStubs, configure);
        }

        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static void kotlinOptions(@NotNull KaptGenerateStubs kaptGenerateStubs, @NotNull Action<? super KotlinJvmOptions> fn2) {
            Intrinsics.checkNotNullParameter(fn2, "fn");
            KotlinJvmCompile.DefaultImpls.kotlinOptions(kaptGenerateStubs, fn2);
        }
    }

    @Internal("Not an input, just passed as kapt args. ")
    @NotNull
    ConfigurableFileCollection getKaptClasspath();

    @Override // org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile, org.jetbrains.kotlin.gradle.tasks.BaseKotlinCompile
    @Input
    @Optional
    @NotNull
    @Deprecated(message = "Please migrate to compilerOptions.moduleName", replaceWith = @ReplaceWith(expression = "compilerOptions.moduleName", imports = {}))
    Property<String> getModuleName();

    @OutputDirectory
    @NotNull
    DirectoryProperty getStubsDir();
}
