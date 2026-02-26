package androidx.core.view;

import android.view.MotionEvent;

/* renamed from: androidx.core.view.o */
/* loaded from: classes3.dex */
public abstract class AbstractC1694o {
    /* renamed from: a */
    public static int m7669a(MotionEvent motionEvent, int i11) {
        return motionEvent.findPointerIndex(i11);
    }

    /* renamed from: b */
    public static int m7670b(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    /* renamed from: c */
    public static int m7671c(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    /* renamed from: d */
    public static int m7672d(MotionEvent motionEvent, int i11) {
        return motionEvent.getPointerId(i11);
    }

    /* renamed from: e */
    public static float m7673e(MotionEvent motionEvent, int i11) {
        return motionEvent.getX(i11);
    }

    /* renamed from: f */
    public static float m7674f(MotionEvent motionEvent, int i11) {
        return motionEvent.getY(i11);
    }

    /* renamed from: g */
    public static boolean m7675g(MotionEvent motionEvent, int i11) {
        return (motionEvent.getSource() & i11) == i11;
    }
}
