package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.Extras;
import p315j$.util.Collection;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001&B\u0019\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0015\u001a\u00020\u0016H\u0016J$\u0010\u0017\u001a\u0004\u0018\u0001H\u0018\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u000eH\u0096\u0002¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J#\u0010\u001d\u001a\u0004\u0018\u0001H\u0018\"\u0004\b\u0000\u0010\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0006H\u0016¢\u0006\u0002\u0010\u001fJ\u001a\u0010 \u001a\u00020\u00162\u0010\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H\u0016J#\u0010\"\u001a\u0004\u0018\u0001H\u0018\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u000eH\u0016¢\u0006\u0002\u0010\u001aJ,\u0010#\u001a\u0004\u0018\u0001H\u0018\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u000e2\u0006\u0010$\u001a\u0002H\u0018H\u0096\u0002¢\u0006\u0002\u0010%R\u001e\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/MutableExtrasImpl;", "Lorg/jetbrains/kotlin/tooling/core/MutableExtras;", "Lorg/jetbrains/kotlin/tooling/core/AbstractExtras;", "Ljava/io/Serializable;", "initialEntries", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "(Ljava/lang/Iterable;)V", "entries", "", "getEntries", "()Ljava/util/Set;", "extras", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "keys", "getKeys", "size", "", "getSize", "()I", "clear", "", "get", "T", ExperimentGroupDO.COLUMN_KEY, "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)Ljava/lang/Object;", "isEmpty", "", "put", "entry", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;)Ljava/lang/Object;", "putAll", "from", "remove", "set", "value", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Ljava/lang/Object;)Ljava/lang/Object;", "Companion", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExtrasImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtrasImpl.kt\norg/jetbrains/kotlin/tooling/core/MutableExtrasImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1236#2,4:151\n1208#2,2:156\n1236#2,4:158\n1#3:155\n*S KotlinDebug\n*F\n+ 1 ExtrasImpl.kt\norg/jetbrains/kotlin/tooling/core/MutableExtrasImpl\n*L\n18#1:151,4\n40#1:156,2\n40#1:158,4\n*E\n"})
/* loaded from: classes6.dex */
public final class MutableExtrasImpl extends Extras implements MutableExtras, Serializable, Collection {
    private static final long serialVersionUID = 0;

    @NotNull
    private final Map<Extras.Key<?>, Extras.Entry<?>> extras;

    public MutableExtrasImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras, java.util.Collection
    public void clear() {
        this.extras.clear();
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    @Nullable
    public <T> T get(@NotNull Extras.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Extras.Entry<?> entry = this.extras.get(key);
        if (entry != null) {
            return (T) entry.getValue();
        }
        return null;
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    @NotNull
    public Set<Extras.Entry<?>> getEntries() {
        return CollectionsKt.toSet(this.extras.values());
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    @NotNull
    public Set<Extras.Key<?>> getKeys() {
        return CollectionsKt.toSet(this.extras.keySet());
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    public int getSize() {
        return this.extras.size();
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras, java.util.Collection
    public boolean isEmpty() {
        return this.extras.isEmpty();
    }

    @Override // org.jetbrains.kotlin.tooling.core.MutableExtras
    @Nullable
    public <T> T put(@NotNull Extras.Entry<T> entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Extras.Entry<?> entryPut = this.extras.put(entry.getKey(), entry);
        if (entryPut != null) {
            return (T) entryPut.getValue();
        }
        return null;
    }

    @Override // org.jetbrains.kotlin.tooling.core.MutableExtras
    public void putAll(@NotNull Iterable<? extends Extras.Entry<?>> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Map<Extras.Key<?>, Extras.Entry<?>> map = this.extras;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(from, 10)), 16));
        for (Extras.Entry<?> entry : from) {
            linkedHashMap.put(entry.getKey(), entry);
        }
        map.putAll(linkedHashMap);
    }

    @Override // org.jetbrains.kotlin.tooling.core.MutableExtras
    @Nullable
    public <T> T remove(@NotNull Extras.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Extras.Entry<?> entryRemove = this.extras.remove(key);
        if (entryRemove != null) {
            return (T) entryRemove.getValue();
        }
        return null;
    }

    @Override // org.jetbrains.kotlin.tooling.core.MutableExtras
    @Nullable
    public <T> T set(@NotNull Extras.Key<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) put(new Extras.Entry<>(key, value));
    }

    public /* synthetic */ MutableExtrasImpl(List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    public MutableExtrasImpl(@NotNull Iterable<? extends Extras.Entry<?>> initialEntries) {
        Intrinsics.checkNotNullParameter(initialEntries, "initialEntries");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Extras.Entry<?> entry : initialEntries) {
            linkedHashMap.put(entry.getKey(), entry);
        }
        this.extras = linkedHashMap;
    }
}
