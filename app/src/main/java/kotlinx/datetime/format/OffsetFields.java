package kotlinx.datetime.format;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.datetime.internal.format.C18650u;
import kotlinx.datetime.internal.format.C18652w;
import kotlinx.datetime.internal.format.InterfaceC18623l;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class OffsetFields {

    /* renamed from: a */
    public static final OffsetFields f53895a = new OffsetFields();

    /* renamed from: b */
    public static final OffsetFields$sign$1 f53896b;

    /* renamed from: c */
    public static final C18652w f53897c;

    /* renamed from: d */
    public static final C18652w f53898d;

    /* renamed from: e */
    public static final C18652w f53899e;

    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.datetime.format.OffsetFields$sign$1, kotlinx.datetime.internal.format.l] */
    static {
        ?? r72 = new InterfaceC18623l() { // from class: kotlinx.datetime.format.OffsetFields$sign$1

            /* renamed from: a */
            public final C18650u f53900a = new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$sign$1$isNegative$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                @Nullable
                public Object get(@Nullable Object obj) {
                    return ((InterfaceC18582h0) obj).isNegative();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(@Nullable Object obj, @Nullable Object obj2) {
                    ((InterfaceC18582h0) obj).mo59747h((Boolean) obj2);
                }
            });

            @Override // kotlinx.datetime.internal.format.InterfaceC18623l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C18650u isNegative() {
                return this.f53900a;
            }

            @Override // kotlinx.datetime.internal.format.InterfaceC18623l
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean mo59601a(InterfaceC18582h0 obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Integer numMo59745b = obj.mo59745b();
                if ((numMo59745b != null ? numMo59745b.intValue() : 0) == 0) {
                    Integer numMo59746g = obj.mo59746g();
                    if ((numMo59746g != null ? numMo59746g.intValue() : 0) == 0) {
                        Integer numMo59751r = obj.mo59751r();
                        if ((numMo59751r != null ? numMo59751r.intValue() : 0) == 0) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
        f53896b = r72;
        f53897c = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$totalHoursAbs$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            @Nullable
            public Object get(@Nullable Object obj) {
                return ((InterfaceC18582h0) obj).mo59745b();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(@Nullable Object obj, @Nullable Object obj2) {
                ((InterfaceC18582h0) obj).mo59749l((Integer) obj2);
            }
        }), 0, 18, null, 0, r72, 8, null);
        f53898d = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$minutesOfHour$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            @Nullable
            public Object get(@Nullable Object obj) {
                return ((InterfaceC18582h0) obj).mo59746g();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(@Nullable Object obj, @Nullable Object obj2) {
                ((InterfaceC18582h0) obj).mo59748j((Integer) obj2);
            }
        }), 0, 59, null, 0, r72, 8, null);
        f53899e = new C18652w(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.OffsetFields$secondsOfMinute$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            @Nullable
            public Object get(@Nullable Object obj) {
                return ((InterfaceC18582h0) obj).mo59751r();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(@Nullable Object obj, @Nullable Object obj2) {
                ((InterfaceC18582h0) obj).mo59750m((Integer) obj2);
            }
        }), 0, 59, null, 0, r72, 8, null);
    }

    /* renamed from: a */
    public final C18652w m59598a() {
        return f53898d;
    }

    /* renamed from: b */
    public final C18652w m59599b() {
        return f53899e;
    }

    /* renamed from: c */
    public final C18652w m59600c() {
        return f53897c;
    }
}
