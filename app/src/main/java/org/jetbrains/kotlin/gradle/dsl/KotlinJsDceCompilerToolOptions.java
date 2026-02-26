package org.jetbrains.kotlin.gradle.dsl;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.jetbrains.annotations.NotNull;

@Deprecated(level = DeprecationLevel.ERROR, message = KotlinJsDceOptionsKt.KOTLIN_JS_DCE_TOOL_DEPRECATION_MESSAGE)
@Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/dsl/KotlinJsDceCompilerToolOptions;", "Lorg/jetbrains/kotlin/gradle/dsl/KotlinCommonCompilerToolOptions;", "devMode", "Lorg/gradle/api/provider/Property;", "", "getDevMode", "()Lorg/gradle/api/provider/Property;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinJsDceCompilerToolOptions extends KotlinCommonCompilerToolOptions {
    @Input
    @NotNull
    Property<Boolean> getDevMode();
}
