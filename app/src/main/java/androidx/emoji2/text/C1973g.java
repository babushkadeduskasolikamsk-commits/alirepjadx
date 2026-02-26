package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.emoji2.text.C1978l;
import androidx.emoji2.text.EmojiCompat;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: androidx.emoji2.text.g */
/* loaded from: classes.dex */
public final class C1973g {

    /* renamed from: a */
    public final EmojiCompat.InterfaceC1959j f7026a;

    /* renamed from: b */
    public final C1978l f7027b;

    /* renamed from: c */
    public EmojiCompat.InterfaceC1954e f7028c;

    /* renamed from: d */
    public final boolean f7029d;

    /* renamed from: e */
    public final int[] f7030e;

    /* renamed from: androidx.emoji2.text.g$a */
    /* loaded from: classes3.dex */
    public static final class a {
        /* renamed from: a */
        public static int m9275a(CharSequence charSequence, int i11, int i12) {
            int length = charSequence.length();
            if (i11 < 0 || length < i11 || i12 < 0) {
                return -1;
            }
            while (true) {
                boolean z11 = false;
                while (i12 != 0) {
                    i11--;
                    if (i11 < 0) {
                        return z11 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i11);
                    if (z11) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i12--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i12--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z11 = true;
                    }
                }
                return i11;
            }
        }

