package p320j3;

import android.text.Editable;
import androidx.emoji2.text.C1979m;

/* renamed from: j3.b */
/* loaded from: classes3.dex */
public final class C17389b extends Editable.Factory {

    /* renamed from: a */
    public static final Object f50358a = new Object();

    /* renamed from: b */
    public static volatile Editable.Factory f50359b;

    /* renamed from: c */
    public static Class f50360c;

    public C17389b() {
        try {
            f50360c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C17389b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f50359b == null) {
            synchronized (f50358a) {
                try {
                    if (f50359b == null) {
                        f50359b = new C17389b();
                    }
                } finally {
                }
            }
        }
        return f50359b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = f50360c;
        return cls != null ? C1979m.m9318c(cls, charSequence) : super.newEditable(charSequence);
    }
}
