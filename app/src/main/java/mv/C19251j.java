package mv;

import android.util.Log;
import com.bumptech.glide.load.AbstractC8311a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;

/* renamed from: mv.j */
/* loaded from: classes.dex */
public class C19251j implements InterfaceC14302f {

    /* renamed from: a */
    public final List f56368a;

    /* renamed from: b */
    public final InterfaceC14302f f56369b;

    /* renamed from: c */
    public final InterfaceC8337b f56370c;

    public C19251j(List list, InterfaceC14302f interfaceC14302f, InterfaceC8337b interfaceC8337b) {
        this.f56368a = list;
        this.f56369b = interfaceC14302f;
        this.f56370c = interfaceC8337b;
    }

    /* renamed from: e */
    public static byte[] m61779e(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            return null;
        }
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(InputStream inputStream, int i11, int i12, C14301e c14301e) throws IOException {
        byte[] bArrM61779e = m61779e(inputStream);
        if (bArrM61779e == null) {
            return null;
        }
        return this.f56369b.mo31647b(ByteBuffer.wrap(bArrM61779e), i11, i12, c14301e);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(InputStream inputStream, C14301e c14301e) {
        return !((Boolean) c14301e.m50448b(AbstractC19250i.f56367b)).booleanValue() && AbstractC8311a.m31350f(this.f56368a, inputStream, this.f56370c) == ImageHeaderParser.ImageType.GIF;
    }
}
