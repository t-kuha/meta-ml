FILESEXTRAPATHS:prepend := "${THISDIR}/linux-rockchip:"

SRC_URI:append:rockchip = " file://rocket.cfg"
SRC_URI:append:nanopc-t6 = " file://0001-arm64-dts-rockchip-Enable-the-NPU-on-NanoPC-T6-T6-LT.patch"
