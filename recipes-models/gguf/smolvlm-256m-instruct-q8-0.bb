SUMMARY = "SmolVLM-256M-Instruct-Q8_0 model"
DESCRIPTION = "SmolVLM-256M-Instruct-Q8_0 model."
HOMEPAGE = "https://huggingface.co/ggml-org/SmolVLM-256M-Instruct-GGUF"
SECTION = "data"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = " \
    file://${BPN}-README.md;md5=3943ef8343504ff999f34b63e4be61bc \
    file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10 \
    "

SRC_DL_REV = "b9e4379657e1450d04d02eec8e345667265b0a00"
SRC_URI = " \
    https://huggingface.co/ggml-org/SmolVLM-256M-Instruct-GGUF/resolve/${SRC_DL_REV}/SmolVLM-256M-Instruct-Q8_0.gguf;name=model \
    https://huggingface.co/ggml-org/SmolVLM-256M-Instruct-GGUF/resolve/${SRC_DL_REV}/mmproj-SmolVLM-256M-Instruct-Q8_0.gguf;name=mmproj \
    https://huggingface.co/ggml-org/SmolVLM-256M-Instruct-GGUF/resolve/${SRC_DL_REV}/README.md;downloadfilename=${BPN}-README.md;name=readme \
    file://llama-server \
    "
SRC_URI[model.sha256sum] = "2a31195d3769c0b0fd0a4906201666108834848db768af11de1d2cef7cd35e65"
SRC_URI[mmproj.sha256sum] = "7e943f7c53f0382a6fc41b6ee0c2def63ba4fded9ab8ed039cc9e2ab905e0edd"
SRC_URI[readme.sha256sum] = "e66c089f9f557649bca04d15a95b92c6990783458e07bc26e5240f8481053312"

inherit allarch

S = "${UNPACKDIR}"

SYSROOT_DIRS_IGNORE:append = " ${datadir}/gguf"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

do_compile[noexec] = "1"
do_install() {
    install -d ${D}${datadir}/gguf/${PN}
    cp ${S}/SmolVLM-256M-Instruct-Q8_0.gguf ${D}${datadir}/gguf/${PN}
    cp ${S}/mmproj-SmolVLM-256M-Instruct-Q8_0.gguf ${D}${datadir}/gguf/${PN}
    cp ${S}/${BPN}-README.md ${D}${datadir}/gguf/${PN}
    cp ${COMMON_LICENSE_DIR}/Apache-2.0 ${D}${datadir}/gguf/${PN}

    install -d ${D}${sysconfdir}/default/
    install -m 0644 ${UNPACKDIR}/llama-server ${D}${sysconfdir}/default/
}

PACKAGES = "\
    ${PN}-llama-server \
    ${PN} \
"

FILES:${PN}-llama-server = " \
    ${sysconfdir}/*/* \
"
CONFFILES:${PN}-llama-server = "${sysconfdir}/default/llama-server"
RDEPENDS:${PN}-llama-server = "${PN} ${PN}-extra"
RPROVIDES:${PN}-llama-server = "virtual-llama-server-config"
RCONFLICTS:${PN}-llama-server = "virtual-llama-server-config"

FILES:${PN} = " \
    ${datadir}/gguf/${PN}/* \
"
