package com.seuic.tools;

import android.content.Context;
import android.media.AudioManager;
import android.media.SoundPool;

import com.seuic.scannerGun.R;

/*
* 该类一共有初始化方法、一个释放资源方法和两个播放方法；
* 调用时需要在oncreate中调用初始化方法
*         在onDestroy中调用释放资源方法
* */
public class Audio {
    private SoundPool soundPool;
    private int soundId1, soundId2, soundId3;

    public Audio(Context context) {
        // 初始化SoundPool
        soundPool = new SoundPool(3, AudioManager.STREAM_MUSIC, 0);

        // 加载音频文件   这里报错不必管
        soundId1 = soundPool.load(context, R.raw.erreraudio, 1);
        soundId2 = soundPool.load(context, R.raw.yesaudio2, 1);
        soundId3 = soundPool.load(context, R.raw.panyingaudio, 1);
    }

    public void errerAudio() {
        soundPool.play(soundId1, 1, 1, 0, 0, 1);
    }

    public void yesAudio() {
        soundPool.play(soundId2, 1, 1, 0, 0, 1);
    }

    public void panyingAudio() {
        soundPool.play(soundId3, 1, 1, 0, 0, 1);
    }

    public void release() {
        // 释放SoundPool资源
        soundPool.unload(soundId1);
        soundPool.unload(soundId2);
        soundPool.unload(soundId3);
        soundPool.release();
    }
}
