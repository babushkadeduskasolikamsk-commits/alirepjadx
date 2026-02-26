package p320j3;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.text.EmojiCompat;

/* renamed from: j3.e */
/* loaded from: classes3.dex */
public final class C17392e implements KeyListener {

    /* renamed from: a */
    public final KeyListener f50367a;

    /* renamed from: b */
    public final a f50368b;

    /* renamed from: j3.e$a */
    public static class a {
        /* renamed from: a */
        public boolean m56601a(Editable editable, int i11, KeyEvent keyEvent) {
            return EmojiCompat.m9174g(editable, i11, keyEvent);
        }
    }

    public C17392e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i11) {
        this.f50367a.clearMetaKeyState(view, editable, i11);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f50367a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i11, KeyEvent keyEvent) {
        return this.f50368b.m56601a(editable, i11, keyEvent) || this.f50367a.onKeyDown(view, editable, i11, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f50367a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i11, KeyEvent keyEvent) {
        return this.f50367a.onKeyUp(view, editable, i11, keyEvent);
    }

    public C17392e(KeyListener keyListener, a aVar) {
        this.f50367a = keyListener;
        this.f50368b = aVar;
    }
}
