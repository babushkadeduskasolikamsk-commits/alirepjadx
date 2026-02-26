package com.alibaba.felin.optional.dialog;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import java.util.ArrayList;
import java.util.Arrays;
import p549ra.AbstractC20712b;
import p549ra.AbstractC20715e;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20718h;
import p549ra.AbstractC20720j;
import p621ta.AbstractC21824b;
import p621ta.AbstractC21826d;
import p809z9.C23375a;

/* renamed from: com.alibaba.felin.optional.dialog.b */
/* loaded from: classes4.dex */
public abstract class AbstractC4427b {
    /* renamed from: a */
    public static ColorStateList m18549a(Context context, int i11) {
        int iM18561g = AbstractC4428c.m18561g(context, R.attr.textColorPrimary);
        if (i11 == 0) {
            i11 = iM18561g;
        }
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{AbstractC4428c.m18555a(i11, 0.4f), i11});
    }

    /* renamed from: b */
    public static int m18550b(MaterialDialog.C4417d c4417d) {
        if (c4417d.f15531o != null) {
            return AbstractC20718h.f61053b;
        }
        CharSequence[] charSequenceArr = c4417d.f15523k;
        return ((charSequenceArr == null || charSequenceArr.length <= 0) && c4417d.f15489M == null) ? c4417d.f15501Y > -2 ? AbstractC20718h.f61055d : c4417d.f15499W ? AbstractC20718h.f61056e : AbstractC20718h.f61052a : AbstractC20718h.f61054c;
    }

    /* renamed from: c */
    public static int m18551c(MaterialDialog.C4417d c4417d) {
        Context context = c4417d.f15503a;
        int i11 = AbstractC20712b.f60988k;
        Theme theme = c4417d.f15477A;
        Theme theme2 = Theme.DARK;
        boolean zM18560f = AbstractC4428c.m18560f(context, i11, theme == theme2);
        if (!zM18560f) {
            theme2 = Theme.LIGHT;
        }
        c4417d.f15477A = theme2;
        return zM18560f ? AbstractC20720j.f61075a : AbstractC20720j.f61076b;
    }

    /* renamed from: d */
    public static void m18552d(MaterialDialog materialDialog) {
        CharSequence[] charSequenceArr;
        CharSequence charSequence;
        MaterialDialog.C4417d c4417d = materialDialog.f15453c;
        if (!c4417d.f15485I) {
            if (c4417d.f15484H == null) {
                c4417d.f15484H = AbstractC21826d.m69745a(materialDialog.getContext(), "Roboto-Medium");
            }
            if (c4417d.f15483G == null) {
                c4417d.f15483G = AbstractC21826d.m69745a(materialDialog.getContext(), "Roboto-Regular");
            }
        }
        materialDialog.setCancelable(c4417d.f15478B);
        if (c4417d.f15497U == 0) {
            c4417d.f15497U = AbstractC4428c.m18561g(c4417d.f15503a, AbstractC20712b.f60979b);
        }
        int i11 = c4417d.f15497U;
        if (i11 != 0) {
            materialDialog.f15452b.setBackgroundColor(i11);
        }
        c4417d.f15535q = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f60999v, c4417d.f15535q);
        c4417d.f15538s = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f60998u, c4417d.f15538s);
        c4417d.f15537r = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f60997t, c4417d.f15537r);
        c4417d.f15533p = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f61002y, c4417d.f15533p);
        if (!c4417d.f15522j0) {
            int iM18561g = AbstractC4428c.m18561g(c4417d.f15503a, R.attr.textColorPrimary);
            int iM18562h = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f61000w, iM18561g);
            c4417d.f15517h = iM18562h;
            if (iM18562h == iM18561g) {
                if (AbstractC4428c.m18558d(iM18562h)) {
                    if (c4417d.f15477A == Theme.DARK) {
                        c4417d.f15517h = AbstractC4428c.m18561g(c4417d.f15503a, R.attr.textColorPrimaryInverse);
                    }
                } else if (c4417d.f15477A == Theme.LIGHT) {
                    c4417d.f15517h = AbstractC4428c.m18561g(c4417d.f15503a, R.attr.textColorPrimaryInverse);
                }
            }
        }
        if (!c4417d.f15524k0) {
            int iM18561g2 = AbstractC4428c.m18561g(c4417d.f15503a, R.attr.textColorSecondary);
            int iM18562h2 = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f60986i, iM18561g2);
            c4417d.f15519i = iM18562h2;
            if (iM18562h2 == iM18561g2) {
                if (AbstractC4428c.m18558d(iM18562h2)) {
                    if (c4417d.f15477A == Theme.DARK) {
                        c4417d.f15519i = AbstractC4428c.m18561g(c4417d.f15503a, R.attr.textColorSecondaryInverse);
                    }
                } else if (c4417d.f15477A == Theme.LIGHT) {
                    c4417d.f15519i = AbstractC4428c.m18561g(c4417d.f15503a, R.attr.textColorSecondaryInverse);
                }
            }
        }
        if (!c4417d.f15526l0) {
            c4417d.f15498V = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f60994q, c4417d.f15519i);
        }
        materialDialog.f15456f = (TextView) materialDialog.f15452b.findViewById(AbstractC20717g.f61049x);
        materialDialog.f15455e = (ImageView) materialDialog.f15452b.findViewById(AbstractC20717g.f61035j);
        materialDialog.f15457g = materialDialog.f15452b.findViewById(AbstractC20717g.f61050y);
        materialDialog.f15462l = (TextView) materialDialog.f15452b.findViewById(AbstractC20717g.f61029d);
        materialDialog.f15454d = (ListView) materialDialog.f15452b.findViewById(AbstractC20717g.f61030e);
        materialDialog.f15465o = (MDButton) materialDialog.f15452b.findViewById(AbstractC20717g.f61028c);
        materialDialog.f15466p = (MDButton) materialDialog.f15452b.findViewById(AbstractC20717g.f61027b);
        materialDialog.f15467q = (MDButton) materialDialog.f15452b.findViewById(AbstractC20717g.f61026a);
        materialDialog.f15465o.setVisibility(c4417d.f15525l != null ? 0 : 8);
        materialDialog.f15466p.setVisibility(c4417d.f15527m != null ? 0 : 8);
        materialDialog.f15467q.setVisibility(c4417d.f15529n != null ? 0 : 8);
        if (c4417d.f15486J != null) {
            materialDialog.f15455e.setVisibility(0);
            materialDialog.f15455e.setImageDrawable(c4417d.f15486J);
        } else {
            Drawable drawableM18565k = AbstractC4428c.m18565k(c4417d.f15503a, AbstractC20712b.f60991n);
            if (drawableM18565k != null) {
                materialDialog.f15455e.setVisibility(0);
                materialDialog.f15455e.setImageDrawable(drawableM18565k);
            } else {
                materialDialog.f15455e.setVisibility(8);
            }
        }
        int dimensionPixelSize = c4417d.f15488L;
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = AbstractC4428c.m18563i(c4417d.f15503a, AbstractC20712b.f60993p);
        }
        if (c4417d.f15487K || AbstractC4428c.m18559e(c4417d.f15503a, AbstractC20712b.f60992o)) {
            dimensionPixelSize = c4417d.f15503a.getResources().getDimensionPixelSize(AbstractC20715e.f61016i);
        }
        if (dimensionPixelSize > -1) {
            materialDialog.f15455e.setAdjustViewBounds(true);
            materialDialog.f15455e.setMaxHeight(dimensionPixelSize);
            materialDialog.f15455e.setMaxWidth(dimensionPixelSize);
            materialDialog.f15455e.requestLayout();
        }
        int iM18562h3 = AbstractC4428c.m18562h(c4417d.f15503a, AbstractC20712b.f60990m, AbstractC4428c.m18561g(materialDialog.getContext(), AbstractC20712b.f60989l));
        c4417d.f15496T = iM18562h3;
        materialDialog.f15452b.setDividerColor(iM18562h3);
        CharSequence charSequence2 = c4417d.f15505b;
        if (charSequence2 == null) {
            materialDialog.f15457g.setVisibility(8);
        } else {
            materialDialog.f15456f.setText(charSequence2);
            materialDialog.m18503m(materialDialog.f15456f, c4417d.f15484H);
            materialDialog.f15456f.setTextColor(c4417d.f15517h);
            materialDialog.f15456f.setGravity(c4417d.f15507c.getGravityInt());
            materialDialog.f15456f.setTextAlignment(c4417d.f15507c.getTextAlignment());
        }
        TextView textView = materialDialog.f15462l;
        if (textView != null && (charSequence = c4417d.f15521j) != null) {
            textView.setText(charSequence);
            materialDialog.f15462l.setMovementMethod(new LinkMovementMethod());
            materialDialog.m18503m(materialDialog.f15462l, c4417d.f15483G);
            materialDialog.f15462l.setLineSpacing(0.0f, c4417d.f15479C);
            int i12 = c4417d.f15535q;
            if (i12 == 0) {
                materialDialog.f15462l.setLinkTextColor(AbstractC4428c.m18561g(materialDialog.getContext(), R.attr.textColorPrimary));
            } else {
                materialDialog.f15462l.setLinkTextColor(i12);
            }
            materialDialog.f15462l.setTextColor(c4417d.f15519i);
            materialDialog.f15462l.setGravity(c4417d.f15509d.getGravityInt());
            materialDialog.f15462l.setTextAlignment(c4417d.f15509d.getTextAlignment());
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        materialDialog.f15452b.setButtonGravity(c4417d.f15515g);
        materialDialog.f15452b.setButtonStackedGravity(c4417d.f15511e);
        materialDialog.f15452b.setForceStack(c4417d.f15494R);
        boolean zM18560f = AbstractC4428c.m18560f(c4417d.f15503a, R.attr.textAllCaps, true);
        if (zM18560f) {
            zM18560f = AbstractC4428c.m18560f(c4417d.f15503a, AbstractC20712b.f60977A, true);
        }
        MDButton mDButton = materialDialog.f15465o;
        materialDialog.m18503m(mDButton, c4417d.f15484H);
        mDButton.setAllCapsCompat(zM18560f);
        mDButton.setText(c4417d.f15525l);
        mDButton.setTextColor(m18549a(c4417d.f15503a, c4417d.f15535q));
        MDButton mDButton2 = materialDialog.f15465o;
        DialogAction dialogAction = DialogAction.POSITIVE;
        mDButton2.setStackedSelector(materialDialog.m18495e(dialogAction, true));
        materialDialog.f15465o.setDefaultSelector(materialDialog.m18495e(dialogAction, false));
        materialDialog.f15465o.setTag(dialogAction);
        materialDialog.f15465o.setOnClickListener(materialDialog);
        materialDialog.f15465o.setVisibility(0);
        MDButton mDButton3 = materialDialog.f15467q;
        materialDialog.m18503m(mDButton3, c4417d.f15484H);
        mDButton3.setAllCapsCompat(zM18560f);
        mDButton3.setText(c4417d.f15529n);
        mDButton3.setTextColor(m18549a(c4417d.f15503a, c4417d.f15537r));
        MDButton mDButton4 = materialDialog.f15467q;
        DialogAction dialogAction2 = DialogAction.NEGATIVE;
        mDButton4.setStackedSelector(materialDialog.m18495e(dialogAction2, true));
        materialDialog.f15467q.setDefaultSelector(materialDialog.m18495e(dialogAction2, false));
        materialDialog.f15467q.setTag(dialogAction2);
        materialDialog.f15467q.setOnClickListener(materialDialog);
        materialDialog.f15467q.setVisibility(0);
        MDButton mDButton5 = materialDialog.f15466p;
        materialDialog.m18503m(mDButton5, c4417d.f15484H);
        mDButton5.setAllCapsCompat(zM18560f);
        mDButton5.setText(c4417d.f15527m);
        mDButton5.setTextColor(m18549a(c4417d.f15503a, c4417d.f15538s));
        MDButton mDButton6 = materialDialog.f15466p;
        DialogAction dialogAction3 = DialogAction.NEUTRAL;
        mDButton6.setStackedSelector(materialDialog.m18495e(dialogAction3, true));
        materialDialog.f15466p.setDefaultSelector(materialDialog.m18495e(dialogAction3, false));
        materialDialog.f15466p.setTag(dialogAction3);
        materialDialog.f15466p.setOnClickListener(materialDialog);
        materialDialog.f15466p.setVisibility(0);
        if (c4417d.f15542w != null) {
            materialDialog.f15469s = new ArrayList();
        }
        ListView listView = materialDialog.f15454d;
        if (listView != null && (((charSequenceArr = c4417d.f15523k) != null && charSequenceArr.length > 0) || c4417d.f15489M != null)) {
            listView.setSelector(materialDialog.m18497g());
            if (c4417d.f15489M == null) {
                if (c4417d.f15541v != null) {
                    materialDialog.f15468r = MaterialDialog.ListType.SINGLE;
                } else if (c4417d.f15542w != null) {
                    materialDialog.f15468r = MaterialDialog.ListType.MULTI;
                    if (c4417d.f15481E != null) {
                        materialDialog.f15469s = new ArrayList(Arrays.asList(c4417d.f15481E));
                    }
                } else {
                    materialDialog.f15468r = MaterialDialog.ListType.REGULAR;
                }
                c4417d.f15489M = new C4429d(materialDialog, MaterialDialog.ListType.getLayoutForType(materialDialog.f15468r), AbstractC20717g.f61049x, c4417d.f15523k);
            }
        }
        m18554f(materialDialog);
        m18553e(materialDialog);
        if (c4417d.f15531o != null) {
            FrameLayout frameLayout = (FrameLayout) materialDialog.f15452b.findViewById(AbstractC20717g.f61032g);
            materialDialog.f15458h = frameLayout;
            View view = c4417d.f15531o;
            if (c4417d.f15495S) {
                Resources resources = materialDialog.getContext().getResources();
                int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC20715e.f61014g);
                ScrollView scrollView = new ScrollView(materialDialog.getContext());
                int dimensionPixelSize3 = resources.getDimensionPixelSize(AbstractC20715e.f61013f);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(AbstractC20715e.f61012e);
                scrollView.setClipToPadding(false);
                if (view instanceof EditText) {
                    scrollView.setPadding(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize4);
                } else {
                    scrollView.setPadding(0, dimensionPixelSize3, 0, dimensionPixelSize4);
                    view.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
                }
                scrollView.addView(view, new FrameLayout.LayoutParams(-1, -2));
                view = scrollView;
            }
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
        }
        materialDialog.m69737a();
        DialogInterface.OnShowListener onShowListener = c4417d.f15493Q;
        if (onShowListener != null) {
            materialDialog.setOnShowListener(onShowListener);
        }
        DialogInterface.OnCancelListener onCancelListener = c4417d.f15491O;
        if (onCancelListener != null) {
            materialDialog.setOnCancelListener(onCancelListener);
        }
        DialogInterface.OnDismissListener onDismissListener = c4417d.f15490N;
        if (onDismissListener != null) {
            materialDialog.setOnDismissListener(onDismissListener);
        }
        DialogInterface.OnKeyListener onKeyListener = c4417d.f15492P;
        if (onKeyListener != null) {
            materialDialog.setOnKeyListener(onKeyListener);
        }
        materialDialog.m18498h();
        materialDialog.m69738b(materialDialog.f15452b);
        materialDialog.m18493c();
    }

    /* renamed from: e */
    public static void m18553e(MaterialDialog materialDialog) {
        MaterialDialog.C4417d c4417d = materialDialog.f15453c;
        materialDialog.f15463m = (EditText) materialDialog.f15452b.findViewById(R.id.input);
        materialDialog.f15464n = (TextView) materialDialog.f15452b.findViewById(AbstractC20717g.f61037l);
        EditText editText = materialDialog.f15463m;
        if (editText == null) {
            return;
        }
        materialDialog.m18503m(editText, c4417d.f15483G);
        CharSequence charSequence = c4417d.f15504a0;
        if (charSequence != null) {
            materialDialog.f15463m.setText(charSequence);
        }
        materialDialog.m18501k();
        materialDialog.f15463m.setHint(c4417d.f15506b0);
        materialDialog.f15463m.setSingleLine();
        materialDialog.f15463m.setTextColor(c4417d.f15519i);
        materialDialog.f15463m.setHintTextColor(AbstractC4428c.m18555a(c4417d.f15519i, 0.3f));
        C23375a.m73994e(materialDialog.f15463m, c4417d.f15512e0, c4417d.f15514f0, c4417d.f15516g0);
        AbstractC21824b.m69740b(materialDialog.f15463m, materialDialog.f15453c.f15533p);
        int i11 = c4417d.f15510d0;
        if (i11 != -1) {
            materialDialog.f15463m.setInputType(i11);
            if ((c4417d.f15510d0 & 128) == 128) {
                materialDialog.f15463m.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    /* renamed from: f */
    public static void m18554f(MaterialDialog materialDialog) {
        MaterialDialog.C4417d c4417d = materialDialog.f15453c;
        if (c4417d.f15499W || c4417d.f15501Y > -2) {
            ProgressBar progressBar = (ProgressBar) materialDialog.f15452b.findViewById(R.id.progress);
            materialDialog.f15459i = progressBar;
            if (progressBar == null) {
                return;
            }
            AbstractC21824b.m69741c(progressBar, c4417d.f15533p);
            if (c4417d.f15499W) {
                return;
            }
            materialDialog.f15459i.setProgress(0);
            materialDialog.f15459i.setMax(c4417d.f15502Z);
            TextView textView = (TextView) materialDialog.f15452b.findViewById(AbstractC20717g.f61038m);
            materialDialog.f15460j = textView;
            textView.setTextColor(c4417d.f15519i);
            materialDialog.m18503m(materialDialog.f15460j, c4417d.f15484H);
            TextView textView2 = (TextView) materialDialog.f15452b.findViewById(AbstractC20717g.f61039n);
            materialDialog.f15461k = textView2;
            textView2.setTextColor(c4417d.f15519i);
            materialDialog.m18503m(materialDialog.f15461k, c4417d.f15483G);
            if (c4417d.f15500X) {
                materialDialog.f15461k.setVisibility(0);
                materialDialog.f15461k.setText("0/" + c4417d.f15502Z);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) materialDialog.f15459i.getLayoutParams();
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
            } else {
                materialDialog.f15461k.setVisibility(8);
            }
            materialDialog.f15460j.setText("0%");
        }
    }
}
