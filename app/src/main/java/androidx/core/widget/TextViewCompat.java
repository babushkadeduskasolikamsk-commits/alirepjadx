package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p802z2.AbstractC23302d;

/* loaded from: classes.dex */
public abstract class TextViewCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface AutoSizeTextType {
    }

    /* renamed from: androidx.core.widget.TextViewCompat$a */
    public static class C1717a {
        /* renamed from: a */
        public static boolean m7803a(TextView textView) {
            return textView.getIncludeFontPadding();
        }

        /* renamed from: b */
        public static int m7804b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    /* renamed from: androidx.core.widget.TextViewCompat$b */
    /* loaded from: classes3.dex */
    public static class C1718b {
        /* renamed from: a */
        public static Drawable[] m7805a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        /* renamed from: b */
        public static int m7806b(View view) {
            return view.getLayoutDirection();
        }

        /* renamed from: c */
        public static int m7807c(View view) {
            return view.getTextDirection();
        }

        /* renamed from: d */
        public static Locale m7808d(TextView textView) {
            return textView.getTextLocale();
        }

        /* renamed from: e */
        public static void m7809e(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        }

        /* renamed from: f */
        public static void m7810f(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        /* renamed from: g */
        public static void m7811g(View view, int i11) {
            view.setTextDirection(i11);
        }
    }

    /* renamed from: androidx.core.widget.TextViewCompat$c */
    /* loaded from: classes3.dex */
    public static class C1719c {
        /* renamed from: a */
        public static int m7812a(TextView textView) {
            return textView.getBreakStrategy();
        }

        /* renamed from: b */
        public static int m7813b(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        /* renamed from: c */
        public static void m7814c(TextView textView, int i11) {
            textView.setBreakStrategy(i11);
        }

        /* renamed from: d */
        public static void m7815d(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        /* renamed from: e */
        public static void m7816e(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        /* renamed from: f */
        public static void m7817f(TextView textView, int i11) {
            textView.setHyphenationFrequency(i11);
        }
    }

    /* renamed from: androidx.core.widget.TextViewCompat$d */
    /* loaded from: classes3.dex */
    public static class C1720d {
        /* renamed from: a */
        public static DecimalFormatSymbols m7818a(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    /* renamed from: androidx.core.widget.TextViewCompat$e */
    /* loaded from: classes3.dex */
    public static class C1721e {
        /* renamed from: a */
        public static String[] m7819a(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        /* renamed from: b */
        public static PrecomputedText.Params m7820b(TextView textView) {
            return textView.getTextMetricsParams();
        }

        /* renamed from: c */
        public static void m7821c(TextView textView, int i11) {
            textView.setFirstBaselineToTopHeight(i11);
        }
    }

    /* renamed from: androidx.core.widget.TextViewCompat$f */
    public static class C1722f {
        /* renamed from: a */
        public static void m7822a(TextView textView, int i11, float f11) {
            textView.setLineHeight(i11, f11);
        }
    }

    /* renamed from: androidx.core.widget.TextViewCompat$g */
    /* loaded from: classes3.dex */
    public static class ActionModeCallbackC1723g implements ActionMode.Callback {

        /* renamed from: a */
        public final ActionMode.Callback f6471a;

        /* renamed from: b */
        public final TextView f6472b;

        /* renamed from: c */
        public Class f6473c;

        /* renamed from: d */
        public Method f6474d;

        /* renamed from: e */
        public boolean f6475e;

        /* renamed from: f */
        public boolean f6476f = false;

        public ActionModeCallbackC1723g(ActionMode.Callback callback, TextView textView) {
            this.f6471a = callback;
            this.f6472b = textView;
        }

        /* renamed from: a */
        public final Intent m7823a() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType(MimeType.TEXT);
        }

        /* renamed from: b */
        public final Intent m7824b(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = m7823a().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !m7827e(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        /* renamed from: c */
        public final List m7825c(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (context instanceof Activity) {
                for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(m7823a(), 0)) {
                    if (m7828f(resolveInfo, context)) {
                        arrayList.add(resolveInfo);
                    }
                }
            }
            return arrayList;
        }

        /* renamed from: d */
        public ActionMode.Callback m7826d() {
            return this.f6471a;
        }

        /* renamed from: e */
        public final boolean m7827e(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        /* renamed from: f */
        public final boolean m7828f(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        /* renamed from: g */
        public final void m7829g(Menu menu) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            Context context = this.f6472b.getContext();
            PackageManager packageManager = context.getPackageManager();
            boolean z11 = this.f6476f;
            Class<?> cls = Integer.TYPE;
            if (!z11) {
                this.f6476f = true;
                try {
                    Class<?> cls2 = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.f6473c = cls2;
                    this.f6474d = cls2.getDeclaredMethod("removeItemAt", cls);
                    this.f6475e = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.f6473c = null;
                    this.f6474d = null;
                    this.f6475e = false;
                }
            }
            try {
                Method declaredMethod = (this.f6475e && this.f6473c.isInstance(menu)) ? this.f6474d : menu.getClass().getDeclaredMethod("removeItemAt", cls);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List listM7825c = m7825c(context, packageManager);
                for (int i11 = 0; i11 < listM7825c.size(); i11++) {
                    ResolveInfo resolveInfo = (ResolveInfo) listM7825c.get(i11);
                    menu.add(0, 0, i11 + 100, resolveInfo.loadLabel(packageManager)).setIntent(m7824b(resolveInfo, this.f6472b)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f6471a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f6471a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.f6471a.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            m7829g(menu);
            return this.f6471a.onPrepareActionMode(actionMode, menu);
        }
    }

    /* renamed from: a */
    public static Drawable[] m7783a(TextView textView) {
        return C1718b.m7805a(textView);
    }

    /* renamed from: b */
    public static int m7784b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* renamed from: c */
    public static int m7785c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    /* renamed from: d */
    public static int m7786d(TextView textView) {
        return C1717a.m7804b(textView);
    }

    /* renamed from: e */
    public static int m7787e(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    /* renamed from: f */
    public static TextDirectionHeuristic m7788f(TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(C1721e.m7819a(C1720d.m7818a(C1718b.m7808d(textView)))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z11 = C1718b.m7806b(textView) == 1;
        switch (C1718b.m7807c(textView)) {
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                if (!z11) {
                    break;
                } else {
                    break;
                }
        }
        return TextDirectionHeuristics.LTR;
    }

    /* renamed from: g */
    public static AbstractC23302d.a m7789g(TextView textView) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            return new AbstractC23302d.a(C1721e.m7820b(textView));
        }
        AbstractC23302d.a.C23871a c23871a = new AbstractC23302d.a.C23871a(new TextPaint(textView.getPaint()));
        if (i11 >= 23) {
            c23871a.m73727b(C1719c.m7812a(textView));
            c23871a.m73728c(C1719c.m7813b(textView));
        }
        c23871a.m73729d(m7788f(textView));
        return c23871a.m73726a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static void m7790h(TextView textView, ColorStateList colorStateList) {
        AbstractC1614i.m7168g(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            C1719c.m7815d(textView, colorStateList);
        } else if (textView instanceof InterfaceC1734k) {
            ((InterfaceC1734k) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static void m7791i(TextView textView, PorterDuff.Mode mode) {
        AbstractC1614i.m7168g(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            C1719c.m7816e(textView, mode);
        } else if (textView instanceof InterfaceC1734k) {
            ((InterfaceC1734k) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    /* renamed from: j */
    public static void m7792j(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        C1718b.m7809e(textView, drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: k */
    public static void m7793k(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        C1718b.m7810f(textView, drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: l */
    public static void m7794l(TextView textView, int i11) {
        AbstractC1614i.m7165d(i11);
        if (Build.VERSION.SDK_INT >= 28) {
            C1721e.m7821c(textView, i11);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i12 = C1717a.m7803a(textView) ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i11 > Math.abs(i12)) {
            textView.setPadding(textView.getPaddingLeft(), i11 + i12, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* renamed from: m */
    public static void m7795m(TextView textView, int i11) {
        AbstractC1614i.m7165d(i11);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i12 = C1717a.m7803a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i11 > Math.abs(i12)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i11 - i12);
        }
    }

    /* renamed from: n */
    public static void m7796n(TextView textView, int i11) {
        AbstractC1614i.m7165d(i11);
        if (i11 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i11 - r0, 1.0f);
        }
    }

    /* renamed from: o */
    public static void m7797o(TextView textView, int i11, float f11) {
        if (Build.VERSION.SDK_INT >= 34) {
            C1722f.m7822a(textView, i11, f11);
        } else {
            m7796n(textView, Math.round(TypedValue.applyDimension(i11, f11, textView.getResources().getDisplayMetrics())));
        }
    }

    /* renamed from: p */
    public static void m7798p(TextView textView, AbstractC23302d abstractC23302d) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        m7789g(textView);
        throw null;
    }

    /* renamed from: q */
    public static void m7799q(TextView textView, int i11) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i11);
        } else {
            textView.setTextAppearance(textView.getContext(), i11);
        }
    }

    /* renamed from: r */
    public static void m7800r(TextView textView, AbstractC23302d.a aVar) {
        int i11 = Build.VERSION.SDK_INT;
        C1718b.m7811g(textView, m7787e(aVar.m73724d()));
        if (i11 >= 23) {
            textView.getPaint().set(aVar.m73725e());
            C1719c.m7814c(textView, aVar.m73722b());
            C1719c.m7817f(textView, aVar.m73723c());
        } else {
            float textScaleX = aVar.m73725e().getTextScaleX();
            textView.getPaint().set(aVar.m73725e());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
        }
    }

    /* renamed from: s */
    public static ActionMode.Callback m7801s(ActionMode.Callback callback) {
        return (!(callback instanceof ActionModeCallbackC1723g) || Build.VERSION.SDK_INT < 26) ? callback : ((ActionModeCallbackC1723g) callback).m7826d();
    }

    /* renamed from: t */
    public static ActionMode.Callback m7802t(TextView textView, ActionMode.Callback callback) {
        int i11 = Build.VERSION.SDK_INT;
        return (i11 < 26 || i11 > 27 || (callback instanceof ActionModeCallbackC1723g) || callback == null) ? callback : new ActionModeCallbackC1723g(callback, textView);
    }
}
