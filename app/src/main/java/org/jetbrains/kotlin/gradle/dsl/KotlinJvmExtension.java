package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi;
import org.jetbrains.kotlin.gradle.dsl.HasConfigurableKotlinCompilerOptions;
import org.jetbrains.kotlin.gradle.dsl.KotlinPublishingDsl;
import org.jetbrains.kotlin.gradle.plugin.KotlinPublishing;
import org.jetbrains.kotlin.gradle.plugin.KotlinTarget;

@Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmExtension;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinBaseExtension;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinPublishingDsl;", "Lorg/jetbrains/kotlin/gradle/dsl/HasConfigurableKotlinCompilerOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmCompilerOptions;", "target", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "getTarget", "()Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJvmExtension extends KotlinBaseExtension, KotlinPublishingDsl, HasConfigurableKotlinCompilerOptions<KotlinJvmCompilerOptions> {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void compilerOptions(@NotNull KotlinJvmExtension kotlinJvmExtension, @NotNull Function1<? super KotlinJvmCompilerOptions, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            HasConfigurableKotlinCompilerOptions.DefaultImpls.compilerOptions(kotlinJvmExtension, configure);
        }

        @ExperimentalKotlinGradlePluginApi
        public static void publishing(@NotNull KotlinJvmExtension kotlinJvmExtension, @NotNull Function1<? super KotlinPublishing, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            KotlinPublishingDsl.DefaultImpls.publishing(kotlinJvmExtension, configure);
        }

        public static void compilerOptions(@NotNull KotlinJvmExtension kotlinJvmExtension, @NotNull Action<KotlinJvmCompilerOptions> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            HasConfigurableKotlinCompilerOptions.DefaultImpls.compilerOptions(kotlinJvmExtension, configure);
        }

        @ExperimentalKotlinGradlePluginApi
        public static void publishing(@NotNull KotlinJvmExtension kotlinJvmExtension, @NotNull Action<KotlinPublishing> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            KotlinPublishingDsl.DefaultImpls.publishing(kotlinJvmExtension, configure);
        }
    }

    @NotNull
    KotlinTarget getTarget();
}
