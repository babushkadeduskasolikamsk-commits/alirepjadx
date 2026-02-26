package f30;

import f30.C14411c;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import l30.C18849a;
import l30.C18850b;

/* renamed from: f30.a */
/* loaded from: classes.dex */
public final class C14409a extends AbstractC14419k {

    /* renamed from: a */
    public final C14411c f42646a;

    /* renamed from: b */
    public final C18850b f42647b;

    /* renamed from: c */
    public final Integer f42648c;

    public C14409a(C14411c c14411c, C18850b c18850b, Integer num) {
        this.f42646a = c14411c;
        this.f42647b = c18850b;
        this.f42648c = num;
    }

    /* renamed from: d */
    public static C14409a m50778d(C14411c c14411c, C18850b c18850b, Integer num) throws GeneralSecurityException {
        if (c18850b.m60578b() != 32) {
            throw new GeneralSecurityException("Invalid key size");
        }
        if (c14411c.m50798e() && num == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with format with ID requirement");
        }
        if (c14411c.m50798e() || num == null) {
            return new C14409a(c14411c, c18850b, num);
        }
        throw new GeneralSecurityException("Cannot create key with ID requirement with format without ID requirement");
    }

    @Override // f30.AbstractC14419k
    /* renamed from: b */
    public C18849a mo50779b() {
        if (this.f42646a.m50797d() == C14411c.a.f42655e) {
            return C18849a.m60574a(new byte[0]);
        }
        if (this.f42646a.m50797d() == C14411c.a.f42654d || this.f42646a.m50797d() == C14411c.a.f42653c) {
            return C18849a.m60574a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f42648c.intValue()).array());
        }
        if (this.f42646a.m50797d() == C14411c.a.f42652b) {
            return C18849a.m60574a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f42648c.intValue()).array());
        }
        throw new IllegalStateException("Unknown AesCmacParameters.Variant: " + this.f42646a.m50797d());
    }

    @Override // f30.AbstractC14419k
    /* renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C14411c mo50780c() {
        return this.f42646a;
    }
}
