SUMMARY = "Userspace library for Rockchip NPUs"
DESCRIPTION = "Userspace NPU control and matrix multiplication library for the mainline Linux Rocket DRM-accel driver."
HOMEPAGE = "https://github.com/gregordinary/rocket-userspace"
BUGTRACKER = "https://github.com/gregordinary/rocket-userspace/issues"
SECTION = "libs"
LICENSE = "MIT"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=946aa0b4546750b669a3cf1bbfbf7458 \
    "

DEPENDS = "libdrm"

SRC_URI = "\
    git://github.com/gregordinary/rocket-userspace.git;protocol=https;branch=main \
"

SRCREV = "12254e48d965abe50b643109f14f9e0f318eeac6"
PV = "0.0.0+git"

inherit cmake pkgconfig

COMPATIBLE_HOST = "aarch64.*-linux"

EXTRA_OECMAKE += " \
    -DBUILD_SHARED_LIBS=ON \
    -DROCKETNPU_PROVIDER=builtin \
    -DROCKETNPU_BUILD_TESTS=OFF \
"
