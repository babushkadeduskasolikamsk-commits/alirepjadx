package o90;

import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import fusion.biz.atoms.htmlText.HTMLText;
import fusion.biz.atoms.lazylist.C14549a;
import fusion.biz.example.ExampleNodeFactory;
import fusion.biz.htmlText.HTMLTextNodeFactory;
import fusion.biz.parser.factory.C14568c;
import fusion.biz.parser.factory.CircleProgressBarNodeFactory;
import fusion.biz.video.VideoNodeFactory;
import h90.C15070a;
import h90.C15073d;
import i90.C15345a;
import kotlin.jvm.internal.Reflection;
import p761xx.C23049b;

/* renamed from: o90.b */
/* loaded from: classes3.dex */
public final class C19610b extends FusionAtomRenderingProvider {
    public C19610b() {
        super(C23049b.f68420a.m73014a(), null);
        m32459e(Reflection.getOrCreateKotlinClass(ExampleNodeFactory.class), C15070a.f44612d);
        m32459e(Reflection.getOrCreateKotlinClass(C14568c.class), C14549a.f42952d);
        m32459e(Reflection.getOrCreateKotlinClass(CircleProgressBarNodeFactory.class), C15345a.f45406d);
        m32459e(Reflection.getOrCreateKotlinClass(HTMLTextNodeFactory.class), HTMLText.f42949d);
        m32459e(Reflection.getOrCreateKotlinClass(VideoNodeFactory.class), C15073d.f44614d);
    }
}
