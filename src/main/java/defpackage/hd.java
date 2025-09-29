package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.king.camera.scan.R$raw;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class hd implements MediaPlayer.OnErrorListener, Closeable {
    public final Context a;
    public MediaPlayer b = null;
    public Vibrator c;
    public boolean d;
    public boolean e;

    public hd(Context context) {
        this.a = context;
        d();
    }

    public final MediaPlayer a(Context context) throws IllegalStateException, Resources.NotFoundException, IOException, IllegalArgumentException {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = context.getResources().openRawResourceFd(R$raw.camera_scan_beep);
            mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
            mediaPlayer.setOnErrorListener(this);
            mediaPlayer.setLooping(false);
            mediaPlayer.prepare();
            return mediaPlayer;
        } catch (Exception e) {
            w31.g(e);
            mediaPlayer.release();
            return null;
        }
    }

    public synchronized void b() {
        MediaPlayer mediaPlayer;
        try {
            if (this.d && (mediaPlayer = this.b) != null) {
                mediaPlayer.start();
            }
            if (this.e && this.c.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= 26) {
                    this.c.vibrate(VibrationEffect.createOneShot(200L, -1));
                } else {
                    this.c.vibrate(200L);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            MediaPlayer mediaPlayer = this.b;
            if (mediaPlayer != null) {
                mediaPlayer.release();
                this.b = null;
            }
        } catch (Exception e) {
            w31.b(e);
        }
    }

    public final synchronized void d() {
        try {
            if (this.b == null) {
                this.b = a(this.a);
            }
            if (this.c == null) {
                this.c = (Vibrator) this.a.getSystemService("vibrator");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public synchronized boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        close();
        d();
        return true;
    }
}
