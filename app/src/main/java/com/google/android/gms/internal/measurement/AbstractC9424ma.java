package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.measurement.ma */
/* loaded from: classes5.dex */
public abstract class AbstractC9424ma extends AbstractC9339h9 {

    /* renamed from: a */
    public final AbstractC9458oa f29181a;

    /* renamed from: b */
    public AbstractC9458oa f29182b;

    public AbstractC9424ma(AbstractC9458oa abstractC9458oa) {
        this.f29181a = abstractC9458oa;
        if (abstractC9458oa.m35336j()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f29182b = abstractC9458oa.m35338l();
    }

    /* renamed from: m */
    public static void m35204m(Object obj, Object obj2) {
        C9544tb.m35607a().m35608b(obj.getClass()).mo35371c(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9339h9
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ AbstractC9339h9 mo34991h(byte[] bArr, int i11, int i12) throws zzmq {
        C9255ca c9255ca = C9255ca.f28964b;
        C9544tb c9544tb = C9544tb.f29327c;
        m35211u(bArr, 0, i12, C9255ca.f28965c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9339h9
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ AbstractC9339h9 mo34992j(byte[] bArr, int i11, int i12, C9255ca c9255ca) throws zzmq {
        m35211u(bArr, 0, i12, c9255ca);
        return this;
    }

    /* renamed from: n */
    public final void m35205n() {
        if (this.f29182b.m35336j()) {
            return;
        }
        m35206o();
    }

    /* renamed from: o */
    public void m35206o() {
        AbstractC9458oa abstractC9458oaM35338l = this.f29181a.m35338l();
        m35204m(abstractC9458oaM35338l, this.f29182b);
        this.f29182b = abstractC9458oaM35338l;
    }

    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AbstractC9424ma clone() {
        AbstractC9424ma abstractC9424ma = (AbstractC9424ma) this.f29181a.mo34707B(5, null, null);
        abstractC9424ma.f29182b = mo35115B1();
        return abstractC9424ma;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9391kb
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC9458oa mo35115B1() {
        if (!this.f29182b.m35336j()) {
            return this.f29182b;
        }
        this.f29182b.m35340n();
        return this.f29182b;
    }

    /* renamed from: r */
    public final AbstractC9458oa m35209r() {
        AbstractC9458oa abstractC9458oaMo35115B1 = mo35115B1();
        if (abstractC9458oaMo35115B1.m35335i()) {
            return abstractC9458oaMo35115B1;
        }
        throw new zzog(abstractC9458oaMo35115B1);
    }

    /* renamed from: s */
    public final AbstractC9424ma m35210s(AbstractC9458oa abstractC9458oa) {
        if (!this.f29181a.equals(abstractC9458oa)) {
            if (!this.f29182b.m35336j()) {
                m35206o();
            }
            m35204m(this.f29182b, abstractC9458oa);
        }
        return this;
    }

    /* renamed from: u */
    public final AbstractC9424ma m35211u(byte[] bArr, int i11, int i12, C9255ca c9255ca) throws zzmq {
        if (!this.f29182b.m35336j()) {
            m35206o();
        }
        try {
            C9544tb.m35607a().m35608b(this.f29182b.getClass()).mo35375g(this.f29182b, bArr, 0, i12, new C9406l9(c9255ca));
            return this;
        } catch (zzmq e11) {
            throw e11;
        } catch (IOException e12) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzmq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
