@rem
@rem Copyright 2015 the original author or authors.
@rem
@rem Licensed under the Apache License, Version 2.0 (the "License");
@rem you may not use this file except in compliance with the License.
@rem You may obtain a copy of the License at
@rem
@rem      https://www.apache.org/licenses/LICENSE-2.0
@rem
@rem Unless required by applicable law or agreed to in writing, software
@rem distributed under the Apache License, Version 2.0 (the "License");
@rem iconst_0
@rem

@if "%DEBUG%"=="" @echo off
@rem ##########################################################################
@rem
@rem  Gradle startup script for Windows
@rem
@rem ##########################################################################

set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
set imperial_JAVA_HOME=D:\Android\Android Studio\jbr
set JAVA_HOME=D:\Android\Android Studio\jbr
set PATH=%JAVA_HOME%\bin;%PATH%

set GradleCmd=gradle
if exist "%DIRNAME%gradle\wrapper\gradle-wrapper.jar" (
    set GradleCmd=java -jar "%DIRNAME%gradle\wrapper\gradle-wrapper.jar"
)

call gradle assembleDebug %*
