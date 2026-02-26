package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi;
import org.jetbrains.kotlin.gradle.plugin.KotlinHierarchyBuilder;
import org.jetbrains.kotlin.gradle.plugin.KotlinHierarchyTemplate;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0007H'J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH&J)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0007H'¨\u0006\n"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinHierarchyDsl;", "", "applyHierarchyTemplate", "", "template", "Lkotlin/Function1;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinHierarchyBuilder$Root;", "Lkotlin/ExtensionFunctionType;", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinHierarchyTemplate;", "extension", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinHierarchyDsl {
    @ExperimentalKotlinGradlePluginApi
    void applyHierarchyTemplate(@NotNull Function1<? super KotlinHierarchyBuilder.Root, Unit> template);

    void applyHierarchyTemplate(@NotNull KotlinHierarchyTemplate template);

    @ExperimentalKotlinGradlePluginApi
    void applyHierarchyTemplate(@NotNull KotlinHierarchyTemplate template, @NotNull Function1<? super KotlinHierarchyBuilder.Root, Unit> extension);
}
