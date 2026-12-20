FILESEXTRAPATHS:prepend := "${THISDIR}/linux-rockchip/rocket:"

SRC_URI:append:rk3588 = " \
    file://081-rocket-drv-npu-clk.patch \
    file://083-rocket-drv-iommu-keepattach.patch \
    file://085-rocket-drv-uapi-extensible-structs.patch \
    file://088-rocket-drv-reset-before-iommu-detach.patch \
    file://089-rocket-drv-clocks-by-name.patch \
    file://090-rocket-drv-irq-under-job-lock.patch \
    file://091-rocket-drv-irq-sync-before-reset.patch \
"
