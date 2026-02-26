package kotlinx.datetime.format;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.InterfaceC18587k;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class LocalDateTimeFormatKt {

    /* renamed from: a */
    public static final Lazy f53887a = LazyKt.lazy(new Function0<C18601v>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C18601v invoke() {
            return C18601v.f54037b.m59819a(new Function1<InterfaceC18587k.b, Unit>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.b bVar) {
                    invoke2(bVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.b build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    build.mo59760f(LocalDateFormatKt.m59586b());
                    AbstractC18589l.m59792a(build, new Function1[]{new Function1<InterfaceC18587k.b, Unit>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt.ISO_DATETIME.2.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.b bVar) {
                            invoke2(bVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.b alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59793b(alternativeParsing, 't');
                        }
                    }}, new Function1<InterfaceC18587k.b, Unit>() { // from class: kotlinx.datetime.format.LocalDateTimeFormatKt.ISO_DATETIME.2.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.b bVar) {
                            invoke2(bVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.b alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59793b(alternativeParsing, 'T');
                        }
                    });
                    build.mo59772v(LocalTimeFormatKt.m59594b());
                }
            });
        }
    });

    /* renamed from: b */
    public static final C18597r f53888b = new C18597r(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);

    /* renamed from: b */
    public static final C18601v m59592b() {
        return (C18601v) f53887a.getValue();
    }
}
