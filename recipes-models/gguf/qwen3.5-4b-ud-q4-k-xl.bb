SUMMARY = "Qwen3.5-4B-UD-Q4_K_XL model"
DESCRIPTION = "Qwen3.5-4B-UD-Q4_K_XL model."
HOMEPAGE = "https://huggingface.co/unsloth/Qwen3.5-4B-GGUF"
SECTION = "data"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = " \
    file://${BPN}-README.md;md5=7e03d023e1298d9d188f38f7fba17f18 \
    file://${BPN}-LICENSE;md5=df00629ae3bad0176ff298bfe6bc4339 \
    "

SRC_DL_REV = "e87f176479d0855a907a41277aca2f8ee7a09523"
LIC_DL_REV = "851bf6e806efd8d0a36b00ddf55e13ccb7b8cd0a"
SRC_URI = " \
    https://huggingface.co/unsloth/Qwen3.5-4B-GGUF/resolve/${SRC_DL_REV}/Qwen3.5-4B-UD-Q4_K_XL.gguf;name=model \
    https://huggingface.co/unsloth/Qwen3.5-4B-GGUF/resolve/${SRC_DL_REV}/README.md;downloadfilename=${BPN}-README.md;name=readme \
    https://huggingface.co/Qwen/Qwen3.5-4B/resolve/${LIC_DL_REV}/LICENSE;downloadfilename=${BPN}-LICENSE;name=license \
    file://llama-server \
    "
SRC_URI[model.sha256sum] = "b252c5610a42ca82d20fe2a12813e9d069eed89292907e26c783eeb0bc961bc7"
SRC_URI[readme.sha256sum] = "28546f5fc4f22ee1b3f17b908957f17fcfa66174032136265bdb27f404bc1e6c"
SRC_URI[license.sha256sum] = "bbedc3fda3305820b977265f01b8619d87570a6739de3a5582c3464840f1e57a"

inherit allarch

S = "${UNPACKDIR}"

SYSROOT_DIRS_IGNORE:append = " ${datadir}/gguf"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"

do_compile[noexec] = "1"
do_install() {
    install -d ${D}${datadir}/gguf/${PN}
    cp ${S}/Qwen3.5-4B-UD-Q4_K_XL.gguf ${D}${datadir}/gguf/${PN}
    cp ${S}/${BPN}-README.md ${D}${datadir}/gguf/${PN}
    cp ${S}/${BPN}-LICENSE ${D}${datadir}/gguf/${PN}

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
