package com.system.surgedelivery;

public class DeliveryPartner implements Comparable<DeliveryPartner> {

	private String partnerId;
	private String partnerName;
	private Integer surgeDeliveries;
	private Double avgDeliveryMinutes;

	public DeliveryPartner(String partnerId, String partnerName, Integer surgeDeliveries, double avgDeliveryMinutes) {
		this.partnerId = partnerId;
		this.partnerName = partnerName;
		this.surgeDeliveries = surgeDeliveries;
		this.avgDeliveryMinutes = avgDeliveryMinutes;
	}

	public String getPartnerId() {
		return this.partnerId;
	}

	public String getPartnerName() {
		return this.partnerName;
	}

	public Integer surgeDeliveries() {
		return this.surgeDeliveries;
	}

	public double avgDeliveryMinutes() {
		return this.avgDeliveryMinutes;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("\nPartner Id: ").append(this.partnerId);
		sb.append("\nPartner Name: ").append(this.partnerName);
		sb.append("\nSurge Deliveries: ").append(this.surgeDeliveries);
		sb.append("\nAverage Delivery: ").append(this.avgDeliveryMinutes);

		return sb.toString();
	}

	@Override
	public int compareTo(DeliveryPartner d) {

		int result = d.surgeDeliveries.compareTo(this.surgeDeliveries);
		if (result == 0) {
			result = this.avgDeliveryMinutes.compareTo(d.avgDeliveryMinutes);
			if (result == 0) {
				result = this.partnerId.compareTo(d.partnerId);
			}
		}

		return result;
	}
}
