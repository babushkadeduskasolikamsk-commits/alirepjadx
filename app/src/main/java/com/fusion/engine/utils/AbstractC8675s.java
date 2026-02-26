package com.fusion.engine.utils;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Spannable;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.nodes.standard.FontStyle;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p688vw.C22592a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.engine.utils.s */
/* loaded from: classes.dex */
public abstract class AbstractC8675s {
    /* renamed from: a */
    public static final void m32836a(TextView textView, AbstractC22301e.b bVar, AbstractC22301e.b bVar2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (bVar == null) {
            bVar = TextNode.C8834a.f27436f.m33269a().m33265c();
            Intrinsics.checkNotNull(bVar);
        }
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fM32804f = AbstractC8661e.m32804f(bVar, context);
        textView.setTextSize(0, fM32804f);
        if (bVar2 != null) {
            Intrinsics.checkNotNullExpressionValue(textView.getContext(), "getContext(...)");
            textView.setLetterSpacing(AbstractC8661e.m32804f(bVar2, r0) / fM32804f);
        }
    }

    /* renamed from: b */
    public static final void m32837b(TextView textView, FontStyle fontStyle) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTypeface(AbstractC8666j.m32813a(fontStyle, context));
    }

    /* renamed from: c */
    public static final void m32838c(Spannable spannable, int i11) {
        Intrinsics.checkNotNullParameter(spannable, "<this>");
        m32842g(spannable, new C22592a(i11, 0, (spannable.length() == 0 || StringsKt.last(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), false, false, 0.5f), 0, spannable.length());
    }

    /* renamed from: d */
    public static final void m32839d(TextView textView, InterfaceC8816f lineHeightAttr, TextNode.LineHeightStyle lineHeightStyle) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(lineHeightAttr, "lineHeightAttr");
        Intrinsics.checkNotNullParameter(lineHeightStyle, "lineHeightStyle");
        if (lineHeightStyle.m33260a().mo33159c() || lineHeightAttr.mo33159c()) {
            AbstractC22301e.b bVar = (AbstractC22301e.b) lineHeightAttr.getValue();
            if (lineHeightStyle.m33260a().getValue() == null || lineHeightStyle.m33260a().getValue() == TextNode.LineHeightStyle.Trim.Default || bVar == null) {
                m32840e(textView, bVar);
                return;
            }
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iM32804f = AbstractC8661e.m32804f(bVar, context);
            CharSequence text = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            SpannableString spannableStringValueOf = SpannableString.valueOf(text);
            m32838c(spannableStringValueOf, iM32804f);
            textView.setText(spannableStringValueOf);
        }
    }

    /* renamed from: e */
    public static final void m32840e(TextView textView, AbstractC22301e.b bVar) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (bVar == null) {
            TextViewCompat.m7796n(textView, textView.getPaint().getFontMetricsInt(null));
            return;
        }
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextViewCompat.m7796n(textView, AbstractC8661e.m32804f(bVar, context));
    }

    /* renamed from: f */
    public static final void m32841f(TextView textView, InterfaceC8816f textAttr, InterfaceC8816f textConfigAttr) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textAttr, "textAttr");
        Intrinsics.checkNotNullParameter(textConfigAttr, "textConfigAttr");
        if (textAttr.mo33159c() || textConfigAttr.mo33159c()) {
            textView.setText(AbstractC8674r.m32825b((CharSequence) textAttr.getValue(), (TextNode.C8834a) textConfigAttr.getValue(), 0, 4, null));
        }
    }

    /* renamed from: g */
    public static final void m32842g(Spannable spannable, Object obj, int i11, int i12) {
        spannable.setSpan(obj, i11, i12, 33);
    }

    /* renamed from: h */
    public static final void m32843h(TextView textView, InterfaceC8816f textAttr, InterfaceC8816f textConfigAttr, InterfaceC8816f interfaceC8816f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textAttr, "textAttr");
        Intrinsics.checkNotNullParameter(textConfigAttr, "textConfigAttr");
        if (textAttr.mo33159c() || textConfigAttr.mo33159c() || (interfaceC8816f != null && interfaceC8816f.mo33159c())) {
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(AbstractC8674r.m32826c(context, (TextValue) textAttr.getValue(), Integer.MAX_VALUE, (TextNode.C8834a) textConfigAttr.getValue(), interfaceC8816f != null ? (Double) interfaceC8816f.getValue() : null));
        }
    }

    /* renamed from: i */
    public static /* synthetic */ void m32844i(TextView textView, InterfaceC8816f interfaceC8816f, InterfaceC8816f interfaceC8816f2, InterfaceC8816f interfaceC8816f3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            interfaceC8816f3 = null;
        }
        m32843h(textView, interfaceC8816f, interfaceC8816f2, interfaceC8816f3);
    }

    /* renamed from: j */
    public static final void m32845j(TextView textView, Long l11) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (l11 == null) {
            l11 = TextNode.C8834a.f27436f.m33269a().m33264b();
            Intrinsics.checkNotNull(l11);
        }
        textView.setTextColor((int) l11.longValue());
    }

    /* renamed from: k */
    public static final void m32846k(TextView textView, InterfaceC8816f configAttr, InterfaceC8816f letterSpacingAttr) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(configAttr, "configAttr");
        Intrinsics.checkNotNullParameter(letterSpacingAttr, "letterSpacingAttr");
        if (configAttr.mo33159c() || letterSpacingAttr.mo33159c()) {
            m32849n(textView, (TextNode.C8834a) configAttr.getValue(), (AbstractC22301e.b) letterSpacingAttr.getValue());
        }
    }

    /* renamed from: l */
    public static final void m32847l(TextView textView, FontStyle fontStyle, AbstractC22301e.b bVar, ColorStateList colorStateList, AbstractC22301e.b bVar2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        m32837b(textView, fontStyle);
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        } else {
            Long lM33264b = TextNode.C8834a.f27436f.m33269a().m33264b();
            Intrinsics.checkNotNull(lM33264b);
            textView.setTextColor((int) lM33264b.longValue());
        }
        m32836a(textView, bVar, bVar2);
    }

    /* renamed from: m */
    public static final void m32848m(TextView textView, FontStyle fontStyle, AbstractC22301e.b bVar, Long l11, AbstractC22301e.b bVar2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        m32837b(textView, fontStyle);
        m32845j(textView, l11);
        m32836a(textView, bVar, bVar2);
    }

    /* renamed from: n */
    public static final void m32849n(TextView textView, TextNode.C8834a c8834a, AbstractC22301e.b bVar) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        m32848m(textView, c8834a != null ? c8834a.m33266d() : null, c8834a != null ? c8834a.m33265c() : null, c8834a != null ? c8834a.m33264b() : null, bVar);
    }
}
