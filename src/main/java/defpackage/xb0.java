package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;

/* loaded from: classes.dex */
public class xb0 implements MessageBodyReader, MessageBodyWriter {
    public static final Class[] f = {InputStream.class, Reader.class};
    public static final Class[] g = {InputStream.class, OutputStream.class, Writer.class, StreamingOutput.class, Response.class};
    public Charset a = Charset.forName("UTF-8");
    public d22[] b = new d22[0];
    public a22[] c = new a22[0];
    public wb0 d = new wb0();
    public Class[] e = null;
}