        /* renamed from: b */
        public static int m9276b(CharSequence charSequence, int i11, int i12) {
            int length = charSequence.length();
            if (i11 < 0 || length < i11 || i12 < 0) {
                return -1;
            }
            while (true) {
                boolean z11 = false;
                while (i12 != 0) {
                    if (i11 >= length) {
                        if (z11) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i11);
                    if (z11) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i12--;
                        i11++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i12--;
                        i11++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11++;
                        z11 = true;
                    }
                }
                return i11;
            }
        }
    }

    /* renamed from: androidx.emoji2.text.g$b */
    public static class b implements c {

        /* renamed from: a */
        public C1983q f7031a;

        /* renamed from: b */
        public final EmojiCompat.InterfaceC1959j f7032b;

        public b(C1983q c1983q, EmojiCompat.InterfaceC1959j interfaceC1959j) {
            this.f7031a = c1983q;
            this.f7032b = interfaceC1959j;
        }

        @Override // androidx.emoji2.text.C1973g.c
        /* renamed from: a */
        public boolean mo9277a(CharSequence charSequence, int i11, int i12, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (typefaceEmojiRasterizer.m9221k()) {
                return true;
            }
            if (this.f7031a == null) {
                this.f7031a = new C1983q(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f7031a.setSpan(this.f7032b.mo9200a(typefaceEmojiRasterizer), i11, i12, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C1973g.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1983q getResult() {
            return this.f7031a;
        }
    }

    /* renamed from: androidx.emoji2.text.g$c */
    public interface c {
        /* renamed from: a */
        boolean mo9277a(CharSequence charSequence, int i11, int i12, TypefaceEmojiRasterizer typefaceEmojiRasterizer);

        Object getResult();
    }

    /* renamed from: androidx.emoji2.text.g$d */
    /* loaded from: classes3.dex */
    public static class d implements c {

        /* renamed from: a */
        public final String f7033a;

        public d(String str) {
            this.f7033a = str;
        }

        @Override // androidx.emoji2.text.C1973g.c
        /* renamed from: a */
        public boolean mo9277a(CharSequence charSequence, int i11, int i12, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
            if (!TextUtils.equals(charSequence.subSequence(i11, i12), this.f7033a)) {
                return true;
            }
            typefaceEmojiRasterizer.m9222l(true);
            return false;
        }

        @Override // androidx.emoji2.text.C1973g.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public d getResult() {
            return this;
        }
    }

    /* renamed from: androidx.emoji2.text.g$e */
    public static final class e {

        /* renamed from: a */
        public int f7034a = 1;

        /* renamed from: b */
        public final C1978l.a f7035b;

        /* renamed from: c */
        public C1978l.a f7036c;

        /* renamed from: d */
        public C1978l.a f7037d;

        /* renamed from: e */
        public int f7038e;

        /* renamed from: f */
        public int f7039f;

        /* renamed from: g */
        public final boolean f7040g;

        /* renamed from: h */
        public final int[] f7041h;

        public e(C1978l.a aVar, boolean z11, int[] iArr) {
            this.f7035b = aVar;
            this.f7036c = aVar;
            this.f7040g = z11;
            this.f7041h = iArr;
        }

        /* renamed from: d */
        public static boolean m9280d(int i11) {
            return i11 == 65039;
        }

        /* renamed from: f */
        public static boolean m9281f(int i11) {
            return i11 == 65038;
        }

        /* renamed from: a */
        public int m9282a(int i11) {
            C1978l.a aVarM9315a = this.f7036c.m9315a(i11);
            int iM9286g = 2;
            if (this.f7034a != 2) {
                if (aVarM9315a == null) {
                    iM9286g = m9286g();
                } else {
                    this.f7034a = 2;
                    this.f7036c = aVarM9315a;
                    this.f7039f = 1;
                }
            } else if (aVarM9315a != null) {
                this.f7036c = aVarM9315a;
                this.f7039f++;
            } else if (m9281f(i11)) {
                iM9286g = m9286g();
            } else if (!m9280d(i11)) {
                if (this.f7036c.m9316b() != null) {
                    iM9286g = 3;
                    if (this.f7039f != 1 || m9287h()) {
                        this.f7037d = this.f7036c;
                        m9286g();
                    } else {
                        iM9286g = m9286g();
                    }
                } else {
                    iM9286g = m9286g();
                }
            }
            this.f7038e = i11;
            return iM9286g;
        }

        /* renamed from: b */
        public TypefaceEmojiRasterizer m9283b() {
            return this.f7036c.m9316b();
        }

        /* renamed from: c */
        public TypefaceEmojiRasterizer m9284c() {
            return this.f7037d.m9316b();
        }

        /* renamed from: e */
        public boolean m9285e() {
            if (this.f7034a != 2 || this.f7036c.m9316b() == null) {
                return false;
            }
            return this.f7039f > 1 || m9287h();
        }

        /* renamed from: g */
        public final int m9286g() {
            this.f7034a = 1;
            this.f7036c = this.f7035b;
            this.f7039f = 0;
            return 1;
        }

        /* renamed from: h */
        public final boolean m9287h() {
            if (this.f7036c.m9316b().m9220j() || m9280d(this.f7038e)) {
                return true;
            }
            if (this.f7040g) {
                if (this.f7041h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f7041h, this.f7036c.m9316b().m9212b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public C1973g(C1978l c1978l, EmojiCompat.InterfaceC1959j interfaceC1959j, EmojiCompat.InterfaceC1954e interfaceC1954e, boolean z11, int[] iArr, Set set) {
        this.f7026a = interfaceC1959j;
        this.f7027b = c1978l;
        this.f7028c = interfaceC1954e;
        this.f7029d = z11;
        this.f7030e = iArr;
        m9272g(set);
    }

    /* renamed from: a */
    public static boolean m9266a(Editable editable, KeyEvent keyEvent, boolean z11) {
        AbstractC1974h[] abstractC1974hArr;
        if (m9270f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m9269e(selectionStart, selectionEnd) && (abstractC1974hArr = (AbstractC1974h[]) editable.getSpans(selectionStart, selectionEnd, AbstractC1974h.class)) != null && abstractC1974hArr.length > 0) {
            for (AbstractC1974h abstractC1974h : abstractC1974hArr) {
                int spanStart = editable.getSpanStart(abstractC1974h);
                int spanEnd = editable.getSpanEnd(abstractC1974h);
                if ((z11 && spanStart == selectionStart) || ((!z11 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m9267b(InputConnection inputConnection, Editable editable, int i11, int i12, boolean z11) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i11 >= 0 && i12 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m9269e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z11) {
                iMax = a.m9275a(editable, selectionStart, Math.max(i11, 0));
                iMin = a.m9276b(editable, selectionEnd, Math.max(i12, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i11, 0);
                iMin = Math.min(selectionEnd + i12, editable.length());
            }
            AbstractC1974h[] abstractC1974hArr = (AbstractC1974h[]) editable.getSpans(iMax, iMin, AbstractC1974h.class);
            if (abstractC1974hArr != null && abstractC1974hArr.length > 0) {
                for (AbstractC1974h abstractC1974h : abstractC1974hArr) {
                    int spanStart = editable.getSpanStart(abstractC1974h);
                    int spanEnd = editable.getSpanEnd(abstractC1974h);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m9268c(Editable editable, int i11, KeyEvent keyEvent) {
        if (!(i11 != 67 ? i11 != 112 ? false : m9266a(editable, keyEvent, true) : m9266a(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* renamed from: e */
    public static boolean m9269e(int i11, int i12) {
        return i11 == -1 || i12 == -1 || i11 != i12;
    }

    /* renamed from: f */
    public static boolean m9270f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* renamed from: d */
    public final boolean m9271d(CharSequence charSequence, int i11, int i12, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if (typefaceEmojiRasterizer.m9214d() == 0) {
            typefaceEmojiRasterizer.m9223m(this.f7028c.mo9201a(charSequence, i11, i12, typefaceEmojiRasterizer.m9218h()));
        }
        return typefaceEmojiRasterizer.m9214d() == 2;
    }

    /* renamed from: g */
    public final void m9272g(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m9274i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[Catch: all -> 0x00b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:35:0x0069, B:44:0x0085, B:19:0x0031), top: B:66:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.CharSequence m9273h(java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.C1973g.m9273h(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }

    /* renamed from: i */
    public final Object m9274i(CharSequence charSequence, int i11, int i12, int i13, boolean z11, c cVar) {
        int iCharCount;
        e eVar = new e(this.f7027b.m9312f(), this.f7029d, this.f7030e);
        int iCodePointAt = Character.codePointAt(charSequence, i11);
        int i14 = 0;
        boolean zMo9277a = true;
        loop0: while (true) {
            iCharCount = i11;
            while (i11 < i12 && i14 < i13 && zMo9277a) {
                int iM9282a = eVar.m9282a(iCodePointAt);
                if (iM9282a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i12) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i11 = iCharCount;
                } else if (iM9282a == 2) {
                    i11 += Character.charCount(iCodePointAt);
                    if (i11 < i12) {
                        iCodePointAt = Character.codePointAt(charSequence, i11);
                    }
                } else if (iM9282a == 3) {
                    if (z11 || !m9271d(charSequence, iCharCount, i11, eVar.m9284c())) {
                        zMo9277a = cVar.mo9277a(charSequence, iCharCount, i11, eVar.m9284c());
                        i14++;
                    }
                }
            }
            break loop0;
        }
        if (eVar.m9285e() && i14 < i13 && zMo9277a && (z11 || !m9271d(charSequence, iCharCount, i11, eVar.m9283b()))) {
            cVar.mo9277a(charSequence, iCharCount, i11, eVar.m9283b());
        }
        return cVar.getResult();
    }
}
