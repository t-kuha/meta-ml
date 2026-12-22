SUMMARY = "gemma-4-E2B-it-GGUF model"
DESCRIPTION = "gemma-4-E2B-it-GGUF model."
HOMEPAGE = "https://huggingface.co/unsloth/gemma-4-E2B-it-GGUF"
SECTION = "data"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = " \
    file://${BPN}-README.md;md5=fe9e364fad99faee7fc99a53b2dbf9e0 \
    file://${BPN}-apache-2.md.txt;md5=6de427ab971169228fdccab5aebc033d \
    "

SRC_DL_REV = "0314792d7f1f7e229411f620751375812bb9faf2"
SRC_URI = " \
    https://huggingface.co/unsloth/gemma-4-E2B-it-GGUF/resolve/${SRC_DL_REV}/gemma-4-E2B-it-Q3_K_M.gguf;name=model \
    https://huggingface.co/unsloth/gemma-4-E2B-it-GGUF/resolve/${SRC_DL_REV}/README.md;downloadfilename=${BPN}-README.md;name=readme \
    https://gemma.ai/resources/apache-2.md.txt;downloadfilename=${BPN}-apache-2.md.txt;name=license \
    file://llama-server \
    "
SRC_URI[model.sha256sum] = "086e2f5ba85057f8f19712e3160a644728f74f323c9feeac4cd73fab11b43085"
SRC_URI[readme.sha256sum] = "173b08337366fc43e08da282611a99cd569302b5459035037532a6e961e1fe63"
SRC_URI[license.sha256sum] = "82daf1cce6680f2c835b32c3b9dcf496a7559268a97379d202f54d4c2177e9a1"

inherit allarch

S = "${UNPACKDIR}"

SYSROOT_DIRS_IGNORE:append = " ${datadir}/gguf"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

do_compile[noexec] = "1"
do_install() {
    install -d ${D}${datadir}/gguf/${PN}
    cp ${S}/gemma-4-E2B-it-Q3_K_M.gguf ${D}${datadir}/gguf/${PN}
    cp ${S}/${BPN}-README.md ${D}${datadir}/gguf/${PN}
    cp ${S}/${BPN}-apache-2.md.txt ${D}${datadir}/gguf/${PN}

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
