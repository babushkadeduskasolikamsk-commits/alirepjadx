package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.tooling.core.Extras;

@Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ExtrasProperty;", "T", "", ExperimentGroupDO.COLUMN_KEY, "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "getKey", "()Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface ExtrasProperty<T> {
    @NotNull
    Extras.Key<T> getKey();
}
