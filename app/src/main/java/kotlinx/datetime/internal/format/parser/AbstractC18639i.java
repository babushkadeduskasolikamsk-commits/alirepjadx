package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: kotlinx.datetime.internal.format.parser.i */
/* loaded from: classes6.dex */
public abstract class AbstractC18639i {

    /* renamed from: a */
    public static final a f54119a = new a(null);

    /* renamed from: kotlinx.datetime.internal.format.parser.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Object m59908a(int i11, Function0 message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return AbstractC18639i.m59907b(new C18638h(i11, message));
        }

        /* renamed from: b */
        public final Object m59909b(int i11) {
            return AbstractC18639i.m59907b(Integer.valueOf(i11));
        }

        public a() {
        }
    }

    /* renamed from: b */
    public static Object m59907b(Object obj) {
        return obj;
    }
}
