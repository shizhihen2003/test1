package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.MediaPlayerView;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public class u91 implements nl2 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public class a implements MediaPlayer.OnPreparedListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            mediaPlayer.start();
            for (int i = 0; i < u91.this.a.size(); i++) {
                ((eh1) u91.this.a.get(i)).a();
            }
        }
    }

    public class b implements MediaPlayer.OnCompletionListener {
        public final /* synthetic */ MediaPlayerView a;

        public b(MediaPlayerView mediaPlayerView) {
            this.a = mediaPlayerView;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.reset();
            for (int i = 0; i < u91.this.a.size(); i++) {
                ((eh1) u91.this.a.get(i)).b();
            }
            this.a.b();
        }
    }

    public class c implements MediaPlayer.OnErrorListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            for (int i3 = 0; i3 < u91.this.a.size(); i3++) {
                ((eh1) u91.this.a.get(i3)).c();
            }
            return false;
        }
    }

    @Override // defpackage.nl2
    public void addPlayListener(eh1 eh1Var) {
        if (this.a.contains(eh1Var)) {
            return;
        }
        this.a.add(eh1Var);
    }

    @Override // defpackage.nl2
    public View c(Context context) {
        return new MediaPlayerView(context);
    }

    @Override // defpackage.nl2
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void g(MediaPlayerView mediaPlayerView) {
        mediaPlayerView.e();
    }

    @Override // defpackage.nl2
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public boolean h(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    @Override // defpackage.nl2
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void f(MediaPlayerView mediaPlayerView) throws IllegalStateException {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    @Override // defpackage.nl2
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void d(MediaPlayerView mediaPlayerView) {
        MediaPlayer mediaPlayerD = mediaPlayerView.d();
        mediaPlayerD.setOnPreparedListener(new a());
        mediaPlayerD.setOnCompletionListener(new b(mediaPlayerView));
        mediaPlayerD.setOnErrorListener(new c());
    }

    @Override // defpackage.nl2
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void a(MediaPlayerView mediaPlayerView) {
        mediaPlayerView.e();
    }

    @Override // defpackage.nl2
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void e(MediaPlayerView mediaPlayerView) throws IllegalStateException {
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // defpackage.nl2
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void b(MediaPlayerView mediaPlayerView, LocalMedia localMedia) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String strE = localMedia.e();
        MediaPlayer mediaPlayer = mediaPlayerView.getMediaPlayer();
        mediaPlayerView.getSurfaceView().setZOrderOnTop(ol1.h(strE));
        mediaPlayer.setLooping(i12.c().d().C0);
        mediaPlayerView.f(strE);
    }

    @Override // defpackage.nl2
    public void removePlayListener(eh1 eh1Var) {
        if (eh1Var != null) {
            this.a.remove(eh1Var);
        } else {
            this.a.clear();
        }
    }
}
