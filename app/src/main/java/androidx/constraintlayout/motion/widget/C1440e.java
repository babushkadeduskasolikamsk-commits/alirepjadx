package androidx.constraintlayout.motion.widget;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.motion.widget.e */
/* loaded from: classes3.dex */
public class C1440e {

    /* renamed from: a */
    public HashMap f5019a = new HashMap();

    /* renamed from: a */
    public float m5748a(Object obj, String str, int i11) {
        if (!this.f5019a.containsKey(obj)) {
            return Float.NaN;
        }
        HashMap map = (HashMap) this.f5019a.get(obj);
        if (!map.containsKey(str)) {
            return Float.NaN;
        }
        float[] fArr = (float[]) map.get(str);
        if (fArr.length > i11) {
            return fArr[i11];
        }
        return Float.NaN;
    }

    /* renamed from: b */
    public void m5749b(Object obj, String str, int i11, float f11) {
        if (!this.f5019a.containsKey(obj)) {
            HashMap map = new HashMap();
            float[] fArr = new float[i11 + 1];
            fArr[i11] = f11;
            map.put(str, fArr);
            this.f5019a.put(obj, map);
            return;
        }
        HashMap map2 = (HashMap) this.f5019a.get(obj);
        if (!map2.containsKey(str)) {
            float[] fArr2 = new float[i11 + 1];
            fArr2[i11] = f11;
            map2.put(str, fArr2);
            this.f5019a.put(obj, map2);
            return;
        }
        float[] fArrCopyOf = (float[]) map2.get(str);
        if (fArrCopyOf.length <= i11) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i11 + 1);
        }
        fArrCopyOf[i11] = f11;
        map2.put(str, fArrCopyOf);
    }
}
