package pg;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pg.b */
/* loaded from: classes.dex */
public final class C20183b implements InterfaceC20182a {

    /* renamed from: b */
    public static final a f59150b = new a(null);

    /* renamed from: a */
    public final SharedPreferences f59151a;

    /* renamed from: pg.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C20183b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f59151a = context.getSharedPreferences("mixer_preferences", 0);
    }

    @Override // pg.InterfaceC20182a
    /* renamed from: a */
    public void mo64655a(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        SharedPreferences preferences = this.f59151a;
        Intrinsics.checkNotNullExpressionValue(preferences, "preferences");
        SharedPreferences.Editor editorEdit = preferences.edit();
        editorEdit.putString("ab_test_id", id2);
        editorEdit.apply();
    }

    @Override // pg.InterfaceC20182a
    /* renamed from: b */
    public String mo64656b() {
        return this.f59151a.getString("ab_test_id", null);
    }
}
