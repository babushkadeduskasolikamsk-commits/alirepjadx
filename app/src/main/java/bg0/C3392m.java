package bg0;

import ag0.InterfaceC0221e;
import hh0.AbstractC15131a;
import ru.mail.libverify.p575j0.C21144a;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p576k.C21148k;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: bg0.m */
/* loaded from: classes6.dex */
public final class C3392m implements InterfaceC0221e {

    /* renamed from: a */
    public final InterfaceC21267y f11945a;

    /* renamed from: bg0.m$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11946a;

        static {
            int[] iArr = new int[C21144a.a.values().length];
            f11946a = iArr;
            try {
                iArr[C21144a.a.UPDATE_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11946a[C21144a.a.PUSH_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11946a[C21144a.a.ATTEMPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3392m(InterfaceC21267y interfaceC21267y) {
        this.f11945a = interfaceC21267y;
    }

    @Override // ag0.InterfaceC0221e
    /* renamed from: a */
    public final C21144a mo717a(AbstractC21146a abstractC21146a) {
        if (abstractC21146a instanceof C3390k) {
            return new C21144a(C21144a.a.UPDATE_SETTINGS, abstractC21146a.mo740C(), this.f11945a.getTimeProvider().mo72843b());
        }
        if (abstractC21146a instanceof C21148k) {
            return new C21144a(C21144a.a.PUSH_STATUS, abstractC21146a.mo740C(), this.f11945a.getTimeProvider().mo72843b());
        }
        if (abstractC21146a instanceof C3380a) {
            return new C21144a(C21144a.a.ATTEMPT, abstractC21146a.mo740C(), this.f11945a.getTimeProvider().mo72843b());
        }
        AbstractC15131a.m52857f("VerifyActionFactoryImpl", abstractC21146a.getClass().getName().concat(" type is not supported"));
        throw new IllegalArgumentException("Request type is not supported");
    }

    @Override // ag0.InterfaceC0221e
    /* renamed from: b */
    public final AbstractC21146a mo718b(C21144a c21144a) {
        C21144a.a aVar = c21144a.type;
        if (aVar == null) {
            throw new IllegalArgumentException("Null type is not supported");
        }
        int i11 = a.f11946a[aVar.ordinal()];
        if (i11 == 1) {
            return new C3390k(this.f11945a, c21144a.m67991a());
        }
        if (i11 == 2) {
            return new C21148k(this.f11945a, c21144a.m67991a());
        }
        if (i11 == 3) {
            return new C3380a(this.f11945a, c21144a.m67991a());
        }
        throw new IllegalArgumentException(c21144a.type + " type is not supported");
    }
}
