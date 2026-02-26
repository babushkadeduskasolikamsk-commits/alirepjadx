package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.InterfaceC1708v;
import p315j$.util.Objects;

/* renamed from: androidx.core.widget.i */
/* loaded from: classes3.dex */
public final class C1732i implements InterfaceC1708v {

    /* renamed from: androidx.core.widget.i$a */
    public static final class a {
        /* renamed from: a */
        public static CharSequence m7909a(Context context, ClipData.Item item, int i11) {
            if ((i11 & 1) == 0) {
                return item.coerceToStyledText(context);
            }
            CharSequence charSequenceCoerceToText = item.coerceToText(context);
            return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
        }
    }

    /* renamed from: b */
    public static CharSequence m7907b(Context context, ClipData.Item item, int i11) {
        return a.m7909a(context, item, i11);
    }

    /* renamed from: c */
    public static void m7908c(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // androidx.core.view.InterfaceC1708v
    /* renamed from: a */
    public ContentInfoCompat mo7728a(View view, ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Objects.toString(contentInfoCompat);
        }
        if (contentInfoCompat.m7184d() == 2) {
            return contentInfoCompat;
        }
        ClipData clipDataM7182b = contentInfoCompat.m7182b();
        int iM7183c = contentInfoCompat.m7183c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z11 = false;
        for (int i11 = 0; i11 < clipDataM7182b.getItemCount(); i11++) {
            CharSequence charSequenceM7907b = m7907b(context, clipDataM7182b.getItemAt(i11), iM7183c);
            if (charSequenceM7907b != null) {
                if (z11) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM7907b);
                } else {
                    m7908c(editable, charSequenceM7907b);
                    z11 = true;
                }
            }
        }
        return null;
    }
}
