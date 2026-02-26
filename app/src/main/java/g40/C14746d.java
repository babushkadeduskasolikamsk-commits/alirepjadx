package g40;

import com.google.firebase.encoders.EncodingException;
import e40.InterfaceC14144a;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import e40.InterfaceC14149f;
import e40.InterfaceC14150g;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import p315j$.util.DesugarTimeZone;

/* renamed from: g40.d */
/* loaded from: classes.dex */
public final class C14746d implements InterfaceC14424b {

    /* renamed from: e */
    public static final InterfaceC14147d f43615e = new InterfaceC14147d() { // from class: g40.a
        @Override // e40.InterfaceC14145b
        public final void encode(Object obj, Object obj2) {
            C14746d.m51874c(obj, (InterfaceC14148e) obj2);
        }
    };

    /* renamed from: f */
    public static final InterfaceC14149f f43616f = new InterfaceC14149f() { // from class: g40.b
        @Override // e40.InterfaceC14145b
        public final void encode(Object obj, Object obj2) {
            ((InterfaceC14150g) obj2).mo36307a((String) obj);
        }
    };

    /* renamed from: g */
    public static final InterfaceC14149f f43617g = new InterfaceC14149f() { // from class: g40.c
        @Override // e40.InterfaceC14145b
        public final void encode(Object obj, Object obj2) {
            ((InterfaceC14150g) obj2).add(((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: h */
    public static final b f43618h = new b(null);

    /* renamed from: a */
    public final Map f43619a = new HashMap();

    /* renamed from: b */
    public final Map f43620b = new HashMap();

    /* renamed from: c */
    public InterfaceC14147d f43621c = f43615e;

    /* renamed from: d */
    public boolean f43622d = false;

    /* renamed from: g40.d$a */
    public class a implements InterfaceC14144a {
        public a() {
        }

        @Override // e40.InterfaceC14144a
        /* renamed from: a */
        public void mo50070a(Object obj, Writer writer) {
            C14747e c14747e = new C14747e(writer, C14746d.this.f43619a, C14746d.this.f43620b, C14746d.this.f43621c, C14746d.this.f43622d);
            c14747e.m51889j(obj, false);
            c14747e.m51899t();
        }

        @Override // e40.InterfaceC14144a
        /* renamed from: b */
        public String mo50071b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                mo50070a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* renamed from: g40.d$b */
    public static final class b implements InterfaceC14149f {

        /* renamed from: a */
        public static final DateFormat f43624a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f43624a = simpleDateFormat;
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        }

        public b() {
        }

        @Override // e40.InterfaceC14145b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(Date date, InterfaceC14150g interfaceC14150g) {
            interfaceC14150g.mo36307a(f43624a.format(date));
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    public C14746d() {
        m51884m(String.class, f43616f);
        m51884m(Boolean.class, f43617g);
        m51884m(Date.class, f43618h);
    }

    /* renamed from: c */
    public static /* synthetic */ void m51874c(Object obj, InterfaceC14148e interfaceC14148e) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* renamed from: i */
    public InterfaceC14144a m51880i() {
        return new a();
    }

    /* renamed from: j */
    public C14746d m51881j(InterfaceC14423a interfaceC14423a) {
        interfaceC14423a.configure(this);
        return this;
    }

    /* renamed from: k */
    public C14746d m51882k(boolean z11) {
        this.f43622d = z11;
        return this;
    }

    @Override // f40.InterfaceC14424b
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C14746d mo36256a(Class cls, InterfaceC14147d interfaceC14147d) {
        this.f43619a.put(cls, interfaceC14147d);
        this.f43620b.remove(cls);
        return this;
    }

    /* renamed from: m */
    public C14746d m51884m(Class cls, InterfaceC14149f interfaceC14149f) {
        this.f43620b.put(cls, interfaceC14149f);
        this.f43619a.remove(cls);
        return this;
    }
}
