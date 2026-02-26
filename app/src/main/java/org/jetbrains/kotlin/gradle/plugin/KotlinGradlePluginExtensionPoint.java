package org.jetbrains.kotlin.gradle.plugin;

import com.taobao.agoo.control.data.RegisterDO;
import java.util.List;
import kotlin.Metadata;
import org.gradle.api.Project;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00020\u0006H¦\u0002J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinGradlePluginExtensionPoint;", "T", "", "get", "", "project", "Lorg/gradle/api/Project;", RegisterDO.JSON_CMD_REGISTER, "", "extension", "(Lorg/gradle/api/Project;Ljava/lang/Object;)V", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@ExperimentalKotlinGradlePluginApi
/* loaded from: classes6.dex */
public interface KotlinGradlePluginExtensionPoint<T> {
    @NotNull
    List<T> get(@NotNull Project project);

    void register(@NotNull Project project, T extension);
}
