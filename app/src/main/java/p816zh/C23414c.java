package p816zh;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zh.c */
/* loaded from: classes4.dex */
public final class C23414c implements InterfaceC23412a {

    /* renamed from: a */
    public final String f69792a;

    /* renamed from: b */
    public final Lazy f69793b;

    public C23414c(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f69792a = "secure_prefs_base64";
        this.f69793b = LazyKt.lazy(new Function0() { // from class: zh.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23414c.m74124d(context, this);
            }
        });
    }

    /* renamed from: d */
    public static final SharedPreferences m74124d(Context context, C23414c c23414c) {
        return context.getSharedPreferences(c23414c.f69792a, 0);
    }

    @Override // p816zh.InterfaceC23412a
    /* renamed from: a */
    public void mo74122a(String ivKey, byte[] iv2) {
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        Intrinsics.checkNotNullParameter(iv2, "iv");
        SharedPreferences.Editor editorEdit = m74125c().edit();
        editorEdit.putString(ivKey, Base64.encodeToString(iv2, 0));
        editorEdit.apply();
    }

    /* renamed from: c */
    public final SharedPreferences m74125c() {
        return (SharedPreferences) this.f69793b.getValue();
    }

    @Override // p816zh.InterfaceC23412a
    public byte[] get(String ivKey) {
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        String string = m74125c().getString(ivKey, null);
        if (string != null) {
            return Base64.decode(string, 0);
        }
        return null;
    }
}
