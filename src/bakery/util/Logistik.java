package bakery.util;

// Kelas pembantu untuk membuat Message Chain
public class Logistik {
    public LogistikManager getManager() { return new LogistikManager(); }
}

class LogistikManager {
    public ShippingInfo getShippingInfo() { return new ShippingInfo(); }
}

class ShippingInfo {
    public String getAddress(String baseAddress) {
        return "Pengiriman ke: " + baseAddress;
    }
}