package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.gradle.dsl.KotlinCommonOptions;

@Metadata(m57990d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\"4\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\f\b\u0000\u0010\u0002*\u00060\u0003j\u0002`\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t*\u001c\u0010\n\u001a\u0004\b\u0000\u0010\u0002\"\b\u0012\u0004\u0012\u0002H\u00020\u000b2\b\u0012\u0004\u0012\u0002H\u00020\u000b*\u001c\u0010\f\u001a\u0004\b\u0000\u0010\u0002\"\b\u0012\u0004\u0012\u0002H\u00020\r2\b\u0012\u0004\u0012\u0002H\u00020\r¨\u0006\u000e"}, m57991d2 = {"runtimeDependencyConfigurationName", "", "T", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonOptionsDeprecated;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilation;", "getRuntimeDependencyConfigurationName$annotations", "(Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilation;)V", "getRuntimeDependencyConfigurationName", "(Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilation;)Ljava/lang/String;", "DeprecatedKotlinCompilationToRunnableFiles", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilationToRunnableFiles;", "DeprecatedKotlinCompilationWithResources", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilationWithResources;", "kotlin-gradle-plugin-api_common"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class KotlinCompilationKt {
    public static /* synthetic */ void DeprecatedKotlinCompilationToRunnableFiles$annotations() {
    }

    public static /* synthetic */ void DeprecatedKotlinCompilationWithResources$annotations() {
    }

    @Nullable
    public static final <T extends KotlinCommonOptions> String getRuntimeDependencyConfigurationName(@NotNull KotlinCompilation<? extends T> kotlinCompilation) {
        Intrinsics.checkNotNullParameter(kotlinCompilation, "<this>");
        KotlinCompilationToRunnableFiles kotlinCompilationToRunnableFiles = kotlinCompilation instanceof KotlinCompilationToRunnableFiles ? (KotlinCompilationToRunnableFiles) kotlinCompilation : null;
        if (kotlinCompilationToRunnableFiles != null) {
            return kotlinCompilationToRunnableFiles.getRuntimeDependencyConfigurationName();
        }
        return null;
    }

    @Deprecated(message = "Scheduled for removal with Kotlin 2.1")
    public static /* synthetic */ void getRuntimeDependencyConfigurationName$annotations(KotlinCompilation kotlinCompilation) {
    }
}
