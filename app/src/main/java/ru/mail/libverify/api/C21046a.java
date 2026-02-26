package ru.mail.libverify.api;

import dg0.C14044i;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.common.Status;

/* renamed from: ru.mail.libverify.api.a */
/* loaded from: classes6.dex */
public final class C21046a implements VerificationApi.PhoneCheckResult {

    /* renamed from: f */
    public static C21046a f62423f;

    /* renamed from: g */
    public static C21046a f62424g;

    /* renamed from: h */
    public static C21046a f62425h;

    /* renamed from: i */
    public static C21046a f62426i;

    /* renamed from: a */
    public final VerificationApi.FailReason f62427a;

    /* renamed from: b */
    public final VerificationApi.PhoneCheckResult.State f62428b;

    /* renamed from: c */
    public final boolean f62429c;

    /* renamed from: d */
    public final String[] f62430d;

    /* renamed from: e */
    public final b f62431e;

    /* renamed from: ru.mail.libverify.api.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62432a;

        static {
            int[] iArr = new int[Status.values().length];
            f62432a = iArr;
            try {
                iArr[Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62432a[Status.UNSUPPORTED_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62432a[Status.INCORRECT_PHONE_NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62432a[Status.PHONE_NUMBER_IN_BLACK_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62432a[Status.PHONE_NUMBER_TYPE_NOT_ALLOWED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62432a[Status.NOT_ENOUGH_DATA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.a$b */
    public static class b implements VerificationApi.PhoneCheckResult.InterfaceC21028a {

        /* renamed from: a */
        public final boolean f62433a;

        /* renamed from: b */
        public final boolean f62434b;

        /* renamed from: c */
        public final Integer[] f62435c;

        /* renamed from: d */
        public final boolean f62436d;

        /* renamed from: e */
        public final Integer f62437e;

        /* renamed from: f */
        public final String f62438f;

        /* renamed from: g */
        public final String f62439g;

        /* renamed from: h */
        public final String f62440h;

        /* renamed from: e */
        public static Integer m67440e(Integer[] numArr, Integer[] numArr2, boolean z11) {
            Integer num = null;
            if (numArr != null && numArr2 != null && numArr.length != 0 && numArr.length == numArr2.length) {
                int i11 = Integer.MAX_VALUE;
                for (int i12 = 0; i12 < numArr.length; i12++) {
                    int iIntValue = z11 ? numArr[i12].intValue() - 1 : numArr[i12].intValue();
                    numArr2[i12] = Integer.valueOf(iIntValue);
                    int iAbs = Math.abs(iIntValue);
                    if (iAbs < i11) {
                        num = numArr2[i12];
                        i11 = iAbs;
                    }
                }
            }
            return num;
        }

        /* renamed from: f */
        public static VerificationApi.PhoneCheckResult.InterfaceC21028a m67441f(VerificationApi.PhoneCheckResult.InterfaceC21028a interfaceC21028a) {
            Integer[] numArr = null;
            if (!(interfaceC21028a instanceof b)) {
                return null;
            }
            b bVar = (b) interfaceC21028a;
            Integer[] numArr2 = bVar.f62435c;
            if (numArr2 != null && numArr2.length != 0) {
                numArr = new Integer[numArr2.length];
            }
            Integer[] numArr3 = numArr;
            Integer numM67440e = m67440e(numArr2, numArr3, true);
            return new b(bVar.f62433a, bVar.f62434b, (numM67440e == null || numM67440e.intValue() != 0) && bVar.f62436d, numM67440e, numArr3, bVar.f62440h);
        }

        @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult.InterfaceC21028a
        /* renamed from: a */
        public final boolean mo67406a() {
            return this.f62434b;
        }

        @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult.InterfaceC21028a
        /* renamed from: b */
        public final boolean mo67407b() {
            return this.f62433a;
        }

        public b(C14044i.b bVar, String str) {
            this.f62433a = bVar.m49665e();
            this.f62434b = bVar.m49664d();
            Integer[] numArrM49663c = bVar.m49663c();
            Integer[] numArr = (numArrM49663c == null || numArrM49663c.length == 0) ? null : new Integer[numArrM49663c.length];
            this.f62435c = numArr;
            this.f62437e = m67440e(bVar.m49663c(), numArr, false);
            this.f62436d = bVar.m49666f();
            this.f62438f = bVar.m49661a();
            this.f62439g = bVar.m49662b();
            this.f62440h = str;
        }

        public b(boolean z11, boolean z12, boolean z13, Integer num, Integer[] numArr, String str) {
            this.f62433a = z11;
            this.f62434b = z12;
            this.f62437e = num;
            this.f62435c = numArr;
            this.f62436d = z13;
            this.f62438f = null;
            this.f62439g = null;
            this.f62440h = str;
        }
    }

