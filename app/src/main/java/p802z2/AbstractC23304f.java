package p802z2;

import java.util.Locale;

/* renamed from: z2.f */
/* loaded from: classes3.dex */
public abstract class AbstractC23304f {

    /* renamed from: a */
    public static final InterfaceC23303e f69369a = new e(null, false);

    /* renamed from: b */
    public static final InterfaceC23303e f69370b = new e(null, true);

    /* renamed from: c */
    public static final InterfaceC23303e f69371c;

    /* renamed from: d */
    public static final InterfaceC23303e f69372d;

    /* renamed from: e */
    public static final InterfaceC23303e f69373e;

    /* renamed from: f */
    public static final InterfaceC23303e f69374f;

    /* renamed from: z2.f$a */
    public static class a implements c {

        /* renamed from: b */
        public static final a f69375b = new a(true);

        /* renamed from: a */
        public final boolean f69376a;

        public a(boolean z11) {
            this.f69376a = z11;
        }

        @Override // p802z2.AbstractC23304f.c
        /* renamed from: a */
        public int mo73732a(CharSequence charSequence, int i11, int i12) {
            int i13 = i12 + i11;
            boolean z11 = false;
            while (i11 < i13) {
                int iM73730a = AbstractC23304f.m73730a(Character.getDirectionality(charSequence.charAt(i11)));
                if (iM73730a != 0) {
                    if (iM73730a != 1) {
                        continue;
                        i11++;
                    } else if (!this.f69376a) {
                        return 1;
                    }
                } else if (this.f69376a) {
                    return 0;
                }
                z11 = true;
                i11++;
            }
            if (z11) {
                return this.f69376a ? 1 : 0;
            }
            return 2;
        }
    }

    /* renamed from: z2.f$b */
    public static class b implements c {

        /* renamed from: a */
        public static final b f69377a = new b();

        @Override // p802z2.AbstractC23304f.c
        /* renamed from: a */
        public int mo73732a(CharSequence charSequence, int i11, int i12) {
            int i13 = i12 + i11;
            int iM73731b = 2;
            while (i11 < i13 && iM73731b == 2) {
                iM73731b = AbstractC23304f.m73731b(Character.getDirectionality(charSequence.charAt(i11)));
                i11++;
            }
            return iM73731b;
        }
    }

    /* renamed from: z2.f$c */
    public interface c {
        /* renamed from: a */
        int mo73732a(CharSequence charSequence, int i11, int i12);
    }

    /* renamed from: z2.f$d */
    public static abstract class d implements InterfaceC23303e {

        /* renamed from: a */
        public final c f69378a;

        public d(c cVar) {
            this.f69378a = cVar;
        }

        /* renamed from: a */
        public abstract boolean mo73733a();

        /* renamed from: b */
        public final boolean m73734b(CharSequence charSequence, int i11, int i12) {
            int iMo73732a = this.f69378a.mo73732a(charSequence, i11, i12);
            if (iMo73732a == 0) {
                return true;
            }
            if (iMo73732a != 1) {
                return mo73733a();
            }
            return false;
        }

        @Override // p802z2.InterfaceC23303e
        public boolean isRtl(CharSequence charSequence, int i11, int i12) {
            if (charSequence == null || i11 < 0 || i12 < 0 || charSequence.length() - i12 < i11) {
                throw new IllegalArgumentException();
            }
            return this.f69378a == null ? mo73733a() : m73734b(charSequence, i11, i12);
        }
    }

    /* renamed from: z2.f$e */
    public static class e extends d {

        /* renamed from: b */
        public final boolean f69379b;

        public e(c cVar, boolean z11) {
            super(cVar);
            this.f69379b = z11;
        }

        @Override // p802z2.AbstractC23304f.d
        /* renamed from: a */
        public boolean mo73733a() {
            return this.f69379b;
        }
    }

    /* renamed from: z2.f$f */
    public static class f extends d {

        /* renamed from: b */
        public static final f f69380b = new f();

        public f() {
            super(null);
        }

        @Override // p802z2.AbstractC23304f.d
        /* renamed from: a */
        public boolean mo73733a() {
            return AbstractC23305g.m73735a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f69377a;
        f69371c = new e(bVar, false);
        f69372d = new e(bVar, true);
        f69373e = new e(a.f69375b, false);
        f69374f = f.f69380b;
    }

    /* renamed from: a */
    public static int m73730a(int i11) {
        if (i11 != 0) {
            return (i11 == 1 || i11 == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    public static int m73731b(int i11) {
        if (i11 != 0) {
            if (i11 == 1 || i11 == 2) {
                return 0;
            }
            switch (i11) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
