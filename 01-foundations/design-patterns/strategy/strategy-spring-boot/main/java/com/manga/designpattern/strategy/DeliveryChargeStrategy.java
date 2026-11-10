public interface DeliveryChargeStrategy {
    BigDecimal calculateDeliveryCharge(BigDecimal orderAmount);
}