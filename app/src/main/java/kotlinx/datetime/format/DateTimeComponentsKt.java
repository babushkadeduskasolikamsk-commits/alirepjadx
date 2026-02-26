package kotlinx.datetime.format;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlinx.datetime.internal.format.C18627p;
import kotlinx.datetime.internal.format.C18650u;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public abstract class DateTimeComponentsKt {

    /* renamed from: a */
    public static final C18627p f53878a = new C18627p(new C18650u(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1
        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
        @Nullable
        public Object get(@Nullable Object obj) {
            return ((C18581h) obj).m59743H();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
        public void set(@Nullable Object obj, @Nullable Object obj2) {
            ((C18581h) obj).m59744I((String) obj2);
        }
    }), null, null, null, 14, null);

    /* renamed from: b */
    public static final C18581h f53879b = new C18581h(null, null, null, null, 15, null);

    /* renamed from: b */
    public static final String m59580b(InterfaceC18585j interfaceC18585j, Function1 block) {
        Intrinsics.checkNotNullParameter(interfaceC18585j, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        DateTimeComponents dateTimeComponents = new DateTimeComponents(null, 1, 0 == true ? 1 : 0);
        block.invoke(dateTimeComponents);
        return interfaceC18585j.mo59632a(dateTimeComponents);
    }

    /* renamed from: c */
    public static final C18627p m59581c() {
        return f53878a;
    }
}
