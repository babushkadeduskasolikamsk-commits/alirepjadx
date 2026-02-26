package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import kotlin.KotlinVersion;
import p378l0.AbstractC18815a;

/* renamed from: androidx.appcompat.app.c */
/* loaded from: classes3.dex */
public class DialogInterfaceC0516c extends DialogC0526m implements DialogInterface {

    /* renamed from: f */
    public final AlertController f1499f;

    /* renamed from: androidx.appcompat.app.c$a */
    public static class a {

        /* renamed from: a */
        public final AlertController.C0485f f1500a;

        /* renamed from: b */
        public final int f1501b;

        public a(Context context) {
            this(context, DialogInterfaceC0516c.m1512m(context, 0));
        }

        /* renamed from: a */
        public DialogInterfaceC0516c m1515a() {
            DialogInterfaceC0516c dialogInterfaceC0516c = new DialogInterfaceC0516c(this.f1500a.f1336a, this.f1501b);
            this.f1500a.m1330a(dialogInterfaceC0516c.f1499f);
            dialogInterfaceC0516c.setCancelable(this.f1500a.f1353r);
            if (this.f1500a.f1353r) {
                dialogInterfaceC0516c.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0516c.setOnCancelListener(this.f1500a.f1354s);
            dialogInterfaceC0516c.setOnDismissListener(this.f1500a.f1355t);
            DialogInterface.OnKeyListener onKeyListener = this.f1500a.f1356u;
            if (onKeyListener != null) {
                dialogInterfaceC0516c.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0516c;
        }

        /* renamed from: b */
        public Context m1516b() {
            return this.f1500a.f1336a;
        }

        /* renamed from: c */
        public a m1517c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1358w = listAdapter;
            c0485f.f1359x = onClickListener;
            return this;
        }

        /* renamed from: d */
        public a m1518d(boolean z11) {
            this.f1500a.f1353r = z11;
            return this;
        }

        /* renamed from: e */
        public a m1519e(View view) {
            this.f1500a.f1342g = view;
            return this;
        }

        /* renamed from: f */
        public a m1520f(int i11) {
            this.f1500a.f1338c = i11;
            return this;
        }

        /* renamed from: g */
        public a m1521g(Drawable drawable) {
            this.f1500a.f1339d = drawable;
            return this;
        }

        /* renamed from: h */
        public a m1522h(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1357v = charSequenceArr;
            c0485f.f1359x = onClickListener;
            return this;
        }

        /* renamed from: i */
        public a m1523i(int i11) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1343h = c0485f.f1336a.getText(i11);
            return this;
        }

        /* renamed from: j */
        public a m1524j(CharSequence charSequence) {
            this.f1500a.f1343h = charSequence;
            return this;
        }

        /* renamed from: k */
        public a m1525k(int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1347l = c0485f.f1336a.getText(i11);
            this.f1500a.f1349n = onClickListener;
            return this;
        }

        /* renamed from: l */
        public a m1526l(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1347l = charSequence;
            c0485f.f1349n = onClickListener;
            return this;
        }

        /* renamed from: m */
        public a m1527m(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1350o = charSequence;
            c0485f.f1352q = onClickListener;
            return this;
        }

        /* renamed from: n */
        public a m1528n(DialogInterface.OnDismissListener onDismissListener) {
            this.f1500a.f1355t = onDismissListener;
            return this;
        }

        /* renamed from: o */
        public a m1529o(DialogInterface.OnKeyListener onKeyListener) {
            this.f1500a.f1356u = onKeyListener;
            return this;
        }

        /* renamed from: p */
        public a m1530p(int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1344i = c0485f.f1336a.getText(i11);
            this.f1500a.f1346k = onClickListener;
            return this;
        }

        /* renamed from: q */
        public a m1531q(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1344i = charSequence;
            c0485f.f1346k = onClickListener;
            return this;
        }

        /* renamed from: r */
        public a m1532r(ListAdapter listAdapter, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1358w = listAdapter;
            c0485f.f1359x = onClickListener;
            c0485f.f1329I = i11;
            c0485f.f1328H = true;
            return this;
        }

        /* renamed from: s */
        public a m1533s(int i11) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1341f = c0485f.f1336a.getText(i11);
            return this;
        }

        /* renamed from: t */
        public a m1534t(CharSequence charSequence) {
            this.f1500a.f1341f = charSequence;
            return this;
        }

        /* renamed from: u */
        public a m1535u(View view) {
            AlertController.C0485f c0485f = this.f1500a;
            c0485f.f1361z = view;
            c0485f.f1360y = 0;
            c0485f.f1325E = false;
            return this;
        }

        /* renamed from: v */
        public DialogInterfaceC0516c m1536v() {
            DialogInterfaceC0516c dialogInterfaceC0516cM1515a = m1515a();
            dialogInterfaceC0516cM1515a.show();
            return dialogInterfaceC0516cM1515a;
        }

        public a(Context context, int i11) {
            this.f1500a = new AlertController.C0485f(new ContextThemeWrapper(context, DialogInterfaceC0516c.m1512m(context, i11)));
            this.f1501b = i11;
        }
    }

    public DialogInterfaceC0516c(Context context, int i11) {
        super(context, m1512m(context, i11));
        this.f1499f = new AlertController(getContext(), this, getWindow());
    }

    /* renamed from: m */
    public static int m1512m(Context context, int i11) {
        if (((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE) >= 1) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC18815a.f54471l, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: k */
    public Button m1513k(int i11) {
        return this.f1499f.m1305c(i11);
    }

    /* renamed from: l */
    public ListView m1514l() {
        return this.f1499f.m1307e();
    }

    @Override // androidx.appcompat.app.DialogC0526m, androidx.view.DialogC0446j, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1499f.m1308f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (this.f1499f.m1309h(i11, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (this.f1499f.m1310i(i11, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC0526m, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1499f.m1319r(charSequence);
    }
}
