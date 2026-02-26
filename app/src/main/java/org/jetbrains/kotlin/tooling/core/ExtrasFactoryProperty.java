package org.jetbrains.kotlin.tooling.core;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

@Deprecated(message = "Scheduled for removal in Kotlin 2.2")
@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00010\u0004J\"\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u00052\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0096\u0002¢\u0006\u0002\u0010\u000eJ*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00052\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0012R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ExtrasFactoryProperty;", "T", "", "Lorg/jetbrains/kotlin/tooling/core/ExtrasProperty;", "Lkotlin/properties/ReadWriteProperty;", "Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;", "factory", "Lkotlin/Function0;", "getFactory", "()Lkotlin/jvm/functions/Function0;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "value", "(Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExtrasProperty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtrasProperty.kt\norg/jetbrains/kotlin/tooling/core/ExtrasFactoryProperty\n+ 2 ExtrasUtils.kt\norg/jetbrains/kotlin/tooling/core/ExtrasUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n58#2:182\n1#3:183\n*S KotlinDebug\n*F\n+ 1 ExtrasProperty.kt\norg/jetbrains/kotlin/tooling/core/ExtrasFactoryProperty\n*L\n165#1:182\n165#1:183\n*E\n"})
/* loaded from: classes6.dex */
public interface ExtrasFactoryProperty<T> extends ExtrasProperty<T>, ReadWriteProperty<HasMutableExtras, T> {
    @NotNull
    Function0<T> getFactory();

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty);

    @NotNull
    T getValue(@NotNull HasMutableExtras thisRef, @NotNull KProperty<?> property);

    @Override // kotlin.properties.ReadWriteProperty
    /* bridge */ /* synthetic */ void setValue(HasMutableExtras hasMutableExtras, KProperty kProperty, Object obj);

    /* renamed from: setValue, reason: avoid collision after fix types in other method */
    void setValue2(@NotNull HasMutableExtras thisRef, @NotNull KProperty<?> property, @NotNull T value);
}
