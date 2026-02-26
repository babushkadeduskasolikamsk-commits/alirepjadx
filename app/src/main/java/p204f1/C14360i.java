package p204f1;

import android.graphics.Bitmap;
import android.os.Build;
import android.taobao.windvane.jsbridge.api.BlowSensor;
import androidx.camera.core.impl.utils.C1107f;
import java.io.ByteArrayOutputStream;
import p315j$.util.Objects;
import p420n1.AbstractC19334y;
import p420n1.InterfaceC19333x;

/* renamed from: f1.i */
/* loaded from: classes3.dex */
public class C14360i implements InterfaceC19333x {

    /* renamed from: f1.i$a */
    public static class a {
        /* renamed from: a */
        public static boolean m50647a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* renamed from: f1.i$b */
    public static abstract class b {
        /* renamed from: c */
        public static b m50648c(AbstractC19334y abstractC19334y, int i11) {
            return new C14339a(abstractC19334y, i11);
        }

        /* renamed from: a */
        public abstract int mo50570a();

        /* renamed from: b */
        public abstract AbstractC19334y mo50571b();
    }

    /* renamed from: b */
    public static int m50645b(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 34 || !a.m50647a(bitmap)) {
            return 256;
        }
        return BlowSensor.BLOW_HANDLER_BLOWING;
    }

    @Override // p420n1.InterfaceC19333x
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC19334y apply(b bVar) {
        AbstractC19334y abstractC19334yMo50571b = bVar.mo50571b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) abstractC19334yMo50571b.mo61961c()).compress(Bitmap.CompressFormat.JPEG, bVar.mo50570a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C1107f c1107fMo61962d = abstractC19334yMo50571b.mo61962d();
        Objects.requireNonNull(c1107fMo61962d);
        return AbstractC19334y.m62055m(byteArray, c1107fMo61962d, m50645b((Bitmap) abstractC19334yMo50571b.mo61961c()), abstractC19334yMo50571b.mo61966h(), abstractC19334yMo50571b.mo61960b(), abstractC19334yMo50571b.mo61964f(), abstractC19334yMo50571b.mo61965g(), abstractC19334yMo50571b.mo61959a());
    }
}
