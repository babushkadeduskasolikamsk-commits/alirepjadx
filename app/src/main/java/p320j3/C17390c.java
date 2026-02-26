package p320j3;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;

/* renamed from: j3.c */
/* loaded from: classes3.dex */
public final class C17390c extends InputConnectionWrapper {

    /* renamed from: a */
    public final TextView f50361a;

    /* renamed from: b */
    public final a f50362b;

    /* renamed from: j3.c$a */
    public static class a {
        /* renamed from: a */
        public boolean m56596a(InputConnection inputConnection, Editable editable, int i11, int i12, boolean z11) {
            return EmojiCompat.m9173f(inputConnection, editable, i11, i12, z11);
        }

        /* renamed from: b */
        public void m56597b(EditorInfo editorInfo) {
            if (EmojiCompat.m9176i()) {
                EmojiCompat.m9172c().m9191v(editorInfo);
            }
        }
    }

    public C17390c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    /* renamed from: a */
    public final Editable m56595a() {
        return this.f50361a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i11, int i12) {
        return this.f50362b.m56596a(this, m56595a(), i11, i12, false) || super.deleteSurroundingText(i11, i12);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i11, int i12) {
        return this.f50362b.m56596a(this, m56595a(), i11, i12, true) || super.deleteSurroundingTextInCodePoints(i11, i12);
    }

    public C17390c(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, a aVar) {
        super(inputConnection, false);
        this.f50361a = textView;
        this.f50362b = aVar;
        aVar.m56597b(editorInfo);
    }
}
