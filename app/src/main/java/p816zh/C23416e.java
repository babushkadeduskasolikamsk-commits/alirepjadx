package p816zh;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: zh.e */
/* loaded from: classes4.dex */
public final class C23416e implements InterfaceC23412a {

    /* renamed from: a */
    public final String f69796a;

    /* renamed from: b */
    public final Lazy f69797b;

    public C23416e(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f69796a = "secure_prefs";
        this.f69797b = LazyKt.lazy(new Function0() { // from class: zh.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C23416e.m74128d(context, this);
            }
        });
    }

    /* renamed from: c */
    private final SharedPreferences m74127c() {
        return (SharedPreferences) this.f69797b.getValue();
    }

    /* renamed from: d */
    public static final SharedPreferences m74128d(Context context, C23416e c23416e) {
        return context.getSharedPreferences(c23416e.f69796a, 0);
    }

    @Override // p816zh.InterfaceC23412a
    /* renamed from: a */
    public void mo74122a(String ivKey, byte[] iv2) {
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        Intrinsics.checkNotNullParameter(iv2, "iv");
        SharedPreferences.Editor editorEdit = m74127c().edit();
        editorEdit.putString(ivKey, new String(iv2, Charsets.ISO_8859_1));
        editorEdit.apply();
    }

    @Override // p816zh.InterfaceC23412a
    public byte[] get(String ivKey) {
        Intrinsics.checkNotNullParameter(ivKey, "ivKey");
        String string = m74127c().getString(ivKey, null);
        if (string == null) {
            return null;
        }
        byte[] bytes = string.getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }
}
