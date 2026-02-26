package p375kv;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.AbstractC8311a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import p309iv.C16870c;
import tv.AbstractC21935a;
import tv.AbstractC21946l;

/* renamed from: kv.c */
/* loaded from: classes.dex */
public final class C18784c {

    /* renamed from: a */
    public final List f54412a;

    /* renamed from: b */
    public final InterfaceC8337b f54413b;

    /* renamed from: kv.c$a */
    /* loaded from: classes4.dex */
    public static final class a implements InterfaceC8365s {

        /* renamed from: a */
        public final AnimatedImageDrawable f54414a;

        public a(AnimatedImageDrawable animatedImageDrawable) {
            this.f54414a = animatedImageDrawable;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f54414a;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        /* renamed from: b */
        public Class mo31588b() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        public int getSize() {
            return this.f54414a.getIntrinsicWidth() * this.f54414a.getIntrinsicHeight() * AbstractC21946l.m70064j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.InterfaceC8365s
        /* renamed from: l */
        public void mo31592l() {
            this.f54414a.stop();
            this.f54414a.clearAnimationCallbacks();
        }
    }

    /* renamed from: kv.c$b */
    public static final class b implements InterfaceC14302f {

        /* renamed from: a */
        public final C18784c f54415a;

        public b(C18784c c18784c) {
            this.f54415a = c18784c;
        }

        @Override // p197ev.InterfaceC14302f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8365s mo31647b(ByteBuffer byteBuffer, int i11, int i12, C14301e c14301e) {
            return this.f54415a.m60437b(ImageDecoder.createSource(byteBuffer), i11, i12, c14301e);
        }

        @Override // p197ev.InterfaceC14302f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo31646a(ByteBuffer byteBuffer, C14301e c14301e) {
            return this.f54415a.m60439d(byteBuffer);
        }
    }

    /* renamed from: kv.c$c */
    public static final class c implements InterfaceC14302f {

        /* renamed from: a */
        public final C18784c f54416a;

        public c(C18784c c18784c) {
            this.f54416a = c18784c;
        }

        @Override // p197ev.InterfaceC14302f
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8365s mo31647b(InputStream inputStream, int i11, int i12, C14301e c14301e) {
            return this.f54416a.m60437b(ImageDecoder.createSource(AbstractC21935a.m70029b(inputStream)), i11, i12, c14301e);
        }

        @Override // p197ev.InterfaceC14302f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo31646a(InputStream inputStream, C14301e c14301e) {
            return this.f54416a.m60438c(inputStream);
        }
    }

    public C18784c(List list, InterfaceC8337b interfaceC8337b) {
        this.f54412a = list;
        this.f54413b = interfaceC8337b;
    }

    /* renamed from: a */
    public static InterfaceC14302f m60435a(List list, InterfaceC8337b interfaceC8337b) {
        return new b(new C18784c(list, interfaceC8337b));
    }

    /* renamed from: f */
    public static InterfaceC14302f m60436f(List list, InterfaceC8337b interfaceC8337b) {
        return new c(new C18784c(list, interfaceC8337b));
    }

    /* renamed from: b */
    public InterfaceC8365s m60437b(ImageDecoder.Source source, int i11, int i12, C14301e c14301e) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new C16870c(i11, i12, c14301e));
        if (C18782a.m60433a(drawableDecodeDrawable)) {
            return new a(C18783b.m60434a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    /* renamed from: c */
    public boolean m60438c(InputStream inputStream) {
        return m60440e(AbstractC8311a.m31350f(this.f54412a, inputStream, this.f54413b));
    }

    /* renamed from: d */
    public boolean m60439d(ByteBuffer byteBuffer) {
        return m60440e(AbstractC8311a.m31351g(this.f54412a, byteBuffer));
    }

    /* renamed from: e */
    public final boolean m60440e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }
}
