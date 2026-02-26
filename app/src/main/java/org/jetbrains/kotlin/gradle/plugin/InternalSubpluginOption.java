package org.jetbrains.kotlin.gradle.plugin;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/InternalSubpluginOption;", "Lorg/jetbrains/kotlin/gradle/plugin/SubpluginOption;", ExperimentGroupDO.COLUMN_KEY, "", "value", "(Ljava/lang/String;Ljava/lang/String;)V", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public class InternalSubpluginOption extends SubpluginOption {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternalSubpluginOption(@NotNull String key, @NotNull String value) {
        super(key, value);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
