package bc0;

import mtopsdk.mtop.domain.EnvModeEnum;
import nb0.C19418a;

/* renamed from: bc0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3347a implements InterfaceC3348b {

    /* renamed from: a */
    public C19418a f11864a = null;

    /* renamed from: b */
    public EnvModeEnum f11865b = null;

    /* renamed from: bc0.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11866a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f11866a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11866a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11866a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11866a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: g */
    public void mo15113g(C19418a c19418a) {
        this.f11864a = c19418a;
        if (c19418a != null) {
            this.f11865b = c19418a.f56978c;
        }
    }

    /* renamed from: i */
    public String m15114i() {
        C19418a c19418a = this.f11864a;
        return c19418a != null ? c19418a.f56983h : "";
    }

    /* renamed from: j */
    public int m15115j() {
        EnvModeEnum envModeEnum = this.f11865b;
        if (envModeEnum == null) {
            return 0;
        }
        int i11 = a.f11866a[envModeEnum.ordinal()];
        if (i11 != 2) {
            return (i11 == 3 || i11 == 4) ? 2 : 0;
        }
        return 1;
    }

    /* renamed from: k */
    public String m15116k() {
        C19418a c19418a = this.f11864a;
        return c19418a != null ? c19418a.f56976a : "";
    }
}
