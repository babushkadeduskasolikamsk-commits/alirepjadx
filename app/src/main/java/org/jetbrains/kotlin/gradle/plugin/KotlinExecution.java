package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Metadata;
import org.gradle.api.Named;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.plugin.KotlinExecution.ExecutionSource;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003:\u0001\u0007R\u0012\u0010\u0004\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinExecution;", "SourceType", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinExecution$ExecutionSource;", "Lorg/gradle/api/Named;", "executionSource", "getExecutionSource", "()Lorg/jetbrains/kotlin/gradle/plugin/KotlinExecution$ExecutionSource;", "ExecutionSource", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinExecution<SourceType extends ExecutionSource> extends Named {

    @Metadata(m57990d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinExecution$ExecutionSource;", "", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public interface ExecutionSource {
    }

    @NotNull
    SourceType getExecutionSource();
}
