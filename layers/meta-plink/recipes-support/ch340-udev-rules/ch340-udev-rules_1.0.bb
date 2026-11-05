SUMMARY = "Stable device node for the FOB CH340 USB-RS485 adapter"
DESCRIPTION = "Installs a udev rule that creates /dev/ttyUSBFOB for the CH340 adapter used by the FOB device."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://99-ch340-fob.rules"

S = "${UNPACKDIR}"

inherit allarch

do_install() {
    install -Dm 0644 ${UNPACKDIR}/99-ch340-fob.rules \
        ${D}${nonarch_base_libdir}/udev/rules.d/99-ch340-fob.rules
}

FILES:${PN} = "${nonarch_base_libdir}/udev/rules.d/99-ch340-fob.rules"
