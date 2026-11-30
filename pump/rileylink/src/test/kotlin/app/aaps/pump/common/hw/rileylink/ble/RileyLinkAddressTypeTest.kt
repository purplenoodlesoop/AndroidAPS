package app.aaps.pump.common.hw.rileylink.ble

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RileyLinkAddressTypeTest {

    @Test
    fun `an OrangeLink address cannot be public`() {
        assertTrue(RileyLinkBLE.isRandomStaticAddress("D7:00:00:00:00:01"))
        assertTrue(RileyLinkBLE.isRandomStaticAddress("c1:00:00:00:00:00"))
        assertTrue(RileyLinkBLE.isRandomStaticAddress("FE:00:00:00:00:00"))
    }

    @Test
    fun `a RileyLink keeps its public address`() {
        assertFalse(RileyLinkBLE.isRandomStaticAddress("00:07:80:00:00:01"))
        assertFalse(RileyLinkBLE.isRandomStaticAddress("88:00:00:00:00:01"))
    }

    @Test
    fun `an address that could still be public is left alone`() {
        assertFalse(RileyLinkBLE.isRandomStaticAddress("C4:00:00:00:00:00"))
        assertFalse(RileyLinkBLE.isRandomStaticAddress("F0:00:00:00:00:00"))
    }

    @Test
    fun `a malformed address is left alone`() {
        assertFalse(RileyLinkBLE.isRandomStaticAddress(""))
        assertFalse(RileyLinkBLE.isRandomStaticAddress("ZZ:00:00:00:00:00"))
    }
}
