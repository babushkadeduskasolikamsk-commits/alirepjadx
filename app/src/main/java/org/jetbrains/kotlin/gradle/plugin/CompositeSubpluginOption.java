package org.jetbrains.kotlin.gradle.plugin;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\u0007B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0002\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Lorg/jetbrains/kotlin/gradle/plugin/CompositeSubpluginOption;", "Lorg/jetbrains/kotlin/gradle/plugin/SubpluginOption;", ExperimentGroupDO.COLUMN_KEY, "", "value", "originalOptions", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "lazyValue", "Lkotlin/Lazy;", "(Ljava/lang/String;Lkotlin/Lazy;Ljava/util/List;)V", "getOriginalOptions", "()Ljava/util/List;", "kotlin-gradle-plugin-api_common"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class CompositeSubpluginOption extends SubpluginOption {

    @NotNull
    private final List<SubpluginOption> originalOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CompositeSubpluginOption(@NotNull String key, @NotNull Lazy<String> lazyValue, @NotNull List<? extends SubpluginOption> originalOptions) {
        super(key, lazyValue);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lazyValue, "lazyValue");
        Intrinsics.checkNotNullParameter(originalOptions, "originalOptions");
        this.originalOptions = originalOptions;
    }

    @NotNull
    public final List<SubpluginOption> getOriginalOptions() {
        return this.originalOptions;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeSubpluginOption(@NotNull String key, @NotNull String value, @NotNull List<? extends SubpluginOption> originalOptions) {
        this(key, (Lazy<String>) LazyKt.lazyOf(value), originalOptions);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(originalOptions, "originalOptions");
    }
}
