package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Metadata;
import org.gradle.api.file.FileCollection;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/ClasspathTestRunSourceSupport;", "", "setExecutionSourceFrom", "", "classpath", "Lorg/gradle/api/file/FileCollection;", "testClassesDirs", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface ClasspathTestRunSourceSupport {
    void setExecutionSourceFrom(@NotNull FileCollection classpath, @NotNull FileCollection testClassesDirs);
}
