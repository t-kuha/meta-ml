LICENSE:append = " & Apache-2.0"
LIC_FILES_CHKSUM:append = " \
    file://kleidiai/LICENSES/Apache-2.0.txt;md5=c846ebb396f8b174b10ded4771514fcc \
"

SRC_URI:append = "\
    git://github.com/ARM-software/kleidiai.git;protocol=https;branch=main;name=kleidiai;destsuffix=${S}/kleidiai \
"
SRCREV_FORMAT:append = " kleidiai"
SRCREV_kleidiai = "d5996fdbbdce9ff25b91085561084423e23ec7ac"

EXTRA_OECMAKE:append:aarch64 = " \
    -DGGML_CPU_KLEIDIAI=ON \
    -DFETCHCONTENT_SOURCE_DIR_KLEIDIAI=${S}/kleidiai \
"

# For Rockchip RK3588
EXTRA_OECMAKE:append:rk3588 = " \
    -DGGML_CPU_ARM_ARCH=armv8.2-a+fp16+dotprod \
"
PACKAGE_ARCH:rk3588 = "${MACHINE_ARCH}"
