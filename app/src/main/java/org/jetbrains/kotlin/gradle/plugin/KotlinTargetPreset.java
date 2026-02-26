package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import org.gradle.api.Named;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.DeprecatedTargetPresetApi;
import org.jetbrains.kotlin.gradle.plugin.KotlinTarget;

@DeprecatedTargetPresetApi
@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H'¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinTargetPreset;", "T", "Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "Lorg/gradle/api/Named;", "createTarget", "name", "", "(Ljava/lang/String;)Lorg/jetbrains/kotlin/gradle/plugin/KotlinTarget;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinTargetPreset<T extends KotlinTarget> extends Named {
    @Deprecated(level = DeprecationLevel.ERROR, message = "The KotlinTargetPreset.createTarget() API is deprecated and will be removed in 2.2.0 releases.")
    @NotNull
    T createTarget(@NotNull String name);
}
