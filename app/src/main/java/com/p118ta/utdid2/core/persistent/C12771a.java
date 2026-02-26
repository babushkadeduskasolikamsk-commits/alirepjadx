package com.p118ta.utdid2.core.persistent;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.UnsupportedCharsetException;
import kotlin.text.Typography;
import org.xmlpull.v1.XmlSerializer;

/* renamed from: com.ta.utdid2.core.persistent.a */
/* loaded from: classes5.dex */
public class C12771a implements XmlSerializer {

    /* renamed from: h */
    public static final String[] f38520h = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&quot;", null, null, null, "&amp;", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "&lt;", null, "&gt;", null};

    /* renamed from: i */
    public static String f38521i = "xmlpull.org/v1/doc/features.html#indent-output";

    /* renamed from: b */
    public int f38523b;

    /* renamed from: c */
    public Writer f38524c;

    /* renamed from: d */
    public OutputStream f38525d;

    /* renamed from: e */
    public CharsetEncoder f38526e;

    /* renamed from: g */
    public boolean f38528g;

    /* renamed from: a */
    public final char[] f38522a = new char[8192];

    /* renamed from: f */
    public ByteBuffer f38527f = ByteBuffer.allocate(8192);

    /* renamed from: h */
    public static String m46573h() {
        return "http://" + f38521i;
    }

    /* renamed from: a */
    public final void m46574a(char c11) throws IOException {
        int i11 = this.f38523b;
        if (i11 >= 8191) {
            flush();
            i11 = this.f38523b;
        }
        this.f38522a[i11] = c11;
        this.f38523b = i11 + 1;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer attribute(String str, String str2, String str3) throws IOException {
        m46574a(' ');
        if (str != null) {
            m46575b(str);
            m46574a(':');
        }
        m46575b(str2);
        m46575b("=\"");
        m46578e(str3);
        m46574a(Typography.quote);
        return this;
    }

    /* renamed from: b */
    public final void m46575b(String str) throws IOException {
        m46576c(str, 0, str.length());
    }

    /* renamed from: c */
    public final void m46576c(String str, int i11, int i12) throws IOException {
        if (i12 > 8192) {
            int i13 = i12 + i11;
            while (i11 < i13) {
                int i14 = i11 + 8192;
                m46576c(str, i11, i14 < i13 ? 8192 : i13 - i11);
                i11 = i14;
            }
            return;
        }
        int i15 = this.f38523b;
        if (i15 + i12 > 8192) {
            flush();
            i15 = this.f38523b;
        }
        str.getChars(i11, i11 + i12, this.f38522a, i15);
        this.f38523b = i15 + i12;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void cdsect(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void comment(String str) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public final void m46577d(char[] cArr, int i11, int i12) throws IOException {
        if (i12 > 8192) {
            int i13 = i12 + i11;
            while (i11 < i13) {
                int i14 = i11 + 8192;
                m46577d(cArr, i11, i14 < i13 ? 8192 : i13 - i11);
                i11 = i14;
            }
            return;
        }
        int i15 = this.f38523b;
        if (i15 + i12 > 8192) {
            flush();
            i15 = this.f38523b;
        }
        System.arraycopy(cArr, i11, this.f38522a, i15, i12);
        this.f38523b = i15 + i12;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void docdecl(String str) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public final void m46578e(String str) throws IOException {
        String str2;
        int length = str.length();
        String[] strArr = f38520h;
        char length2 = (char) strArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < length2 && (str2 = strArr[cCharAt]) != null) {
                if (i12 < i11) {
                    m46576c(str, i12, i11 - i12);
                }
                i12 = i11 + 1;
                m46575b(str2);
            }
            i11++;
        }
        if (i12 < i11) {
            m46576c(str, i12, i11 - i12);
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void endDocument() throws IOException {
        flush();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer endTag(String str, String str2) throws IOException {
        if (this.f38528g) {
            m46575b(" />\n");
        } else {
            m46575b("</");
            if (str != null) {
                m46575b(str);
                m46574a(':');
            }
            m46575b(str2);
            m46575b(">\n");
        }
        this.f38528g = false;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void entityRef(String str) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public final void m46579f(char[] cArr, int i11, int i12) throws IOException {
        String str;
        String[] strArr = f38520h;
        char length = (char) strArr.length;
        int i13 = i12 + i11;
        int i14 = i11;
        while (i11 < i13) {
            char c11 = cArr[i11];
            if (c11 < length && (str = strArr[c11]) != null) {
                if (i14 < i11) {
                    m46577d(cArr, i14, i11 - i14);
                }
                i14 = i11 + 1;
                m46575b(str);
            }
            i11++;
        }
        if (i14 < i11) {
            m46577d(cArr, i14, i11 - i14);
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void flush() throws IOException {
        int i11 = this.f38523b;
        if (i11 > 0) {
            if (this.f38525d != null) {
                CharBuffer charBufferWrap = CharBuffer.wrap(this.f38522a, 0, i11);
                CoderResult coderResultEncode = this.f38526e.encode(charBufferWrap, this.f38527f, true);
                while (!coderResultEncode.isError()) {
                    if (coderResultEncode.isOverflow()) {
                        m46580g();
                        coderResultEncode = this.f38526e.encode(charBufferWrap, this.f38527f, true);
                    } else {
                        m46580g();
                        this.f38525d.flush();
                    }
                }
                throw new IOException(coderResultEncode.toString());
            }
            this.f38524c.write(this.f38522a, 0, i11);
            this.f38524c.flush();
            this.f38523b = 0;
        }
    }

    /* renamed from: g */
    public final void m46580g() throws IOException {
        int iPosition = this.f38527f.position();
        if (iPosition > 0) {
            this.f38527f.flip();
            this.f38525d.write(this.f38527f.array(), 0, iPosition);
            this.f38527f.clear();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public int getDepth() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public boolean getFeature(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getName() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getNamespace() {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public String getPrefix(String str, boolean z11) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public Object getProperty(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void ignorableWhitespace(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void processingInstruction(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setFeature(String str, boolean z11) {
        if (!str.equals(m46573h())) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(OutputStream outputStream, String str) throws UnsupportedEncodingException {
        if (outputStream == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.f38526e = Charset.forName(str).newEncoder();
            this.f38525d = outputStream;
        } catch (IllegalCharsetNameException e11) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e11));
        } catch (UnsupportedCharsetException e12) {
            throw ((UnsupportedEncodingException) new UnsupportedEncodingException(str).initCause(e12));
        }
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setPrefix(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setProperty(String str, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void startDocument(String str, Boolean bool) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<?xml version='1.0' encoding='utf-8' standalone='");
        sb2.append(bool.booleanValue() ? "yes" : "no");
        sb2.append("' ?>\n");
        m46575b(sb2.toString());
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer startTag(String str, String str2) throws IOException {
        if (this.f38528g) {
            m46575b(">\n");
        }
        m46574a(Typography.less);
        if (str != null) {
            m46575b(str);
            m46574a(':');
        }
        m46575b(str2);
        this.f38528g = true;
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(char[] cArr, int i11, int i12) throws IOException {
        if (this.f38528g) {
            m46575b(">");
            this.f38528g = false;
        }
        m46579f(cArr, i11, i12);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public XmlSerializer text(String str) throws IOException {
        if (this.f38528g) {
            m46575b(">");
            this.f38528g = false;
        }
        m46578e(str);
        return this;
    }

    @Override // org.xmlpull.v1.XmlSerializer
    public void setOutput(Writer writer) {
        this.f38524c = writer;
    }
}
