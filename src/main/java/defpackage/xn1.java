package defpackage;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.uc;
import java.io.IOException;

/* loaded from: classes2.dex */
public class xn1 extends uc {
    public final Handler i;
    public ImageView j;
    public TextView m;
    public TextView n;
    public TextView p;
    public SeekBar q;
    public ImageView r;
    public ImageView s;
    public MediaPlayer t;
    public boolean u;
    public Runnable v;
    public final MediaPlayer.OnCompletionListener w;
    public final MediaPlayer.OnErrorListener x;
    public final MediaPlayer.OnPreparedListener y;

    public class a implements MediaPlayer.OnCompletionListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException {
            xn1.this.Q();
            xn1.this.H();
            xn1.this.F(true);
        }
    }

    public class b implements MediaPlayer.OnErrorListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
            xn1.this.H();
            xn1.this.F(true);
            return false;
        }
    }

    public class c implements MediaPlayer.OnPreparedListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            if (mediaPlayer.isPlaying()) {
                xn1.this.q.setMax(mediaPlayer.getDuration());
                xn1.this.P();
                xn1.this.G();
            } else {
                xn1.this.Q();
                xn1.this.H();
                xn1.this.F(true);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long currentPosition = xn1.this.t.getCurrentPosition();
            String strB = qz.b(currentPosition);
            if (!TextUtils.equals(strB, xn1.this.p.getText())) {
                xn1.this.p.setText(strB);
                if (xn1.this.t.getDuration() - currentPosition > 1000) {
                    xn1.this.q.setProgress((int) currentPosition);
                } else {
                    xn1 xn1Var = xn1.this;
                    xn1Var.q.setProgress(xn1Var.t.getDuration());
                }
            }
            xn1.this.i.postDelayed(this, 1000 - (currentPosition % 1000));
        }
    }

    public class e implements xh1 {
        public e() {
        }

        @Override // defpackage.xh1
        public void a(View view, float f, float f2) {
            uc.a aVar = xn1.this.g;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class f implements View.OnLongClickListener {
        public final /* synthetic */ LocalMedia a;

        public f(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            uc.a aVar = xn1.this.g;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalStateException {
            xn1.this.N();
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalStateException {
            xn1.this.D();
        }
    }

    public class i implements SeekBar.OnSeekBarChangeListener {
        public i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) throws IllegalStateException {
            if (z) {
                seekBar.setProgress(i);
                xn1.this.K(i);
                if (xn1.this.f()) {
                    xn1.this.t.seekTo(seekBar.getProgress());
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            uc.a aVar = xn1.this.g;
            if (aVar != null) {
                aVar.onBackPressed();
            }
        }
    }

    public class k implements View.OnClickListener {
        public final /* synthetic */ LocalMedia a;
        public final /* synthetic */ String b;

        public k(LocalMedia localMedia, String str) {
            this.a = localMedia;
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (l50.a()) {
                    return;
                }
                xn1.this.g.b(this.a.o());
                if (xn1.this.f()) {
                    xn1.this.E();
                } else if (xn1.this.u) {
                    xn1.this.I();
                } else {
                    xn1.this.O(this.b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class l implements View.OnLongClickListener {
        public final /* synthetic */ LocalMedia a;

        public l(LocalMedia localMedia) {
            this.a = localMedia;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            uc.a aVar = xn1.this.g;
            if (aVar == null) {
                return false;
            }
            aVar.a(this.a);
            return false;
        }
    }

    public xn1(View view) {
        super(view);
        this.i = new Handler(Looper.getMainLooper());
        this.t = new MediaPlayer();
        this.u = false;
        this.v = new d();
        this.w = new a();
        this.x = new b();
        this.y = new c();
        this.j = (ImageView) view.findViewById(R$id.iv_play_video);
        this.m = (TextView) view.findViewById(R$id.tv_audio_name);
        this.p = (TextView) view.findViewById(R$id.tv_current_time);
        this.n = (TextView) view.findViewById(R$id.tv_total_duration);
        this.q = (SeekBar) view.findViewById(R$id.music_seek_bar);
        this.r = (ImageView) view.findViewById(R$id.iv_play_back);
        this.s = (ImageView) view.findViewById(R$id.iv_play_fast);
    }

    public final void D() throws IllegalStateException {
        long progress = this.q.getProgress() + 3000;
        if (progress >= this.q.getMax()) {
            SeekBar seekBar = this.q;
            seekBar.setProgress(seekBar.getMax());
        } else {
            this.q.setProgress((int) progress);
        }
        K(this.q.getProgress());
        this.t.seekTo(this.q.getProgress());
    }

    public final void E() throws IllegalStateException {
        this.t.pause();
        this.u = true;
        F(false);
        Q();
    }

    public final void F(boolean z) {
        Q();
        if (z) {
            this.q.setProgress(0);
            this.p.setText("00:00");
        }
        J(false);
        this.j.setImageResource(R$drawable.ps_ic_audio_play);
        uc.a aVar = this.g;
        if (aVar != null) {
            aVar.b(null);
        }
    }

    public final void G() {
        P();
        J(true);
        this.j.setImageResource(R$drawable.ps_ic_audio_stop);
    }

    public final void H() throws IllegalStateException {
        this.u = false;
        this.t.stop();
        this.t.reset();
    }

    public final void I() throws IllegalStateException {
        this.t.seekTo(this.q.getProgress());
        this.t.start();
        P();
        G();
    }

    public final void J(boolean z) {
        this.r.setEnabled(z);
        this.s.setEnabled(z);
        if (z) {
            this.r.setAlpha(1.0f);
            this.s.setAlpha(1.0f);
        } else {
            this.r.setAlpha(0.5f);
            this.s.setAlpha(0.5f);
        }
    }

    public final void K(int i2) {
        this.p.setText(qz.b(i2));
    }

    public final void L() {
        this.t.setOnCompletionListener(this.w);
        this.t.setOnErrorListener(this.x);
        this.t.setOnPreparedListener(this.y);
    }

    public final void M() {
        this.t.setOnCompletionListener(null);
        this.t.setOnErrorListener(null);
        this.t.setOnPreparedListener(null);
    }

    public final void N() throws IllegalStateException {
        long progress = this.q.getProgress() - 3000;
        if (progress <= 0) {
            this.q.setProgress(0);
        } else {
            this.q.setProgress((int) progress);
        }
        K(this.q.getProgress());
        this.t.seekTo(this.q.getProgress());
    }

    public final void O(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            if (ol1.d(str)) {
                this.t.setDataSource(this.itemView.getContext(), Uri.parse(str));
            } else {
                this.t.setDataSource(str);
            }
            this.t.prepare();
            this.t.seekTo(this.q.getProgress());
            this.t.start();
            this.u = false;
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public final void P() {
        this.i.post(this.v);
    }

    public final void Q() {
        this.i.removeCallbacks(this.v);
    }

    @Override // defpackage.uc
    public void b(LocalMedia localMedia, int i2) {
        String strE = localMedia.e();
        String strF = qz.f(localMedia.m());
        String strF2 = il1.f(localMedia.z());
        g(localMedia, -1, -1);
        StringBuilder sb = new StringBuilder();
        sb.append(localMedia.o());
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append(strF);
        sb.append(" - ");
        sb.append(strF2);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
        String str = strF + " - " + strF2;
        int iIndexOf = sb.indexOf(str);
        int length = str.length() + iIndexOf;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(g20.a(this.itemView.getContext(), 12.0f)), iIndexOf, length, 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-10132123), iIndexOf, length, 17);
        this.m.setText(spannableStringBuilder);
        this.n.setText(qz.b(localMedia.n()));
        this.q.setMax((int) localMedia.n());
        J(false);
        this.r.setOnClickListener(new g());
        this.s.setOnClickListener(new h());
        this.q.setOnSeekBarChangeListener(new i());
        this.itemView.setOnClickListener(new j());
        this.j.setOnClickListener(new k(localMedia, strE));
        this.itemView.setOnLongClickListener(new l(localMedia));
    }

    @Override // defpackage.uc
    public void c(View view) {
    }

    @Override // defpackage.uc
    public boolean f() {
        MediaPlayer mediaPlayer = this.t;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    @Override // defpackage.uc
    public void g(LocalMedia localMedia, int i2, int i3) {
        this.m.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R$drawable.ps_ic_audio_play_cover, 0, 0);
    }

    @Override // defpackage.uc
    public void h() {
        this.f.setOnViewTapListener(new e());
    }

    @Override // defpackage.uc
    public void i(LocalMedia localMedia) {
        this.f.setOnLongClickListener(new f(localMedia));
    }

    @Override // defpackage.uc
    public void j() {
        this.u = false;
        L();
        F(true);
    }

    @Override // defpackage.uc
    public void k() throws IllegalStateException {
        this.u = false;
        this.i.removeCallbacks(this.v);
        M();
        H();
        F(true);
    }

    @Override // defpackage.uc
    public void l() {
        this.i.removeCallbacks(this.v);
        if (this.t != null) {
            M();
            this.t.release();
            this.t = null;
        }
    }

    @Override // defpackage.uc
    public void m() throws IllegalStateException {
        if (f()) {
            E();
        } else {
            I();
        }
    }
}
