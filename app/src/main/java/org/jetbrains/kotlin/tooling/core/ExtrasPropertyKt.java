package org.jetbrains.kotlin.tooling.core;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.kotlin.tooling.core.Extras;
import org.jetbrains.kotlin.tooling.core.ExtrasReadOnlyProperty;
import org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty;
import p315j$.util.Optional;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001aL\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0002*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\r\u0010\u000e\u001aP\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u000f\u0010\t\u001a.\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086\b¢\u0006\u0004\b\r\u0010\u0012\u001aX\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0006\b\u0001\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0019\b\b\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\b\u0005H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0013\u001a7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\b\b\u0000\u0010\u0002*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aZ\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\n*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u00032\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0004¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\b\b\u0000\u0010\u0002*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a;\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\b\b\u0000\u0010\u0002*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0007¢\u0006\u0004\b\u001f\u0010\u0017\u001a^\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u00032\u0019\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0004¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b \u0010\u001b\u001a.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0087\b¢\u0006\u0004\b\u001d\u0010!\u001aA\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\"\u001a^\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0002\u0018\u0001*\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u001b\b\b\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0004¢\u0006\u0002\b\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b \u0010#\"+\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0002*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u000e\"4\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\b\b\u0000\u0010\u0002*\u00020\n*\b\u0012\u0004\u0012\u00028\u00000\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006*"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;", "Receiver", "T", "Lorg/jetbrains/kotlin/tooling/core/Extras$Key;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "factory", "Lorg/jetbrains/kotlin/tooling/core/ExtrasLazyProperty;", "lazyProperty", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Lkotlin/jvm/functions/Function1;)Lorg/jetbrains/kotlin/tooling/core/ExtrasLazyProperty;", "", ExperimentGroupDO.COLUMN_KEY, "Lorg/jetbrains/kotlin/tooling/core/ExtrasReadWriteProperty;", "extrasReadWriteProperty", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)Lorg/jetbrains/kotlin/tooling/core/ExtrasReadWriteProperty;", "extrasLazyProperty", "", "name", "(Ljava/lang/String;)Lorg/jetbrains/kotlin/tooling/core/ExtrasReadWriteProperty;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lorg/jetbrains/kotlin/tooling/core/ExtrasLazyProperty;", "Lkotlin/Function0;", "Lorg/jetbrains/kotlin/tooling/core/ExtrasFactoryProperty;", "factoryProperty", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Lkotlin/jvm/functions/Function0;)Lorg/jetbrains/kotlin/tooling/core/ExtrasFactoryProperty;", "j$/util/Optional", "Lorg/jetbrains/kotlin/tooling/core/NullableExtrasLazyProperty;", "nullableLazyProperty", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;Lkotlin/jvm/functions/Function1;)Lorg/jetbrains/kotlin/tooling/core/NullableExtrasLazyProperty;", "Lorg/jetbrains/kotlin/tooling/core/ExtrasReadOnlyProperty;", "extrasReadProperty", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)Lorg/jetbrains/kotlin/tooling/core/ExtrasReadOnlyProperty;", "extrasFactoryProperty", "extrasNullableLazyProperty", "(Ljava/lang/String;)Lorg/jetbrains/kotlin/tooling/core/ExtrasReadOnlyProperty;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lorg/jetbrains/kotlin/tooling/core/ExtrasFactoryProperty;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lorg/jetbrains/kotlin/tooling/core/NullableExtrasLazyProperty;", "getReadWriteProperty", "readWriteProperty", "getReadProperty", "getReadProperty$annotations", "(Lorg/jetbrains/kotlin/tooling/core/Extras$Key;)V", "readProperty", "kotlin-tooling-core"}, m57992k = 2, m57993mv = {1, 5, 1}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nExtrasProperty.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtrasProperty.kt\norg/jetbrains/kotlin/tooling/core/ExtrasPropertyKt\n+ 2 ExtrasUtils.kt\norg/jetbrains/kotlin/tooling/core/ExtrasUtilsKt\n*L\n1#1,181:1\n30#2:182\n44#2:183\n30#2:184\n44#2:185\n30#2:186\n44#2:187\n30#2:188\n44#2:189\n30#2:190\n44#2:191\n30#2:192\n44#2:193\n30#2:194\n44#2:195\n30#2:196\n44#2:197\n30#2:198\n44#2:199\n*S KotlinDebug\n*F\n+ 1 ExtrasProperty.kt\norg/jetbrains/kotlin/tooling/core/ExtrasPropertyKt\n*L\n36#1:182\n36#1:183\n40#1:184\n40#1:185\n40#1:186\n40#1:187\n134#1:188\n134#1:189\n134#1:190\n134#1:191\n140#1:192\n140#1:193\n140#1:194\n140#1:195\n146#1:196\n146#1:197\n146#1:198\n146#1:199\n*E\n"})
/* loaded from: classes6.dex */
public final class ExtrasPropertyKt {
    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    @NotNull
    public static final <T> ExtrasFactoryProperty<T> extrasFactoryProperty(@NotNull Extras.Key<T> key, @NotNull Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new ExtrasFactoryProperty<T>(key, factory) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasPropertyKt.extrasFactoryProperty.1
            private final Function0<T> factory;
            private final Extras.Key<T> key;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.key = key;
                this.factory = factory;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasFactoryProperty
            public Function0<T> getFactory() {
                return this.factory;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
            public Extras.Key<T> getKey() {
                return this.key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasFactoryProperty, kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue((HasMutableExtras) obj, (KProperty<?>) kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasFactoryProperty, kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(HasMutableExtras hasMutableExtras, KProperty kProperty, Object obj) {
                setValue2((HasMutableExtras) hasMutableExtras, (KProperty<?>) kProperty, (KProperty<?>) ((KProperty) obj));
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasFactoryProperty
            public /* synthetic */ Object getValue(HasMutableExtras hasMutableExtras, KProperty kProperty) {
                return AbstractC19959a.m64194b(this, hasMutableExtras, kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasFactoryProperty
            /* renamed from: setValue, reason: avoid collision after fix types in other method */
            public /* synthetic */ void setValue2(HasMutableExtras hasMutableExtras, KProperty kProperty, Object obj) {
                AbstractC19959a.m64196d(this, hasMutableExtras, kProperty, obj);
            }
        };
    }

    public static /* synthetic */ ExtrasFactoryProperty extrasFactoryProperty$default(String str, Function0 factory, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasFactoryProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str), factory);
    }

    @NotNull
    public static final <Receiver extends HasMutableExtras, T> ExtrasLazyProperty<Receiver, T> extrasLazyProperty(@NotNull Extras.Key<T> key, @NotNull Function1<? super Receiver, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (ExtrasLazyProperty<Receiver, T>) new ExtrasLazyProperty<Receiver, T>(key, factory) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasPropertyKt.extrasLazyProperty.1
            private final Function1<Receiver, T> factory;
            private final Extras.Key<T> key;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.key = key;
                this.factory = factory;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasLazyProperty
            public Function1<Receiver, T> getFactory() {
                return this.factory;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
            public Extras.Key<T> getKey() {
                return this.key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasLazyProperty, kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue((C199531<Receiver, T>) obj, (KProperty<?>) kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasLazyProperty, kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Object obj2) {
                setValue((C199531<Receiver, T>) obj, (KProperty<?>) kProperty, (KProperty<?>) ((KProperty) obj2));
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasLazyProperty
            public /* synthetic */ Object getValue(HasMutableExtras hasMutableExtras, KProperty kProperty) {
                return AbstractC19960b.m64198b(this, hasMutableExtras, kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasLazyProperty
            public /* synthetic */ void setValue(HasMutableExtras hasMutableExtras, KProperty kProperty, Object obj) {
                AbstractC19960b.m64200d(this, hasMutableExtras, kProperty, obj);
            }
        };
    }

    public static /* synthetic */ ExtrasLazyProperty extrasLazyProperty$default(String str, Function1 factory, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasLazyProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str), factory);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    @NotNull
    public static final <Receiver extends HasMutableExtras, T> NullableExtrasLazyProperty<Receiver, T> extrasNullableLazyProperty(@NotNull Extras.Key<Optional<T>> key, @NotNull Function1<? super Receiver, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (NullableExtrasLazyProperty<Receiver, T>) new NullableExtrasLazyProperty<Receiver, T>(key, factory) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasPropertyKt.extrasNullableLazyProperty.1
            private final Function1<Receiver, T> factory;
            private final Extras.Key<Optional<T>> key;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.key = key;
                this.factory = factory;
            }

            @Override // org.jetbrains.kotlin.tooling.core.NullableExtrasLazyProperty
            public Function1<Receiver, T> getFactory() {
                return this.factory;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
            public Extras.Key<Optional<T>> getKey() {
                return this.key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.NullableExtrasLazyProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue((C199541<Receiver, T>) obj, (KProperty<?>) kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.NullableExtrasLazyProperty
            public /* synthetic */ Object getValue(HasMutableExtras hasMutableExtras, KProperty kProperty) {
                return AbstractC19963e.m64208b(this, hasMutableExtras, kProperty);
            }
        };
    }

    public static /* synthetic */ NullableExtrasLazyProperty extrasNullableLazyProperty$default(String str, Function1 factory, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(factory, "factory");
        KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasNullableLazyProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(Reflection.typeOf(Optional.class, companion.invariant(null)))), str), factory);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    @NotNull
    public static final <T> ExtrasReadOnlyProperty<T> extrasReadProperty(@NotNull Extras.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new ExtrasReadOnlyProperty<T>(key) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasPropertyKt.extrasReadProperty.1
            private final Extras.Key<T> key;

            {
                this.key = key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
            public Extras.Key<T> getKey() {
                return this.key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadOnlyProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue((HasExtras) obj, (KProperty<?>) kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadOnlyProperty
            public /* synthetic */ NotNullExtrasReadOnlyProperty notNull(Object obj) {
                return ExtrasReadOnlyProperty.CC.m64187c(this, obj);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadOnlyProperty
            public /* synthetic */ Object getValue(HasExtras hasExtras, KProperty kProperty) {
                return ExtrasReadOnlyProperty.CC.m64186b(this, hasExtras, kProperty);
            }
        };
    }

    public static /* synthetic */ ExtrasReadOnlyProperty extrasReadProperty$default(String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasReadProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str));
    }

    @NotNull
    public static final <T> ExtrasReadWriteProperty<T> extrasReadWriteProperty(@NotNull Extras.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new ExtrasReadWriteProperty<T>(key) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasPropertyKt.extrasReadWriteProperty.1
            private final Extras.Key<T> key;

            {
                this.key = key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
            public Extras.Key<T> getKey() {
                return this.key;
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty, kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                return getValue((HasMutableExtras) obj, (KProperty<?>) kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty
            public /* synthetic */ NotNullExtrasReadWriteProperty notNull(Object obj) {
                return ExtrasReadWriteProperty.CC.m64190c(this, obj);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty, kotlin.properties.ReadWriteProperty
            public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Object obj2) {
                setValue((HasMutableExtras) obj, (KProperty<?>) kProperty, (KProperty<?>) ((KProperty) obj2));
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty
            public /* synthetic */ Object getValue(HasMutableExtras hasMutableExtras, KProperty kProperty) {
                return ExtrasReadWriteProperty.CC.m64189b(this, hasMutableExtras, kProperty);
            }

            @Override // org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty
            public /* synthetic */ void setValue(HasMutableExtras hasMutableExtras, KProperty kProperty, Object obj) {
                ExtrasReadWriteProperty.CC.m64192e(this, hasMutableExtras, kProperty, obj);
            }
        };
    }

    public static /* synthetic */ ExtrasReadWriteProperty extrasReadWriteProperty$default(String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasReadWriteProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str));
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    @NotNull
    public static final <T> ExtrasFactoryProperty<T> factoryProperty(@NotNull Extras.Key<T> key, @NotNull Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return extrasFactoryProperty(key, factory);
    }

    @NotNull
    public static final <T> ExtrasReadOnlyProperty<T> getReadProperty(@NotNull Extras.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        return extrasReadProperty(key);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    public static /* synthetic */ void getReadProperty$annotations(Extras.Key key) {
    }

    @NotNull
    public static final <T> ExtrasReadWriteProperty<T> getReadWriteProperty(@NotNull Extras.Key<T> key) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        return extrasReadWriteProperty(key);
    }

    @NotNull
    public static final <Receiver extends HasMutableExtras, T> ExtrasLazyProperty<Receiver, T> lazyProperty(@NotNull Extras.Key<T> key, @NotNull Function1<? super Receiver, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return extrasLazyProperty(key, factory);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    @NotNull
    public static final <Receiver extends HasMutableExtras, T> NullableExtrasLazyProperty<Receiver, T> nullableLazyProperty(@NotNull Extras.Key<Optional<T>> key, @NotNull Function1<? super Receiver, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(key, "<this>");
        Intrinsics.checkNotNullParameter(factory, "factory");
        return extrasNullableLazyProperty(key, factory);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    public static final /* synthetic */ <T> ExtrasFactoryProperty<T> extrasFactoryProperty(String str, Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasFactoryProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str), factory);
    }

    public static final /* synthetic */ <Receiver extends HasMutableExtras, T> ExtrasLazyProperty<Receiver, T> extrasLazyProperty(String str, Function1<? super Receiver, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasLazyProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str), factory);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    public static final /* synthetic */ <Receiver extends HasMutableExtras, T> NullableExtrasLazyProperty<Receiver, T> extrasNullableLazyProperty(String str, Function1<? super Receiver, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasNullableLazyProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(Reflection.typeOf(Optional.class, companion.invariant(null)))), str), factory);
    }

    @Deprecated(message = "Scheduled for removal in Kotlin 2.2")
    public static final /* synthetic */ <T> ExtrasReadOnlyProperty<T> extrasReadProperty(String str) {
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasReadProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str));
    }

    public static final /* synthetic */ <T> ExtrasReadWriteProperty<T> extrasReadWriteProperty(String str) {
        Intrinsics.reifiedOperationMarker(6, "T");
        return extrasReadWriteProperty(new Extras.Key(new Extras.Type(TypeUtils.renderReifiedTypeSignatureString(null)), str));
    }
}
