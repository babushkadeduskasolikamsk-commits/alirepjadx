package p320j3;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: j3.g */
/* loaded from: classes3.dex */
public final class C17394g implements TextWatcher {

    /* renamed from: a */
    public final EditText f50374a;

    /* renamed from: b */
    public final boolean f50375b;

    /* renamed from: c */
    public EmojiCompat.AbstractC1955f f50376c;

    /* renamed from: d */
    public int f50377d = Integer.MAX_VALUE;

    /* renamed from: e */
    public int f50378e = 0;

    /* renamed from: f */
    public boolean f50379f = true;

    /* renamed from: j3.g$a */
    public static class a extends EmojiCompat.AbstractC1955f {

        /* renamed from: a */
        public final Reference f50380a;

        public a(EditText editText) {
            this.f50380a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.AbstractC1955f
        /* renamed from: b */
        public void mo2088b() {
            super.mo2088b();
            C17394g.m56621b((EditText) this.f50380a.get(), 1);
        }
    }

    public C17394g(EditText editText, boolean z11) {
        this.f50374a = editText;
        this.f50375b = z11;
    }

    /* renamed from: b */
    public static void m56621b(EditText editText, int i11) {
        if (i11 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.m9172c().m9185p(editableText);
            C17391d.m56598b(editableText, selectionStart, selectionEnd);
        }
    }

    /* renamed from: a */
    public final EmojiCompat.AbstractC1955f m56622a() {
        if (this.f50376c == null) {
            this.f50376c = new a(this.f50374a);
        }
        return this.f50376c;
    }

    /* renamed from: c */
    public void m56623c(boolean z11) {
        if (this.f50379f != z11) {
            if (this.f50376c != null) {
                EmojiCompat.m9172c().m9190u(this.f50376c);
            }
            this.f50379f = z11;
            if (z11) {
                m56621b(this.f50374a, EmojiCompat.m9172c().m9178e());
            }
        }
    }

    /* renamed from: d */
    public final boolean m56624d() {
        if (this.f50379f) {
            return (this.f50375b || EmojiCompat.m9176i()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        if (this.f50374a.isInEditMode() || m56624d() || i12 > i13 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM9178e = EmojiCompat.m9172c().m9178e();
        if (iM9178e != 0) {
            if (iM9178e == 1) {
                EmojiCompat.m9172c().m9188s((Spannable) charSequence, i11, i11 + i13, this.f50377d, this.f50378e);
                return;
            } else if (iM9178e != 3) {
                return;
            }
        }
        EmojiCompat.m9172c().m9189t(m56622a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
