package p005a1;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import androidx.core.util.AbstractC1614i;

/* renamed from: a1.o */
/* loaded from: classes3.dex */
public class C0055o extends C0054n {
    public C0055o(int i11, Surface surface) {
        this(new OutputConfiguration(i11, surface));
    }

    /* renamed from: m */
    public static C0055o m131m(OutputConfiguration outputConfiguration) {
        return new C0055o(outputConfiguration);
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: a */
    public void mo118a(long j11) {
        if (j11 == -1) {
            return;
        }
        ((OutputConfiguration) mo125h()).setStreamUseCase(j11);
    }

    @Override // p005a1.C0053m, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo119b(Surface surface) {
        super.mo119b(surface);
    }

    @Override // p005a1.C0054n, p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: c */
    public void mo120c(long j11) {
        ((OutputConfiguration) mo125h()).setDynamicRangeProfile(j11);
    }

    @Override // p005a1.C0054n, p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: d */
    public /* bridge */ /* synthetic */ void mo121d(String str) {
        super.mo121d(str);
    }

    @Override // p005a1.C0054n, p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: e */
    public /* bridge */ /* synthetic */ String mo122e() {
        return super.mo122e();
    }

    @Override // p005a1.C0056p
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: f */
    public /* bridge */ /* synthetic */ void mo123f() {
        super.mo123f();
    }

    @Override // p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: g */
    public void mo124g(int i11) {
        ((OutputConfiguration) mo125h()).setMirrorMode(i11);
    }

    @Override // p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    public /* bridge */ /* synthetic */ Surface getSurface() {
        return super.getSurface();
    }

    @Override // p005a1.C0054n, p005a1.C0053m, p005a1.C0052l, p005a1.C0056p, p005a1.C0050j.a
    /* renamed from: h */
    public Object mo125h() {
        AbstractC1614i.m7162a(this.f84a instanceof OutputConfiguration);
        return this.f84a;
    }

    @Override // p005a1.C0056p
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    public C0055o(Object obj) {
        super(obj);
    }
}
