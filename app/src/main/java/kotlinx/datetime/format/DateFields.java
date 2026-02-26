package kotlinx.datetime.format;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.datetime.internal.format.C18627p;
import kotlinx.datetime.internal.format.C18650u;
import kotlinx.datetime.internal.format.C18652w;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class DateFields {

    /* renamed from: a */
    public static final DateFields f53858a = new DateFields();

    /* renamed from: b */
    public static final C18627p f53859b = new C18627p(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$year$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18579g) obj).mo59734u();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18579g) obj).mo59736x((Integer) obj2);
        }
    }), null, null, null, 14, null);

    /* renamed from: c */
    public static final C18652w f53860c = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$month$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18579g) obj).mo59738z();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18579g) obj).mo59733q((Integer) obj2);
        }
    }), 1, 12, null, null, null, 56, null);

    /* renamed from: d */
    public static final C18652w f53861d = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$dayOfMonth$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18579g) obj).mo59737y();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18579g) obj).mo59735v((Integer) obj2);
        }
    }), 1, 31, null, null, null, 56, null);

    /* renamed from: e */
    public static final C18652w f53862e = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$isoDayOfWeek$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((InterfaceC18579g) obj).mo59732e();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((InterfaceC18579g) obj).mo59731B((Integer) obj2);
        }
    }), 1, 7, null, null, null, 56, null);

    /* renamed from: a */
    public final C18652w m59562a() {
        return f53861d;
    }

    /* renamed from: b */
    public final C18652w m59563b() {
        return f53862e;
    }

    /* renamed from: c */
    public final C18652w m59564c() {
        return f53860c;
    }

    /* renamed from: d */
    public final C18627p m59565d() {
        return f53859b;
    }
}
