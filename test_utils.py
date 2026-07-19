import unittest
from utils import is_valid_ip

class TestIsValidIP(unittest.TestCase):
    def test_valid_ipv4(self):
        self.assertTrue(is_valid_ip("127.0.0.1"))
        self.assertTrue(is_valid_ip("0.0.0.0"))
        self.assertTrue(is_valid_ip("255.255.255.255"))
        self.assertTrue(is_valid_ip("192.168.1.1"))

    def test_out_of_range_ip(self):
        self.assertFalse(is_valid_ip("256.1.1.1"))
        self.assertFalse(is_valid_ip("192.168.1.999"))
        self.assertFalse(is_valid_ip("192.168.256.1"))
        self.assertFalse(is_valid_ip("300.300.300.300"))

    def test_invalid_format(self):
        self.assertFalse(is_valid_ip("192.168.1"))
        self.assertFalse(is_valid_ip("192.168.1.1.1"))
        self.assertFalse(is_valid_ip("abc.def.ghi.jkl"))
        self.assertFalse(is_valid_ip(""))
        self.assertFalse(is_valid_ip("192.168.1.a"))

    def test_type_error(self):
        with self.assertRaises(TypeError):
            is_valid_ip(None)
        with self.assertRaises(TypeError):
            is_valid_ip(12345)

if __name__ == '__main__':
    unittest.main()
