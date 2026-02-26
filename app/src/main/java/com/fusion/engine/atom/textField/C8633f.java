package com.fusion.engine.atom.textField;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.widget.EditText;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.fusion.engine.utils.AbstractC8662f;
import com.fusion.engine.utils.AbstractC8676t;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import p310iw.InterfaceC16877e;

/* renamed from: com.fusion.engine.atom.textField.f */
/* loaded from: classes4.dex */
public final class C8633f implements InterfaceC16877e {

    /* renamed from: a */
    public final WeakReference f26785a;

    /* renamed from: b */
    public Runnable f26786b;

    public C8633f(WeakReference editTextReference) {
        Intrinsics.checkNotNullParameter(editTextReference, "editTextReference");
        this.f26785a = editTextReference;
    }

    /* renamed from: d */
    public static final void m32731d(EditText editText, C8633f this$0) {
        Window window;
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activityM32850a = AbstractC8676t.m32850a(editText);
        if (activityM32850a != null && (window = activityM32850a.getWindow()) != null) {
            C1707u0 c1707u0M7233T = Build.VERSION.SDK_INT >= 30 ? ViewCompat.m7233T(editText) : AbstractC1691m0.m7660a(window, editText);
            if (c1707u0M7233T != null) {
                c1707u0M7233T.m7712g(WindowInsetsCompat.Type.m7478b());
            }
        }
        this$0.f26786b = null;
    }

    @Override // p310iw.InterfaceC16877e
    /* renamed from: a */
    public void mo32732a() {
        final EditText editText = (EditText) this.f26785a.get();
        if (editText == null) {
            return;
        }
        editText.requestFocus();
        Runnable runnable = new Runnable() { // from class: com.fusion.engine.atom.textField.e
            @Override // java.lang.Runnable
            public final void run() {
                C8633f.m32731d(editText, this);
            }
        };
        this.f26786b = runnable;
        editText.postDelayed(runnable, 100L);
    }

    @Override // p310iw.InterfaceC16877e
    /* renamed from: b */
    public void mo32733b() {
        EditText editText = (EditText) this.f26785a.get();
        if (editText == null) {
            return;
        }
        editText.removeCallbacks(this.f26786b);
        if (editText.hasFocus()) {
            editText.clearFocus();
            AbstractC8662f.m32807a(editText);
        }
    }
}
