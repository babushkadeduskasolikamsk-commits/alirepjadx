package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.tooling.core.Extras;

@Metadata(m57990d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0007\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0086\b\u001a\u0006\u0010\u0007\u001a\u00020\u0001\u001a'\u0010\u0007\u001a\u00020\u00012\u001a\u0010\b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t\"\u0006\u0012\u0002\b\u00030\n¢\u0006\u0002\u0010\u000b\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00040\r\"\u0006\b\u0000\u0010\u0004\u0018\u0001H\u0086\b\u001a\u0006\u0010\u000e\u001a\u00020\u000f\u001a'\u0010\u000e\u001a\u00020\u000f2\u001a\u0010\b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t\"\u0006\u0012\u0002\b\u00030\n¢\u0006\u0002\u0010\u0010\u001a;\u0010\u0011\u001a\u0002H\u0004\"\b\b\u0000\u0010\u0004*\u00020\u0012*\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0015H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a7\u0010\u0017\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0015H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0019H\u0086\u0002\u001a\u0019\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\nH\u0086\u0002\u001a\u0014\u0010\u001b\u001a\u00020\u0001*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0019\u001a\u0014\u0010\u001c\u001a\u00020\u000f*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0019\u001a,\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00040\n\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0006\u0010\u001e\u001a\u0002H\u0004H\u0086\u0004¢\u0006\u0002\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, m57991d2 = {"emptyExtras", "Lorg/jetbrains/kotlin/tooling/core/Extras;", "extrasKeyOf", "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "T", "name", "", "extrasOf", "entries", "", "Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "([Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;)Lorg/jetbrains/kotlin/tooling/core/Extras;", "extrasTypeOf", "Lorg/jetbrains/kotlin/tooling/core/Extras$Type;", "mutableExtrasOf", "Lorg/jetbrains/kotlin/tooling/core/MutableExtras;", "([Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;)Lorg/jetbrains/kotlin/tooling/core/MutableExtras;", "getOrPut", "", ExperimentGroupDO.COLUMN_KEY, "defaultValue", "Lkotlin/Function0;", "(Lorg/jetbrains/kotlin/tooling/core/MutableExtras;Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getOrPutNullable", "plus", "", "entry", "toExtras", "toMutableExtras", "withValue", "value", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Ljava/lang/Object;)Lorg/jetbrains/kotlin/tooling/core/Extras$Entry;", "kotlin-tooling-core"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExtrasUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtrasUtils.kt\norg/jetbrains/kotlin/tooling/core/ExtrasUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n44#1:68\n1#2:69\n*S KotlinDebug\n*F\n+ 1 ExtrasUtils.kt\norg/jetbrains/kotlin/tooling/core/ExtrasUtilsKt\n*L\n30#1:68\n*E\n"})
/* loaded from: classes6.dex */
public final class ExtrasUtilsKt {
    @NotNull
    public static final Extras emptyExtras() {
        return EmptyExtras.INSTANCE;
    }

    public static final /* synthetic */ <T> Extras.Key<T> extrasKeyOf(String str) {
        Intrinsics.reifiedOperationMarker(6, "T");
        return new Extras.Key<>(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str);
    }

    public static /* synthetic */ Extras.Key extrasKeyOf$default(String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        Intrinsics.reifiedOperationMarker(6, "T");
        return new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str);
    }

    @NotNull
    public static final Extras extrasOf() {
        return emptyExtras();
    }

    public static final /* synthetic */ <T> Extras.Type<T> extrasTypeOf() {
        Intrinsics.reifiedOperationMarker(6, "T");
        return new Extras.Type<>(TypeUtils.renderReifiedTypeSignatureString(null));
    }

    @NotNull
    public static final <T> T getOrPut(@NotNull MutableExtras mutableExtras, @NotNull Extras.Key<T> key, @NotNull Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(mutableExtras, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        T t11 = (T) mutableExtras.get(key);
        if (t11 != null) {
            return t11;
        }
        T tInvoke = defaultValue.invoke();
        mutableExtras.set(key, tInvoke);
        return tInvoke;
    }

    public static final <T> T getOrPutNullable(@NotNull MutableExtras mutableExtras, @NotNull Extras.Key<T> key, @NotNull Function0<? extends T> defaultValue) {
        Intrinsics.checkNotNullParameter(mutableExtras, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (mutableExtras.contains((Extras.Key<?>) key)) {
            return (T) mutableExtras.get(key);
        }
        T tInvoke = defaultValue.invoke();
        mutableExtras.set(key, tInvoke);
        return tInvoke;
    }

    @NotNull
    public static final MutableExtras mutableExtrasOf() {
        return new MutableExtrasImpl(null, 1, null);
    }

    @NotNull
    public static final Extras plus(@NotNull Extras extras, @NotNull Extras.Entry<?> entry) {
        Intrinsics.checkNotNullParameter(extras, "<this>");
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new ImmutableExtrasImpl(SetsKt.plus(extras.getEntries(), entry));
    }

    @NotNull
    public static final Extras toExtras(@NotNull Iterable<? extends Extras.Entry<?>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return new ImmutableExtrasImpl(iterable);
    }

    @NotNull
    public static final MutableExtras toMutableExtras(@NotNull Iterable<? extends Extras.Entry<?>> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return new MutableExtrasImpl(iterable);
    }

    @NotNull
    public static final <T> Extras.Entry<T> withValue(@NotNull Extras.Key<T> key, T t11) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        return new Extras.Entry<>(key, t11);
    }

    @NotNull
    public static final Extras extrasOf(@NotNull Extras.Entry<?>... entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return entries.length == 0 ? EmptyExtras.INSTANCE : new ImmutableExtrasImpl(entries);
    }

    @NotNull
    public static final MutableExtras mutableExtrasOf(@NotNull Extras.Entry<?>... entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new MutableExtrasImpl(ArraysKt.toList(entries));
    }

    @NotNull
    public static final Extras plus(@NotNull Extras extras, @NotNull Iterable<? extends Extras.Entry<?>> entries) {
        Intrinsics.checkNotNullParameter(extras, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new ImmutableExtrasImpl(SetsKt.plus((Set) extras.getEntries(), (Iterable) entries));
    }
}
