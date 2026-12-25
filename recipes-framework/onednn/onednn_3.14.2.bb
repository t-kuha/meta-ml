SUMMARY = "oneAPI Deep Neural Network Library (oneDNN)"
DESCRIPTION = "Open-source library of optimized deep learning operations (matmul, convolution, attention)."
HOMEPAGE = "https://github.com/uxlfoundation/oneDNN"
BUGTRACKER = "https://github.com/uxlfoundation/oneDNN/issues"
SECTION = "lib"
LICENSE  = "Apache-2.0 & BSD-3-Clause & BSL-1.0 & MIT"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=05fda7e0b3a0fe6749e8443316fc9a3f \
    file://third_party/gtest/LICENSE;md5=cbbd27594afd089daa160d3a16dd515a \
    file://third_party/ittnotify/LICENSE.BSD;md5=e671ff178b24a95a382ba670503c66fb \
    file://third_party/kleidiai/LICENSES/Apache-2.0.txt;md5=c846ebb396f8b174b10ded4771514fcc \
    file://third_party/ngen/COPYRIGHT;md5=5a03e1700352959938c2b169e3270087 \
    file://third_party/opencl/LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://third_party/spdlog/spdlog/spdlog.h;md5=bbdc71f447b0d487c15bf3cc03ca02bd \
    file://third_party/xbyak/COPYRIGHT;md5=3b9bf048d063d54cdb28964db558bcc7 \
    "

# Only compatible with aarch64
COMPATIBLE_MACHINE = "(^$)"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

DEPENDS = " arm-compute-library"

SRC_URI = " \
    git://github.com/uxlfoundation/oneDNN.git;protocol=https;branch=rls-v3.14 \
"

SRCREV = "4db284662a37cf46401655b5ee99391d9de52c00"

inherit cmake pkgconfig

PACKAGECONFIG ??= "training jitprof"

PACKAGECONFIG[example] = "-DONEDNN_BUILD_EXAMPLES=ON -DDNNL_BUILD_EXAMPLES=ON, -DONEDNN_BUILD_EXAMPLES=OFF -DDNNL_BUILD_EXAMPLES=OFF"
PACKAGECONFIG[tests] = "-DONEDNN_BUILD_TESTS=ON -DDNNL_BUILD_TESTS=ON, -DONEDNN_BUILD_TESTS=OFF -DDNNL_BUILD_TESTS=OFF"
PACKAGECONFIG[verbose] = "-DONEDNN_VERBOSE=ON, -DONEDNN_VERBOSE=OFF"
PACKAGECONFIG[training] = "-DONEDNN_ENABLE_WORKLOAD=TRAINING, -DONEDNN_ENABLE_WORKLOAD=INFERENCE"
PACKAGECONFIG[concurrentexec] = "-DONEDNN_ENABLE_CONCURRENT_EXEC=ON,-DONEDNN_ENABLE_CONCURRENT_EXEC=OFF"
PACKAGECONFIG[experimental] = "-DONEDNN_EXPERIMENTAL=ON,-DONEDNN_EXPERIMENTAL=OFF"
PACKAGECONFIG[jitprof] = "-DONEDNN_ENABLE_JIT_PROFILING=ON,-DONEDNN_ENABLE_JIT_PROFILING=OFF"
PACKAGECONFIG[devmode] = "-DONEDNN_DEV_MODE=ON,-DONEDNN_DEV_MODE=OFF"

# Refer to https://uxlfoundation.github.io/oneDNN/dev_guide_build_options.html for available options.
ONEDNN_CPU_RUNTIME ??= "OMP"
ONEDNN_ENABLE_PRIMITIVE ??= "ALL"

EXTRA_OECMAKE = "\
    -DCMAKE_BUILD_TYPE=Release \
    -DDNNL_AARCH64_USE_ACL=ON \
    -DONEDNN_CPU_RUNTIME=${ONEDNN_CPU_RUNTIME} \
    -DONEDNN_ENABLE_PRIMITIVE=${ONEDNN_ENABLE_PRIMITIVE} \
"
do_install:append() {
    if ${@bb.utils.contains('PACKAGECONFIG', 'tests', 'true', 'false', d)}; then
        install -d ${D}${bindir}/${P}/tests
        (
            cd "${B}/tests"
            find . -name CMakeFiles -prune -o \
                -type f -executable \
                -exec cp --parents -t "${D}${bindir}/${P}/tests" -- {} +
        )
    fi

    if ${@bb.utils.contains('PACKAGECONFIG', 'example', 'true', 'false', d)}; then
        install -d ${D}${bindir}/${P}/example
        find ${B}/examples -maxdepth 1 -type f -executable -exec cp $CP_ARGS {} ${D}${bindir}/${P}/example \;
    fi
}

PACKAGES:prepend = " \
    ${PN}-tests ${PN}-examples \
    "
FILES:${PN}-tests += "${bindir}/${P}/tests/*"
FILES:${PN}-examples += "${bindir}/${P}/example/*"
FILES:${PN}-staticdev += "${libdir}/cmake/KleidiAIOps/*"