    public C21046a(VerificationApi.FailReason failReason, String[] strArr, VerificationApi.PhoneCheckResult.InterfaceC21028a interfaceC21028a, VerificationApi.PhoneCheckResult.State state, boolean z11) {
        this.f62427a = failReason;
        this.f62428b = state;
        this.f62429c = z11;
        this.f62430d = strArr;
        this.f62431e = (b) interfaceC21028a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [ru.mail.libverify.api.VerificationApi$PhoneCheckResult$a] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* renamed from: d */
    public static C21046a m67432d(C14044i c14044i) {
        VerificationApi.PhoneCheckResult.State state;
        String str;
        AbstractC21052c abstractC21052c;
        switch (a.f62432a[c14044i.mo49643j().ordinal()]) {
            case 1:
                state = VerificationApi.PhoneCheckResult.State.VALID;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                state = VerificationApi.PhoneCheckResult.State.INVALID;
                break;
            case 6:
                state = VerificationApi.PhoneCheckResult.State.UNKNOWN;
                break;
            default:
                throw new IllegalArgumentException();
        }
        VerificationApi.PhoneCheckResult.State state2 = state;
        if (c14044i.m49658k() != null) {
            str = c14044i.m49658k().iso_country_code;
            abstractC21052c = null;
        } else {
            str = null;
            abstractC21052c = null;
        }
        AbstractC21052c abstractC21052c2 = abstractC21052c;
        VerificationApi.FailReason failReason = VerificationApi.FailReason.OK;
        AbstractC21052c abstractC21052c3 = abstractC21052c2;
        String[] strArrM49659l = c14044i.m49659l();
        C14044i.b bVarM49660m = c14044i.m49660m();
        ?? bVar = abstractC21052c3;
        if (bVarM49660m != null) {
            bVar = new b(bVarM49660m, str);
        }
        return new C21046a(failReason, strArrM49659l, bVar, state2, false);
    }

    /* renamed from: e */
    public static C21046a m67433e(VerificationApi.PhoneCheckResult phoneCheckResult) {
        VerificationApi.PhoneCheckResult.InterfaceC21028a interfaceC21028aMo67404b = phoneCheckResult.mo67404b();
        if (phoneCheckResult.isValid()) {
            return new C21046a(VerificationApi.FailReason.OK, null, interfaceC21028aMo67404b, phoneCheckResult.getState(), true);
        }
        if (interfaceC21028aMo67404b == null) {
            return null;
        }
        Integer num = ((b) b.m67441f(interfaceC21028aMo67404b)).f62437e;
        return new C21046a(VerificationApi.FailReason.OK, null, b.m67441f(interfaceC21028aMo67404b), (num != null && num.intValue() == 0 && (interfaceC21028aMo67404b.mo67407b() || interfaceC21028aMo67404b.mo67406a())) ? VerificationApi.PhoneCheckResult.State.VALID : phoneCheckResult.getState(), true);
    }

    /* renamed from: f */
    public static VerificationApi.PhoneCheckResult m67434f() {
        if (f62423f == null) {
            f62423f = new C21046a(AbstractC21114z.m67754a(), null, null, VerificationApi.PhoneCheckResult.State.INVALID, false);
        }
        return f62423f;
    }

    /* renamed from: g */
    public static VerificationApi.PhoneCheckResult m67435g() {
        if (f62425h == null) {
            f62425h = new C21046a(AbstractC21114z.m67756c(), null, null, VerificationApi.PhoneCheckResult.State.INVALID, false);
        }
        return f62425h;
    }

    /* renamed from: h */
    public static VerificationApi.PhoneCheckResult m67436h() {
        if (f62424g == null) {
            f62424g = new C21046a(AbstractC21114z.m67754a(), null, null, VerificationApi.PhoneCheckResult.State.INVALID, false);
        }
        return f62424g;
    }

    /* renamed from: i */
    public static VerificationApi.PhoneCheckResult m67437i() {
        if (f62426i == null) {
            f62426i = new C21046a(VerificationApi.FailReason.INCORRECT_PHONE_NUMBER, null, null, VerificationApi.PhoneCheckResult.State.INVALID, true);
        }
        return f62426i;
    }

    @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult
    /* renamed from: a */
    public boolean mo67403a() {
        return this.f62429c;
    }

    @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult
    /* renamed from: b */
    public VerificationApi.PhoneCheckResult.InterfaceC21028a mo67404b() {
        return this.f62431e;
    }

    @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult
    /* renamed from: c */
    public VerificationApi.FailReason mo67405c() {
        return this.f62427a;
    }

    @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult
    public VerificationApi.PhoneCheckResult.State getState() {
        return this.f62428b;
    }

    @Override // ru.mail.libverify.api.VerificationApi.PhoneCheckResult
    public boolean isValid() {
        return this.f62428b == VerificationApi.PhoneCheckResult.State.VALID;
    }

    public String toString() {
        return "PhoneCheckResult{isApproximate=" + this.f62429c + ", state=" + this.f62428b + ", reason=" + this.f62427a + ", extendedInfo=" + this.f62431e + '}';
    }
}
