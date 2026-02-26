package com.aliexpress.aer.core.localization;

import android.content.res.Resources;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p646uf.AbstractC22218d;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AerResourcesWrapper extends AbstractC22218d {

    /* renamed from: d */
    public static final C4885a f17390d = new C4885a(null);

    /* renamed from: b */
    public final Resources f17391b;

    /* renamed from: c */
    public final Resources f17392c;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/localization/AerResourcesWrapper$FallbackException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "localization_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class FallbackException extends Exception {

        @Nullable
        private final Throwable cause;

        public FallbackException(@Nullable Throwable th2) {
            this.cause = th2;
        }

        @Override // java.lang.Throwable
        @Nullable
        public Throwable getCause() {
            return this.cause;
        }
    }

    /* renamed from: com.aliexpress.aer.core.localization.AerResourcesWrapper$a */
    public static final class C4885a {
        public /* synthetic */ C4885a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4885a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerResourcesWrapper(Resources delegate, Resources ruResources, Resources enResources) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(ruResources, "ruResources");
        Intrinsics.checkNotNullParameter(enResources, "enResources");
        this.f17391b = ruResources;
        this.f17392c = enResources;
    }

    /* renamed from: b */
    public final boolean m20323b(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null) {
            return charSequence2 == null;
        }
        if (charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int iMin = Math.min(charSequence.length(), 15);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (charSequence.charAt(i11) != charSequence2.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public final boolean m20324c(CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2) {
        if (charSequenceArr.length != charSequenceArr2.length) {
            return false;
        }
        return charSequenceArr.length == 0 || m20323b((CharSequence) ArraysKt.first(charSequenceArr), (CharSequence) ArraysKt.first(charSequenceArr2));
    }

    @Override // android.content.res.Resources
    public String getQuantityString(int i11, int i12, Object... formatArgs) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String quantityString = m70864a().getQuantityString(i11, i12, Arrays.copyOf(formatArgs, formatArgs.length));
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz") && m20323b(quantityString, this.f17392c.getQuantityString(i11, i12, Arrays.copyOf(formatArgs, formatArgs.length)))) {
                quantityString = this.f17391b.getQuantityString(i11, i12, Arrays.copyOf(formatArgs, formatArgs.length));
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        Intrinsics.checkNotNullExpressionValue(quantityString, "getCharSequence(...)");
        return quantityString;
    }

    @Override // android.content.res.Resources
    public CharSequence getQuantityText(int i11, int i12) throws Resources.NotFoundException {
        CharSequence quantityText = m70864a().getQuantityText(i11, i12);
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz") && m20323b(quantityText, this.f17392c.getQuantityText(i11, i12))) {
                quantityText = this.f17391b.getQuantityText(i11, i12);
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        Intrinsics.checkNotNullExpressionValue(quantityText, "getCharSequence(...)");
        return quantityText;
    }

    @Override // android.content.res.Resources
    public String getString(int i11) throws Resources.NotFoundException {
        String string = m70864a().getString(i11);
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz") && m20323b(string, this.f17392c.getString(i11))) {
                string = this.f17391b.getString(i11);
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        Intrinsics.checkNotNullExpressionValue(string, "getCharSequence(...)");
        return string;
    }

    @Override // android.content.res.Resources
    public String[] getStringArray(int i11) throws Resources.NotFoundException {
        String[] stringArray = m70864a().getStringArray(i11);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz")) {
                String[] stringArray2 = this.f17392c.getStringArray(i11);
                Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
                if (m20324c(stringArray, stringArray2)) {
                    String[] stringArray3 = this.f17391b.getStringArray(i11);
                    Intrinsics.checkNotNullExpressionValue(stringArray3, "getStringArray(...)");
                    stringArray = stringArray3;
                }
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        return stringArray;
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i11) throws Resources.NotFoundException {
        CharSequence text = m70864a().getText(i11);
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz") && m20323b(text, this.f17392c.getText(i11))) {
                text = this.f17391b.getText(i11);
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        Intrinsics.checkNotNullExpressionValue(text, "getCharSequence(...)");
        return text;
    }

    @Override // android.content.res.Resources
    public CharSequence[] getTextArray(int i11) throws Resources.NotFoundException {
        CharSequence[] textArray = m70864a().getTextArray(i11);
        Intrinsics.checkNotNullExpressionValue(textArray, "getTextArray(...)");
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz")) {
                CharSequence[] textArray2 = this.f17392c.getTextArray(i11);
                Intrinsics.checkNotNullExpressionValue(textArray2, "getTextArray(...)");
                if (m20324c(textArray, textArray2)) {
                    CharSequence[] textArray3 = this.f17391b.getTextArray(i11);
                    Intrinsics.checkNotNullExpressionValue(textArray3, "getTextArray(...)");
                    return textArray3;
                }
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        return textArray;
    }

    @Override // android.content.res.Resources
    public String getString(int i11, Object... formatArgs) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String string = m70864a().getString(i11, Arrays.copyOf(formatArgs, formatArgs.length));
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz") && m20323b(string, this.f17392c.getString(i11, Arrays.copyOf(formatArgs, formatArgs.length)))) {
                string = this.f17391b.getString(i11, Arrays.copyOf(formatArgs, formatArgs.length));
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        Intrinsics.checkNotNullExpressionValue(string, "getCharSequence(...)");
        return string;
    }

    @Override // android.content.res.Resources
    public CharSequence getText(int i11, CharSequence charSequence) {
        CharSequence text = m70864a().getText(i11, charSequence);
        try {
            if (Intrinsics.areEqual(getConfiguration().locale.getLanguage(), "uz") && m20323b(text, this.f17392c.getText(i11, charSequence))) {
                text = this.f17391b.getText(i11, charSequence);
            }
        } catch (Throwable th2) {
            C21415i.m68740b().m68743e(new FallbackException(th2));
        }
        Intrinsics.checkNotNullExpressionValue(text, "getCharSequence(...)");
        return text;
    }
}
