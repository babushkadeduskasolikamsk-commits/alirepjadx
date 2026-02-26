package org.jetbrains.kotlin.gradle.plugin;

import java.io.File;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.FileCollection;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00018&@&X§\u000e¢\u0006\u0012\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/KotlinCompilationOutput;", "", "allOutputs", "Lorg/gradle/api/file/FileCollection;", "getAllOutputs", "()Lorg/gradle/api/file/FileCollection;", "classesDirs", "Lorg/gradle/api/file/ConfigurableFileCollection;", "getClassesDirs", "()Lorg/gradle/api/file/ConfigurableFileCollection;", "resourcesDir", "Ljava/io/File;", "getResourcesDir", "()Ljava/io/File;", "resourcesDirProvider", "getResourcesDirProvider$annotations", "()V", "getResourcesDirProvider", "()Ljava/lang/Object;", "setResourcesDirProvider", "(Ljava/lang/Object;)V", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface KotlinCompilationOutput {

    @Metadata(m57992k = 3, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class DefaultImpls {
        @Deprecated(message = "Changing resource output for Kotlin compilation is deprecated. Please either use 'resourcesDir' to get the resource location or 'KotlinSourceSet.resources' to configure additional resources location for compilation.", replaceWith = @ReplaceWith(expression = "resourcesDir", imports = {}))
        public static /* synthetic */ void getResourcesDirProvider$annotations() {
        }
    }

    @NotNull
    FileCollection getAllOutputs();

    @NotNull
    ConfigurableFileCollection getClassesDirs();

    @NotNull
    File getResourcesDir();

    @NotNull
    Object getResourcesDirProvider();

    void setResourcesDirProvider(@NotNull Object obj);
}
