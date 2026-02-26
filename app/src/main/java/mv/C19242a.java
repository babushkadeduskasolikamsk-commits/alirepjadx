package mv;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.C8305a;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.AbstractC8311a;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p168dv.C14086b;
import p168dv.C14087c;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import p309iv.C16872e;
import tv.AbstractC21941g;
import tv.AbstractC21946l;

/* renamed from: mv.a */
/* loaded from: classes.dex */
public class C19242a implements InterfaceC14302f {

    /* renamed from: f */
    public static final a f56319f = new a();

    /* renamed from: g */
    public static final b f56320g = new b();

    /* renamed from: a */
    public final Context f56321a;

    /* renamed from: b */
    public final List f56322b;

    /* renamed from: c */
    public final b f56323c;

    /* renamed from: d */
    public final a f56324d;

    /* renamed from: e */
    public final C19243b f56325e;

    /* renamed from: mv.a$a */
    public static class a {
        /* renamed from: a */
        public GifDecoder m61742a(GifDecoder.InterfaceC8304a interfaceC8304a, C14086b c14086b, ByteBuffer byteBuffer, int i11) {
            return new C8305a(interfaceC8304a, c14086b, byteBuffer, i11);
        }
    }

    /* renamed from: mv.a$b */
    public static class b {

        /* renamed from: a */
        public final Queue f56326a = AbstractC21946l.m70061g(0);

        /* renamed from: a */
        public synchronized C14087c m61743a(ByteBuffer byteBuffer) {
            C14087c c14087c;
            try {
                c14087c = (C14087c) this.f56326a.poll();
                if (c14087c == null) {
                    c14087c = new C14087c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return c14087c.m49790p(byteBuffer);
        }

        /* renamed from: b */
        public synchronized void m61744b(C14087c c14087c) {
            c14087c.m49775a();
            this.f56326a.offer(c14087c);
        }
    }

    public C19242a(Context context, List list, InterfaceC8339d interfaceC8339d, InterfaceC8337b interfaceC8337b) {
        this(context, list, interfaceC8339d, interfaceC8337b, f56320g, f56319f);
    }

    /* renamed from: e */
    public static int m61738e(C14086b c14086b, int i11, int i12) {
        int iMin = Math.min(c14086b.m49771a() / i12, c14086b.m49774d() / i11);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            c14086b.m49774d();
            c14086b.m49771a();
        }
        return iMax;
    }

    /* renamed from: c */
    public final C19246e m61739c(ByteBuffer byteBuffer, int i11, int i12, C14087c c14087c, C14301e c14301e) {
        long jM70045b = AbstractC21941g.m70045b();
        try {
            C14086b c14086bM49777c = c14087c.m49777c();
            if (c14086bM49777c.m49772b() > 0 && c14086bM49777c.m49773c() == 0) {
                Bitmap.Config config = c14301e.m50448b(AbstractC19250i.f56366a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                GifDecoder gifDecoderM61742a = this.f56324d.m61742a(this.f56325e, c14086bM49777c, byteBuffer, m61738e(c14086bM49777c, i11, i12));
                gifDecoderM61742a.mo31250d(config);
                gifDecoderM61742a.mo31248b();
                Bitmap bitmapMo31247a = gifDecoderM61742a.mo31247a();
                if (bitmapMo31247a == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        AbstractC21941g.m70044a(jM70045b);
                    }
                    return null;
                }
                C19246e c19246e = new C19246e(new C19244c(this.f56321a, gifDecoderM61742a, C16872e.m55866b(), i11, i12, bitmapMo31247a));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    AbstractC21941g.m70044a(jM70045b);
                }
                return c19246e;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                AbstractC21941g.m70044a(jM70045b);
            }
            return null;
        } finally {
        }
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C19246e mo31647b(ByteBuffer byteBuffer, int i11, int i12, C14301e c14301e) {
        C14087c c14087cM61743a = this.f56323c.m61743a(byteBuffer);
        try {
            return m61739c(byteBuffer, i11, i12, c14087cM61743a, c14301e);
        } finally {
            this.f56323c.m61744b(c14087cM61743a);
        }
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(ByteBuffer byteBuffer, C14301e c14301e) {
        return !((Boolean) c14301e.m50448b(AbstractC19250i.f56367b)).booleanValue() && AbstractC8311a.m31351g(this.f56322b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public C19242a(Context context, List list, InterfaceC8339d interfaceC8339d, InterfaceC8337b interfaceC8337b, b bVar, a aVar) {
        this.f56321a = context.getApplicationContext();
        this.f56322b = list;
        this.f56324d = aVar;
        this.f56325e = new C19243b(interfaceC8339d, interfaceC8337b);
        this.f56323c = bVar;
    }
}
