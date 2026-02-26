package p049c3;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.core.util.AbstractC1614i;

/* renamed from: c3.c */
/* loaded from: classes3.dex */
public abstract class AbstractC3584c {

    /* renamed from: a */
    public static final String[] f12335a = new String[0];

    /* renamed from: c3.c$a */
    public static class a {
        /* renamed from: a */
        public static void m15639a(EditorInfo editorInfo, CharSequence charSequence, int i11) {
            editorInfo.setInitialSurroundingSubText(charSequence, i11);
        }
    }

    /* renamed from: a */
    public static String[] m15631a(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : f12335a;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f12335a;
        }
        String[] stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        }
        return stringArray != null ? stringArray : f12335a;
    }

    /* renamed from: b */
    public static boolean m15632b(CharSequence charSequence, int i11, int i12) {
        if (i12 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i11));
        }
        if (i12 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i11));
    }

    /* renamed from: c */
    public static boolean m15633c(int i11) {
        int i12 = i11 & 4095;
        return i12 == 129 || i12 == 225 || i12 == 18;
    }

    /* renamed from: d */
    public static void m15634d(EditorInfo editorInfo, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
        editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
    }

    /* renamed from: e */
    public static void m15635e(EditorInfo editorInfo, CharSequence charSequence, int i11) {
        AbstractC1614i.m7168g(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            a.m15639a(editorInfo, charSequence, i11);
            return;
        }
        int i12 = editorInfo.initialSelStart;
        int i13 = editorInfo.initialSelEnd;
        int i14 = i12 > i13 ? i13 - i11 : i12 - i11;
        int i15 = i12 > i13 ? i12 - i11 : i13 - i11;
        int length = charSequence.length();
        if (i11 < 0 || i14 < 0 || i15 > length) {
            m15637g(editorInfo, null, 0, 0);
            return;
        }
        if (m15633c(editorInfo.inputType)) {
            m15637g(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            m15637g(editorInfo, charSequence, i14, i15);
        } else {
            m15638h(editorInfo, charSequence, i14, i15);
        }
    }

    /* renamed from: f */
    public static void m15636f(EditorInfo editorInfo, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            a.m15639a(editorInfo, charSequence, 0);
        } else {
            m15635e(editorInfo, charSequence, 0);
        }
    }

    /* renamed from: g */
    public static void m15637g(EditorInfo editorInfo, CharSequence charSequence, int i11, int i12) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i11);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i12);
    }

    /* renamed from: h */
    public static void m15638h(EditorInfo editorInfo, CharSequence charSequence, int i11, int i12) {
        int i13 = i12 - i11;
        int i14 = i13 > 1024 ? 0 : i13;
        int i15 = 2048 - i14;
        int iMin = Math.min(charSequence.length() - i12, i15 - Math.min(i11, (int) (i15 * 0.8d)));
        int iMin2 = Math.min(i11, i15 - iMin);
        int i16 = i11 - iMin2;
        if (m15632b(charSequence, i16, 0)) {
            i16++;
            iMin2--;
        }
        if (m15632b(charSequence, (i12 + iMin) - 1, 1)) {
            iMin--;
        }
        m15637g(editorInfo, i14 != i13 ? TextUtils.concat(charSequence.subSequence(i16, i16 + iMin2), charSequence.subSequence(i12, iMin + i12)) : charSequence.subSequence(i16, iMin2 + i14 + iMin + i16), iMin2, i14 + iMin2);
    }
}
