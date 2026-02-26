package my;

import com.fusion.lottie.identifiers.C8791a;
import com.fusion.lottie.identifiers.FusionLottieAtomsIds;
import com.fusion.lottie.runtime.parser.factory.LottieAnimationNodeFactory;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ly.C18998b;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17556f;
import p345jw.InterfaceC17557g;
import p536qy.InterfaceC20557c;
import p592rx.AbstractC21315f;
import p724wx.AbstractC22842c;
import p761xx.C23049b;

/* renamed from: my.a */
/* loaded from: classes.dex */
public abstract class AbstractC19258a implements InterfaceC17556f {

    /* renamed from: a */
    public final AbstractC22842c f56407a = C8791a.f27212d;

    /* renamed from: b */
    public final AbstractC21315f f56408b = FusionLottieAtomsIds.f27209d;

    /* renamed from: c */
    public final byte f56409c = C23049b.f68420a.m73018e();

    /* renamed from: my.a$a */
    public /* synthetic */ class a implements InterfaceC20557c, FunctionAdapter {

        /* renamed from: a */
        public static final a f56410a = new a();

        @Override // p536qy.InterfaceC20557c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LottieAnimationNodeFactory mo61809a(int i11, int i12) {
            return new LottieAnimationNodeFactory(i11, i12);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC20557c) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(2, LottieAnimationNodeFactory.class, "<init>", "<init>(II)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: a */
    public InterfaceC17555e mo683a() {
        return InterfaceC17556f.a.m57352d(this);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: b */
    public List mo684b(AbstractC22842c ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return C18998b.f55367a.m60953b();
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: c */
    public Map mo685c(AbstractC21315f ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return MapsKt.mapOf(TuplesKt.m57998to(FusionLottieAtomsIds.f27209d.m33010d().mo493g(), a.f56410a));
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: e */
    public List mo687e(InterfaceC17557g interfaceC17557g) {
        return InterfaceC17556f.a.m57350b(this, interfaceC17557g);
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: f */
    public byte mo688f() {
        return this.f56409c;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: i */
    public AbstractC21315f mo691i() {
        return this.f56408b;
    }

    @Override // p345jw.InterfaceC17556f
    /* renamed from: j */
    public AbstractC22842c mo692j() {
        return this.f56407a;
    }
}
