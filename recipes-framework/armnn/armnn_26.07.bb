SUMMARY = "ARM Neural Network SDK"
DESCRIPTION = "Linux software and tools to enable machine learning workloads on power-efficient devices"
LICENSE = "MIT & BSD-3-Clause & Apache-2.0 & BSL-1.0"
LIC_FILES_CHKSUM = " \
    file://LICENSE;md5=3e14a924c16f7d828b8335a59da64074 \
    file://LICENSES/Apache-2.0.txt;md5=c846ebb396f8b174b10ded4771514fcc \
    file://third-party/fmt/LICENSE.rst;md5=af88d758f75f3c5c48a967501f24384b \
    file://third-party/gemmlowp/LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://third-party/ghc/LICENSE;md5=0e30d84046fa808d0addd61d412bc9d1 \
    file://third-party/half/LICENSE.txt;md5=fe7e5a4795c76b317919afd2d3da5983 \
    file://third-party/mapbox/LICENSE;md5=79558839a9db3e807e4ae6f8cd100c1c \
    file://third-party/mapbox/LICENSE_1_0.txt;md5=e4224ccaecb14d942c71d31bef20d78c \
    "

BRANCH = "branches/armnn_26_07"
SRC_URI = "git://github.com/ARM-software/armnn.git;branch=${BRANCH};protocol=https"

# v26.07
SRCREV = "944dced728aba2d8d82c1f4f45458f6a4408372f"

# Only compatible with aarch64
COMPATIBLE_MACHINE = "(^$)"
COMPATIBLE_MACHINE:aarch64 = "(.*)"

inherit cmake pkgconfig

DEPENDS = " \
    arm-compute-library \
"

PACKAGECONFIG ??= "ref neon"

# The `tests` option enables the inference test framework.
# Standalone inference test applications require additional model parsers
# or other optional components that are disabled by default.
# Enabling both `tests` and `unit-tests` adds additional test cases
# to the UnitTests executable.

PACKAGECONFIG[neon] = "-DARMCOMPUTENEON=1, -DARMCOMPUTENEON=0"
PACKAGECONFIG[unit-tests] = "-DBUILD_UNIT_TESTS=1, -DBUILD_UNIT_TESTS=0"
PACKAGECONFIG[tests] = "-DBUILD_TESTS=1, -DBUILD_TESTS=0"
PACKAGECONFIG[ref] = "-DARMNNREF=1, -DARMNNREF=0"
PACKAGECONFIG[shared] = "-DBUILD_SHARED_LIBS=ON, -DBUILD_SHARED_LIBS=OFF"

EXTRA_OECMAKE += " \
    -DHALF_INCLUDE=${STAGING_INCDIR} \
    -DARMCOMPUTE_LIBRARY_RELEASE=${STAGING_LIBDIR}/libarm_compute.so \
    -DARMCOMPUTE_LIBRARY_DEBUG=${STAGING_LIBDIR}/libarm_compute.so \
    -DARMCOMPUTE_INCLUDE=${STAGING_INCDIR} \
"

do_install:append() {

	# Remove build-time sysroot paths from the exported CMake targets.
	sed -i \
		-e 's|${RECIPE_SYSROOT}${libdir}/libarm_compute.so|arm_compute|g' \
		${D}${libdir}/cmake/armnn/ArmnnTargets.cmake

    CP_ARGS="-Prf --preserve=mode,timestamps --no-preserve=ownership"

    if ${@bb.utils.contains('PACKAGECONFIG', 'tests', 'true', 'false', d)}; then
        install -d ${D}${bindir}/${P}
        find ${B}/tests -maxdepth 1 -type f -executable -exec cp $CP_ARGS {} ${D}${bindir}/${P} \;
    fi

    if ${@bb.utils.contains('PACKAGECONFIG', 'unit-tests', 'true', 'false', d)}; then
        install -d ${D}${bindir}/${P}
        cp $CP_ARGS ${B}/UnitTests ${D}${bindir}/${P}
    fi

    if ${@bb.utils.contains('PACKAGECONFIG', 'tensorflow-lite', 'false', 'true', d)}; then
        rm -rf ${D}${includedir}/armnnTfLiteParser
    fi
}

RDEPENDS:${PN}-dev = "${PN}-staticdev"
