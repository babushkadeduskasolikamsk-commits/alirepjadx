package com.bumptech.glide.load.engine;

import java.security.MessageDigest;
import java.util.Map;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.l */
/* loaded from: classes.dex */
public class C8358l implements InterfaceC14298b {

    /* renamed from: b */
    public final Object f25834b;

    /* renamed from: c */
    public final int f25835c;

    /* renamed from: d */
    public final int f25836d;

    /* renamed from: e */
    public final Class f25837e;

    /* renamed from: f */
    public final Class f25838f;

    /* renamed from: g */
    public final InterfaceC14298b f25839g;

    /* renamed from: h */
    public final Map f25840h;

    /* renamed from: i */
    public final C14301e f25841i;

    /* renamed from: j */
    public int f25842j;

    public C8358l(Object obj, InterfaceC14298b interfaceC14298b, int i11, int i12, Map map, Class cls, Class cls2, C14301e c14301e) {
        this.f25834b = AbstractC21945k.m70053d(obj);
        this.f25839g = (InterfaceC14298b) AbstractC21945k.m70054e(interfaceC14298b, "Signature must not be null");
        this.f25835c = i11;
        this.f25836d = i12;
        this.f25840h = (Map) AbstractC21945k.m70053d(map);
        this.f25837e = (Class) AbstractC21945k.m70054e(cls, "Resource class must not be null");
        this.f25838f = (Class) AbstractC21945k.m70054e(cls2, "Transcode class must not be null");
        this.f25841i = (C14301e) AbstractC21945k.m70053d(c14301e);
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C8358l) {
            C8358l c8358l = (C8358l) obj;
            if (this.f25834b.equals(c8358l.f25834b) && this.f25839g.equals(c8358l.f25839g) && this.f25836d == c8358l.f25836d && this.f25835c == c8358l.f25835c && this.f25840h.equals(c8358l.f25840h) && this.f25837e.equals(c8358l.f25837e) && this.f25838f.equals(c8358l.f25838f) && this.f25841i.equals(c8358l.f25841i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        if (this.f25842j == 0) {
            int iHashCode = this.f25834b.hashCode();
            this.f25842j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f25839g.hashCode()) * 31) + this.f25835c) * 31) + this.f25836d;
            this.f25842j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f25840h.hashCode();
            this.f25842j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f25837e.hashCode();
            this.f25842j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f25838f.hashCode();
            this.f25842j = iHashCode5;
            this.f25842j = (iHashCode5 * 31) + this.f25841i.hashCode();
        }
        return this.f25842j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f25834b + ", width=" + this.f25835c + ", height=" + this.f25836d + ", resourceClass=" + this.f25837e + ", transcodeClass=" + this.f25838f + ", signature=" + this.f25839g + ", hashCode=" + this.f25842j + ", transformations=" + this.f25840h + ", options=" + this.f25841i + '}';
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
