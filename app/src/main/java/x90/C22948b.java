package x90;

import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import fusion.p228ds.atom.C14592a;
import fusion.p228ds.atom.C14593b;
import fusion.p228ds.atom.C14595d;
import fusion.p228ds.atom.C14597f;
import fusion.p228ds.atom.C14599h;
import fusion.p228ds.atom.laimonFresh.C14605a;
import fusion.p228ds.atom.laimonFresh.C14606b;
import fusion.p228ds.atom.laimonFresh.C14608d;
import fusion.p228ds.atom.laimonFresh.C14609e;
import fusion.p228ds.atom.paging.C14615d;
import fusion.p228ds.parser.factory.laimonFresh.LFButtonNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFCheckboxNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFInputLabelNodeFactory;
import fusion.p228ds.parser.factory.laimonFresh.LFRadioButtonNodeFactory;
import fusion.p228ds.parser.factory.old.CheckboxNodeFactory;
import fusion.p228ds.parser.factory.old.LoaderNodeFactory;
import fusion.p228ds.parser.factory.old.OldButtonNodeFactory;
import fusion.p228ds.parser.factory.old.PagingRowNodeFactory;
import fusion.p228ds.parser.factory.old.RadioButtonNodeFactory;
import fusion.p228ds.parser.factory.old.ShimmerNodeFactory;
import fusion.p228ds.parser.factory.old.SwitchNodeFactory;
import kotlin.jvm.internal.Reflection;
import p761xx.C23049b;
import t90.C21820a;

/* renamed from: x90.b */
/* loaded from: classes3.dex */
public final class C22948b extends FusionAtomRenderingProvider {
    public C22948b() {
        super(C23049b.f68420a.m73017d(), null);
        m32459e(Reflection.getOrCreateKotlinClass(OldButtonNodeFactory.class), C14592a.f43118d);
        m32459e(Reflection.getOrCreateKotlinClass(CheckboxNodeFactory.class), C14593b.f43119d);
        m32459e(Reflection.getOrCreateKotlinClass(LoaderNodeFactory.class), C14595d.f43125d);
        m32459e(Reflection.getOrCreateKotlinClass(SwitchNodeFactory.class), C14599h.f43134d);
        m32459e(Reflection.getOrCreateKotlinClass(PagingRowNodeFactory.class), C14615d.f43171d);
        m32459e(Reflection.getOrCreateKotlinClass(RadioButtonNodeFactory.class), C14597f.f43129d);
        m32459e(Reflection.getOrCreateKotlinClass(ShimmerNodeFactory.class), C21820a.f64818d);
        m32459e(Reflection.getOrCreateKotlinClass(LFButtonNodeFactory.class), C14605a.f43157d);
        m32459e(Reflection.getOrCreateKotlinClass(LFRadioButtonNodeFactory.class), C14609e.f43162d);
        m32459e(Reflection.getOrCreateKotlinClass(LFInputLabelNodeFactory.class), C14608d.f43161d);
        m32459e(Reflection.getOrCreateKotlinClass(LFCheckboxNodeFactory.class), C14606b.f43158d);
    }
}
