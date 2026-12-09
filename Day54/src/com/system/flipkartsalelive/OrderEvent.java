package com.system.flipkartsalelive;

import java.util.Objects;

public class OrderEvent {

	// attributes: orderId, customerPhone, orderAmount, and bucketTag.
	
	private String orderId;
	private String customerPhone;
	private double orderAmount;
	private String bucketTag;

	public OrderEvent(String orderId, String customerPhone, double orderAmount, String bucketTag) {
		this.orderId = orderId;
		this.customerPhone = customerPhone;
		this.orderAmount = orderAmount;
		this.bucketTag = bucketTag;
	}

	public String getOrderId() {
		return this.orderId;
	}

	public String getCustomerPhone() {
		return this.customerPhone;
	}

	public double getOrderAmount() {
		return this.orderAmount;
	}

	public String getBucketTag() {
		return this.bucketTag;
	}

	@Override
	public int hashCode() {
	
		return Objects.hash(bucketTag);
	}

	@Override
	public boolean equals(Object obj) {
		if(this == obj) 
		{
			return true;
		}
		if (obj == null || this.orderId == null) {
			return false;
		}

		if (obj instanceof OrderEvent) {
			OrderEvent oe = (OrderEvent) obj;
			if (this.orderId.equalsIgnoreCase(oe.getOrderId())) {
				return true;
			} else {
				return false;
			}
		} 
		return false;
	}
	
}