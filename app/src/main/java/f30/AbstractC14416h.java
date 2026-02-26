package f30;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import e30.AbstractC14126b;
import e30.AbstractC14127c;
import e30.AbstractC14133i;
import e30.AbstractC14134j;
import e30.AbstractC14137m;
import e30.AbstractC14140p;
import e30.C14132h;
import e30.C14136l;
import e30.InterfaceC14138n;
import f30.C14411c;
import j30.C17396a;
import j30.C17400c;
import java.security.GeneralSecurityException;
import l30.C18849a;
import l30.C18850b;
import x20.AbstractC22883f;
import x20.C22896s;

/* renamed from: f30.h */
/* loaded from: classes.dex */
public abstract class AbstractC14416h {

    /* renamed from: a */
    public static final C18849a f42657a;

    /* renamed from: b */
    public static final AbstractC14134j f42658b;

    /* renamed from: c */
    public static final AbstractC14133i f42659c;

    /* renamed from: d */
    public static final AbstractC14127c f42660d;

    /* renamed from: e */
    public static final AbstractC14126b f42661e;

    /* renamed from: f30.h$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42662a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f42662a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42662a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42662a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42662a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C18849a c18849aM50062d = AbstractC14140p.m50062d("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f42657a = c18849aM50062d;
        f42658b = AbstractC14134j.m50034a(new AbstractC14134j.b() { // from class: f30.d
        }, C14411c.class, AbstractC14137m.class);
        f42659c = AbstractC14133i.m50031a(new AbstractC14133i.b() { // from class: f30.e
        }, c18849aM50062d, AbstractC14137m.class);
        f42660d = AbstractC14127c.m50005a(new AbstractC14127c.b() { // from class: f30.f
        }, C14409a.class, C14136l.class);
        f42661e = AbstractC14126b.m50000a(new AbstractC14126b.b() { // from class: f30.g
            @Override // e30.AbstractC14126b.b
            /* renamed from: a */
            public final AbstractC22883f mo50004a(InterfaceC14138n interfaceC14138n, C22896s c22896s) {
                return AbstractC14416h.m50800b((C14136l) interfaceC14138n, c22896s);
            }
        }, c18849aM50062d, C14136l.class);
    }

    /* renamed from: b */
    public static C14409a m50800b(C14136l c14136l, C22896s c22896s) throws GeneralSecurityException {
        if (!c14136l.m50043f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            C17396a c17396aM56631P = C17396a.m56631P(c14136l.m50044g(), C11893o.m42790b());
            if (c17396aM56631P.m56634N() == 0) {
                return C14409a.m50778d(m50801c(c17396aM56631P.m56633M(), c14136l.m50042e()), C18850b.m60577a(c17396aM56631P.m56632L().toByteArray(), C22896s.m72548b(c22896s)), c14136l.m50040c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* renamed from: c */
    public static C14411c m50801c(C17400c c17400c, OutputPrefixType outputPrefixType) {
        return C14411c.m50794a(c17400c.m56671K(), m50804f(outputPrefixType));
    }

    /* renamed from: d */
    public static void m50802d() {
        m50803e(C14132h.m50024a());
    }

    /* renamed from: e */
    public static void m50803e(C14132h c14132h) {
        c14132h.m50030g(f42658b);
        c14132h.m50029f(f42659c);
        c14132h.m50028e(f42660d);
        c14132h.m50027d(f42661e);
    }

    /* renamed from: f */
    public static C14411c.a m50804f(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i11 = a.f42662a[outputPrefixType.ordinal()];
        if (i11 == 1) {
            return C14411c.a.f42652b;
        }
        if (i11 == 2) {
            return C14411c.a.f42653c;
        }
        if (i11 == 3) {
            return C14411c.a.f42654d;
        }
        if (i11 == 4) {
            return C14411c.a.f42655e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
