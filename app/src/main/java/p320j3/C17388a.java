package p320j3;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.util.AbstractC1614i;

/* renamed from: j3.a */
/* loaded from: classes3.dex */
public final class C17388a {

    /* renamed from: a */
    public final b f50353a;

    /* renamed from: b */
    public int f50354b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f50355c = 0;

    /* renamed from: j3.a$a */
    public static class a extends b {

        /* renamed from: a */
        public final EditText f50356a;

        /* renamed from: b */
        public final C17394g f50357b;

        public a(EditText editText, boolean z11) {
            this.f50356a = editText;
            C17394g c17394g = new C17394g(editText, z11);
            this.f50357b = c17394g;
            editText.addTextChangedListener(c17394g);
            editText.setEditableFactory(C17389b.getInstance());
        }

        @Override // p320j3.C17388a.b
        /* renamed from: a */
        public KeyListener mo56592a(KeyListener keyListener) {
            if (keyListener instanceof C17392e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C17392e(keyListener);
        }

        @Override // p320j3.C17388a.b
        /* renamed from: b */
        public InputConnection mo56593b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof C17390c ? inputConnection : new C17390c(this.f50356a, inputConnection, editorInfo);
        }

        @Override // p320j3.C17388a.b
        /* renamed from: c */
        public void mo56594c(boolean z11) {
            this.f50357b.m56623c(z11);
        }
    }

    /* renamed from: j3.a$b */
    public static class b {
        /* renamed from: a */
        public abstract KeyListener mo56592a(KeyListener keyListener);

        /* renamed from: b */
        public abstract InputConnection mo56593b(InputConnection inputConnection, EditorInfo editorInfo);

        /* renamed from: c */
        public abstract void mo56594c(boolean z11);
    }

    public C17388a(EditText editText, boolean z11) {
        AbstractC1614i.m7169h(editText, "editText cannot be null");
        this.f50353a = new a(editText, z11);
    }

    /* renamed from: a */
    public KeyListener m56589a(KeyListener keyListener) {
        return this.f50353a.mo56592a(keyListener);
    }

    /* renamed from: b */
    public InputConnection m56590b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f50353a.mo56593b(inputConnection, editorInfo);
    }

    /* renamed from: c */
    public void m56591c(boolean z11) {
        this.f50353a.mo56594c(z11);
    }
}
