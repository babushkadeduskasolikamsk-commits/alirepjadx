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
public abstract class UtcOffsetFormatKt {

    /* renamed from: a */
    public static final Lazy f53909a = LazyKt.lazy(new Function0<C18584i0>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C18584i0 invoke() {
            return C18584i0.f54002b.m59781a(new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                    invoke2(eVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.e build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    AbstractC18589l.m59792a(build, new Function1[]{new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET.2.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                            invoke2(eVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.e alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            alternativeParsing.mo59765n("z");
                        }
                    }}, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET.2.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                            invoke2(eVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.e alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59794c(alternativeParsing, "Z", new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET.2.1.2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                                    invoke2(eVar);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull InterfaceC18587k.e optional) {
                                    Intrinsics.checkNotNullParameter(optional, "$this$optional");
                                    InterfaceC18587k.e.a.m59789a(optional, null, 1, null);
                                    AbstractC18589l.m59793b(optional, ':');
                                    InterfaceC18587k.e.a.m59790b(optional, null, 1, null);
                                    AbstractC18589l.m59795d(optional, null, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET.2.1.2.1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                                            invoke2(eVar);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull InterfaceC18587k.e optional2) {
                                            Intrinsics.checkNotNullParameter(optional2, "$this$optional");
                                            AbstractC18589l.m59793b(optional2, ':');
                                            InterfaceC18587k.e.a.m59791c(optional2, null, 1, null);
                                        }
                                    }, 1, null);
                                }
                            });
                        }
                    });
                }
            });
        }
    });

    /* renamed from: b */
    public static final Lazy f53910b = LazyKt.lazy(new Function0<C18584i0>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C18584i0 invoke() {
            return C18584i0.f54002b.m59781a(new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$ISO_OFFSET_BASIC$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                    invoke2(eVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.e build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    AbstractC18589l.m59792a(build, new Function1[]{new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET_BASIC.2.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                            invoke2(eVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.e alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            alternativeParsing.mo59765n("z");
                        }
                    }}, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET_BASIC.2.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                            invoke2(eVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.e alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59794c(alternativeParsing, "Z", new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET_BASIC.2.1.2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                                    invoke2(eVar);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull InterfaceC18587k.e optional) {
                                    Intrinsics.checkNotNullParameter(optional, "$this$optional");
                                    InterfaceC18587k.e.a.m59789a(optional, null, 1, null);
                                    AbstractC18589l.m59795d(optional, null, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET_BASIC.2.1.2.1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                                            invoke2(eVar);
                                            return Unit.INSTANCE;
                                        }

                                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(@NotNull InterfaceC18587k.e optional2) {
                                            Intrinsics.checkNotNullParameter(optional2, "$this$optional");
                                            InterfaceC18587k.e.a.m59790b(optional2, null, 1, null);
                                            AbstractC18589l.m59795d(optional2, null, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt.ISO_OFFSET_BASIC.2.1.2.1.1.1
                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                                                    invoke2(eVar);
                                                    return Unit.INSTANCE;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull InterfaceC18587k.e optional3) {
                                                    Intrinsics.checkNotNullParameter(optional3, "$this$optional");
                                                    InterfaceC18587k.e.a.m59791c(optional3, null, 1, null);
                                                }
                                            }, 1, null);
                                        }
                                    }, 1, null);
                                }
                            });
                        }
                    });
                }
            });
        }
    });

    /* renamed from: c */
    public static final Lazy f53911c = LazyKt.lazy(new Function0<C18584i0>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C18584i0 invoke() {
            return C18584i0.f54002b.m59781a(new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar) {
                    invoke2(eVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.e build) {
                    Intrinsics.checkNotNullParameter(build, "$this$build");
                    InterfaceC18587k.e.a.m59789a(build, null, 1, null);
                    InterfaceC18587k.e.a.m59790b(build, null, 1, null);
                }
            });
        }
    });

    /* renamed from: d */
    public static final C18599t f53912d = new C18599t(null, null, null, null, 15, null);

    /* renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$a */
    public /* synthetic */ class C18563a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f53913a;

        static {
            int[] iArr = new int[WhenToOutput.values().length];
            try {
                iArr[WhenToOutput.NEVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WhenToOutput.IF_NONZERO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WhenToOutput.ALWAYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f53913a = iArr;
        }
    }

    /* renamed from: c */
    public static final C18584i0 m59626c() {
        return (C18584i0) f53911c.getValue();
    }

    /* renamed from: d */
    public static final C18584i0 m59627d() {
        return (C18584i0) f53909a.getValue();
    }

    /* renamed from: e */
    public static final C18584i0 m59628e() {
        return (C18584i0) f53910b.getValue();
    }

    /* renamed from: f */
    public static final void m59629f(InterfaceC18587k.e eVar, boolean z11, final boolean z12, final WhenToOutput outputMinute, final WhenToOutput outputSecond) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(outputMinute, "outputMinute");
        Intrinsics.checkNotNullParameter(outputSecond, "outputSecond");
        if (outputMinute.compareTo(outputSecond) < 0) {
            throw new IllegalArgumentException("Seconds cannot be included without minutes");
        }
        if (z11) {
            AbstractC18589l.m59794c(eVar, "Z", new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar2) {
                    invoke2(eVar2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.e optional) {
                    Intrinsics.checkNotNullParameter(optional, "$this$optional");
                    Function1[] function1Arr = {new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar2) {
                            invoke2(eVar2);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.e alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59793b(alternativeParsing, 'z');
                        }
                    }};
                    final WhenToOutput whenToOutput = outputMinute;
                    final boolean z13 = z12;
                    final WhenToOutput whenToOutput2 = outputSecond;
                    AbstractC18589l.m59792a(optional, function1Arr, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar2) {
                            invoke2(eVar2);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.e alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            UtcOffsetFormatKt.m59630g(alternativeParsing, whenToOutput, z13, whenToOutput2);
                        }
                    });
                }
            });
        } else {
            m59630g(eVar, outputMinute, z12, outputSecond);
        }
    }

    /* renamed from: g */
    public static final void m59630g(InterfaceC18587k.e eVar, WhenToOutput whenToOutput, final boolean z11, final WhenToOutput whenToOutput2) {
        InterfaceC18587k.e.a.m59789a(eVar, null, 1, null);
        m59631h(eVar, whenToOutput, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar2) {
                invoke2(eVar2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC18587k.e outputIfNeeded) {
                Intrinsics.checkNotNullParameter(outputIfNeeded, "$this$outputIfNeeded");
                if (z11) {
                    AbstractC18589l.m59793b(outputIfNeeded, ':');
                }
                InterfaceC18587k.e.a.m59790b(outputIfNeeded, null, 1, null);
                WhenToOutput whenToOutput3 = whenToOutput2;
                final boolean z12 = z11;
                UtcOffsetFormatKt.m59631h(outputIfNeeded, whenToOutput3, new Function1<InterfaceC18587k.e, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.e eVar2) {
                        invoke2(eVar2);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull InterfaceC18587k.e outputIfNeeded2) {
                        Intrinsics.checkNotNullParameter(outputIfNeeded2, "$this$outputIfNeeded");
                        if (z12) {
                            AbstractC18589l.m59793b(outputIfNeeded2, ':');
                        }
                        InterfaceC18587k.e.a.m59791c(outputIfNeeded2, null, 1, null);
                    }
                });
            }
        });
    }

    /* renamed from: h */
    public static final void m59631h(InterfaceC18587k interfaceC18587k, WhenToOutput whenToOutput, final Function1 format) {
        Intrinsics.checkNotNullParameter(interfaceC18587k, "<this>");
        Intrinsics.checkNotNullParameter(whenToOutput, "whenToOutput");
        Intrinsics.checkNotNullParameter(format, "format");
        int i11 = C18563a.f53913a[whenToOutput.ordinal()];
        if (i11 == 2) {
            AbstractC18589l.m59795d(interfaceC18587k, null, new Function1<InterfaceC18587k, Unit>() { // from class: kotlinx.datetime.format.UtcOffsetFormatKt$outputIfNeeded$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k interfaceC18587k2) {
                    invoke2(interfaceC18587k2);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k optional) {
                    Intrinsics.checkNotNullParameter(optional, "$this$optional");
                    format.invoke(optional);
                }
            }, 1, null);
        } else {
            if (i11 != 3) {
                return;
            }
            format.invoke(interfaceC18587k);
        }
    }
}
