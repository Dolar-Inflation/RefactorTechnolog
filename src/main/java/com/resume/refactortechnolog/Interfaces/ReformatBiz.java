package com.resume.refactortechnolog.Interfaces;

import java.io.File;

public interface ReformatBiz extends Reformat  {

    @Override
    void reformat(File file);

}
