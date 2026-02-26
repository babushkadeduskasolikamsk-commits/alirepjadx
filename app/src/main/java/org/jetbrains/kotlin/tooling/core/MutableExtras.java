package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.Extras;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J#\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H&¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u00020\u00032\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000bH&J#\u0010\f\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000eH&¢\u0006\u0002\u0010\u000fJ,\u0010\u0010\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000e2\u0006\u0010\u0011\u001a\u0002H\u0005H¦\u0002¢\u0006\u0002\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/MutableExtras;", "Lorg/jetbrains/kotlin/tooling/core/Extras;", "clear", "", "put", "T", "entry", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;)Ljava/lang/Object;", "putAll", "from", "", "remove", ExperimentGroupDO.COLUMN_KEY, "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)Ljava/lang/Object;", "set", "value", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface MutableExtras extends Extras {
    @Override // java.util.Collection
    void clear();

    @Nullable
    <T> T put(@NotNull Extras.Entry<T> entry);

    void putAll(@NotNull Iterable<? extends Extras.Entry<?>> from);

    @Nullable
    <T> T remove(@NotNull Extras.Key<T> key);

    @Nullable
    <T> T set(@NotNull Extras.Key<T> key, T value);
}
