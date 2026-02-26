package kotlinx.datetime.format;

/* renamed from: kotlinx.datetime.format.k */
/* loaded from: classes6.dex */
public interface InterfaceC18587k {

    /* renamed from: kotlinx.datetime.format.k$a */
    public interface a extends InterfaceC18587k {

        /* renamed from: kotlinx.datetime.format.k$a$a, reason: collision with other inner class name */
        public static final class C23790a {
            /* renamed from: a */
            public static /* synthetic */ void m59782a(a aVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dayOfMonth");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                aVar.mo59773w(padding);
            }

            /* renamed from: b */
            public static /* synthetic */ void m59783b(a aVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monthNumber");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                aVar.mo59758c(padding);
            }

            /* renamed from: c */
            public static /* synthetic */ void m59784c(a aVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: year");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                aVar.mo59768r(padding);
            }
        }

        /* renamed from: c */
        void mo59758c(Padding padding);

        /* renamed from: f */
        void mo59760f(InterfaceC18585j interfaceC18585j);

        /* renamed from: g */
        void mo59761g(int i11);

        /* renamed from: r */
        void mo59768r(Padding padding);

        /* renamed from: u */
        void mo59771u(DayOfWeekNames dayOfWeekNames);

        /* renamed from: w */
        void mo59773w(Padding padding);

        /* renamed from: x */
        void mo59774x(MonthNames monthNames);
    }

    /* renamed from: kotlinx.datetime.format.k$b */
    public interface b extends a, d {
    }

    /* renamed from: kotlinx.datetime.format.k$c */
    public interface c extends b, e {
        /* renamed from: d */
        void mo59759d();
    }

    /* renamed from: kotlinx.datetime.format.k$d */
    public interface d extends InterfaceC18587k {

        /* renamed from: kotlinx.datetime.format.k$d$a */
        public static final class a {
            /* renamed from: a */
            public static /* synthetic */ void m59785a(d dVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hour");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                dVar.mo59770t(padding);
            }

            /* renamed from: b */
            public static /* synthetic */ void m59786b(d dVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: minute");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                dVar.mo59766o(padding);
            }

            /* renamed from: c */
            public static /* synthetic */ void m59787c(d dVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: second");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                dVar.mo59767p(padding);
            }

            /* renamed from: d */
            public static void m59788d(d dVar, int i11) {
                dVar.mo59769s(i11, i11);
            }
        }

        /* renamed from: l */
        void mo59764l(int i11);

        /* renamed from: o */
        void mo59766o(Padding padding);

        /* renamed from: p */
        void mo59767p(Padding padding);

        /* renamed from: s */
        void mo59769s(int i11, int i12);

        /* renamed from: t */
        void mo59770t(Padding padding);

        /* renamed from: v */
        void mo59772v(InterfaceC18585j interfaceC18585j);
    }

    /* renamed from: kotlinx.datetime.format.k$e */
    public interface e extends InterfaceC18587k {

        /* renamed from: kotlinx.datetime.format.k$e$a */
        public static final class a {
            /* renamed from: a */
            public static /* synthetic */ void m59789a(e eVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetHours");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                eVar.mo59775z(padding);
            }

            /* renamed from: b */
            public static /* synthetic */ void m59790b(e eVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetMinutesOfHour");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                eVar.mo59762h(padding);
            }

            /* renamed from: c */
            public static /* synthetic */ void m59791c(e eVar, Padding padding, int i11, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetSecondsOfMinute");
                }
                if ((i11 & 1) != 0) {
                    padding = Padding.ZERO;
                }
                eVar.mo59755A(padding);
            }
        }

        /* renamed from: A */
        void mo59755A(Padding padding);

        /* renamed from: h */
        void mo59762h(Padding padding);

        /* renamed from: j */
        void mo59763j(InterfaceC18585j interfaceC18585j);

        /* renamed from: z */
        void mo59775z(Padding padding);
    }

    /* renamed from: n */
    void mo59765n(String str);
}
