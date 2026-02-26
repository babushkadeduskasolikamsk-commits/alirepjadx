package com.fusion.engine.utils;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import com.fusion.nodes.standard.FontStyle;
import com.fusion.nodes.standard.TextNode;
import com.fusion.nodes.standard.TextValue;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import uy.AbstractC22301e;

/* renamed from: com.fusion.engine.utils.r */
/* loaded from: classes.dex */
public abstract class AbstractC8674r {
    /* renamed from: a */
    public static final CharSequence m32824a(CharSequence charSequence, TextNode.C8834a c8834a, int i11) {
        Boolean boolM33267e;
        Boolean boolM33268f;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (c8834a == null || (boolM33268f = c8834a.m33268f()) == null) ? false : boolM33268f.booleanValue();
        if (c8834a != null && (boolM33267e = c8834a.m33267e()) != null) {
            zBooleanValue = boolM33267e.booleanValue();
        }
        if (charSequence != null) {
            return m32831h(charSequence, zBooleanValue2, zBooleanValue, i11, null);
        }
        return null;
    }

    /* renamed from: b */
    public static /* synthetic */ CharSequence m32825b(CharSequence charSequence, TextNode.C8834a c8834a, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return m32824a(charSequence, c8834a, i11);
    }

    /* renamed from: c */
    public static final CharSequence m32826c(Context context, TextValue textValue, int i11, TextNode.C8834a c8834a, Double d11) {
        Boolean boolM33267e;
        Boolean boolM33268f;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zBooleanValue = (c8834a == null || (boolM33268f = c8834a.m33268f()) == null) ? false : boolM33268f.booleanValue();
        boolean zBooleanValue2 = (c8834a == null || (boolM33267e = c8834a.m33267e()) == null) ? false : boolM33267e.booleanValue();
        if (textValue instanceof TextValue.C8837b) {
            return m32831h(((TextValue.C8837b) textValue).m33276a(), zBooleanValue, zBooleanValue2, i11, d11);
        }
        if (textValue instanceof TextValue.Segments) {
            return m32830g(context, ((TextValue.Segments) textValue).m33274a(), zBooleanValue, zBooleanValue2, i11, d11);
        }
        return null;
    }

    /* renamed from: d */
    public static final void m32827d(Spannable spannable, int i11, int i12) {
        spannable.setSpan(new AbsoluteSizeSpan(i12), 0, i11, 17);
    }

    /* renamed from: e */
    public static final void m32828e(Spannable spannable, int i11, FontStyle fontStyle, Context context) {
        spannable.setSpan(new C8660d(AbstractC8666j.m32813a(fontStyle, context)), 0, i11, 17);
    }

    /* renamed from: f */
    public static final void m32829f(CharSequence charSequence, Spannable spannable, double d11) {
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (charSequence.charAt(i11) == 12304 || charSequence.charAt(i11) == 12305) {
                spannable.setSpan(new RelativeSizeSpan((float) d11), i11, i11 + 1, 33);
            }
        }
    }

    /* renamed from: g */
    public static final CharSequence m32830g(Context context, List list, boolean z11, boolean z12, int i11, Double d11) {
        Boolean boolM33267e;
        Boolean boolM33268f;
        AbstractC22301e.b bVarM33265c;
        Long lM33264b;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TextNode.C8835b c8835b = (TextNode.C8835b) it.next();
            CharSequence charSequenceM32833j = m32833j(c8835b.m33272b(), i11 - spannableStringBuilder.length());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequenceM32833j);
            if (d11 != null) {
                m32829f(charSequenceM32833j, spannableStringBuilder2, d11.doubleValue());
            }
            TextNode.C8834a c8834aM33271a = c8835b.m33271a();
            Integer numValueOf = (c8834aM33271a == null || (lM33264b = c8834aM33271a.m33264b()) == null) ? null : Integer.valueOf((int) lM33264b.longValue());
            if (numValueOf != null) {
                m32834k(spannableStringBuilder2, charSequenceM32833j.length(), numValueOf.intValue());
            }
            TextNode.C8834a c8834aM33271a2 = c8835b.m33271a();
            Integer numValueOf2 = (c8834aM33271a2 == null || (bVarM33265c = c8834aM33271a2.m33265c()) == null) ? null : Integer.valueOf(AbstractC8661e.m32804f(bVarM33265c, context));
            if (numValueOf2 != null) {
                m32827d(spannableStringBuilder2, charSequenceM32833j.length(), numValueOf2.intValue());
            }
            TextNode.C8834a c8834aM33271a3 = c8835b.m33271a();
            FontStyle fontStyleM33266d = c8834aM33271a3 != null ? c8834aM33271a3.m33266d() : null;
            if (fontStyleM33266d != null) {
                m32828e(spannableStringBuilder2, charSequenceM32833j.length(), fontStyleM33266d, context);
            }
            TextNode.C8834a c8834aM33271a4 = c8835b.m33271a();
            if ((c8834aM33271a4 == null || (boolM33268f = c8834aM33271a4.m33268f()) == null) ? z11 : boolM33268f.booleanValue()) {
                m32835l(spannableStringBuilder2, charSequenceM32833j.length());
            }
            TextNode.C8834a c8834aM33271a5 = c8835b.m33271a();
            if ((c8834aM33271a5 == null || (boolM33267e = c8834aM33271a5.m33267e()) == null) ? z12 : boolM33267e.booleanValue()) {
                m32832i(spannableStringBuilder2, charSequenceM32833j.length());
            }
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
            if (spannableStringBuilder.length() >= i11) {
                break;
            }
        }
        return new SpannedString(spannableStringBuilder);
    }

    /* renamed from: h */
    public static final CharSequence m32831h(CharSequence charSequence, boolean z11, boolean z12, int i11, Double d11) {
        CharSequence charSequenceM32833j = m32833j(charSequence, i11);
        if (!z11 && !z12 && d11 == null) {
            return charSequenceM32833j;
        }
        SpannableString spannableString = new SpannableString(charSequenceM32833j);
        if (d11 != null) {
            m32829f(charSequenceM32833j, spannableString, d11.doubleValue());
        }
        if (z11) {
            m32835l(spannableString, charSequenceM32833j.length());
        }
        if (z12) {
            m32832i(spannableString, charSequenceM32833j.length());
        }
        return spannableString;
    }

    /* renamed from: i */
    public static final void m32832i(Spannable spannable, int i11) {
        spannable.setSpan(new StrikethroughSpan(), 0, i11, 17);
    }

    /* renamed from: j */
    public static final CharSequence m32833j(CharSequence charSequence, int i11) {
        if (charSequence.length() <= i11) {
            return charSequence;
        }
        return charSequence.subSequence(0, i11 - 1).toString() + "…";
    }

    /* renamed from: k */
    public static final void m32834k(Spannable spannable, int i11, int i12) {
        spannable.setSpan(new ForegroundColorSpan(i12), 0, i11, 17);
    }

    /* renamed from: l */
    public static final void m32835l(Spannable spannable, int i11) {
        spannable.setSpan(new UnderlineSpan(), 0, i11, 17);
    }
}
