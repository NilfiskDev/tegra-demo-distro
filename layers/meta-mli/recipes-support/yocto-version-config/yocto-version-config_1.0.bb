SUMMARY = "Manually maintained Yocto image version metadata"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://YoctoVersion.json"

inherit allarch

do_install() {
    install -d -m 0755 ${D}${prefix}/config
    install -m 0644 ${UNPACKDIR}/YoctoVersion.json ${D}${prefix}/config/YoctoVersion.json
}

FILES:${PN} = "${prefix}/config/YoctoVersion.json"