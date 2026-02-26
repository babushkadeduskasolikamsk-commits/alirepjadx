package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Metadata;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonCompilerToolOptions;", "", "allWarningsAsErrors", "Lorg/gradle/api/provider/Property;", "", "getAllWarningsAsErrors", "()Lorg/gradle/api/provider/Property;", "extraWarnings", "getExtraWarnings", "freeCompilerArgs", "Lorg/gradle/api/provider/ListProperty;", "", "getFreeCompilerArgs", "()Lorg/gradle/api/provider/ListProperty;", "suppressWarnings", "getSuppressWarnings", "verbose", "getVerbose", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinCommonCompilerToolOptions {
    @Input
    @NotNull
    Property<Boolean> getAllWarningsAsErrors();

    @Input
    @NotNull
    Property<Boolean> getExtraWarnings();

    @Input
    @NotNull
    ListProperty<String> getFreeCompilerArgs();

    @Internal
    @NotNull
    Property<Boolean> getSuppressWarnings();

    @Internal
    @NotNull
    Property<Boolean> getVerbose();
}
