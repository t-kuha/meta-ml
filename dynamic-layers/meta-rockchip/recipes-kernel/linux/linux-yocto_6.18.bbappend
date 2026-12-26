FILESEXTRAPATHS:prepend := "${THISDIR}/linux-rockchip:${THISDIR}/linux-rockchip/rocket:"

SRC_URI:append:rockchip = " \
    file://081-rocket-drv-npu-clk.patch \
    file://083-rocket-drv-iommu-keepattach.patch \
    file://085-rocket-drv-uapi-extensible-structs.patch \
    file://088-rocket-drv-reset-before-iommu-detach.patch \
    file://089-rocket-drv-clocks-by-name.patch \
    file://090-rocket-drv-irq-under-job-lock.patch \
    file://091-rocket-drv-irq-sync-before-reset.patch \
    file://rocket.cfg \
    "

SRC_URI:append:nanopc-t6 = " file://0001-arm64-dts-rockchip-Enable-the-NPU-on-NanoPC-T6-T6-LT.patch"

KERNEL_MODULE_PROBECONF:append:rockchip = " rocket"
module_conf_rocket = "options rocket rocket_npu_clk_hz=1000000000"
