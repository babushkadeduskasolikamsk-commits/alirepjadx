package a00;

import android.os.RemoteException;
import android.util.Log;
import d00.AbstractBinderC13918o1;
import d00.AbstractC13910m;
import d00.InterfaceC13921p1;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import q00.BinderC20341b;
import q00.InterfaceC20340a;

/* renamed from: a00.u */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0035u extends AbstractBinderC13918o1 {

    /* renamed from: a */
    public final int f46a;

    public AbstractBinderC0035u(byte[] bArr) {
        AbstractC13910m.m49324a(bArr.length == 25);
        this.f46a = Arrays.hashCode(bArr);
    }

    /* renamed from: D2 */
    public static byte[] m78D2(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: C2 */
    public abstract byte[] mo79C2();

    @Override // d00.InterfaceC13921p1
    /* renamed from: d */
    public final InterfaceC20340a mo80d() {
        return BinderC20341b.m65073D2(mo79C2());
    }

    @Override // d00.InterfaceC13921p1
    /* renamed from: e */
    public final int mo81e() {
        return this.f46a;
    }

    public final boolean equals(Object obj) {
        InterfaceC20340a interfaceC20340aMo80d;
        if (obj != null && (obj instanceof InterfaceC13921p1)) {
            try {
                InterfaceC13921p1 interfaceC13921p1 = (InterfaceC13921p1) obj;
                if (interfaceC13921p1.mo81e() == this.f46a && (interfaceC20340aMo80d = interfaceC13921p1.mo80d()) != null) {
                    return Arrays.equals(mo79C2(), (byte[]) BinderC20341b.m65072C2(interfaceC20340aMo80d));
                }
                return false;
            } catch (RemoteException e11) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e11);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f46a;
    }
}
