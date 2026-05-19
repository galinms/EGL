package com.yellog.EGL;

import com.yellog.EGL.keyBind.IKeyBind;

public interface Core extends IKeyBind {

    void load();
    void unload();
    boolean update();

}
