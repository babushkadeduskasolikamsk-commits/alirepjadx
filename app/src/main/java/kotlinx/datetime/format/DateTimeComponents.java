package kotlinx.datetime.format;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.datetime.AbstractC18607h;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.format.C18583i;
import kotlinx.datetime.format.InterfaceC18587k;
import kotlinx.datetime.internal.format.C18615d;
import oa0.AbstractC19619e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class DateTimeComponents {

    /* renamed from: a */
    public final C18581h f53865a;

    /* renamed from: b */
    public final C18576e0 f53866b;

    /* renamed from: c */
    public final C18576e0 f53867c;

    /* renamed from: d */
    public final C18576e0 f53868d;

    /* renamed from: e */
    public final C18576e0 f53869e;

    /* renamed from: f */
    public final C18576e0 f53870f;

    /* renamed from: g */
    public final C18576e0 f53871g;

    /* renamed from: h */
    public final C18576e0 f53872h;

    /* renamed from: i */
    public final C18576e0 f53873i;

    /* renamed from: j */
    public final C18576e0 f53874j;

    /* renamed from: l */
    public static final /* synthetic */ KProperty[] f53864l = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "hour", "getHour()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "hourOfAmPm", "getHourOfAmPm()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "minute", "getMinute()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "second", "getSecond()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetHours", "getOffsetHours()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetMinutesOfHour", "getOffsetMinutesOfHour()Ljava/lang/Integer;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetSecondsOfMinute", "getOffsetSecondsOfMinute()Ljava/lang/Integer;", 0))};

    /* renamed from: k */
    public static final C18551a f53863k = new C18551a(null);

    public static final class Formats {

        /* renamed from: a */
        public static final Formats f53875a = new Formats();

        /* renamed from: b */
        public static final InterfaceC18585j f53876b;

        /* renamed from: c */
        public static final InterfaceC18585j f53877c;

        static {
            C18551a c18551a = DateTimeComponents.f53863k;
            f53876b = c18551a.m59578a(new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                    invoke2(cVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.c Format) {
                    Intrinsics.checkNotNullParameter(Format, "$this$Format");
                    Format.mo59760f(LocalDateFormatKt.m59586b());
                    AbstractC18589l.m59792a(Format, new Function1[]{new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59793b(alternativeParsing, 't');
                        }
                    }}, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59793b(alternativeParsing, 'T');
                        }
                    });
                    InterfaceC18587k.d.a.m59785a(Format, null, 1, null);
                    AbstractC18589l.m59793b(Format, ':');
                    InterfaceC18587k.d.a.m59786b(Format, null, 1, null);
                    AbstractC18589l.m59793b(Format, ':');
                    InterfaceC18587k.d.a.m59787c(Format, null, 1, null);
                    AbstractC18589l.m59795d(Format, null, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c optional) {
                            Intrinsics.checkNotNullParameter(optional, "$this$optional");
                            AbstractC18589l.m59793b(optional, '.');
                            optional.mo59769s(1, 9);
                        }
                    }, 1, null);
                    AbstractC18589l.m59792a(Format, new Function1[]{new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.4
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            InterfaceC18587k.e.a.m59789a(alternativeParsing, null, 1, null);
                        }
                    }}, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.5
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            alternativeParsing.mo59763j(UtcOffset.C18533a.f53847a.m59538b());
                        }
                    });
                }
            });
            f53877c = c18551a.m59578a(new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                    invoke2(cVar);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC18587k.c Format) {
                    Intrinsics.checkNotNullParameter(Format, "$this$Format");
                    AbstractC18589l.m59792a(Format, new Function1[]{new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.1
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }
                    }}, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            alternativeParsing.mo59771u(DayOfWeekNames.f53880b.m59584a());
                            alternativeParsing.mo59765n(AVFSCacheConstants.COMMA_SEP);
                        }
                    });
                    Format.mo59773w(Padding.NONE);
                    AbstractC18589l.m59793b(Format, ' ');
                    Format.mo59774x(MonthNames.f53891b.m59597a());
                    AbstractC18589l.m59793b(Format, ' ');
                    InterfaceC18587k.a.C23790a.m59784c(Format, null, 1, null);
                    AbstractC18589l.m59793b(Format, ' ');
                    InterfaceC18587k.d.a.m59785a(Format, null, 1, null);
                    AbstractC18589l.m59793b(Format, ':');
                    InterfaceC18587k.d.a.m59786b(Format, null, 1, null);
                    AbstractC18589l.m59795d(Format, null, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c optional) {
                            Intrinsics.checkNotNullParameter(optional, "$this$optional");
                            AbstractC18589l.m59793b(optional, ':');
                            InterfaceC18587k.d.a.m59787c(optional, null, 1, null);
                        }
                    }, 1, null);
                    Format.mo59765n(" ");
                    AbstractC18589l.m59792a(Format, new Function1[]{new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.4
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            alternativeParsing.mo59765n("UT");
                        }
                    }, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.5
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            alternativeParsing.mo59765n("Z");
                        }
                    }}, new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1.6
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                            invoke2(cVar);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull InterfaceC18587k.c alternativeParsing) {
                            Intrinsics.checkNotNullParameter(alternativeParsing, "$this$alternativeParsing");
                            AbstractC18589l.m59794c(alternativeParsing, "GMT", new Function1<InterfaceC18587k.c, Unit>() { // from class: kotlinx.datetime.format.DateTimeComponents.Formats.RFC_1123.1.6.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18587k.c cVar) {
                                    invoke2(cVar);
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull InterfaceC18587k.c optional) {
                                    Intrinsics.checkNotNullParameter(optional, "$this$optional");
                                    optional.mo59763j(UtcOffset.C18533a.f53847a.m59537a());
                                }
                            });
                        }
                    });
                }
            });
        }

        /* renamed from: a */
        public final InterfaceC18585j m59576a() {
            return f53876b;
        }

        /* renamed from: b */
        public final InterfaceC18585j m59577b() {
            return f53877c;
        }
    }

    /* renamed from: kotlinx.datetime.format.DateTimeComponents$a */
    public static final class C18551a {
        public /* synthetic */ C18551a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC18585j m59578a(Function1 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            C18583i.a aVar = new C18583i.a(new C18615d());
            block.invoke(aVar);
            return new C18583i(aVar.m59756B());
        }

        public C18551a() {
        }
    }

    public DateTimeComponents(C18581h contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.f53865a = contents;
        contents.m59740E();
        final C18596q c18596qM59740E = contents.m59740E();
        this.f53866b = new C18576e0(new MutablePropertyReference0Impl(c18596qM59740E) { // from class: kotlinx.datetime.format.DateTimeComponents$monthNumber$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18596q) this.receiver).mo59738z();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18596q) this.receiver).mo59733q((Integer) obj);
            }
        });
        final C18596q c18596qM59740E2 = contents.m59740E();
        this.f53867c = new C18576e0(new MutablePropertyReference0Impl(c18596qM59740E2) { // from class: kotlinx.datetime.format.DateTimeComponents$dayOfMonth$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18596q) this.receiver).mo59737y();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18596q) this.receiver).mo59735v((Integer) obj);
            }
        });
        final C18598s c18598sM59742G = contents.m59742G();
        this.f53868d = new C18576e0(new MutablePropertyReference0Impl(c18598sM59742G) { // from class: kotlinx.datetime.format.DateTimeComponents$hour$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18598s) this.receiver).mo59655C();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18598s) this.receiver).mo59654A((Integer) obj);
            }
        });
        final C18598s c18598sM59742G2 = contents.m59742G();
        this.f53869e = new C18576e0(new MutablePropertyReference0Impl(c18598sM59742G2) { // from class: kotlinx.datetime.format.DateTimeComponents$hourOfAmPm$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18598s) this.receiver).mo59658d();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18598s) this.receiver).mo59663o((Integer) obj);
            }
        });
        contents.m59742G();
        final C18598s c18598sM59742G3 = contents.m59742G();
        this.f53870f = new C18576e0(new MutablePropertyReference0Impl(c18598sM59742G3) { // from class: kotlinx.datetime.format.DateTimeComponents$minute$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18598s) this.receiver).mo59665s();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18598s) this.receiver).mo59666t((Integer) obj);
            }
        });
        final C18598s c18598sM59742G4 = contents.m59742G();
        this.f53871g = new C18576e0(new MutablePropertyReference0Impl(c18598sM59742G4) { // from class: kotlinx.datetime.format.DateTimeComponents$second$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18598s) this.receiver).mo59660i();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18598s) this.receiver).mo59661k((Integer) obj);
            }
        });
        contents.m59741F();
        final C18599t c18599tM59741F = contents.m59741F();
        this.f53872h = new C18576e0(new MutablePropertyReference0Impl(c18599tM59741F) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetHours$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18599t) this.receiver).mo59745b();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18599t) this.receiver).mo59749l((Integer) obj);
            }
        });
        final C18599t c18599tM59741F2 = contents.m59741F();
        this.f53873i = new C18576e0(new MutablePropertyReference0Impl(c18599tM59741F2) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetMinutesOfHour$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18599t) this.receiver).mo59746g();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18599t) this.receiver).mo59748j((Integer) obj);
            }
        });
        final C18599t c18599tM59741F3 = contents.m59741F();
        this.f53874j = new C18576e0(new MutablePropertyReference0Impl(c18599tM59741F3) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetSecondsOfMinute$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            @Nullable
            public Object get() {
                return ((C18599t) this.receiver).mo59751r();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(@Nullable Object obj) {
                ((C18599t) this.receiver).mo59750m((Integer) obj);
            }
        });
    }

    /* renamed from: a */
    public final C18581h m59566a() {
        return this.f53865a;
    }

    /* renamed from: b */
    public final Integer m59567b() {
        return this.f53865a.m59742G().mo59657c();
    }

    /* renamed from: c */
    public final Integer m59568c() {
        return this.f53865a.m59740E().mo59734u();
    }

    /* renamed from: d */
    public final void m59569d(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        this.f53865a.m59740E().m59797b(localDateTime.m59499b());
        this.f53865a.m59742G().m59803e(localDateTime.m59506m());
    }

    /* renamed from: e */
    public final void m59570e(Instant instant, UtcOffset utcOffset) {
        Intrinsics.checkNotNullParameter(instant, "instant");
        Intrinsics.checkNotNullParameter(utcOffset, "utcOffset");
        m59569d(AbstractC18607h.m59830c(Instant.INSTANCE.m59479b(instant.m59471e() % 315569520000L, instant.m59472i()), utcOffset));
        m59571f(utcOffset);
        Integer numM59568c = m59568c();
        Intrinsics.checkNotNull(numM59568c);
        m59572g(Integer.valueOf(numM59568c.intValue() + ((int) ((instant.m59471e() / 315569520000L) * 10000))));
    }

    /* renamed from: f */
    public final void m59571f(UtcOffset utcOffset) {
        Intrinsics.checkNotNullParameter(utcOffset, "utcOffset");
        this.f53865a.m59741F().m59806c(utcOffset);
    }

    /* renamed from: g */
    public final void m59572g(Integer num) {
        this.f53865a.m59740E().mo59736x(num);
    }

    /* renamed from: h */
    public final Instant m59573h() {
        UtcOffset utcOffsetM59575j = m59575j();
        LocalTime localTimeM59574i = m59574i();
        C18596q c18596qM59796a = this.f53865a.m59740E().copy();
        c18596qM59796a.mo59736x(Integer.valueOf(((Number) LocalDateFormatKt.m59588d(c18596qM59796a.mo59734u(), "year")).intValue() % 10000));
        try {
            Intrinsics.checkNotNull(m59568c());
            long jM62639a = AbstractC19619e.m62639a(AbstractC19619e.m62641c(r4.intValue() / 10000, 315569520000L), ((c18596qM59796a.m59798c().m59492k() * 86400) + localTimeM59574i.m59519k()) - utcOffsetM59575j.m59533a());
            Instant.Companion companion = Instant.INSTANCE;
            if (jM62639a < companion.m59482e().m59471e() || jM62639a > companion.m59481d().m59471e()) {
                throw new DateTimeFormatException("The parsed date is outside the range representable by Instant");
            }
            Integer numM59567b = m59567b();
            return companion.m59479b(jM62639a, numM59567b != null ? numM59567b.intValue() : 0);
        } catch (ArithmeticException e11) {
            throw new DateTimeFormatException("The parsed date is outside the range representable by Instant", e11);
        }
    }

    /* renamed from: i */
    public final LocalTime m59574i() {
        return this.f53865a.m59742G().m59804g();
    }

    /* renamed from: j */
    public final UtcOffset m59575j() {
        return this.f53865a.m59741F().m59807d();
    }

    public /* synthetic */ DateTimeComponents(C18581h c18581h, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            c18581h = new C18581h(null, null, null, null, 15, null);
        }
        this(c18581h);
    }
}
