package com.system.mart;

public class Delivery {

	private String orderId;
	private String zoneCode;
	private String customerName;
	private double orderValue;

	public Delivery(String orderId, String zoneCode, String customerName, double orderValue) {
		this.orderId = orderId;
		this.zoneCode = zoneCode;
		this.customerName = customerName;
		this.orderValue = orderValue;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String id) 
	{
		this.orderId = id;
	}
	public void setCustomerName(String name) 
	{
		this.customerName = name;
	}
	public String getZoneCode() {
		return zoneCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public double getOrderValue() {
		return orderValue;
	}

	@Override
	public int hashCode() {
		return this.customerName.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Delivery) {
			Delivery order = (Delivery) obj;
			return order.orderId.equals(this.orderId);
		}
		return false;
	}

}
