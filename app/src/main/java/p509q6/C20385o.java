package p509q6;

import com.airbnb.lottie.model.DocumentData;
import java.util.List;
import p699w6.C22679a;
import p699w6.C22680b;
import p699w6.C22681c;

/* renamed from: q6.o */
/* loaded from: classes3.dex */
public class C20385o extends AbstractC20377g {

    /* renamed from: q6.o$a */
    public class a extends C22681c {

        /* renamed from: d */
        public final /* synthetic */ C22680b f60019d;

        /* renamed from: e */
        public final /* synthetic */ C22681c f60020e;

        /* renamed from: f */
        public final /* synthetic */ DocumentData f60021f;

        public a(C22680b c22680b, C22681c c22681c, DocumentData documentData) {
            this.f60019d = c22680b;
            this.f60020e = c22681c;
            this.f60021f = documentData;
        }

        @Override // p699w6.C22681c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public DocumentData mo65243a(C22680b c22680b) {
            this.f60019d.m72253h(c22680b.m72251f(), c22680b.m72246a(), ((DocumentData) c22680b.m72252g()).text, ((DocumentData) c22680b.m72247b()).text, c22680b.m72249d(), c22680b.m72248c(), c22680b.m72250e());
            String str = (String) this.f60020e.mo65243a(this.f60019d);
            DocumentData documentData = (DocumentData) (c22680b.m72248c() == 1.0f ? c22680b.m72247b() : c22680b.m72252g());
            this.f60021f.set(str, documentData.fontName, documentData.size, documentData.justification, documentData.tracking, documentData.lineHeight, documentData.baselineShift, documentData.color, documentData.strokeColor, documentData.strokeWidth, documentData.strokeOverFill, documentData.boxPosition, documentData.boxSize);
            return this.f60021f;
        }
    }

    public C20385o(List list) {
        super(list);
    }

    @Override // p509q6.AbstractC20371a
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public DocumentData mo65220i(C22679a c22679a, float f11) {
        Object obj;
        C22681c c22681c = this.f59975e;
        if (c22681c == null) {
            return (f11 != 1.0f || (obj = c22679a.f67421c) == null) ? (DocumentData) c22679a.f67420b : (DocumentData) obj;
        }
        float f12 = c22679a.f67425g;
        Float f13 = c22679a.f67426h;
        float fFloatValue = f13 == null ? Float.MAX_VALUE : f13.floatValue();
        Object obj2 = c22679a.f67420b;
        DocumentData documentData = (DocumentData) obj2;
        Object obj3 = c22679a.f67421c;
        return (DocumentData) c22681c.m72254b(f12, fFloatValue, documentData, obj3 == null ? (DocumentData) obj2 : (DocumentData) obj3, f11, m65215d(), m65217f());
    }

    /* renamed from: s */
    public void m65267s(C22681c c22681c) {
        super.m65226o(new a(new C22680b(), c22681c, new DocumentData()));
    }
}
