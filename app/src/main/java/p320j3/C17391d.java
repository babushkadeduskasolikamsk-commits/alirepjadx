package p320j3;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* renamed from: j3.d */
/* loaded from: classes.dex */
public final class C17391d implements InputFilter {

    /* renamed from: a */
    public final TextView f50363a;

    /* renamed from: b */
    public EmojiCompat.AbstractC1955f f50364b;

    /* renamed from: j3.d$a */
    public static class a extends EmojiCompat.AbstractC1955f {

        /* renamed from: a */
        public final Reference f50365a;

        /* renamed from: b */
        public final Reference f50366b;

        public a(TextView textView, C17391d c17391d) {
            this.f50365a = new WeakReference(textView);
            this.f50366b = new WeakReference(c17391d);
        }

        @Override // androidx.emoji2.text.EmojiCompat.AbstractC1955f
        /* renamed from: b */
        public void mo2088b() {
            CharSequence text;
            CharSequence charSequenceM9185p;
            super.mo2088b();
            TextView textView = (TextView) this.f50365a.get();
            if (m56600c(textView, (InputFilter) this.f50366b.get()) && textView.isAttachedToWindow() && text != (charSequenceM9185p = EmojiCompat.m9172c().m9185p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM9185p);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM9185p);
                textView.setText(charSequenceM9185p);
                if (charSequenceM9185p instanceof Spannable) {
                    C17391d.m56598b((Spannable) charSequenceM9185p, selectionStart, selectionEnd);
                }
            }
        }

        /* renamed from: c */
        public final boolean m56600c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public C17391d(TextView textView) {
        this.f50363a = textView;
    }

    /* renamed from: b */
    public static void m56598b(Spannable spannable, int i11, int i12) {
        if (i11 >= 0 && i12 >= 0) {
            Selection.setSelection(spannable, i11, i12);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        } else if (i12 >= 0) {
            Selection.setSelection(spannable, i12);
        }
    }

    /* renamed from: a */
    public final EmojiCompat.AbstractC1955f m56599a() {
        if (this.f50364b == null) {
            this.f50364b = new a(this.f50363a, this);
        }
        return this.f50364b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
        if (this.f50363a.isInEditMode()) {
            return charSequence;
        }
        int iM9178e = EmojiCompat.m9172c().m9178e();
        if (iM9178e != 0) {
            if (iM9178e == 1) {
                if ((i14 == 0 && i13 == 0 && spanned.length() == 0 && charSequence == this.f50363a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i11 != 0 || i12 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i11, i12);
                }
                return EmojiCompat.m9172c().m9186q(charSequence, 0, charSequence.length());
            }
            if (iM9178e != 3) {
                return charSequence;
            }
        }
        EmojiCompat.m9172c().m9189t(m56599a());
        return charSequence;
    }
}
