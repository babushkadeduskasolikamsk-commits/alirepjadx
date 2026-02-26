package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.gradle.api.Task;
import org.gradle.api.tasks.Internal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.KotlinCommonOptions;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u0000*\u000e\b\u0000\u0010\u0001 \u0001*\u00060\u0002j\u0002`\u00032\u00020\u0004J!\u0010\u0005\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0002\b\rH\u0017J\u0018\u0010\u0005\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u000eH\u0017R\u001a\u0010\u0005\u001a\u00028\u00008gX§\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinCompile;", "T", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptionsDeprecated;", "Lorg/gradle/api/Task;", "kotlinOptions", "getKotlinOptions$annotations", "()V", "getKotlinOptions", "()Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptions;", "", "fn", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lorg/gradle/api/Action;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@Deprecated(message = "Replaced with 'KotlinCompilationTask' that exposes the compiler options DSL. More details are here: https://kotl.in/u1r8ln")
@KotlinGradlePluginDsl
/* loaded from: classes6.dex */
public interface KotlinCompile<T extends KotlinCommonOptions> extends Task {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static /* synthetic */ void getKotlinOptions$annotations() {
        }

        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static <T extends KotlinCommonOptions> void kotlinOptions(@NotNull KotlinCompile<? extends T> kotlinCompile, @NotNull Function1<? super T, Unit> fn2) {
            Intrinsics.checkNotNullParameter(fn2, "fn");
            fn2.invoke(kotlinCompile.getKotlinOptions());
        }

        @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
        public static <T extends KotlinCommonOptions> void kotlinOptions(@NotNull KotlinCompile<? extends T> kotlinCompile, @NotNull Action<? super T> fn2) {
            Intrinsics.checkNotNullParameter(fn2, "fn");
            fn2.execute(kotlinCompile.getKotlinOptions());
        }
    }

    @Internal
    @NotNull
    T getKotlinOptions();

    @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
    void kotlinOptions(@NotNull Function1<? super T, Unit> fn2);

    @Deprecated(message = KotlinCompileKt.KOTLIN_OPTIONS_DEPRECATION_MESSAGE)
    void kotlinOptions(@NotNull Action<? super T> fn2);
}
