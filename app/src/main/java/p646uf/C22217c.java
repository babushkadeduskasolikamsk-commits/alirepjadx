package p646uf;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p675vf.AbstractC22494b;
import p675vf.InterfaceC22495c;

/* renamed from: uf.c */
/* loaded from: classes.dex */
public final class C22217c {

    /* renamed from: b */
    public static final a f65915b = new a(null);

    /* renamed from: c */
    public static final List f65916c = CollectionsKt.listOf((Object[]) new String[]{TextView.class.getSimpleName(), EditText.class.getSimpleName(), Button.class.getSimpleName()});

    /* renamed from: a */
    public final AppCompatDelegate f65917a;

    /* renamed from: uf.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C22217c(AppCompatDelegate originalDelegate) {
        Intrinsics.checkNotNullParameter(originalDelegate, "originalDelegate");
        this.f65917a = originalDelegate;
    }

    /* renamed from: a */
    public final View m70861a(View view, String name, Context context, AttributeSet attrs) throws Exception {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View viewMo1378j = this.f65917a.mo1378j(view, name, context, attrs);
        if (viewMo1378j == null) {
            List list = f65916c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.contains$default((CharSequence) name, (CharSequence) str, false, 2, (Object) null)) {
                        try {
                            Object objNewInstance = Class.forName(name).getDeclaredConstructor(Context.class, AttributeSet.class).newInstance(context, attrs);
                            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type android.view.View");
                            viewMo1378j = (View) objNewInstance;
                            break;
                        } catch (Throwable unused) {
                            viewMo1378j = null;
                        }
                    }
                }
            }
        }
        if (viewMo1378j != null) {
            m70862b(viewMo1378j, context, attrs);
        }
        return viewMo1378j;
    }

    /* renamed from: b */
    public final void m70862b(View view, Context context, AttributeSet attributeSet) throws Exception {
        if (view instanceof TextView) {
            m70863c((TextView) view, context, attributeSet);
        }
    }

    /* renamed from: c */
    public final void m70863c(TextView textView, Context context, AttributeSet attributeSet) throws Exception {
        int iMo71787m1;
        if (context == null || attributeSet == null) {
            return;
        }
        InterfaceC22495c interfaceC22495cM71791a = AbstractC22494b.m71791a(context, attributeSet, new int[]{R.attr.text, R.attr.hint});
        try {
            int iMo71782H0 = interfaceC22495cM71791a.mo71782H0();
            for (int i11 = 0; i11 < iMo71782H0; i11++) {
                int iMo71783P1 = interfaceC22495cM71791a.mo71783P1(i11);
                if (iMo71783P1 == 0) {
                    int iMo71787m12 = interfaceC22495cM71791a.mo71787m1(iMo71783P1, 0);
                    if (iMo71787m12 != 0) {
                        textView.setText(iMo71787m12);
                    }
                } else if (iMo71783P1 == 1 && (iMo71787m1 = interfaceC22495cM71791a.mo71787m1(iMo71783P1, 0)) != 0) {
                    textView.setHint(iMo71787m1);
                }
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(interfaceC22495cM71791a, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(interfaceC22495cM71791a, th2);
                throw th3;
            }
        }
    }
}
