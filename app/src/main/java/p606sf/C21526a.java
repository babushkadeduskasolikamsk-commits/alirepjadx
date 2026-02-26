package p606sf;

import com.aliexpress.aer.home.fusion.column.AbstractC5512e;
import com.aliexpress.aer.home.fusion.tabs.AbstractC5539d;
import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import fusion.biz.parser.factory.C14566a;
import fusion.biz.parser.factory.HomeColumnNodeFactory;
import fusion.biz.parser.factory.PdpVideoNodeFactory;
import fusion.biz.yandexMap.runtime.YandexMapNodeFactory;
import hd0.C15107d;
import kotlin.jvm.internal.Reflection;
import p761xx.C23049b;
import so.AbstractC21583b;

/* renamed from: sf.a */
/* loaded from: classes.dex */
public final class C21526a extends FusionAtomRenderingProvider {
    public C21526a() {
        super(C23049b.f68420a.m73014a(), null);
        m32459e(Reflection.getOrCreateKotlinClass(PdpVideoNodeFactory.class), C15107d.f44704d);
        m32459e(Reflection.getOrCreateKotlinClass(C14566a.class), AbstractC5539d.m22324a());
        m32459e(Reflection.getOrCreateKotlinClass(HomeColumnNodeFactory.class), AbstractC5512e.m22304a());
        m32459e(Reflection.getOrCreateKotlinClass(YandexMapNodeFactory.class), AbstractC21583b.m69231a());
    }
}
