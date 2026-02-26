package kotlinx.datetime.format;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.datetime.internal.format.C18627p;
import kotlinx.datetime.internal.format.C18650u;
import kotlinx.datetime.internal.format.C18652w;
import oa0.C19615a;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class TimeFields {

    /* renamed from: a */
    public static final TimeFields f53901a = new TimeFields();

    /* renamed from: b */
    public static final C18652w f53902b = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$hour$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18572c0) obj).mo59655C();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18572c0) obj).mo59654A((Integer) obj2);
        }
    }), 0, 23, null, null, null, 56, null);

    /* renamed from: c */
    public static final C18652w f53903c = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$minute$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18572c0) obj).mo59665s();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18572c0) obj).mo59666t((Integer) obj2);
        }
    }), 0, 59, null, null, null, 56, null);

    /* renamed from: d */
    public static final C18652w f53904d = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$second$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18572c0) obj).mo59660i();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18572c0) obj).mo59661k((Integer) obj2);
        }
    }), 0, 59, null, 0, null, 40, null);

    /* renamed from: e */
    public static final C18627p f53905e = new C18627p(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$fractionOfSecond$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18572c0) obj).mo59667w();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18572c0) obj).mo59659f((C19615a) obj2);
        }
    }), null, new C19615a(0, 9), null, 10, null);

    /* renamed from: f */
    public static final C18627p f53906f = new C18627p(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$amPm$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18572c0) obj).mo59662n();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18572c0) obj).mo59656a((AmPmMarker) obj2);
        }
    }), null, null, null, 14, null);

    /* renamed from: g */
    public static final C18652w f53907g = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$hourOfAmPm$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18572c0) obj).mo59658d();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18572c0) obj).mo59663o((Integer) obj2);
        }
    }), 1, 12, null, null, null, 56, null);

    /* renamed from: a */
    public final C18627p m59604a() {
        return f53905e;
    }

    /* renamed from: b */
    public final C18652w m59605b() {
        return f53902b;
    }

    /* renamed from: c */
    public final C18652w m59606c() {
        return f53903c;
    }

    /* renamed from: d */
    public final C18652w m59607d() {
        return f53904d;
    }
}
