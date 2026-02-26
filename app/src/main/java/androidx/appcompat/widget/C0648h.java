package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p320j3.C17388a;
import p378l0.AbstractC18824j;

/* renamed from: androidx.appcompat.widget.h */
/* loaded from: classes3.dex */
public class C0648h {

    /* renamed from: a */
    public final EditText f2365a;

    /* renamed from: b */
    public final C17388a f2366b;

    public C0648h(EditText editText) {
        this.f2365a = editText;
        this.f2366b = new C17388a(editText, false);
    }

    /* renamed from: a */
    public KeyListener m2265a(KeyListener keyListener) {
        return m2266b(keyListener) ? this.f2366b.m56589a(keyListener) : keyListener;
    }

    /* renamed from: b */
    public boolean m2266b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* renamed from: c */
    public void m2267c(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f2365a.getContext().obtainStyledAttributes(attributeSet, AbstractC18824j.f54819i0, i11, 0);
        try {
            boolean z11 = typedArrayObtainStyledAttributes.hasValue(AbstractC18824j.f54889w0) ? typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54889w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m2269e(z11);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: d */
    public InputConnection m2268d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f2366b.m56590b(inputConnection, editorInfo);
    }

    /* renamed from: e */
    public void m2269e(boolean z11) {
        this.f2366b.m56591c(z11);
    }
}
