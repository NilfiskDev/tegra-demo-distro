FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

PACKAGECONFIG:append = " modemmanager ppp wwan concheck"

SRC_URI:append = " file://20-connectivity-ubuntu.conf"

do_install:append() {
	install -Dm 0644 ${UNPACKDIR}/20-connectivity-ubuntu.conf ${D}${libdir}/NetworkManager/conf.d/20-connectivity-ubuntu.conf
}
