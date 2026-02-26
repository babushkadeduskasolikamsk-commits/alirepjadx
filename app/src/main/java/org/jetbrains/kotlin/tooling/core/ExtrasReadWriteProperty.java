package org.jetbrains.kotlin.tooling.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.Extras;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0004J$\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0002\u0010\nJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eJ,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ExtrasReadWriteProperty;", "T", "", "Lorg/jetbrains/kotlin/tooling/core/ExtrasProperty;", "Lkotlin/properties/ReadWriteProperty;", "Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "notNull", "Lorg/jetbrains/kotlin/tooling/core/NotNullExtrasReadWriteProperty;", "defaultValue", "(Ljava/lang/Object;)Lorg/jetbrains/kotlin/tooling/core/NotNullExtrasReadWriteProperty;", "setValue", "", "value", "(Lorg/jetbrains/kotlin/tooling/core/HasMutableExtras;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface ExtrasReadWriteProperty<T> extends ExtrasProperty<T>, ReadWriteProperty<HasMutableExtras, T> {

    /* renamed from: org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty$-CC, reason: invalid class name */
    public abstract /* synthetic */ class CC {
        /* renamed from: b */
        public static Object m64189b(ExtrasReadWriteProperty extrasReadWriteProperty, HasMutableExtras thisRef, KProperty property) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            Intrinsics.checkNotNullParameter(property, "property");
            return thisRef.getExtras().get(extrasReadWriteProperty.getKey());
        }

        /* renamed from: c */
        public static NotNullExtrasReadWriteProperty m64190c(ExtrasReadWriteProperty extrasReadWriteProperty, Object defaultValue) {
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            return new NotNullExtrasReadWriteProperty(defaultValue, extrasReadWriteProperty) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasReadWriteProperty.notNull.1
                private final Object defaultValue;
                private final Extras.Key key;

                {
                    this.defaultValue = defaultValue;
                    this.key = extrasReadWriteProperty.getKey();
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadWriteProperty
                public Object getDefaultValue() {
                    return this.defaultValue;
                }

                @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
                public Extras.Key getKey() {
                    return this.key;
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadWriteProperty, kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
                public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                    return getValue((HasMutableExtras) obj, (KProperty<?>) kProperty);
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadWriteProperty, kotlin.properties.ReadWriteProperty
                public /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Object obj2) {
                    setValue((HasMutableExtras) obj, (KProperty<?>) kProperty, (KProperty<?>) ((KProperty) obj2));
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadWriteProperty
                public /* synthetic */ Object getValue(HasMutableExtras hasMutableExtras, KProperty kProperty) {
                    return AbstractC19962d.m64204b(this, hasMutableExtras, kProperty);
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadWriteProperty
                public /* synthetic */ void setValue(HasMutableExtras hasMutableExtras, KProperty kProperty, Object obj) {
                    AbstractC19962d.m64206d(this, hasMutableExtras, kProperty, obj);
                }
            };
        }

        /* renamed from: e */
        public static void m64192e(ExtrasReadWriteProperty extrasReadWriteProperty, HasMutableExtras thisRef, KProperty property, Object obj) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            Intrinsics.checkNotNullParameter(property, "property");
            if (obj != null) {
                thisRef.getExtras().set(extrasReadWriteProperty.getKey(), obj);
            } else {
                thisRef.getExtras().remove((Extras.Key) extrasReadWriteProperty.getKey());
            }
        }
    }

    /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty);

    @Nullable
    T getValue(@NotNull HasMutableExtras thisRef, @NotNull KProperty<?> property);

    @NotNull
    NotNullExtrasReadWriteProperty<T> notNull(@NotNull T defaultValue);

    /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Object obj2);

    void setValue(@NotNull HasMutableExtras thisRef, @NotNull KProperty<?> property, @Nullable T value);
}
