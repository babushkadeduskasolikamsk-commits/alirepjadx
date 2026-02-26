package org.jetbrains.kotlin.gradle.plugin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlinx.serialization.gradle.SerializationGradleSubplugin;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/JetBrainsSubpluginArtifact;", "Lorg/jetbrains/kotlin/gradle/plugin/SubpluginArtifact;", "artifactId", "", "(Ljava/lang/String;)V", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class JetBrainsSubpluginArtifact extends SubpluginArtifact {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JetBrainsSubpluginArtifact(@NotNull String artifactId) {
        super(SerializationGradleSubplugin.SERIALIZATION_GROUP_NAME, artifactId, null, 4, null);
        Intrinsics.checkNotNullParameter(artifactId, "artifactId");
    }
}
