package com.alibaba.felin.optional.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p454oa.AbstractC19613c;
import p549ra.AbstractC20712b;
import p549ra.AbstractC20714d;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;
import p549ra.AbstractC20719i;
import p621ta.AbstractDialogC21823a;
import p621ta.C21825c;

/* loaded from: classes4.dex */
public class MaterialDialog extends AbstractDialogC21823a implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: b */
    public final MDRootLayout f15452b;

    /* renamed from: c */
    public final C4417d f15453c;

    /* renamed from: d */
    public ListView f15454d;

    /* renamed from: e */
    public ImageView f15455e;

    /* renamed from: f */
    public TextView f15456f;

    /* renamed from: g */
    public View f15457g;

    /* renamed from: h */
    public FrameLayout f15458h;

    /* renamed from: i */
    public ProgressBar f15459i;

    /* renamed from: j */
    public TextView f15460j;

    /* renamed from: k */
    public TextView f15461k;

    /* renamed from: l */
    public TextView f15462l;

    /* renamed from: m */
    public EditText f15463m;

    /* renamed from: n */
    public TextView f15464n;

    /* renamed from: o */
    public MDButton f15465o;

    /* renamed from: p */
    public MDButton f15466p;

    /* renamed from: q */
    public MDButton f15467q;

    /* renamed from: r */
    public ListType f15468r;

    /* renamed from: s */
    public List f15469s;

    /* renamed from: t */
    public final Handler f15470t;

    public static class DialogException extends WindowManager.BadTokenException {
        public DialogException(String str) {
            super(str);
        }
    }

    public enum ListType {
        REGULAR,
        SINGLE,
        MULTI;

        public static int getLayoutForType(ListType listType) {
            int i11 = C4416c.f15476b[listType.ordinal()];
            if (i11 == 1) {
                return AbstractC20718h.f61057f;
            }
            if (i11 == 2) {
                return AbstractC20718h.f61059h;
            }
            if (i11 == 3) {
                return AbstractC20718h.f61058g;
            }
            throw new IllegalArgumentException("Not a valid list type");
        }
    }

    public static class NotImplementedException extends Error {
        public NotImplementedException(String str) {
            super(str);
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC4414a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$a$a */
        public class a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ int f15472a;

            public a(int i11) {
                this.f15472a = i11;
            }

            @Override // java.lang.Runnable
            public void run() {
                MaterialDialog.this.f15454d.requestFocus();
                MaterialDialog.this.f15454d.setSelection(this.f15472a);
            }
        }

        public ViewTreeObserverOnGlobalLayoutListenerC4414a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int iIntValue;
            MaterialDialog.this.f15454d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            MaterialDialog materialDialog = MaterialDialog.this;
            ListType listType = materialDialog.f15468r;
            ListType listType2 = ListType.SINGLE;
            if (listType == listType2 || listType == ListType.MULTI) {
                if (listType == listType2) {
                    iIntValue = materialDialog.f15453c.f15480D;
                    if (iIntValue < 0) {
                        return;
                    }
                } else {
                    Integer[] numArr = materialDialog.f15453c.f15481E;
                    if (numArr == null || numArr.length == 0) {
                        return;
                    }
                    List listAsList = Arrays.asList(numArr);
                    Collections.sort(listAsList);
                    iIntValue = ((Integer) listAsList.get(0)).intValue();
                }
                if (MaterialDialog.this.f15454d.getLastVisiblePosition() < iIntValue) {
                    int lastVisiblePosition = iIntValue - ((MaterialDialog.this.f15454d.getLastVisiblePosition() - MaterialDialog.this.f15454d.getFirstVisiblePosition()) / 2);
                    MaterialDialog.this.f15454d.post(new a(lastVisiblePosition >= 0 ? lastVisiblePosition : 0));
                }
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$b */
    public class C4415b implements TextWatcher {
        public C4415b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            MaterialDialog materialDialog = MaterialDialog.this;
            C4417d c4417d = materialDialog.f15453c;
            if (c4417d.f15520i0) {
                c4417d.getClass();
                throw null;
            }
            if (!c4417d.f15508c0) {
                materialDialog.m18494d(DialogAction.POSITIVE).setEnabled(charSequence.toString().trim().length() > 0);
            }
            MaterialDialog materialDialog2 = MaterialDialog.this;
            if (materialDialog2.f15453c.f15518h0 > 0) {
                View viewM18494d = materialDialog2.m18494d(DialogAction.POSITIVE);
                int length = charSequence.length();
                MaterialDialog materialDialog3 = MaterialDialog.this;
                C4417d c4417d2 = materialDialog3.f15453c;
                if (length > c4417d2.f15518h0) {
                    materialDialog3.f15464n.setTextColor(c4417d2.f15503a.getResources().getColor(AbstractC20714d.f61005a));
                    viewM18494d.setEnabled(false);
                } else {
                    materialDialog3.f15464n.setTextColor(c4417d2.f15503a.getResources().getColor(AbstractC20714d.f61007c));
                    if (MaterialDialog.this.f15463m.getText().toString().length() > 0) {
                        viewM18494d.setEnabled(true);
                    }
                }
                MaterialDialog materialDialog4 = MaterialDialog.this;
                materialDialog4.f15464n.setText(materialDialog4.f15453c.f15503a.getString(AbstractC20719i.f61068a, Integer.valueOf(charSequence.length()), Integer.valueOf(MaterialDialog.this.f15453c.f15518h0)));
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$c */
    public static /* synthetic */ class C4416c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15475a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f15476b;

        static {
            int[] iArr = new int[ListType.values().length];
            f15476b = iArr;
            try {
                iArr[ListType.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15476b[ListType.SINGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15476b[ListType.MULTI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DialogAction.values().length];
            f15475a = iArr2;
            try {
                iArr2[DialogAction.NEUTRAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15475a[DialogAction.NEGATIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15475a[DialogAction.POSITIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$d */
    public static class C4417d {

        /* renamed from: A */
        public Theme f15477A;

        /* renamed from: B */
        public boolean f15478B;

        /* renamed from: C */
        public float f15479C;

        /* renamed from: D */
        public int f15480D;

        /* renamed from: E */
        public Integer[] f15481E;

        /* renamed from: F */
        public boolean f15482F;

        /* renamed from: G */
        public Typeface f15483G;

        /* renamed from: H */
        public Typeface f15484H;

        /* renamed from: I */
        public boolean f15485I;

        /* renamed from: J */
        public Drawable f15486J;

        /* renamed from: K */
        public boolean f15487K;

        /* renamed from: L */
        public int f15488L;

        /* renamed from: M */
        public ListAdapter f15489M;

        /* renamed from: N */
        public DialogInterface.OnDismissListener f15490N;

        /* renamed from: O */
        public DialogInterface.OnCancelListener f15491O;

        /* renamed from: P */
        public DialogInterface.OnKeyListener f15492P;

        /* renamed from: Q */
        public DialogInterface.OnShowListener f15493Q;

        /* renamed from: R */
        public boolean f15494R;

        /* renamed from: S */
        public boolean f15495S;

        /* renamed from: T */
        public int f15496T;

        /* renamed from: U */
        public int f15497U;

        /* renamed from: V */
        public int f15498V;

        /* renamed from: W */
        public boolean f15499W;

        /* renamed from: X */
        public boolean f15500X;

        /* renamed from: Y */
        public int f15501Y;

        /* renamed from: Z */
        public int f15502Z;

        /* renamed from: a */
        public final Context f15503a;

        /* renamed from: a0 */
        public CharSequence f15504a0;

        /* renamed from: b */
        public CharSequence f15505b;

        /* renamed from: b0 */
        public CharSequence f15506b0;

        /* renamed from: c */
        public GravityEnum f15507c;

        /* renamed from: c0 */
        public boolean f15508c0;

        /* renamed from: d */
        public GravityEnum f15509d;

        /* renamed from: d0 */
        public int f15510d0;

        /* renamed from: e */
        public GravityEnum f15511e;

        /* renamed from: e0 */
        public boolean f15512e0;

        /* renamed from: f */
        public GravityEnum f15513f;

        /* renamed from: f0 */
        public boolean f15514f0;

        /* renamed from: g */
        public GravityEnum f15515g;

        /* renamed from: g0 */
        public boolean f15516g0;

        /* renamed from: h */
        public int f15517h;

        /* renamed from: h0 */
        public int f15518h0;

        /* renamed from: i */
        public int f15519i;

        /* renamed from: i0 */
        public boolean f15520i0;

        /* renamed from: j */
        public CharSequence f15521j;

        /* renamed from: j0 */
        public boolean f15522j0;

        /* renamed from: k */
        public CharSequence[] f15523k;

        /* renamed from: k0 */
        public boolean f15524k0;

        /* renamed from: l */
        public CharSequence f15525l;

        /* renamed from: l0 */
        public boolean f15526l0;

        /* renamed from: m */
        public CharSequence f15527m;

        /* renamed from: m0 */
        public int f15528m0;

        /* renamed from: n */
        public CharSequence f15529n;

        /* renamed from: n0 */
        public int f15530n0;

        /* renamed from: o */
        public View f15531o;

        /* renamed from: o0 */
        public int f15532o0;

        /* renamed from: p */
        public int f15533p;

        /* renamed from: p0 */
        public int f15534p0;

        /* renamed from: q */
        public int f15535q;

        /* renamed from: q0 */
        public int f15536q0;

        /* renamed from: r */
        public int f15537r;

        /* renamed from: s */
        public int f15538s;

        /* renamed from: t */
        public AbstractC4418e f15539t;

        /* renamed from: u */
        public InterfaceC4419f f15540u;

        /* renamed from: v */
        public InterfaceC4421h f15541v;

        /* renamed from: w */
        public InterfaceC4420g f15542w;

        /* renamed from: x */
        public InterfaceC4419f f15543x;

        /* renamed from: y */
        public boolean f15544y;

        /* renamed from: z */
        public boolean f15545z;

        public C4417d(Context context) {
            GravityEnum gravityEnum = GravityEnum.START;
            this.f15507c = gravityEnum;
            this.f15509d = gravityEnum;
            this.f15511e = GravityEnum.END;
            this.f15513f = gravityEnum;
            this.f15515g = gravityEnum;
            this.f15517h = -1;
            this.f15519i = -1;
            this.f15544y = false;
            this.f15545z = false;
            Theme theme = Theme.LIGHT;
            this.f15477A = theme;
            this.f15478B = true;
            this.f15479C = 1.2f;
            this.f15480D = -1;
            this.f15481E = null;
            this.f15482F = true;
            this.f15488L = -1;
            this.f15501Y = -2;
            this.f15502Z = 0;
            this.f15510d0 = -1;
            this.f15512e0 = true;
            this.f15514f0 = true;
            this.f15516g0 = true;
            this.f15518h0 = -1;
            this.f15522j0 = false;
            this.f15524k0 = false;
            this.f15526l0 = false;
            this.f15503a = context;
            int iM18562h = AbstractC4428c.m18562h(context, AbstractC20712b.f60978a, context.getResources().getColor(AbstractC20714d.f61006b));
            this.f15533p = iM18562h;
            int iM18562h2 = AbstractC4428c.m18562h(context, R.attr.colorAccent, iM18562h);
            this.f15533p = iM18562h2;
            this.f15535q = iM18562h2;
            this.f15537r = iM18562h2;
            this.f15538s = iM18562h2;
            this.f15477A = AbstractC4428c.m18558d(AbstractC4428c.m18561g(context, R.attr.textColorPrimary)) ? theme : Theme.DARK;
            m18508e();
            this.f15507c = AbstractC4428c.m18567m(context, AbstractC20712b.f61001x, this.f15507c);
            this.f15509d = AbstractC4428c.m18567m(context, AbstractC20712b.f60987j, this.f15509d);
            this.f15511e = AbstractC4428c.m18567m(context, AbstractC20712b.f60984g, this.f15511e);
            this.f15513f = AbstractC4428c.m18567m(context, AbstractC20712b.f60995r, this.f15513f);
            this.f15515g = AbstractC4428c.m18567m(context, AbstractC20712b.f60985h, this.f15515g);
        }

        /* renamed from: a */
        public C4417d m18504a(boolean z11) {
            this.f15482F = z11;
            return this;
        }

        /* renamed from: b */
        public MaterialDialog m18505b() {
            return new MaterialDialog(this);
        }

        /* renamed from: c */
        public C4417d m18506c(AbstractC4418e abstractC4418e) {
            this.f15539t = abstractC4418e;
            return this;
        }

        /* renamed from: d */
        public C4417d m18507d(boolean z11) {
            this.f15478B = z11;
            return this;
        }

        /* renamed from: e */
        public final void m18508e() {
            if (C21825c.m69744b(false) == null) {
                return;
            }
            C21825c c21825cM69743a = C21825c.m69743a();
            if (c21825cM69743a.f64839a) {
                this.f15477A = Theme.DARK;
            }
            int i11 = c21825cM69743a.f64840b;
            if (i11 != 0) {
                this.f15517h = i11;
            }
            int i12 = c21825cM69743a.f64841c;
            if (i12 != 0) {
                this.f15519i = i12;
            }
            int i13 = c21825cM69743a.f64842d;
            if (i13 != 0) {
                this.f15535q = i13;
            }
            int i14 = c21825cM69743a.f64843e;
            if (i14 != 0) {
                this.f15538s = i14;
            }
            int i15 = c21825cM69743a.f64844f;
            if (i15 != 0) {
                this.f15537r = i15;
            }
            int i16 = c21825cM69743a.f64846h;
            if (i16 != 0) {
                this.f15498V = i16;
            }
            Drawable drawable = c21825cM69743a.f64847i;
            if (drawable != null) {
                this.f15486J = drawable;
            }
            int i17 = c21825cM69743a.f64848j;
            if (i17 != 0) {
                this.f15497U = i17;
            }
            int i18 = c21825cM69743a.f64849k;
            if (i18 != 0) {
                this.f15496T = i18;
            }
            int i19 = c21825cM69743a.f64851m;
            if (i19 != 0) {
                this.f15530n0 = i19;
            }
            int i21 = c21825cM69743a.f64850l;
            if (i21 != 0) {
                this.f15528m0 = i21;
            }
            int i22 = c21825cM69743a.f64852n;
            if (i22 != 0) {
                this.f15532o0 = i22;
            }
            int i23 = c21825cM69743a.f64853o;
            if (i23 != 0) {
                this.f15534p0 = i23;
            }
            int i24 = c21825cM69743a.f64854p;
            if (i24 != 0) {
                this.f15536q0 = i24;
            }
            int i25 = c21825cM69743a.f64845g;
            if (i25 != 0) {
                this.f15533p = i25;
            }
            this.f15507c = c21825cM69743a.f64855q;
            this.f15509d = c21825cM69743a.f64856r;
            this.f15511e = c21825cM69743a.f64857s;
            this.f15513f = c21825cM69743a.f64858t;
            this.f15515g = c21825cM69743a.f64859u;
        }

        /* renamed from: f */
        public C4417d m18509f(int i11) {
            m18510g(this.f15503a.getText(i11));
            return this;
        }

        /* renamed from: g */
        public C4417d m18510g(CharSequence charSequence) {
            this.f15521j = charSequence;
            return this;
        }

        /* renamed from: h */
        public C4417d m18511h(View view, boolean z11) {
            this.f15531o = view;
            this.f15495S = z11;
            return this;
        }

        /* renamed from: i */
        public C4417d m18512i(DialogInterface.OnDismissListener onDismissListener) {
            this.f15490N = onDismissListener;
            return this;
        }

        /* renamed from: j */
        public final Context m18513j() {
            return this.f15503a;
        }

        /* renamed from: k */
        public C4417d m18514k(Drawable drawable) {
            this.f15486J = drawable;
            return this;
        }

        /* renamed from: l */
        public C4417d m18515l(CharSequence[] charSequenceArr) {
            this.f15523k = charSequenceArr;
            return this;
        }

        /* renamed from: m */
        public C4417d m18516m(InterfaceC4419f interfaceC4419f) {
            this.f15540u = interfaceC4419f;
            this.f15541v = null;
            this.f15542w = null;
            return this;
        }

        /* renamed from: n */
        public C4417d m18517n(Integer[] numArr, InterfaceC4420g interfaceC4420g) {
            this.f15481E = numArr;
            this.f15540u = null;
            this.f15541v = null;
            this.f15542w = interfaceC4420g;
            return this;
        }

        /* renamed from: o */
        public C4417d m18518o(int i11, InterfaceC4421h interfaceC4421h) {
            this.f15480D = i11;
            this.f15540u = null;
            this.f15541v = interfaceC4421h;
            this.f15542w = null;
            return this;
        }

        /* renamed from: p */
        public C4417d m18519p(int i11) {
            return m18520q(this.f15503a.getText(i11));
        }

        /* renamed from: q */
        public C4417d m18520q(CharSequence charSequence) {
            this.f15529n = charSequence;
            return this;
        }

        /* renamed from: r */
        public C4417d m18521r(int i11) {
            m18522s(this.f15503a.getText(i11));
            return this;
        }

        /* renamed from: s */
        public C4417d m18522s(CharSequence charSequence) {
            this.f15525l = charSequence;
            return this;
        }

        /* renamed from: t */
        public MaterialDialog m18523t() {
            MaterialDialog materialDialogM18505b = m18505b();
            materialDialogM18505b.show();
            return materialDialogM18505b;
        }

        /* renamed from: u */
        public C4417d m18524u(DialogInterface.OnShowListener onShowListener) {
            this.f15493Q = onShowListener;
            return this;
        }

        /* renamed from: v */
        public C4417d m18525v(CharSequence charSequence) {
            this.f15505b = charSequence;
            return this;
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$e */
    public static abstract class AbstractC4418e {
        /* renamed from: a */
        public void mo18526a(MaterialDialog materialDialog) {
        }

        /* renamed from: b */
        public void mo18527b(MaterialDialog materialDialog) {
        }

        /* renamed from: c */
        public void mo18528c(MaterialDialog materialDialog) {
        }

        public final Object clone() {
            return super.clone();
        }

        public final boolean equals(Object obj) {
            return super.equals(obj);
        }

        public final int hashCode() {
            return super.hashCode();
        }

        public final String toString() {
            return super.toString();
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$f */
    public interface InterfaceC4419f {
        /* renamed from: a */
        void mo18529a(MaterialDialog materialDialog, View view, int i11, CharSequence charSequence);
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$g */
    public interface InterfaceC4420g {
        /* renamed from: a */
        boolean mo18530a(MaterialDialog materialDialog, Integer[] numArr, CharSequence[] charSequenceArr);
    }

    /* renamed from: com.alibaba.felin.optional.dialog.MaterialDialog$h */
    public interface InterfaceC4421h {
        /* renamed from: a */
        boolean mo18531a(MaterialDialog materialDialog, View view, int i11, CharSequence charSequence);
    }

    public MaterialDialog(C4417d c4417d) {
        super(c4417d.f15503a, AbstractC4427b.m18551c(c4417d));
        this.f15470t = new Handler();
        this.f15453c = c4417d;
        this.f15452b = (MDRootLayout) LayoutInflater.from(c4417d.f15503a).inflate(AbstractC4427b.m18550b(c4417d), (ViewGroup) null);
        AbstractC4427b.m18552d(this);
    }

    /* renamed from: c */
    public final void m18493c() {
        ListView listView = this.f15454d;
        if (listView == null) {
            return;
        }
        listView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC4414a());
    }

    /* renamed from: d */
    public final View m18494d(DialogAction dialogAction) {
        int i11 = C4416c.f15475a[dialogAction.ordinal()];
        return i11 != 1 ? i11 != 2 ? this.f15452b.findViewById(AbstractC20717g.f61028c) : this.f15452b.findViewById(AbstractC20717g.f61026a) : this.f15452b.findViewById(AbstractC20717g.f61027b);
    }

    /* renamed from: e */
    public Drawable m18495e(DialogAction dialogAction, boolean z11) {
        if (z11) {
            C4417d c4417d = this.f15453c;
            if (c4417d.f15530n0 != 0) {
                return AbstractC1576a.m7004f(c4417d.f15503a.getResources(), this.f15453c.f15530n0, null);
            }
            Drawable drawableM18565k = AbstractC4428c.m18565k(c4417d.f15503a, AbstractC20712b.f60983f);
            return drawableM18565k != null ? drawableM18565k : AbstractC4428c.m18565k(getContext(), AbstractC20712b.f60983f);
        }
        int i11 = C4416c.f15475a[dialogAction.ordinal()];
        if (i11 == 1) {
            C4417d c4417d2 = this.f15453c;
            if (c4417d2.f15534p0 != 0) {
                return AbstractC1576a.m7004f(c4417d2.f15503a.getResources(), this.f15453c.f15534p0, null);
            }
            Drawable drawableM18565k2 = AbstractC4428c.m18565k(c4417d2.f15503a, AbstractC20712b.f60981d);
            return drawableM18565k2 != null ? drawableM18565k2 : AbstractC4428c.m18565k(getContext(), AbstractC20712b.f60981d);
        }
        if (i11 != 2) {
            C4417d c4417d3 = this.f15453c;
            if (c4417d3.f15532o0 != 0) {
                return AbstractC1576a.m7004f(c4417d3.f15503a.getResources(), this.f15453c.f15532o0, null);
            }
            Drawable drawableM18565k3 = AbstractC4428c.m18565k(c4417d3.f15503a, AbstractC20712b.f60982e);
            return drawableM18565k3 != null ? drawableM18565k3 : AbstractC4428c.m18565k(getContext(), AbstractC20712b.f60982e);
        }
        C4417d c4417d4 = this.f15453c;
        if (c4417d4.f15536q0 != 0) {
            return AbstractC1576a.m7004f(c4417d4.f15503a.getResources(), this.f15453c.f15536q0, null);
        }
        Drawable drawableM18565k4 = AbstractC4428c.m18565k(c4417d4.f15503a, AbstractC20712b.f60980c);
        return drawableM18565k4 != null ? drawableM18565k4 : AbstractC4428c.m18565k(getContext(), AbstractC20712b.f60980c);
    }

    /* renamed from: f */
    public final EditText m18496f() {
        return this.f15463m;
    }

    /* renamed from: g */
    public final Drawable m18497g() {
        C4417d c4417d = this.f15453c;
        if (c4417d.f15528m0 != 0) {
            return AbstractC1576a.m7004f(c4417d.f15503a.getResources(), this.f15453c.f15528m0, null);
        }
        Drawable drawableM18565k = AbstractC4428c.m18565k(c4417d.f15503a, AbstractC20712b.f60996s);
        return drawableM18565k != null ? drawableM18565k : AbstractC4428c.m18565k(getContext(), AbstractC20712b.f60996s);
    }

    /* renamed from: h */
    public final void m18498h() {
        C4417d c4417d = this.f15453c;
        CharSequence[] charSequenceArr = c4417d.f15523k;
        if ((charSequenceArr == null || charSequenceArr.length == 0) && c4417d.f15489M == null) {
            return;
        }
        this.f15454d.setAdapter(c4417d.f15489M);
        if (this.f15468r == null && this.f15453c.f15543x == null) {
            return;
        }
        this.f15454d.setOnItemClickListener(this);
    }

    /* renamed from: i */
    public final boolean m18499i() {
        Collections.sort(this.f15469s);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f15469s.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f15453c.f15523k[((Integer) it.next()).intValue()]);
        }
        InterfaceC4420g interfaceC4420g = this.f15453c.f15542w;
        List list = this.f15469s;
        return interfaceC4420g.mo18530a(this, (Integer[]) list.toArray(new Integer[list.size()]), (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]));
    }

    /* renamed from: j */
    public final boolean m18500j(View view) {
        C4417d c4417d = this.f15453c;
        int i11 = c4417d.f15480D;
        return c4417d.f15541v.mo18531a(this, view, i11, i11 >= 0 ? c4417d.f15523k[i11] : null);
    }

    /* renamed from: k */
    public void m18501k() {
        EditText editText = this.f15463m;
        if (editText == null) {
            return;
        }
        editText.addTextChangedListener(new C4415b());
    }

    /* renamed from: l */
    public final void m18502l(CharSequence[] charSequenceArr) {
        C4417d c4417d = this.f15453c;
        ListAdapter listAdapter = c4417d.f15489M;
        if (listAdapter == null) {
            throw new IllegalStateException("This MaterialDialog instance does not yet have an adapter set to it. You cannot use setItems().");
        }
        if (!(listAdapter instanceof C4429d)) {
            throw new IllegalStateException("When using a custom adapter, setItems() cannot be used. Set items through the adapter instead.");
        }
        c4417d.f15489M = new C4429d(this, ListType.getLayoutForType(this.f15468r), AbstractC20717g.f61049x, charSequenceArr);
        C4417d c4417d2 = this.f15453c;
        c4417d2.f15523k = charSequenceArr;
        this.f15454d.setAdapter(c4417d2.f15489M);
    }

    /* renamed from: m */
    public final void m18503m(TextView textView, Typeface typeface) {
        if (typeface == null) {
            return;
        }
        textView.setPaintFlags(textView.getPaintFlags() | 128);
        textView.setTypeface(typeface);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = C4416c.f15475a[((DialogAction) view.getTag()).ordinal()];
        if (i11 == 1) {
            AbstractC4418e abstractC4418e = this.f15453c.f15539t;
            if (abstractC4418e != null) {
                abstractC4418e.mo18527b(this);
            }
            if (this.f15453c.f15482F) {
                dismiss();
                return;
            }
            return;
        }
        if (i11 == 2) {
            AbstractC4418e abstractC4418e2 = this.f15453c.f15539t;
            if (abstractC4418e2 != null) {
                abstractC4418e2.mo18526a(this);
            }
            if (this.f15453c.f15482F) {
                dismiss();
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        AbstractC4418e abstractC4418e3 = this.f15453c.f15539t;
        if (abstractC4418e3 != null) {
            abstractC4418e3.mo18528c(this);
        }
        if (this.f15453c.f15541v != null) {
            m18500j(view);
        }
        if (this.f15453c.f15542w != null) {
            m18499i();
        }
        this.f15453c.getClass();
        if (this.f15453c.f15482F) {
            dismiss();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        C4417d c4417d = this.f15453c;
        if (c4417d.f15543x != null) {
            this.f15453c.f15543x.mo18529a(this, view, i11, view instanceof TextView ? ((TextView) view).getText() : null);
            return;
        }
        ListType listType = this.f15468r;
        if (listType == null || listType == ListType.REGULAR) {
            if (c4417d.f15482F) {
                dismiss();
            }
            C4417d c4417d2 = this.f15453c;
            c4417d2.f15540u.mo18529a(this, view, i11, c4417d2.f15523k[i11]);
            return;
        }
        boolean zM18500j = true;
        if (listType == ListType.MULTI) {
            boolean zContains = this.f15469s.contains(Integer.valueOf(i11));
            CheckBox checkBox = (CheckBox) ((LinearLayout) view).getChildAt(0);
            if (zContains) {
                this.f15469s.remove(Integer.valueOf(i11));
                checkBox.setChecked(false);
                if (this.f15453c.f15544y) {
                    m18499i();
                    return;
                }
                return;
            }
            this.f15469s.add(Integer.valueOf(i11));
            if (!this.f15453c.f15544y) {
                checkBox.setChecked(true);
                return;
            } else if (m18499i()) {
                checkBox.setChecked(true);
                return;
            } else {
                this.f15469s.remove(Integer.valueOf(i11));
                return;
            }
        }
        if (listType == ListType.SINGLE) {
            if (c4417d.f15482F && c4417d.f15525l == null) {
                dismiss();
                this.f15453c.f15480D = i11;
                m18500j(view);
                zM18500j = false;
            } else if (c4417d.f15545z) {
                int i12 = c4417d.f15480D;
                c4417d.f15480D = i11;
                zM18500j = m18500j(view);
                this.f15453c.f15480D = i12;
            }
            if (zM18500j) {
                C4417d c4417d3 = this.f15453c;
                if (c4417d3.f15480D != i11) {
                    c4417d3.f15480D = i11;
                    ((C4429d) c4417d3.f15489M).notifyDataSetChanged();
                }
            }
        }
    }

    @Override // p621ta.AbstractDialogC21823a, android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        super.onShow(dialogInterface);
        if (this.f15463m != null) {
            AbstractC4428c.m18569o(this, this.f15453c);
            if (this.f15463m.getText().length() > 0) {
                EditText editText = this.f15463m;
                editText.setSelection(editText.getText().length());
            }
        }
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        if (this.f15463m != null) {
            AbstractC4428c.m18557c(this, this.f15453c);
        }
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.f15456f.setText(charSequence);
    }

    @Override // android.app.Dialog
    public void show() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Dialogs can only be shown from the UI thread.");
        }
        try {
            super.show();
        } catch (RuntimeException e11) {
            AbstractC19613c.m62631b("MaterialDialog", e11);
        }
    }
}
