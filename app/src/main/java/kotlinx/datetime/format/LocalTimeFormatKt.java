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
public abstract class LocalTimeFormatKt {

    /* renamed from: a */
    public static final Lazy f53889a = LazyKt.lazy(new Function0<C18602w>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C18602w invoke() {
            return C18602w.f54040b.m59825a(new Function1<InterfaceC18587k.d, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.d dVar) {
                    invoke2(dVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.d build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    InterfaceC18587k.d.a.m59785a(build, null, 1, null);
                    AbstractC18589l.m59793b(build, ':');
                    InterfaceC18587k.d.a.m59786b(build, null, 1, null);
                    AbstractC18589l.m59792a(build, new Function1[]{new Function1<InterfaceC18587k.d, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME.2.1.1
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.d alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.d dVar) {
                            invoke2(dVar);
                            return Unit.INSTANCE;
                        }
                    }}, new Function1<InterfaceC18587k.d, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME.2.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.d dVar) {
                            invoke2(dVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.d alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59793b(alternativeParsing, ':');
                            InterfaceC18587k.d.a.m59787c(alternativeParsing, null, 1, null);
                            AbstractC18589l.m59795d(alternativeParsing, null, new Function1<InterfaceC18587k.d, Unit>() { // from class: kotlinx.datetime.format.LocalTimeFormatKt.ISO_TIME.2.1.2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.d dVar) {
                                    invoke2(dVar);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull InterfaceC18587k.d optional) {
                                    Intrinsics.checkNotNullParameter(optional, "$this$optional");
                                    AbstractC18589l.m59793b(optional, '.');
                                    optional.mo59769s(1, 9);
                                }
                            }, 1, null);
                        }
                    });
                }
            });
        }
    });

    /* renamed from: b */
    public static final C18598s f53890b = new C18598s(null, null, null, null, null, null, 63, null);

    /* renamed from: b */
    public static final C18602w m59594b() {
        return (C18602w) f53889a.getValue();
    }
}
