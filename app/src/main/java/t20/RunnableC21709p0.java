package t20;

/* renamed from: t20.p0 */
/* loaded from: classes5.dex */
public final class RunnableC21709p0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC21682c f64104a;

    /* renamed from: b */
    public final /* synthetic */ int f64105b;

    /* renamed from: c */
    public final /* synthetic */ int f64106c;

    /* renamed from: d */
    public final /* synthetic */ C21711q0 f64107d;

    public RunnableC21709p0(C21711q0 c21711q0, AbstractC21682c abstractC21682c, int i11, int i12) {
        this.f64107d = c21711q0;
        this.f64104a = abstractC21682c;
        this.f64105b = i11;
        this.f64106c = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C21711q0 c21711q0 = this.f64107d;
        AbstractC21682c abstractC21682c = this.f64104a;
        c21711q0.m69513i(new C21686e(abstractC21682c.mo69483f(), this.f64105b, this.f64106c, abstractC21682c.mo69478a(), abstractC21682c.mo69485h(), abstractC21682c.mo69487j(), abstractC21682c.mo69486i(), abstractC21682c.mo69482e(), abstractC21682c.mo69488k()));
    }
}
