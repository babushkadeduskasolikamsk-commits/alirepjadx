package d30;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.crypto.tink.proto.C11817a;
import com.google.crypto.tink.shaded.protobuf.C11893o;
import j30.C17422t;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import k30.AbstractC17665k;
import x20.InterfaceC22889l;

/* renamed from: d30.d */
/* loaded from: classes.dex */
public final class C13964d implements InterfaceC22889l {

    /* renamed from: a */
    public final SharedPreferences f41439a;

    /* renamed from: b */
    public final String f41440b;

    public C13964d(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f41440b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f41439a = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        } else {
            this.f41439a = applicationContext.getSharedPreferences(str2, 0);
        }
    }

    @Override // x20.InterfaceC22889l
    /* renamed from: a */
    public C17422t mo49459a() {
        return C17422t.m56873M(m49460b(), C11893o.m42790b());
    }

    /* renamed from: b */
    public final byte[] m49460b() throws CharConversionException, FileNotFoundException {
        try {
            String string = this.f41439a.getString(this.f41440b, null);
            if (string != null) {
                return AbstractC17665k.m57565a(string);
            }
            throw new FileNotFoundException(String.format("can't read keyset; the pref value %s does not exist", this.f41440b));
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", this.f41440b));
        }
    }

    @Override // x20.InterfaceC22889l
    public C11817a read() {
        return C11817a.m42020R(m49460b(), C11893o.m42790b());
    }
}
