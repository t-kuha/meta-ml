SUMMARY = "Tensor library for machine learning"
DESCRIPTION = "ggml is a machine learning (ML) library written in C and C++ with a focus on Transformer inference."
HOMEPAGE = "https://github.com/ggml-org/ggml"
BUGTRACKER = "https://github.com/ggml-org/ggml/issues"
SECTION = "base"
LICENSE = "MIT"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=223b26b3c1143120c87e2b13111d3e99 \
"

SRC_URI = "\
    git://github.com/ggml-org/ggml.git;protocol=https;branch=master;name=ggml \
"
SRCREV_FORMAT = "ggml"
SRCREV_ggml = "1b7fc2e968acd728a254926a97e673ce375e0942"

require ${@bb.utils.contains('TARGET_ARCH', 'aarch64', 'ggml-tune-aarch64.inc', '', d)}

inherit cmake pkgconfig

# Enable optional features
PACKAGECONFIG ??= " \
    ${@bb.utils.contains('DISTRO_FEATURES', 'vulkan', 'vulkan', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opencl', 'opencl', '', d)} \
    openmp backend-dl cpu-repack \
    "

PACKAGECONFIG[vulkan] = "-DGGML_VULKAN=ON -DVulkan_GLSLC_EXECUTABLE=${STAGING_BINDIR_NATIVE}/glslc, -DGGML_VULKAN=OFF, vulkan-loader vulkan-headers spirv-headers shaderc-native"
PACKAGECONFIG[opencl] = "-DGGML_OPENCL=ON, -DGGML_OPENCL=OFF, opencl-headers virtual/libopencl1"
PACKAGECONFIG[openmp] = "-DGGML_OPENMP=ON, -DGGML_OPENMP=OFF"
PACKAGECONFIG[backend-dl] = "-DGGML_BACKEND_DL=ON -DGGML_BACKEND_DIR=${libdir}, -DGGML_BACKEND_DL=OFF"
PACKAGECONFIG[cpu-repack] = "-DGGML_CPU_REPACK=ON, -DGGML_CPU_REPACK=OFF"

EXTRA_OECMAKE:append = " \
    -DBUILD_SHARED_LIBS=ON \
    -DGGML_NATIVE=OFF \
    -DGGML_CCACHE=OFF \
    -DGGML_BUILD_TESTS=OFF \
    -DGGML_BUILD_EXAMPLES=OFF \
"

do_install:append() {
    # Enabling out of tree backend building
    install -d ${D}${includedir}/ggml/src
    install -m 0644 ${S}/src/ggml-common.h ${D}${includedir}/ggml/src/ggml-common.h 
    install -m 0644 ${S}/src/ggml-impl.h ${D}${includedir}/ggml/src/ggml-impl.h 
    install -m 0644 ${S}/src/ggml-backend-impl.h ${D}${includedir}/ggml/src/ggml-backend-impl.h 
}

FILES_SOLIBSDEV = " \
    ${libdir}/libggml.so \
    ${libdir}/libggml-base.so \
"

FILES:${PN}:append = " \
    ${libdir}/libggml-*.so \
"
