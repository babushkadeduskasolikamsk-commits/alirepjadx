package p621ta;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.C1390g0;

/* renamed from: ta.d */
/* loaded from: classes4.dex */
public abstract class AbstractC21826d {

    /* renamed from: a */
    public static final C1390g0 f64860a = new C1390g0();

    /* renamed from: a */
    public static Typeface m69745a(Context context, String str) {
        C1390g0 c1390g0 = f64860a;
        synchronized (c1390g0) {
            try {
                if (c1390g0.containsKey(str)) {
                    return (Typeface) c1390g0.get(str);
                }
                try {
                    Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), String.format("fonts/%s.ttf", str));
                    c1390g0.put(str, typefaceCreateFromAsset);
                    return typefaceCreateFromAsset;
                } catch (RuntimeException unused) {
                    return null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
