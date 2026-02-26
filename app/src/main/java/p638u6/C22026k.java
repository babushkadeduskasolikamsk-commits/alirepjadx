package p638u6;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;

/* renamed from: u6.k */
/* loaded from: classes3.dex */
public class C22026k {

    /* renamed from: f */
    public static final JsonReader.C4005a f65500f = JsonReader.C4005a.m16749a("ef");

    /* renamed from: g */
    public static final JsonReader.C4005a f65501g = JsonReader.C4005a.m16749a("nm", MtopJSBridge.MtopJSParam.f38572V);

    /* renamed from: a */
    public AnimatableColorValue f65502a;

    /* renamed from: b */
    public AnimatableFloatValue f65503b;

    /* renamed from: c */
    public AnimatableFloatValue f65504c;

    /* renamed from: d */
    public AnimatableFloatValue f65505d;

    /* renamed from: e */
    public AnimatableFloatValue f65506e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m70244a(com.airbnb.lottie.parser.moshi.JsonReader r6, com.airbnb.lottie.C3983i r7) {
        /*
            r5 = this;
            r6.mo16739c()
            java.lang.String r0 = ""
        L5:
            boolean r1 = r6.mo16742h()
            if (r1 == 0) goto L90
            com.airbnb.lottie.parser.moshi.JsonReader$a r1 = p638u6.C22026k.f65501g
            int r1 = r6.mo16734G(r1)
            if (r1 == 0) goto L8a
            r2 = 1
            if (r1 == r2) goto L1d
            r6.mo16735I()
            r6.mo16736K()
            goto L5
        L1d:
            r0.getClass()
            int r1 = r0.hashCode()
            r3 = 0
            r4 = -1
            switch(r1) {
                case 353103893: goto L55;
                case 397447147: goto L4c;
                case 1041377119: goto L41;
                case 1379387491: goto L36;
                case 1383710113: goto L2b;
                default: goto L29;
            }
        L29:
            r2 = -1
            goto L5f
        L2b:
            java.lang.String r1 = "Softness"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L34
            goto L29
        L34:
            r2 = 4
            goto L5f
        L36:
            java.lang.String r1 = "Shadow Color"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L3f
            goto L29
        L3f:
            r2 = 3
            goto L5f
        L41:
            java.lang.String r1 = "Direction"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L4a
            goto L29
        L4a:
            r2 = 2
            goto L5f
        L4c:
            java.lang.String r1 = "Opacity"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5f
            goto L29
        L55:
            java.lang.String r1 = "Distance"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L5e
            goto L29
        L5e:
            r2 = 0
        L5f:
            switch(r2) {
                case 0: goto L82;
                case 1: goto L7b;
                case 2: goto L74;
                case 3: goto L6d;
                case 4: goto L66;
                default: goto L62;
            }
        L62:
            r6.mo16736K()
            goto L5
        L66:
            com.airbnb.lottie.model.animatable.AnimatableFloatValue r1 = p638u6.AbstractC22012d.m70219e(r6, r7)
            r5.f65506e = r1
            goto L5
        L6d:
            com.airbnb.lottie.model.animatable.AnimatableColorValue r1 = p638u6.AbstractC22012d.m70217c(r6, r7)
            r5.f65502a = r1
            goto L5
        L74:
            com.airbnb.lottie.model.animatable.AnimatableFloatValue r1 = p638u6.AbstractC22012d.m70220f(r6, r7, r3)
            r5.f65504c = r1
            goto L5
        L7b:
            com.airbnb.lottie.model.animatable.AnimatableFloatValue r1 = p638u6.AbstractC22012d.m70220f(r6, r7, r3)
            r5.f65503b = r1
            goto L5
        L82:
            com.airbnb.lottie.model.animatable.AnimatableFloatValue r1 = p638u6.AbstractC22012d.m70219e(r6, r7)
            r5.f65505d = r1
            goto L5
        L8a:
            java.lang.String r0 = r6.mo16747n()
            goto L5
        L90:
            r6.mo16741g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p638u6.C22026k.m70244a(com.airbnb.lottie.parser.moshi.JsonReader, com.airbnb.lottie.i):void");
    }

    /* renamed from: b */
    public C22024j m70245b(JsonReader jsonReader, C3983i c3983i) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue4;
        while (jsonReader.mo16742h()) {
            if (jsonReader.mo16734G(f65500f) != 0) {
                jsonReader.mo16735I();
                jsonReader.mo16736K();
            } else {
                jsonReader.mo16738b();
                while (jsonReader.mo16742h()) {
                    m70244a(jsonReader, c3983i);
                }
                jsonReader.mo16740e();
            }
        }
        AnimatableColorValue animatableColorValue = this.f65502a;
        if (animatableColorValue == null || (animatableFloatValue = this.f65503b) == null || (animatableFloatValue2 = this.f65504c) == null || (animatableFloatValue3 = this.f65505d) == null || (animatableFloatValue4 = this.f65506e) == null) {
            return null;
        }
        return new C22024j(animatableColorValue, animatableFloatValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4);
    }
}
