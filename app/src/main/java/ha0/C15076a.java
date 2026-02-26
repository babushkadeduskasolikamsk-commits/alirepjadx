package ha0;

import android.content.res.AssetManager;
import io.michaelrocks.libphonenumber.android.InterfaceC16842b;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: ha0.a */
/* loaded from: classes6.dex */
public class C15076a implements InterfaceC16842b {

    /* renamed from: a */
    public final AssetManager f44633a;

    public C15076a(AssetManager assetManager) {
        this.f44633a = assetManager;
    }

    @Override // io.michaelrocks.libphonenumber.android.InterfaceC16842b
    /* renamed from: a */
    public InputStream mo52007a(String str) {
        try {
            return this.f44633a.open(str.substring(1));
        } catch (IOException unused) {
            return null;
        }
    }
}
