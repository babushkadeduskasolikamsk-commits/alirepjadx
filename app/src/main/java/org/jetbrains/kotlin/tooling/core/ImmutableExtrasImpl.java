package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.Serializable;
import java.util.LinkedHashMap;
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

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0002\u001e\u001fB\u0019\b\u0016\u0012\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0002\u0010\u0006B\u001b\b\u0016\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u0007¢\u0006\u0002\u0010\bB#\b\u0002\u0012\u001a\u0010\u0003\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\t¢\u0006\u0002\u0010\u000bJ$\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\nH\u0096\u0002¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002R\u001e\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ImmutableExtrasImpl;", "Lorg/jetbrains/kotlin/tooling/core/AbstractExtras;", "Ljava/io/Serializable;", "extras", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "(Ljava/lang/Iterable;)V", "", "([Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;)V", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "(Ljava/util/Map;)V", "entries", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "", "getSize", "()I", "get", "T", ExperimentGroupDO.COLUMN_KEY, "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)Ljava/lang/Object;", "isEmpty", "", "writeReplace", "", "Companion", "Surrogate", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExtrasImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtrasImpl.kt\norg/jetbrains/kotlin/tooling/core/ImmutableExtrasImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1208#2,2:151\n1236#2,4:153\n8704#3,2:157\n8964#3,4:159\n1#4:163\n*S KotlinDebug\n*F\n+ 1 ExtrasImpl.kt\norg/jetbrains/kotlin/tooling/core/ImmutableExtrasImpl\n*L\n64#1:151,2\n64#1:153,4\n66#1:157,2\n66#1:159,4\n*E\n"})
/* loaded from: classes6.dex */
public final class ImmutableExtrasImpl extends Extras implements Serializable {
    private static final long serialVersionUID = 0;

    @NotNull
    private final Set<Extras.Entry<?>> entries;

    @NotNull
    private final Map<Extras.Key<?>, Extras.Entry<?>> extras;

    @NotNull
    private final Set<Extras.Key<?>> keys;
    private final int size;

    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u0018\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ImmutableExtrasImpl$Surrogate;", "Ljava/io/Serializable;", "entries", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "(Ljava/util/Set;)V", "readResolve", "", "Companion", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Surrogate implements Serializable {

        @NotNull
        private static final Companion Companion = new Companion(null);
        private static final long serialVersionUID = 0;

        @NotNull
        private final Set<Extras.Entry<?>> entries;

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ImmutableExtrasImpl$Surrogate$Companion;", "", "()V", "serialVersionUID", "", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Surrogate(@NotNull Set<? extends Extras.Entry<?>> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.entries = entries;
        }

        @NotNull
        public final Object readResolve() {
            return new ImmutableExtrasImpl(this.entries);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableExtrasImpl(Map<Extras.Key<?>, ? extends Extras.Entry<?>> map) {
        this.extras = map;
        this.keys = map.keySet();
        this.size = map.size();
        this.entries = CollectionsKt.toSet(map.values());
    }

    private final Object writeReplace() {
        return new Surrogate(getEntries());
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
        return this.entries;
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    @NotNull
    public Set<Extras.Key<?>> getKeys() {
        return this.keys;
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras
    public int getSize() {
        return this.size;
    }

    @Override // org.jetbrains.kotlin.tooling.core.Extras, java.util.Collection
    public boolean isEmpty() {
        return this.extras.isEmpty();
    }

    public ImmutableExtrasImpl(@NotNull Iterable<? extends Extras.Entry<?>> extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(extras, 10)), 16));
        for (Extras.Entry<?> entry : extras) {
            linkedHashMap.put(entry.getKey(), entry);
        }
        this(linkedHashMap);
    }

    public ImmutableExtrasImpl(@NotNull Extras.Entry<?>[] extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(extras.length), 16));
        for (Extras.Entry<?> entry : extras) {
            linkedHashMap.put(entry.getKey(), entry);
        }
        this(linkedHashMap);
    }
}
