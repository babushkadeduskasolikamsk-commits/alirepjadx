package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0004\bf\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001:\u0003\u0012\u0013\u0014J\u0015\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\bH¦\u0002J$\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\bH¦\u0002¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0011H¦\u0002R\u001c\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/Extras;", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "entries", "", "getEntries", "()Ljava/util/Set;", "keys", "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "getKeys", "contains", "", ExperimentGroupDO.COLUMN_KEY, "get", "T", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)Ljava/lang/Object;", "iterator", "", "Entry", "Key", "Type", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface Extras extends Collection<Entry<?>>, KMappedMarker {

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086\u0002J\u000e\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\nJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "T", "Ljava/io/Serializable;", ExperimentGroupDO.COLUMN_KEY, "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "value", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Ljava/lang/Object;)V", "getKey", "()Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Entry<T> implements Serializable {
        private static final long serialVersionUID = 0;

        @NotNull
        private final Key<T> key;
        private final T value;

        public Entry(@NotNull Key<T> key, T t11) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.value = t11;
        }

        @NotNull
        public final Key<T> component1() {
            return this.key;
        }

        public final T component2() {
            return this.value;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(entry.key, this.key) && Intrinsics.areEqual(entry.value, this.value);
        }

        @NotNull
        public final Key<T> getKey() {
            return this.key;
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            T t11 = this.value;
            return iHashCode + (t11 != null ? t11.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.key);
            sb2.append('=');
            sb2.append(this.value);
            return sb2.toString();
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000fB\u000f\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/Extras$Type;", "T", "Ljava/io/Serializable;", "signature", "", "(Ljava/lang/String;)V", "getSignature$kotlin_tooling_core", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Type<T> implements Serializable {
        private static final long serialVersionUID = 0;

        @NotNull
        private final String signature;

        @PublishedApi
        @UnsafeApi(message = "Use 'extrasTypeOf()' instead")
        public Type(@NotNull String signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.signature = signature;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Type) && Intrinsics.areEqual(((Type) other).signature, this.signature);
        }

        @NotNull
        /* renamed from: getSignature$kotlin_tooling_core, reason: from getter */
        public final String getSignature() {
            return this.signature;
        }

        public int hashCode() {
            return this.signature.hashCode() * 31;
        }

        @NotNull
        public String toString() {
            return this.signature;
        }
    }

    boolean contains(@NotNull Key<?> key);

    @Nullable
    <T> T get(@NotNull Key<T> key);

    @NotNull
    Set<Entry<?>> getEntries();

    @NotNull
    Set<Key<?>> getKeys();

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    Iterator<Entry<?>> iterator();

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0015B!\b\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "T", "Ljava/io/Serializable;", "type", "Lorg/jetbrains/kotlin/tooling/core/Extras$Type;", "name", "", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Type;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "stableString", "getStableString", "getType", "()Lorg/jetbrains/kotlin/tooling/core/Extras$Type;", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class Key<T> implements Serializable {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private static final long serialVersionUID = 0;

        @Nullable
        private final String name;

        @NotNull
        private final Type<T> type;

        @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/Extras$Key$Companion;", "", "()V", "serialVersionUID", "", "fromString", "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "stableString", "", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Key<?> fromString(@NotNull String stableString) {
                Intrinsics.checkNotNullParameter(stableString, "stableString");
                int i11 = 2;
                String str = null;
                byte b11 = 0;
                if (!StringsKt.contains$default((CharSequence) stableString, ';', false, 2, (Object) null)) {
                    return new Key<>(new Type(stableString), str, i11, b11 == true ? 1 : 0);
                }
                List listSplit$default = StringsKt.split$default((CharSequence) stableString, new char[]{';'}, false, 2, 2, (Object) null);
                return new Key<>(new Type((String) listSplit$default.get(0)), (String) listSplit$default.get(1));
            }

            private Companion() {
            }
        }

        @PublishedApi
        public Key(@NotNull Type<T> type, @Nullable String str) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.name = str;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.areEqual(this.name, key.name) && Intrinsics.areEqual(this.type, key.type);
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getStableString() {
            if (this.name == null) {
                return this.type.getSignature();
            }
            return this.type.getSignature() + ';' + this.name;
        }

        @NotNull
        public final Type<T> getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.name;
            return ((str != null ? str.hashCode() : 0) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return getStableString();
        }

        public /* synthetic */ Key(Type type, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(type, (i11 & 2) != 0 ? null : str);
        }
    }
}
