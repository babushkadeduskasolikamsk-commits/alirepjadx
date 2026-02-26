package p181e8;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p533qv.InterfaceC20534i;
import p735x7.C22922b;
import p735x7.InterfaceC22929i;

/* renamed from: e8.d */
/* loaded from: classes4.dex */
public class C14183d {
    /* renamed from: a */
    public InterfaceC20534i m50159a(ImageView imageView, Class cls, InterfaceC22929i interfaceC22929i, C22922b c22922b, boolean z11) {
        if (Bitmap.class.equals(cls)) {
            return new C14180a(imageView, interfaceC22929i, c22922b, z11);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C14181b(imageView, interfaceC22929i, c22922b, z11);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
