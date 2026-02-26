package org.jetbrains.kotlin.tooling.core;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.HasMutableExtras;
import p315j$.util.Optional;

@Deprecated(message = "Scheduled for removal in Kotlin 2.2")
@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0007J&\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR'\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\r¢\u0006\u0002\b\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/NullableExtrasLazyProperty;", "Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;", "Receiver", "", "T", "Lorg/jetbrains/kotlin/tooling/core/ExtrasProperty;", "j$/util/Optional", "Lkotlin/properties/ReadOnlyProperty;", "thisRef", "Lkotlin/reflect/KProperty;", "property", "getValue", "(Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getFactory", "()Lkotlin/jvm/functions/Function1;", "factory", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExtrasProperty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtrasProperty.kt\norg/jetbrains/kotlin/tooling/core/NullableExtrasLazyProperty\n+ 2 ExtrasUtils.kt\norg/jetbrains/kotlin/tooling/core/ExtrasUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n58#2:182\n1#3:183\n1#3:184\n*S KotlinDebug\n*F\n+ 1 ExtrasProperty.kt\norg/jetbrains/kotlin/tooling/core/NullableExtrasLazyProperty\n*L\n178#1:182\n178#1:183\n*E\n"})
/* loaded from: classes6.dex */
public interface NullableExtrasLazyProperty<Receiver extends HasMutableExtras, T> extends ExtrasProperty<Optional<T>>, ReadOnlyProperty<Receiver, T> {
    @NotNull
    Function1<Receiver, T> getFactory();

    /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty);

    @Nullable
    T getValue(@NotNull Receiver thisRef, @NotNull KProperty<?> property);
}
