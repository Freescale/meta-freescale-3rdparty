# Adapted from linux-imx.inc, copyright (C) 2013, 2014 O.S. Systems Software LTDA
# Released under the MIT license (see COPYING.MIT for the terms)

require recipes-kernel/linux/linux-imx.inc

SUMMARY = "Linux kernel for Boundary Devices boards"
DESCRIPTION = "Linux kernel for Boundary Devices Nitrogen i.MX6, i.MX7 and i.MX8M boards, built from the vendor maintained tree"
HOMEPAGE = "https://github.com/boundarydevices/linux"
SECTION = "kernel"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

DEPENDS += "bc-native lzop-native"

LINUX_VERSION = "6.1.22"

SRC_URI = "git://github.com/boundarydevices/linux.git;branch=${SRCBRANCH};protocol=https \
"

KERNEL_LOCALVERSION = "+yocto"
SRCBRANCH = "boundary-imx_6.1.y"
SRCREV = "7c4b671ae8f297f32543f1c0fb2dd08ce3d1bd7b"
COMPATIBLE_MACHINE = "(nitrogen6x|nitrogen6x-lite|nitrogen6sx|nitrogen7|nitrogen8m|nitrogen8mm|nitrogen8mn|nitrogen8mp)"

KBUILD_DEFCONFIG ?= "boundary_defconfig"
