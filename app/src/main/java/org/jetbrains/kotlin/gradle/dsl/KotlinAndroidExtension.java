package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.gradle.api.Action;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.dsl.HasConfigurableKotlinCompilerOptions;
import org.jetbrains.kotlin.gradle.plugin.KotlinTarget;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinAndroidExtension;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinBaseExtension;", "Lorg/jetbrains/kotlin/gradle/dsl/HasConfigurableKotlinCompilerOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinJvmCompilerOptions;", "target", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "getTarget", "()Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinAndroidExtension extends KotlinBaseExtension, HasConfigurableKotlinCompilerOptions<KotlinJvmCompilerOptions> {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        public static void compilerOptions(@NotNull KotlinAndroidExtension kotlinAndroidExtension, @NotNull Function1<? super KotlinJvmCompilerOptions, Unit> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            HasConfigurableKotlinCompilerOptions.DefaultImpls.compilerOptions(kotlinAndroidExtension, configure);
        }

        public static void compilerOptions(@NotNull KotlinAndroidExtension kotlinAndroidExtension, @NotNull Action<KotlinJvmCompilerOptions> configure) {
            Intrinsics.checkNotNullParameter(configure, "configure");
            HasConfigurableKotlinCompilerOptions.DefaultImpls.compilerOptions(kotlinAndroidExtension, configure);
        }
    }

    @NotNull
    KotlinTarget getTarget();
}
