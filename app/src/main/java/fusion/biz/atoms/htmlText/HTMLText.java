package fusion.biz.atoms.htmlText;

import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.ViewRendering;
import com.fusion.engine.utils.AbstractC8675s;
import com.fusion.nodes.attribute.InterfaceC8816f;
import fusion.biz.htmlText.C14565a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class HTMLText extends ViewRendering {

    /* renamed from: d */
    public static final HTMLText f42949d = new HTMLText();

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public AppCompatTextView mo22295B(FusionView fusionView, C14565a node) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Intrinsics.checkNotNullParameter(node, "node");
        AppCompatTextView appCompatTextView = new AppCompatTextView(fusionView.getContext());
        appCompatTextView.setIncludeFontPadding(false);
        return appCompatTextView;
    }

    /* renamed from: Q */
    public final void m51110Q(TextView textView, final C14565a c14565a) {
        if (c14565a.m51133B().mo33159c() || c14565a.m51134C().mo33159c()) {
            Spanned spannedFromHtml = Html.fromHtml(String.valueOf(c14565a.m51134C().getValue()));
            Intrinsics.checkNotNull(spannedFromHtml, "null cannot be cast to non-null type android.text.Spannable");
            Spannable spannable = (Spannable) spannedFromHtml;
            Object[] spans = spannable.getSpans(0, spannable.length(), URLSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            for (URLSpan uRLSpan : (URLSpan[]) spans) {
                spannable.setSpan(new UnderlineSpan() { // from class: fusion.biz.atoms.htmlText.HTMLText$setHTMLText$setUnderlineSpan$1
                    @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint tp2) {
                        Intrinsics.checkNotNullParameter(tp2, "tp");
                        tp2.setUnderlineText(((C14565a.a) c14565a.m51133B().getValue()).m51140f());
                    }
                }, spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 17);
            }
            textView.setText(spannable);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    /* renamed from: R */
    public final void m51111R(AppCompatTextView appCompatTextView, InterfaceC8816f interfaceC8816f) {
        if (interfaceC8816f.mo33159c()) {
            AbstractC8675s.m32848m(appCompatTextView, ((C14565a.a) interfaceC8816f.getValue()).m51138d(), ((C14565a.a) interfaceC8816f.getValue()).m51137c(), ((C14565a.a) interfaceC8816f.getValue()).m51136b(), null);
            Long lM51139e = ((C14565a.a) interfaceC8816f.getValue()).m51139e();
            if (lM51139e != null) {
                appCompatTextView.setLinkTextColor((int) lM51139e.longValue());
            }
        }
    }

    @Override // com.fusion.engine.render.ViewRendering
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo32580V(AppCompatTextView view, C14565a node, FusionView fusionView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        super.mo32580V(view, node, fusionView);
        m51110Q(view, node);
        m51111R(view, node.m51133B());
    }
}
