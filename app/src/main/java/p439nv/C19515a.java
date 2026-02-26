package p439nv;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import java.io.ByteArrayOutputStream;
import p197ev.C14301e;
import p344jv.C17550b;

/* renamed from: nv.a */
/* loaded from: classes.dex */
public class C19515a implements InterfaceC19519e {

    /* renamed from: a */
    public final Bitmap.CompressFormat f57360a;

    /* renamed from: b */
    public final int f57361b;

    public C19515a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // p439nv.InterfaceC19519e
    /* renamed from: a */
    public InterfaceC8365s mo62533a(InterfaceC8365s interfaceC8365s, C14301e c14301e) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) interfaceC8365s.get()).compress(this.f57360a, this.f57361b, byteArrayOutputStream);
        interfaceC8365s.mo31592l();
        return new C17550b(byteArrayOutputStream.toByteArray());
    }

    public C19515a(Bitmap.CompressFormat compressFormat, int i11) {
        this.f57360a = compressFormat;
        this.f57361b = i11;
    }
}
