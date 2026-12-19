SUMMARY = "On-device AI across mobile, embedded and edge for PyTorch"
DESCRIPTION = "\
    Deploy PyTorch models directly to edge devices. Text, vision, \
    and audio AI with privacy-preserving, real-time inference - \
    no cloud required.\
    "
HOMEPAGE = "https://executorch.ai/"
BUGTRACKER = "https://github.com/pytorch/executorch/issues"
SECTION = "base"
LICENSE = "BSD-3-Clause & Apache-2.0 & MIT & BSD-2-Clause"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=da6742972636cd56d418bee2df32b873 \
    file://third-party/flatcc/LICENSE;md5=b3d8fb7158bf7e2600ba3191428dc4ef \
    file://third-party/gflags/COPYING.txt;md5=c80d1a3b623f72bb85a4c75b556551df \
    file://third-party/json/LICENSE.MIT;md5=3b489645de9825cca5beeb9a7e18b6eb \
    file://backends/xnnpack/third-party/cpuinfo/LICENSE;md5=cabca80e8e4a4bbe90e9a4b4ad53f5f4 \
    file://backends/xnnpack/third-party/pthreadpool/LICENSE;md5=1609499688b503850848d795dce4da2d \
    file://backends/xnnpack/third-party/FXdiv/LICENSE;md5=0c2eed7ba400a6fea8fec2a582b177e8 \
    "

DEPENDS = "flatbuffers24-native python3-pyyaml-native python3-pytorch-native"

SRC_URI = " \
    gitsm://github.com/pytorch/executorch.git;protocol=https;branch=release/1.6 \
    file://0001-Do-not-strip-binaries.patch \
"

SRCREV = "4776f71b6f0daa5dfc7d758d5836fc1cc0d40154"

BB_GIT_DEFAULT_DESTSUFFIX = "${BPN}"
S = "${UNPACKDIR}/${BPN}"

inherit cmake python3native

EXTRA_OECMAKE:append = "\
    -DEXECUTORCH_BUILD_EXECUTOR_RUNNER=ON \
    -DEXECUTORCH_ENABLE_EVENT_TRACER=OFF \
    -DCMAKE_BUILD_TYPE=Release \
    -DFLATC_EXECUTABLE=${STAGING_BINDIR_NATIVE}/flatc \
"

do_install:append() {
    install -Dm0755 ${B}/executor_runner ${D}${bindir}/executor_runner

    rm ${D}${libdir}/cpuinfo.h
}

FILES:${PN}-dev += " \
    ${prefix}/share/cpuinfo/* \
"
RDEPENDS:${PN}-dev = "${PN}-staticdev"
