package gy;

import android.content.Context;
import android.graphics.Typeface;
import com.airbnb.lottie.AbstractC3967a;
import com.fusion.engine.utils.AbstractC8666j;
import com.fusion.nodes.standard.FontStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gy.a */
/* loaded from: classes4.dex */
public final class C14976a extends AbstractC3967a {

    /* renamed from: a */
    public final Context f44284a;

    public C14976a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44284a = context;
    }

    @Override // com.airbnb.lottie.AbstractC3967a
    /* renamed from: b */
    public Typeface mo16668b(String fontFamily, String fontStyle, String fontName) {
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        return AbstractC8666j.m32813a(m52388e(fontName), this.f44284a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: e */
    public final FontStyle m52388e(String str) {
        switch (str.hashCode()) {
            case -1817297363:
                if (str.equals("Ali-Regular")) {
                    return FontStyle.AliRegular;
                }
                break;
            case -1206158828:
                if (str.equals("Inter-ExtraBoldItalic")) {
                    return FontStyle.ExtraBoldItalic;
                }
                break;
            case 341373206:
                if (str.equals("Inter-Bold")) {
                    return FontStyle.Bold;
                }
                break;
            case 391484267:
                if (str.equals("Inter-Regular")) {
                    return FontStyle.Regular;
                }
                break;
            case 1057713894:
                if (str.equals("Inter-BoldItalic")) {
                    return FontStyle.BoldItalic;
                }
                break;
            case 1153375524:
                if (str.equals("Inter-SemiBold")) {
                    return FontStyle.SemiBold;
                }
                break;
            case 1729367444:
                if (str.equals("Ali-Bold")) {
                    return FontStyle.AliBold;
                }
                break;
            case 1947592134:
                if (str.equals("Inter-Medium")) {
                    return FontStyle.Medium;
                }
                break;
            case 2079835111:
                if (str.equals("Ali-Light")) {
                    return FontStyle.AliLight;
                }
                break;
        }
        return FontStyle.Regular;
    }
}
