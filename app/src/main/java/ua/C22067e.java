package ua;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* renamed from: ua.e */
/* loaded from: classes4.dex */
public class C22067e extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a */
    public float f65584a;

    /* renamed from: b */
    public float f65585b;

    /* renamed from: a */
    public float m70354a() {
        return this.f65584a;
    }

    /* renamed from: b */
    public float m70355b() {
        return this.f65585b;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
        this.f65584a = f11;
        this.f65585b = f12;
        return true;
    }
}
