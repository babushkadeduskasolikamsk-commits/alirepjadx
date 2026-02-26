package org.jetbrains.kotlin.tooling.core;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.kotlin.tooling.core.Extras;

@Deprecated(message = "Scheduled for removal in Kotlin 2.2")
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0004J$\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH\u0096\u0002¢\u0006\u0002\u0010\nJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m57991d2 = {"Lorg/jetbrains/kotlin/tooling/core/ExtrasReadOnlyProperty;", "T", "", "Lorg/jetbrains/kotlin/tooling/core/ExtrasProperty;", "Lkotlin/properties/ReadOnlyProperty;", "Lorg/jetbrains/kotlin/tooling/core/HasExtras;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Lorg/jetbrains/kotlin/tooling/core/HasExtras;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "notNull", "Lorg/jetbrains/kotlin/tooling/core/NotNullExtrasReadOnlyProperty;", "defaultValue", "(Ljava/lang/Object;)Lorg/jetbrains/kotlin/tooling/core/NotNullExtrasReadOnlyProperty;", "kotlin-tooling-core"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public interface ExtrasReadOnlyProperty<T> extends ExtrasProperty<T>, ReadOnlyProperty<HasExtras, T> {

    /* renamed from: org.jetbrains.kotlin.tooling.core.ExtrasReadOnlyProperty$-CC, reason: invalid class name */
    public abstract /* synthetic */ class CC {
        /* renamed from: b */
        public static Object m64186b(ExtrasReadOnlyProperty extrasReadOnlyProperty, HasExtras thisRef, KProperty property) {
            Intrinsics.checkNotNullParameter(thisRef, "thisRef");
            Intrinsics.checkNotNullParameter(property, "property");
            return thisRef.getExtras().get(extrasReadOnlyProperty.getKey());
        }

        /* renamed from: c */
        public static NotNullExtrasReadOnlyProperty m64187c(ExtrasReadOnlyProperty extrasReadOnlyProperty, Object defaultValue) {
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            return new NotNullExtrasReadOnlyProperty(defaultValue, extrasReadOnlyProperty) { // from class: org.jetbrains.kotlin.tooling.core.ExtrasReadOnlyProperty.notNull.1
                private final Object defaultValue;
                private final Extras.Key key;

                {
                    this.defaultValue = defaultValue;
                    this.key = extrasReadOnlyProperty.getKey();
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadOnlyProperty
                public Object getDefaultValue() {
                    return this.defaultValue;
                }

                @Override // org.jetbrains.kotlin.tooling.core.ExtrasProperty
                public Extras.Key getKey() {
                    return this.key;
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadOnlyProperty, kotlin.properties.ReadOnlyProperty
                public /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
                    return getValue((HasExtras) obj, (KProperty<?>) kProperty);
                }

                @Override // org.jetbrains.kotlin.tooling.core.NotNullExtrasReadOnlyProperty
                public /* synthetic */ Object getValue(HasExtras hasExtras, KProperty kProperty) {
                    return AbstractC19961c.m64202b(this, hasExtras, kProperty);
                }
            };
        }
    }

    /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty);

    @Nullable
    T getValue(@NotNull HasExtras thisRef, @NotNull KProperty<?> property);

    @NotNull
    NotNullExtrasReadOnlyProperty<T> notNull(@NotNull T defaultValue);
}
