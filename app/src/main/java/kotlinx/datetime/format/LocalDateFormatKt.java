package kotlinx.datetime.format;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.internal.format.C18616e;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class LocalDateFormatKt {

    /* renamed from: a */
    public static final Lazy f53884a = LazyKt.lazy(new Function0<InterfaceC18585j>() { // from class: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InterfaceC18585j invoke() {
            return C18600u.f54034b.m59813a(new Function1<InterfaceC18587k.a, Unit>() { // from class: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.a aVar) {
                    invoke2(aVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.a build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    InterfaceC18587k.a.C23790a.m59784c(build, null, 1, null);
                    AbstractC18589l.m59793b(build, '-');
                    InterfaceC18587k.a.C23790a.m59783b(build, null, 1, null);
                    AbstractC18589l.m59793b(build, '-');
                    InterfaceC18587k.a.C23790a.m59782a(build, null, 1, null);
                }
            });
        }
    });

    /* renamed from: b */
    public static final Lazy f53885b = LazyKt.lazy(new Function0<InterfaceC18585j>() { // from class: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InterfaceC18585j invoke() {
            return C18600u.f54034b.m59813a(new Function1<InterfaceC18587k.a, Unit>() { // from class: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.a aVar) {
                    invoke2(aVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.a build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    InterfaceC18587k.a.C23790a.m59784c(build, null, 1, null);
                    InterfaceC18587k.a.C23790a.m59783b(build, null, 1, null);
                    InterfaceC18587k.a.C23790a.m59782a(build, null, 1, null);
                }
            });
        }
    });

    /* renamed from: c */
    public static final C18596q f53886c = new C18596q(null, null, null, null, 15, null);

    /* renamed from: b */
    public static final InterfaceC18585j m59586b() {
        return (InterfaceC18585j) f53884a.getValue();
    }

    /* renamed from: c */
    public static final InterfaceC18585j m59587c() {
        return (InterfaceC18585j) f53885b.getValue();
    }

    /* renamed from: d */
    public static final Object m59588d(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj != null) {
            return obj;
        }
        throw new DateTimeFormatException("Can not create a " + name + " from the given input: the field " + name + " is missing");
    }

    /* renamed from: e */
    public static final void m59589e(InterfaceC18587k.a aVar, Padding padding) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(padding, "padding");
        if (aVar instanceof InterfaceC18571c) {
            ((InterfaceC18571c) aVar).mo59646y(new C18616e(new C18592m0(padding, true)));
        }
    }

    /* renamed from: f */
    public static final void m59590f(InterfaceC18587k.a aVar, int i11) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar instanceof InterfaceC18571c) {
            ((InterfaceC18571c) aVar).mo59646y(new C18616e(new C18568a0(i11, true)));
        }
    }
}
