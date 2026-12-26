SUMMARY = "Extra llama setting for SmolVLM-256M-Instruct-Q8_0 model"
DESCRIPTION = "Extra llama setting for SmolVLM-256M-Instruct-Q8_0 model."
SECTION = "data"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause;md5=550794465ba0ec5312d6919e203a55f9"

SRC_URI = " \
    file://llama-server-extra \
    "

S = "${UNPACKDIR}"

do_compile[noexec] = "1"
do_install() {
    install -d ${D}${sysconfdir}/default/
    install -m 0644 ${UNPACKDIR}/llama-server-extra ${D}${sysconfdir}/default/
}

PACKAGE_ARCH = "${MACHINE_ARCH}"

PACKAGES = " \
    ${PN} \
"

FILES:${PN} = " \
    ${sysconfdir}/*/* \
"
CONFFILES:${PN} = "${sysconfdir}/default/llama-server-extra"
RDEPENDS:${PN}:rk3588:append = " ggml-rocket"
RPROVIDES:${PN} = "virtual-llama-server-config-extra"
RCONFLICTS:${PN} = "virtual-llama-server-config-extra"
