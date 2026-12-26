SUMMARY = "GGML backend for Rockchip NPUs"
DESCRIPTION = "Dynamically loadable GGML backend for the mainline Rocket DRM-accel driver, using the rocket-userspace library."
HOMEPAGE = "https://github.com/gregordinary/ggml-rocket"
BUGTRACKER = "https://github.com/gregordinary/ggml-rocket/issues"
SECTION = "libs"
LICENSE = "MIT"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=7bbdd095987cdefc8713aa19cfd3fefc \
    file://THIRD_PARTY_NOTICES;md5=f55f1f08536ea2d8647474767013a58e \
    file://${UNPACKDIR}/LICENSE.rocket-userspace;md5=946aa0b4546750b669a3cf1bbfbf7458 \
    "

FILESEXTRAPATHS:append := ":${THISDIR}/staticlink"

SRC_URI = " \
    git://github.com/gregordinary/ggml-rocket.git;protocol=https;branch=main \
    file://LICENSE.rocket-userspace \
    "

SRCREV = "320772147108a50630d6cbcb6cbf6e2d48cf68b2"
PV = "0.0.0+git"

DEPENDS = "ggml rocket-userspace libdrm"

inherit cmake pkgconfig

COMPATIBLE_HOST = "aarch64.*-linux"

GGML_ROCKET_HOST_DIR = "${STAGING_INCDIR}"

EXTRA_OECMAKE:append = " \
    -DGGML_ROCKET_DL=ON \
    -DGGML_ROCKET_STRICT_ABI=ON \
    -DGGML_ROCKET_PORTABLE_GLIBC=OFF \
    -DHOST_DIR=${GGML_ROCKET_HOST_DIR} \
    -DGGML_LIB_DIR=${STAGING_LIBDIR} \
    -DCMAKE_SKIP_RPATH=ON \
"

do_install:append() {
    install -d ${D}${libdir}
    install -m 0755 ${B}/libggml-rocket.so ${D}${libdir}/libggml-rocket.so
}

FILES_SOLIBSDEV = ""
FILES:${PN}:append = " \
    ${libdir}/libggml-*.so \
"
