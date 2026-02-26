package androidx.camera.camera2.internal;

/* renamed from: androidx.camera.camera2.internal.z3 */
/* loaded from: classes3.dex */
public abstract class AbstractC0927z3 {
    /* renamed from: a */
    public static int m3487a(int i11) {
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            return 1;
        }
        if (i11 == 2) {
            return 2;
        }
        throw new IllegalArgumentException("The given lens facing integer: " + i11 + " can not be recognized.");
    }
}
